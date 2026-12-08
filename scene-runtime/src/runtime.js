// SPDX-License-Identifier: GPL-3.0-or-later
// QScene runtime: builds a three.js scene from a declarative QScene JSON document.
import * as THREE from 'three';
import { OrbitControls } from 'three/addons/controls/OrbitControls.js';
import { CSS2DRenderer, CSS2DObject } from 'three/addons/renderers/CSS2DRenderer.js';
import { Line2 } from 'three/addons/lines/Line2.js';
import { LineMaterial } from 'three/addons/lines/LineMaterial.js';
import { LineGeometry } from 'three/addons/lines/LineGeometry.js';
import { GLTFLoader } from 'three/addons/loaders/GLTFLoader.js';
import { compile, BUILTIN_CONSTS } from './expr.js';
import { richToHtml } from './ui.js';

const Y_AXIS = new THREE.Vector3(0, 1, 0);
const tmpV = new THREE.Vector3();
const tmpV2 = new THREE.Vector3();
const tmpC = new THREE.Color();
const tmpC2 = new THREE.Color();

/** A compiled scalar property. */
class Num {
  constructor(value, fallback, ctx) {
    this.ok = true;
    if (value === undefined || value === null) value = fallback;
    try { this.c = compile(value); } catch (e) { ctx.error(e.message); this.c = compile(fallback ?? 0); this.ok = false; }
    this.constant = this.c.constant;
    if (ctx.usedNames) for (const n of this.c.names) ctx.usedNames.add(n);
  }
  get(s) { return this.c.fn(s); }
  uses(name) { return this.c.names.has(name); }
}

class Vec {
  constructor(value, fallback, ctx) {
    const v = Array.isArray(value) ? value : (typeof value === 'number' || typeof value === 'string') ? [value, value, value] : fallback;
    this.x = new Num(v[0], fallback[0], ctx); this.y = new Num(v[1], fallback[1], ctx); this.z = new Num(v[2], fallback[2], ctx);
    this.constant = this.x.constant && this.y.constant && this.z.constant;
  }
  get(s, out) { return out.set(this.x.get(s), this.y.get(s), this.z.get(s)); }
}

/** Colour: '#hex', CSS name, or {mix:[a,b], t: expr}. */
class Col {
  constructor(value, fallback, ctx) {
    this.constant = true;
    if (value && typeof value === 'object' && Array.isArray(value.mix)) {
      this.a = new THREE.Color(value.mix[0]); this.b = new THREE.Color(value.mix[1] ?? value.mix[0]);
      this.t = new Num(value.t, 0, ctx); this.constant = this.t.constant;
    } else {
      try { this.a = new THREE.Color(value || fallback); } catch (e) { ctx.error(`لون غير صالح ${value}`); this.a = new THREE.Color(fallback); }
    }
  }
  get(s, out) {
    if (!this.b) return out.copy(this.a);
    const u = Math.min(Math.max(this.t.get(s), 0), 1);
    return out.copy(this.a).lerp(this.b, u);
  }
}

function orientGeometry(geo, axis) {
  if (axis === 'x') geo.rotateZ(-Math.PI / 2);
  else if (axis === 'z') geo.rotateX(Math.PI / 2);
  return geo;
}

function makeLine(ctx, spec, color) {
  const geo = new LineGeometry();
  geo.setPositions([0, 0, 0, 0, 0, 0]);
  const mat = new LineMaterial({
    color: color.getHex(), linewidth: spec.width ?? 2.5, dashed: !!spec.dashed,
    dashSize: spec.dashSize ?? 0.25, gapSize: spec.gapSize ?? 0.15, worldUnits: false,
    transparent: (spec.opacity ?? 1) < 1, opacity: spec.opacity ?? 1,
  });
  ctx.lineMaterials.push(mat);
  const line = new Line2(geo, mat);
  line.frustumCulled = false;
  return line;
}

function setLinePoints(line, pts, closed) {
  if (pts.length < 2) { line.visible = false; return; }
  line.visible = true;
  const arr = new Float32Array((pts.length + (closed ? 1 : 0)) * 3);
  let k = 0;
  for (const p of pts) { arr[k++] = p[0]; arr[k++] = p[1]; arr[k++] = p[2]; }
  if (closed) { arr[k++] = pts[0][0]; arr[k++] = pts[0][1]; arr[k++] = pts[0][2]; }
  line.geometry.dispose();
  line.geometry = new LineGeometry();
  line.geometry.setPositions(arr);
  if (line.material.dashed) line.computeLineDistances();
}

function labelElement(text, cls, color) {
  const el = document.createElement('div');
  el.className = cls;
  // same rule as rich text: any Arabic letter or digit makes the label right-to-left
  el.dir = /[\u0621-\u064A\u0660-\u0669\u06F0-\u06F9]/.test(String(text)) ? 'rtl' : 'ltr';
  if (/[$*=\n]/.test(String(text))) el.innerHTML = richToHtml(String(text)); else el.textContent = text;
  if (color) el.style.color = color;
  return el;
}

/** Base class for scene nodes. */
const HIGHLIGHT = '#E3A33B';

class Node {
  constructor(spec, ctx, scope) {
    this.spec = spec; this.ctx = ctx; this.scope = scope; this.id = spec.id;
    this.position = new Vec(spec.position, [0, 0, 0], ctx);
    this.rotation = spec.rotation !== undefined ? new Vec(spec.rotation, [0, 0, 0], ctx) : null;
    this.scale = spec.scale !== undefined && spec.type !== 'arrow' ? new Vec(spec.scale, [1, 1, 1], ctx) : null;
    this.visible = spec.visible !== undefined ? new Num(spec.visible, 1, ctx) : null;
    this.opacity = spec.opacity !== undefined ? new Num(spec.opacity, 1, ctx) : null;
    this.glow = spec.emissive && spec.emissiveIntensity !== undefined ? new Num(spec.emissiveIntensity, 0.9, ctx) : null;
    this.color = new Col(spec.color, spec.defaultColor || '#9fb3c8', ctx);
    this.children = [];
    this.object = new THREE.Group();
    this.materials = [];
  }
  material(extra = {}) {
    const op = this.opacity ? this.opacity.get(this.scope) : 1;
    const m = new THREE.MeshStandardMaterial({
      color: this.color.get(this.scope, new THREE.Color()), roughness: this.spec.roughness ?? 0.45,
      metalness: this.spec.metalness ?? 0.08, transparent: op < 1 || !!this.opacity, opacity: op, depthWrite: !(op < 0.999),
      wireframe: !!this.spec.wireframe, side: this.spec.doubleSided ? THREE.DoubleSide : THREE.FrontSide, ...extra,
    });
    if (this.spec.emissive) {
      m.emissive = new THREE.Color(this.spec.emissive === true ? m.color : this.spec.emissive);
      m.emissiveIntensity = this.glow ? Math.max(0, this.glow.get(this.scope)) : 0.9;
    }
    this.materials.push(m);
    return m;
  }
  finish() {
    const s = this.spec;
    if (s.label) {
      const lab = typeof s.label === 'string' ? { text: s.label } : s.label;
      const el = labelElement(lab.text, 'qs-label', lab.color);
      const o = new CSS2DObject(el);
      const off = lab.offset || [0, (s.radius ?? (Array.isArray(s.size) ? s.size[1] / 2 : 0.4)) + 0.35, 0];
      o.position.set(off[0], off[1], off[2]);
      this.labelObj = o;
      this.object.add(o);
    }
    if (s.info) this.object.traverse((o) => { o.userData.info = s.info; o.userData.infoTitle = s.label?.text || s.label || ''; });
    if (s.children) {
      for (const c of s.children) {
        const n = this.ctx.build(c, this.scope);
        if (n) { n.parentNode = this; this.children.push(n); this.object.add(n.object); }
      }
    }
    if (this.id) this.ctx.byId.set(this.id, this);
    this.update(0, true);
  }
  update(dt, force) {
    const s = this.scope;
    if (force || !this.position.constant) this.position.get(s, this.object.position);
    if (this.rotation && (force || !this.rotation.constant)) {
      this.object.rotation.set(this.rotation.x.get(s), this.rotation.y.get(s), this.rotation.z.get(s));
    }
    if (this.scale && (force || !this.scale.constant)) this.scale.get(s, this.object.scale);
    if (this.visible) this.object.visible = !!this.visible.get(s);
    if ((force || !this.color.constant) && this.materials.length && !this.colorPerInstance) {
      this.color.get(s, tmpC);
      for (const m of this.materials) { m.color.copy(tmpC); if (this.spec.emissive === true) m.emissive.copy(tmpC); }
    }
    if (this.opacity && (force || !this.opacity.constant)) {
      const op = this.opacity.get(s);
      for (const m of this.materials) { m.opacity = op; m.transparent = true; m.depthWrite = m.isPointsMaterial ? false : !(op < 0.999); }
    }
    if (this.glow && (force || !this.glow.constant)) {
      const gi = Math.max(0, this.glow.get(s));
      for (const m of this.materials) { if (m.userData.hl) m.userData.hl.i = gi; else if ('emissiveIntensity' in m) m.emissiveIntensity = gi; }
    }
    for (const c of this.children) c.update(dt, force);
  }
  /** Highlight this node (and, through inheritance, everything inside a highlighted group or repeat). */
  applyHighlight(inherited) {
    const on = inherited || (!!this.id && this.ctx.highlight.has(this.id));
    if (on || this._hlOn) this.paintHighlight(on);
    this._hlOn = on;
    for (const c of this.children) c.applyHighlight(on);
    if (this.items) for (const c of this.items) c.applyHighlight(on);
  }
  paintHighlight(on) {
    const pulse = 0.35 + 0.3 * Math.sin(this.ctx.clock * 5);
    for (const m of this.materials) {
      if (!m.isMeshStandardMaterial) continue;
      if (on) {
        if (!m.userData.hl) m.userData.hl = { c: m.emissive.clone(), i: m.emissiveIntensity };
        m.emissive.set(HIGHLIGHT); m.emissiveIntensity = pulse;
      } else if (m.userData.hl) { m.emissive.copy(m.userData.hl.c); m.emissiveIntensity = m.userData.hl.i; delete m.userData.hl; }
    }
    for (const l of this.hlLines || []) {
      const m = l.material;
      if (on) {
        if (!m.userData.hl) m.userData.hl = { c: m.color.clone(), w: m.linewidth };
        m.color.set(HIGHLIGHT); m.linewidth = m.userData.hl.w * (1.5 + 0.3 * Math.sin(this.ctx.clock * 5));
      } else if (m.userData.hl) { m.color.copy(m.userData.hl.c); m.linewidth = m.userData.hl.w; delete m.userData.hl; }
    }
    for (const el of [this.labelObj?.element, this.textObj?.element]) if (el) el.classList.toggle('qs-hl', on);
  }
  worldPosition(out) { return this.object.getWorldPosition(out); }
  dispose() {
    this.object.traverse((o) => { if (o.geometry) o.geometry.dispose(); });
    for (const m of this.materials) m.dispose();
    for (const c of this.children) c.dispose();
    if (this.labelObj) this.labelObj.element.remove();
  }
}

const SIZE_KEYS = ['size', 'radius', 'radiusTop', 'radiusBottom', 'height', 'tube', 'arc', 'innerRadius', 'outerRadius'];

class MeshNode extends Node {
  constructor(spec, ctx, scope) {
    super(spec, ctx, scope);
    if (spec.type === 'plane' || spec.type === 'disc' || spec.type === 'ring') this.spec = { ...spec, doubleSided: spec.doubleSided ?? true };
    // Size expressions may depend on params, vars or time: the geometry is rebuilt when they change.
    this.dims = {};
    for (const k of SIZE_KEYS) {
      const v = spec[k];
      if (v === undefined || v === null) continue;
      this.dims[k] = Array.isArray(v) ? v.map((x) => new Num(x, 1, ctx)) : new Num(v, 1, ctx);
    }
    this.dynGeo = Object.values(this.dims).some((d) => (Array.isArray(d) ? d.some((x) => !x.constant) : !d.constant));
    this.mesh = new THREE.Mesh(this.geometry(), this.material());
    this.object.add(this.mesh);
    this.finish();
  }
  dim(k, f) {
    const d = this.dims[k];
    if (d === undefined) return f;
    const v = Array.isArray(d) ? d[0].get(this.scope) : d.get(this.scope);
    return isFinite(v) ? Math.max(0, v) : f;
  }
  dims3(n, f) {
    const d = this.dims.size;
    if (d === undefined) return new Array(n).fill(f);
    if (!Array.isArray(d)) { const v = d.get(this.scope); return new Array(n).fill(isFinite(v) ? Math.max(0, v) : f); }
    return Array.from({ length: n }, (_, i) => { const v = d[i] ? d[i].get(this.scope) : f; return isFinite(v) ? Math.max(0, v) : f; });
  }
  geometry() {
    const spec = this.spec, t = spec.type, axis = spec.axis || 'y', seg = spec.segments;
    let geo;
    if (t === 'box') {
      const sz = this.dims3(3, 1);
      geo = new THREE.BoxGeometry(sz[0], sz[1], sz[2]);
    } else if (t === 'sphere') {
      geo = new THREE.SphereGeometry(this.dim('radius', 0.5), seg ?? 32, Math.max(8, (seg ?? 32) >> 1));
    } else if (t === 'cylinder') {
      const r = this.dim('radius', 0.5);
      geo = orientGeometry(new THREE.CylinderGeometry(this.dim('radiusTop', r), this.dim('radiusBottom', r), this.dim('height', 1), seg ?? 32, 1, !!spec.open), axis);
    } else if (t === 'cone') {
      geo = orientGeometry(new THREE.ConeGeometry(this.dim('radius', 0.5), this.dim('height', 1), seg ?? 32), axis);
    } else if (t === 'torus') {
      const g = new THREE.TorusGeometry(this.dim('radius', 1), this.dim('tube', 0.1), 16, seg ?? 64, this.dim('arc', Math.PI * 2));
      g.rotateX(Math.PI / 2); // lie in XZ plane: axis y
      geo = orientGeometry(g, axis);
    } else if (t === 'plane') {
      const sz = this.dims.size === undefined ? [1, 1] : this.dims3(2, 1);
      geo = new THREE.PlaneGeometry(sz[0], sz[1]);
      const ax = spec.axis || 'z';
      if (ax === 'y') geo.rotateX(-Math.PI / 2); else if (ax === 'x') geo.rotateY(Math.PI / 2);
    } else if (t === 'disc') {
      geo = new THREE.CircleGeometry(this.dim('radius', 1), seg ?? 48); geo.rotateX(-Math.PI / 2);
      geo = orientGeometry(geo, axis);
    } else if (t === 'ring') {
      geo = new THREE.RingGeometry(this.dim('innerRadius', 0.8), this.dim('outerRadius', 1), seg ?? 64); geo.rotateX(-Math.PI / 2);
      geo = orientGeometry(geo, axis);
    }
    return geo;
  }
  update(dt, force) {
    super.update(dt, force);
    if (this.dynGeo && !force && this.ctx.frameChanged) {
      const g = this.geometry();
      this.mesh.geometry.dispose();
      this.mesh.geometry = g;
    }
  }
}

class ArrowNode extends Node {
  constructor(spec, ctx, scope) {
    super({ ...spec, defaultColor: '#E3A33B' }, ctx, scope);
    this.fromRef = typeof spec.from === 'string' ? spec.from : null;
    this.from = this.fromRef ? null : new Vec(spec.from ?? spec.position ?? [0, 0, 0], [0, 0, 0], ctx);
    this.toRef = typeof spec.to === 'string' ? spec.to : null;
    this.to = spec.to !== undefined && !this.toRef ? new Vec(spec.to, [1, 0, 0], ctx) : null;
    this.dir = spec.dir !== undefined ? new Vec(spec.dir, [1, 0, 0], ctx) : null;
    this.length = new Num(spec.length, 1, ctx);
    this.k = new Num(spec.scale, 1, ctx);
    this.thick = new Num(spec.thickness, 0.045, ctx);
    this.head = new Num(spec.headSize, 0.13, ctx);
    const mat = this.material();
    this.shaft = new THREE.Mesh(new THREE.CylinderGeometry(1, 1, 1, 12).translate(0, 0.5, 0), mat);
    this.cone = new THREE.Mesh(new THREE.ConeGeometry(1, 1, 16).translate(0, 0.5, 0), mat);
    this.inner = new THREE.Group();
    this.inner.add(this.shaft, this.cone);
    this.object.add(this.inner);
    this.late = !!(this.fromRef || this.toRef);
    this.position = new Vec([0, 0, 0], [0, 0, 0], ctx);
    this.finish();
  }
  update(dt, force) {
    super.update(dt, force);
    const s = this.scope;
    const from = this.fromRef ? (this.ctx.byId.get(this.fromRef)?.worldPosition(tmpV) ?? tmpV.set(0, 0, 0)) : this.from.get(s, tmpV);
    let vec;
    if (this.toRef) {
      const target = this.ctx.byId.get(this.toRef)?.worldPosition(tmpV2) ?? tmpV2.copy(from);
      vec = target.sub(from);
    } else if (this.to) {
      this.to.get(s, tmpV2);
      vec = this.spec.relative ? tmpV2 : tmpV2.sub(from);
    } else {
      vec = this.dir.get(s, tmpV2).normalize().multiplyScalar(this.length.get(s));
    }
    vec.multiplyScalar(this.k.get(s));
    const len = vec.length();
    this.inner.position.copy(from);
    if (!(len > 1e-4) || !isFinite(len)) { this.inner.visible = false; return; }
    this.inner.visible = true;
    const head = Math.min(this.head.get(s) * 2.2, len * 0.45);
    const hr = this.head.get(s);
    const th = this.thick.get(s);
    this.inner.quaternion.setFromUnitVectors(Y_AXIS, vec.clone().normalize());
    this.shaft.scale.set(th, Math.max(len - head, 1e-4), th);
    this.cone.position.set(0, len - head, 0);
    this.cone.scale.set(hr, head, hr);
    if (this.labelObj) this.labelObj.position.copy(from).addScaledVector(vec, 1.0).add(tmpV.set(0, 0.25, 0));
  }
}

class LineNode extends Node {
  constructor(spec, ctx, scope) {
    super({ ...spec, defaultColor: '#dfe7f0' }, ctx, scope);
    this.line = makeLine(ctx, spec, this.color.get(scope, new THREE.Color()));
    this.object.add(this.line);
    this.hlLines = [this.line];
    if (spec.type === 'line') {
      this.pts = (spec.points || []).map((p) => new Vec(p, [0, 0, 0], ctx));
      this.dynamic = this.pts.some((p) => !p.constant);
    } else { // curve / tube
      this.fx = new Num(spec.x ?? 'u', 0, ctx); this.fy = new Num(spec.y ?? 0, 0, ctx); this.fz = new Num(spec.z ?? 0, 0, ctx);
      this.range = [new Num((spec.range || [0, 1])[0], 0, ctx), new Num((spec.range || [0, 1])[1], 1, ctx)];
      this.samples = Math.max(2, Math.min(spec.samples ?? 100, 2000));
      // dynamic = depends on time, params or vars (not only on u and repeat indexes)
      const dyn = (n) => [...n.c.names].some((x) => x !== 'u' && x !== 'n' && !ctx.locals.has(x));
      this.dynamic = [this.fx, this.fy, this.fz, ...this.range].some(dyn);
      this.local = Object.create(scope);
    }
    this.finish();
    this.rebuild();
  }
  points() {
    if (this.pts) return this.pts.map((p) => { p.get(this.scope, tmpV); return [tmpV.x, tmpV.y, tmpV.z]; });
    const a = this.range[0].get(this.scope), b = this.range[1].get(this.scope);
    const out = [];
    for (let k = 0; k < this.samples; k++) {
      this.local.u = a + (b - a) * k / (this.samples - 1);
      const x = this.fx.get(this.local), y = this.fy.get(this.local), z = this.fz.get(this.local);
      if (isFinite(x) && isFinite(y) && isFinite(z)) out.push([x, y, z]);
    }
    return out;
  }
  rebuild() { setLinePoints(this.line, this.points(), !!this.spec.closed); }
  update(dt, force) {
    super.update(dt, force);
    if (!this.color.constant) this.line.material.color.copy(this.color.get(this.scope, tmpC));
    if (this.dynamic && this.ctx.frameChanged) this.rebuild();
  }
}

class TubeNode extends LineNode {
  constructor(spec, ctx, scope) { super(spec, ctx, scope); }
  rebuild() {
    if (!this.mesh) {
      this.line.visible = false;
      this.mesh = new THREE.Mesh(new THREE.BufferGeometry(), this.material());
      this.object.add(this.mesh);
    }
    const pts = this.points().map((p) => new THREE.Vector3(p[0], p[1], p[2]));
    this.mesh.visible = pts.length >= 2;
    if (pts.length < 2) return;
    const curve = new THREE.CatmullRomCurve3(pts, !!this.spec.closed);
    this.mesh.geometry.dispose();
    this.mesh.geometry = new THREE.TubeGeometry(curve, Math.min(pts.length * 2, 800), new Num(this.spec.radius, 0.05, this.ctx).get(this.scope), 10, !!this.spec.closed);
  }
}

class TrailNode extends Node {
  constructor(spec, ctx, scope) {
    super({ ...spec, defaultColor: '#E3A33B' }, ctx, scope);
    this.line = makeLine(ctx, spec, this.color.get(scope, new THREE.Color()));
    this.object.add(this.line);
    this.hlLines = [this.line];
    this.maxLen = Math.max(2, Math.min(spec.length ?? 300, 5000));
    this.buf = [];
    this.late = true;
    ctx.trails.push(this);
    this.finish();
  }
  clear() { this.buf = []; this.line.visible = false; }
  update(dt, force) {
    super.update(dt, force);
    const target = this.ctx.byId.get(this.spec.target);
    if (!target || !this.ctx.playing) return;
    target.worldPosition(tmpV);
    const last = this.buf[this.buf.length - 1];
    if (!last || Math.hypot(last[0] - tmpV.x, last[1] - tmpV.y, last[2] - tmpV.z) > 0.01) {
      this.buf.push([tmpV.x, tmpV.y, tmpV.z]);
      if (this.buf.length > this.maxLen) this.buf.shift();
      if (this.buf.length >= 2) { this.line.visible = true; setLinePoints(this.line, this.buf, false); }
    }
  }
}

let dotTexture = null;
function getDotTexture() {
  if (dotTexture) return dotTexture;
  const c = document.createElement('canvas'); c.width = c.height = 64;
  const g = c.getContext('2d');
  const grd = g.createRadialGradient(32, 32, 0, 32, 32, 32);
  grd.addColorStop(0, 'rgba(255,255,255,1)'); grd.addColorStop(0.45, 'rgba(255,255,255,0.95)'); grd.addColorStop(1, 'rgba(255,255,255,0)');
  g.fillStyle = grd; g.beginPath(); g.arc(32, 32, 32, 0, Math.PI * 2); g.fill();
  dotTexture = new THREE.CanvasTexture(c);
  return dotTexture;
}

class ParticlesNode extends Node {
  constructor(spec, ctx, scope) {
    super({ ...spec, defaultColor: '#7FD1FF' }, ctx, scope);
    this.count = Math.max(1, Math.min(Math.floor(new Num(spec.count, 50, ctx).get(scope)), 20000));
    const p = spec.position || [0, 0, 0];
    this.p = new Vec(p, [0, 0, 0], ctx);
    this.position = new Vec([0, 0, 0], [0, 0, 0], ctx);
    this.local = Object.create(scope);
    this.local.n = this.count;
    this.size = new Num(spec.size, 0.12, ctx);
    this.perColor = !!(this.color.b && [...this.color.t.c.names].includes('i'));
    const shape = spec.shape || 'dot';
    if (shape === 'sphere') {
      const mat = this.material();
      // per-instance colours multiply the material colour, which must stay white (the mix needs `i`)
      if (this.perColor) {
        mat.color.set(0xffffff); this.colorPerInstance = true;
        if (spec.emissive === true) {
          // the glow takes each instance's colour too (three.js would use one uniform emissive colour)
          mat.emissive.set(0xffffff);
          mat.onBeforeCompile = (sh) => {
            sh.fragmentShader = sh.fragmentShader.replace('vec3 totalEmissiveRadiance = emissive;',
              '#ifdef USE_COLOR\n\tvec3 totalEmissiveRadiance = emissive * vColor.rgb;\n#else\n\tvec3 totalEmissiveRadiance = emissive;\n#endif');
          };
          mat.customProgramCacheKey = () => 'qs-instance-emissive';
        }
      }
      this.mesh = new THREE.InstancedMesh(new THREE.SphereGeometry(1, 12, 8), mat, this.count);
      if (this.perColor) this.mesh.instanceColor = new THREE.InstancedBufferAttribute(new Float32Array(this.count * 3), 3);
    } else {
      const geo = new THREE.BufferGeometry();
      geo.setAttribute('position', new THREE.BufferAttribute(new Float32Array(this.count * 3), 3));
      if (this.perColor) geo.setAttribute('color', new THREE.BufferAttribute(new Float32Array(this.count * 3), 3));
      const mat = new THREE.PointsMaterial({ color: this.perColor ? 0xffffff : this.color.get(scope, new THREE.Color()), size: this.size.get(scope) * 2,
        map: getDotTexture(), transparent: true, depthWrite: false, alphaTest: 0.05, vertexColors: this.perColor, sizeAttenuation: true });
      if (this.opacity) mat.opacity = this.opacity.get(scope);
      // per-instance colours: the material stays white (the base update must not recolour it), but opacity
      // expressions still apply to it
      this.materials.push(mat); if (this.perColor) this.colorPerInstance = true;
      this.mesh = new THREE.Points(geo, mat);
    }
    this.mesh.frustumCulled = false;
    this.object.add(this.mesh);
    this.dummy = new THREE.Object3D();
    this.finish();
    this.fill();
  }
  fill() {
    const n = this.count, L = this.local;
    const sz = this.size.get(this.scope);
    if (this.mesh.isInstancedMesh) {
      for (let i = 0; i < n; i++) {
        L.i = i; this.p.get(L, this.dummy.position); this.dummy.scale.setScalar(sz); this.dummy.updateMatrix();
        this.mesh.setMatrixAt(i, this.dummy.matrix);
        if (this.perColor) { this.color.get(L, tmpC); this.mesh.instanceColor.setXYZ(i, tmpC.r, tmpC.g, tmpC.b); }
      }
      this.mesh.instanceMatrix.needsUpdate = true;
      if (this.perColor) this.mesh.instanceColor.needsUpdate = true;
    } else {
      const pos = this.mesh.geometry.attributes.position;
      const col = this.mesh.geometry.attributes.color;
      for (let i = 0; i < n; i++) {
        L.i = i;
        pos.setXYZ(i, this.p.x.get(L), this.p.y.get(L), this.p.z.get(L));
        if (col) { this.color.get(L, tmpC); col.setXYZ(i, tmpC.r, tmpC.g, tmpC.b); }
      }
      pos.needsUpdate = true; if (col) col.needsUpdate = true;
      this.mesh.material.size = sz * 2;
    }
  }
  update(dt, force) {
    super.update(dt, force);
    if (!this.p.constant || !this.size.constant || (this.perColor && !this.color.constant)) { if (this.ctx.frameChanged || force) this.fill(); }
  }
}

class TextNode extends Node {
  constructor(spec, ctx, scope) {
    super(spec, ctx, scope);
    const el = labelElement(spec.text ?? '', 'qs-text', spec.color);
    const size = spec.size ?? 1;
    el.style.fontSize = `${Math.round(14 * size)}px`;
    if (spec.background) { el.style.background = spec.background; el.classList.add('qs-text-bg'); }
    this.textObj = new CSS2DObject(el);
    this.object.add(this.textObj);
    this.finish();
  }
  dispose() { super.dispose(); this.textObj.element.remove(); }
}

class PlotNode extends Node {
  constructor(spec, ctx, scope) {
    super(spec, ctx, scope);
    const N = (v, f) => new Num(v, f, ctx).get(scope);
    const size = Array.isArray(spec.size) ? spec.size : [4, 2.5];
    this.w = N(size[0], 4); this.h = N(size[1], 2.5);
    this.xr = [new Num((spec.x || [0, 1])[0], 0, ctx), new Num((spec.x || [0, 1])[1], 1, ctx)];
    this.yr = [new Num((spec.y || [-1, 1])[0], -1, ctx), new Num((spec.y || [-1, 1])[1], 1, ctx)];
    const bg = new THREE.Mesh(new THREE.PlaneGeometry(this.w, this.h),
      new THREE.MeshBasicMaterial({ color: spec.background || '#1a2a45', transparent: true, opacity: spec.backgroundOpacity ?? 0.85, side: THREE.DoubleSide, depthWrite: false }));
    bg.position.z = -0.01;
    this.object.add(bg);
    const frame = makeLine(ctx, { width: 1.2 }, new THREE.Color('#5d6f86'));
    const w2 = this.w / 2, h2 = this.h / 2;
    setLinePoints(frame, [[-w2, -h2, 0], [w2, -h2, 0], [w2, h2, 0], [-w2, h2, 0]], true);
    this.object.add(frame);
    this.axisX = makeLine(ctx, { width: 1.6 }, new THREE.Color('#c9d4e2'));
    this.axisY = makeLine(ctx, { width: 1.6 }, new THREE.Color('#c9d4e2'));
    this.object.add(this.axisX, this.axisY);
    if (spec.grid) {
      const g = [];
      for (let k = 1; k < 10; k++) { const x = -w2 + this.w * k / 10; g.push([[x, -h2, 0], [x, h2, 0]]); }
      for (let k = 1; k < 6; k++) { const y = -h2 + this.h * k / 6; g.push([[-w2, y, 0], [w2, y, 0]]); }
      for (const seg of g) { const l = makeLine(ctx, { width: 0.6, opacity: 0.35 }, new THREE.Color('#5d6f86')); setLinePoints(l, seg, false); this.object.add(l); }
    }
    this.local = Object.create(scope);
    this.fns = (spec.functions || []).map((f) => {
      const ff = typeof f === 'string' ? { expr: f } : f;
      const line = makeLine(ctx, { width: ff.width ?? 2.6, dashed: ff.dashed }, new THREE.Color(ff.color || '#E3A33B'));
      this.object.add(line);
      const e = new Num(ff.expr, 0, ctx);
      return { e, line, samples: ff.samples ?? 160 };
    });
    this.hlLines = this.fns.map((f) => f.line);
    if (spec.marker) {
      this.markerX = new Num(spec.marker.x, 0, ctx);
      this.marker = new THREE.Mesh(new THREE.SphereGeometry(0.08, 16, 12), new THREE.MeshBasicMaterial({ color: spec.marker.color || '#ffffff' }));
      this.object.add(this.marker);
      this.markerLine = makeLine(ctx, { width: 1, dashed: true, opacity: 0.6 }, new THREE.Color('#ffffff'));
      this.object.add(this.markerLine);
    }
    const lab = (text, x, y, cls = 'qs-axis') => { if (!text) return; const o = new CSS2DObject(labelElement(text, cls)); o.position.set(x, y, 0); this.object.add(o); this.texts = (this.texts || []).concat(o); };
    lab(spec.xLabel, w2 + 0.1, -h2 - 0.22);
    lab(spec.yLabel, -w2, h2 + 0.22);
    lab(spec.title, 0, h2 + 0.3, 'qs-plot-title');
    this.finish();
    this.redraw();
  }
  map(x, y, xr, yr) {
    const px = (x - xr[0]) / (xr[1] - xr[0]) * this.w - this.w / 2;
    let py = (y - yr[0]) / (yr[1] - yr[0]) * this.h - this.h / 2;
    py = Math.max(-this.h / 2, Math.min(this.h / 2, py));
    return [px, py, 0.005];
  }
  redraw() {
    const xr = [this.xr[0].get(this.scope), this.xr[1].get(this.scope)];
    const yr = [this.yr[0].get(this.scope), this.yr[1].get(this.scope)];
    const L = this.local;
    const y0 = Math.min(Math.max(0, yr[0]), yr[1]), x0 = Math.min(Math.max(0, xr[0]), xr[1]);
    setLinePoints(this.axisX, [this.map(xr[0], y0, xr, yr), this.map(xr[1], y0, xr, yr)], false);
    setLinePoints(this.axisY, [this.map(x0, yr[0], xr, yr), this.map(x0, yr[1], xr, yr)], false);
    for (const f of this.fns) {
      const pts = [];
      for (let k = 0; k < f.samples; k++) {
        L.x = xr[0] + (xr[1] - xr[0]) * k / (f.samples - 1);
        const y = f.e.get(L);
        if (isFinite(y)) pts.push(this.map(L.x, y, xr, yr));
      }
      setLinePoints(f.line, pts, false);
    }
    if (this.marker && this.fns.length) {
      L.x = this.markerX.get(this.scope);
      const y = this.fns[0].e.get(L);
      const p = this.map(L.x, isFinite(y) ? y : 0, xr, yr);
      this.marker.position.set(p[0], p[1], 0.02);
      setLinePoints(this.markerLine, [[p[0], -this.h / 2, 0.01], [p[0], p[1], 0.01]], false);
    }
  }
  update(dt, force) { super.update(dt, force); if (this.ctx.frameChanged) this.redraw(); }
  dispose() { super.dispose(); for (const t of this.texts || []) t.element.remove(); }
}

class ModelNode extends Node {
  constructor(spec, ctx, scope) {
    super(spec, ctx, scope);
    this.finish();
    const url = ctx.resolveAsset(spec.src);
    if (!url) { ctx.error(`مسار نموذج غير صالح: ${spec.src}`); return; }
    new GLTFLoader().load(url, (gltf) => {
      const root = gltf.scene;
      const sc = spec.modelScale ?? spec.scale;
      if (typeof sc === 'number') root.scale.setScalar(sc);
      this.object.add(root);
      if (spec.info) root.traverse((o) => { o.userData.info = spec.info; });
      if (spec.animation && gltf.animations?.length) {
        const clip = spec.animation === true ? gltf.animations[0] : (THREE.AnimationClip.findByName(gltf.animations, spec.animation) || gltf.animations[0]);
        this.mixer = new THREE.AnimationMixer(root);
        this.mixer.clipAction(clip).play();
      }
      ctx.dirty = true;
      ctx.onModelLoaded?.();
    }, undefined, () => ctx.error(`تعذّر تحميل النموذج: ${spec.src}`));
    this.scale = null;
  }
  update(dt, force) { super.update(dt, force); if (this.mixer && this.ctx.playing) this.mixer.update(dt); }
}

class GroupNode extends Node {
  constructor(spec, ctx, scope) { super(spec, ctx, scope); this.finish(); }
}

class RepeatNode extends Node {
  constructor(spec, ctx, scope) {
    super(spec, ctx, scope);
    this.countExpr = new Num(spec.count, 1, ctx);
    this.varName = spec.var || 'i';
    ctx.locals.add(this.varName);
    this.template = Array.isArray(spec.template) ? spec.template : [spec.template];
    this.current = -1;
    this.finish();
    this.expand();
  }
  expand() {
    const n = Math.max(0, Math.min(Math.floor(this.countExpr.get(this.scope)), 5000));
    if (n === this.current) return;
    for (const c of this.items || []) { this.object.remove(c.object); c.dispose(); }
    this.items = [];
    for (let k = 0; k < n; k++) {
      const s = Object.create(this.scope);
      s[this.varName] = k; s.n = n;
      for (const tpl of this.template) {
        if (!tpl) continue;
        const node = this.ctx.build(tpl, s);
        if (node) { node.parentNode = this; this.items.push(node); this.object.add(node.object); }
      }
    }
    this.current = n;
  }
  update(dt, force) {
    super.update(dt, force);
    if (!this.countExpr.constant || !this.items) this.expand();
    for (const c of this.items) c.update(dt, force);
  }
  dispose() { super.dispose(); for (const c of this.items || []) c.dispose(); }
}

/** Parametric surface x(u,v), y(u,v), z(u,v): solids of revolution, cones cut by planes, surfaces of functions. */
class SurfaceNode extends Node {
  constructor(spec, ctx, scope) {
    super({ ...spec, defaultColor: '#4C7BD9', doubleSided: spec.doubleSided ?? true }, ctx, scope);
    this.fx = new Num(spec.x ?? 'u', 0, ctx); this.fy = new Num(spec.y ?? 'v', 0, ctx); this.fz = new Num(spec.z ?? 0, 0, ctx);
    const ur = spec.uRange || [0, 1], vr = spec.vRange || [0, 1];
    this.ur = [new Num(ur[0], 0, ctx), new Num(ur[1], 1, ctx)];
    this.vr = [new Num(vr[0], 0, ctx), new Num(vr[1], 1, ctx)];
    const seg = Array.isArray(spec.segments) ? spec.segments : [spec.segments ?? 48, spec.segments ?? 24];
    this.nu = Math.max(2, Math.min(Math.round(seg[0]) || 48, 160));
    this.nv = Math.max(2, Math.min(Math.round(seg[1] ?? seg[0]) || 24, 160));
    const dyn = (n) => [...n.c.names].some((x) => x !== 'u' && x !== 'v' && x !== 'n' && !ctx.locals.has(x));
    this.dynamic = [this.fx, this.fy, this.fz, ...this.ur, ...this.vr].some(dyn);
    this.local = Object.create(scope);
    this.geo = new THREE.BufferGeometry();
    const nu = this.nu, nv = this.nv;
    this.pos = new Float32Array((nu + 1) * (nv + 1) * 3);
    this.geo.setAttribute('position', new THREE.BufferAttribute(this.pos, 3));
    const idx = [];
    for (let i = 0; i < nu; i++) for (let j = 0; j < nv; j++) {
      const a = i * (nv + 1) + j, b = a + nv + 1;
      idx.push(a, b, a + 1, b, b + 1, a + 1);
    }
    this.geo.setIndex(idx);
    this.mesh = new THREE.Mesh(this.geo, this.material());
    this.object.add(this.mesh);
    this.finish();
    this.rebuild();
  }
  rebuild() {
    const s = this.scope, L = this.local, nu = this.nu, nv = this.nv, p = this.pos;
    const u0 = this.ur[0].get(s), u1 = this.ur[1].get(s), v0 = this.vr[0].get(s), v1 = this.vr[1].get(s);
    let k = 0, lx = 0, ly = 0, lz = 0;
    for (let i = 0; i <= nu; i++) {
      L.u = u0 + (u1 - u0) * i / nu;
      for (let j = 0; j <= nv; j++) {
        L.v = v0 + (v1 - v0) * j / nv;
        const x = this.fx.get(L), y = this.fy.get(L), z = this.fz.get(L);
        if (isFinite(x) && isFinite(y) && isFinite(z)) { lx = x; ly = y; lz = z; }
        p[k++] = lx; p[k++] = ly; p[k++] = lz; // a non-finite point repeats the last good one
      }
    }
    this.geo.attributes.position.needsUpdate = true;
    this.geo.computeVertexNormals();
    this.geo.computeBoundingSphere();
  }
  update(dt, force) {
    super.update(dt, force);
    if (this.dynamic && (this.ctx.frameChanged || force)) this.rebuild();
  }
}

/** A solid rod between two points or objects (chemical bonds, edges, axles); `order` 2–3 draws double/triple bonds. */
class RodNode extends Node {
  constructor(spec, ctx, scope) {
    super({ ...spec, defaultColor: '#C9D3DE' }, ctx, scope);
    this.fromRef = typeof spec.from === 'string' ? spec.from : null;
    this.from = this.fromRef ? null : new Vec(spec.from ?? [0, 0, 0], [0, 0, 0], ctx);
    this.toRef = typeof spec.to === 'string' ? spec.to : null;
    this.to = this.toRef ? null : new Vec(spec.to ?? [1, 0, 0], [1, 0, 0], ctx);
    this.radius = new Num(spec.radius, 0.05, ctx);
    this.order = Math.max(1, Math.min(Math.round(Number(spec.order) || 1), 3));
    const mat = this.material();
    this.inner = new THREE.Group();
    this.rods = [];
    for (let k = 0; k < this.order; k++) {
      const m = new THREE.Mesh(new THREE.CylinderGeometry(1, 1, 1, 14).translate(0, 0.5, 0), mat);
      this.rods.push(m); this.inner.add(m);
    }
    this.object.add(this.inner);
    this.late = !!(this.fromRef || this.toRef);
    this.position = new Vec([0, 0, 0], [0, 0, 0], ctx);
    this.finish();
  }
  update(dt, force) {
    super.update(dt, force);
    const s = this.scope;
    const from = this.fromRef ? (this.ctx.byId.get(this.fromRef)?.worldPosition(tmpV) ?? tmpV.set(0, 0, 0)) : this.from.get(s, tmpV);
    const to = this.toRef ? (this.ctx.byId.get(this.toRef)?.worldPosition(tmpV2) ?? tmpV2.copy(from)) : this.to.get(s, tmpV2);
    const vec = to.sub(from);
    const len = vec.length();
    this.inner.position.copy(from);
    if (!(len > 1e-4) || !isFinite(len)) { this.inner.visible = false; return; }
    this.inner.visible = true;
    this.inner.quaternion.setFromUnitVectors(Y_AXIS, vec.clone().normalize());
    const r = this.radius.get(s), rr = this.order > 1 ? r * 0.72 : r, gap = r * 1.7;
    this.rods.forEach((m, k) => {
      m.position.set((k - (this.order - 1) / 2) * gap * 2, 0, 0);
      m.scale.set(rr, len, rr);
    });
    if (this.labelObj) this.labelObj.position.copy(from).addScaledVector(vec, 0.5).add(tmpV.set(0, 0.2, 0));
  }
}

const TYPES = {
  box: MeshNode, sphere: MeshNode, cylinder: MeshNode, cone: MeshNode, torus: MeshNode, plane: MeshNode, disc: MeshNode, ring: MeshNode,
  arrow: ArrowNode, line: LineNode, curve: LineNode, tube: TubeNode, trail: TrailNode, particles: ParticlesNode,
  text: TextNode, label: TextNode, plot: PlotNode, model: ModelNode, group: GroupNode, repeat: RepeatNode,
  surface: SurfaceNode, rod: RodNode,
};

export const SUPPORTED_TYPES = Object.keys(TYPES);

/** The scene runtime. */
export class SceneRuntime {
  constructor(container, { onError, onWarn, assetBase, preserve } = {}) {
    this.container = container;
    this.onError = onError || ((m) => console.warn(m));
    this.onWarn = onWarn || ((m) => console.warn(m));
    this.warnings = [];
    this.assetBase = assetBase || '';
    this.errors = [];
    this.byId = new Map();
    this.lineMaterials = [];
    this.trails = [];
    this.locals = new Set();
    this.highlight = new Set();
    this.nodes = [];
    this.playing = true;
    this.speed = 1;
    this.clock = 0;
    this.dirty = true;
    this.frameChanged = true;

    this.renderer = new THREE.WebGLRenderer({ antialias: true, alpha: false, powerPreference: 'high-performance', preserveDrawingBuffer: !!preserve });
    this.renderer.setPixelRatio(Math.min(window.devicePixelRatio || 1, 2));
    this.renderer.toneMapping = THREE.ACESFilmicToneMapping;
    this.renderer.toneMappingExposure = 1.05;
    container.appendChild(this.renderer.domElement);
    this.labels = new CSS2DRenderer();
    this.labels.domElement.className = 'qs-labels';
    container.appendChild(this.labels.domElement);

    this.three = new THREE.Scene();
    this.camera = new THREE.PerspectiveCamera(45, 1, 0.05, 2000);
    this.controls = new OrbitControls(this.camera, this.renderer.domElement);
    this.controls.enableDamping = true;
    this.controls.dampingFactor = 0.08;
    this.controls.addEventListener('change', () => { this.dirty = true; });
    this.raycaster = new THREE.Raycaster();
    this._setupPicking();
    this.resize();
    window.addEventListener('resize', () => this.resize());
  }

  error(msg) { this.errors.push(msg); this.onError(msg); }
  /** Authoring problems that do not stop the scene (shown to authors, not to students). */
  warn(msg) { this.warnings.push(msg); this.onWarn(msg); }
  /** Moves the visual centre of the 3D view up by `px` pixels (to keep it clear of bottom panels). */
  setViewShift(px, pxX = 0) {
    if (Math.abs((this.viewShift || 0) - px) < 2 && Math.abs((this.viewShiftX || 0) - pxX) < 2) return;
    this.viewShift = px; this.viewShiftX = pxX; this.resize();
  }
  isLocal(scope, name) { return this.locals.has(name); }

  resolveAsset(p) {
    if (typeof p !== 'string' || !p || p.startsWith('/') || p.includes('..') || /^[a-z]+:/i.test(p)) return null;
    return this.assetBase + p;
  }

  resize() {
    const w = this.container.clientWidth || window.innerWidth, h = this.container.clientHeight || window.innerHeight;
    this.renderer.setSize(w, h);
    this.labels.setSize(w, h);
    // Scenes are framed on a portrait phone (about 0.49 wide per unit of height). When the free area is wider
    // (landscape, tablets) the same vertical field of view would draw everything small, so zoom in gently:
    // up to 1.33×, and never more than the free height allows for content that fills ~60 % of a portrait screen.
    const freeW = Math.max(1, w - 2 * Math.abs(this.viewShiftX || 0)), freeH = Math.max(1, h - 2 * Math.abs(this.viewShift || 0));
    this.fitZoom = Math.min(1.33, Math.max(1, Math.min(freeW / (0.49 * h), freeH / (0.62 * h))));
    if (this.camera.isOrthographicCamera) {
      const hh = (this.orthoHalf || 5) / this.fitZoom;
      Object.assign(this.camera, { left: -hh * w / h, right: hh * w / h, top: hh, bottom: -hh });
    } else { this.camera.aspect = w / h; this.camera.zoom = this.fitZoom; }
    if (this.viewShift || this.viewShiftX) this.camera.setViewOffset(w, h, this.viewShiftX || 0, this.viewShift || 0, w, h); else this.camera.clearViewOffset();
    this.camera.updateProjectionMatrix();
    for (const m of this.lineMaterials) m.resolution.set(w, h);
    this.dirty = true;
  }

  build(spec, scope) {
    if (!spec || typeof spec !== 'object') return null;
    const Cls = TYPES[spec.type];
    if (!Cls) { this.error(`نوع كائن غير مدعوم: ${spec.type}`); return null; }
    try { return new Cls(spec, this, scope); } catch (e) { this.error(`خطأ في الكائن ${spec.id || spec.type}: ${e.message}`); return null; }
  }

  load(doc) {
    this.doc = doc;
    const env = doc.environment || {};
    this.three.background = new THREE.Color(env.background || '#0E1626');
    if (env.fog) this.three.fog = new THREE.Fog(this.three.background, env.fog[0] ?? 20, env.fog[1] ?? 60);
    this._lights(env.light || 'studio');
    if (env.grid) {
      const size = typeof env.grid === 'number' ? env.grid : 20;
      const g = new THREE.GridHelper(size, size, 0x3a4a63, 0x223047);
      g.material.transparent = true; g.material.opacity = 0.65;
      this.three.add(g);
    }
    if (env.axes) {
      const len = typeof env.axes === 'number' ? env.axes : 3;
      this.three.add(new THREE.AxesHelper(len));
    }
    // global scope
    this.G = { t: 0, dt: 0 };
    this.usedNames = new Set();
    this.params = (doc.params || []).filter((p) => p && p.id);
    const reserved = new Set(['t', 'dt', ...BUILTIN_CONSTS]);
    for (const k of [...this.params.map((p) => p.id), ...Object.keys(doc.vars || {})]) {
      if (reserved.has(k)) this.warn(`الاسم «${k}» محجوز (pi أو e أو deg أو tau أو t أو dt) ولا يصلح اسماً لمعامل أو متغير؛ غيّره.`);
    }
    for (const p of this.params) this.G[p.id] = Number(p.value ?? p.min ?? 0);
    this.vars = Object.entries(doc.vars || {}).map(([k, v]) => { try { return [k, compile(v)]; } catch (e) { this.error(`متغير ${k}: ${e.message}`); return [k, compile(0)]; } });
    this._evalVars();
    const tm = doc.time || {};
    this.playing = tm.autoplay !== false;
    this.speed = Number(tm.speed ?? 1);
    this.loopExpr = tm.loop !== undefined ? (() => { try { return compile(tm.loop); } catch (e) { this.error(e.message); return null; } })() : null;
    this.maxT = tm.max !== undefined ? compile(tm.max) : null;
    this.root = new THREE.Group();
    this.three.add(this.root);
    for (const o of doc.objects || []) {
      const n = this.build(o, this.G);
      if (n) { this.nodes.push(n); this.root.add(n.object); }
    }
    this.lateNodes = [];
    const collectLate = (list) => { for (const n of list) { if (n.late) this.lateNodes.push(n); collectLate(n.children); if (n.items) collectLate(n.items); } };
    collectLate(this.nodes);
    this.readouts = (doc.readouts || []).map((r) => {
      try { return { ...r, c: compile(r.expr), vc: r.visible !== undefined ? compile(r.visible) : null }; } catch (e) { this.error(e.message); return null; }
    }).filter(Boolean);
    // Names an expression reads but nothing defines evaluate to NaN: report them to the author.
    const known = new Set([...Object.keys(this.G), 'u', 'v', 'x', 'i', 'n', ...this.locals]);
    const used = new Set(this.usedNames);
    for (const c of [...this.vars.map((v) => v[1]), ...this.readouts.flatMap((r) => [r.c, r.vc]), this.loopExpr, this.maxT]) if (c) for (const n of c.names) used.add(n);
    const unknown = [...used].filter((n) => !known.has(n));
    if (unknown.length) this.warn(`أسماء غير معرّفة في التعبيرات (قيمتها NaN): ${unknown.join('، ')}`);
    this.setCamera(doc.camera, true);
  }

  _lights(kind) {
    const hemi = new THREE.HemisphereLight(0xffffff, 0x2a3550, kind === 'night' ? 0.55 : kind === 'soft' ? 1.6 : 1.1);
    this.three.add(hemi);
    const key = new THREE.DirectionalLight(0xfff4e0, kind === 'soft' ? 0.8 : kind === 'night' ? 0.9 : 1.7);
    key.position.set(6, 10, 8);
    this.three.add(key);
    const rim = new THREE.DirectionalLight(0x9cc8ff, 0.6);
    rim.position.set(-8, 4, -6);
    this.three.add(rim);
  }

  setCamera(cam, instant) {
    let pos, target;
    if (cam && Array.isArray(cam.position)) {
      pos = new THREE.Vector3(...cam.position.map(Number));
      target = new THREE.Vector3(...(cam.target || [0, 0, 0]).map(Number));
    } else {
      const box = new THREE.Box3().setFromObject(this.root);
      if (box.isEmpty()) box.set(new THREE.Vector3(-2, -2, -2), new THREE.Vector3(2, 2, 2));
      const c = box.getCenter(new THREE.Vector3()), sz = box.getSize(new THREE.Vector3()).length();
      target = c; pos = c.clone().add(new THREE.Vector3(0.55, 0.45, 1).normalize().multiplyScalar(sz * 1.25 + 1));
    }
    if (cam?.type === 'orthographic' && !this.camera.isOrthographicCamera) {
      this.camera = new THREE.OrthographicCamera(-1, 1, 1, -1, 0.05, 2000);
      this.controls.object = this.camera;
    }
    if (this.camera.isOrthographicCamera) {
      // frame the same height a 45° perspective camera would see at the target distance
      this.orthoHalf = Math.max(0.5, pos.distanceTo(target) * Math.tan(((cam?.fov ?? 45) * Math.PI) / 360));
      this.camera.zoom = Number(cam?.zoom ?? this.camera.zoom ?? 1) || 1;
      this.resize();
    } else if (cam?.fov) { this.camera.fov = cam.fov; this.camera.updateProjectionMatrix(); }
    this.controls.autoRotate = !!cam?.autoRotate;
    this.controls.autoRotateSpeed = 0.8;
    if (!this.homeCam) this.homeCam = { pos: pos.clone(), target: target.clone(), zoom: cam?.zoom };
    if (instant) { this.camera.position.copy(pos); this.controls.target.copy(target); this.controls.update(); }
    else this.camTween = { from: this.camera.position.clone(), fromT: this.controls.target.clone(), to: pos, toT: target, k: 0 };
    this.dirty = true;
  }

  resetView() { if (this.homeCam) this.setCamera({ position: this.homeCam.pos.toArray(), target: this.homeCam.target.toArray(), fov: this.doc.camera?.fov, zoom: this.homeCam.zoom ?? 1 }, false); }

  setParam(id, v) {
    this.G[id] = Number(v);
    this.clearTrails();
    this.frameChanged = true; this.dirty = true;
  }

  setTime(t) { this.G.t = Number(t) || 0; this.clearTrails(); this.frameChanged = true; this.dirty = true; }
  clearTrails() { for (const tr of this.trails) tr.clear(); }

  _evalVars() { for (const [k, c] of this.vars) this.G[k] = c.fn(this.G); }

  step(dtReal) {
    const dt = Math.max(0, Math.min(dtReal || 0, 0.05));
    this.clock += dt;
    let changed = this.frameChanged;
    if (this.playing) {
      let t = this.G.t + dt * this.speed;
      this._evalVars();
      const L = this.loopExpr ? this.loopExpr.fn(this.G) : 0;
      if (L > 0 && t > L) { t = t % L; this.clearTrails(); }
      const M = this.maxT ? this.maxT.fn(this.G) : Infinity;
      if (t >= M) { t = M; this.playing = false; this.onPlayState?.(false); }
      this.G.t = t; this.G.dt = dt * this.speed;
      changed = true;
    }
    if (this.camTween) {
      const tw = this.camTween; tw.k = Math.min(1, tw.k + dt / 0.8);
      const e = tw.k < 0.5 ? 2 * tw.k * tw.k : 1 - Math.pow(-2 * tw.k + 2, 2) / 2;
      this.camera.position.lerpVectors(tw.from, tw.to, e); this.controls.target.lerpVectors(tw.fromT, tw.toT, e);
      if (tw.k >= 1) this.camTween = null;
      this.dirty = true;
    }
    if (changed) {
      this._evalVars();
      this.frameChanged = true;
      for (const n of this.nodes) n.update(dt, false);
      for (const n of this.lateNodes) if (n.late) n.update(dt, false);
      this.dirty = true;
    }
    const hlActive = this.highlight.size > 0;
    if (hlActive || this._hlActive) { for (const n of this.nodes) n.applyHighlight(false); this.dirty = true; }
    this._hlActive = hlActive;
    this.frameChanged = false;
    this.controls.update();
    if (this.dirty || this.controls.autoRotate) {
      this.renderer.render(this.three, this.camera);
      this.labels.render(this.three, this.camera);
      this.dirty = false;
    }
  }

  readoutValues() {
    return this.readouts.map((r) => ({ label: r.label, unit: r.unit, digits: r.digits, value: r.c.fn(this.G), visible: r.vc ? !!r.vc.fn(this.G) : true }));
  }

  _setupPicking() {
    const el = this.renderer.domElement;
    let down = null;
    el.addEventListener('pointerdown', (e) => { down = { x: e.clientX, y: e.clientY }; });
    el.addEventListener('pointerup', (e) => {
      if (!down || Math.hypot(e.clientX - down.x, e.clientY - down.y) > 8) { down = null; return; }
      down = null;
      const r = el.getBoundingClientRect();
      const ndc = new THREE.Vector2(((e.clientX - r.left) / r.width) * 2 - 1, -((e.clientY - r.top) / r.height) * 2 + 1);
      this.raycaster.setFromCamera(ndc, this.camera);
      const hits = this.raycaster.intersectObjects(this.root.children, true);
      const hit = hits.find((h) => h.object.userData.info && h.object.visible);
      this.onPick?.(hit ? { info: hit.object.userData.info, title: hit.object.userData.infoTitle } : null, e.clientX, e.clientY);
    });
  }
}

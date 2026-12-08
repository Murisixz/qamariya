// SPDX-License-Identifier: GPL-3.0-or-later
// Entry point of the QScene viewer page (used inside the Android WebView and in desktop previews).
import { SceneRuntime } from './runtime.js';
import { Overlay } from './ui.js';

const qs = new URLSearchParams(location.search);
const host = window.QamariyaHost ? {
  event: (type, data) => { try { window.QamariyaHost.onEvent(type, JSON.stringify(data || {})); } catch (e) { /* ignore */ } },
} : { event: (type, data) => console.log('[qscene]', type, JSON.stringify(data || {})) };

let rt = null;
let raf = 0;

function fatal(msg) {
  const el = document.getElementById('fatal');
  el.hidden = false;
  el.querySelector('p').textContent = msg;
  host.event('error', { message: msg });
}

function webglAvailable() {
  try {
    const c = document.createElement('canvas');
    return !!(window.WebGLRenderingContext && (c.getContext('webgl2') || c.getContext('webgl')));
  } catch (e) { return false; }
}

function start(doc, base) {
  if (!doc || doc.format !== 'qscene') { fatal('ملف المشهد غير صالح: يجب أن يحتوي على "format": "qscene".'); return; }
  if (!webglAvailable()) { fatal('هذا الجهاز لا يدعم الرسوميات ثلاثية الأبعاد (WebGL).'); return; }
  const stage = document.getElementById('stage');
  rt = new SceneRuntime(stage, { assetBase: base || '', preserve: qs.get('shot') === '1', onError: (m) => { overlay?.addError(m); host.event('warning', { message: m }); }, onWarn: (m) => host.event('warning', { message: m }) });
  let overlay = null;
  try {
    rt.load(doc);
  } catch (e) {
    fatal(`تعذّر بناء المشهد: ${e.message}`);
    return;
  }
  overlay = new Overlay(document.getElementById('ui'), rt, { digits: qs.get('digits') || 'eastern', host });
  if (qs.get('ui') === '0') document.getElementById('ui').hidden = true;
  if (qs.has('t')) {
    // Deterministic still frame (posters, screenshots): simulate up to time t, then pause.
    const target = Number(qs.get('t')) || 0;
    rt.playing = true;
    for (let k = 0; k < Math.ceil(target / 0.02); k++) rt.step(0.02);
    rt.playing = false;
    overlay.fitView?.();
  }
  let last = performance.now();
  const loop = (now) => {
    raf = requestAnimationFrame(loop);
    rt.step(Math.max(0, now - last) / 1000);
    last = now;
    overlay.tick?.(now);
  };
  raf = requestAnimationFrame(loop);
  document.addEventListener('visibilitychange', () => {
    if (document.hidden) { cancelAnimationFrame(raf); raf = 0; } else if (!raf) { last = performance.now(); raf = requestAnimationFrame(loop); }
  });
  window.__qsReady = true;
  host.event('ready', { title: doc.title || '', errors: rt.errors.length, warnings: rt.warnings.length });
}

window.QScene = {
  /** Called by the host app with a parsed scene object and the base URL for package assets. */
  load(doc, base) { if (typeof doc === 'string') doc = JSON.parse(doc); start(doc, base); },
  setPlaying(p) { if (rt) { rt.playing = !!p; rt.dirty = true; } },
  get runtime() { return rt; },
};

const src = qs.get('src');
if (src) {
  const base = qs.get('base') ?? src.replace(/scenes\/[^/]*$/, '');
  fetch(src).then((r) => { if (!r.ok) throw new Error(`HTTP ${r.status}`); return r.json(); })
    .then((doc) => start(doc, base))
    .catch((e) => fatal(`تعذّر قراءة ملف المشهد (${src}): ${e.message}`));
} else {
  host.event('waiting', {});
}

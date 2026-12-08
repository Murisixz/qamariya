// SPDX-License-Identifier: GPL-3.0-or-later
// Arabic-first, right-to-left control overlay for QScene.

const EASTERN = '٠١٢٣٤٥٦٧٨٩';
const GREEK = {
  alpha: 'α', beta: 'β', gamma: 'γ', delta: 'δ', epsilon: 'ε', varepsilon: 'ε', theta: 'θ', lambda: 'λ', mu: 'μ', nu: 'ν',
  pi: 'π', rho: 'ρ', sigma: 'σ', tau: 'τ', phi: 'φ', varphi: 'φ', omega: 'ω', Delta: 'Δ', Omega: 'Ω', Phi: 'Φ', Sigma: 'Σ',
  Lambda: 'Λ', Pi: 'Π', Gamma: 'Γ', Theta: 'Θ', Psi: 'Ψ', psi: 'ψ', chi: 'χ', eta: 'η', zeta: 'ζ', kappa: 'κ', xi: 'ξ',
  times: '×', cdot: '·', div: '÷', pm: '±', mp: '∓', approx: '≈', neq: '≠', ne: '≠', leq: '≤', le: '≤', geq: '≥', ge: '≥',
  infty: '∞', to: '→', rightarrow: '→', leftarrow: '←', Rightarrow: '⇒', propto: '∝', degree: '°', circ: '°', partial: '∂',
  sum: 'Σ', int: '∫', prime: '′', hbar: 'ħ', ll: '≪', gg: '≫', nabla: '∇', ',': ' ', ';': ' ', quad: '  ', qquad: '    ',
  in: '∈', notin: '∉', ni: '∋', subset: '⊂', supset: '⊃', subseteq: '⊆', supseteq: '⊇', cap: '∩', cup: '∪', emptyset: '∅',
  varnothing: '∅', setminus: '∖', angle: '∠', perp: '⊥', parallel: '∥', triangle: '△', cong: '≅', sim: '∼', equiv: '≡',
  therefore: '∴', because: '∵', Leftrightarrow: '⇔', iff: '⇔', implies: '⇒', Leftarrow: '⇐', leftrightarrow: '↔',
  longrightarrow: '⟶', longleftarrow: '⟵', rightleftharpoons: '⇌', leftrightharpoons: '⇋', uparrow: '↑', downarrow: '↓',
  mapsto: '↦', ldots: '…', cdots: '⋯', dots: '…', lim: 'lim', sin: 'sin', cos: 'cos', tan: 'tan', ln: 'ln', log: 'log',
  mid: '|', ' ': ' ', '!': '',
  // same set as the app's QMath, so a formula renders alike in lessons and in scenes
  vartheta: 'ϑ', iota: 'ι', upsilon: 'υ', Xi: 'Ξ', Upsilon: 'Υ', ell: 'ℓ', forall: '∀', exists: '∃', star: '⋆', ast: '∗',
  bullet: '•', lvert: '|', rvert: '|', square: '□', prod: '∏', bigcup: '⋃', bigcap: '⋂', aleph: 'ℵ', Box: '□',
  blacksquare: '■', checkmark: '✓', dagger: '†', measuredangle: '∡', sphericalangle: '∢', smallint: '∫', simeq: '≃',
  neg: '¬', land: '∧', lor: '∨', oplus: '⊕', otimes: '⊗', odot: '⊙', wedge: '∧', vee: '∨', Longrightarrow: '⟹',
  Longleftarrow: '⟸', gets: '←', longleftrightarrow: '⟷', Longleftrightarrow: '⟺', nearrow: '↗', searrow: '↘',
  nsubseteq: '⊈', nmid: '∤', nparallel: '∦', asymp: '≍', doteq: '≐', lessgtr: '≶', leqslant: '≤', geqslant: '≥',
  nless: '≮', ngtr: '≯',
};
/** Arrows are written in their logical direction; right-to-left formulas show them mirrored (the browser
 *  mirrors < > ∈ ⊂ by itself, but not arrows). */
const RTL_ARROWS = { '→': '←', '←': '→', '⇒': '⇐', '⇐': '⇒', '⟶': '⟵', '⟵': '⟶', '⟹': '⟸', '⟸': '⟹', '⇌': '⇋', '⇋': '⇌', '↦': '↤', '↗': '↖', '↘': '↙' };

const RTL_ARROW_RE = new RegExp(`[${Object.keys(RTL_ARROWS).join('')}]`, 'gu');

export function toDigits(str, mode) {
  if (mode !== 'eastern') return str;
  return String(str).replace(/[0-9]/g, (d) => EASTERN[+d]).replace(/\./g, '٫');
}

/** Numbers read left to right with the minus sign on the left, as the textbooks print them (−٢ ، ٣),
 *  even inside right-to-left panels: a left-to-right isolate around a true minus sign. */
function ltrNumber(s) { return `<span class="qs-num" dir="ltr">${String(s).replace(/^-/, '−').replace(/<sup>-/, '<sup>−')}</span>`; }

function esc(s) { return String(s).replace(/[&<>"]/g, (c) => ({ '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;' }[c])); }

/** A formula is right-to-left when it has an Arabic letter or digit outside reaction conditions over arrows. */
export function isRtlMath(tex) {
  let s = String(tex), out = '', i = 0;
  while (i < s.length) {
    const m = /^\\x[A-Za-z]+/.exec(s.slice(i));
    if (!m) { out += s[i++]; continue; }
    i += m[0].length;
    for (const [open, close] of [['[', ']'], ['{', '}']]) {
      while (s[i] === ' ') i++;
      if (s[i] !== open) continue;
      let depth = 0;
      while (i < s.length) {
        const c = s[i++];
        if (c === '{' || (open === '[' && c === '[')) depth++;
        if (c === '}' || (open === '[' && c === ']')) depth--;
        if (depth === 0) break;
      }
    }
  }
  return /[\u0621-\u064A\u0660-\u0669\u06F0-\u06F9]/.test(out);
}

/** Minimal QMath → HTML for short inline formulas inside scene text. */
export function mathToHtml(tex, rtl = false) {
  let s = esc(tex).replace(/\\(?:left|right)(?![A-Za-z])\.?/g, '').replace(/\\(?:displaystyle|limits|nolimits)/g, '');
  // literal set braces \{ \} (\lbrace \rbrace) survive the grouping-brace passes as placeholders
  s = s.replace(/\\(?:\{|lbrace(?![A-Za-z]))/g, '').replace(/\\(?:\}|rbrace(?![A-Za-z]))/g, '');
  for (let k = 0; k < 4; k++) {
    s = s.replace(/\{\}/g, '');
    s = s.replace(/\\[dt]?binom\{([^{}]*)\}\{([^{}]*)\}/g, '(<span class="fr nb"><span>$1</span><span>$2</span></span>)');
    s = s.replace(/\\fact\{([^{}]*)\}/g, '<span class="fact">$1</span>');
    s = s.replace(/\\(?:underset)\{([^{}]*)\}\{([^{}]*)\}/g, '$2<sub>$1</sub>');
    s = s.replace(/\\(?:overset|stackrel)\{([^{}]*)\}\{([^{}]*)\}/g, '$2<sup>$1</sup>');
    s = s.replace(/\\x(rightarrow|leftarrow|rightleftharpoons)(?:\[([^\]]*)\])?\{([^{}]*)\}/g,
      (m, a, under, over) => `<span class="fr nb xa"><span>${over}</span><span>${{ rightarrow: '⟶', leftarrow: '⟵', rightleftharpoons: '⇌' }[a]}</span>${under ? `<span>${under}</span>` : ''}</span>`);
    s = s.replace(/\\frac\{([^{}]*)\}\{([^{}]*)\}/g, '<span class="fr"><span>$1</span><span>$2</span></span>');
    s = s.replace(/\\sqrt(?:\[([^\]]*)\])?\{([^{}]*)\}/g, (m, idx, body) => (idx ? `<sup class="rix">${idx}</sup>` : '') +
      `<span class="sq"><svg class="rad" viewBox="0 0 10 20" preserveAspectRatio="none" aria-hidden="true"><path d="M0.5 11.5 2.6 10.2 5.4 19.4 9.9 0.7"/></svg><span class="ov">${body}</span></span>`);
    // accents, drawn like the app's MathView: bar / segment, vector arrow (tip on the reading end), hat, dot
    s = s.replace(/\\(?:bar|overline|overleftrightarrow)\{([^{}]*)\}/g, '<span class="acc bar">$1</span>');
    s = s.replace(/\\(?:vec|overrightarrow)\{([^{}]*)\}/g, '<span class="acc vec"><svg class="arw" viewBox="0 0 24 8" preserveAspectRatio="none" aria-hidden="true"><path d="M1 4H22.6M18.6 1 22.6 4 18.6 7"/></svg>$1</span>');
    s = s.replace(/\\(?:hat|widehat)\{([^{}]*)\}/g, '<span class="acc hat">$1</span>');
    s = s.replace(/\\dot\{([^{}]*)\}/g, '<span class="acc dot">$1</span>');
    s = s.replace(/\\(?:overarc|overparen|wideparen)\{([^{}]*)\}/g, '<span class="acc arc"><svg class="arw" viewBox="0 0 24 8" preserveAspectRatio="none" aria-hidden="true"><path d="M1 7Q12 -2 23 7"/></svg>$1</span>');
    s = s.replace(/\\(?:text|mathrm|mathbf|operatorname)\{([^{}]*)\}/g, '$1');
    s = s.replace(/\^\{([^{}]*)\}/g, '<sup>$1</sup>').replace(/_\{([^{}]*)\}/g, '<sub>$1</sub>');
  }
  s = s.replace(/\^(\\[A-Za-z]+)/g, '<sup>$1</sup>').replace(/_(\\[A-Za-z]+)/g, '<sub>$1</sub>');
  s = s.replace(/\^([^\s\\<])/g, '<sup>$1</sup>').replace(/_([^\s\\<])/g, '<sub>$1</sub>');
  s = s.replace(/\\([A-Za-z]+|[,;! ])/g, (m, c) => GREEK[c] ?? c);
  if (rtl) s = s.replace(RTL_ARROW_RE, (c) => RTL_ARROWS[c]);
  return s.replace(/[{}]/g, '').replace(//g, '{').replace(//g, '}');
}

export function richToHtml(text) {
  if (!text) return '';
  const parts = String(text).split(/(?<!\\)\$/);
  // Like the app's RichText: ** and == toggle bold / highlight, and the state carries across formulas,
  // so «**الزاوية $هـ$ قائمة**» stays bold on both sides of the formula.
  let bold = false, hl = false;
  const wrap = (t) => (t ? (bold ? `<b>${hl ? `<mark>${t}</mark>` : t}</b>` : hl ? `<mark>${t}</mark>` : t) : '');
  return parts.map((p, i) => {
    // Same rule as the app's native renderer: any Arabic letter or digit makes the formula RTL.
    if (i % 2 === 1) {
      const rtl = isRtlMath(p);
      return wrap(`<span class="qs-math" dir="${rtl ? 'rtl' : 'ltr'}">${mathToHtml(p, rtl)}</span>`);
    }
    return p.replace(/\\\$/g, '$').split(/(\*\*|==)/).map((t) => {
      if (t === '**') { bold = !bold; return ''; }
      if (t === '==') { hl = !hl; return ''; }
      return wrap(esc(t).replace(/\n/g, '<br>'));
    }).join('');
  }).join('');
}

const ICONS = {
  play: '<svg viewBox="0 0 24 24"><path d="M8 5.5v13l10.5-6.5z"/></svg>',
  pause: '<svg viewBox="0 0 24 24"><path d="M7 5h3.6v14H7zm6.4 0H17v14h-3.6z"/></svg>',
  restart: '<svg viewBox="0 0 24 24"><path d="M12 5a7 7 0 1 1-6.6 4.7l1.9.7A5 5 0 1 0 12 7v3L7.5 6 12 2z"/></svg>',
  view: '<svg viewBox="0 0 24 24"><path d="M12 3 3 7.5v9L12 21l9-4.5v-9zm0 2.2 6.2 3.1L12 11.4 5.8 8.3zM5 9.9l6 3v6l-6-3zm8 9v-6l6-3v6z"/></svg>',
  sliders: '<svg viewBox="0 0 24 24"><path d="M4 7h9.2a2.5 2.5 0 0 0 4.6 0H20V5h-2.2a2.5 2.5 0 0 0-4.6 0H4zm0 10h2.2a2.5 2.5 0 0 0 4.6 0H20v-2h-9.2a2.5 2.5 0 0 0-4.6 0H4z"/></svg>',
  steps: '<svg viewBox="0 0 24 24"><path d="M5 4h14v2H5zm0 5h9v2H5zm0 5h14v2H5zm0 5h9v2H5z"/></svg>',
};

export class Overlay {
  constructor(root, rt, opts) {
    this.root = root; this.rt = rt; this.digits = opts.digits || 'eastern';
    this.host = opts.host;
    const doc = rt.doc;
    root.innerHTML = `
      <div class="qs-top"><div class="qs-readouts"></div><div class="qs-legend"></div><div class="qs-errors" hidden></div></div>
      <div class="qs-bottom">
        <div class="qs-info" hidden><button class="qs-x" aria-label="إغلاق">×</button><div class="qs-info-title"></div><div class="qs-info-body"></div></div>
        <div class="qs-steps" hidden>
          <div class="qs-step-head"><span class="qs-step-n"></span><span class="qs-step-title"></span></div>
          <div class="qs-step-text"></div>
          <div class="qs-step-nav"><button class="qs-btn-text qs-prev">السابق</button><div class="qs-dots"></div><button class="qs-btn-text qs-next primary">التالي</button></div>
        </div>
        <div class="qs-panel" hidden></div>
        <div class="qs-toolbar">
          <button class="qs-btn qs-play" aria-label="تشغيل/إيقاف"></button>
          <button class="qs-btn qs-restart" aria-label="إعادة من البداية">${ICONS.restart}</button>
          <button class="qs-btn qs-view" aria-label="إعادة ضبط المنظر">${ICONS.view}</button>
          <button class="qs-btn qs-speed" aria-label="سرعة التشغيل">×١</button>
          <span class="qs-spacer"></span>
          <button class="qs-btn qs-steps-btn" aria-label="الشرح الموجّه" hidden>${ICONS.steps}</button>
          <button class="qs-btn qs-params-btn" aria-label="عناصر التحكم" hidden>${ICONS.sliders}</button>
        </div>
      </div>`;
    this.$ = (s) => root.querySelector(s);
    this._toolbar();
    this._params(doc.params || []);
    this._legend(doc.legend || []);
    this._steps(doc.steps || []);
    this._readouts();
    this.openPanel(this.stepsData ? 'steps' : 'params');
    rt.onPick = (hit) => this.showInfo(hit);
    // Panel heights use --vh (1% of the real window height) rather than CSS vh, which some
    // embedded WebViews resolve against the wrong viewport.
    const setVh = () => { if (window.innerHeight > 0) document.documentElement.style.setProperty('--vh', `${window.innerHeight / 100}px`); };
    setVh(); window.addEventListener('resize', setVh);
    // Keep the 3D content centred in the area that panels leave free.
    if (window.ResizeObserver) {
      const ro = new ResizeObserver(() => this.fitView());
      ro.observe(this.$('.qs-bottom')); ro.observe(this.$('.qs-top'));
      window.addEventListener('resize', () => this.fitView());
    }
    rt.onPlayState = () => this._syncPlay();
    for (const e of rt.errors) this.addError(e);
  }

  num(v, digits = 2) {
    if (!isFinite(v)) return '—';
    const a = Math.abs(v);
    let s;
    if (a !== 0 && (a >= 1e5 || a < 1e-3)) {
      // at least 2 decimals in the mantissa (digits refers to plain numbers), at most 3
      const md = Math.min(Math.max(digits, 2), 3);
      let exp = Math.floor(Math.log10(a));
      let man = (v / Math.pow(10, exp)).toFixed(md);
      if (Math.abs(parseFloat(man)) >= 10) { exp += 1; man = (v / Math.pow(10, exp)).toFixed(md); }
      man = man.replace(/\.?0+$/, '');
      s = `${toDigits(man, this.digits)} × ${toDigits('10', this.digits)}<sup>${toDigits(String(exp), this.digits)}</sup>`;
      return ltrNumber(s);
    }
    s = v.toFixed(digits);
    if (digits > 0) s = s.replace(/\.?0+$/, '');
    return ltrNumber(toDigits(s === '-0' ? '0' : s, this.digits));
  }

  _toolbar() {
    const rt = this.rt;
    this.$('.qs-play').onclick = () => { rt.playing = !rt.playing; this._syncPlay(); rt.dirty = true; };
    this.$('.qs-restart').onclick = () => { rt.setTime(0); rt.playing = true; this._syncPlay(); };
    this.$('.qs-view').onclick = () => rt.resetView();
    const speeds = [1, 2, 0.5, 0.25];
    let si = Math.max(0, speeds.indexOf(rt.speed));
    const sp = this.$('.qs-speed');
    const showSpeed = () => { sp.textContent = `×${toDigits(String(speeds[si]).replace('0.', '.'), this.digits)}`; };
    if (!speeds.includes(rt.speed)) { speeds.unshift(rt.speed); si = 0; }
    sp.onclick = () => { si = (si + 1) % speeds.length; rt.speed = speeds[si]; showSpeed(); };
    showSpeed();
    this._syncPlay();
  }

  fitView() {
    const W = window.innerWidth, H = window.innerHeight;
    if (W >= 900 || W > H * 1.3) {
      // wide screens: the panels sit at the left, so centre the scene in the remaining width
      const side = [this.$('.qs-panel'), this.$('.qs-steps')].some((e) => e && !e.hidden && e.offsetHeight > 0);
      // centre the view in the area below the readouts (they sit over the 3D view, beside the side panel)
      const top = this.$('.qs-top'), ht = top && top.offsetHeight > 0 ? top.offsetHeight + 10 : 0;
      this.rt.setViewShift(-Math.min(ht, H * 0.3) / 2, side ? -(this.$('.qs-bottom').offsetWidth + 10) / 2 : 0);
      return;
    }
    const hb = this.$('.qs-bottom').offsetHeight, ht = this.$('.qs-top').offsetHeight + 10;
    const c = ht + (H - ht - hb) / 2;
    this.rt.setViewShift(Math.max(0, Math.min(H * 0.32, H / 2 - c)));
  }

  /** Only one of the two big panels is open at a time on phones. */
  openPanel(which) {
    const panel = this.$('.qs-panel'), steps = this.$('.qs-steps');
    const pb = this.$('.qs-params-btn'), sb = this.$('.qs-steps-btn');
    const showP = which === 'params' && !!this.inputs;
    const showS = which === 'steps' && !!this.stepsData;
    panel.hidden = !showP; pb.classList.toggle('on', showP);
    steps.hidden = !showS; sb.classList.toggle('on', showS);
    if (!showS) this.rt.highlight.clear();
    this.rt.dirty = true;
  }

  _syncPlay() { this.$('.qs-play').innerHTML = this.rt.playing ? ICONS.pause : ICONS.play; }

  _params(params) {
    if (!params.length) return;
    const panel = this.$('.qs-panel');
    const btn = this.$('.qs-params-btn');
    btn.hidden = false;
    btn.onclick = () => this.openPanel(panel.hidden ? 'params' : null);
    this.inputs = {};
    for (const p of params) {
      const row = document.createElement('div');
      row.className = 'qs-param';
      const unit = p.unit ? `<span class="u">${esc(p.unit)}</span>` : '';
      if (p.type === 'toggle') {
        row.innerHTML = `<label class="qs-toggle"><input type="checkbox"><span class="track"><span class="knob"></span></span><span class="l">${esc(p.label || p.id)}</span></label>`;
        const inp = row.querySelector('input');
        inp.checked = !!Number(p.value);
        inp.onchange = () => this.rt.setParam(p.id, inp.checked ? 1 : 0);
        this.inputs[p.id] = { set: (v) => { inp.checked = !!Number(v); } };
      } else if (p.type === 'choice') {
        row.innerHTML = `<div class="l">${esc(p.label || p.id)}</div><div class="qs-choices"></div>`;
        const box = row.querySelector('.qs-choices');
        const btns = (p.options || []).map((o) => {
          const b = document.createElement('button');
          b.className = 'qs-chip'; b.textContent = o.label;
          b.onclick = () => { this.rt.setParam(p.id, o.value); mark(o.value); };
          box.appendChild(b); return [b, o.value];
        });
        const mark = (v) => btns.forEach(([b, val]) => b.classList.toggle('on', Number(val) === Number(v)));
        mark(p.value);
        this.inputs[p.id] = { set: mark };
      } else {
        const min = Number(p.min ?? 0), max = Number(p.max ?? 1), step = Number(p.step ?? (max - min) / 100);
        row.innerHTML = `<div class="qs-param-head"><span class="l">${esc(p.label || p.id)}</span><span class="v"><b></b> ${unit}</span></div>
          <input type="range" min="${min}" max="${max}" step="${step}" value="${Number(p.value ?? min)}" dir="rtl">`;
        const inp = row.querySelector('input');
        const out = row.querySelector('.v b');
        const dec = Math.max(0, Math.min(4, (String(step).split('.')[1] || '').length));
        const show = () => { out.innerHTML = this.num(Number(inp.value), dec); };
        inp.oninput = () => { this.rt.setParam(p.id, inp.value); show(); };
        show();
        this.inputs[p.id] = { set: (v) => { inp.value = v; show(); } };
      }
      panel.appendChild(row);
    }
  }

  _legend(items) {
    const el = this.$('.qs-legend');
    el.innerHTML = items.map((i) => `<span><i style="background:${esc(i.color)}"></i>${esc(i.label)}</span>`).join('');
  }

  _readouts() {
    const box = this.$('.qs-readouts');
    const list = this.rt.readouts;
    if (!list.length) return;
    box.innerHTML = list.map((r) => `<div class="qs-chip-r"><span class="l">${esc(r.label)}</span><span class="v"></span></div>`).join('');
    const vals = box.querySelectorAll('.v'), chips = box.querySelectorAll('.qs-chip-r');
    let last = 0;
    this.tick = (now) => {
      if (now - last < 120) return; last = now;
      this.rt.readoutValues().forEach((r, k) => {
        if (chips[k].hidden === r.visible) chips[k].hidden = !r.visible;  // e.g. values that only apply to one mode
        if (r.visible) vals[k].innerHTML = `${this.num(r.value, r.digits ?? 2)} <span class="u">${esc(r.unit || '')}</span>`;
      });
    };
  }

  _steps(steps) {
    if (!steps.length) return;
    this.stepsData = steps; this.si = 0;
    const card = this.$('.qs-steps');
    const btn = this.$('.qs-steps-btn');
    btn.hidden = false;
    btn.onclick = () => { if (card.hidden) { this.openPanel('steps'); this.goStep(this.si); } else this.openPanel(null); };
    this.$('.qs-prev').onclick = () => this.goStep(Math.max(0, this.si - 1));
    this.$('.qs-next').onclick = () => { if (this.si < steps.length - 1) this.goStep(this.si + 1); else this.openPanel(this.inputs ? 'params' : null); };
    this.$('.qs-dots').innerHTML = steps.map(() => '<i></i>').join('');
    this.goStep(0, true);
  }

  goStep(k, initial) {
    const s = this.stepsData[k]; this.si = k;
    this.$('.qs-step-n').textContent = `${toDigits(String(k + 1), this.digits)}/${toDigits(String(this.stepsData.length), this.digits)}`;
    this.$('.qs-step-title').textContent = s.title || '';
    this.$('.qs-step-text').innerHTML = richToHtml(s.text || '');
    this.$('.qs-prev').disabled = k === 0;
    this.$('.qs-next').textContent = k === this.stepsData.length - 1 ? 'إنهاء' : 'التالي';
    this.$('.qs-dots').querySelectorAll('i').forEach((d, j) => d.classList.toggle('on', j === k));
    if (s.params) for (const [id, v] of Object.entries(s.params)) { this.rt.setParam(id, v); this.inputs?.[id]?.set(v); }
    if (s.time !== undefined) this.rt.setTime(s.time);
    if (s.playing !== undefined) { this.rt.playing = !!s.playing; this._syncPlay(); }
    if (s.camera) this.rt.setCamera(s.camera, !!initial);
    this.rt.highlight = new Set(s.highlight || []);
    this.rt.dirty = true;
  }

  showInfo(hit) {
    const box = this.$('.qs-info');
    if (!hit) { box.hidden = true; return; }
    this.$('.qs-info-title').textContent = hit.title || '';
    this.$('.qs-info-body').innerHTML = richToHtml(hit.info);
    box.hidden = false;
    this.$('.qs-x').onclick = () => { box.hidden = true; };
    this.host?.event?.('pick', { title: hit.title || '' });
  }

  addError(msg) {
    const el = this.$('.qs-errors');
    el.hidden = false;
    this.errCount = (this.errCount || 0) + 1;
    el.innerHTML = `<b>تنبيه:</b> ${toDigits(String(this.errCount), this.digits)} مشكلة في ملف المشهد. <small>${esc(msg)}</small>`;
  }
}

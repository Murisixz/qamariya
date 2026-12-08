// SPDX-License-Identifier: GPL-3.0-or-later
// QScene expression language: a small, safe arithmetic language compiled to closures.
// No eval / Function constructor is used; only whitelisted functions and names exist.

const FUNCS = {
  sin: Math.sin, cos: Math.cos, tan: Math.tan, asin: Math.asin, acos: Math.acos, atan: Math.atan,
  atan2: Math.atan2, sqrt: Math.sqrt, cbrt: Math.cbrt, abs: Math.abs, exp: Math.exp, log: Math.log,
  ln: Math.log, log10: Math.log10, log2: Math.log2, pow: Math.pow, min: Math.min, max: Math.max,
  floor: Math.floor, ceil: Math.ceil, round: Math.round, sign: Math.sign, hypot: Math.hypot,
  sinh: Math.sinh, cosh: Math.cosh, tanh: Math.tanh,
  clamp: (x, a, b) => Math.min(Math.max(x, a), b),
  lerp: (a, b, u) => a + (b - a) * u,
  mod: (a, b) => ((a % b) + b) % b,
  step: (edge, x) => (x < edge ? 0 : 1),
  smoothstep: (a, b, x) => { const u = Math.min(Math.max((x - a) / (b - a), 0), 1); return u * u * (3 - 2 * u); },
  fract: (x) => x - Math.floor(x),
  wave: (x) => { const f = x - Math.floor(x); return f < 0.5 ? 2 * f : 2 - 2 * f; },
  rand: (i) => { const s = Math.sin(i * 12.9898 + 78.233) * 43758.5453; return s - Math.floor(s); },
};
const CONSTS = { pi: Math.PI, e: Math.E, deg: Math.PI / 180, tau: Math.PI * 2 };

export class ExprError extends Error {
  constructor(msg, src) { super(`${msg} — «${src}»`); this.src = src; }
}

function tokenize(src) {
  const toks = [];
  let i = 0;
  const s = String(src);
  while (i < s.length) {
    const c = s[i];
    if (c === ' ' || c === '\t' || c === '\n') { i++; continue; }
    if ((c >= '0' && c <= '9') || (c === '.' && s[i + 1] >= '0' && s[i + 1] <= '9')) {
      const m = /^(\d*\.?\d+(?:[eE][+-]?\d+)?|\d+\.)/.exec(s.slice(i));
      toks.push({ t: 'num', v: parseFloat(m[0]) }); i += m[0].length; continue;
    }
    if (/[A-Za-z_]/.test(c)) {
      const m = /^[A-Za-z_][A-Za-z0-9_]*/.exec(s.slice(i));
      toks.push({ t: 'id', v: m[0] }); i += m[0].length; continue;
    }
    const two = s.slice(i, i + 2);
    if (['<=', '>=', '==', '!=', '&&', '||', '**'].includes(two)) { toks.push({ t: 'op', v: two === '**' ? '^' : two }); i += 2; continue; }
    if ('+-*/%^()<>!?:,'.includes(c)) { toks.push({ t: 'op', v: c }); i++; continue; }
    throw new ExprError(`رمز غير معروف '${c}'`, src);
  }
  toks.push({ t: 'end' });
  return toks;
}

// Pratt parser producing an AST: {k:'num'|'id'|'un'|'bin'|'tern'|'call', ...}
function parse(src) {
  const toks = tokenize(src);
  let p = 0;
  const peek = () => toks[p];
  const next = () => toks[p++];
  const expect = (v) => { const t = next(); if (t.v !== v) throw new ExprError(`متوقع '${v}'`, src); };
  const BP = { '||': 1, '&&': 2, '==': 3, '!=': 3, '<': 4, '>': 4, '<=': 4, '>=': 4, '+': 5, '-': 5, '*': 6, '/': 6, '%': 6, '^': 8 };

  function nud(t) {
    if (t.t === 'num') return { k: 'num', v: t.v };
    if (t.t === 'id') {
      if (peek().v === '(') {
        next();
        const args = [];
        if (peek().v !== ')') {
          for (;;) { args.push(expr(0)); if (peek().v === ',') { next(); continue; } break; }
        }
        expect(')');
        if (!FUNCS[t.v]) throw new ExprError(`دالة غير معروفة '${t.v}'`, src);
        return { k: 'call', f: t.v, args };
      }
      return { k: 'id', v: t.v };
    }
    if (t.v === '(') { const e = expr(0); expect(')'); return e; }
    if (t.v === '-' || t.v === '+' || t.v === '!') return { k: 'un', op: t.v, a: expr(7) };
    throw new ExprError('تعبير غير مكتمل', src);
  }
  function expr(rbp) {
    let left = nud(next());
    for (;;) {
      const t = peek();
      if (t.t !== 'op') break;
      if (t.v === '?') {
        if (rbp > 0) break;
        next(); const a = expr(0); expect(':'); const b = expr(0);
        left = { k: 'tern', c: left, a, b }; continue;
      }
      const bp = BP[t.v];
      if (bp === undefined || bp <= rbp) break;
      next();
      // ^ is right-associative
      left = { k: 'bin', op: t.v, a: left, b: expr(t.v === '^' ? bp - 1 : bp) };
    }
    return left;
  }
  const ast = expr(0);
  if (peek().t !== 'end') throw new ExprError('رموز زائدة في نهاية التعبير', src);
  return ast;
}

function compileAst(n, deps) {
  switch (n.k) {
    case 'num': { const v = n.v; return () => v; }
    case 'id': {
      const name = n.v;
      if (name in CONSTS && !deps.locals.has(name)) { const v = CONSTS[name]; return () => v; }
      deps.names.add(name);
      return (s) => { const v = s[name]; return v === undefined ? NaN : v; };
    }
    case 'un': {
      const a = compileAst(n.a, deps);
      if (n.op === '-') return (s) => -a(s);
      if (n.op === '!') return (s) => (a(s) ? 0 : 1);
      return a;
    }
    case 'tern': {
      const c = compileAst(n.c, deps), a = compileAst(n.a, deps), b = compileAst(n.b, deps);
      return (s) => (c(s) ? a(s) : b(s));
    }
    case 'call': {
      const f = FUNCS[n.f];
      const args = n.args.map((x) => compileAst(x, deps));
      if (args.length === 1) { const a0 = args[0]; return (s) => f(a0(s)); }
      if (args.length === 2) { const a0 = args[0], a1 = args[1]; return (s) => f(a0(s), a1(s)); }
      return (s) => f(...args.map((g) => g(s)));
    }
    case 'bin': {
      const a = compileAst(n.a, deps), b = compileAst(n.b, deps);
      switch (n.op) {
        case '+': return (s) => a(s) + b(s);
        case '-': return (s) => a(s) - b(s);
        case '*': return (s) => a(s) * b(s);
        case '/': return (s) => a(s) / b(s);
        case '%': return (s) => a(s) % b(s);
        case '^': return (s) => Math.pow(a(s), b(s));
        case '<': return (s) => (a(s) < b(s) ? 1 : 0);
        case '>': return (s) => (a(s) > b(s) ? 1 : 0);
        case '<=': return (s) => (a(s) <= b(s) ? 1 : 0);
        case '>=': return (s) => (a(s) >= b(s) ? 1 : 0);
        case '==': return (s) => (Math.abs(a(s) - b(s)) < 1e-9 ? 1 : 0);
        case '!=': return (s) => (Math.abs(a(s) - b(s)) >= 1e-9 ? 1 : 0);
        case '&&': return (s) => (a(s) && b(s) ? 1 : 0);
        case '||': return (s) => (a(s) || b(s) ? 1 : 0);
      }
    }
  }
  throw new Error('bad ast');
}

const cache = new Map();

/**
 * Compile a value (number | boolean | expression string) into {fn, names, constant}.
 * `fn(scope)` returns a number. `names` is the set of free identifiers it reads.
 */
export function compile(value) {
  if (typeof value === 'number') return { fn: () => value, names: new Set(), constant: true, value };
  if (typeof value === 'boolean') { const v = value ? 1 : 0; return { fn: () => v, names: new Set(), constant: true, value: v }; }
  if (typeof value !== 'string') throw new ExprError('قيمة غير صالحة', JSON.stringify(value));
  const key = value;
  if (cache.has(key)) return cache.get(key);
  const deps = { names: new Set(), locals: new Set() };
  const fn = compileAst(parse(value), deps);
  const res = { fn, names: deps.names, constant: deps.names.size === 0 };
  if (res.constant) { res.value = fn({}); }
  cache.set(key, res);
  return res;
}

export function isExprValue(v) { return typeof v === 'number' || typeof v === 'string' || typeof v === 'boolean'; }

export const BUILTIN_FUNCS = Object.keys(FUNCS);
export const BUILTIN_CONSTS = Object.keys(CONSTS);

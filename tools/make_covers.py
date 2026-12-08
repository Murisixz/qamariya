#!/usr/bin/env python3
# SPDX-License-Identifier: MIT
"""Qamariya series covers: a Sana'a qamariya window whose stained-glass fan is drawn from the book's
own content, above a gypsum plaque with the title. 1200 x 1620 px (the app shows covers in a 0.74 arch)."""
import math, os, subprocess, sys
FONTS = os.path.join(os.path.dirname(os.path.abspath(__file__)), "..", "android", "app", "src", "main", "res", "font")
W, H = 1200, 1620
CX, CY, R = 600, 660, 500          # window: arch centre, outer radius
FR = 26                             # frame stroke
RI = R - FR / 2 - 4                 # glass radius
M = 13                              # mullion width
GYPSUM, INK, INKSOFT, BRICK = "#FFF6E6", "#1B2236", "#545E73", "#8C4A2F"
SAF, POM, TUR, LAP, EME, VIO = "#E0A030", "#C0453F", "#2FA39A", "#4C7BD9", "#3E9A5E", "#8E5BB5"

def P(a, r, c=(CX, CY)):            # polar → svg (a in degrees, 0 = right, counter-clockwise up)
    return (c[0] + r * math.cos(math.radians(a)), c[1] - r * math.sin(math.radians(a)))

def f(x): return f"{x:.1f}"
def sector(a0, a1, r0, r1, fill, c=(CX, CY)):
    p0, p1, q1, q0 = P(a0, r1, c), P(a1, r1, c), P(a1, r0, c), P(a0, r0, c)
    large = 1 if (a1 - a0) > 180 else 0
    if r0 <= 0:
        return f'<path d="M{f(c[0])},{f(c[1])} L{f(p0[0])},{f(p0[1])} A{r1},{r1} 0 {large} 0 {f(p1[0])},{f(p1[1])} Z" fill="{fill}"/>'
    return (f'<path d="M{f(p0[0])},{f(p0[1])} A{r1},{r1} 0 {large} 0 {f(p1[0])},{f(p1[1])} L{f(q1[0])},{f(q1[1])} '
            f'A{r0},{r0} 0 {large} 1 {f(q0[0])},{f(q0[1])} Z" fill="{fill}"/>')
def line(a, b, w=M, col=GYPSUM, cap="round"):
    return f'<line x1="{f(a[0])}" y1="{f(a[1])}" x2="{f(b[0])}" y2="{f(b[1])}" stroke="{col}" stroke-width="{w}" stroke-linecap="{cap}"/>'
def arc(r, a0=0, a1=180, w=M, col=GYPSUM, c=(CX, CY)):
    p0, p1 = P(a0, r, c), P(a1, r, c)
    large = 1 if (a1 - a0) > 180 else 0
    return f'<path d="M{f(p0[0])},{f(p0[1])} A{r},{r} 0 {large} 0 {f(p1[0])},{f(p1[1])}" fill="none" stroke="{col}" stroke-width="{w}" stroke-linecap="round"/>'
def poly(pts, fill="none", stroke=None, w=M):
    d = "M" + " L".join(f"{f(x)},{f(y)}" for x, y in pts) + " Z"
    s = f' stroke="{stroke}" stroke-width="{w}" stroke-linejoin="round"' if stroke else ""
    return f'<path d="{d}" fill="{fill}"{s}/>'
def circle(c, r, fill="none", stroke=None, w=M):
    s = f' stroke="{stroke}" stroke-width="{w}"' if stroke else ""
    return f'<circle cx="{f(c[0])}" cy="{f(c[1])}" r="{f(r)}" fill="{fill}"{s}/>'

# ---------------------------------------------------------------- fan designs (glass, then lead/gypsum lines)
def fan_math1():
    """Trigonometry and sets: spokes at the special angles, a right triangle on the 60° spoke, a Venn hub."""
    g, l = [], []
    angles = [0, 30, 45, 60, 90, 120, 135, 150, 180]
    inner = [LAP, "#3D69C9"]; outer = ["#2A4FA3", "#23458F"]
    for i in range(8):
        g.append(sector(angles[i], angles[i + 1], 0, 330, inner[i % 2]))
        g.append(sector(angles[i], angles[i + 1], 330, RI, outer[i % 2]))
    for i in (2, 5):                                   # two turquoise accents in the outer band
        g.append(sector(angles[i], angles[i + 1], 330, RI, TUR))
    T = P(60, RI); F = (T[0], CY)
    g.append(poly([(CX, CY), T, F], fill=SAF))
    g.append(sector(0, 60, 0, 190, POM))
    for a in angles: l.append(line((CX, CY), P(a, RI + 2)))
    l.append(arc(330))
    l.append(poly([(CX, CY), T, F], stroke=GYPSUM, w=M + 4))
    l.append(arc(190, 0, 60, w=M - 2))
    sq = 42; y0 = CY - FR / 2; l.append(f'<path d="M{f(F[0]-sq)},{f(y0)} L{f(F[0]-sq)},{f(y0-sq)} L{f(F[0])},{f(y0-sq)}" fill="none" stroke="{GYPSUM}" stroke-width="{M-3}"/>')
    hub = [sector(0, 180, 0, 104, LAPD), arc(104, w=M - 3)]
    hub += [circle((CX - 32, CY), 54, fill=TUR, stroke=GYPSUM, w=8), circle((CX + 32, CY), 54, fill=SAF, stroke=GYPSUM, w=8)]
    hub += [f'<path d="{lens((CX-32,CY),(CX+32,CY),54)}" fill="{LAP}" stroke="{GYPSUM}" stroke-width="8"/>']
    return g, l + hub

def lens(c1, c2, r):
    d = abs(c2[0] - c1[0]); h = math.sqrt(r * r - (d / 2) ** 2); mx = (c1[0] + c2[0]) / 2
    return f"M{f(mx)},{f(c1[1]-h)} A{r},{r} 0 0 1 {f(mx)},{f(c1[1]+h)} A{r},{r} 0 0 1 {f(mx)},{f(c1[1]-h)} Z"

def fan_math2():
    """Circle geometry: inscribed and central angles on the same arc, a tangent touching the circle at V."""
    g, l = [], []
    cols = ["#245E8F", "#2A4FA3", "#1F6F7F", "#2A4FA3", "#245E8F"]
    for i in range(5):
        g.append(sector(36 * i, 36 * (i + 1), 0, RI, cols[i]))
    O = (CX, CY - 232); r = 150
    at = lambda deg: (O[0] + r * math.cos(math.radians(deg)), O[1] - r * math.sin(math.radians(deg)))
    A, B, V = at(212), at(-32), at(90)
    g.append(circle(O, r, fill=LAP))
    g.append(f'<path d="M{f(A[0])},{f(A[1])} A{r},{r} 0 0 0 {f(B[0])},{f(B[1])} Z" fill="{POM}"/>')
    g.append(poly([A, V, B], fill=SAF))
    g.append(poly([A, O, B], fill="#E8B85A"))
    l.append(line((CX - RI, V[1]), (CX + RI, V[1]), w=M + 2))
    l.append(circle(O, r, stroke=GYPSUM, w=M + 4))
    for s_ in [(A, V), (V, B), (A, B), (A, O), (O, B)]: l.append(line(*s_))
    l.append(line(O, V, w=M - 5))
    for a in (0, 36, 72, 108, 144, 180):
        p_out = P(a, RI + 2); p_in = P(a, 128)
        if 60 < a < 120: continue
        l.append(line(p_in, p_out))
    l.append(circle(O, 13, fill=GYPSUM)); l.append(circle(V, 13, fill=GYPSUM))
    l.append(arc(128, 0, 180))
    g.append(sector(0, 180, 0, 128, LAPD))
    l.append(circle((CX, CY), 30, fill=SAF, stroke=GYPSUM, w=8))
    return g, l

def field_line(q, start, step=3.0, nmax=4000):
    pts = [start]; x, y = start
    for _ in range(nmax):
        ex = ey = 0.0
        for (cx, cy, s) in q:
            dx, dy = x - cx, y - cy; d3 = (dx * dx + dy * dy) ** 1.5 + 1e-9
            ex += s * dx / d3; ey += s * dy / d3
        n = math.hypot(ex, ey); x += step * ex / n; y += step * ey / n
        pts.append((x, y))
        if math.hypot(x - q[1][0], y - q[1][1]) < 8 or y > CY + 2 or math.hypot(x - CX, y - CY) > RI + 40: break
    return pts

def fan_sci1():
    """Acids and bases: the universal-indicator pH scale as a fan of 14 glass panes, a flask at the hub."""
    g, l = [], []
    ph = ["#B5383A", "#C0453F", "#D2593A", "#D9832E", "#E0A030", "#E3BF3A", "#B9C24A", "#7FB24E", "#3E9A5E",
          "#2FA39A", "#3F8FC9", "#4C7BD9", "#6A64C4", "#8E5BB5"]
    n = len(ph); step = 180 / n
    for k in range(n):                       # k = 0 is pH 0–1 (acid) on the left
        a1_, a0_ = 180 - step * k, 180 - step * (k + 1)
        g.append(sector(a0_, a1_, 150, 392, ph[k]))
        g.append(sector(a0_, a1_, 392, RI, mix(ph[k], "#0B1A2A", 0.32)))
    g.append(sector(0, 180, 0, 150, "#155B59"))
    for k in range(n + 1):
        a = 180 - step * k
        l.append(line(P(a, 150), P(a, RI + 2), w=M - 2))
    l.append(arc(392, w=M)); l.append(arc(150, w=M + 2))
    digits = "٠١٢٣٤٥٦٧٨٩"
    for k in range(1, n):
        a = 180 - step * k
        x, y = P(a, 438)
        num = "".join(digits[int(c)] for c in str(k))
        l.append(f'<text x="{f(x)}" y="{f(y+14)}" text-anchor="middle" font-family="Plex" font-weight="700" font-size="38" fill="{GYPSUM}">{num}</text>')
    # an Erlenmeyer flask at the hub, in gypsum line work
    fx, fy = CX, CY - 4
    flask = [(fx - 22, fy - 120), (fx - 22, fy - 72), (fx - 78, fy), (fx + 78, fy), (fx + 22, fy - 72), (fx + 22, fy - 120)]
    g_ = poly([(fx - 60, fy - 26), (fx + 60, fy - 26), (fx + 78, fy), (fx - 78, fy)], fill="#3E9A5E")
    l.append(g_)
    l.append(f'<path d="M{f(flask[0][0])},{f(flask[0][1])} L' + " L".join(f"{f(x)},{f(y)}" for x, y in flask[1:]) + f'" fill="none" stroke="{GYPSUM}" stroke-width="9" stroke-linejoin="round"/>')
    l.append(line((fx - 34, fy - 120), (fx + 34, fy - 120), w=9))
    return g, l

def fan_sci2():
    """Solar energy and carbon: a sun at the hub with rays, an outer band of hexagonal (graphite) glass."""
    g, l = [], []
    g.append(sector(0, 180, 0, RI, "#155B59"))
    s = 60; hexes = []
    for row in range(-2, 12):
        for col in range(-12, 12):
            x = CX + col * s * 1.5; y = CY - row * s * math.sqrt(3) - (s * math.sqrt(3) / 2 if col % 2 else 0)
            dist = math.hypot(x - CX, y - CY)
            if 300 < dist < RI + 60 and y < CY + 10:
                hexes.append((x, y))
    for i, (x, y) in enumerate(hexes):
        pts = [(x + (s - 5) * math.cos(math.radians(60 * k)), y + (s - 5) * math.sin(math.radians(60 * k))) for k in range(6)]
        col = EME if (i * 5) % 3 == 0 else (TUR if (i * 5) % 3 == 1 else "#1E7471")
        if i % 11 == 4: col = LAP
        g.append(poly(pts, fill=col))
    for (x, y) in hexes:
        pts = [(x + s * math.cos(math.radians(60 * k)), y + s * math.sin(math.radians(60 * k))) for k in range(6)]
        l.append(poly(pts, stroke=GYPSUM, w=M - 3))
    n = 12
    for k in range(n):
        a0 = 180 / n * k; a1 = a0 + 180 / n
        g.append(sector(a0, a1, 140, 300, SAF if k % 2 == 0 else "#D9832E"))
    g.append(sector(0, 180, 0, 140, "#F2C14E"))
    for k in range(n + 1): l.append(line(P(180 / n * k, 140), P(180 / n * k, 300)))
    l.append(arc(300, w=M + 3)); l.append(arc(140, w=M))
    return g, l

def mix(a, b, t):
    ca = [int(a[i:i + 2], 16) for i in (1, 3, 5)]; cb = [int(b[i:i + 2], 16) for i in (1, 3, 5)]
    return "#" + "".join(f"{round(x + (y - x) * t):02x}" for x, y in zip(ca, cb))
LAPD, TEAD = "#17244F", "#0E3A39"

# ---------------------------------------------------------------- third-secondary (grade 12) fans
def polar_pts(rfun, a0, a1, n=60):
    return [P(a0 + (a1 - a0) * i / n, rfun(a0 + (a1 - a0) * i / n)) for i in range(n + 1)]
def polyline(pts, w=M, col=GYPSUM):
    d = "M" + " L".join(f"{f(x)},{f(y)}" for x, y in pts)
    return f'<path d="{d}" fill="none" stroke="{col}" stroke-width="{w}" stroke-linejoin="round" stroke-linecap="round"/>'

def fan_phys12():
    """Atomic physics, alternating current, solar energy: Bohr orbits at the hub, an AC wave wound round the fan
    (positive half-cycles pomegranate, negative lapis), and the sun's spectrum with its dark hydrogen lines."""
    g, l = [], []
    R1, R2, RB, AMP = 168, 392, 280, 64
    spec = ["#7A4FB0", "#5E5CC8", "#3F7FD6", "#2F9FC4", "#2FA39A", "#3E9A5E", "#8DB54A", "#D8C23A",
            "#E0A030", "#E07A2E", "#D2553A", "#B5383A"]                     # 400 → 700 nm, left to right
    n = len(spec)
    for k, col in enumerate(spec): g.append(sector(180 - 180 / n * (k + 1), 180 - 180 / n * k, R2, RI, col))
    for k in range(1, n): l.append(line(P(180 / n * k, R2), P(180 / n * k, RI + 2), w=7))
    for lam in (410, 434, 486, 656):                                        # Balmer absorption lines
        a = 180 - (lam - 400) / 300 * 180
        g.append(sector(a - 1.4, a + 1.4, R2, RI, "#1B2236"))
    g.append(sector(0, 180, R1, R2, "#22788A"))
    wave = lambda a: RB + AMP * math.sin(math.radians(a) * 6)               # three full cycles
    for i in range(6):
        a0, a1 = 30 * i, 30 * (i + 1)
        g.append(poly(polar_pts(wave, a0, a1) + polar_pts(lambda a: RB, a1, a0), fill=POM if i % 2 == 0 else LAP))
    l.append(arc(RB, w=5))
    l.append(polyline(polar_pts(wave, 0, 180, 360), w=M + 1))
    g.append(sector(0, 180, 0, R1, "#132C44"))
    for r_ in (62, 104, 146): l.append(arc(r_, w=5))
    for r_, a in ((62, 128), (104, 42), (146, 152)): l.append(circle(P(a, r_), 11, fill=GYPSUM))
    l.append(circle((CX, CY), 34, fill=SAF, stroke=GYPSUM, w=8))
    l.append(arc(R1, w=M + 2)); l.append(arc(R2, w=M + 2))
    return g, l

def fan_math12():
    """Calculus and conics: a midpoint Riemann sum under a bell curve with one tangent line, rising in front of
    a half-ellipse."""
    g, l = [], []
    sky = ["#2A4FA3", "#23458F"]
    for i in range(8): g.append(sector(22.5 * i, 22.5 * (i + 1), 0, RI, sky[i % 2]))
    ea, eb = 440, 332                                                       # an ellipse on the transom, foci hidden by the bars
    g.append(f'<path d="M{CX-ea},{CY} A{ea},{eb} 0 0 1 {CX+ea},{CY} Z" fill="#3F6CC8"/>')
    for i in range(8):
        g.append(f'<clipPath id="e{i}"><path d="M{CX-ea},{CY} A{ea},{eb} 0 0 1 {CX+ea},{CY} Z"/></clipPath>')
        if i % 2: g.append(f'<g clip-path="url(#e{i})">{sector(22.5 * i, 22.5 * (i + 1), 0, RI, "#4C7BD9")}</g>')
    for i in range(1, 8): g.append(line((CX, CY), P(22.5 * i, RI + 2)))   # under the glass that follows
    g.append(f'<path d="M{CX-ea},{CY} A{ea},{eb} 0 0 1 {CX+ea},{CY}" fill="none" stroke="{GYPSUM}" stroke-width="{M+2}"/>')
    h = lambda u: 58 + 205 * math.exp(-2.3 * u * u)
    n = 12; x0 = CX - 0.93 * RI; wd = 2 * 0.93 * RI / n; rects = []
    area = [(CX + (x0 - CX) + i * (n * wd) / 120, 0) for i in range(121)]
    area = [(x, CY - h((x - CX) / RI)) for x, _ in area] + [(x0 + n * wd, CY + 4), (x0, CY + 4)]
    g.append(poly(area, fill="#F3D58A"))
    for k in range(n):
        xa = x0 + k * wd; um = (xa + wd / 2 - CX) / RI
        hh = min(h((xa - CX) / RI), h((xa + wd - CX) / RI))                # lower sum: each bar fits under the curve
        rects.append((xa, hh))
        g.append(f'<rect x="{f(xa)}" y="{f(CY-hh)}" width="{f(wd)}" height="{f(hh+4)}" fill="{mix(TUR, SAF, min(1, (1 - abs(um)) * 1.25))}"/>')
    for xa, hh in rects:
        l.append(f'<rect x="{f(xa)}" y="{f(CY-hh)}" width="{f(wd)}" height="{f(hh+20)}" fill="none" stroke="{GYPSUM}" stroke-width="{M-4}"/>')
    l.append(polyline([(CX + u * RI, CY - h(u)) for u in [i / 100 - 1 for i in range(201)]], w=M + 3))
    u0 = 0.466; xt, yt = CX + u0 * RI, CY - h(u0)
    slope = -205 * 2 * 2.3 * u0 * math.exp(-2.3 * u0 * u0) / RI       # dh/dx (h grows upwards)
    ta, tb = (xt - 200, yt + slope * 200), (xt + 200, yt - slope * 200)
    l.append(line(ta, tb, w=24)); l.append(line(ta, tb, w=10, col=POM))
    l.append(circle((xt, yt), 16, fill=GYPSUM))
    return g, l

def fan_chem12():
    """Transition elements and organic chemistry: a fan of test tubes holding the colours of transition-metal ions
    (Co2+, MnO4-, [Cu(NH3)4]2+, Cu2+, Ni2+, Fe3+, Cr2O7 2-), a benzene ring at the hub."""
    g, l = [], []
    garnet = ["#7E2A33", "#943740"]
    for i in range(8):
        g.append(sector(22.5 * i, 22.5 * (i + 1), 118, 452, garnet[i % 2]))
        g.append(sector(22.5 * i, 22.5 * (i + 1), 452, RI, "#C9762E" if i % 2 else "#B5483A"))
    for i in range(1, 8): l.append(line(P(22.5 * i, 452), P(22.5 * i, RI + 2)))
    g.append(sector(0, 180, 0, 118, "#4A1A22"))
    ions = ["#D8698A", "#8E3FA8", "#4A5CC4", "#3F95CF", "#5BAE5C", "#D9A02E", "#E0702E"]
    r0, r1, hw = 150, 418, 30
    rl = r0 + 0.52 * (r1 - r0)
    body = f"M{r1},{-hw} L{r0+hw},{-hw} A{hw},{hw} 0 0 0 {r0+hw},{hw} L{r1},{hw} Z"
    fill_ = f"M{f(rl)},{-hw} L{r0+hw},{-hw} A{hw},{hw} 0 0 0 {r0+hw},{hw} L{f(rl)},{hw} Z"
    for k, col in enumerate(ions):
        tr = f'translate({CX},{CY}) rotate({-(157.5 - 22.5 * k)})'
        g.append(f'<g transform="{tr}"><path d="{body}" fill="#EBD9C8"/><path d="{fill_}" fill="{col}"/></g>')
        l.append(f'<g transform="{tr}"><path d="{body}" fill="none" stroke="{GYPSUM}" stroke-width="9" stroke-linejoin="round"/>'
                 f'<line x1="{f(rl)}" y1="{-hw}" x2="{f(rl)}" y2="{hw}" stroke="{GYPSUM}" stroke-width="7"/>'
                 f'<rect x="{r1-2}" y="{-hw-8}" width="16" height="{2*hw+16}" rx="5" fill="{GYPSUM}"/>'
                 f'<circle cx="{r0+62}" cy="-9" r="7" fill="rgba(255,246,230,0.6)"/><circle cx="{r0+104}" cy="10" r="5" fill="rgba(255,246,230,0.6)"/></g>')
    hc = (CX, CY - 58)
    hexa = [P(90 + 60 * k, 47, hc) for k in range(6)]
    l.append(poly(hexa, fill=SAF, stroke=GYPSUM, w=9))
    l.append(circle(hc, 25, stroke=GYPSUM, w=7))
    l.append(arc(118, w=M)); l.append(arc(452, w=M))
    return g, l

def fan_bio12():
    """Genetics: a DNA double helix wound round the fan with its base pairs as two-colour glass, a homologous
    chromosome pair at the hub, green glass outside."""
    g, l = [], []
    RO, RH, RL, amp, k = 398, 294, 190, 60, 4
    greens = ["#2E7D4F", "#3E9A5E"]
    for i in range(12): g.append(sector(15 * i, 15 * (i + 1), RO, RI, greens[i % 2]))
    for i in range(1, 12): l.append(line(P(15 * i, RO), P(15 * i, RI + 2)))
    g.append(sector(0, 180, RL, RO, "#1D5A3C"))
    ra = lambda a: RH + amp * math.sin(math.radians(a) * k)
    rb = lambda a: RH - amp * math.sin(math.radians(a) * k)
    hi = lambda a: max(ra(a), rb(a)); lo = lambda a: min(ra(a), rb(a)); mid = lambda a: RH
    pairs = [(SAF, POM), (LAP, TUR), (POM, SAF), (TUR, LAP)]               # A–T, G–C, T–A, C–G
    seq = [0, 1, 1, 3, 2, 0, 3, 1, 2, 2, 0, 3, 1, 0, 2, 3, 3, 1, 0, 2, 1, 3, 0, 2]
    seg, sub = 180 / k, 7
    for j in range(k):
        for s_ in range(sub):
            a0 = j * seg + s_ * seg / sub; a1 = a0 + seg / sub
            cin, cout = pairs[seq[(j * sub + s_) % len(seq)]]
            g.append(poly(polar_pts(hi, a0, a1, 16) + polar_pts(mid, a1, a0, 16), fill=cout))
            g.append(poly(polar_pts(mid, a0, a1, 16) + polar_pts(lo, a1, a0, 16), fill=cin))
            if s_: l.append(line(P(a0, lo(a0)), P(a0, hi(a0)), w=M - 4))
    l.append(polyline(polar_pts(ra, 0, 180, 360), w=M + 3)); l.append(polyline(polar_pts(rb, 0, 180, 360), w=M + 3))
    g.append(sector(0, 180, 0, RL, "#143D29"))
    chromatid = '<rect x="-16" y="-62" width="32" height="124" rx="16"'
    for cx_, col in ((CX - 58, "#D8698A"), (CX + 58, LAP)):
        for ang in (-20, 20):
            tr = f'translate({f(cx_)},{CY-86}) rotate({ang})'
            g.append(f'<g transform="{tr}">{chromatid} fill="{col}"/></g>')
            l.append(f'<g transform="{tr}">{chromatid} fill="none" stroke="{GYPSUM}" stroke-width="6"/>'
                     f'<line x1="-16" y1="-31" x2="16" y2="-31" stroke="{GYPSUM}" stroke-width="5"/>'
                     f'<line x1="-16" y1="35" x2="16" y2="35" stroke="{GYPSUM}" stroke-width="5"/></g>')
        l.append(circle((cx_, CY - 86), 10, fill=GYPSUM))
    l.append(arc(RL, w=M + 2)); l.append(arc(RO, w=M + 2))
    return g, l

G12 = dict(grade="للصف الثالث الثانوي", stage="من مرحلة التعليم الثانوي")
BOOKS = {
 "mathematics-9-part1": dict(fan=fan_math1, wall="#1A2A5E", title="الرياضيات", part="الجزء الأول", accent="#2B5BA8", num="١"),
 "mathematics-9-part2": dict(fan=fan_math2, wall="#1A2A5E", title="الرياضيات", part="الجزء الثاني", accent="#2B5BA8", num="٢"),
 "science-9-part1": dict(fan=fan_sci1, wall="#0F4241", title="العلوم", part="الجزء الأول", accent="#1F7A78", num="١"),
 "science-9-part2": dict(fan=fan_sci2, wall="#0F4241", title="العلوم", part="الجزء الثاني", accent="#1F7A78", num="٢"),
 # third secondary: one volume each, so no part pill (mathematics carries «القسم العلمي» as printed on its cover)
 "physics-12": dict(fan=fan_phys12, wall="#16344A", title="الفيزياء", part=None, accent="#1F7A7A", **G12),
 "mathematics-12": dict(fan=fan_math12, wall="#1A2A5E", title="الرياضيات", part="القسم العلمي", accent="#2B5BA8", **G12),
 "chemistry-12": dict(fan=fan_chem12, wall="#4A1D26", title="الكيمياء", part=None, accent="#B5383A", **G12),
 "biology-12": dict(fan=fan_bio12, wall="#173D2A", title="الأحياء", part=None, accent="#2E7D4F", **G12),
}

def lattice(col, cell=64):
    out = []; y = 0; row = 0
    while y < H + cell:
        x = 0 if row % 2 == 0 else cell / 2
        while x < W + cell:
            q = cell * 0.32
            out.append(f"M{f(x)},{f(y-q)} L{f(x+q)},{f(y)} L{f(x)},{f(y+q)} L{f(x-q)},{f(y)} Z")
            x += cell
        y += cell / 2; row += 1
    return f'<path d="{" ".join(out)}" fill="none" stroke="{col}" stroke-width="1.6"/>'

def frieze(y, x0, x1, h=26, col=BRICK):
    step = h * 1.6; d = [f"M{f(x0)},{f(y+h)}"]; x = x0
    while x + step <= x1 + 0.1:
        d.append(f"L{f(x+step/2)},{f(y)} L{f(x+step)},{f(y+h)}"); x += step
    dots = "".join(circle((x0 + step / 2 + k * step, y + h * 0.72), h * 0.13, fill=col) for k in range(int((x1 - x0) / step)))
    return f'<path d="{" ".join(d)}" fill="none" stroke="{col}" stroke-width="{h*0.17:.1f}" stroke-linejoin="round"/>' + dots

def svg(book):
    b = BOOKS[book]
    glass, lead = b["fan"]()
    top = CY - R
    bottom = 1500
    arch = f"M{CX-R},{bottom} L{CX-R},{CY} A{R},{R} 0 0 1 {CX+R},{CY} L{CX+R},{bottom} Z"
    clip = f'<clipPath id="fan"><path d="M{CX-RI},{CY} A{RI},{RI} 0 0 1 {CX+RI},{CY} Z"/></clipPath>'
    plaque_top = CY + FR / 2
    dy = 0 if b["part"] else 52                      # no pill: lower the title block so it stays centred
    pw = max(340, 46 * len(b["part"] or "") + 40)
    s = [f'<svg xmlns="http://www.w3.org/2000/svg" width="{W}" height="{H}" viewBox="0 0 {W} {H}">',
         f'<defs>{clip}</defs>',
         f'<rect width="{W}" height="{H}" fill="{b["wall"]}"/>', lattice("rgba(255,255,255,0.05)"),
         # soft shadow of the window on the wall
         f'<path d="{arch}" fill="rgba(0,0,0,0.22)" transform="translate(10,14)"/>',
         f'<path d="{arch}" fill="{GYPSUM}"/>',
         f'<g clip-path="url(#fan)">{"".join(glass)}{"".join(lead)}</g>',
         # frame and transom
         f'<path d="M{CX-R+FR/2},{CY} A{R-FR/2},{R-FR/2} 0 0 1 {CX+R-FR/2},{CY}" fill="none" stroke="{GYPSUM}" stroke-width="{FR}"/>',
         f'<rect x="{CX-R}" y="{CY-FR/2}" width="{2*R}" height="{FR}" fill="{GYPSUM}"/>',
         # plaque details: inner hairline frame
         f'<rect x="{CX-R+34}" y="{plaque_top+30}" width="{2*R-68}" height="{bottom-plaque_top-64}" fill="none" stroke="{mix(GYPSUM, BRICK, 0.28)}" stroke-width="2.5"/>',
         frieze(plaque_top + 52, CX - R + 70, CX + R - 70, h=24, col=mix(BRICK, GYPSUM, 0.1)),
         # title block
         f'<text x="{CX}" y="{bottom-560+dy}" text-anchor="middle" font-family="ReemKufi" font-weight="700" font-size="200" fill="{b["wall"]}">{b["title"]}</text>',
         f'<text x="{CX}" y="{bottom-395+dy}" text-anchor="middle" font-family="Plex" font-weight="600" font-size="66" fill="{INK}">{b.get("grade", "للصف التاسع")}</text>',
         f'<text x="{CX}" y="{bottom-322+dy}" text-anchor="middle" font-family="Plex" font-weight="500" font-size="40" fill="{INKSOFT}">{b.get("stage", "من مرحلة التعليم الأساسي")}</text>',
         # part: a glass pill
         (f'<rect x="{CX-pw/2}" y="{bottom-262}" width="{pw}" height="92" rx="46" fill="{b["accent"]}"/>'
          f'<text x="{CX}" y="{bottom-200}" text-anchor="middle" font-family="Plex" font-weight="700" font-size="50" fill="{GYPSUM}">{b["part"]}</text>') if b["part"] else "",
         frieze(bottom - 118, CX - R + 70, CX + R - 70, h=24, col=mix(BRICK, GYPSUM, 0.1)),
         # sill
         f'<rect x="{CX-R-36}" y="{bottom}" width="{2*R+72}" height="30" rx="6" fill="{mix(GYPSUM, BRICK, 0.18)}"/>',
         f'<text x="{CX}" y="{H-36}" text-anchor="middle" font-family="Plex" font-weight="500" font-size="34" fill="rgba(255,246,230,0.78)">نسخة قمرية التفاعلية</text>',
         '</svg>']
    return "\n".join(s)

def render(book, out_png):
    html = f'''<!doctype html><html><head><meta charset="utf-8"><style>
@font-face{{font-family:ReemKufi;src:url(file://{FONTS}/reem_kufi_bold.ttf);font-weight:700}}
@font-face{{font-family:Plex;src:url(file://{FONTS}/plex_arabic_medium.ttf);font-weight:500}}
@font-face{{font-family:Plex;src:url(file://{FONTS}/plex_arabic_semibold.ttf);font-weight:600}}
@font-face{{font-family:Plex;src:url(file://{FONTS}/plex_arabic_bold.ttf);font-weight:700}}
html,body{{margin:0;background:#000}} svg{{display:block}}</style></head><body>{svg(book)}</body></html>'''
    hp = out_png.replace(".png", ".html"); open(hp, "w").write(html)
    br = subprocess.run("command -v chromium || command -v google-chrome", shell=True, capture_output=True, text=True).stdout.strip()
    subprocess.run([br, "--headless=new", "--disable-gpu", "--hide-scrollbars", f"--window-size={W},{H}", "--virtual-time-budget=1500",
                    f"--screenshot={out_png}", f"file://{hp}"], capture_output=True)
    return out_png

def export(book, repo):
    """Render the cover and write books/<book>/src/images/cover.webp (900 px wide)."""
    import tempfile
    from PIL import Image
    with tempfile.TemporaryDirectory() as td:
        png = render(book, os.path.join(td, f"{book}.png"))
        im = Image.open(png).convert("RGB").resize((900, 1215), Image.LANCZOS)
        out = os.path.join(repo, "books", book, "src", "images", "cover.webp")
        im.save(out, "WEBP", quality=88, method=6)
        return out

if __name__ == "__main__":
    # usage: make_covers.py --export [book…]   → writes each book's src/images/cover.webp
    #        make_covers.py <outdir> [book…]   → PNG previews
    if sys.argv[1] == "--export":
        repo = os.path.abspath(os.path.join(os.path.dirname(os.path.abspath(__file__)), ".."))
        for bk in (sys.argv[2:] or BOOKS):
            print(export(bk, repo))
    else:
        for bk in (sys.argv[2:] or BOOKS):
            print(render(bk, os.path.join(os.path.abspath(sys.argv[1]), f"{bk}.png")))

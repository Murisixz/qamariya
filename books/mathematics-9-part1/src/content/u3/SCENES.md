# Unit 3 — 3D scene proposals (QScene)

Four interactive scenes for «المعادلات». Each has a `scene3d` placeholder block (`origin: "added"`) in
the lesson at the place given below. Labels, readouts and the tour are in Arabic with Arabic-Indic
digits; the axes are named س (horizontal) and ص (vertical) as in the book; accents use the unit colour
`#1F7A7A`. All scenes are flat or near-flat (a coordinate plane seen from the front, camera can tilt a
little); the 3D engine is used for smooth interaction, not depth.

---

## 1. `scenes/u3-line-from-equation.json` — المستقيم الذي يمثل معادلة الدرجة الأولى

* **Lesson / page:** u3l1, PDF page 126 (after examples ٥–٨ and figures ٣–١ … ٣–٤).
* **What it shows:** a square grid (−8…8 on both axes, `grid` + two `arrow` axes labelled س and ص)
  and the line `أس + ب ص = جـ` drawn as a long thin `cylinder`/`line` in the unit colour.
  * A draggable point P (sphere) constrained to the line; two dashed projections to the axes; a label
    «(س ، ص)» following it.
  * Two optional "table points" (small cubes) at س = ٠ and ص = ٠ (the intercepts), and a small table
    panel listing three ordered pairs, like the book's جدول القيم.
* **Rules:** line: points with `أ*x + ب*y = جـ`; if ب ≠ ٠ then `y = (جـ − أ*x)/ب`, else the vertical line
  `x = جـ/أ` (exercise ٦ (ب) of the book). Check value `أ*xP + ب*yP` shown live and always equal to جـ.
* **Controls:** sliders أ (−5…5, step 1, default 1), ب (−5…5, step 1, default −1), جـ (−10…10, step 1,
  default 1) — the default is example (٥) `س − ص = ١`; drag P along the line.
* **Readouts:** «س = …»، «ص = …»، «أ س + ب ص = …» (always = جـ), «نقطة التقاطع مع محور الصادات»،
  «نقطة التقاطع مع محور السينات».
* **Guided tour:**
  1. «مثال (٥)»: `س − ص = ١` — the line through (٠ ، −١) and (٤ ، ٣).
  2. «كل نقطة على المستقيم حل»: P moves; the check value stays ١.
  3. «نقطتان تكفيان»: only the two intercepts are shown, then the line is drawn through them.
  4. «مثال (٧)»: `٢س + ٣ص = ٠` — the line passes through the origin.
  5. «حالة خاصة»: ب = ٠ (`٣س = ١`) — a vertical line.

## 2. `scenes/u3-two-lines-system.json` — مستقيمان في المستوى وحل النظام

* **Lesson / page:** u3l2, PDF page 142 (after examples ٦–٩ and the two rules on p.142).
* **What it shows:** the same grid with two lines: L1 (blue) `أ١ س + ب١ ص = جـ١` and L2 (orange)
  `أ٢ س + ب٢ ص = جـ٢`. Their intersection is marked by a pulsing sphere with its coordinates.
  When the lines are parallel the sphere disappears and a banner «المستقيمان متوازيان: مجموعة الحل ∅»
  appears; when they coincide the lines merge into one thick line and the banner reads «المستقيمان
  منطبقان: عدد لانهائي من الحلول».
* **Rules:** `D = أ١*ب٢ − أ٢*ب١`; if D ≠ 0: `x = (جـ١*ب٢ − جـ٢*ب١)/D`, `y = (أ١*جـ٢ − أ٢*جـ١)/D`; if D = 0
  and the equations are proportional → coincident, else parallel.
* **Controls:** six sliders (integers −6…6) for أ١، ب١، جـ١، أ٢، ب٢، جـ٢; default = example (٧):
  `س + ص = ٥` ، `٣س − ص = ٣`.
* **Readouts:** «نقطة التقاطع (س ، ص)», «نوع الحل» (حل وحيد / لا يوجد حل / عدد لانهائي من الحلول).
* **Guided tour:**
  1. «مثال (٧)»: lines meet at (٢ ، ٣).
  2. «التحقق»: the point is substituted in both equations (two check lines turn green).
  3. «مثال (٨)»: `س − ص = ٣` ، `ص − س + ٥ = ٠` — parallel, ∅.
  4. «مثال (٩)»: `س + ص = ٣` ، `٢س + ٢ص = ٦` — coincident.
  5. «طريقة الحذف بالصورة»: multiplying an equation by a number does not move its line (the slider ×k
     changes the equation but the line stays) — why elimination works.

## 3. `scenes/u3-completing-square-tiles.json` — إكمال المربع ببطاقات الجبر

* **Lesson / page:** u3l3, PDF page 147 (after example (٤), before «ثانياً : القانون العام»).
* **What it shows:** algebra tiles as thin boxes on a table: one large square `س²` (side س, blue),
  `ب` long tiles `س × ١` (green), and small unit squares `١ × ١` (yellow). The long tiles split into two
  equal groups placed along two sides of the big square, leaving a missing corner of
  `(ب/٢) × (ب/٢)` small squares, drawn as a dashed outline that fills with yellow tiles when
  «أكمل المربع» is pressed.
* **Rules:** b = coefficient of س (even values 2…10); missing corner count = `(b/2)²`; the completed
  square has side `س + b/2`. Equation mode: for `س² + b س = c` the tiles on the right side show c
  units, and completing adds `(b/2)²` to both sides → `(س + b/2)² = c + (b/2)²`.
* **Controls:** slider b (2…10 step 2, default 2); slider c (0…20, default 6); buttons «وزّع البطاقات»,
  «أكمل المربع».
* **Readouts:** «نضيف (ب÷٢)² = …», «(س + …)² = …», and the roots `س = −b/2 ± √(c + (b/2)²)` (2 decimals).
* **Guided tour:**
  1. «المثال (٤)»: `س² + ٢س = ٦` — one big square and 2 long tiles.
  2. «قسّم البطاقات»: one long tile on each side.
  3. «الركن الناقص»: one small square — «مربع نصف معامل س».
  4. «النتيجة»: `(س + ١)² = ٧` ⇐ `س ≈ ١٫٦٥` أو `س ≈ −٣٫٦٥`.

## 4. `scenes/u3-parabola-roots.json` — المميز وعدد حلول المعادلة

* **Lesson / page:** u3l3, PDF page 153 (after example (٢) and the three Δ rules on p.152).
* **What it shows:** the graph of `ص = أس² + ب س + جـ` (a tube curve) over the grid; the points where it
  meets the س-axis are marked with spheres and labelled with their values — these are the solutions of
  `أس² + ب س + جـ = ٠`. A gauge (bar) shows Δ = `ب² − ٤أجـ`, green when positive, yellow at zero, red
  when negative.
* **Rules:** `Δ = b² − 4ac`; roots `(−b ± √Δ)/(2a)` when Δ ≥ 0; vertex at `x = −b/(2a)`.
* **Controls:** sliders أ (−3…3 step 0.5, not 0; default 1), ب (−8…8 step 1; default −4), جـ (−8…8 step
  1; default −5) — default is example (١ – أ).
* **Readouts:** «Δ = …», «عدد الحلول في ح: ٢ / ١ (حلان متساويان) / لا يوجد», «الحلان: …».
* **Guided tour:**
  1. «مثال (١ – أ)»: `س² − ٤س − ٥ = ٠` — Δ = ٣٦، the curve crosses at −١ and ٥.
  2. «مثال (١ – ب)»: جـ = ٤ — Δ = ٠، the curve touches the axis at ٢.
  3. «مثال (١ – جـ)»: جـ = ٦ — Δ = −٨، no crossing: ∅.
  4. «مثال (٢)»: `١٢س² + ٥س − ٢ = ٠` (أ = ١٢ shown with a zoomed-in axis) — roots −⅔ and ¼.

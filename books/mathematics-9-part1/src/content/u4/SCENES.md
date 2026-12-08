# Unit 4 — 3D scene proposals (QScene)

Three interactive scenes for «حساب المثلثات». Each has a `scene3d` placeholder block (`origin: "added"`)
in the lesson at the place given below. Labels, readouts and the tour are in Arabic with Arabic-Indic
digits; vertices are named as in the book (أ ، ب ، جـ ، ء); lengths are written |أ ب|; the ratios use
the book's words جا ، جتا ، ظا. Accent colour: the unit colour `#7A4FA0`. The scenes are flat figures
on a table-top plane (camera above, slight tilt allowed); depth is used only for the "squares on the
sides" in scene 1.

---

## 1. `scenes/u4-right-triangle-altitude.json` — العلاقات العددية في المثلث القائم

* **Lesson / page:** u4l1, PDF page 173 (after example (٥), end of the lesson text).
* **What it shows:** a fixed hypotenuse ب جـ (length 10 units, `rod`) as the diameter of a faint
  semicircle (`curve`); the vertex أ is a draggable sphere constrained to the semicircle, so the angle at
  أ is always 90° (small square marker). The altitude أ ء is a dashed rod from أ perpendicular to ب جـ;
  ء is marked. Optional layer «المربعات»: thin coloured squares (`surface` tiles, 0.05 thick) built
  outward on أ ب (blue), أ جـ (green) and ب جـ (purple), and a rectangle on ب جـ split at ء into two
  parts of widths |ب ء| and |ء جـ| and height |ب جـ| (the area picture of Theorem 1: the blue square
  equals the rectangle |ب جـ| × |ب ء|).
* **Rules:** with ب = (−5, 0), جـ = (5, 0), أ = (5 cos t, 5 sin t), t ∈ (5°, 175°):
  ء = (5 cos t, 0); |ب ء| = 5 cos t + 5; |ء جـ| = 5 − 5 cos t; |أ ء| = 5 sin t;
  |أ ب|² = |ب جـ|·|ب ء| ; |أ جـ|² = |ب جـ|·|ء جـ| ; |أ ء|² = |ب ء|·|ء جـ| ; |ب جـ|² = |أ ب|² + |أ جـ|².
* **Controls:** drag أ (or slider t); toggles «المربعات» / «مستطيل المبرهنة ١» / «الارتفاع».
* **Readouts (2 decimals):** |أ ب| ، |أ جـ| ، |أ ء| ، |ب ء| ، |ء جـ| and three live checks, each turning
  green when equal: «|أ ب|² = |ب جـ| × |ب ء|» (مبرهنة ١) ، «|أ ء|² = |ب ء| × |ء جـ|» (مبرهنة ٢) ،
  «|ب جـ|² = |أ ب|² + |أ جـ|²» (مبرهنة فيثاغورث).
* **Guided tour:**
  1. «مسقط الرأس»: أ moves; ء follows; the projections ب ء and ء جـ are highlighted.
  2. «مبرهنة (١)»: the blue square and the rectangle |ب جـ| × |ب ء| are shown side by side; their areas match.
  3. «مبرهنة (٢)»: the square on أ ء and the rectangle |ب ء| × |ء جـ|.
  4. «فيثاغورث»: blue + green squares = purple square (the two rectangles on ب جـ fill it).
  5. «مثال (١)»: the book's numbers scaled: |ص ل| = ١٦ ، |ل ع| = ٩ → |س ل| = ١٢ ، |س ص| = ٢٠.

## 2. `scenes/u4-trig-ratios-angle.json` — النسب المثلثية لزاوية حادة

* **Lesson / page:** u4l2, PDF page 184 (after example (٥), before the exercises).
* **What it shows:** a right triangle أ ب جـ with the right angle at ب (as in شكل ٤–٧ … ٤–١٥): ب at the
  origin, ب جـ along the x-axis, أ above ب. The angle جـ is shown with an arc and its measure. Inside
  it, two smaller similar triangles ء هـ جـ and م ن جـ (thin lines, like شكل ٤–٧) slide with a slider so
  the student sees that the ratios do not change. The opposite side (أ ب) is drawn in red, the adjacent
  side (ب جـ) in blue and the hypotenuse (أ جـ) in purple, matching the colour words in the readouts.
* **Rules:** angle θ = ق(∡جـ) ∈ [5°, 85°], hypotenuse length h (scale) ∈ [2, 10];
  |أ ب| = h sin θ, |ب جـ| = h cos θ; جا جـ = |أ ب| ÷ |أ جـ| ; جتا جـ = |ب جـ| ÷ |أ جـ| ;
  ظا جـ = |أ ب| ÷ |ب جـ|; the identities جا²جـ + جتا²جـ = ١ and ظا جـ = جا جـ ÷ جتا جـ are shown live.
* **Controls:** slider «الزاوية جـ» (5°–85°, step 1°); slider «حجم المثلث» (h); slider «المثلث الصغير»
  (position of ء هـ along جـ أ); toggle «الزاوية أ» to switch the ratios to the other acute angle (then
  أ ب becomes the adjacent side and ب جـ the opposite one).
* **Readouts:** «المقابل = … ، المجاور = … ، الوتر = …»; «جا جـ = …» ، «جتا جـ = …» ، «ظا جـ = …» (3
  decimals) and the same ratios computed in the small triangle (always equal); «جا² + جتا² = ١».
* **Guided tour:**
  1. «تشابه المثلثات»: change the size h; the ratios stay fixed.
  2. «جيب الزاوية»: highlight المقابل ÷ الوتر.
  3. «جيب تمام الزاوية»: المجاور ÷ الوتر.
  4. «ظل الزاوية»: المقابل ÷ المجاور; at 45° it equals ١ and above 45° it exceeds ١.
  5. «مثال (١)»: the 3–4–5 triangle of شكل ٤–٩ (θ ≈ 36.87°): جا = ٠٫٦ ، جتا = ٠٫٨ ، ظا = ٠٫٧٥.
  6. «الزاويتان المتتامتان»: toggle to angle أ — جا أ = جتا جـ.

## 3. `scenes/u4-special-triangles.json` — المثلثان الخاصان ٣٠°–٦٠°–٩٠° و ٤٥°–٤٥°–٩٠°

* **Lesson / page:** u4l3, PDF page 188 (after examples (١) and (٢)).
* **What it shows:** two stations side by side.
  * Left: an equilateral triangle أ ب جـ with side ٢ (شكل ٤–١٧). Pressing «انصف» draws the altitude
    أ ء and folds the half أ ء جـ away (rotation about أ ء, a real 3D fold), leaving the triangle أ ب ء
    with angles ٣٠° at أ, ٦٠° at ب, ٩٠° at ء and sides ١ ، ٢ ، √٣ labelled.
  * Right: a unit square; pressing «اقسم» draws the diagonal and lifts one half away, leaving the
    isosceles right triangle of شكل ٤–١٨ with sides ١ ، ١ ، √٢ and two ٤٥° angles.
* **Rules:** lengths fixed by the book (2 and 1); the ratio cards are computed from the drawn sides:
  جا ٣٠° = ١÷٢ ، جتا ٣٠° = √٣÷٢ ، ظا ٣٠° = ١÷√٣ ، جا ٦٠° = √٣÷٢ … ، جا ٤٥° = جتا ٤٥° = ١÷√٢ ، ظا ٤٥° = ١ ;
  decimal values shown alongside (٠٫٥ ، ٠٫٨٧ ، ٠٫٥٨ ، ١٫٧٣ ، ٠٫٧١).
* **Controls:** buttons «انصف» / «اقسم»; a selector of the angle (٣٠° / ٤٥° / ٦٠°) that highlights the
  opposite, adjacent and hypotenuse sides for that angle and shows its three ratios on a card.
* **Readouts:** the three ratios of the selected angle (exact form and decimal), and a filled summary
  table (the same as the added table in the lesson).
* **Guided tour:**
  1. «المثلث المتساوي الأضلاع»: all angles ٦٠°; fold to get ٣٠°–٦٠°–٩٠°; |أ ء| = √٣ by Pythagoras.
  2. «النسب للزاوية ٣٠°»: opposite ١ (ب ء)، hypotenuse ٢.
  3. «النسب للزاوية ٦٠°»: the same triangle seen from ب — the ratios swap (جا ٦٠° = جتا ٣٠°).
  4. «المربع وقطره»: the ٤٥° triangle, |أ جـ| = √٢.
  5. «مثال (١ – أ)»: جا ٦٠° + ٥ جتا ٣٠° = ٦ × √٣÷٢ = ٣√٣ ≈ ٥٫١٩.

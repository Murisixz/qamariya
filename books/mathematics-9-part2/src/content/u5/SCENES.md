# Unit 5 — 3D scene proposals (QScene) — «الهندسة»

Five scenes, all flat geometry drawn in the plane z = 0 and viewed from the front (orthographic camera,
slight tilt allowed for depth, auto-rotate off). Each has a `scene3d` placeholder (`origin: "added"`) at
the place given. Arabic point labels as the book prints them (أ ، ب ، جـ ، ء ، هـ ، م ، ن …: the book's
fourth letter is «ء» and the second centre in lesson 9 is «ن»), Arabic-Indic digits in readouts,
angles in degrees, lengths in cm. Unit colour `#C77D1A`: circles dark grey, the object the student
moves in the unit colour, perpendicular/right-angle marks and equal-length ticks in cyan as in the book.

---

## 1. `scenes/u5-line-circle.json` — الأوضاع النسبية لدائرة ومستقيم

* **Lesson / page:** u5l1, PDF page 10 (after the three cases: خارج / مماس / قاطع, fig. 5-3).
* **What it shows:** a circle (centre م, radius `r`) and a horizontal line ل at signed distance `d`
  from م (a `rod` spanning the view with arrowheads at both ends). A dashed segment from م
  perpendicular to ل with its foot و and a right-angle mark. The common points of ل and the circle are
  drawn as dots (0, 1 or 2) with labels ن (tangent point) or ك ، ل (secants), and the chord ك ل is
  highlighted when it exists. The line can also be rotated (angle `θ`) about its foot so students see
  that only the distance matters.
* **Model:** `n = 2` if `d < r`, `n = 1` if `d = r` (snap within 0.05 cm), `n = 0` if `d > r`;
  chord length `|ك ل| = 2√(r² − d²)` for `d < r`; tangent point = foot of the perpendicular when `d = r`.
* **Sliders / toggles:** `r` نصف القطر 1–5 cm (default 3); `d` بعد المستقيم عن المركز 0–7 cm
  (default 5); `θ` دوران المستقيم 0–180°; toggle «إظهار العمود من المركز».
* **Readouts:** «نق» , «البعد» d, «عدد النقاط المشتركة» n, the set relation as text
  («ل ∩ م = ∅» / «= {ن}» / «= {ك ، ل}»), «طول الوتر» when n = 2.
* **Guided tour:**
  1. «مستقيم خارج الدائرة» — r = 3, d = 5. «البعد أكبر من نصف القطر: لا توجد نقطة مشتركة.»
  2. «مماس» — d = 3. «البعد يساوي نصف القطر: نقطة مشتركة واحدة هي نقطة التماس.»
  3. «قاطع» — d = 1.8. «البعد أصغر من نصف القطر: نقطتان مشتركتان، والقطعة بينهما وتر.»
  4. «القطر أطول وتر» — d = 0. «عندما يمر المستقيم بالمركز يصبح الوتر قطراً طوله ٢ نق = ٦ سم
     (تمرين: نصف القطر ٥ سم ← القطر ١٠ سم).» then set r = 5 to show 10.

## 2. `scenes/u5-chord-perpendicular.json` — العمود من المركز على الوتر

* **Lesson / page:** u5l2, PDF page 14 (after theorem 5-1 and its converse).
* **What it shows:** a circle (centre م, radius `r`) and a chord أ ب whose distance from م is `d`
  and whose direction is `φ`. The segment م س from the centre to the chord's midpoint س with a
  right-angle mark; the radii م أ ، م ب dashed; equal-length ticks on أ س and س ب. The two
  congruent right triangles م س أ ، م س ب are lightly filled (same colour) to show the proof.
* **Model:** half-chord `h = √(r² − d²)`; `|أ ب| = 2h`; `r² = d² + h²` (Pythagoras); the triangle
  angles `ق(∡ س م ب) = arctan(h/d)`.
* **Sliders / toggles:** `r` 2–10 cm (default 10); `d` 0–r (default 6); `φ` 0–180°; toggle
  «إظهار المثلثين المتطابقين»; toggle «حرّك نقطة على الوتر» (a draggable point on أ ب showing that
  only the midpoint gives a right angle with م).
* **Readouts:** «|م س|» = d, «|أ س|» = «|س ب|» = h, «|أ ب|» = 2h, «نق² = |م س|² + |أ س|²» with values.
* **Guided tour:**
  1. «المستقيم من المركز إلى منتصف الوتر عمودي عليه» — show the right-angle mark, rotate φ.
  2. «العمود من المركز ينصّف الوتر» — show equal ticks; move d.
  3. «تمرين الكتاب» — r = 10, d = 6. «|أ س| = √(١٠٠ − ٣٦) = ٨ ، إذن |أ ب| = ١٦ سم.»
  4. «تمرين آخر» — h = 3, d = 4. «نق = √(٩ + ١٦) = ٥ سم.»
  5. «كلما اقترب الوتر من المركز طال» — d from r to 0; the readout of |أ ب| grows to 2r.

## 3. `scenes/u5-inscribed-central.json` — الزاوية المحيطية والزاوية المركزية

* **Lesson / page:** u5l6, PDF page 35 (after theorem 5-5, before the example with 80°).
* **What it shows:** a circle (centre م) with two fixed-but-draggable points أ ، ب defining the arc
  أ ب (highlighted, unit colour). The central angle أ م ب (filled sector, light) and one inscribed
  angle أ جـ ب with vertex جـ draggable on the other arc. Optional second and third vertices ء ، هـ
  on the same arc (activity 4). Angle arcs at م and at جـ with live values. When جـ moves to the
  minor arc the angle becomes the one on the other side (supplementary) — shown in a second colour.
  Toggle «نصف دائرة»: snaps أ ، ب to the ends of a diameter (activity 6).
* **Model:** `ق(∡ أ م ب) = arc measure α`; inscribed angle `= α/2` when جـ is on the major arc,
  `= 180° − α/2` when جـ is on the minor arc; with the semicircle toggle α = 180° ⇒ 90°.
* **Sliders / toggles:** `α` قياس القوس أ ب 10°–350° (default 80°); `t` موضع الرأس جـ on the arc
  (0–1); toggles «أظهر ء ، هـ» (three inscribed angles on the same arc), «نصف دائرة».
* **Readouts:** «قياس القوس أ ب», «ق(∡ أ م ب)», «ق(∡ أ جـ ب)» (and ء ، هـ), «النسبة» = inscribed ÷
  central (always ½ on the major arc).
* **Guided tour:**
  1. «حرّك الرأس جـ» — α = 80°, move t. «القياس لا يتغير ما دام جـ على القوس نفسه.»
  2. «مثال الكتاب» — α = 80°. «ق(∡ أ جـ ب) = ½ × ٨٠° = ٤٠° ، وكذلك ق(∡ أ ء ب) = ٤٠°.»
  3. «النشاط (٤): ثلاث زوايا على القوس نفسه» — show ء ، هـ. «الزوايا الثلاث متساوية.»
  4. «النشاط (٦): في نصف دائرة» — semicircle on. «الزاوية المحيطية المرسومة في نصف دائرة قائمة.»
  5. «على القوس الآخر» — move جـ to the minor arc. «الزاويتان على جانبي الوتر متكاملتان (الشكل الرباعي
     الدائري، الدرس ٥ – ٧).»

## 4. `scenes/u5-tangent-radius.json` — المماس ونصف القطر

* **Lesson / page:** u5l8, PDF page 47 (after theorem 5-10, before its corollaries).
* **What it shows:** a circle (centre م, radius `r`), a point ب on the circle (draggable angle `β`),
  the radius م ب, and a line through ب making angle `ψ` with the radius. The second intersection of
  the line with the circle (when it exists) is shown as a dot ج with the chord ب ج highlighted; when
  `ψ = 90°` the line touches at ب only and turns unit colour with a right-angle mark. A draggable point
  س on the line shows `|م س|` (always > r on the tangent). Mode 2 «مماسان من نقطة خارجية»: an
  external point أ at distance `D` from م with both tangents أ ب ، أ جـ, radii م ب ، م جـ, the
  segment أ م (dashed) bisecting the angle, and equal ticks on أ ب ، أ جـ.
* **Model:** chord length for a line through ب at angle ψ to the radius: `|ب ج| = 2r·|cos ψ|`;
  tangent when ψ = 90°. Mode 2: tangent length `L = √(D² − r²)`; `ق(∡ ب أ جـ) = 2·arcsin(r/D)`;
  `ق(∡ ب م جـ) = 180° − ق(∡ ب أ جـ)`.
* **Sliders / toggles:** `r` 1–5 cm (default 3); `β` موضع نقطة التماس 0–360°; `ψ` الزاوية مع نصف القطر
  10°–170°; `mode` «مماس عند نقطة» / «مماسان من نقطة خارجية»; `D` بعد النقطة أ 3.2–12 cm.
* **Readouts:** «ق(∡ بين المستقيم ونصف القطر)», «عدد النقاط المشتركة», «|م س|» ; in mode 2:
  «|أ ب|», «|أ جـ|», «ق(∡ ب أ جـ)», «ق(∡ ب م جـ)», «مجموعهما = ١٨٠°».
* **Guided tour:**
  1. «أدر المستقيم حول ب» — ψ from 30° to 150°. «يقطع الدائرة في نقطتين ما لم يكن عمودياً على م ب.»
  2. «المماس عمودي على نصف القطر» — ψ = 90°. «نقطة مشتركة واحدة فقط، وكل نقطة أخرى على المستقيم أبعد
     عن المركز من نصف القطر.»
  3. «مماسان من نقطة خارجية» — mode 2. «المماسان متطابقان، و أ م ينصف الزاوية بينهما.»
  4. «مثال (٢) من الكتاب» — set D so that ق(∡ ب أ جـ) = ٧٠° (D = r / sin 35°). «ق(∡ ب م جـ) =
     ٣٦٠° − (٧٠° + ٩٠° + ٩٠°) = ١١٠°.»

## 5. `scenes/u5-two-circles.json` — الأوضاع النسبية لدائرتين

* **Lesson / page:** u5l9, PDF page 56 (after the three cases and before theorem 5-13).
* **What it shows:** two circles: م₁ fixed at the origin with radius `r₁`, م₂ on the x-axis at
  distance `d` with radius `r₂`. The line of centres (dashed) with its length shown; radii drawn to a
  common point when one exists. Common points are dots: one (tangency, label أ, lying on the line of
  centres) or two (أ ، ب) with the common chord أ ب highlighted and a right-angle mark where it meets
  the line of centres, plus equal ticks showing that it is bisected. A number line under the scene
  marks `r₁ − r₂`, `r₁ + r₂` and the current `d`, coloured by region.
* **Model:** with `r₁ ≥ r₂`: `d > r₁ + r₂` متباعدتان; `d = r₁ + r₂` متماستان من الخارج;
  `r₁ − r₂ < d < r₁ + r₂` متقاطعتان; `d = r₁ − r₂` متماستان من الداخل; `d < r₁ − r₂` إحداهما داخل
  الأخرى (`d = 0` متحدتا المركز). Intersection: `x = (d² + r₁² − r₂²)/(2d)`, `y = ±√(r₁² − x²)`,
  common chord length `2|y|`. Snap to tangency within 0.05 cm.
* **Sliders / toggles:** `r₁` 1–6 cm (default 3); `r₂` 1–6 cm (default 2); `d` البعد بين المركزين
  0–12 cm (default 7); toggle «أظهر الوتر المشترك».
* **Readouts:** «|م₁ م₂|», «نق₁ + نق₂», «نق₁ − نق₂», the case name in Arabic, «م₁ ∩ م₂» as a set
  (∅ / {أ} / {أ ، ب}), «طول الوتر المشترك».
* **Guided tour:**
  1. «دائرتان متباعدتان» — d = 7. «البعد أكبر من مجموع نصفي القطرين.»
  2. «تمرين (١ ب) من الكتاب: تماس من الخارج» — r₁ = 3, r₂ = 2, d = 5. «البعد = ٣ + ٢ = ٥ سم، ونقطة
     التماس على خط المركزين.»
  3. «متقاطعتان» — d = 3.5. «خط المركزين عمودي على الوتر المشترك وينصفه (مبرهنة ٥ – ١٤).»
  4. «تمرين (١ أ): تماس من الداخل» — d = 1. «البعد = ٣ − ٢ = ١ سم.»
  5. «إحداهما داخل الأخرى» — d = 0.5, then 0. «لا نقاط مشتركة؛ وعند البعد صفر تكونان متحدتي المركز.»

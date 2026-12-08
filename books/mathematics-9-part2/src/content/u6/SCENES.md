# Unit 6 — 3D scene proposals (QScene) — «الهندسة الإحداثية والتحويلات»

Five scenes, all flat geometry on a coordinate grid in the plane z = 0, viewed from the front
(orthographic camera, auto-rotate off; a slight tilt is allowed only for depth cues). Each has a
`scene3d` placeholder (`origin: "added"`) at the place given. Common conventions:

* Grid from −10 to 10 on both axes, 1 unit per square, axes labelled «س» (horizontal) and «ص»
  (vertical) as in the book, origin labelled «و». Draggable points snap to half units (toggle
  «التقريب إلى الشبكة» on by default).
* Point labels as the book prints them (أ ، ب ، جـ ، ء …; the book's fourth letter is «ء»); images get
  the subscript ١ (أ١ ، ب١ …). Arabic-Indic digits in readouts, «٫» as the decimal separator, angles in
  degrees, lengths in length units («وحدة طولية»).
* Unit colour `#2E7D4F`: the original figure dark grey, its image in the unit colour, the
  transformation's element (axis, arrow, centre, rays) in cyan as in the book's figures, equal-length
  ticks and right-angle marks in cyan.
* The four transformation scenes share one triangle model (vertices أ ، ب ، جـ draggable) so the
  student meets the same object four times; each shows a live table «الأصل / الصورة» of coordinates,
  side lengths and angle measures, with a check mark beside every pair that is equal.

---

## 1. `scenes/u6-distance-midpoint.json` — البعد بين نقطتين ومنتصف القطعة

* **Lesson / page:** u6l1, PDF page 68 (after the distance law, before example 1). Reused by u6l2
  (midpoint), which has no placeholder of its own.
* **What it shows:** two draggable points أ(س١ ، ص١) and ب(س٢ ، ص٢), the segment أ ب, and the right
  triangle with legs parallel to the axes (dashed, right-angle mark at the corner جـ(س٢ ، ص١)). The leg
  lengths are written on the legs. The midpoint م of أ ب is a dot with dashed drop-lines to both axes,
  showing that its coordinates are the midpoints of the projections (activity of lesson 6-2).
* **Model:** `|أ ب| = √((س٢ − س١)² + (ص٢ − ص١)²)`; midpoint `م = ((س١ + س٢)/2 ، (ص١ + ص٢)/2)`.
  The readout shows the exact surd (`√٦٥`) when the square is not a perfect square, and its value to two
  decimals.
* **Sliders / toggles:** the four coordinates (−8 to 8) as alternatives to dragging; toggles «إظهار
  المثلث القائم», «إظهار المنتصف», «إظهار الإسقاطات على المحورين».
* **Readouts:** «س٢ − س١», «ص٢ − ص١», «|أ ب|² », «|أ ب|», «م».
* **Guided tour:**
  1. «المثلث القائم» — أ(٢ ، ١) ، ب(٦ ، ٤). «الضلعان ٤ و ٣ ، إذن |أ ب| = √(١٦ + ٩) = ٥ (فيثاغورس).»
  2. «مثال (١) من الكتاب» — أ(٥ ، ٢) ، ب(−٢ ، −٢). «الفرقان −٧ و −٤ ؛ |أ ب| = √(٤٩ + ١٦) = √٦٥ .
     الإشارة لا تؤثر لأننا نربّع الفرق.»
  3. «الترتيب لا يهم» — swap أ and ب. «|ب أ| = |أ ب| .»
  4. «منتصف القطعة» — show midpoint, أ(١ ، ٢) ، ب(٦ ، ١٤) (مثال (١) في الدرس ٦ – ٢). «م(٣٫٥ ، ٨) :
     كل إحداثي هو متوسط الإحداثيين المناظرين.»
  5. «تحقق بالبعد» — show |أ م| and |م ب| as two equal readouts. «المنتصف على البعد نفسه من الطرفين.»

## 2. `scenes/u6-reflection.json` — الانعكاس في مستقيم

* **Lesson / page:** u6l3, PDF page 79 (after the properties box «الانعكاس في محور يحفظ الأطوال …
  قياس الزوايا», before example 1).
* **What it shows:** a triangle أ ب جـ (draggable vertices) and an axis ل (cyan line through a draggable
  point, direction angle `θ`). The image أ١ ب١ جـ١ in the unit colour. For each vertex a thin dashed
  segment to its image with a right-angle mark where it crosses ل and equal ticks on the two halves
  (the definition box on p.77). A vertex dragged onto ل turns into a fixed point (its image coincides).
* **Model:** reflection of point P in the line through Q with unit direction u:
  `P' = 2(Q + ((P − Q)·u)u) − P`. Special presets: ل = محور السينات gives `(س ، −ص)`, ل = محور
  الصادات gives `(−س ، ص)`.
* **Sliders / toggles:** `θ` ميل المحور 0–180° (default 90°, the ص-axis); position of ل; buttons
  «محور السينات» / «محور الصادات»; toggle «إظهار الأعمدة على المحور»; toggle «شكل متناظر» (replaces
  the triangle with an isosceles triangle or a rectangle so the student finds the axes of symmetry).
* **Readouts:** coordinates of أ ، ب ، جـ and their images; the three side lengths and three angles of
  both triangles with equality ticks; orientation readout «اتجاه الدوران حول الرؤوس: عكس عقارب الساعة
  / مع عقارب الساعة» (it flips — a property the book does not state, shown as an extra).
* **Guided tour:**
  1. «تعريف الانعكاس» — single point أ and its image. «المحور عمودي على أ أ١ وينصّفها.»
  2. «نقطة على المحور» — drag أ onto ل. «صورة النقطة الواقعة على محور الانعكاس هي النقطة نفسها.»
  3. «الخواص» — full triangle. «الأطوال والزوايا لم تتغير: الانعكاس يحفظ الأطوال وقياس الزوايا.»
  4. «مثال (٣) من الكتاب» — ل = محور الصادات, أ(٣ ، ٧) ، ب(٧ ، ٣). «أ١(−٣ ، ٧) ، ب١(−٧ ، ٣) والشكل
     أ ب ب١ أ١ متناظر حول محور الصادات.»
  5. «محور التناظر» — symmetric-shape toggle on. «إذا وقعت صورة الشكل عليه نفسه فالمحور محور تناظر.»

## 3. `scenes/u6-translation.json` — الانسحاب

* **Lesson / page:** u6l4, PDF page 89 (after the properties box «الانسحاب يحافظ على الأطوال …
  الزوايا», before example 2).
* **What it shows:** the triangle أ ب جـ and a translation arrow (cyan) whose tail is fixed at the
  origin and whose head is draggable, giving the vector `(ه ، ك)`. The image triangle and three parallel
  dashed arrows of the same length from each vertex to its image (the definition: same distance, same
  direction). An optional second step chains a reflection in the س-axis then a translation (example 3).
* **Model:** `(س ، ص) → (س + ه ، ص + ك)`; distance of the translation `√(ه² + ك²)`.
* **Sliders / toggles:** `ه` 0 to ±8, `ك` 0 to ±8 (or drag the arrow head); preset buttons «في اتجاه
  محور السينات الموجب ٤ وحدات» etc.; toggle «انعكاس ثم انسحاب» (two-stage, example 3).
* **Readouts:** «مقدار الانسحاب» and its direction in words when it is along an axis; coordinate table;
  side lengths and angles with equality ticks; «|أ أ١| = |ب ب١| = |جـ جـ١|».
* **Guided tour:**
  1. «المقدار والاتجاه» — arrow (٣ ، ٠). «كل نقطة تتحرك ٣ وحدات في الاتجاه نفسه: الانسحاب يتحدد
     بالمقدار والاتجاه.»
  2. «الأسهم متوازية ومتساوية» — arrow (٢ ، ٣). «القطع أ أ١ ، ب ب١ ، جـ جـ١ متوازية ومتساوية الطول.»
  3. «الخواص» — «الأطوال وقياسات الزوايا لم تتغير.»
  4. «مثال (٣) من الكتاب» — triangle س(−١ ، ٣) ، ص(−١ ، ١) ، ع(−٣ ، ١); reflect in the س-axis then
     translate ٤ units in the positive س direction. «س٢(٣ ، −٣) ، ص٢(٣ ، −١) ، ع٢(١ ، −١) .»

## 4. `scenes/u6-rotation.json` — الدوران حول نقطة

* **Lesson / page:** u6l5, PDF page 94 (after the definition box, before example 1).
* **What it shows:** a centre of rotation م (draggable, default the origin و), the triangle أ ب جـ and
  its image by the rotation `ء(م ، هـ°)`. For one chosen vertex, the two equal segments م أ and م أ١
  (equal ticks) and the angle arc أ م أ١ with its measure; a dotted circle of radius |م أ| shows the
  path of أ during the rotation. Positive angles rotate counter-clockwise, negative clockwise, as in
  the book.
* **Model:** `P' = M + R(هـ)(P − M)` with `R(هـ) = [[cos هـ, −sin هـ], [sin هـ, cos هـ]]`; with
  م = و: `ء(و ، +٩٠°) : (س ، ص) → (−ص ، س)`, `ء(و ، −٩٠°) : (س ، ص) → (ص ، −س)`.
* **Sliders / toggles:** `هـ` قياس الدوران −180° to +180° (default +60°, steps of 5°); position of م;
  buttons «+٩٠°», «−٩٠°», «١٨٠°»; toggle «إظهار مسار النقطة»; toggle «حرّك الدوران» (animate from 0 to
  هـ).
* **Readouts:** «|م أ|» and «|م أ١|» (always equal), «ق(∡ أ م أ١)», coordinate table, side lengths and
  angles with equality ticks.
* **Guided tour:**
  1. «تعريف الدوران» — هـ = +٦٠°. «|م أ| = |م أ١| وقياس الزاوية أ م أ١ = ٦٠° .»
  2. «الاتجاه» — هـ = −٥٠° (مثال (١) من الكتاب). «القياس السالب يعني الدوران مع اتجاه عقارب الساعة.»
  3. «المركز ثابت» — drag a vertex onto م. «صورة مركز الدوران هي المركز نفسه.»
  4. «مثال (٣) من الكتاب» — م = و, هـ = +٩٠°, points أ(٣ ، ٠) ، ب(٣ ، ٢) ، هـ(−٢ ، −١). «الصور
     (٠ ، ٣) ، (−٢ ، ٣) ، (١ ، −٢) : القاعدة (س ، ص) ← (−ص ، س).» Then −٩٠°: «(ص ، −س)».
  5. «الخواص» — «الدوران يحافظ على الأطوال وقياس الزوايا.»

## 5. `scenes/u6-enlargement.json` — التكبير

* **Lesson / page:** u6l6, PDF page 102 (after the notation «ت : (س ، ص) → (ن س ، ن ص)», before
  example 1).
* **What it shows:** a centre م (draggable, default the origin و), the triangle أ ب جـ and its image by
  `ت(م ، ن)`. Three cyan rays from م through each vertex and on to its image, so the condition
  «أ١ ∈ م أ→» is visible; the readouts of |م أ| and |م أ١|. When `0 < ن < 1` the label «تصغير» appears and
  the image lies between م and the triangle.
* **Model:** `P' = M + ن (P − M)`; with م = و: `(س ، ص) → (ن س ، ن ص)`. Side ratio = ن, angle
  measures unchanged, area ratio = ن² (shown as an extra, matching added questions and review Q8).
* **Sliders / toggles:** `ن` معامل التكبير 0٫25–3 (default 2, steps of 0٫25); position of م; toggle
  «إظهار الأشعة من المركز»; toggle «إظهار المساحة».
* **Readouts:** «ن», «|م أ١| ÷ |م أ|», the three side ratios «|أ١ ب١| ÷ |أ ب|» …, both triangles'
  angles with equality ticks, «المساحة» of both and their ratio.
* **Guided tour:**
  1. «شرطا التكبير» — ن = ٢, one point. «أ١ تقع على الشعاع م أ ، و |م أ١| ÷ |م أ| = ٢ .»
  2. «النشاط (٣) من الكتاب» — م = و, ن = ٣, أ(٢ ، ٢) ، ب(٢ ، −١) ، جـ(−٢ ، −١). «الصور (٦ ، ٦) ،
     (٦ ، −٣) ، (−٦ ، −٣)؛ الأضلاع ٣ ، ٤ ، ٥ تصبح ٩ ، ١٢ ، ١٥ والزاوية عند ب١ ما زالت قائمة.»
  3. «تصغير» — ن = ٠٫٥ (مثال (٢-ب)). «عندما ٠ < ن < ١ تكون الصورة أصغر وأقرب إلى المركز.»
  4. «صورة المركز» — drag a vertex onto م. «صورة مركز التكبير هي النقطة نفسها.»
  5. «المساحة» — area toggle, ن = ٣. «الأطوال × ٣ لكن المساحة × ٩ = ن² (مربع طوله ٢ سم يصبح ٦ سم
     ومساحته ٣٦ سم²: تمارين عامة [٨]).»

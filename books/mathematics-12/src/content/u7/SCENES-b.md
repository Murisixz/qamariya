# Unit 7 «التكامل»: 3D scene proposals for part B

Part B covers u7l3–u7l6 (PDF 237–258). The interactive material is in u7l6 «تطبيقات التكامل». The substitution, by-parts and partial-fraction lessons are algebraic and gain little from 3D, so all three proposals are for u7l6.

Each scene already has a `scene3d` placeholder block (`origin: "added"`) in `l6.json` at the place given below.

Conventions for all three scenes:
* Arabic labels, readouts and tour text, with Arabic-Indic digits.
* Angles in degrees on the sliders; π shown in readouts (for example «٨π ÷ ٣ ≈ ٨٫٣٨»).
* UI accent colour: the unit colour `#A33F6B`.
* Shared colour code:
  * upper or outer curve: magenta `#A33F6B`;
  * lower or inner curve: teal `#2BA6A0`;
  * region and solid: translucent light magenta `#E9B7CB` (alpha 0.45);
  * the moving strip, disk or washer: solid orange `#F2994A`;
  * axes: dark grey `arrow`s labelled «س» and «ص».
* Parts A and B use different scene file names (`u7-riemann-sum`, `u7-antiderivative-family` and `u7-integral-mean-value` belong to part A).

---

## 1. `scenes/u7-area-between-curves.json`: المساحة بين منحنيين (شرائح رأسية)

* **Lesson / page:** u7l6, PDF 251. The placeholder is right after مثال (٧ − ٣١), whose answer is 64/3, and before مثال (٧ − ٣٢). The scene also covers مثال (٧ − ٢٨) and مثال (٧ − ٣٢).
* **What it shows:** a flat stage (camera facing the xy-plane, orbit off, pan and zoom on) with a grid.
  * **Functions:** the upper function f (magenta `curve`) and the lower function g (teal `curve`) on [a, b]. The region between them is filled in light magenta.
  * **The moving strip:** a thin orange vertical rectangle (a box of width Δx) at position x. Its bottom is at g(x) and its top at f(x). It carries a label «د(س) − ق(س)» beside its height and a dimension mark «Δس» under it.
  * **Strip sum:** n equal strips (`repeat`), drawn as translucent orange rectangles, show the approximation Σ (f − g)·Δx.
  * **Area graph:** a small `plot` panel (top-left) draws the accumulated area A(x) = ∫ₐˣ (f − g) dt as x moves from a to b. It ends at the exact value.
* **Model (presets in a menu):**
  1. **مثال (٧ − ٣١):** f(x) = 6x − x², g(x) = x² − 2x, [0, 4], f − g = 8x − 2x², exact area 64/3 ≈ 21.33. The intersection points (0, 0) and (4, 8) are marked with white spheres and labelled «(٤ ، ٨)».
  2. **مثال (٧ − ٢٨):** f(x) = 4x − x², g(x) = 0, [1, 3], exact area 22/3 ≈ 7.33. The rest of the parabola on [0, 4] is drawn faintly.
  3. **مثال (٧ − ٣٢):** f(x) = cos x on [0, π] against the x-axis.
     * On [π/2, π] the strip is drawn below the axis. The «المساحة» readout adds |f − 0|, while a second readout «قيمة التكامل» adds the signed value.
     * At the end the area readout shows 2 and the integral readout shows 0, which illustrates the book's «ملاحظة» about changing the sign.
* **Sliders / toggles:**
  * `x` «موضع الشريحة س»: from a to b (step 0.01), default a.
  * `n` «عدد الشرائح ن»: 1 to 60, integer, default 8.
  * menu «المثال»: the three presets above.
  * toggle «إظهار الشرائح»: on/off.
  * button «اسحب الشريحة»: animates x from a to b over 4 s.
* **Readouts:**
  * «طول الشريحة د(س) − ق(س) = …»
  * «مجموع الشرائح = …» (3 decimals)
  * «المساحة الحقيقية = …» (exact fraction and decimal)
  * «قيمة التكامل = …» (preset 3 only)
* **Guided tour (Arabic):**
  1. «لإيجاد المساحة بين منحنيين نوجد أولاً نقاط تقاطعهما، فهي حدود التكامل. هنا: ٦س − س² = س² − ٢س ⟸ س = ٠ أو س = ٤.» (preset 1; highlight the two intersection points)
  2. «عند كل موضع س نرسم شريحة رأسية عرضها Δس وطولها د(س) − ق(س): المنحنى الأعلى ناقص المنحنى الأسفل.» (move `x` to 1.5; highlight the strip)
  3. «اجمع الشرائح: كلما زاد عددها اقترب مجموع مساحاتها من المساحة الحقيقية.» (animate `n` from 4 to 60)
  4. «مثال (٧ − ٣١): سط = ∫ من ٠ إلى ٤ للمقدار (٨س − ٢س²) ءس = (٤س² − ⅔ س³) من ٠ إلى ٤ = ٦٤ ÷ ٣ ≈ ٢١٫٣٣ وحدة مربعة.» (press «اسحب الشريحة»; the plot panel ends at 21.33)
  5. «مثال (٧ − ٣٢): الجزء من منحنى جتا س الواقع تحت محور السينات يعطي تكاملاً سالباً؛ لذلك نغيّر إشارته عند حساب المساحة، فتكون المساحة ١ + ١ = ٢ بينما قيمة التكامل صفر.» (preset 3)

---

## 2. `scenes/u7-solid-revolution-x.json`: توليد جسم دوراني حول محور السينات (أقراص وحلقات)

* **Lesson / page:** u7l6, PDF 254. The placeholder is right after مثال (٧ − ٣٣) (15π/2). The scene also covers مثال (٧ − ٣٤) (16π/15), مثال (٧ − ٣٥) (washer, 250π) and the cylinder, cone and ball of شكل (٧ − ٩).
* **What it shows:** a real 3D stage (orbit on). The x-axis is horizontal, and the y and z axes are drawn as thin grey arrows.
  * **The plane region:** the region under y = f(x) on [a, b], filled light magenta in the xy-plane, with its boundary curve in magenta.
  * **The solid:** a `surface` of revolution with x = u, y = f(u)·cos v, z = f(u)·sin v, u ∈ [a, b], v ∈ [0, θ]. Here θ is the rotation slider, so the solid grows as θ goes from 0° to 360°. The surface is translucent light magenta with a darker mesh.
  * **End caps:** discs at x = a and x = b, drawn when θ = 360°.
  * **The slice:** an orange disk at position x with radius f(x) and thickness Δx, drawn as a thin cylinder. When the washer toggle is on, it becomes a washer with outer radius f(x) and inner radius g(x). The inner surface (x = u, y = g(u) cos v, z = g(u) sin v) is drawn in teal.
  * **Disk stack:** n disks (`repeat`) that approximate the volume.
* **Model (presets in a menu):**
  1. **مثال (٧ − ٣٣):** f(x) = √(x + 1), [0, 3], V = π∫₀³ (x + 1) dx = 15π/2 ≈ 23.56.
  2. **مثال (٧ − ٣٤):** f(x) = 2x − x², [0, 2], V = π∫₀² (2x − x²)² dx = 16π/15 ≈ 3.351.
  3. **مثال (٧ − ٣٥) «حلقات»:** f(x) = x + 8 (outer), g(x) = x² + 2 (inner), [−2, 3]. V = π∫ (f² − g²) dx = **250π ≈ 785.4**.
     * The readout should show 250π. The tour mentions that the book prints «٢٥π» by mistake.
     * Scale the y and z axes by 0.25 on screen so the solid fits; label the scale.
  4. **«أسطوانة / مخروط / كرة» (شكل ٧ − ٩):**
     * f(x) = r on [0, h] gives a cylinder, πr²h;
     * f(x) = (r/h)·x on [0, h] gives a cone, πr²h/3;
     * f(x) = √(r² − x²) on [−r, r] gives a ball, 4πr³/3;
     * with sliders r and h.
* **Volume formulas:**
  * disk: V = π∫ₐᵇ f(x)² dx;
  * washer: V = π∫ₐᵇ (f(x)² − g(x)²) dx;
  * disk sum: V_n = Σ π f(x_k)² Δx with midpoints x_k.
* **Sliders / toggles:**
  * `theta` «زاوية الدوران»: 0° to 360°, default 0°.
  * `x` «موضع القرص س»: a to b.
  * `n` «عدد الأقراص ن»: 1 to 60, default 6.
  * `r` «نق» (1 to 3) and `h` «الارتفاع ل» (1 to 5): preset 4 only.
  * menu «المثال»: the four presets above.
  * toggle «إظهار الأقراص»: on/off.
  * button «دوّر»: animates θ from 0° to 360° over 4 s.
* **Readouts:**
  * «نصف قطر القرص = د(س) = …»
  * «مساحة وجه القرص = π (د(س))² = …»
  * «مجموع أحجام الأقراص = …»
  * «الحجم الحقيقي = …» (as a multiple of π and as a decimal)
* **Guided tour (Arabic):**
  1. «هذه المنطقة المحصورة بين منحنى د(س) = √(س + ١) ومحور السينات على الفترة [٠ ، ٣]. اسحب زاوية الدوران لتدور المنطقة حول محور السينات.» (preset 1; animate θ to 360°)
  2. «كل مقطع رأسي في الجسم قرص دائري نصف قطره د(س)، ومساحة وجهه π (د(س))².» (move `x`; highlight the orange disk)
  3. «نقطّع الجسم إلى أقراص رقيقة سمكها Δس ونجمع أحجامها؛ كلما زاد عددها اقترب المجموع من الحجم: ح = π ∫ (د(س))² ءس (مبرهنة ٧ − ١١).» (n from 4 to 60)
  4. «مثال (٧ − ٣٣): ح = π ∫ من ٠ إلى ٣ للمقدار (س + ١) ءس = (π ÷ ٢)(س + ١)² من ٠ إلى ٣ = ١٥π ÷ ٢ ≈ ٢٣٫٥٦ وحدة مكعبة.»
  5. «مثال (٧ − ٣٥): المنطقة بين المستقيم ص = س + ٨ والقطع ص = س² + ٢ تولّد جسماً مجوّفاً؛ المقطع حلقة مساحتها π[(د(س))² − (هـ(س))²]. الحجم ٢٥٠π (طُبع في الكتاب ٢٥π خطأً).» (preset 3; washer on)

---

## 3. `scenes/u7-solid-revolution-y.json`: الدوران حول محور الصادات

* **Lesson / page:** u7l6, PDF 257. The placeholder is right after مثال (٧ − ٣٨) (8π/3), at the end of the lesson's teaching text. The scene also covers مثال (٧ − ٣٦) (32π/5) and مثال (٧ − ٣٧) (cylinder πr²h).
* **What it shows:** a 3D stage with the y-axis **vertical**, so it is the rotation axis.
  * **The region in the xy-plane:** the region between x = T(y) (outer, magenta) and x = H(y) (inner, teal, optional) for y ∈ [a, b].
  * **The solid:** a `surface` with x = T(u)·cos v, y = u, z = T(u)·sin v, u ∈ [a, b], v ∈ [0, θ]. When there is an inner curve, a second surface with H(u) cuts out the hole.
  * **The slice:** an orange horizontal washer at height y, with outer radius T(y) and inner radius H(y).
  * **The two descriptions:** a small side panel shows the region again in the xy-plane with both descriptions of each curve, «ص = س²» ⟷ «س = √ص» and «ص = ٢س» ⟷ «س = ص ÷ ٢». This stresses that for rotation about the y-axis the curves must be written as x in terms of y.
* **Model (presets):**
  1. **مثال (٧ − ٣٨):** T(y) = √y, H(y) = y/2, [0, 4], V = π∫₀⁴ (y − y²/4) dy = 8π/3 ≈ 8.378. The intersection points (0, 0) and (2, 4) are marked.
  2. **مثال (٧ − ٣٦):** T(y) = (y − 2)², H = 0, [0, 2], V = π∫₀² (y − 2)⁴ dy = 32π/5 ≈ 20.11.
  3. **مثال (٧ − ٣٧):** T(y) = r, H = 0, [0, h] (the rectangle أ ب م جـ). V = πr²h, with sliders r (0.5–3) and h (1–5).
* **Volume formulas:**
  * V = π∫ₐᵇ (T(y)² − H(y)²) dy;
  * washer sum: Σ π (T(y_k)² − H(y_k)²) Δy.
* **Sliders / toggles:**
  * `theta` «زاوية الدوران»: 0°–360°.
  * `y` «ارتفاع الحلقة ص»: a to b.
  * `n` «عدد الحلقات ن»: 1–60.
  * menu «المثال».
  * toggle «إظهار الحلقات».
  * button «دوّر».
* **Readouts:**
  * «نصف القطر الخارجي تا(ص) = …»
  * «نصف القطر الداخلي هـ(ص) = …»
  * «مساحة الحلقة = …»
  * «مجموع الحلقات = …»
  * «الحجم الحقيقي = …»
* **Guided tour (Arabic):**
  1. «عند الدوران حول محور الصادات نكتب كل منحنى على الصورة س = تا(ص): المنحنى ص = س² يصبح س = √ص، والمستقيم ص = ٢س يصبح س = ص ÷ ٢.» (preset 1; highlight the side panel)
  2. «نقاط التقاطع: ص ÷ ٢ = √ص ⟸ ص² − ٤ص = ٠ ⟸ ص = ٠ أو ص = ٤، فحدود التكامل على محور الصادات من ٠ إلى ٤.» (highlight the intersection points)
  3. «اسحب زاوية الدوران: المنطقة تولّد جسماً مجوّفاً، وكل مقطع أفقي فيه حلقة نصف قطرها الخارجي √ص والداخلي ص ÷ ٢.» (θ to 360°, move `y`)
  4. «مثال (٧ − ٣٨): ح = π ∫ من ٠ إلى ٤ للمقدار (ص − ¼ص²) ءص = π (½ص² − ص³ ÷ ١٢) من ٠ إلى ٤ = ٨π ÷ ٣ ≈ ٨٫٣٨ وحدة مكعبة.» (n from 4 to 60)
  5. «مثال (٧ − ٣٧): دوران المستطيل أ ب م جـ حول محور الصادات يولّد أسطوانة؛ ح = π ∫ من ٠ إلى ع لـ نق² ءص = π نق² ع. غيّر نق وع وتحقق من القانون.» (preset 3)

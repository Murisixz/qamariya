# Unit 7 (part A) — 3D scene proposals (QScene) — «التكامل»

Part A covers lessons u7l1 «التكامل المحدد» and u7l2 «التكامل غير المحدد» (PDF 212–237).
Three scenes are proposed; a `scene3d` placeholder block (`origin: "added"`) is already in the lesson
at the place given. Labels, readouts and tour texts are in Arabic with Arabic-Indic digits; angles in
radians. UI accents use the unit colour `#A33F6B`.

Shared colour code: function curve = dark magenta `#A33F6B`; rectangles = translucent teal
`#2BA6A0` (alpha 0.45) with darker teal edges; exact area under the curve = light magenta fill
`#E9B7CB` (alpha 0.35); sample points = small white spheres with a black outline; axes = dark grey
`arrow`s labelled «س» and «ص». All three scenes are flat 2D stages (camera looking straight at the
xy-plane, orbit disabled, pan/zoom allowed) because the content is a planar area.

---

## 1. `scenes/u7-riemann-sum.json` — مجموع ريمان يقترب من المساحة

* **Lesson / page:** u7l1, PDF page 213 (right after الصيغة (٧ – ١) «سط = نها مجـ د(س*ر) Δسر»),
  before box «تذكّر أن». It illustrates شكل (٧ – ١) (PDF 212), مثال (٧ – ١) and مثال (٧ – ٢).
* **What it shows:** a grid stage −0.5 ≤ س ≤ 4.5, −0.5 ≤ ص ≤ 14.
  * The function curve y = f(x) (`curve`, magenta) over the chosen interval [a, b], with the exact
    area under it shaded light magenta.
  * n rectangles (`repeat` of a thin box / quad): rectangle r has base [x_{r−1}, x_r] with
    x_r = a + r·(b − a)/n and height f(x*_r). The sample point x*_r is drawn as a white sphere on the
    curve with a dashed vertical `rod` down to the x-axis (as in شكل (٧ – ١)).
  * Labels under the axis: «س٠ = أ» at a, «سن = ب» at b, and «Δسر» bracket under one highlighted
    rectangle (the third one, drawn slightly darker) with the label «د(س*ر)» beside its height.
  * A small `plot` panel (top-left) of the Riemann sum S_n against n (dots for n = 1 … 100) with a
    dashed horizontal line at the exact integral, so the convergence is visible.
* **Model:**
  * Functions selectable from a menu:
    * f₁(x) = x + 1 on [0, 4] (مثال (٧ – ١)), exact area 12;
    * f₂(x) = x² + x + 1 on [1, 3] (مثال (٧ – ٢)), exact area 44/3 ≈ 14.667;
    * f₃(x) = x² on [0, 2] (مثال (٧ – ٣) with أ = ٠ ، ب = ٢), exact area (b³ − a³)/3 = 8/3.
  * Δx = (b − a)/n; x*_r = a + r·Δx (right end, the book's choice), or a + (r − 1)·Δx (left end), or
    a + (r − ½)·Δx (midpoint).
  * S_n = Σ_{r=1}^{n} f(x*_r)·Δx. For f₁ with right ends, S_n = (12n + 8)/n (the book's formula);
    for f₂, S_n = (44n² + 30n + 4)/(3n²).
* **Sliders / toggles:**
  * `n` «عدد الفترات الجزئية ن»: 1 to 100, integer, default 4.
  * menu «الدالة»: the three functions above (changes a, b and the curve).
  * toggle group «موضع النقطة س*ر»: «الطرف الأيمن» (default) / «الطرف الأيسر» / «المنتصف».
  * button «ن → ∞» that animates n from its current value to 100 over 5 s.
* **Readouts:** «ن = …», «Δسر = …», «مجموع ريمان = …» (4 decimals), «المساحة الحقيقية = …»,
  «الفرق = …».
* **Guided tour (Arabic):**
  1. «قسّمنا الفترة [أ ، ب] إلى ن فترة جزئية متساوية، طول كل منها Δسر = (ب − أ) ÷ ن، ورسمنا على كل فترة مستطيلاً ارتفاعه د(س*ر).»
  2. «مجموع مساحات المستطيلات هو مجموع ريمان، وهو قيمة تقريبية للمساحة تحت المنحنى. لاحظ الأجزاء الزائدة أو الناقصة عن المنحنى.»
  3. «مثال (٧ – ١): الدالة د(س) = س + ١ على [٠ ، ٤]. عند ن = ٤ يكون المجموع (١٢ × ٤ + ٨) ÷ ٤ = ١٤، وعند ن = ١٠ يكون ١٢٫٨، وعند ن = ١٠٠ يكون ١٢٫٠٨.» (the slider jumps to 4, 10, 100)
  4. «اضغط "ن → ∞": المجموع يقترب من ١٢ وحدة مربعة، وهي المساحة الحقيقية: سط = نها مجـ د(س*ر) Δسر (الصيغة ٧ – ١).»
  5. «غيّر الدالة إلى د(س) = س² + س + ١ على [١ ، ٣] (مثال ٧ – ٢) وجرّب الطرف الأيسر والمنتصف: كل الاختيارات تقترب من النهاية نفسها ٤٤ ÷ ٣ ≈ ١٤٫٦٧.»

---

## 2. `scenes/u7-antiderivative-family.json` — عائلة الدوال الأصلية وثابت التكامل

* **Lesson / page:** u7l2, PDF page 225 (after «يسمّى ث ثابت التكامل», before مبرهنة (٧ – ٧)).
  It also supports تطبيقات التكامل غير المحدد, مثال (٧ – ٩) (PDF 227).
* **What it shows:** a grid stage −4 ≤ س ≤ 4, −20 ≤ ص ≤ 20 (y scaled ×0.25 on screen).
  * A family of curves y = F(x) + c for c = −10, −8, …, 10 drawn as thin grey `curve`s, and one
    highlighted magenta curve for the current c.
  * A vertical dashed "probe" line at x = x₀ (draggable). At the point where it meets each curve, a
    short red tangent segment is drawn; all tangent segments are parallel (same slope f(x₀)).
  * An optional slope field (`repeat` of short grey segments on a 17 × 11 lattice, each with slope
    f(x)) that the curves follow.
  * An optional point P (white sphere) the curve must pass through; when on, the curve through P
    is drawn thick and labelled with its equation.
* **Model:**
  * menu «الدالة د(س)»:
    * f(x) = 2x, F(x) = x² (the book's ل(س) = س² + ث);
    * f(x) = 3x², F(x) = x³ (the book's opening example ل(س) = س³ + ٢/٥);
    * f(x) = 2x² − 2x + 3/x² + 5, F(x) = (2/3)x³ − x² − 3/x + 5x (مثال (٧ – ٩); domain x > 0, drawn
      for 0.3 ≤ x ≤ 4).
  * Highlighted curve y = F(x) + c; tangent slope at x₀ is f(x₀) for every c.
  * With «مرور بنقطة» on: c = y_P − F(x_P).
* **Sliders / toggles:**
  * `c` «ثابت التكامل ث»: −20 to 20, step 0.1, default 0.
  * `x0` «موضع خط المقارنة س٠»: over the drawn domain, default 1.
  * toggles «إظهار حقل الميول», «إظهار العائلة», «مرور بنقطة» (with two number fields for P,
    default (٣ ، ٧)).
* **Readouts:** «ل(س) = … + ث», «ث = …», «الميل عند س٠ = د(س٠) = …», and, when the point is on,
  «ل(س_P) = …».
* **Guided tour (Arabic):**
  1. «المنحنيات الرمادية كلها من الشكل ص = س² + ث. حرّك خط المقارنة: المماسات الحمراء متوازية، أي أن للمنحنيات جميعها المشتقة نفسها ٢س.»
  2. «حرّك المنزلق ث: المنحنى ينسحب رأسياً ولا يتغير شكله؛ لذلك نكتب ∫ ٢س ءس = س² + ث، ويسمّى ث ثابت التكامل.»
  3. «هذا ما تقوله المبرهنة (٧ – ٧): دالتان لهما المشتقة نفسها لا تختلفان إلا بثابت.»
  4. «مثال (٧ – ٩): اختر الدالة د(س) = ٢س² − ٢س + ٣/س² + ٥ وفعّل "مرور بنقطة" عند (٣ ، ٧). المنحنى الوحيد من العائلة الذي يمر بها هو الذي ثابته ث = −١٦.» (c jumps to −16 and the readout shows ل(٣) = ٧)
  5. «فعّل حقل الميول: الدالة الأصلية منحنى "يسير" مع الميول المعطاة، والنقطة تحدد أي منحنى نختار.»

---

## 3. `scenes/u7-integral-mean-value.json` — مبرهنة الحدين ومبرهنة القيمة المتوسطة

* **Lesson / page:** u7l2, PDF page 230 (after شكل (٧ – ٢) «التفسير الهندسي لمبرهنة القيمة
  المتوسطة», before مثال (٧ – ١٣)). It also illustrates مبرهنة (٧ – ٦) of u7l1 (PDF 221) and
  مثال (٧ – ٧) أ.
* **What it shows:** a grid stage 0 ≤ س ≤ 10, −1 ≤ ص ≤ 4.
  * The curve y = f(x) on [a, b] (magenta) with the area under it shaded light magenta.
  * Three rectangles on the same base [a, b], each toggled separately:
    * «مستطيل الحد الأدنى»: height k = min f on [a, b] (blue outline `#2E6FD8`);
    * «مستطيل الحد الأعلى»: height l = max f on [a, b] (red outline `#C0392B`);
    * «المستطيل المكافئ»: height f(c) (filled teal), with the point (c, f(c)) marked on the curve and
      a dashed vertical `rod` from (c, 0) — as in شكل (٧ – ٢).
  * A `plot`-style horizontal bar at the bottom comparing the three numbers k(b − a) ≤ ∫ ≤ l(b − a).
* **Model:**
  * menu «الدالة»:
    * f(x) = √x on [0, 9] (مثال (٧ – ١٣)): ∫ = 18, mean value 2, c = 4;
    * f(x) = 2/(x + 1) on [1, 3] (مثال (٧ – ٧) أ): k = 1/2, l = 1, bounds 1 ≤ ∫ ≤ 2, ∫ = 2 ln 2 ≈ 1.386,
      c = 2/ln 2 − 1 ≈ 1.885;
    * f(x) = 3x² + 2x on [−2, 3] (مثال (٧ – ١٤)): ∫ = 40, mean value 8, two values c = −2 and c = 4/3
      (both drawn; stage rescales to −3 ≤ س ≤ 4, −2 ≤ ص ≤ 35).
  * mean value m = (1/(b − a))·∫_a^b f(x) dx; c solves f(c) = m (all solutions in [a, b] shown).
  * k and l computed numerically (sampling 400 points).
* **Sliders / toggles:**
  * menu «الدالة» as above; sliders `a` and `b` «حدا التكامل» within the function's domain
    (defaults as listed).
  * a free slider `h` «ارتفاع مستطيل تجريبي» from k to l: the student moves a test rectangle until its
    area equals the area under the curve; a «تحقق» button snaps it to f(c).
  * toggles for each of the three rectangles.
* **Readouts:** «ك = …», «ل = …», «ك(ب − أ) = …», «∫ = …», «ل(ب − أ) = …», «د(جـ) = …»,
  «جـ = …» (3 decimals).
* **Guided tour (Arabic):**
  1. «المساحة تحت المنحنى محصورة بين مستطيلين لهما القاعدة نفسها: ارتفاع الأول أصغر قيمة للدالة ك، وارتفاع الثاني أكبر قيمة ل. هذه مبرهنة الحدين (٧ – ٦).»
  2. «مثال (٧ – ٧) أ: للدالة ٢ ÷ (س + ١) على [١ ، ٣] نجد ك = ½ و ل = ١، إذن ١ ≤ التكامل ≤ ٢. القيمة الحقيقية ≈ ١٫٣٨٦ تقع بينهما.»
  3. «حرّك منزلق الارتفاع حتى تتساوى مساحة المستطيل مع المساحة تحت المنحنى؛ هذا الارتفاع قيمة تأخذها الدالة عند نقطة جـ على الأقل (مبرهنة ٧ – ١٠).»
  4. «مثال (٧ – ١٣): د(س) = √س على [٠ ، ٩]. التكامل = ١٨ = ٩√جـ، إذن √جـ = ٢ و جـ = ٤؛ لاحظ النقطة (٤ ، ٢) على المنحنى.» (the menu switches and c = 4 is marked)
  5. «مثال (٧ – ١٤): للدالة ٣س² + ٢س على [−٢ ، ٣] قيمتان لـ جـ هما −٢ و ٤ ÷ ٣، لأن المستقيم الأفقي ص = ٨ يقطع المنحنى مرتين داخل الفترة.»

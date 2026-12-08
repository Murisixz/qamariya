# Unit 6 (part B) — 3D scene proposals (QScene) — «التفاضل»

Part B covers lessons u6l7–u6l9 (PDF 185–211). It proposes three scenes, and each one already has
a `scene3d` placeholder block (`origin: "added"`) in the lesson at the place given below.
Labels, readouts and tour texts are in Arabic with Arabic-Indic digits. UI accents use the unit
colour `#2E7D4F`. The colour code is the same as in part A (SCENES-a.md):

* the function curve is dark green `#2E7D4F`
* the derivative curve or panel is orange `#E67E22`
* tangent lines are red `#C0392B`
* the secant (chord) is grey `#7F8C8D`
* moving points are white spheres with a black outline

The variation tables use green for «+» or increasing and red for «−» or decreasing.

---

## 1. `scenes/u6-rolle-mvt.json` — مبرهنتا رول والقيمة المتوسطة

* **Lesson and page:** u6l7, PDF page 188. The placeholder comes after الشكل (٦ − ٤) and before
  مثال (٦ − ٣٢). The scene also covers مثال (٦ − ٣٠) (p186) and مبرهنة (٦ − ٤) / (٦ − ٥).
* **What it shows:** a flat xy-stage with a light grid and axes labelled «س» and «ص».
  * **The curve:** the graph of the chosen function on [أ ، ب], drawn as a dark green `curve`. A thin
    dotted continuation outside [أ ، ب] is shown faintly.
  * **The endpoints:** two fixed spheres م = (أ ، د(أ)) and ء = (ب ، د(ب)), labelled «م» and «ء».
    Vertical dashed `rod`s drop from them to the x-axis at «أ» and «ب».
  * **The secant:** the grey line through م and ء, labelled «القاطع م ء». It is extended slightly
    beyond both points.
  * **The moving point:** a white sphere P = (جـ ، د(جـ)) on the curve, driven by the slider
    `c`. The red tangent line at P has length 4 and is centred at P.
  * **Parallel check:** when |د'(جـ) − ميل القاطع| < 0.01 the tangent turns gold. A label
    «المماس يوازي القاطع: د'(جـ) = (د(ب) − د(أ)) ÷ (ب − أ)» appears. A dashed vertical line drops
    from P to the x-axis with the label «جـ».
  * **Derivative panel:** a small `plot` panel under the stage shows د'(س) on [أ ، ب] in orange. A
    horizontal grey line marks the value of the secant slope. The crossing points, which are the
    values of جـ, are marked with gold dots, so students see that the theorem is about solving
    د'(جـ) = slope.
* **Functions (choice control «الدالة»):**
  1. د(س) = ٣س − س³ on [−١ ، ٢]. This is مثال (٦ − ٣٠): د(−١) = د(٢) = −٢, the secant is
     horizontal (Rolle), and جـ = ١. The second root −١ is an endpoint and is shown as a hollow red dot
     «مرفوضة».
  2. د(س) = س^(١/٣) (real cube root) on [٠ ، ٨]. This is مثال (٦ − ٣٢): the slope is ¼ and
     جـ = ٨/(٣√٣) ≈ ١٫٥٤.
  3. د(س) = ٤ جا ٢س on [٠ ، π]. This is مثال (٦ − ٣١): there are two horizontal tangents, at
     π/٤ and ٣π/٤.
  4. د(س) = س³ − س² on [−٣ ، ٢] (تمارين ٦ − ٧ س٣ ب): the slope is ٨, جـ = −٤/٣, and the root ٢ is
     rejected because it is an endpoint.
  5. د(س) = |س| on [−١ ، ١]. This is a counter-example: the endpoint values are equal but there is
     no horizontal tangent, because the function is not differentiable at ٠. The tangent is hidden
     at س = ٠ and the readout says «د'(٠) غير موجودة».
* **Model:**
  * secant slope m = (f(b) − f(a)) / (b − a)
  * slope at the moving point = f'(c), computed analytically for each function: 3 − 3c²,
    (1/3)c^(−2/3), 8cos 2c, 3c² − 2c, sign(c)
  * tangent line: y = f(c) + f'(c)(x − c)
* **Sliders and toggles:**
  * `c` «جـ»: moves from أ to ب, step 0.001.
  * `aEnd`, `bEnd` «طرفا الفترة أ ، ب»: drag the endpoints within the function's natural range. These
    are only available for function 1 (from −2 to 2.5) and function 2 (from 0 to 10). With them,
    students can watch Rolle's condition د(أ) = د(ب) appear and disappear.
  * button «ابحث عن جـ»: animates `c` to the nearest root of د'(جـ) = m.
  * toggle «إظهار لوحة المشتقة».
* **Readouts:**
  * «د(أ) = …» and «د(ب) = …»
  * «ميل القاطع = …» (3 decimals)
  * «جـ = …» and «د'(جـ) = …»
  * «شروط رول: متحققة / غير متحققة», shown in green or red: continuity, differentiability, and
    د(أ) = د(ب)
* **Guided tour (Arabic):**
  1. «اختر الدالة د(س) = ٣س − س³ على [−١ ، ٢]: لاحظ أن د(−١) = د(٢) = −٢ فالقاطع م ء أفقي.»
  2. «حرّك جـ حتى يتلوّن المماس بالذهبي: يحدث ذلك عند جـ = ١ حيث د'(١) = ٣ − ٣ = ٠ — هذا ما تقوله مبرهنة رول (مثال ٦ − ٣٠). أما جـ = −١ فمرفوضة لأنها طرف الفترة.» (c snaps to 1)
  3. «انتقل إلى الدالة س^(١/٣) على [٠ ، ٨]: القاطع لم يعد أفقياً وميله ¼، ومع ذلك يوجد مماس يوازيه عند جـ = ٨ ÷ (٣√٣) ≈ ١٫٥٤ (مثال ٦ − ٣٢).» (c snaps to 1.5396)
  4. «افتح لوحة المشتقة: النقطة الذهبية هي تقاطع منحنى د' مع خط ميل القاطع؛ إيجاد جـ يعني حل المعادلة د'(جـ) = (د(ب) − د(أ)) ÷ (ب − أ).»
  5. «جرّب |س| على [−١ ، ١]: الطرفان متساويان لكن لا يوجد مماس أفقي، لأن الشرط الثاني (قابلية الاشتقاق عند ٠) غير متحقق.»

---

## 2. `scenes/u6-box-volume.json` — أكبر حجم لمتوازي المستطيلات (والمستطيل)

* **Lesson and page:** u6l8, PDF page 201. The placeholder comes right after مثال (٦ − ٤٢), and the
  figure for that example is الشكل (٦ − ١٣) on p200. A second mode covers مثال (٦ − ٤١) (p200).
* **What it shows:** a real 3D stage with an orbiting camera.
  * **Box mode:** a cuboid with a square base of side س and height ل = ٧٥ − ٢س. Its 12 edges are
    `rod`s: 8 base and top edges in green and 4 vertical edges in blue. The faces are
    semi-transparent boxes (`surface` planes). The edge labels «س» and «ل» follow the edges as in
    الشكل (٦ − ١٣).
  * **Rectangle mode:** a flat rectangle made from a wire of length ٢٠ سم, with width س and length
    ١٠ − س. The wire is a `tube`, and the area is shaded.
  * **Graph panel:** a `plot` panel on the right shows V(س) = س²(٧٥ − ٢س) for 0 ≤ س ≤ 37.5 (or
    A(س) = ١٠س − س² for 0 ≤ س ≤ 10). A marker follows the current س. The tangent at the marker is a
    short red line, and it becomes horizontal at the maximum. An optional orange curve shows V'(س).
* **Model:**
  * Box: total edge length is 8س + 4ل = 300, so ل = 75 − 2س; V = س²ل = 75س² − 2س³;
    V' = 150س − 6س²; V'' = 150 − 12س.
  * The maximum is at س = 25, where V = 15625 cm³ and ل = 25, so the box is a cube.
  * Rectangle: A = س(10 − س); the maximum is at س = 5, where A = 25 cm² (a square).
* **Sliders and toggles:**
  * `side` «طول ضلع القاعدة س (سم)»: from 0.5 to 37 in the box mode or from 0.2 to 9.8 in the
    rectangle mode, step 0.1.
  * choice «المسألة»: «متوازي المستطيلات (مثال ٦ − ٤٢)» or «المستطيل (مثال ٦ − ٤١)».
  * toggle «إظهار ح'(س)»
  * button «اذهب إلى القيمة العظمى»
* **Readouts:**
  * «س = … سم» and «ل = … سم»
  * «مجموع أطوال الأحرف = ٣٠٠ سم», a constant shown as a check
  * «الحجم ح = … سم³» and «ح' = …»
  * «ح'' = …» at the maximum
* **Guided tour (Arabic):**
  1. «غيّر طول ضلع القاعدة س: مجموع أطوال الأحرف يبقى ٣٠٠ سم، لذلك كلما زاد س قصر الارتفاع ل = ٧٥ − ٢س.»
  2. «راقب منحنى الحجم ح = س²(٧٥ − ٢س): يزداد ثم يتناقص، فله قيمة عظمى.»
  3. «اضغط "اذهب إلى القيمة العظمى": عند س = ٢٥ يكون ح' = ١٥٠س − ٦س² = ٠ و ح'' = ١٥٠ − ١٢ × ٢٥ = −١٥٠ < ٠، و ل = ٧٥ − ٥٠ = ٢٥ سم — متوازي المستطيلات صار مكعباً حجمه ١٥٦٢٥ سم³ (مثال ٦ − ٤٢).» (side snaps to 25)
  4. «بدّل إلى المستطيل: سلك طوله ٢٠ سم، المساحة م = ١٠س − س²، وأكبر مساحة عند س = ٥ أي مربع مساحته ٢٥ سم² (مثال ٦ − ٤١).»
  5. «لاحظ أن المماس لمنحنى الحجم أفقي تماماً عند القيمة العظمى: هذه هي النقطة الحرجة د'(س) = ٠.»

---

## 3. `scenes/u6-curve-sketch.json` — دراسة تغيّر الدالة خطوة بخطوة

* **Lesson and page:** u6l9, PDF page 210, right after مثال (٦ − ٤٦). It also reproduces مثال
  (٦ − ٤٤) (p206) and مثال (٦ − ٤٣) (p205).
* **What it shows:** a flat xy-stage, −6 ≤ س ≤ 8 and −8 ≤ ص ≤ 12, with a grid and labelled axes. The
  curve is built in layers that appear one at a time, following the book's seven steps
  (p206):
  1. **Domain:** the excluded values are marked on the x-axis with hollow circles, for example
     «س = ١».
  2. **Asymptotes:** the vertical asymptote is a dashed blue line, for example «س = ١». The oblique
     or horizontal asymptote is a dashed grey line, for example «ص = س + ١».
  3. **First derivative:** a sign strip under the x-axis shows the sign of د'. The intervals are
     coloured green (+, ↗) or red (−, ↘), and the extremum points appear as spheres labelled
     «عظمى» or «صغرى».
  4. **Second derivative:** a second strip shows the sign of د'' with ∪ / ∩ glyphs. Inflection
     points, if any, appear as small diamonds.
  5. **Helping points:** the intercepts appear as small spheres.
  6. **Table:** a text panel shows the variation table, built row by row from the same data. These
     are the book's tables (٦ − ٩) and (٦ − ١٢).
  7. **The curve:** the dark green curve is drawn in an animation from left to right, branch by
     branch.
* **Functions (choice control «الدالة»):**
  * د(س) = س³ − ٣س (مثال ٦ − ٤٤)
  * د(س) = (س² + ٣) ÷ (س − ١) (مثال ٦ − ٤٦)
  * د(س) = (س + ٣) ÷ (س − ٢) (مثال ٦ − ٤٣ أ)
  * د(س) = (س² + ٣) ÷ (س − ٢) (مثال ٦ − ٤٣ ب)
  * د(س) = س + ١ ÷ س (تمارين ٦ − ٩ س١٦)
* **Model:** for each function the scene stores f, f', f'' as expressions, the vertical asymptotes
  (zeros of the denominator), the asymptote line y = ax + b with a = lim f(x)/x and
  b = lim (f(x) − ax), and the critical and inflection x-values. The sign strips are computed by
  sampling f' and f'' on a fine grid. A live point on the curve can be dragged with the slider `x0`,
  and the readouts show f, f', f''. The red tangent at that point shows the slope.
* **Sliders and toggles:**
  * `step` «الخطوة»: from 1 to 7. It reveals the layers in the book's order.
  * `x0` «نقطة على المنحنى»: moves across the domain, skipping excluded values.
  * toggles: «إظهار المقاربات», «إظهار شريط إشارة د'», «إظهار شريط إشارة د''»,
    «إظهار الجدول».
* **Readouts:**
  * «س = …», «د(س) = …», «د'(س) = …», «د''(س) = …»
  * «البعد عن المقارب المائل = |د(س) − (أس + ب)|», which shrinks toward ٠ when س → ±∞, as the
    definition of the asymptote on p203 says
* **Guided tour (Arabic):**
  1. «اختر د(س) = (س² + ٣) ÷ (س − ١): مجموعة التعريف ح / {١}، لذا نعلّم س = ١ على المحور.»
  2. «الخطوة ٢: نها د(س) عند ١⁺ تساوي +∞ وعند ١⁻ تساوي −∞، فالمستقيم س = ١ مقارب رأسي؛ و أ = ١ ، ب = ١ فالمقارب المائل ص = س + ١. حرّك النقطة بعيداً وراقب البعد عن المقارب يقترب من الصفر.»
  3. «الخطوة ٣: د'(س) = (س − ٣)(س + ١) ÷ (س − ١)²، فالنقطة (−١ ، −٢) عظمى محلية و (٣ ، ٦) صغرى محلية — لاحظ أن العظمى أصغر من الصغرى!»
  4. «الخطوة ٤: د''(س) = ٨ ÷ (س − ١)³ لا تنعدم، فلا نقاط انعطاف: المنحنى مقعر للأسفل يسار المقارب وللأعلى يمينه.»
  5. «الخطوتان ٥–٧: يقطع المنحنى محور الصادات في (٠ ، −٣) ولا يقطع محور السينات؛ يكتمل الجدول (٦ − ١٢) ويُرسم البيان كما في الشكل (٦ − ١٩).» (then optionally switch to س³ − ٣س to compare with الجدول ٦ − ٩ and الشكل ٦ − ١٧)

# Unit 6 (part A) — 3D scene proposals (QScene) — «التفاضل»

Part A covers lessons u6l1–u6l6 (PDF 156–184). Three scenes are proposed for this part; a
`scene3d` placeholder block (`origin: "added"`) is already in the lesson at the place given.
Labels, readouts and tour texts are in Arabic with Arabic-Indic digits; angles are in radians
(the book's convention: «س مقدرة بالراديان»). UI accents use the unit colour `#2E7D4F`.
Colour code shared by all three scenes: the function curve = dark green `#2E7D4F`, the
derivative curve = orange `#E67E22`, tangent line = red `#C0392B`, normal line = blue `#2E6FD8`,
secant line = grey `#7F8C8D`, moving point = white sphere with a black outline.

---

## 1. `scenes/u6-sinx-over-x.json` — لماذا تقترب جا س ÷ س من الواحد؟

* **Lesson / page:** u6l1, PDF page 157 (after جدول (٦ − ١); مبرهنة (٦ − ١) is on page 156).
* **What it shows:** two linked views side by side (a flat 3D stage, camera looking at the xy-plane).
  * **Left: the unit circle.** A thin grey circle of radius 1 (`curve`, centre at the origin) with
    axes (`arrow`s, labels «س» and «ص»). A radius `rod` from O to the point P = (cos x, sin x).
    The **arc** from (1, 0) to P is drawn as a thick green `tube` (its length is x); the
    **vertical segment** from P down to the x-axis is an orange `rod` (its length is sin x); the
    **tangent segment** from (1, 0) up to (1, tan x) is a red `rod` (length tan x). The three
    lengths are labelled «القوس = س», «جا س», «ظا س». The triangle O-(1,0)-(1, tan x) and the
    sector are shaded faintly so the area inequality ½ sin x ≤ ½ x ≤ ½ tan x is visible.
  * **Right: a `plot` panel** of y = sin(x)/x for −3 ≤ x ≤ 3 (green curve, with a hollow white
    circle at (0, 1) because the function is not defined at 0), and a marker that follows the
    current x. Dashed horizontal line y = 1, and dashed line y = cos x (thin grey) below it, so
    the squeeze cos x ≤ sin x / x ≤ 1 can be seen.
* **Model:** `ratio = sin(x)/x` (for x ≠ 0), `cosx = cos(x)`, `tanx = tan(x)`; arc length = |x|;
  for negative x the point P is drawn below the x-axis (the ratio is even, as in the table).
* **Sliders / toggles:**
  * `x` «الزاوية س (راديان)»: −1.5 to 1.5, step 0.001, default 1.
  * button «اقترب من الصفر» that animates x from its current value to 0.001 over 4 s with
    logarithmic easing (1 → 0.1 → 0.01 → 0.001).
  * toggle «إظهار ظا س» (the red tangent segment), toggle «إظهار جتا س ≤ جا س ÷ س ≤ ١».
* **Readouts:** «س = …», «جا س = …», «جا س ÷ س = …» (5 decimals, as in the table),
  «جتا س = …».
* **Guided tour (Arabic):**
  1. «انظر إلى دائرة الوحدة: طول القوس الأخضر يساوي الزاوية س بالراديان، وطول العمود البرتقالي يساوي جا س.»
  2. «اضغط "اقترب من الصفر": كلما صغرت الزاوية صار طول العمود جا س قريباً جداً من طول القوس س.»
  3. «قارن بالجدول (٦ − ١): عند س = ١ تكون النسبة ٠٫٨٤١٤٧، وعند س = ٠٫١ تكون ٠٫٩٩٨٣٣، وعند س = ٠٫٠١ تكون ٠٫٩٩٩٩٨ — والقيم نفسها عند −١ و −٠٫١ و −٠٫٠١.» (the slider jumps to each value in turn and the readout shows the book's numbers)
  4. «فعّل إظهار جتا س: المنحنى محصور بين جتا س والواحد، وكلاهما يقترب من ١ عندما س → ٠؛ لذلك نها جا س ÷ س = ١ (مبرهنة ٦ − ١).»
  5. «جرّب مثال (٦ − ٢): ضع س صغيرة جداً وقارن جا ٥س ÷ ٦س بالقيمة ٥ ÷ ٦ ≈ ٠٫٨٣٣٣.» (an extra readout «جا ٥س ÷ ٦س» appears in this step)

---

## 2. `scenes/u6-implicit-tangent.json` — المماس لمنحنى ضمني

* **Lesson / page:** u6l4, PDF page 171 (after مثال (٦ − ١٧)); it also covers مثال (٦ − ١٦).
* **What it shows:** a flat xy-stage with a grid (−6 ≤ س ≤ 6, −2 ≤ ص ≤ 9), axes labelled
  «س» and «ص».
  * The curve (green `curve`), chosen by a toggle:
    * curve A: (ص − ٤)² = س + ٢ (a parabola opening to the right, vertex (−2, 4)), parametrised as
      x = (t − 4)² − 2, y = t, t ∈ [−1, 9];
    * curve B: س = ص² − ٤ص (vertex (−4, 2)), parametrised as x = t² − 4t, y = t.
  * A white point P on the curve, moved by the parameter slider `t` (its ص-coordinate).
  * The tangent at P (red line, length 8, centred at P) with slope m = 1 / (2(t − 4)) for curve A
    or m = 1 / (2t − 4) for curve B (from implicit differentiation, as in the book). When the
    denominator is 0 the tangent is drawn vertical and the readout says «غير معرّف (مماس رأسي)».
  * Optional: the normal at P (blue line), toggle.
  * For curve A, the given line ٣س + ٦ص + ٢ = ٠ (slope −½) drawn in dashed grey across the stage.
    When |m − (−½)| < 0.02 the tangent turns gold and a label «المماس يوازي المستقيم» appears.
  * For curve B, the two y-intercept points (0, 0) and (0, 4) are marked with small green spheres.
* **Model:** curve A: m = 1/(2(ص − 4)); curve B: m = 1/(2ص − 4); normal slope = −1/m; the tangent
  line ص − ص₀ = m(س − س₀), normal ص − ص₀ = −(1/m)(س − س₀).
* **Sliders / toggles:**
  * choice `curve`: «(ص − ٤)² = س + ٢» / «س = ص² − ٤ص».
  * `t` «الإحداثي الصادي للنقطة»: −1 to 9 (curve A) or −1 to 5 (curve B), step 0.01.
  * toggles «إظهار الناظم», «إظهار المستقيم ٣س + ٦ص + ٢ = ٠».
* **Readouts:** «النقطة (س ، ص) = …», «ءص/ءس = …» (3 decimals or «غير معرّف»),
  «ميل الناظم = …», «معادلة المماس: …».
* **Guided tour (Arabic):**
  1. «هذا منحنى لا يمكن كتابته بالصورة ص = د(س) لأن لكل س > −٢ قيمتين لـ ص؛ إنه منحنى دالة ضمنية.»
  2. «حرّك النقطة: الميل ءص/ءس = ١ ÷ ٢(ص − ٤) يعتمد على ص فقط، ويصبح غير معرّف عند الرأس (−٢ ، ٤) حيث المماس رأسي.»
  3. «مثال (٦ − ١٧): ميل المستقيم ٣س + ٦ص + ٢ = ٠ هو −½. حرّك النقطة حتى يتلوّن المماس بالذهبي: يحدث ذلك عند ص = ٣ ، س = −١ ، أي النقطة (−١ ، ٣).» (the scene snaps t to 3)
  4. «بدّل إلى المنحنى س = ص² − ٤ص (مثال ٦ − ١٦): عند نقطتي التقاطع مع محور الصادات (٠ ، ٠) و (٠ ، ٤) يكون الميل −¼ و ¼.» (t snaps to 0 then 4)
  5. «فعّل الناظم: ميله سالب مقلوب ميل المماس، وهو عمودي على المماس في كل نقطة.»

---

## 3. `scenes/u6-secant-tangent-trig.json` — من القاطع إلى المماس: مشتقة جا س

* **Lesson / page:** u6l6, PDF page 177 (after قاعدة (٦ − ٤)); the last tour step reproduces
  مثال (٦ − ٢٣) on page 178.
* **What it shows:** a flat xy-stage, −π/2 ≤ س ≤ 5π/2, −2 ≤ ص ≤ 8 (axis ticks at multiples of π/2,
  labelled «π/٢», «π», …).
  * Upper part: the curve ص = جا س (green `curve`). A white point P at (x₀, sin x₀) and a grey
    point Q at (x₀ + Δx, sin(x₀ + Δx)). The **secant** PQ (grey line extended across the stage)
    and the **tangent** at P (red line). As Δx → 0 the secant visibly rotates onto the tangent.
  * A `plot` panel below (or the same stage, toggle) showing the **slope function**: as P moves,
    a trail of orange dots (x₀, slope at x₀) is drawn, which builds the curve ص = جتا س; the full
    جتا س curve can be shown faintly for comparison.
  * Mode «مثال (٦ − ٢٣)»: the curve becomes د(س) = ٢س + جا س (green), P fixed at (π, 2π), the
    tangent ص = س + π (red) and the normal ص = −س + 3π (blue) drawn with a right-angle marker.
* **Model:** secant slope `m_s = (sin(x₀ + Δx) − sin x₀)/Δx = 2 cos(x₀ + Δx/2) · sin(Δx/2)/Δx`
  (the book's product form); tangent slope `m = cos x₀`. In example mode: f(x) = 2x + sin x,
  f'(x) = 2 + cos x, f'(π) = 1.
* **Sliders / toggles:**
  * `x0` «النقطة س₀»: −π/2 to 5π/2, step 0.01, default π/3.
  * `dx` «Δس»: −2 to 2, step 0.001, default 1 (never exactly 0; the slider skips |Δx| < 0.001).
  * button «Δس → ٠» (animates dx to 0.001 in 3 s); toggle «ارسم دالة الميل» (start the orange trail
    while x0 is animated from −π/2 to 5π/2); choice `mode`: «جا س» / «جتا س» / «مثال (٦ − ٢٣)».
* **Readouts:** «ميل القاطع = …», «ميل المماس = جتا س₀ = …», «الفرق = …», and in the
  جتا mode «ميل المماس = −جا س₀ = …»; in example mode «د'(π) = ٢ + جتا π = ١»,
  «المماس: ص − س − π = ٠», «الناظم: ص + س − ٣π = ٠».
* **Guided tour (Arabic):**
  1. «النقطتان P و Q على منحنى جا س، والمستقيم الرمادي قاطع ميله (جا(س + Δس) − جا س) ÷ Δس.»
  2. «اضغط "Δس → ٠": يدور القاطع حتى ينطبق على المماس الأحمر، وميله يقترب من جتا س₀ — وهذا هو تعريف المشتقة.»
  3. «فعّل "ارسم دالة الميل" وتابع النقاط البرتقالية: إنها ترسم منحنى جتا س، أي أن (جا س)' = جتا س (قاعدة ٦ − ٤). لاحظ أن الميل صفر عند قمة الجيب س = π/٢.»
  4. «بدّل إلى جتا س: النقاط البرتقالية ترسم الآن −جا س.»
  5. «مثال (٦ − ٢٣): للدالة د(س) = ٢س + جا س عند (π ، ٢π) الميل د'(π) = ٢ + جتا π = ١، فالمماس ص − س − π = ٠ والناظم العمودي عليه ص + س − ٣π = ٠.»

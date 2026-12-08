# Unit 1 «الأعداد المركبة», part A: 3D scene proposals

There are three scenes for part A (lessons u1l1, u1l2 and u1l3), one per lesson. Each one already has a
`scene3d` placeholder block (`origin: "added"`) in the lesson JSON at the page given below.

All three scenes use the same set-up as part B (see `SCENES-b.md`), so the whole unit looks the same:
the **complex plane (مستوى آرجاند)** lies flat in the x–y plane (z = 0), with the real axis along x and
the imaginary axis along y. The camera looks down from slightly in front (`position` about
[0, -2, 11], `target` [0, 0, 0]) so the plane reads like the book's figures. Use the environment
`grid: true`, `axes: false`, draw the two axes yourself as thin grey `rod`s from -6 to 6, add `text`
labels «المحور الحقيقي» (at x = 6.3) and «المحور التخيلي» (at y = 6.3), and put a small «و» at the
origin.

Notation in texts follows the book: a complex number $ع = س + ت ص$, the point $(س ، ص)$, the
imaginary unit ت, the conjugate $\bar{ع}$, the power index ن and its remainder م on division by 4.

Parameter names: SPEC §8.1 forbids `i`, `n`, `u`, `x` (and `t` is time) for params/vars read inside
`repeat`, `curve` and `plot`. The scenes below use `nn` for the power index and `kk` as the `repeat`
variable.

Colours (the same as part B):

| Use | Colour |
|---|---|
| ع / ع١ (main number) | `#2E86DE` (blue) |
| ع٢ (second number) | `#E67E22` (orange) |
| result (sum, difference, power, quotient) | `#C0392B` (red) |
| conjugate / helper points | `#27AE60` (green) |
| angle arcs, highlights | `#F1C40F` (yellow) |
| circles, construction lines | `#95A5A6` (grey, dashed) |

---

## 1. `scenes/u1-powers-of-i.json`: the powers of ت repeat every four (قوى العدد ت)

- **Lesson / page:** u1l1, p10. The placeholder sits right after the boxed rule «إذا كان $ن \in ص^{+}$
  فإن : $ت^{ن} = ت^{م}$ ، حيث م هو باقي قسمة ن على ٤», before Example (١ – ١).
- **What it shows:** a dashed grey unit circle (`curve`, radius 2 in display units, so 1 = 2 units)
  with four fixed small grey spheres and `text` labels at its crossings with the axes: «١» at (2, 0),
  «ت» at (0, 2), «−١» at (−2, 0), «−ت» at (0, −2). A red arrow from the origin points to the current
  value of $ت^{ن}$, with a big red sphere at its tip. A yellow `curve` arc from angle 0 to the angle
  `90·m°` shows how many quarter turns the remainder م stands for. Small faded spheres (a `repeat` with
  `count: "min(abs(nn), 12)"`, `var: "kk"`) show the last up-to-12 powers on the way, so the student
  sees the point jump a quarter turn at each step and come back to «١» after four steps. When the
  toggle `steps` is on, an animated ghost arrow walks from $ت^{٠} = ١$ to $ت^{ن}$, one quarter turn per
  0.4 s, then pauses.
- **Rules (vars):**
  - remainder for any integer (also negative): `m = mod(nn, 4)` (always 0, 1, 2 or 3; for
    nn = −71 it gives 1, as in the book: $ت^{-٧١} = ت$)
  - angle `ang = m * 90 * deg`; tip `(2*cos(ang), 2*sin(ang), 0)`
  - value as text: `m == 0 ? "١" : m == 1 ? "ت" : m == 2 ? "−١" : "−ت"`, or as two readouts
    `re = m == 0 ? 1 : m == 2 ? -1 : 0`, `im = m == 1 ? 1 : m == 3 ? -1 : 0`
  - quotient `q = floor(nn / 4)` (so that $ت^{ن} = (ت^{٤})^{q} \times ت^{م}$)
- **Sliders and toggles:**
  - `nn` «الأس ن»: −80 … 120, step 1, value 3
  - `steps` «أظهر الخطوات ربعاً ربعاً» (toggle, 0)
- **Readouts:** ن = `nn`; ن ÷ ٤ = `q` والباقي م = `m`; الجزء الحقيقي = `re`; الجزء التخيلي = `im`;
  and a large text label next to the tip: «$ت^{ن}$ = …».
- **Guided tour (Arabic):**
  1. **الضرب في ت ربع دورة.** «ابدأ من ١ . كل ضرب في ت ينقل النقطة ربع دورة عكس عقارب الساعة:
     $ت^{١} = ت$ ، $ت^{٢} = -١$ ، $ت^{٣} = -ت$ ، $ت^{٤} = ١$ .» (nn = 0 → 4 animated, steps = 1.)
  2. **الدورة تتكرر كل أربع قوى.** «بعد أربع قوى نعود إلى ١ ، لذلك $ت^{ن} = ت^{م}$ حيث م باقي قسمة
     ن على ٤ ، وهذا تدريب (١ – ٢): $ت^{٥} = ت$ ، $ت^{٦} = -١$ ، $ت^{٧} = -ت$ ، $ت^{٨} = ١$ .»
     (nn = 8, steps = 1; highlight the four labels.)
  3. **مثال (١ – ١) من الكتاب.** «$ت^{١٢} = (ت^{٤})^{٣} = ١$ ، و $ت^{١٠٢}$ : ١٠٢ ÷ ٤ = ٢٥ والباقي ٢ ،
     إذن $ت^{١٠٢} = ت^{٢} = -١$ .» (nn = 12, then nn = 102; readouts show q = 25, m = 2.)
  4. **القوى السالبة.** «القسمة على ت ربع دورة في الاتجاه المعاكس: $\frac{١}{ت} = ت^{-١} = -ت$ ، و
     $ت^{-٧١} = ت$ كما في مثال (١ – ١) د.» (nn = −1, then nn = −71; m = 3 then m = 1.)
  5. **مجموع أربع قوى متتالية صفر.** «النقاط ١ ، ت ، −١ ، −ت متقابلة مثنى مثنى، فمجموعها صفر؛ لذلك
     $ت^{١٠٤} + ت^{١٠٩} + ت^{١١٤} + ت^{١١٩} = ٠$ (تمارين (١ – ١) س١ ي).» (nn = 104; show four arrows
     at once: optional `repeat` with `count: 4`.)

---

## 2. `scenes/u1-add-subtract.json`: adding and subtracting by the parallelogram rule (الجمع والطرح)

- **Lesson / page:** u1l2, p16. The placeholder sits right after Example (١ – ٧) (figures (١ – ٤) and
  (١ – ٥)), before «خواص جمع الأعداد المركبة».
- **What it shows:** ع١ (blue arrow from the origin to the point أ(س١ ، ص١)) and ع٢ (orange arrow to
  ب(س٢ ، ص٢)), each tip a draggable-looking sphere with a label. In **sum mode** (`op` = 0) dashed grey
  `line`s copy ع٢ to the tip of ع١ and ع١ to the tip of ع٢, closing the parallelogram; the red arrow
  from the origin to جـ(س١ + س٢ ، ص١ + ص٢) is its diagonal. In **difference mode** (`op` = 1) a green
  arrow shows −ع٢ (to (−س٢ ، −ص٢)), the parallelogram is built on ع١ and −ع٢, and the red arrow goes to
  (س١ − س٢ ، ص١ − ص٢). A thin dashed red `line` from the tip of ع٢ to the tip of ع١ shows that the
  difference also equals the vector from ب to أ (same length and direction as the red arrow). An
  optional animation (`slide` toggle) moves a copy of ع٢ (or −ع٢) along ع١ until its tail sits on the
  tip of ع١ (`p = clamp(fract(t/4)*1.25, 0, 1)`), so the "tip to tail" idea is seen.
- **Rules (vars):**
  - `sg = op == 0 ? 1 : -1`
  - result `rx = x1 + sg*x2`, `ry = y1 + sg*y2`
  - second side `bx = sg*x2`, `by = sg*y2` (ع٢ or −ع٢)
  - parallelogram corners: (0,0), (x1,y1), (rx,ry), (bx,by)
  - ghost copy tail at `(p*x1, p*y1, 0)`, tip at `(p*x1 + bx, p*y1 + by, 0)`
- **Sliders and toggles:** (`x1`, `y1`, `x2`, `y2` are fine as names; only bare `x` is reserved)
  - `x1` «س١ (الجزء الحقيقي لـ ع١)»: −6 … 6, step 0.5, value 3
  - `y1` «ص١ (الجزء التخيلي لـ ع١)»: −6 … 6, step 0.5, value 1
  - `x2` «س٢»: −6 … 6, step 0.5, value 2
  - `y2` «ص٢»: −6 … 6, step 0.5, value 3
  - `op` choice: «ع١ + ع٢» (0) / «ع١ − ع٢» (1)
  - `slide` «حرّك ع٢ إلى رأس ع١» (toggle, 0)
- **Readouts:** ع١ = `x1` + `y1` ت; ع٢ = `x2` + `y2` ت; الناتج: الجزء الحقيقي = `rx`، الجزء التخيلي =
  `ry` (1 digit each); and text labels at the tips «أ»، «ب»، «جـ».
- **Guided tour (Arabic):**
  1. **العدد المركب متجه.** «كل عدد مركب $س + ت ص$ يمثله متجه قياسي من نقطة الأصل إلى النقطة
     $(س ، ص)$ .» (op = 0, only ع١ highlighted.)
  2. **مثال (١ – ٧) أ من الكتاب.** «$ع_{١} = ٣ + ت$ ، $ع_{٢} = ٢ + ٣ ت$ : نجمع الجزأين الحقيقيين
     والتخيليين فنحصل على $ع_{١} + ع_{٢} = ٥ + ٤ ت$ ، وهو قطر متوازي الأضلاع المنشأ على المتجهين.»
     (x1 = 3, y1 = 1, x2 = 2, y2 = 3, op = 0; readouts 5 and 4.)
  3. **رأس بذيل.** «انقل ع٢ دون أن تغير طوله أو اتجاهه حتى يبدأ من رأس ع١ ؛ رأسه الجديد هو المجموع.»
     (slide = 1.)
  4. **الطرح جمع النظير: مثال (١ – ٧) ب.** «$ع_{١} - ع_{٢} = ع_{١} + (-ع_{٢}) = ١ - ٢ ت$ ؛ المتجه −ع٢
     يعاكس ع٢ في الاتجاه، والفرق هو قطر متوازي الأضلاع المنشأ على ع١ و −ع٢ ، ويساوي المتجه من ب إلى
     أ .» (op = 1, same numbers; readouts 1 and −2.)
  5. **الجمع تبديلي.** «بدّل العددين: متوازي الأضلاع نفسه والقطر نفسه، لذلك $ع_{١} + ع_{٢} = ع_{٢} +
     ع_{١}$ . أما الطرح فيعكس اتجاه الناتج: $ع_{٢} - ع_{١} = -(ع_{١} - ع_{٢})$ .» (x1 = 2, y1 = 3,
     x2 = 3, y2 = 1, toggle op 0 → 1.)

---

## 3. `scenes/u1-conjugate.json`: the conjugate as a mirror image, and division (المرافق والقسمة)

- **Lesson / page:** u1l3, p21. The placeholder sits after the definition (١ – ٥) of the conjugate, figure
  (١ – ٦) and the examples paragraph ending «… وليس (٢ت + ٥) ....... لماذا ؟», before «خواص مرافق العدد
  المركب» (p22).
- **What it shows:** ع (blue arrow to (س ، ص)) and its conjugate $\bar{ع}$ (green arrow to (س ، −ص)),
  joined by a dashed grey vertical `line` that the real axis cuts in half (mirror symmetry). Three
  toggles show the properties of the conjugate:
  - `showSum`: a red arrow along the real axis to (2س ، 0), with the parallelogram on ع and $\bar{ع}$
    (dashed): $ع + \bar{ع} = ٢ س$ is always real;
  - `showDiff`: a red arrow along the imaginary axis to (0 ، 2ص): $ع - \bar{ع} = ٢ ص ت$ is purely
    imaginary;
  - `showProd`: a red arrow along the real axis to (س² + ص² ، 0), scaled by the display factor `s`
    below, plus a grey circle of radius `sqrt(x1*x1 + y1*y1)` through ع and $\bar{ع}$:
    $ع \bar{ع} = س^{٢} + ص^{٢}$ is a positive real number (the square of the distance from و).
  A second mode (`mode` = 1, «القسمة») adds ع٢ (orange arrow) and shows the quotient ع / ع٢ (red arrow):
  it first draws $\bar{ع}_{٢}$ (green, the mirror of ع٢), then the product $ع \bar{ع}_{٢}$ (dashed red),
  then the quotient = that product divided by the real number $س_{٢}^{٢} + ص_{٢}^{٢}$ (solid red), with
  a short animation shrinking the dashed arrow onto the solid one.
- **Rules (vars):**
  - conjugate `(x1, -y1)`; sum `2*x1`; difference `2*y1`; product `pp = x1*x1 + y1*y1`
  - division: `den = x2*x2 + y2*y2`; `nx = x1*x2 + y1*y2`; `ny = y1*x2 - x1*y2`
    (numerator $ع \bar{ع}_{٢}$); quotient `qx = nx/den`, `qy = ny/den`
  - display factor for long arrows: `s = min(1, 5 / max(pp, max(abs(nx), abs(ny))))`; give the true
    values in the readouts and say so in the step text
- **Sliders and toggles:**
  - `x1` «س (الجزء الحقيقي لـ ع)»: −5 … 5, step 0.5, value 3
  - `y1` «ص (الجزء التخيلي لـ ع)»: −5 … 5, step 0.5, value 2
  - `showSum` «ع + ع̄» (toggle, 0), `showDiff` «ع − ع̄» (toggle, 0), `showProd` «ع · ع̄» (toggle, 0)
  - `mode` choice: «المرافق» (0) / «القسمة ع ÷ ع٢» (1)
  - `x2` «س٢»: −5 … 5, step 0.5, value 2 (mode 1 only); `y2` «ص٢»: −5 … 5, step 0.5, value −5
- **Readouts:** $\bar{ع}$ = `x1` − `y1` ت; ع + ع̄ = `2*x1`; ع − ع̄ = `2*y1` ت; ع · ع̄ = `pp`; in mode 1:
  المقام س٢² + ص٢² = `den`، البسط = `nx` + `ny` ت، خارج القسمة = `qx` + `qy` ت (3 digits).
- **Guided tour (Arabic):**
  1. **المرافق مرآة.** «مرافق العدد $ع = س + ت ص$ هو $\bar{ع} = س - ت ص$ : نغيّر إشارة الجزء التخيلي
     فقط، فتنعكس النقطة حول محور السينات.» (x1 = 3, y1 = 4: مرافق $٣ + ٤ ت$ هو $٣ - ٤ ت$ .)
  2. **لماذا ليس (٢ت + ٥)؟** «العدد $٢ ت - ٥ = -٥ + ٢ ت$ : نقطته (−٥ ، ٢) ، ومرآتها حول محور السينات
     (−٥ ، −٢) أي $-٥ - ٢ ت$ ؛ أما $٥ + ٢ ت$ فهي مرآتها حول محور الصادات.» (x1 = −5, y1 = 2; show a
     faded grey sphere at (5, 2) labelled «ليس المرافق».)
  3. **المجموع حقيقي والفرق تخيلي.** «$ع + \bar{ع} = ٢ س$ على المحور الحقيقي دائماً، و $ع - \bar{ع} =
     ٢ ص ت$ على المحور التخيلي دائماً. حرّك ع وتأكد.» (showSum = 1, showDiff = 1.)
  4. **الضرب في المرافق.** «$ع \bar{ع} = س^{٢} + ص^{٢}$ عدد حقيقي موجب، ولهذا نضرب في مرافق المقام عند
     القسمة.» (showProd = 1, x1 = 2, y1 = −3: ع ع̄ = ١٣.)
  5. **مثال (١ – ١٣) ب من الكتاب.** «$\frac{٣ + ٢ ت}{٢ - ٥ ت}$ : نضرب البسط والمقام في $٢ + ٥ ت$ ،
     فيصبح المقام $٤ + ٢٥ = ٢٩$ والبسط $-٤ + ١٩ ت$ ، والناتج $-\frac{٤}{٢٩} + \frac{١٩}{٢٩} ت$ .»
     (mode = 1, x1 = 3, y1 = 2, x2 = 2, y2 = −5; readouts den = 29, numerator −4 + 19 ت,
     quotient −0.138 + 0.655 ت.)

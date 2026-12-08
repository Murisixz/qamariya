# Unit 1 «الأعداد المركبة», part B: 3D scene proposals

There are three scenes for part B (lessons u1l4 and u1l5). Each one already has a `scene3d` placeholder
block (`origin: "added"`) in the lesson JSON at the page given below. Lesson u1l6 (quadratic equations)
has no scene: its content is algebraic and a scene would add little.

All three scenes draw the **complex plane (مستوى أرجاند)** flat in the x–y plane (z = 0), with the
real axis along x and the imaginary axis along y. The camera looks down from slightly in front
(`position` about [0, -2, 11], `target` [0, 0, 0]) so the plane reads like the book's figures.
Use the environment `grid: true`, `axes: false` and draw the two axes yourself as thin grey `rod`s
from -5 to 5 with `text` labels «المحور الحقيقي» (at x = 5.3) and «المحور التخيلي» (at y = 5.3),
and a small «و» at the origin.

Notation in texts follows the book: a complex number $ع = س + ت ص$, modulus $ر$, argument $هـ$,
polar pair $[ر ، هـ]$, conjugate $\bar{ع}$, trig $جتا$ / $جا$, root index $ن$, root counter $ك$.

Parameter names: SPEC §8.1 forbids `i`, `n`, `u`, `x` for params/vars read inside `repeat`, `curve`,
`plot`. The scenes below therefore use `nn` (power or root index) and `kk` (repeat variable).

Colours used in all three scenes:

| Use | Colour |
|---|---|
| ع / ع١ (main number) | `#2E86DE` (blue) |
| ع٢ (second factor) | `#E67E22` (orange) |
| result (product, quotient, power, root) | `#C0392B` (red) |
| conjugate / helper points | `#27AE60` (green) |
| angle arcs | `#F1C40F` (yellow) |
| circles, projections | `#95A5A6` (grey, dashed) |

---

## 1. `scenes/u1-polar-form.json`: modulus and argument (المقياس والسعة)

- **Lesson / page:** u1l4, p26. The placeholder sits right after the definition (١ – ٦) of the polar
  form (figure (١ – ٧) is a few blocks above it), before Example (١ – ١٤).
- **What it shows:** the point ع = س + ت ص as a blue sphere (radius 0.12) with a blue `arrow` from
  the origin (the vector $\overrightarrow{و ع}$, length = ر). Dashed grey `line`s drop from ع to both
  axes and carry the labels «س» and «ص». A yellow `curve` arc of radius 0.7 from angle 0 to هـ marks the
  argument, with a `text` «هـ» at its middle. A dashed grey circle (`curve`) of radius ر passes through ع.
  Optional points, each switched by a toggle:
  - green sphere $\bar{ع}$ at (س، −ص),
  - red sphere $-ع$ at (−س، −ص),
  - purple (`#8E44AD`) sphere $\frac{١}{ع}$ at (س/ر²، −ص/ر²), joined to the origin by thin arrows.
- **Formulas (vars):**
  - `r = hypot(a, b)`
  - `th0 = atan2(b, a)`; `th = th0 < 0 ? th0 + tau : th0` (principal argument in [0, 2π[)
  - `thd = th / deg`
  - `q = a > 0 && b >= 0 ? 1 : a <= 0 && b > 0 ? 2 : a < 0 && b <= 0 ? 3 : 4` (quadrant)
  - inverse point: `ia = a / (r*r)`, `ib = -b / (r*r)`
  - angle arc: `curve` with `x: "0.7*cos(u*th)"`, `y: "0.7*sin(u*th)"`, `z: 0`, `range: [0, 1]`.
- **Sliders and toggles:**
  - `a` «الجزء الحقيقي س»: −4 … 4, step 0.1, value −1
  - `b` «الجزء التخيلي ص»: −4 … 4, step 0.1, value 1.73
  - `showConj` «المرافق $\bar{ع}$» (toggle, 0), `showNeg` «السالب $-ع$» (toggle, 0),
    `showInv` «المقلوب $\frac{١}{ع}$» (toggle, 0)
- **Readouts:** ر = `r` (2 digits); هـ بالدرجات = `thd` (1 digit, unit °); هـ بالراديان ÷ π = `th/pi`
  (3 digits); جتا هـ = `a/r`; جا هـ = `b/r`; الربع = `q`.
- **Guided tour (Arabic):**
  1. **العدد نقطة ومتجه.** «كل عدد مركب ع = س + ت ص تمثله نقطة في المستوى ومتجه من نقطة الأصل و.
     طول المتجه هو المقياس $ر = \sqrt{س^{٢} + ص^{٢}}$ (فيثاغورث في المثلث القائم).» (params a = 3, b = 4:
     ر = ٥; highlight the arrow and the dashed projections.)
  2. **السعة.** «السعة هـ هي الزاوية التي يصنعها المتجه مع الاتجاه الموجب للمحور الحقيقي، حيث
     $جتا هـ = \frac{س}{ر}$ و $جا هـ = \frac{ص}{ر}$ . حرّك ع في الأرباع الأربعة ولاحظ إشارتي جتا و جا.»
     (highlight the yellow arc.)
  3. **مثال (١ – ١٤) من الكتاب.** «العدد $-١ + \sqrt{٣} ت$ : س = −١ ، ص = √٣ ، فيكون ر = ٢ ،
     جتا هـ = −½ ، جا هـ = √٣/٢ ، والسعة في الربع الثاني: هـ = ١٢٠° = $\frac{٢\pi}{٣}$ .»
     (params a = −1, b = 1.732; readouts show ر = 2.00, هـ = 120.0°.)
  4. **السالب والمرافق والمقلوب (مثال ١ – ١٧).** «$-ع = [ر ، هـ + \pi]$ يقابل ع بالنسبة لنقطة الأصل،
     و $\bar{ع} = [ر ، -هـ]$ انعكاس ع في المحور الحقيقي، و $\frac{١}{ع} = [\frac{١}{ر} ، -هـ]$ في اتجاه
     المرافق وطوله مقلوب ر.» (all three toggles = 1, a = 1.5, b = 1.)
  5. **السعة ليست وحيدة.** «لو أضفنا إلى هـ أي مضاعف لـ ٢π لعاد المتجه إلى الموضع نفسه؛ لذلك نكتب
     الصورة القطبية بالسعة الأساسية.» (camera unchanged; animate the arc once around: optional.)

---

## 2. `scenes/u1-multiply-rotate.json`: multiplication and division as rotation and scaling (الضرب والقسمة)

- **Lesson / page:** u1l4, p28. The placeholder sits after the boxed rule «مقياس حاصل ضرب عددين مركبين
  يساوي حاصل ضرب مقياسيهما …», just before «ثانياً : مقياس وسعة خارج قسمة عددين مركبين» (p29). The
  scene covers both rules; Example (١ – ٢٠) on p32 uses them.
- **What it shows:** two numbers ع١ = [ر١ ، هـ١] (blue arrow) and ع٢ = [ر٢ ، هـ٢] (orange arrow), and the
  result (red arrow): ع١ ع٢ = [ر١ ر٢ ، هـ١ + هـ٢] when `op` = 0, or ع١ ÷ ع٢ = [ر١ / ر٢ ، هـ١ − هـ٢]
  when `op` = 1. A semi-transparent red "ghost" arrow is animated from ع١ to the result: it turns by
  the angle `p·هـ٢` (or `−p·هـ٢`) and its length is multiplied by `ر٢^p` (or `ر٢^(−p)`), with
  `p = clamp(fract(t/5)*1.25, 0, 1)` (5 s loop, pause at the end). A `trail` on the ghost tip shows the
  spiral path. Yellow arcs mark هـ١ (radius 0.6), هـ٢ (radius 0.8) and the result's angle (radius 1.0).
- **Display scale:** the book's example uses moduli 8, 4 and 32, which do not fit the screen. All
  positions are multiplied by a display factor `s = 4 / max(r1, max(r2, rp))`, and the true values
  are shown in the readouts and in `text` labels («ع١ = [٨ ، ٦٠°]»). State this in the step text.
- **Formulas (vars):**
  - `a1 = t1*deg`, `a2 = t2*deg`
  - `rp = op == 0 ? r1*r2 : r1/r2`; `ap = op == 0 ? a1 + a2 : a1 - a2`
  - `s = 4 / max(r1, max(r2, rp))`
  - ghost: `gr = op == 0 ? r1*pow(r2, p) : r1*pow(r2, -p)`, `ga = op == 0 ? a1 + p*a2 : a1 - p*a2`,
    tip at `(s*gr*cos(ga), s*gr*sin(ga), 0)`
  - result in algebraic form: `rx = rp*cos(ap)`, `ry = rp*sin(ap)`
- **Sliders:**
  - `r1` «مقياس ع١»: 0.5 … 8, step 0.5, value 8
  - `t1` «سعة ع١»: 0 … 360, step 5, unit °, value 60
  - `r2` «مقياس ع٢»: 0.5 … 8, step 0.5, value 4
  - `t2` «سعة ع٢»: 0 … 360, step 5, unit °, value 120
  - `op` choice: «ضرب» (0) / «قسمة» (1)
- **Readouts:** مقياس الناتج = `rp`; سعة الناتج = `mod(ap/deg, 360)` (°); الجزء الحقيقي = `rx`;
  الجزء التخيلي = `ry` (2 digits each).
- **Guided tour (Arabic):**
  1. **الضرب تدوير وتكبير.** «عند ضرب ع١ في ع٢ يدور المتجه ع١ بزاوية هـ٢ ويُضرب طوله في ر٢:
     $ع_{١} ع_{٢} = [ر_{١} ر_{٢} ، هـ_{١} + هـ_{٢}]$ .» (r1 = 2, t1 = 30, r2 = 1.5, t2 = 60, op = 0; playing.)
  2. **مثال (١ – ٢٠) أ من الكتاب.** «$ع_{١} = [٨ ، ٦٠^{\circ}]$ ، $ع_{٢} = [٤ ، ١٢٠^{\circ}]$ ، فيكون
     $ع_{١} ع_{٢} = [٣٢ ، ١٨٠^{\circ}] = -٣٢$ : عدد حقيقي سالب على المحور الحقيقي. (الرسم مصغّر ليتسع
     للشاشة.)» (r1 = 8, t1 = 60, r2 = 4, t2 = 120, op = 0; readouts 32, 180°, −32, 0.)
  3. **الضرب في ت.** «$ت = [١ ، ٩٠^{\circ}]$ ، فالضرب في ت يدير العدد ربع دورة دون أن يغيّر طوله.»
     (r2 = 1, t2 = 90, r1 = 3, t1 = 20.)
  4. **القسمة تدوير عكسي.** «$\frac{ع_{١}}{ع_{٢}} = [\frac{ر_{١}}{ر_{٢}} ، هـ_{١} - هـ_{٢}]$ : يدور
     المتجه بزاوية −هـ٢ ويُقسم طوله على ر٢.» (op = 1, r1 = 4, t1 = 90, r2 = 4, t2 = 120: this is
     Example (١ – ٢٠) ب, $\frac{٤ ت}{ع_{٢}} = [١ ، -٣٠^{\circ}]$ .)
  5. **المقياس والمرافق.** «اجعل ع٢ مرافق ع١ (ر٢ = ر١ ، هـ٢ = ٣٦٠° − هـ١): الناتج عدد حقيقي يساوي ر١²،
     أي $ع \bar{ع} = ر^{٢}$ .» (r1 = 2, t1 = 50, r2 = 2, t2 = 310, op = 0.)

---

## 3. `scenes/u1-demoivre-roots.json`: De Moivre powers and nth roots on a circle (القوى والجذور)

- **Lesson / page:** u1l5, p38. The placeholder sits after the general root formula and the sentence
  «فمثلاً : إذا أردنا إيجاد الجذرين التربيعيين … وهكذا», before Example (١ – ٢٦).
- **What it shows:** two modes chosen by `mode`.
  - **Powers (`mode` = 0):** the number ع = [ر ، هـ] (blue arrow) and its powers ع¹ … ع^nn as spheres
    built with a `repeat` (`count: "nn"`, `var: "kk"`, position
    `(s*pow(rr, kk+1)*cos((kk+1)*th*deg), s*pow(rr, kk+1)*sin((kk+1)*th*deg), 0)`), coloured from blue to
    red with `{ "mix": ["#2E86DE", "#C0392B"], "t": "(kk+1)/nn" }` and labelled «ع١ … ع^ن» with small
    `text`s. A `curve` traces the spiral `x = s*pow(rr, u)*cos(u*th*deg)`, `y = s*pow(rr, u)*sin(u*th*deg)`
    for u in [0, nn] (a circle when rr = 1). The last power is a big red sphere with a red arrow.
  - **Roots (`mode` = 1):** the number أ = [ra ، ta] as a green arrow of fixed display length 4 in
    direction ta (its true modulus only in the label and readout). Its nn roots are red spheres
    from a `repeat` (`count: "nn"`, `var: "kk"`) at radius `s2 = 3` (display) on the dashed circle, at the
    angles `(ta + 360*kk)/nn` degrees, each with a thin red arrow from the origin and a label «ك = ٠» …
    A closed grey `line` (or a second `repeat` of `rod`s from root kk to root kk+1) joins them into a
    regular polygon. The first root (ك = ٠) is drawn larger.
- **Formulas (vars):**
  - powers: modulus of ع^ن = `pow(rr, nn)`, argument = `mod(nn*th, 360)`; display scale
    `s = 3 / max(1, pow(rr, nn))` when rr > 1, else `s = 3`
  - roots: true root modulus `rho = pow(ra, 1/nn)`; argument of root k = `(ta + 360*k)/nn`; angular gap
    `360/nn`
  - first root in algebraic form: `x0 = rho*cos(ta/nn*deg)`, `y0 = rho*sin(ta/nn*deg)`
- **Sliders and choices:**
  - `mode` choice: «القوى» (0) / «الجذور» (1)
  - `rr` «مقياس ع (القوى)»: 0.8 … 1.25, step 0.01, value 1
  - `th` «سعة ع (القوى)»: 0 … 180, step 1, unit °, value 20
  - `nn` «الأس / رتبة الجذر ن»: 1 … 12, step 1, value 9 (for roots the useful range is 2 … 8)
  - `ra` «مقياس أ (الجذور)»: 1 … 64, step 1, value 64
  - `ta` «سعة أ (الجذور)»: 0 … 360, step 5, unit °, value 180
- **Readouts:** powers: ر^ن = `pow(rr, nn)`, ن هـ = `mod(nn*th, 360)` °; roots: مقياس كل جذر = `rho`,
  الفرق بين سعتي جذرين متتاليين = `360/nn` °, الجذر الأول = `x0` + `y0` ت.
- **Guided tour (Arabic):**
  1. **مبرهنة دي موافر.** «$[ر ، هـ]^{ن} = [ر^{ن} ، ن هـ]$ : كل ضرب إضافي في ع يدير النقطة بزاوية هـ
     ويضرب طولها في ر. مع ر = ١ و هـ = ٢٠° تصل القوة التاسعة إلى $جتا ١٨٠^{\circ} + ت جا ١٨٠^{\circ} = -١$ .»
     (mode = 0, rr = 1, th = 20, nn = 9.)
  2. **الحلزون.** «إذا كان ر > ١ ابتعدت القوى عن نقطة الأصل في حلزون، وإذا كان ر < ١ اقتربت منها.»
     (rr = 1.15, th = 30, nn = 12; then rr = 0.9.)
  3. **مثال (١ – ٢٧) من الكتاب: حل $ع^{٦} + ٦٤ = ٠$ .** «$ع^{٦} = -٦٤ = [٦٤ ، \pi]$ ، فالجذور الستة
     مقياسها $\sqrt[٦]{٦٤} = ٢$ وسعاتها $\frac{\pi + ٢ ك \pi}{٦}$ : ٣٠° ، ٩٠° ، ١٥٠° ، ٢١٠° ، ٢٧٠° ، ٣٣٠°،
     أي $\sqrt{٣} + ت ، ٢ ت ، -\sqrt{٣} + ت ، -\sqrt{٣} - ت ، -٢ ت ، \sqrt{٣} - ت$ .» (mode = 1, ra = 64,
     ta = 180, nn = 6; readouts 2, 60°, 1.73 + 1.00 ت.)
  4. **مثال (١ – ٢٦): الجذران التربيعيان.** «$٢ - ٢ \sqrt{٣} ت = [٤ ، ٣٠٠^{\circ}]$ ، فالجذران
     $[٢ ، ١٥٠^{\circ}]$ و $[٢ ، ٣٣٠^{\circ}]$ متقابلان: $\pm (\sqrt{٣} - ت)$ .» (ra = 4, ta = 300, nn = 2.)
  5. **مضلع منتظم.** «الجذور النونية لأي عدد تقع على دائرة واحدة وتكوّن رؤوس مضلع منتظم له ن من
     الأضلاع، والفرق بين سعتي كل جذرين متتاليين $\frac{٢\pi}{ن}$ . جرّب ن = ٣ ، ٤ ، ٥ مع أ = ١ (جذور الواحد).»
     (ra = 1, ta = 0, nn = 5.)

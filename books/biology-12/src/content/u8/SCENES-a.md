# Unit 8 (part A) — 3D scene proposals (QScene)

Three interactive scenes for lessons u8l1–u8l3 of «تاريخ الأرض». A `scene3d` placeholder block
(`origin: "added"`) is already in the lesson at the place given below. Part B owns the other scenes of
the unit (`u8-geologic-time-column`, `u8-earth-history-clock`); these three do not overlap with them.

Common conventions: y is up; the rock section is drawn as a block diagram 10 units wide (x from −5 to 5),
6 units high (y from 0 to 6) and 3 units deep (z from −1.5 to 1.5); the front face (z = 1.5) carries the
layer colours. Unit accent colour `#D08A12`. Labels and readouts are Arabic; layer letters are the book's
(أ، ب، جـ، د، هـ، س). Lithology colours used in all scenes (they match the book's drawings):

| Rock | Colour | Extra |
|---|---|---|
| حجر جيري (limestone) | `#BFD0E4` | thin darker horizontal `line`s every 0.25 for the "brick" look |
| حجر رملي (sandstone) | `#EBCB62` | small dark dot `particles` |
| طفل (shale) | `#C98650` | short dashed `line`s |
| كونجلوميرات (conglomerate) | `#9C9187` | grey `sphere` pebbles r 0.08–0.15 |
| صخور نارية / متحولة | `#D98C8C` | random speckle `particles` |
| ب (red layer of fig. 25) | `#B3262A` | — |
| د (purple shale of fig. 25) | `#A58BC4` | — |

**How to draw a layer that can tilt, be faulted and be eroded without boolean operations.** Draw every
layer as a `surface` in the front plane (and a second one on the top/side if wanted) filling the band
between a lower boundary `lo(u)` and the clipped upper boundary `min(hi(u), E(u))`:
`x: "u"`, `y: "lo + v*max(0, min(hi, E) - lo)"`, `z: 1.5`, `uRange: [-5, 5]`, `vRange: [0, 1]`, where
`lo`, `hi` and the erosion surface `E` are expressions of `u` (written inline). Where the layer is eroded
away the band collapses to zero height and disappears. A `repeat` over the layer index `i` builds a
stack from one template.

---

## 1. `scenes/u8-unconformities.json` — كيف تتكون أسطح عدم التوافق؟

* **Lesson / page:** u8l1, PDF page 186 (after fig. 5, before the definition of «سطح عدم التوافق»);
  uses figs. 1, 3, 4, 5 (PDF 184–186).
* **What it shows:** a block-diagram cross-section that is built in time order.
  * **Older group:** 4 layers, each 0.8 thick, bottom at y = 0.6 (colours from bottom: limestone,
    shale, sandstone, limestone). Each layer rises into place in turn while `stage` goes 0 → 1
    (layer i visible when `stage > i/4`, its top grows with `clamp(stage*4 - i, 0, 1)`).
    For type 3 the older group is replaced by one pink igneous/metamorphic block (y 0–3.8) with
    speckle particles and a few dark wavy `curve`s (foliation).
  * **Tilting** (type 2 only), `stage` 1 → 2: the older group rotates about z: boundaries become
    `lo_i(u) = 0.6 + 0.8*i + u*tan(tiltNow)` with `tiltNow = tilt*deg*clamp(stage-1, 0, 1)`.
    A small blue sea `plane` (opacity 0.35) above the section drains away during this step
    («انحسار البحر»).
  * **Erosion**, `stage` 2 → 3: the erosion surface descends from y = 6 to
    `Ef(u) = 3.8 - 0.8*erode + 0.15*sin(2.3*u)` (wavy for type 1, `0.05*sin` for types 2–3):
    `E(u) = lerp(6, Ef(u), clamp(stage-2, 0, 1))`. Eroded material is shown as falling brown
    `particles` (only while 2 < stage < 3).
  * **New deposition**, `stage` 3 → 4: a conglomerate bed (thickness 0.3, pebble spheres) then three
    horizontal layers (shale, sandstone, limestone; 0.5 each) fill upward from `E(u)`:
    `lo = Ef(u)`, layer k top `= Ef(u) + 0.3 + 0.5*k`, each appearing with `clamp(stage*4 - 12 - k, 0, 1)`.
  * The unconformity surface itself is a thick dark `curve` (`x: u`, `y: Ef(u)`, `z: 1.52`, width 4,
    colour `#3A2A1A`) labelled «س – سطح عدم التوافق», visible when `stage > 3`.
  * Text labels: «المجموعة الأقدم» (lower left), «المجموعة الأحدث» (upper left), «كونجلوميرات (حصى وزلط)»
    (type 2), «صخور نارية أو متحولة» (type 3).
* **Rules:** law of superposition (lower = older); types as defined on PDF 186: حتي = horizontal groups
  with a wavy erosion surface; زاوي = tilted older group under horizontal younger group with conglomerate
  at its base; لاتوافق = sediments on igneous/metamorphic rock. Lost time (illustrative, label it
  «قيم تقريبية للتوضيح»): each eroded layer = 2 million years, the pause = 3 million years.
* **Sliders / toggles:** `type` choice «نوع عدم التوافق»: حتي (1) / زاوي (2) / لاتوافق (3) (default 1);
  `stage` «مراحل التكوين» 0–4 (step 0.01, default 4; with autoplay `stage = min(4, t/3)` when the toggle
  `play` «تشغيل المراحل» is 1); `erode` «عدد الطبقات المزالة بالتعرية» 0–3 (step 1, default 2);
  `tilt` «ميل الطبقات الأقدم» 0–45° (step 1, default 25, used only for type 2).
* **Readouts:** «عدد الطبقات المزالة» = `erode*(stage>2)`; «الفترة الزمنية الضائعة (تقريبية)» =
  `(type==3 ? 10 : 3 + 2*erode)*(stage>3)` مليون سنة; «ميل الطبقات الأقدم» = `tilt*(type==2)` °.
* **Guided tour:**
  1. «التوافق» — `type 1, erode 0, stage 1.5`: «طبقات أفقية متوازية ومستمرة: هذا هو التوافق، ويدل على
     استمرار الترسيب (الشكل ١).»
  2. «عدم التوافق الحتي (الشكل ٣)» — `type 1, erode 2, stage 4`, highlight the surface curve: «أزالت
     التعرية طبقتين كانتا بين المجموعتين، والسطح المتعرج (س) هو سطح عدم التوافق، ويمثل فترة زمنية
     ضائعة.»
  3. «عدم التوافق الزاوي (الشكل ٤)» — `type 2, tilt 25, stage 4`, highlight the conglomerate: «تعرضت
     الطبقات بعد انحسار البحر لحركات أرضية أمالتها، ثم ترسبت فوقها طبقات أفقية تبدأ بالكونجلوميرات
     (حصى وزلط).» Then let the student drag `stage` from 1 to 2 to see the tilting.
  4. «اللاتوافق (الشكل ٥)» — `type 3, stage 4`: «صخور رسوبية فوق صخور نارية أو متحولة.»
  5. «لماذا لا تكفي الملاحظة؟» — `type 2, tilt 0, erode 1, stage 4` (type 2 uses the almost flat
     erosion surface `0.05*sin`, and with `tilt 0` the older layers stay horizontal), camera from the
     front at distance 14: «قد تبدو الطبقات متوازية رغم وجود سطح عدم توافق (الفترة الزمنية الضائعة في
     العداد)؛ لذلك لا بد من معرفة أعمار الطبقات بمحتواها الأحفوري.»

---

## 2. `scenes/u8-relative-dating.json` — اقرأ التاريخ الجيولوجي لمقطع صخري

* **Lesson / page:** u8l2, PDF page 198 (after fig. 25, before «رتب الأحداث الجيولوجية»); also
  covers fig. 24 (same page) and the principle of inclusion (fig. 23, PDF 197).
* **What it shows (scenario «الشكل ٢٥», default):** the section of fig. 25 built event by event.
  * Layers before faulting (left block x < fault): أ limestone y 0–2.6, ب red y 2.6–3.2,
    جـ sandstone y 3.2–4.4.
  * Fault س: a plane inclined 60° (`x_f(y) = 0.6 + (y - 3)/tan(60°)`), drawn as a dark `rod`/`line`
    from (x_f(0), 0) to (x_f(6), 6) with two small `arrow`s showing the right block moving up and the
    left block moving down. The right block's boundaries are raised by `throw*clamp(ev-3,0,1)`
    (default throw 0.6); each layer is therefore two `surface` bands, left and right of `x_f(y)`.
  * Erosion (ev = 5): erosion level `E(u) = 4.0 + 0.06*sin(3*u)` cuts both blocks flat. With the
    default throw 0.6 the raised right block keeps only a thin band of جـ (y 3.8–4.0) above ب
    (y 3.2–3.8), while the left block keeps جـ y 3.2–4.0, as in the book's drawing; for throw > 0.8
    erosion removes جـ completely from the right block and starts cutting ب.
  * د purple shale y E–4.5 and هـ limestone y 4.5–6 deposited horizontally (ev = 6 and 7); the fault
    line is clipped at `E` (it does not cut د, هـ).
  * Each event shows a large step label `text` (visible only when `ev` equals its number), e.g. «١ – ترسيب الطبقة (أ)».
* **Scenario «الشكل ٢٤»** (choice): red host rock أ (box), a white intrusive body ب (a cone-like
  `surface` rising into أ, speckled), a purple dike جـ (`box` 0.5 thick, rotated 30°, cutting أ and ب),
  a wavy erosion surface and a yellow dotted sedimentary layer on top. Steps: أ → ب intrudes →
  جـ cuts both → erosion → top layer.
* **Rules:** law of superposition (each layer younger than the one below); cross-cutting (the fault or
  dike is younger than everything it cuts and older than what it does not cut); an erosion surface means
  a gap in time; inclusion (toggle `incl` «مبدأ الاحتواء» adds pebbles of أ (grey-blue spheres) at the
  base of د: the containing layer is younger than the source).
* **Sliders / toggles:** `scenario` choice: الشكل ٢٥ (1) / الشكل ٢٤ (2); `ev` «الحدث» 0–7 (step 1,
  default 7; do not call it `step`, which is a built-in function) for fig. 25 and 0–5 for fig. 24; `throw` «مقدار إزاحة الصدع» 0–1.5 (step 0.1, default 0.6);
  `incl` toggle (default 0); `order` toggle «إظهار ترتيب الأحداث» shows small numbered badges
  ١–٧ on each unit/feature.
* **Readouts:** «رقم الحدث» = `ev`; «عدد الأحداث قبل الصدع» = `min(ev, 3)`; «إزاحة الصدع» =
  `throw*(ev>=4)` (scene units).
* **Guided tour (fig. 25 reproduced exactly with the book's letters):**
  1. «قانون تعاقب الطبقات» — `ev 3`: «ترسبت (أ) ثم (ب) ثم (جـ): كل طبقة أحدث من التي تحتها.»
  2. «الصدع (س) قاطع» — `ev 4`, highlight the fault: «تعرض التعاقب لحركات تكتونية أدت إلى قطعه بالصدع
     (س)؛ والقاطع أحدث من المقطوع، فالصدع أحدث من (أ، ب، جـ).»
  3. «التعرية» — `ev 5`: «أزالت التعرية الأجزاء العليا من التعاقب، فتكون سطح عدم توافق.»
  4. «ترسيب (د، هـ)» — `ev 7, order 1`: «ترسبت (د) ثم (هـ) أفقياً، ولا يقطعهما الصدع فهما أحدث منه.
     الترتيب: أ ← ب ← جـ ← الصدع س ← التعرية ← د ← هـ.»
  5. «الشكل (٢٤)» — `scenario 2, ev 5`: «اندفع (جـ) خلال (ب) وكلاهما قطع (أ): أقدم الصخور (أ)، و(جـ)
     قاطع أحدث منهما.»

---

## 3. `scenes/u8-half-life.json` — الساعة النووية: الانحلال الإشعاعي وعمر النصف

* **Lesson / page:** u8l3, PDF page 201 (after the worked example of PDF 200–201); uses fig. 26
  (PDF 199) and table 1 (PDF 200).
* **What it shows:**
  * Left: a "rock sample" made of 400 atoms (`particles`, shape `sphere`, size 0.12) in a 20 × 20 grid
    inside a translucent grey `box` (opacity 0.15). Atom i is decayed when
    `rand(i) < 1 - 0.5^hl`; colour `{mix: ["#E0457B", "#E3B53B"], t: "1 - step(1 - 0.5^hl, rand(i))"}`
    (pink = العنصر المشع, yellow = العنصر الناتج, the colours of fig. 26). Legend with both colours.
  * Right: a `plot` panel (size 6 × 4): x = عدد فترات عمر النصف 0–6, y = الكتلة المتبقية (جم) 0–100;
    function `m0*0.5^x` (green `#2BA37A` as in fig. 26), marker at `x = hl`; a second function
    `m0*(1-0.5^x)` (yellow) for the product.
  * Optional bar chart under the plot: six `box`es at ن = 0…5 with heights `m0*0.5^k` (pink) stacked
    with `m0*(1-0.5^k)` (yellow), each with its value as a `text` (100، 50، 25، 12٫5، 6٫25، 3٫125) —
    exactly fig. 26.
  * A "clock" `torus` ring with a hand (`rod`) that turns one full turn per half-life
    (`rotation z = -tau*hRel`, so it restarts after the metamorphism) and a counter `text` «ن = …».
* **Rules:** `m' = m0*(1/2)^hl` (book: م' = م × (١/٢)^ن); `hl` (the book's ن) = elapsed half-lives; age = `hl*T`,
  where `T` comes from the isotope choice (table 1): U-238 → Pb-206 4467 مليون سنة; U-235 → Pb-207
  704 مليون سنة; K-40 → Ar-40 1193 مليون سنة; Rb-87 → Sr-87 48800 مليون سنة; C-14 → N-14 5730 سنة.
  «تحول» (metamorphism), only for K-40: toggle `heat` plus slider `hm` «لحظة التحول (عدد فترات
  عمر النصف منذ التبلور)» 0–10 (step 0.1, default 1.5). Expressions are stateless, so the reset is
  computed, not remembered: var `hRel = (heat && iso == 3) ? max(0, hlNow - hm) : hlNow` (half-lives
  counted by the clock since it was last reset). Argon atoms formed before the metamorphism escaped:
  atom i with `rand(i) < 1 - 0.5^min(hlNow, hm)` gets `opacity` `(heat && iso == 3) ? 0 : 1`; atoms that
  decayed after `hm` stay yellow. A red `text` «حدث التحول: هرب الأرجون» appears while
  `heat && iso == 3 && hlNow >= hm`. This is the book's point that metamorphic rocks date the
  metamorphism (PDF 201).
* **Sliders / toggles:** `iso` choice «النظير المشع» (values U-238 = 1, U-235 = 2, K-40 = 3, Rb-87 = 4,
  C-14 = 5; default 2), with var `T = iso == 1 ? 4467 : iso == 2 ? 704 : iso == 3 ? 1193 : iso == 4 ? 48800 : 5730`;
  `hl` «عدد فترات عمر النصف (ن)» 0–10 (step 0.01, default 0; with toggle `play` «تشغيل الزمن» use
  `hlNow = play ? min(10, t/2) : hl` in all expressions). Do **not** name this param `n`: inside
  `particles` `n` is the particle count; `m0` «الكتلة الأصلية» 10–200 جم (step 10, default 100); `heat` toggle «تحوّل الصخر بالحرارة» and `hm` «لحظة التحول» 0–10 (see Rules).
* **Readouts:** «الكتلة المتبقية من النظير المشع» = `m0*0.5^hl` جم (3 d.p.); «كتلة العنصر الناتج» =
  `m0*(1-0.5^hl)` جم; «النسبة المتحولة» = `100*(1-0.5^hl)` ٪; «عمر العينة» = `hl*T` (مليون سنة, or سنة
  for C-14, 0 d.p.); «العمر الذي تقيسه الساعة الإشعاعية» = `hRel*T` (equals «عمر العينة» unless the
  metamorphism toggle is on).
* **Guided tour:**
  1. «عمر النصف» — `hl 1`: «بعد فترة عمر نصف واحدة تحول نصف الذرات: ٥٠ جم مشع و٥٠ جم ناتج.»
  2. «منحنى الانحلال (الشكل ٢٦)» — animate hl from 0 to 5 (`playing: true`), bars visible: «تتناقص
     الكمية في كل فترة إلى نصف كميتها السابقة: ١٠٠، ٥٠، ٢٥، ١٢٫٥، ٦٫٢٥، ٣٫١٢٥ جم؛ الانحلال أسّي
     وليس خطياً.»
  3. «المثال المحلول» — `iso U-235, m0 100, hl 5`: «اليورانيوم ٢٣٥ المتبقي ٣٫١٢٥ جم والرصاص ٢٠٧
     ٩٦٫٨٧٥ جم؛ المجموع ١٠٠ جم، والمتبقي $\frac{١}{٣٢}$ أي خمس فترات، فعمر الصخر = ٧٠٤ × ٥ = ٣٥٢٠
     مليون سنة.» (readout shows 3520).
  4. «حدود طريقة الكربون ١٤» — `iso C-14, hl 10`: «بعد نحو عشر فترات (٥٧٣٠٠ سنة ≈ ٦٠ ألف سنة) يتبقى
     $\frac{١}{١٠٢٤}$ فقط من الكربون ١٤، فلا يمكن قياس أعمار أكبر بهذه الطريقة.»
  5. «إعادة ضبط الساعة بالتحول» — `iso K-40, hm 1.5, hl 2.5, heat 1`: «عند تحول الصخر يهرب غاز
     الأرجون، فتبدأ الساعة الإشعاعية بالعد من جديد وتؤرخ لحادثة التحول: يقيس الصخر فترة واحدة من
     عمر النصف فقط (منذ التحول) مع أن عمره الحقيقي ٢٫٥ فترة.»

# Unit 7 — 3D scene proposals (QScene)

Five interactive scenes for «البيئة ومشكلاتها». A `scene3d` placeholder block
(`origin: "added"`) is already in the lesson at the place given below. The book gives
few numbers for these processes, so several coefficients below are **illustrative** and
must be labelled as such in the scene description («قيم تقريبية للتوضيح»); every number
that comes from the book is marked *(book)*. Labels and readouts are Arabic; chemical
formulas are Latin (`SO₂`, `SO₃`, `H₂SO₄`). Unit accent colour `#A33F6B`.

Common conventions: y is up; 1 scene unit ≈ 1 km in landscape scenes; `t` in seconds.

---

## 1. `scenes/u7-acid-rain.json` — رحلة المطر الحمضي

* **Lesson / page:** u7l2, PDF page 162 (list ج of the effects of sulphur oxides, fig. 4),
  uses the emission table on PDF page 163.
* **What it shows:** a landscape strip 30 units long (green ground `plane` 30×8, x from −15
  to 15). Left (x = −12): a power station = grey `box` building + tall `cylinder` stack
  (h 3) and two cooling towers (`cylinder` with `radiusTop` < `radiusBottom`); next to it a
  road with three small car `box`es. A yellow `sphere` sun high in the sky (visible only
  when the sun toggle is on). Right part (x from 4 to 13): a forest made with `repeat`
  (cones on thin trunks, 6×3 grid) and a lake (`disc`, blue `#2F7FC1`) with two small fish
  (`sphere` + `cone`). Over the forest a grey cloud (several `sphere`s, opacity 0.8).
  * Emission `particles` (count 300) rise from the stack top and drift right with the wind:
    for particle i with phase `p = fract(t*0.08 + i/n)`: `x = -12 + p*xr`, `y = 3 + 2.5*smoothstep(0,0.3,p) + 0.3*sin(i)`,
    `z = 0.6*sin(i*1.7)`, where `xr = xRain + 12` (distance from the stack to the rain area).
    Colour by stage: grey `#8A8A8A` (SO₂) for p < 0.33, yellow `#E3C341` (SO₃) for
    0.33 ≤ p < 0.66, then light-blue droplets `#9FD3F5` (H₂SO₄) — use three particle sets
    with `visible` expressions, or one set with `color: {mix:[…], t:"p"}`.
  * Rain `particles` (count 200) fall from the cloud at `x = xRain ± 3` onto the forest/lake:
    `y = 4 - mod(t*3 + rand(i)*4, 4)`.
  * Tree colour `{mix: ["#2E7D32", "#8D6E63"], t: "damage"}`; lake colour
    `{mix: ["#2F7FC1", "#7A8F5A"], t: "damage"}`; a stone statue (`box` + `sphere`,
    label «الآثار») near the lake darkens with damage; fish `visible: "pH > 4.5"`.
  * Text labels at the three stages: «$SO_{2}$», «$SO_{3}$ (بوجود أشعة الشمس)»,
    «قطيرات $H_{2}SO_{4}$», «مطر حمضي».
* **Rules (illustrative):**
  * effective emission `Eeff = E * share/100`, `share` = SO₂ share of the chosen source
    *(book table: محطات الطاقة 71, الصناعة 19, المنازل 5, محركات المركبات 1, مصادر أخرى 4)*;
    scaled so that the power-station default gives clearly acid rain:
    `Eeff = E * share / 71`.
  * conversion needs sunlight: `conv = sun ? 1 : 0.3`.
  * rain pH: `pH = clamp(5.6 - 2.2*Eeff*conv/100, 3.2, 5.6)` (5.6 = natural rain).
  * transport distance: `xRain = clamp(-2 + wind, -2, 10)` (scene units; default wind 8
    puts the rain at x = 6, over the forest; wind 18 carries it to x = 10, over the lake), readout
    in km `dist = (xRain + 12) * 40` (illustrative: higher wind ⇒ the acid falls farther
    from its source, which is the danger stressed in the book).
  * `damage = clamp((5.6 - pH)/2.4, 0, 1)`.
* **Sliders / toggles:** `E` «كمية الوقود المحترق» 0–100 (وحدات نسبية, step 5, default 80);
  `src` choice «مصدر الانبعاث»: محطة طاقة (71) / مصانع (19) / منازل (5) / سيارات (1) (default 71);
  `wind` «سرعة الرياح» 0–20 m/s (step 1, default 8); `sun` toggle «أشعة الشمس» (default 1).
* **Readouts:** «حصة المصدر من انبعاث $SO_{2}$» = share (٪); «الرقم الهيدروجيني للمطر» pH
  (1 d.p.); «المسافة بين المصدر ومكان سقوط المطر» dist (km, 0 d.p.); «حالة الغابة» via
  damage (0–100 ٪).
* **Guided tour:**
  1. «من المدخنة» — default params, highlight the stack and grey particles. Text: «يحتوي الوقود
     على الكبريت، وعند احتراقه في المصانع ومحطات الطاقة ينطلق غاز $SO_{2}$.»
  2. «دور أشعة الشمس» — highlight yellow particles; then `sun = 0`. Text: «في وجود الأشعة
     الشمسية يتحول $SO_{2}$ إلى $SO_{3}$، ثم إلى قطيرات دقيقة من حمض $H_{2}SO_{4}$. أطفئ الشمس
     ولاحظ تباطؤ التحول.»
  3. «بعيداً عن المصدر» — `sun = 1`, `wind = 18`. Text: «تأتي خطورة المطر الحمضي عندما
     ينتقل في الهواء بعيداً عن مصدره ليسقط في مناطق أخرى.»
  4. «جدول الكتاب» — `src = 71` then `src = 1`. Text: «محطات الطاقة مسؤولة عن ٧١٪ من
     انبعاث $SO_{2}$، أما محركات المركبات فعن ١٪ فقط؛ قارن الرقم الهيدروجيني للمطر في الحالتين.»
  5. «الأضرار» — `src = 71`, `E = 100`, highlight forest, statue, lake. Text: «يتلف المطر
     الحمضي الغابات والنباتات، ويضر بمواد البناء والآثار، ويهدد حياة الأحياء المائية.»

## 2. `scenes/u7-thermal-inversion.json` — الانعكاس الحراري

* **Lesson / page:** u7l2, PDF page 166 (paragraph «تحدث عملية الانعكاس الحراري…»).
* **What it shows:** a valley city: ground `plane` 20×20, 25 grey building `box`es of
  random heights (`repeat` 5×5, `height: "0.3 + rand(i)*0.8"`), two factory stacks
  (`cylinder` h 1.5). Smoke `particles` (count 400) leave the stacks. Vertical axis = height
  0–3 km (1 unit = 1 km; draw a thin `line` with tick `text` labels 0, 1, 2, 3 كم).
  A translucent orange slab (`box` 20×0.2×20, opacity 0.25, label «طبقة هواء دافئ») at
  height `zb` is visible only when `inv = 1`. Beside the city a `plot` panel (size 4×5)
  «درجة الحرارة مع الارتفاع»: x = temperature (°C, 0–30), y = height (0–3 km), drawn as a
  function of y using a parametric `curve` (x = T(u), y = u) — or rotate the plot so that
  its x axis is the height: `functions: [{expr: "Tz(x)"}]` with x = height.
* **Rules:**
  * normal lapse rate 6.5 °C/km: `T(z) = T0 - 6.5*z`, `T0 = 20`.
  * with inversion (`inv = 1`): `T(z) = T0 - 6.5*z` for z < zb; `T0 - 6.5*zb + dT*(z - zb)/0.2`
    for zb ≤ z < zb + 0.2; above that it decreases again at 6.5 °C/km.
  * mixing height `H = inv ? zb : 3`; smoke particle i: `p = fract(t*0.1 + i/n)`,
    `y = min(H, 3*p)`, `x = xs + (wind*0.4 + 0.3)*p*8*cos(i)`, `z = (wind*0.4 + 0.3)*p*8*sin(i)`
    — under an inversion particles pile up below `zb` and spread sideways.
  * relative concentration `C = Q / (H * (wind + 0.5))`, visibility
    `V = clamp(10 / (1 + C), 0.2, 10)` km (illustrative); fog colour of the scene
    background `{mix: ["#87CEEB", "#7A7468"], t: "clamp(C/8, 0, 1)"}`.
* **Sliders / toggles:** `inv` toggle «انعكاس حراري» (default 0); `zb` «ارتفاع الطبقة الدافئة»
  0.2–1.5 km (step 0.1, default 0.5); `dT` «فرق الحرارة في الطبقة الدافئة» 0–10 °C (default 6);
  `wind` «سرعة الرياح» 0–10 m/s (default 3); `Q` «كمية الدخان المنبعث» 1–10 (default 5).
* **Readouts:** «ارتفاع طبقة الخلط» H (km, 1 d.p.); «تركيز الملوثات (نسبي)» C (1 d.p.);
  «مدى الرؤية» V (km, 1 d.p.); «درجة الحرارة عند سطح الأرض» T0 (°C).
* **Guided tour:**
  1. «الوضع الطبيعي» — `inv = 0`. Text: «في الوضع الطبيعي تقل درجة الحرارة بالارتفاع، فيصعد
     الدخان الدافئ ويتبدد في طبقات الجو العليا.»
  2. «طبقة دافئة فوق طبقة باردة» — `inv = 1`, highlight the slab and the plot. Text: «عندما
     تعلو طبقة من الهواء الدافئ طبقة من الهواء البارد تنعكس الحالة، فلا يستطيع الدخان الصعود
     خلالها.»
  3. «هواء ساكن» — `wind = 0`, `Q = 8`. Text: «يُحتجز الضباب الدخاني قرب سطح الأرض دون
     تبدد، فيزداد التلوث وتنعدم الرؤية أحياناً.»
  4. «لندن ونيويورك» — `inv = 1`, `zb = 0.2`, `wind = 0`, `Q = 10`. Text: «حدثت حالات
     الانعكاس الحراري في الأربعينات والخمسينات في مدن صناعية كبرى مثل لندن ونيويورك وأدت
     إلى موت آلاف الأشخاص.» *(book)*
  5. «الرياح تنقذ المدينة» — `wind = 8`. Text: «الرياح تشتت الملوثات أفقياً فتنخفض تراكيزها.»

## 3. `scenes/u7-marine-pollution.json` — تلوث البيئة البحرية: النفط والعناصر الثقيلة

* **Lesson / page:** u7l3, PDF page 168 (oil pollution paragraph, figs. 6–7, and the
  heavy-metals paragraph that continues on p. 169).
* **What it shows:** a cut-away block of sea (`box` 12×4×6, blue `#2F7FC1`, opacity 0.35)
  under a sky. Two parts controlled by a choice param `mode`:
  * **mode 1 — النفط:** a black `disc` on the water surface (y = 0) with radius
    `r = 0.4*sqrt(area/pi)` scene units (area in km²) and a tanker `box` beside it.
    O₂ `arrow`s (cyan, 8 of them via `repeat`) go from the air into the water; arrows whose
    x lies under the slick are hidden (`visible: "abs(xi) > r"`). Fish (`sphere` + `cone`,
    6 via `repeat`) under the slick turn grey and sink when `O2 < 3`. A gull (`sphere` +
    two thin `box` wings) on the slick turns black (fig. 7).
  * **mode 2 — العناصر الثقيلة (السلسلة الغذائية):** five trophic levels stacked from
    bottom to top on the right side: الماء → الطحالب (phytoplankton, 60 green small
    spheres) → حيوانات هائمة (30 tiny white spheres) → أسماك صغيرة (8) → سمكة كبيرة (2,
    large) → الإنسان (a simple figure on a boat or a plate). Red `particles` inside every
    level; their count per level is proportional to `log10(C_k)` so the density visibly
    increases upward. Vertical arrows between levels labelled «يتغذى على».
* **Rules:**
  * oil (book): `area = 12 * oil` km² *(book: طن واحد من النفط قد يغطي ١٢ كم²)*;
    dissolved oxygen under the slick (illustrative): `O2 = clamp(8 - 6*cover, 1, 8)` mg/L
    with `cover = clamp(area/600, 0, 1)` (fraction of the bay covered).
  * heavy metals (illustrative bioaccumulation): `C1 = Cw * 1000` (uptake by algae, µg/kg),
    `C_k = C1 * f^(k-1)` for k = 2…5 with magnification factor `f` per trophic level.
    Show the guideline line «الحد المسموح في الأسماك ≈ 500 µg/kg» (Codex guideline for
    mercury in non-predatory fish 0.5 mg/kg; label it as an outside reference).
* **Sliders / toggles:** `mode` choice النفط / العناصر الثقيلة; `oil` «كمية النفط المتسرب»
  0–50 طن (step 1, default 10); `Cw` «تركيز الزئبق في الماء» 0.001–0.1 µg/L (default 0.01);
  `f` «معامل التضخم في كل مستوى غذائي» 2–10 (default 5); `metal` choice زئبق / رصاص
  (only changes labels and colours).
* **Readouts:** mode 1: «مساحة البقعة» area (km², 0 d.p.), «الأكسجين المذاب» O2 (mg/L, 1 d.p.);
  mode 2: «التركيز في الطحالب / الأسماك الصغيرة / السمكة الكبيرة / غذاء الإنسان» (µg/kg),
  «كم مرة يزيد التركيز في السمكة الكبيرة عنه في الماء» `C4/Cw` (scientific notation).
* **Guided tour:**
  1. «طبقة رقيقة من النفط» — mode 1, `oil = 1`. Text: «يطفو النفط على سطح الماء ويكون طبقة
     رقيقة؛ وقد يغطي طن واحد من النفط ١٢ كم².» *(book)*
  2. «منع التبادل الغازي» — `oil = 25` (area 300 km², O₂ = 5 mg/L), then `oil = 50` (area
     600 km², cover 1, O₂ = 2 mg/L < 3 so the fish turn grey and sink); highlight the hidden
     O₂ arrows. Text:
     «تعزل طبقة النفط الماء عن الغلاف الجوي وتمنع التبادل الغازي، فينقص الأكسجين المذاب
     وتموت الكائنات المائية.»
  3. «العناصر الثقيلة» — mode 2, default values. Text: «الرصاص من وقود السفن، والزئبق
     والزرنيخ وغيرها تترسب في أجسام الأحياء البحرية.»
  4. «من الطحالب إلى الإنسان» — `f = 8`, highlight the levels in order. Text: «لا يُطرح المعدن
     بسهولة، فيتراكم ويزداد تركيزه في كل مستوى غذائي حتى يصل إلى الإنسان الذي يتغذى على
     الأسماك.»
  5. «الحماية» — `Cw = 0.001`. Text: «معالجة مياه المصانع والمصافي قبل طرحها في البحر
     تقلل التركيز في الماء، فينخفض في السلسلة كلها.»

## 4. `scenes/u7-noise-levels.json` — مقياس شدة الضجيج

* **Lesson / page:** u7l4, PDF page 171 (effects of noise; the 90 dB and 115 dB values are
  on pp. 170–171).
* **What it shows:** a stylised human head (`sphere` r 0.5, skin colour) with an ear
  (`torus` small) facing +x. A sound source object on the x axis at distance `d` (scaled
  `x = 1 + 2*log10(d)`) whose shape depends on the chosen source (simple primitives:
  vacuum cleaner, car, saw/workshop, aircraft, explosion flash). Expanding sound rings:
  `repeat` 4 × `ring` around the source, `outerRadius: "0.2 + fract(t*0.8 + i/4)*3"`,
  opacity fading with radius, colour by level. A vertical dB meter beside the head: a
  `box` bar of height `L/30` with colour `{mix: ["#2E7D32", "#C62828"], t: "clamp((L-60)/60,0,1)"}`
  and two fixed horizontal marker lines with `text` labels «٩٠ ديسيبل: ضرر عند التعرض
  الطويل» and «١١٥ ديسيبل: الانفجارات» *(book)*. When `L ≥ 115`, the eardrum (a thin
  `disc` inside the ear) flashes red.
* **Rules:**
  * level at the listener: `L = Ls - 20*log10(d) - 25*prot` (free-field spreading from a
    1 m reference level `Ls`; ear protection reduces ~25 dB).
  * typical `Ls` at 1 m (illustrative): مكنسة كهربائية 75، سيارة مارة 85، دراجة نارية 95،
    ورشة حدادة / منشار حجارة 105، مكبر صوت في حفل 115، طائرة نفاثة عند الإقلاع 140،
    انفجار 170.
  * permissible exposure (NIOSH-style 3 dB exchange): `Tsafe = 8 / 2^((L - 85)/3)` hours,
    shown in hours or minutes; for `L < 85` show «آمن».
* **Sliders / toggles:** `src` choice (the seven sources above, default ورشة حدادة);
  `d` «المسافة من المصدر» 1–300 m (default 5); `prot` toggle «سدادات الأذن» (default 0).
* **Readouts:** «شدة الصوت عند الأذن» L (dB, 0 d.p.); «مدة التعرض الآمنة تقريباً» Tsafe;
  «التأثير المتوقع» text from thresholds (<90 «إزعاج»، 90–115 «تأثيرات نفسية وعصبية
  وتدهور تدريجي في السمع مع طول التعرض»، ≥115 «خطر شديد على غشاء الطبلة»).
* **Guided tour:**
  1. «ما الضجيج؟» — vacuum cleaner, d = 1. Text: «الضجيج ازدحام وحدّة الأصوات التي تزعج
     الإنسان وتضر سمعه وجهازه العصبي.»
  2. «حد ٩٠ ديسيبل» — ورشة حدادة, d = 3 (≈ 95 dB). Text: «التعرض لأصوات تزيد شدتها عن ٩٠
     ديسيبل لفترة طويلة يؤثر سلباً على الحالة النفسية والأداء الوظيفي للجسم.» *(book)*
  3. «الانفجارات» — انفجار, d = 50 (≈ 136 dB). Text: «تولّد الانفجارات أصواتاً تزيد شدتها عن
     ١١٥ ديسيبل قد تمزق غشاء الطبلة وتسبب فقدان السمع.» *(book)*
  4. «المسافة تحمي» — طائرة, d from 10 to 300 (set 300). Text: «كلما ابتعدنا عن المصدر
     قلّت الشدة؛ ولذلك تُبعد المطارات والمصانع والورش عن المدن والأحياء السكنية.»
  5. «الحماية الكاملة للأذن» — ورشة حدادة, d = 3, `prot = 1`. Text: «في حالة عدم توفر
     الحماية الكاملة للأذن يؤدي الضجيج المستمر إلى تدهور تدريجي في السمع.»

## 5. `scenes/u7-groundwater-basin.json` — نضوب حوض المياه الجوفية

* **Lesson / page:** u7l8, PDF page 179 (activity (١)), with the deficit table on p. 178.
* **What it shows:** a cut-away block of ground 10×4×6: top soil (brown `box`, permeable,
  slightly transparent), a thick aquifer layer of porous rock (sand-coloured `box`) and an
  impermeable bedrock (dark grey `box`) at the bottom. Inside the aquifer a blue `box`
  «المياه الجوفية» whose height is `3*S/S0` (scale y) — the water table falls as storage
  falls. On the surface: green qat field (`repeat` of small green boxes), three to eight
  artesian wells (`cylinder` + blue pump `box`, count = `round(W/120)` via `repeat` with
  `visible`), water `particles` rising inside each well pipe and spraying onto the field;
  rain `particles` falling and slowly infiltrating down to the aquifer (speed ∝ R).
  A `plot` panel «المخزون الجوفي (مليار م³)» vs year 2000–2060 with the straight line
  `S(y) = S0 - (W - R)*(y - 2000)/1000` and a marker at the current year.
* **Rules (book activity):**
  * year shown: `yr = 2000 + mod(t*2, 60)` (2 years per second, loops).
  * deficit `def = W - R` (million m³/yr); storage `S = max(0, S0 - def*(yr - 2000)/1000)`
    (billion m³); depletion year `yd = def > 0 ? 2000 + S0*1000/def : ∞` (show «لا ينضب»
    when def ≤ 0).
* **Sliders:** `S0` «المخزون المتبقي عام ٢٠٠٠م» 2–20 مليار م³ (step 0.5, default 10);
  `W` «السحب السنوي» 100–1500 مليون م³ (step 5, default 800); `R` «التعويض (التجدد) السنوي»
  0–800 مليون م³ (step 5, default 265).
* **Readouts:** «العجز السنوي» def (مليون م³); «المخزون في السنة الحالية» S (مليار م³, 1 d.p.);
  «سنة النضوب المتوقعة» yd (0 d.p.); «السنة» yr.
* **Guided tour:**
  1. «كيف تكون الحوض؟» — highlight rain particles, soil and bedrock. Text: «تتسرب مياه الأمطار
     عبر التربة والصخور المسامية وتتجمع فوق طبقة صماء خلال آلاف السنين.»
  2. «النشاط (١)» — S0 = 10, W = 800, R = 265. Text: «العجز السنوي = ٨٠٠ − ٢٦٥ = ٥٣٥ مليون م³،
     فينفد مخزون ١٠ مليار م³ بعد ١٠٠٠٠ ÷ ٥٣٥ ≈ ١٨٫٧ سنة، أي نحو عام ٢٠١٨–٢٠١٩م.» *(book numbers)*
  3. «اليمن كلها» — S0 = 20, W = 1500, R = 800 (deficit 700). Text: «يستهلك اليمن سنوياً
     ٢٨٠٠–٣٤٠٠ مليون م³ ويتجدد ٢١٠٠–٢٥٠٠ مليون م³ فقط، فالعجز السنوي ٧٠٠–٩٠٠ مليون م³.» *(book)*
     (slider ranges show the deficit only; the national figures are larger than one basin.)
  4. «قبل الآبار الارتوازية» — W = 200, R = 265. Text: «عندما كان السحب أقل من التعويض لم
     يحدث تناقص في الأحواض؛ بدأ التناقص مع التوسع في حفر الآبار الارتوازية لري القات.»
  5. «ماذا لو رشّدنا الري؟» — W = 400, R = 265. Text: «استهلاك الزراعة نحو ٩٠٪ من المياه؛
     خفض السحب بالري الحديث يؤخر النضوب كثيراً (إلى نحو عام ٢٠٧٤م هنا).»

# Unit 9 — 3D scene proposals (QScene) — «الكيمياء والبيئة»

Four interactive scenes. A `scene3d` placeholder block (`origin: "added"`) is already in the
lesson at the place given. The unit has no numeric worked examples, so each tour reproduces the
book's own numbers (0.035 % CO₂, rain pH 5.6 → 3, the balanced equations with their coefficients).
Colour code used in all four scenes (CPK-like, so students meet the same colours everywhere):
C black `#2B2B2B`, O red `#D63A3A`, N blue `#3A62D6`, S yellow `#E3C23B`, H white `#F2F2F2`,
Ca green `#5BBF6A`. Unit accent colour `#28407A`. All labels/readouts in Arabic; formulas
in the text objects use QMath (`$CO_{2}$`).

---

## 1. `scenes/u9-greenhouse.json` — ظاهرة الاحتباس الحراري

* **Lesson / page:** u9l2, PDF page 173 (fig. ٩-٢; text pp. 172–173).
* **What it shows:** night-blue background `#0B1530`. Earth = large sphere (radius 4, centre
  (0, −4, 0), blue `#2E6FD1` with a green `#3C8D4A` cap at the top) so the camera sees a curved
  horizon as in fig. ٩-٢. Atmosphere = a transparent shell (sphere radius 5.2, opacity
  `0.06 + 0.10*(co2-180)/1020`, colour mix `#9ECFFF`→`#C9B37A` by CO₂, `doubleSided`). Sun = emissive
  yellow sphere (radius 0.8) at (−7, 6, 0) with a `text` «الشمس».
  * **Short-wave sunlight:** `particles` (count 40, yellow `#FFE27A`, dot) moving on straight lines
    from the sun to random points on the Earth cap: `position = lerp(sun, target_i, fract(t*0.5 + rand(i)))`.
    They pass through the shell unchanged (label «امتصاص الموجات القصيرة»).
  * **Long-wave infrared:** `particles` (count 60, red `#FF4F6D`) leaving the surface upward.
    Particle i is "trapped" if `rand(i+7) < f` (f = trapped fraction, see below): it rises to the
    shell (radius 5.2) and comes back down (`wave()` on its radial coordinate); otherwise it rises
    past the shell and fades out (opacity `1 - fract(...)`). Labels «انبعاث موجات الأشعة الحمراء
    الطويلة من الأرض» and «حجز جزء من الأشعة الحمراء بواسطة البيت الأخضر».
  * **CO₂ molecules:** `repeat` count 40 of a ball-and-stick O=C=O (C sphere r 0.12, two O
    spheres r 0.14 at ±0.32 on a local x-axis, two `rod`s with `order: 2`), placed at random
    points inside the shell (spherical coords from `rand(i)`), slowly rotating; visible when
    `i < round(40*co2/1200)`. Tapping one shows `info`: «جزيء $CO_{2}$ يمتص الأشعة تحت الحمراء».
  * A thermometer at the right edge: `cylinder` (radius 0.12, height 3, glass, opacity 0.3) with a
    red inner cylinder whose `scale` y = `(Ts+20)/60`.
* **Model (illustrative energy balance, stated in the scene description):**
  * `dF = 5.35*ln(co2/280)` (radiative forcing, W/m²)
  * `Ts = atm ? 13.7 + 0.8*dF : -18` (°C; −18 °C is Earth's temperature with no greenhouse gases)
  * `f = atm ? clamp(0.58 + 0.06*ln(co2/280), 0, 0.95) : 0` (fraction of IR particles turned back)
* **Params:** `co2` «تركيز $CO_{2}$» 180–1200 ppm, step 10, default 350; `atm` toggle «الغلاف
  الجوي» default 1; `spd` «سرعة العرض» 0.25–2, default 1 (multiplies t in particle motion).
* **Readouts:** «نسبة $CO_{2}$ في الهواء» = `co2/10000` % (3 digits); «التأثير الإشعاعي» = `dF`
  W/m² (2 digits); «درجة حرارة سطح الأرض» = `Ts` °م (1 digit); «الأشعة تحت الحمراء المحتجزة» =
  `100*f` % (0 digits).
* **Legend:** yellow «أشعة الشمس (موجات قصيرة)», red «أشعة تحت حمراء (موجات طويلة)», black/red
  «جزيء $CO_{2}$».
* **Guided tour:**
  1. «أشعة الشمس» — highlight sunlight particles. «تمتص الأرض الحرارة القادمة من الشمس على هيئة موجات قصيرة تنفذ من الغلاف الجوي.»
  2. «الأرض تعكس الحرارة» — highlight IR particles. «تعكس الأرض معظم تلك الحرارة إلى الطبقات العليا على هيئة أشعة تحت حمراء.»
  3. «نسبة الكتاب: ٠٫٠٣٥٪» — params co2 = 350. «عند ٠٫٠٣٥٪ من $CO_{2}$ (كما في الكتاب) يحتجز الغلاف الجوي جزءاً من الأشعة تحت الحمراء، ودرجة حرارة السطح نحو ١٤٫٧°م.»
  4. «زيادة $CO_{2}$» — params co2 = 700. «عند مضاعفة النسبة إلى ٠٫٠٧٪ يُحتجز جزء أكبر من الأشعة الحرارية غير المنعكسة فترتفع حرارة الأرض نحو ٣°م: هذه هي ظاهرة الاحتباس الحراري.» (Ts ≈ 17.6 °C)
  5. «بدون غلاف جوي» — params atm = 0. «لو لم تكن هناك غازات تمتص الأشعة تحت الحمراء لهربت كل الحرارة وصارت حرارة الأرض نحو −١٨°م؛ فالاحتباس الطبيعي ضروري للحياة، وزيادته هي المشكلة.»

## 2. `scenes/u9-acid-rain.json` — تكوُّن المطر الحمضي وآثاره

* **Lesson / page:** u9l2, PDF page 178 (fig. ٩-٤, equations pp. 178–179).
* **What it shows:** daylight sky `#BFD9F2`, green ground `plane` (20×12). Left: a factory (grey
  `box` 3×2×2) with two chimneys (`cylinder` r 0.25, h 3). Middle: a road with two small cars
  (boxes) at the front. Above at y = 7: a cloud (`group` of 6 white spheres r 0.9–1.4, colour mix
  white→`#8A8F80` by `1 - (pHr-3)/2.6`). Right: a lake (`disc` r 3, colour mix `#2E7FD1`→`#7A8A3A`
  by `clamp((6.5-pHl)/3,0,1)`), 6 fish (small orange spheres scaled [1.6,0.7,0.6]) swimming in
  circles, `visible: "pHl >= 5"`. In front: a statue — pedestal `box` + body `cylinder` + head
  `sphere` (light stone `#D8D2C4`); the head radius is `0.45*clamp(1 - erosion, 0.35, 1)` where
  `erosion = 0.004*mgCa*min(t,60)/60` grows with time (reset by the loop), and its colour darkens.
  Behind the lake: three trees (cone + cylinder) whose crown colour mixes green→brown by Al³⁺.
  * Gas particles: `particles` from the chimneys (count `round(so2/10)+5`, yellow = $SO_{2}$/$SO_{3}$)
    and from the car exhausts (count `round(no2/10)+5`, brown `#9A5B2E` = $NO_{2}$) rising to the
    cloud along curved paths.
  * Rain: `particles` (count 120, blue dots) falling from the cloud to the lake and the statue,
    colour mix blue→yellow-green by acidity.
  * `text` labels at the cloud showing the book's four equations
    $CO_{2} + H_{2}O \rightarrow H_{2}CO_{3}$, $SO_{2} + H_{2}O \rightarrow H_{2}SO_{3}$,
    $SO_{3} + H_{2}O \rightarrow H_{2}SO_{4}$, $2NO_{2} + H_{2}O \rightarrow HNO_{3} + HNO_{2}$,
    and at the statue $H_{2}SO_{4} + CaCO_{3} \rightarrow CaSO_{4} + H_{2}O + CO_{2}$.
* **Model:** rain water in equilibrium with CO₂ alone has [H⁺] = 10⁻⁵·⁶ mol/L. Sulfur oxides add
  H₂SO₄ (2 H⁺ each) and nitrogen oxides add HNO₃ (1 H⁺ each):
  * `H = 10^(-5.6) + 2*so2*1e-6 + no2*1e-6` (so2, no2 in µmol/L of acid in the rain)
  * `pHr = -log10(H)` (rain pH)
  * `pHl = clamp(pHr + (lime ? 1.5 : 0.3), 0, 7)` (lake pH; limestone bed toggle buffers)
  * `mgCa = 1000*100*H/2` (mg of CaCO₃ that one litre of this rain can dissolve: 2 H⁺ per CaCO₃, M = 100 g/mol)
  * `Al = 1e6*H/3` (µmol of Al³⁺ released per litre from Al(OH)₃ + 3H⁺ → Al³⁺ + 3H₂O)
* **Params:** `so2` «حمض الكبريتيك في المطر (من $SO_{x}$)» 0–500 µmol/L, step 10, default 0;
  `no2` «حمض النيتريك في المطر (من $NO_{x}$)» 0–500 µmol/L, step 10, default 0; `lime` toggle
  «قاع البحيرة من الحجر الجيري» default 0.
* **Readouts:** «pH ماء المطر» = `pHr` (2 digits); «pH البحيرة» = `pHl` (1 digit); «$CaCO_{3}$ الذي يذيبه لتر من المطر» = `mgCa` ملجم (1 digit); «أيونات $Al^{3+}$ المتحررة من التربة» = `Al` ميكرومول/لتر (0 digits).
* **Guided tour:**
  1. «مطر نظيف» — so2 = 0, no2 = 0. «حتى المطر النظيف حمضي قليلاً لأن $CO_{2}$ يذوب مكوِّناً $H_{2}CO_{3}$؛ الرقم الهيدروجيني ٥٫٦ كما في الكتاب.»
  2. «أكاسيد الكبريت» — so2 = 250. highlight factory particles. «يتأكسد $SO_{2}$ إلى $SO_{3}$ الذي يكوِّن مع بخار الماء حمض الكبريتيك؛ ينخفض pH المطر إلى نحو ٣٫٣.»
  3. «مثال الكتاب: pH = 3» — so2 = 500. highlight lake and statue. «عند pH = ٣ يصبح تركيز $H^{+}$ أكبر بنحو ٤٠٠ مرة من المطر العادي؛ تختفي الأسماك من البحيرة، ويذيب كل لتر من المطر نحو ٥٠ ملجم من كربونات الكالسيوم فيتآكل التمثال كما في الشكل (٩-٤).»
  4. «أكاسيد النيتروجين» — so2 = 0, no2 = 500. «$2NO_{2} + H_{2}O \rightarrow HNO_{3} + HNO_{2}$: عوادم السيارات وحدها تخفض pH المطر إلى نحو ٣٫٣.»
  5. «انحسار الغابات» — so2 = 250, no2 = 250. highlight trees. «يذيب الحمض هيدروكسيد الألومينيوم في التربة فتتحرر أيونات $Al^{3+}$ وتدخل جذوع النباتات فتسممها.»

## 3. `scenes/u9-photochemical-smog.json` — التفاعلات الكيميائية الضوئية للضباب الدخاني

* **Lesson / page:** u9l2, PDF page 179 (fig. ٩-٥; reactions pp. 175–177).
* **What it shows:** two parts side by side.
  * **Left – molecules (x from −6 to 0):** a looping 6-second animation (`time.loop = 6`):
    a bent $NO_{2}$ (N blue sphere r 0.22, two O red spheres r 0.2 at 134°, `rod` order 2 and 1)
    sits at (−4, 1, 0). At t = 1 s a violet UV photon (small emissive sphere `#9B5CFF` with a `trail`)
    comes from the top-left and hits it (only if `sun > 0`); at t = 2 s the molecule splits: an
    O atom flies right (position `lerp` from N–O bond to (−1.5, 1, 0)), leaving NO (`rod` order 2).
    An $O_{2}$ molecule (two red spheres, `rod` order 2) waits at (−1.2, 1, 0); at t = 3.5 s the O atom
    joins it forming bent $O_{3}$ (three red spheres). Labels show the book's equations
    $NO_{2} + \text{Energy} \rightarrow NO + O$ and $O + O_{2} \rightarrow O_{3}$. A grey hydrocarbon
    «RH» (ball-and-stick propane C₃H₈ from fig. ٩-٥) floats nearby; when `t > 4.5` a text appears:
    $RO_{2} + NO \rightarrow$ «ألدهيدات + $NO_{2}$» and «PAN».
  * **Right – a day in the city:** a `plot` panel (size [6,4], at x = 4) with x = hour 0–24 and
    y = 0–0.6 ppm, three functions (illustrative curves):
    * NO (blue): `0.05*k + 0.30*k*exp(-((x-8)/1.5)^2)` (morning traffic peak)
    * NO₂ (brown): `0.04*k + 0.25*k*exp(-((x-10)/2)^2)`
    * O₃ (violet): `0.03 + 0.28*k*sun*exp(-((x-14)/2.5)^2)` (afternoon peak, needs sunlight)
    `marker: {x: "hour"}` follows the O₃ curve (list O₃ first). A horizontal dashed `line` at
    0.12 ppm labelled «حد الضباب الدخاني». Under the plot a small city skyline (boxes) whose
    haze (`plane`, brownish, opacity `clamp((O3-0.04)*3,0,0.7)`) thickens with ozone.
* **Vars:** the day clock is the param `hour` (the molecule animation already uses the looping
  `t`, so the plot is driven by the slider and by the tour steps, not by `t`):
  `NO = 0.05*k + 0.30*k*exp(-((hour-8)/1.5)^2)`, `NO2 = 0.04*k + 0.25*k*exp(-((hour-10)/2)^2)`,
  `O3 = 0.03 + 0.28*k*sun*exp(-((hour-14)/2.5)^2)`; the photon is `visible: "sun > 0"`.
* **Params:** `k` «حركة السيارات (نسبية)» 0–2, step 0.1, default 1; `sun` «شدة الأشعة فوق
  البنفسجية» 0–1, step 0.05, default 1; `hour` «الساعة» 0–24, step 0.5, default 14.
* **Readouts:** «الساعة» `hour`; «[NO]» `NO` ppm (2 digits); «[$NO_{2}$]» `NO2` ppm; «[$O_{3}$]» `O3` ppm;
  «حالة الجو» text via readout expression `O3 > 0.12 ? 1 : 0` shown as «ضباب دخاني (1) / صافٍ (0)».
* **Guided tour:**
  1. «ساعة الذروة الصباحية» — hour = 8. «تحرق محركات السيارات الوقود عند درجة حرارة عالية: $N_{2} + O_{2} \rightarrow 2NO$، فيرتفع تركيز NO صباحاً.»
  2. «تأكسد NO» — hour = 10. «$2NO + O_{2} \rightarrow 2NO_{2}$: يبلغ $NO_{2}$ (الغاز البني) أعلى تركيز بعد ساعتين.»
  3. «تفاعلات الكتاب الضوئية» — hour = 14, highlight the molecules. «يمتص $NO_{2}$ الأشعة فوق البنفسجية فيتفكك: $NO_{2} + \text{Energy} \rightarrow NO + O$، ثم $O + O_{2} \rightarrow O_{3}$؛ يتجاوز الأوزون ٠٫١٢ جزء في المليون فيتكون الضباب الدخاني.»
  4. «بدون ضوء الشمس» — sun = 0. «من دون الأشعة فوق البنفسجية لا يتفكك $NO_{2}$ ولا يتكون الأوزون: لذلك يسمى الضباب الدخاني ضباباً كيميائياً ضوئياً.»
  5. «تقليل السيارات» — sun = 1, k = 0.3. «تقليل حركة السيارات واستخدام المحولات الحفزية يخفض NO والأوزون ويزول الضباب.»

## 4. `scenes/u9-catalytic-converter.json` — المحوِّل الحفزي

* **Lesson / page:** u9l5, PDF page 183 (equations pp. 182–183).
* **What it shows:** a horizontal exhaust line along x: engine side pipe (`cylinder` axis x,
  r 0.5, x −8…−3, dark grey), converter canister (`box` 6×2.4×2.4, x −3…3, brushed steel, opacity
  0.25 so the inside is visible), outlet pipe (x 3…8). Inside the canister a honeycomb: `repeat`
  5×5 thin square channels (`box` 6×0.36×0.36 wireframe, ceramic `#E8DCC0`) coated with tiny
  catalyst dots (`particles` 200, gold `#E3B341`, sphere) — label «عوامل حفازة». Four CaO pellets
  (green-white spheres r 0.25) sit near the outlet end; a white crust (`sphere` shell r `0.25 + 0.1*capt`)
  grows on them as $CaSO_{4}$ forms.
  * Molecules move along +x with speed 2 (position x = `-8 + mod(t*2 + 16*rand(i), 16)`):
    `repeat` of 12 CO (C black + O red, `rod` order 3), 12 NO (N blue + O red, `rod` order 2),
    4 SO₂ (bent, S yellow + 2 O red). For x > 0 (second half of the canister) molecule i is
    "converted" if `rand(i+3) < eta`: CO pairs and NO pairs hide and their products appear in the
    same place — N₂ (two blue spheres, `rod` order 3) and CO₂ (O=C=O, `rod` order 2); converted
    SO₂ hides (captured). Unconverted molecules continue out of the pipe unchanged.
* **Model:**
  * `eta = cat ? 0.95*smoothstep(200, 350, T) : 0` (light-off temperature of the catalyst, °C — illustrative)
  * `r = eta*min(co, no)` (mol reacting by $2CO + 2NO \rightarrow N_{2} + 2CO_{2}$, 1 : 1)
  * outputs: `COout = co - r`, `NOout = no - r`, `N2 = r/2`, `CO2 = r`
  * sulfur: `capt = eta*so2` (mol $SO_{2}$ captured by $2SO_{2} + 2CaO + O_{2} \rightarrow 2CaSO_{4}$), `CaSO4 = capt`,
    `mCaO = 56*capt` g of CaO consumed.
* **Params:** `T` «درجة حرارة المحول» 20–600 °C, step 10, default 400; `cat` toggle «العامل الحفاز»
  default 1; `co` «$CO$ الداخل» 0–100 mol, default 50; `no` «$NO$ الداخل» 0–100 mol, default 50;
  `so2` «$SO_{2}$ الداخل» 0–20 mol, default 2.
* **Readouts:** «كفاءة التحويل» `100*eta` % ; «$CO$ الخارج» `COout` mol; «$NO$ الخارج» `NOout` mol;
  «$N_{2}$ الناتج» `N2` mol; «$CO_{2}$ الناتج» `CO2` mol; «$CaSO_{4}$ المتكون» `CaSO4` mol;
  «كتلة $CaO$ المستهلكة» `mCaO` g.
* **Guided tour:**
  1. «محرك بارد» — T = 20. «عند تشغيل السيارة يكون المحول بارداً فلا تعمل العوامل الحفازة، وتخرج $CO$ و $NO$ كما هي.»
  2. «معادلة الكتاب» — T = 400, co = 2, no = 2. «$2CO + 2NO \rightarrow N_{2} + 2CO_{2}$: كل ٢ مول من CO و ٢ مول من NO تعطي ١ مول من $N_{2}$ و ٢ مول من $CO_{2}$ (الكفاءة هنا ٩٥٪).»
  3. «حجز ثاني أكسيد الكبريت» — so2 = 2, highlight CaO pellets. «$2SO_{2} + 2CaO + O_{2} \rightarrow 2CaSO_{4}$: لحجز ٢ مول (١٢٨ جم) من $SO_{2}$ حجزاً تاماً يلزم ٢ مول (١١٢ جم) من $CaO$؛ وبكفاءة ٩٥٪ يُحجز ١٫٩ مول وتُستهلك نحو ١٠٦ جم من $CaO$ كما في القراءة.» (readouts at T = 400: `CaSO4` = 1.9 mol, `mCaO` = 106.4 g)
  4. «بدون عامل حفاز» — cat = 0. «من دون العوامل الحفازة لا تتم الأكسدة والاختزال بسرعة كافية فتخرج الغازات السامة لتكوِّن الضباب الدخاني والمطر الحمضي.»

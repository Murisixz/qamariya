# Unit 13 — 3D scene proposals (QScene)

Four interactive scenes for «الطاقة الشمسية واستغلالها». A `scene3d` placeholder block
(`origin: "added"`) is already in each lesson at the place given below. Labels, readouts and the
guided tour are in Arabic; accents use the unit colour `#7A4FA0`. The unit is descriptive (no
formulas beyond `v = λf`, `t = d/v` and simple series/parallel addition), so the scenes concentrate
on making invisible things visible: wavelengths, trapped heat, water circulation and electrons.

Common conventions

* Sun: an emissive yellow sphere `#FFD23F` (glow), rays as thin yellow arrows `#F6C443`.
* Heat (infrared): red-orange wavy arrows `#E0582B`; visible light: yellow `#F6C443`.
* Cold water `#3D7DD8` (blue), hot water `#D9412B` (red), electrons small cyan spheres `#38D4E8`.
* Temperatures in °م, times in دقيقة, voltages in فولت.

---

## 1. `scenes/u13-em-spectrum.json` — الطيف الشمسي والطول الموجي

* **Lesson / page:** u13l1, PDF page 99 (figure 3 on p.98 and figure 4 on p.99, نشاط (٣)).
* **What it shows:**
  * A horizontal travelling wave (`curve`, x from −6 to 6) drawn as a sine `y = A sin(2π(x − v t)/λ_s)`
    where the *display* wavelength `λ_s` is a log-mapping of the real wavelength (so 10⁵ m and
    10⁻¹³ m both fit on screen): `λ_s = 0.4 + 0.25*(log10(lambda) + 13)/18*10` (≈0.4 … 2.9 units).
  * Two small markers on consecutive crests with a double-headed `arrow` between them labelled
    «الطول الموجي» and two on consecutive troughs (قاع); labels «قمة»، «قاع»، «اتجاه الموجة» as in
    figure 3.
  * Under the wave, a long horizontal band (a row of 6 coloured `box` segments) for the regions of
    figure 4, left to right: أشعة الراديو (orange), أشعة تحت حمراء (red), الضوء المرئي (a thin rainbow
    of 7 boxes: أحمر … بنفسجي), أشعة فوق بنفسجية (blue-grey), أشعة إكس (dark green), أشعة جاما
    (purple), with tick labels 10⁵ … 1 … 10⁻¹³ «طول الموجة بالأمتار».
  * A pointer (cone) moves along the band to the current wavelength; the wave colour is the colour
    of the region (in the visible region the actual colour of that wavelength).
  * A small Sun on the left and Earth on the right; a «فوتون» pulse travels between them to show the
    radiation crossing empty space without a medium.
* **Rules:** frequency `f = 3e8 / lambda` (Hz); region thresholds (m): radio > 1e-3, infrared
  7e-7 … 1e-3, visible 4e-7 … 7e-7 (red > 6.2e-7, orange > 5.9e-7, yellow > 5.7e-7, green > 4.95e-7,
  blue > 4.5e-7, indigo > 4.25e-7, violet ≥ 4e-7), ultraviolet 1e-8 … 4e-7, X-rays 1e-11 … 1e-8,
  gamma < 1e-11. Wave speed always `3e8` m/s.
* **Controls:** slider `logl` «أس الطول الموجي» from −13 to 5, step 0.1, value −6.2 (lambda = 10^logl,
  shown as a readout); toggle «إظهار القمم والقيعان».
* **Readouts:** «الطول الموجي» (m, scientific), «التردد» (Hz, scientific), «المنطقة» (text via
  choice of visible labels), «السرعة» = ٣ × ١٠⁸ م/ث (constant).
* **Guided tour:**
  1. «الموجة»: logl = 0 — «هذه موجة؛ المسافة بين قمتين متتاليتين أو قاعين متتاليين هي الطول الموجي.»
  2. «من الراديو إلى جاما»: animate logl from 5 to −13 — «كلما قصر الطول الموجي زاد التردد.
     أطول الأشعة موجة أشعة الراديو، وأكبرها تردداً أشعة جاما.»
  3. «المنطقة المرئية» (from the book, figure 4): logl = −6.2, then −6.4 — «الضوء المرئي جزء صغير جداً
     من الطيف، بين الأشعة تحت الحمراء والأشعة فوق البنفسجية، طوله الموجي قريب من ١٠⁻⁶ م.»
  4. «ما الذي يدفئنا؟»: logl = −5 — «الأشعة تحت الحمراء لا نراها لكن نحس بها دفئاً (نشاط ٣:
     الزجاج الأحمر والترمومتر).»
  5. «بدون وسط»: highlight the photon between Sun and Earth — «تنتقل كل هذه الأشعة في الفراغ بسرعة
     ٣ × ١٠⁸ م/ث، فتصل من الشمس إلى الأرض في نحو ٥٠٠ ثانية.»

## 2. `scenes/u13-greenhouse.json` — كيف يحتجز البيت الزجاجي الحرارة؟

* **Lesson / page:** u13l2, PDF page 102 (نشاط (١) p.101 and نشاط (٢) with figure 2 and جدول (١) p.102).
* **What it shows:**
  * Left: a glass jar (`cylinder`, opacity 0.25, light-blue) with a lid (toggle) standing on a table in
    the sun, with thermometer 1 inside; right: thermometer 2 on the table next to it. Each
    thermometer is a thin glass `cylinder` with a red liquid column whose height is proportional to
    its temperature.
  * Yellow light arrows (short-wave) from the Sun pass through the glass and hit the dark floor of
    the jar; from the floor short red wavy arrows (infrared) rise and bounce back from the glass
    walls (they stay inside). If the lid is open, orange "warm-air" particles escape from the top.
  * A small greenhouse version (toggle «بيت زجاجي»): the jar is replaced by a glass house with plant
    boxes inside, same arrows.
  * A `plot` panel: temperature (°م) against time (0–10 دقيقة) for both thermometers, drawn live.
* **Model (simple Newton heating):** outside temperature `T0` (param). Inside:
  `Tin = T0 + dTmax*(1 - exp(-t/tau))` with `dTmax = k*S*(lid ? 1 : 0.35)` and `tau = 4` min;
  thermometer 2 in open air: `Tout = T0 + 0.15*k*S*(1 - exp(-t/tau))`. `S` is sunlight intensity
  0–1, `k = 25` °م. Time runs 0–10 minutes in 20 s of real time (`time.loop`).
* **Controls:** `T0` «حرارة الجو» 5–35 °م (20); `S` «شدة ضوء الشمس» 0–1 (1); toggle `lid`
  «غطاء المرطمان» (1); toggle «بيت زجاجي».
* **Readouts:** «الزمن» (دقيقة), «قراءة الترمومتر الأول (في المرطمان)» °م, «قراءة الترمومتر الثاني» °م,
  «الفرق» °م.
* **Guided tour:**
  1. «الضوء يدخل»: playing false, t = 0 — «الزجاج شفاف يسمح بمرور ضوء الشمس.»
  2. «التحويل الحراري»: highlight the jar floor — «تمتص الأجسام في الداخل الضوء فتتحول طاقته إلى حرارة.»
  3. «نشاط (٢) من الكتاب»: play 0→10 min, `T0` = 20 — «سجل القراءات عند الدقيقة صفر وبعد ٥ دقائق
     وبعد ١٠ دقائق كما في جدول (١): الترمومتر الأول يرتفع أكثر.»
  4. «افتح الغطاء»: lid = 0 — «يخرج الهواء الدافئ فيقل الفرق؛ الغطاء والزجاج يحتجزان الحرارة.»
  5. «البيت الزجاجي والسيارة»: toggle greenhouse — «هكذا تدفأ النباتات في الشتاء، ولهذا لا نترك
     الأطفال في سيارة مغلقة في الشمس.»

## 3. `scenes/u13-solar-house.json` — البيت الشمسي والمجمع الشمسي

* **Lesson / page:** u13l2, PDF page 103 (figures 3 and 4).
* **What it shows:** a cut-away house (two floors, front wall removed).
  * Mode «الحائط الحراري» (figure 3): a thick red-brick wall faces the Sun; light arrows hit it, the
    wall's colour warms from brick red to glowing orange-red (`mix` with `wallT`), and red wavy
    arrows «طاقة إشعاعية» go from the inner face into the room.
  * Mode «المجمع الشمسي» (figure 4): a tilted collector panel on the roof (dark glass box with a
    serpentine `tube`). A pipe loop (`tube`) carries water from the collector down to a purple
    storage tank in the lower floor and back; particles move along the pipes, coloured by temperature
    (blue cold → red hot). Pump 1 (small green sphere on the collector loop) and pump 2 (on the
    heating loop) spin when on. From the tank a second loop goes through a coil in front of a fan
    (`torus` blades rotating); warm-air particles rise into the rooms (curved arrows «هواء حار»).
  * Day/night: the Sun moves across the sky; at night it sets and the sky darkens.
* **Model:** `sun = day ? 1 : 0` (smooth over 2 s); collector gain `G = sun*S*p1`; tank temperature
  `Tt` relaxes towards `20 + 40*G` with time constant 6 s when gaining and loses slowly
  (time constant 40 s) at night; room temperature `Tr = Tout + 0.5*(Tt - 20)*p2`. Wall mode: wall
  temperature `wallT = Tout + 25*sun*S`, room `Tr = Tout + 0.5*(wallT - Tout)` with a fast decay at
  night (no storage).
* **Controls:** choice «طريقة التدفئة» (الحائط الحراري / المجمع الشمسي); toggle «نهار/ليل»;
  toggle «المضخة (١)»; toggle «المضخة (٢)»; slider `Tout` «حرارة الجو في الخارج» 0–20 °م (8);
  slider `S` «شدة الإشعاع الشمسي» 0–1 (1).
* **Readouts:** «حرارة الماء في الخزان» °م (collector mode), «حرارة الحائط» °م (wall mode),
  «حرارة الغرفة» °م.
* **Guided tour:**
  1. «الشكل (٣): الحائط الحراري» — the wall absorbs sunlight and radiates heat into the room.
  2. «الليل مع الحائط الحراري»: day = 0 — «تنخفض حرارة الغرفة بسرعة؛ لا يوجد مخزن للحرارة.»
  3. «الشكل (٤): المجمع الشمسي» — follow the cold water up, hot water down to the tank.
  4. «المضختان»: switch pump 1 off then pump 2 off — «المضخة (١) تحرك الماء بين المجمع والخزان،
     والمضخة (٢) توصل الماء الساخن إلى ملف التدفئة والمروحة.»
  5. «تدفئة ليلاً ونهاراً» (from the book's summary box p.104): day = 0 — «الخزان المائي يخزن الحرارة
     فيستمر الدفء ليلاً؛ لذلك يدفئ المجمع الشمسي المنازل ليلاً ونهاراً.»

## 4. `scenes/u13-photoelectric-solar-cell.json` — الخلية الكهروضوئية والخلية الشمسية

* **Lesson / page:** u13l3, PDF page 106 (figure 1 p.105, figure 2 p.106, the information box p.106).
* **What it shows:**
  * Mode «الخلية الكهروضوئية» (figure 1): a glass bulb (transparent `sphere`/`cylinder`) on a black
    base with pins; inside, a curved metal cathode (part of a `cylinder`, `arc` 150°) labelled
    «كاثود» and a thin vertical rod «أنود». A beam of coloured light (arrows) falls on the cathode.
    When the light frequency is above the threshold, cyan electron `particles` leave the cathode and
    fly to the anode; an external circuit (rods) with a battery and an ammeter needle shows the
    current; a street lamp icon turns off when light falls (application from the book).
  * Mode «الخلية الشمسية» (figure 2): a flat cell made of two thin slabs, «سليكون موجب» (top, light
    grey-blue) and «سليكون سالب» (bottom, darker), sunlight arrows on top, two terminals «طرفي
    توصيل» joined by wires to a lamp whose brightness follows the power. Electrons move round the
    circuit in one direction (تيار مستمر). A `repeat` shows `n` cells side by side, connected in
    series or parallel.
* **Rules:** photoelectric cell: threshold wavelength `lambda0 = 5.0e-7` m (blue and violet light,
  λ < 500 nm, emit electrons; green, yellow and red light do not); electron rate
  `rate = (lambda < lambda0) ? I*40 : 0` particles/s; current reading `i = (lambda < lambda0) ? I*1.0 : 0`
  (arbitrary µA). Solar cell: per-cell voltage `v1 = 0.5*(I > 0.02 ? 1 : 0)` V, per-cell current
  `i1 = 0.6*I*area` A. Series: `V = n*v1`, `Itot = i1`; parallel: `V = v1`, `Itot = n*i1`;
  lamp brightness ∝ `V*Itot`.
* **Controls:** choice «الخلية» (كهروضوئية / شمسية); slider `lambda_nm` «لون الضوء (الطول الموجي)»
  380–700 nm (450); slider `I` «شدة الضوء» 0–1 (0.8); for the solar cell: slider `n` «عدد الخلايا»
  1–24 step 1 (1), choice «طريقة التوصيل» (توالٍ / توازٍ), slider `area` «مساحة الخلية» 0.5–2 (1).
* **Readouts:** «التيار» (µA for the photocell, A for the solar cell), «فرق الجهد» فولت, «هل تنطلق
  الإلكترونات؟» (نعم/لا).
* **Guided tour:**
  1. «الخلية الكهروضوئية»: blue light — «يسقط الضوء على الكاثود فتنطلق الإلكترونات إلى الأنود ويمر تيار.»
  2. «الضوء الأحمر»: lambda_nm = 650 — «لا تنطلق الإلكترونات مهما زادت الشدة؛ تحتاج إلى أشعة معينة
     كالزرقاء أو البنفسجية (أثر التردد).»
  3. «أثر الشدة»: lambda_nm = 420, I from 0.2 to 1 — «زيادة شدة الضوء تزيد عدد الإلكترونات فيزداد التيار.»
  4. «الخلية الشمسية» (figure 2): one cell — «طبقتان من السليكون الموجب والسالب تعطيان فرق جهد نحو
     نصف فولت وتياراً مستمراً يضيء المصباح.»
  5. «لوح شمسي»: n = 24, series — «٢٤ خلية على التوالي × ٠٫٥ فولت تقريباً = ١٢ فولت؛ وعلى التوازي يزداد
     التيار. هكذا تُزوَّد القرى النائية والأقمار الصناعية بالكهرباء.»

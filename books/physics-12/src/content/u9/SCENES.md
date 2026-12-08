# Unit 9 — 3D scene proposals (QScene)

Six interactive scenes for «الفيزياء الكونية». A `scene3d` placeholder block
(`origin: "added"`) is already inserted in the lesson at the place given below. Labels and
readouts are in Arabic; UI accents use the unit colour `#28407A`. Astronomical sizes are
impossible to show to scale, so every scene uses a **display scale** (stated per scene)
while the readouts show the real numbers from the book: c = ٣٠٠,٠٠٠ كم/ث,
1 AU (الوحدة الفلكية) = ١٥٠ مليون كم, 1 ly (السنة الضوئية) = ٩,٤٦٠,٨٠٠,٠٠٠,٠٠٠ كم
(= c × 365 days, the value printed in the book).

Common environment for all six: `background: "#05070F"`, `grid: false`, `light: "night"`,
a star-field `particles` object (600 white dots, size 0.03, on a sphere of radius 80:
`position = [80*sin(a)*cos(b), 80*cos(a), 80*sin(a)*sin(b)]` with pseudo-random
`a = acos(1-2*fract(i*0.618))`, `b = 2*pi*fract(i*0.754877)`).

---

## 1. `scenes/u9-expanding-universe.json` — تمدد الكون والكون النابض

* **Lesson / page:** u9l2, PDF page 203 (الكون الممتد; also illustrates fig. 1 on p.202 and
  the three theories).
* **What it shows:** 40 galaxies (small flattened spiral discs: `disc` radius 0.25, colours
  cycling `#9FC3FF`, `#FFE08A`, `#C9A7FF`) placed at fixed **comoving** positions on a
  random 3D lattice inside a sphere of radius 10. One galaxy at the origin is highlighted
  in green and labelled «مجرتنا». Every galaxy is drawn at `a(t) * comovingPosition`, so
  the whole pattern swells uniformly. Thin cyan arrows from «مجرتنا» to 4 chosen
  galaxies show their recession velocities (length ∝ v). At t = 0 a white flash sphere
  (radius `0.3 + 2*exp(-4t)`, opacity `exp(-3t)`) recalls the Big Bang (fig. 1 panel 1).
* **Physics:**
  * scale factor, model «ممتد» (Big Bang, ever-expanding): `a(t) = 0.1 + k*t`;
  * model «نابض» (oscillating): `a(t) = 0.1 + A*sin(pi*t/T)^2` (expands, contracts to
    a minimum, a new «انفجار» flash at each minimum, expands again);
  * model «تجديد مستمر» (steady state): `a(t) = exp(k*t)` with the scene wrapping
    positions (`mod`) and spawning new galaxies (`visible` toggled per index) so the
    number per volume stays constant — shows «كلما تمددت نشأت مجرات أخرى بينها»;
  * recession speed of a galaxy at distance d: `v = H * d` with `H = (da/dt)/a`
    (Hubble: «تزداد هذه السرعة بزيادة المسافة»). The readout shows v of the 4 tracked
    galaxies scaled so the nearest is ٥٠ كم/ث and the farthest ١٠٠ كم/ث at the default
    rate (the book's range).
* **Sliders / controls:** `model` choice {الكون الممتد (الانفجار العظيم) = 0, الكون
  النابض = 1, التجديد المستمر = 2}; `k` معدل التمدد 0.05–0.5 (default 0.2); `T` دورة
  النبض 6–20 s (default 12, model 1 only).
* **Readouts:** «عامل التمدد» a(t) (2 d.p.); «سرعة تباعد المجرة ١/٢/٣/٤» in كم/ث;
  «النسبة ع/ف» (the same for all four galaxies → straight-line law); «عدد المجرات في
  حجم ثابت» (decreases for models 0/1, constant for model 2).
* **Guided tour:**
  1. «الانفجار العظيم» — model 0, time 0. Text: «بدأ الكون بانفجار كتلة على شكل كرة اجتمعت فيها المادة والطاقة، ثم امتلأ الكون إشعاعاً وتمدد.»
  2. «قانون هابل» — highlight the four arrows. Text: «كل المجرات تتباعد عن مجرتنا، والمجرة الأبعد تتباعد بسرعة أكبر: سرعة التباعد تتناسب طردياً مع المسافة.»
  3. «الكون النابض» — model 1. Text: «في نظرية الكون النابض يتمدد الكون ثم ينكمش وتندمج المجرات، ثم يبدأ انفجار آخر وتمدد جديد.»
  4. «التجديد المستمر» — model 2. Text: «تفترض هذه النظرية أن مجرات جديدة تنشأ بين المجرات المتباعدة فلا تتغير كثافة الكون، ولا يوجد دليل على ذلك حتى الآن.»

## 2. `scenes/u9-galaxies.json` — أشكال المجرات ومجرة درب التبانة

* **Lesson / page:** u9l3, PDF page 205 (Hubble's three classes, fig. 2 (أ، ب، جـ);
  the Milky Way, fig. 3 and p.206 text).
* **What it shows:** one galaxy built from `particles` (3000 points, `shape: "dot"`)
  whose shape depends on `type`:
  * إهليلجية: points in a flattened ellipsoid, `x = 6*r*sin(a)*cos(b)`,
    `y = 2.5*r*cos(a)`, `z = 4*r*sin(a)*sin(b)` with `r = fract(i*0.37)^0.5`;
    colour mix `#FFF2B0`→`#FFB060` (old, yellow-red stars).
  * حلزونية: a thin disc (thickness/diameter = 1/20 as in the book: diameter 10, thickness
    0.5) with a central bulge (300 points in a sphere r = 1.2) and two logarithmic
    spiral arms `θ = θ0 + 1/0.3*ln(r/0.5)`, `θ0 ∈ {0, π}`, with scatter 0.3; arm colour
    `#9FC3FF`, bulge `#FFE08A`. The whole disc rotates slowly about the y-axis
    (`rotation[1] = 0.05*t`).
  * غير منتظمة: 3 overlapping lumpy clouds of blue-white points (`#BFD8FF`), smaller
    (diameter 4), fewer points (800).
  For the spiral type only, a yellow sphere «الشمس/المجموعة الشمسية» sits at 2/3 of the
  disc radius (r = 3.33 display units) and orbits the centre once per `P` seconds; a thin
  ring shows its orbit; a label arrow «المجموعة الشمسية» as in fig. 3.
* **Physics / numbers (book):** Milky Way diameter ١٠٠,٠٠٠ ly, thickness ٥٠٠٠ ly; Sun at
  2/3 of the radius (≈ ٣٣,٣٣٣ ly); orbital speed ٢٥٠ كم/ث; period ٢٠٠ مليون سنة.
  Animated angle `φ = 2*pi*t/P`; displayed "elapsed galactic time" = `t/P*200` million
  years.
* **Sliders / controls:** `type` choice {إهليلجية, حلزونية (درب التبانة), غير منتظمة};
  `P` سرعة العرض: seconds per galactic year 5–60 (default 20); toggle «أظهر الأذرع
  بالألوان».
* **Readouts (spiral only):** «القطر» ١٠٠٬٠٠٠ سنة ضوئية; «السمك» ٥٠٠٠ سنة ضوئية;
  «بعد الشمس عن المركز» ≈ ٣٣٬٣٣٣ سنة ضوئية; «الزمن المجري المنقضي» (million years);
  «المسافة التي قطعتها الشمس» = 250 km/s × elapsed time (km, scientific notation).
* **Guided tour:**
  1. «المجرة الإهليلجية» — type 0. Text: «تقريباً ذات شكل كروي تميل إلى أن تكون كرة مستوية، ومعظمها ليست ضخمة.»
  2. «المجرة الحلزونية» — type 1, camera from above. Text: «تظهر على شكل طاولة مدورة، تدويمها كبير، وتتجمع نجومها في الانتفاخ الكروي وفي ذراعي المجرة.»
  3. «المجرة غير المنتظمة» — type 2. Text: «أصغر حجماً وأقل نجوماً، ومعظم نجومها جديدة تحت طور التكوين.»
  4. «أين نحن؟» — type 1, highlight the Sun, camera edge-on then tilted. Text: «تقع المجموعة الشمسية عند ثلثي المسافة من مركز درب التبانة، وتكمل الشمس دورة حول المركز كل ٢٠٠ مليون سنة بسرعة ٢٥٠ كم/ث.»

## 3. `scenes/u9-seasonal-constellations.json` — لماذا تختلف الكوكبات من فصل إلى آخر؟

* **Lesson / page:** u9l3, PDF page 206 (fig. 4).
* **What it shows:** the Sun (emissive yellow sphere r = 0.8) at the origin; the Earth
  (blue sphere r = 0.3) on a circular orbit of radius 6 in the x–z plane. The Earth's
  night half is a dark hemisphere shell facing away from the Sun; a translucent cone
  (`cone`, opacity 0.15, colour `#28407A`) from the Earth's night side points outward
  and shows the part of the sky seen at midnight. Far away (radius 30) four
  constellations are drawn as `line` stick figures with star `sphere`s (white, r 0.15),
  as in fig. 4: winter — الجبار (Orion) on the +x side; spring — on +z; summer — on −x;
  autumn — on −z (the figure in the book does not name the other three; labels can read
  «كوكبة الربيع» etc., with the tooltip `info` suggesting الأسد / الجاثي / الفرس الأعظم).
  The constellation inside the night cone glows (emissive), the one behind the Sun is
  faded (opacity 0.15: «لا تُرى لأنها في جهة النهار»). Season labels «الربيع، الصيف،
  الخريف، الشتاء» on the orbit as in the figure.
* **Physics:** Earth position `[6*cos(2*pi*d/365), 0, 6*sin(2*pi*d/365)]`, `d` = day of
  the year; the night direction is the unit vector from the Sun through the Earth; the
  visible constellation is the one whose direction makes the smallest angle with it
  (`visible`/`emissive` expressions with `cos` of the angle > 0.7).
* **Sliders:** `d` يوم السنة 0–365 (step 1, default 0 = الشتاء); toggle «تحريك تلقائي»
  (when on, `d = mod(t*15, 365)`).
* **Readouts:** «الفصل» (text chosen by `d`); «الكوكبة الظاهرة ليلاً»; «زاوية الأرض في
  مدارها» (degrees).
* **Guided tour:**
  1. «الشتاء» — d = 0. Text: «الجزء المظلم من الأرض يواجه كوكبة الجبار، فنراها ليلاً كصياد عملاق في الأفق.»
  2. «بعد ثلاثة أشهر» — d = 91. Text: «تغيّر موقع الأرض حول الشمس، فأصبح ليلها يواجه اتجاهاً آخر وتظهر كوكبة مختلفة.»
  3. «الكوكبة المختفية» — d = 182, highlight Orion (faded). Text: «في الصيف تكون كوكبة الجبار في جهة الشمس، فلا نراها لأنها في السماء نهاراً.»

## 4. `scenes/u9-star-colour.json` — لون النجم ودرجة حرارة سطحه

* **Lesson / page:** u9l4, PDF page 207 (fig. 5) and p.208 (brightness).
* **What it shows:** one star `sphere` at the origin with `emissive` colour computed from
  the surface temperature slider, plus a glow halo (larger transparent sphere, opacity
  0.25, same colour). Beside it, a vertical colour ladder like fig. 5: five small spheres
  أحمر ٣٢٥٠، برتقالي ٤٠٠٠، أصفر ٥٥٠٠ (label «الشمس»)، أبيض ٨٠٠٠، أزرق/أبيض ١١٠٠٠ (°م)
  with a moving marker at the current temperature. A `plot` panel shows a qualitative
  emission curve: `y = x^3/(exp(1.44e7/(x*Tk)) - 1)` scaled to its maximum, x = wavelength
  300–1000 nm, Tk = T+273, with a rainbow band under the visible part (400–700 nm) — the
  peak shifts left (towards blue) as T rises (shows «يعود لون النجم إلى الأطوال الموجية
  التي يبعثها»).
* **Physics / colour rule:** piecewise colour mix through the book's five points:
  `#D40045` (3250) → `#FF7A00` (4000) → `#F5F500` (5500) → `#FFFFF0` (8000) → `#DDF5FF`
  (11000), using nested `{mix:[…], t: clamp((T-T1)/(T2-T1),0,1)}`. Relative brightness
  (book: hotter → brighter; bigger → brighter) shown as `L = (R/R☉)^2 * (T/5500)^4`
  (introduce only as «أكثر لمعاناً»; the exponent is not taught — the readout shows L as
  a ratio relative to the Sun). Star display radius = `0.5*cbrt(R)` (compressed).
* **Sliders:** `T` درجة حرارة السطح 3000–12000 °م (step 50, default 5500); `R` نصف قطر
  النجم بالنسبة للشمس 0.5–100 (log-like step, default 1).
* **Readouts:** «اللون» (أحمر / برتقالي / أصفر / أبيض / أزرق-أبيض by range); «درجة
  الحرارة» °م; «اللمعان بالنسبة للشمس» (×, 2 significant digits).
* **Guided tour:**
  1. «نجم أحمر» — T = 3250, R = 1. Text: «عندما تكون درجة حرارة سطح النجم ٣٢٥٠°م يظهر بلون أحمر، لأنه يشع ضوءاً أحمر أكثر من بقية الألوان.»
  2. «مثل الشمس» — T = 5500. Text: «عند ٥٥٠٠°م يكون لون النجم أصفر تماماً كالشمس.»
  3. «أسخن وألمع» — T = 11000. Text: «النجم الذي درجة حرارة سطحه كبيرة يكون أكثر لمعاناً، ويميل لونه إلى الأبيض المزرق.»
  4. «الحجم أيضاً» — T = 3250, R = 100. Text: «النجم كبير الحجم يكون أكثر لمعاناً من النجم الأصغر حتى لو كان أبرد — مثل العملاق الأحمر.»

## 5. `scenes/u9-star-life-cycle.json` — دورة حياة النجم

* **Lesson / page:** u9l4, PDF page 208 (also p.207 formation and p.209 supernova /
  black hole).
* **What it shows:** a timeline animation in stages, one object morphing at the origin;
  a stage label (`text`) above it and a progress bar (`box` scaled along x) below.
  1. «سحابة غاز وغبار» — 1500 grey-blue `particles` in a large lumpy cloud contracting
     towards the centre (`position *= 1 - 0.9*u`, u = stage progress).
  2. «بلازما — مولد النجم» — the cloud collapses into a glowing sphere whose colour mixes
     red → white as it heats («التأين الكامل… الإبيضاض»); a short flash marks «بدء
     الاندماج النووي».
  3. «نجم مشع» — yellow sphere (or blue-white for a massive star) with a slowly pulsing
     halo; small inset text «٤ ذرات هيدروجين ← ذرة هليوم + طاقة».
  4a. (mass ≤ 2 suns) «عملاق أحمر» — the sphere swells ×5 (display; «مئات المرات» in
      the readout) and turns red; inset «٣ ذرات هليوم ← ذرة كربون».
  5a. «قزم أبيض» — the outer layers drift away as a faint shell (planetary-nebula ring,
      `ring`, opacity fading), the core shrinks to a tiny white sphere that slowly dims
      to grey («يبرد ويصبح غير مرئي»).
  4b. (mass > 2 suns) «نجم ساطع (سوبرنوفا)» — the star pulses (expands/contracts 3 times),
      then explodes: a bright flash sphere and 800 outward-flying particles (speed ∝
      stage time).
  5b. «ثقب أسود» — a black sphere with an orange accretion `torus` and a dark halo; a few
      particles spiral in and disappear («لا يستطيع حتى الضوء النفاذ منه»).
* **Physics / numbers (book):** lifetime on the main sequence: mass = 1 sun → ١٥–٢٠
  مليار سنة; mass 10–20 suns → «ملايين السنين» (readout uses a simple
  `life ≈ 17.5e9 * M^-2.5` years, labelled «تقريبي»); the Sun becomes a red giant after
  ٨ مليارات سنة; black hole: «حجم نحو ٥ كم³ وكتلة أربع مرات كتلة الشمس». Stage times:
  `u` runs 0→1 in each stage of 4 s; `time.loop = 20`.
* **Sliders:** `M` كتلة النجم بالنسبة للشمس 0.5–20 (default 1); `speed` سرعة العرض 0.5–3.
* **Readouts:** «المرحلة» (name); «كتلة النجم» (× الشمس); «مدة الإشعاع التقريبية» (years);
  «الوقود الذي يحترق الآن» (هيدروجين → هليوم / هليوم → كربون / لا شيء).
* **Guided tour:**
  1. «مولد النجم» — M = 1, stage 1–2. Text: «تتكثف سحابة الغاز والغبار بقوى الجذب، وترتفع حرارتها حتى التأين الكامل فتصبح بلازما ويبدأ الاندماج النووي.»
  2. «العملاق الأحمر» — M = 1, stage 4a. Text: «عندما ينفد الهيدروجين ينكمش باطن النجم ويندمج الهليوم منتجاً الكربون، فتتمدد الطبقات الخارجية مئات المرات.»
  3. «القزم الأبيض» — M = 1, stage 5a. Text: «يستهلك النجم وقوده فيتحول إلى قزم أبيض أصغر من الأرض يبرد حتى يصبح غير مرئي.»
  4. «السوبرنوفا والثقب الأسود» — M = 15. Text: «النجوم الكبيرة تحرق وقودها في ملايين السنين فقط، وقد تنفجر انفجاراً ضخماً (النجم الساطع)، وإذا تقلص النجم بشدة أصبح ثقباً أسود.»

## 6. `scenes/u9-parallax.json` — اختلاف المناظر (Parallax)

* **Lesson / page:** u9l5, PDF page 211 (fig. 6 on p.210).
* **What it shows:** top view as in fig. 6: the Sun (yellow, r 0.6) at the origin; the
  Earth's orbit (`ring`, radius 3 = 1 AU display) with the Earth (blue sphere) moving
  around it; two ghost Earths mark positions A (now) and B (six months later), joined by
  a dashed line labelled «٣٠٠ مليون كم = ٢ وحدة فلكية»; a double arrow Sun–Earth
  labelled «الوحدة الفلكية». A nearby star (orange sphere «أقرب نجم») on the +y axis at
  display distance `D_disp = 3 + 4*log10(1 + d/0.5)` (d in ly) and a backdrop of 60
  distant stars on a plane at y = 40. Red dashed sight lines from A and B through the
  star to the backdrop show the two apparent positions; a small inset "view from Earth"
  panel (`plot` with fixed axes) shows the star jumping between two positions against the
  fixed background as the Earth moves (`marker x = p * sin(2*pi*t/T)`).
* **Physics:** parallax angle p (seconds of arc) = 1 AU / d: `p = 206265 * 1.5e8 /
  (d * 9.4608e12)`; light-travel time from the star = d years; light from the Sun
  takes `1.5e8/3e5 = 500 s ≈ 8.3 min`.
* **Sliders:** `d` بُعد النجم 1–1000 ly (default 4.2 = الظمآن); `T` مدة سنة العرض
  6–30 s (default 12).
* **Readouts:** «البعد بالكيلومترات» = `d*9.4608e12` كم; «البعد بالوحدات الفلكية» =
  `d*63072`; «زاوية اختلاف المناظر» (″, 3 significant digits); «الضوء الذي نراه غادر
  النجم قبل» = d سنة.
* **Guided tour:**
  1. «الرصد الأول» — time 0 (Earth at A). Text: «نرصد النجم القريب من مكان ما على الأرض ونسجل موقعه بالنسبة للنجوم البعيدة.»
  2. «بعد ستة أشهر» — time T/2 (Earth at B). Text: «انتقلت الأرض إلى الجهة المقابلة من مدارها، على بعد ٣٠٠ مليون كم من موضعها الأول، فيبدو النجم القريب قد انزاح.»
  3. «الأقرب ينزاح أكثر» — d = 4.2 then 400. Text: «كلما بعُد النجم صغر انزياحه؛ لذلك تُستخدم هذه الطريقة لأقرب النجوم. النجم القطبي على بعد ٤٠٠ سنة ضوئية.»

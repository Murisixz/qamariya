# Unit 1 — 3D scene proposals (QScene)

Six interactive scenes for «كمية التحرك والمقذوفات». A `scene3d` placeholder block
(`origin: "added"`) is already inserted in the lesson at the place given below. All
numbers use SI units inside the scene; labels and readouts are in Arabic. Colours follow
the unit colour `#2B5BA8` for UI accents. Symbols match the book: ك mass, ع velocity,
ع' velocity after collision, هـ angle, ء gravitational acceleration, نق radius,
ج gravitational constant, I moment of inertia, ω angular velocity.

---

## 1. `scenes/u1-collision-2d.json` — التصادم في بُعدين

* **Lesson / page:** u1l2, PDF page 13 (fig. 2; reused by examples (١) p.14 and (٢) p.15).
* **What it shows:** a dark table plane (`#16233A`, grid on). The x-axis (محور السينات)
  is a dashed white line, the y-axis (محور الصادات) a dashed grey line through the
  collision point at the origin. Ball 1 (red `#E05A5A`, radius `0.25*cbrt(m1/0.1)`)
  starts at x = −4 and rolls along +x toward ball 2 (blue `#4A90D9`, same size rule with
  m2) resting at the origin. At t = tc the balls touch; afterwards ball 1 leaves at angle
  +هـ١ above the x-axis and ball 2 at −هـ٢ below it. Trails on both balls. Yellow
  velocity arrows on each ball; after the collision thin dashed arrows show the
  components (ع' جتا هـ along x, ع' جا هـ along y). Small arcs mark هـ١ and هـ٢.
* **Physics (given m1, m2, u1, θ1, θ2; ball 2 initially at rest):**
  * x: `m1*u1 = m1*v1*cos(θ1) + m2*v2*cos(θ2)`; y: `0 = m1*v1*sin(θ1) − m2*v2*sin(θ2)`
  * solved: `v1 = u1*sin(θ2)/sin(θ1+θ2)`, `v2 = m1*u1*sin(θ1)/(m2*sin(θ1+θ2))`
  * motion: `tc = 4/u1`; before: ball1 x = −4 + u1*t; after (τ = t − tc):
    ball1 = (v1*cos θ1*τ, 0, −v1*sin θ1*τ) in table coordinates, ball2 = (v2*cos θ2*τ, 0, +v2*sin θ2*τ)
    (y-up world; the table is the x–z plane). `time.loop = tc + 3`.
* **Sliders:** `m1` ك١ 0.05–2 kg (step 0.05, default 0.1); `m2` ك٢ 0.05–2 kg (default 0.1);
  `u1` ع١ 0.5–5 m/s (step 0.1, default 1); `th1` هـ١ 10–80° (default 30); `th2` هـ٢ 10–80° (default 60).
* **Readouts:** ع'١ (m/s, 2 d.p.), ع'٢ (m/s), Σكت_س before = m1*u1, Σكت_س after =
  m1*v1*cos θ1 + m2*v2*cos θ2, Σكت_ص after = m1*v1*sin θ1 − m2*v2*sin θ2 (always 0),
  ط.ح before = ½m1u1², ط.ح after = ½m1v1² + ½m2v2², ratio after/before (shown as % — 100 % means مرن).
* **Guided tour:**
  1. «المثال (١)» — params m1 = m2 = 0.1, u1 = 1, هـ١ = 30, هـ٢ = 60. Text: «كرتان متساويتان في الكتلة، والثانية ساكنة. بعد التصادم تتحركان في مسارين متعامدين: ع'١ ≈ ٠,٨٧ م/ث و ع'٢ = ٠,٥ م/ث.»
  2. «كمية التحرك على المحورين» — highlight the component arrows. Text: «لاحظ أن مجموع مركبات كمية التحرك على محور السينات بعد التصادم يساوي كمية التحرك قبله، وأن مجموعها على محور الصادات صفر.»
  3. «مرن أم غير مرن؟» — set هـ٢ = 40. Text: «غيّر زاوية الكرة الثانية: تبقى كمية التحرك محفوظة دائماً، لكن الطاقة الحركية بعد التصادم لم تعد تساوي ما قبله، فالتصادم غير مرن.»
  4. «كتلتان مختلفتان» — m2 = 0.3, هـ١ = 45, هـ٢ = 30. Text: «جرّب كتلاً مختلفة واقرأ سرعتي الكرتين بعد التصادم.»

## 2. `scenes/u1-rocket-thrust.json` — دفع الصاروخ

* **Lesson / page:** u1l3, PDF page 18 (figs. 4 and 6, example (٣)).
* **What it shows:** black space background with a star field (`particles`, 400 white
  dots on a large sphere). A rocket made of a white cylinder body (height 3), a red cone
  nose and three red fins, pointing up, moving slowly upward (camera follows). Exhaust:
  orange→red `particles` (200) streaming downward from the nozzle; their speed on screen
  is proportional to the exhaust speed slider and their density to the mass-flow slider.
  A green arrow «ق محرك» points up from the rocket; an orange arrow «كمية تحرك الغازات»
  points down from the nozzle; both have the same length (scaled), showing
  Δكت للصاروخ = −Δكت للغازات. Optional toggle shows the three stages (fig. 6): at
  t = 4 s and t = 8 s the lower cylinder segments detach and fall away.
* **Physics:** `F = mu * u` (ق محرك × Δز = −Δكت للغازات with Δز = 1 s); Δp of rocket per
  second = F·1 s; acceleration shown `a = F/M` (gravity ignored, as in the book); rocket
  height `y = 0.5 * a_vis * t^2` with a visual scale factor `a_vis = a/a_max * 0.4`.
* **Sliders:** `mu` معدل قذف الغازات 100–2000 kg/s (step 50, default 1300); `u` سرعة الغازات
  بالنسبة للصاروخ 1000–60000 m/s (step 1000, default 50000); `M` كتلة الصاروخ
  1×10⁴–1×10⁶ kg (default 1×10⁴); toggle `stages` المراحل (default 0).
* **Readouts:** ق محرك = mu*u (N, scientific), Δكت للصاروخ في الثانية (kg·m/s),
  Δكت للغازات في الثانية = −mu*u, التسارع a = F/M (m/s²).
* **Guided tour:**
  1. «المثال (٣)» — mu = 1300, u = 50000. Text: «يقذف الصاروخ ١٣٠٠ كجم من الغازات كل ثانية بسرعة ٥ × ١٠⁴ م/ث، فتكون قوة الدفع ٦٥ × ١٠⁶ نيوتن.»
  2. «فعل ورد فعل» — highlight both arrows. Text: «كمية التحرك التي تكتسبها الغازات إلى الأسفل تساوي كمية التحرك التي يكتسبها الصاروخ إلى الأعلى.»
  3. «ضاعف معدل القذف» — mu = 2000, u = 25000. Text: «قوة الدفع تعتمد على حاصل ضرب كتلة الغازات المقذوفة في الثانية في سرعتها.»
  4. «المراحل» — stages = 1. Text: «تشتعل كل مرحلة لدقائق ثم تنفصل لتبدأ المرحلة التي تليها.»

## 3. `scenes/u1-escape-velocity.json` — سرعة الإفلات

* **Lesson / page:** u1l4, PDF page 20 (derivation and example (٤), table (١)).
* **What it shows:** a planet sphere of display radius 2 at the origin (colour by choice:
  Earth `#2E6FD0` with green, Moon `#B0B0B0`, Mars `#C1440E`, Jupiter `#D8A26B`). A small
  white probe with a yellow velocity arrow is launched vertically (radially) from the
  north pole; a trail shows its path. A faint dashed ring marks the maximum height when
  the probe is bound. A `plot` panel beside the planet shows v(r) for the current launch.
* **Physics:** escape speed `ve = sqrt(2*g*R)` (from ½ك ع² = ك ء نق). With GM = g·R²,
  the radial speed is `v(r) = sqrt(v0^2 − 2*g*R*(1 − R/r))`; if `v0 < ve` the maximum
  distance is `rmax = R/(1 − v0^2/(2*g*R))` and the probe goes up and comes back
  (animate `r = R + (rmax − R)*wave(t/T)` with T = 6 s, a visual approximation);
  if `v0 ≥ ve` it moves out indefinitely (`r = R + k*t`, label «أفلت»).
* **Sliders:** `planet` choice: الأرض (g 9.8, R 6.4×10⁶ m), القمر (1.6, 1.74×10⁶),
  المريخ (3.7, 3.4×10⁶), المشتري (24.8, 7.15×10⁷); `v0` سرعة الإطلاق 0–70 km/s (step 0.1, default 8).
* **Readouts:** سرعة الإفلات ve (km/s, 1 d.p.), سرعة الإطلاق v0, طاقة الحركة لكل كجم = ½v0²
  (MJ/kg), الطاقة اللازمة لكل كجم = g·R (MJ/kg, 62.72 for Earth), أقصى بُعد rmax/R or «يفلت».
* **Guided tour:**
  1. «٨ كم/ث لا تكفي» — Earth, v0 = 8. Text: «سرعة ٨ كم/ث تكفي لوضع جسم في مدار، لكنها لا تكفي للإفلات إذا أُطلق رأسياً: يرتفع ثم يعود.»
  2. «سرعة الإفلات» — v0 = 11.2. Text: «عند ١١,٢ كم/ث تساوي طاقة الحركة طاقة الوضع (٦٢,٧٢ مليون جول لكل كيلوجرام) فيفلت الجسم.»
  3. «القمر والمشتري» — planet = Moon, v0 = 2.4. Text: «سرعة الإفلات تعتمد على عجلة الجاذبية ونصف القطر فقط: من القمر ٢,٤ كم/ث ومن المشتري نحو ٦٠ كم/ث.»

## 4. `scenes/u1-satellite-orbit.json` — من قذف الحجر إلى المدار

* **Lesson / page:** u1l5, PDF page 22 (figs. 7, 8, 9; activity (٢) and example (٥)).
* **What it shows:** Earth as a blue/green sphere of display radius 6.4 (1 unit = 1000 km)
  with a thin atmosphere shell; a tall tower at the top (height scaled from the altitude
  slider). From the tower top a small grey satellite is thrown horizontally. Its path is
  drawn as a `curve`; previous throws stay visible as faint dashed curves landing at
  points labelled أ، ب، ج (as in fig. 7). For the orbital speed the curve closes into a
  circle. On the satellite: a yellow arrow «ع» (velocity, tangent) and a red arrow
  «ق ج» (gravity, toward the centre) with a right-angle marker showing they are
  perpendicular (fig. 9).
* **Physics:** `GM = 6.67e-11*6e24`, `r0 = (6400e3 + h)`; circular speed
  `v_orb = sqrt(GM/r0)` (book: ع = √(ج ك_أرض / نق_م)); for a launch speed v:
  `p = (r0*v)^2/GM`, `e = p/r0 − 1`, path `r(φ) = p/(1 + e*cos φ)` for φ from 0 until
  r(φ) < 6400 km (impact); satellite moves along it with `φ` advanced in time (visual).
  Period on a circular orbit `T = 2π r0 / v_orb`.
* **Sliders:** `v` سرعة القذف الأفقية 1–9 km/s (step 0.05, default 4); `h` الارتفاع عن سطح
  الأرض 150–2000 km (step 50, default 200).
* **Readouts:** السرعة المدارية اللازمة v_orb (km/s, 2 d.p.), زمن الدورة T (min),
  الحالة: «يسقط على الأرض» / «مدار دائري» (|v − v_orb| < 0.05) / «مدار إهليلجي».
* **Guided tour:**
  1. «قذف الحجر» — v = 2. Text: «كلما زادت سرعة القذف الأفقية سقط الجسم أبعد، تماماً كالحجر في النشاط (٢).»
  2. «أبعد فأبعد» — v = 6. Text: «الأرض كروية، فإذا زادت السرعة بما يكفي ينحني سطح الأرض تحت الجسم بقدر ما يسقط.»
  3. «المدار» — h = 200, v = 7.79. Text: «عند ٧,٧٩ كم/ث تقريباً (المثال (٥)) يدور الجسم في مدار دائري، ويكمل الدورة في نحو ٨٩ دقيقة.»
  4. «الجاذبية عمودية على السرعة» — highlight the two arrows. Text: «قوة الجاذبية عمودية دائماً على اتجاه السرعة، فلا تغير مقدارها بل اتجاهها فقط.»

## 5. `scenes/u1-angular-momentum.json` — حفظ كمية التحرك الزاوي

* **Lesson / page:** u1l6, PDF page 25 (fig. 10 and the conservation law on p. 24).
* **What it shows:** a horizontal grey rod (length 2.4) spinning about a vertical axle on
  a white stand; two orange spheres (the masses) slide along the rod at distance نق from
  the axle. A green arrow along the axle shows ω (length ∝ ω); a purple arrow next to it
  shows L = Iω (constant length). Beside it a spinning bicycle wheel (torus + spokes)
  tilted 20°, whose axle keeps its direction (fig. 10, Earth's axis).
* **Physics:** `I = I0 + 2*m*r^2` (I0 = 0.2 kg·m² for rod and axle); the angular momentum is
  fixed by the initial state `L = (I0 + 2*m*1.0^2)*w0`; `ω = L/I`; rotation angle `ω*t`;
  rotational kinetic energy `½ I ω²` (it changes, unlike L).
* **Sliders:** `m` كتلة كل جسم 0.5–3 kg (default 1); `r` بُعد الكتلتين عن المحور 0.1–1.0 m
  (step 0.05, default 1.0); `w0` السرعة الزاوية الابتدائية (عند نق = ١ م) 1–6 rad/s (default 2).
* **Readouts:** I (kg·m²), ω (rad/s), L = Iω (kg·m²/s — stays constant), ط.ح الدورانية ½Iω² (J).
* **Guided tour:**
  1. «الكتلتان بعيدتان» — r = 1. Text: «تركز الكتلة بعيداً عن محور الدوران يزيد عزم القصور الذاتي، فيدور الجسم ببطء.»
  2. «اسحب الكتلتين للداخل» — r = 0.3. Text: «قلّ عزم القصور الذاتي فزادت السرعة الزاوية، بينما بقي حاصل الضرب I ω ثابتاً.»
  3. «لا عزم خارجي» — highlight the purple arrow. Text: «تظل كمية التحرك الزاوي ثابتة ما لم تؤثر عزوم دوران خارجية.»
  4. «الإطار الدوار» — highlight the wheel. Text: «الإطار الدوار يقاوم تغيير اتجاه محوره، كما يظل محور دوران الأرض ثابتاً بالنسبة للكون المحيط.»

## 6. `scenes/u1-projectile.json` — حركة المقذوف

* **Lesson / page:** u1l7, PDF page 27 (figs. 11 and 12, equations p. 26, example (٦) pp. 27–28).
* **What it shows:** a green ground plane with the x-axis (س) and y-axis (ص) drawn from
  the launch point م. An orange ball follows the parabola, leaving a trail. Arrows on the
  ball: red ع_ح (resultant velocity), blue ع_س (horizontal, constant length), green ع_ص
  (vertical, shrinking to zero at the top then pointing down). Dashed magenta lines mark
  the maximum height (ف_ص) and the range (ف_س, «المدى الأفقي»); a marker at the target
  point «نقطة الهدف». An optional `plot` panel shows ع_ص against time.
* **Physics:** `vx = v0*cos(th)`, `vy0 = v0*sin(th)`, `x = vx*t`, `y = vy0*t − ½*g*t^2`,
  `vy = vy0 − g*t`; `t_top = vy0/g`, `T = 2*vy0/g`, `H = vy0^2/(2g)`, `R = vx*T`,
  `|v| = sqrt(vx^2 + vy^2)`, direction `atan(vy/vx)`. `time.loop = T + 1`.
* **Sliders:** `v0` السرعة الابتدائية 5–30 m/s (step 0.5, default 12); `th` زاوية القذف
  10–80° (step 1, default 30); `g` choice: ٩,٨ / ١٠ m/s² (default 10).
* **Readouts:** أقصى ارتفاع H (m, 2 d.p.), زمن الوصول للذروة t_top (s), زمن التحليق T (s),
  المدى الأفقي R (m), ع_س, ع_ص and ع_ح at the current time (m/s).
* **Guided tour:**
  1. «المثال (٦)» — v0 = 12, th = 30, g = 10. Text: «أقصى ارتفاع ١,٨ م، يبلغه بعد ٠,٦ ث، ويعود إلى مستوى القذف بعد ١,٢ ث، والمدى الأفقي نحو ١٢,٥ م.»
  2. «بعد ثانية واحدة» — time = 1. Text: «ع_س = ٦√٣ م/ث ثابتة، و ع_ص = −٤ م/ث، فالسرعة المحصلة ≈ ١١,١٤ م/ث.»
  3. «المركبة الأفقية ثابتة» — highlight the blue arrow. Text: «لا توجد قوة أفقية (جـ_س = صفر) فتبقى ع_س ثابتة، بينما تتغير ع_ص بفعل الجاذبية وتنعدم عند الذروة.»
  4. «زاويتان متتامتان» — th = 60. Text: «قارن المدى عند ٣٠° و ٦٠°: المدى نفسه، لكن أقصى الارتفاع وزمن التحليق مختلفان.»

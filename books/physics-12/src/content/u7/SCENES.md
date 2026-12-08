# Unit 7 — 3D scene proposals (QScene)

Six interactive scenes for «الفيزياء النووية». A `scene3d` placeholder block
(`origin: "added"`) is already inserted in the lesson at the place given below. Numbers
inside the scenes are SI unless stated; labels and readouts are Arabic. UI accent colour:
the unit colour `#A33F6B`. Colour code used in every scene: proton `#E05A5A` (red),
neutron `#9AA8B8` (blue-grey), electron / β⁻ `#3BB2E8` (cyan), α `#F0A030` (orange),
γ `#D040C0` (magenta), released energy `#FFE066` (yellow). Book constants: 1 و.ك.ذ =
1.66×10⁻²⁷ kg, m_p = 1.0078 u, m_n = 1.0087 u, ع_ض = 3×10⁸ m/s.

Packing rule used for nuclei (scenes 1, 5, 6): nucleon i (0 … A−1) sits at
`h = 1 − 2*fract(i*0.618034)`, `rr = 0.42*cbrt(i + 1)`,
`pos = [rr*sqrt(1−h^2)*cos(i*2.39996), rr*h, rr*sqrt(1−h^2)*sin(i*2.39996)]`
(golden-angle spiral; sphere radius 0.3) plus a small jiggle `0.03*sin(3*t + i)` on each axis.
Nucleon i is a proton when `floor((i+1)*Z/A) > floor(i*Z/A)` (spreads the protons evenly),
otherwise a neutron.

---

## 1. `scenes/u7-nucleus-builder.json` — بناء النواة ونظائر الكربون

* **Lesson / page:** u7l1, PDF page 177 (after the carbon isotopes ¹¹C … ¹⁴C; text of p.176).
* **What it shows:** dark background `#14101A`, no grid. A nucleus at the origin built from
  `repeat` count 20 (template sphere, `visible: i < Z + N`, colour proton/neutron by the rule
  above). Optional electron shell: toggle `el` shows Z small cyan spheres orbiting on two tilted
  dashed rings (radius 3 and 4.2; first 2 electrons on the inner ring), angular speed 1 rad/s.
  A floating `text` above the nucleus shows the element name; eight `text` objects with
  `visible: Z == k` (k = 1…8: هيدروجين، هيليوم، ليثيوم، بريليوم، بورون، كربون، نيتروجين، أكسجين).
  A second text shows «نظير مستقر» when (Z,N) ∈ {(1,0),(1,1),(2,1),(2,2),(3,3),(3,4),(4,5),(5,5),(5,6),(6,6),(6,7),(7,7),(7,8),(8,8),(8,9),(8,10)}
  else «نظير مشع / غير موجود» (expression with `||` / `&&`).
* **Physics:** A = Z + N; نيوكلونات = A; ‎N − Z (neutron excess, cf. the radium example p.177).
* **Sliders:** `Z` العدد الذري (عدد البروتونات) 1–8, step 1, default 6; `N` عدد النيوترونات
  0–10, step 1, default 6; toggle `el` إظهار الإلكترونات (default 0).
* **Readouts:** العدد الذري Z; عدد النيوترونات N; العدد الكتلي A = Z + N; الفرق N − Z.
* **Guided tour:**
  1. «نواة الكربون-١٢» — Z = 6, N = 6. Text: «تتركب النواة من بروتونات موجبة ونيوترونات متعادلة، وتسمى جميعها نيوكلونات. عددها هنا ١٢ وهو العدد الكتلي.»
  2. «النظائر» — Z = 6, N = 8. Text: «زدنا النيوترونات فقط: ما زال العنصر كربوناً لأن عدد البروتونات ٦، لكن العدد الكتلي أصبح ١٤. هذه نظائر الكربون ¹¹C و ¹²C و ¹³C و ¹⁴C.»
  3. «جسيم ألفا» — Z = 2, N = 2. Text: «نواة الهليوم: بروتونان ونيوترونان، عددها الذري ٢ وعددها الكتلي ٤، وهي جسيم ألفا.»
  4. «تجربة شادويك» — Z = 4, N = 5. Text: «قذف شادويك نواة البريليوم-٩ بجسيم ألفا فنتجت نواة كربون-١٢ وانطلق جسيم متعادل عدده الكتلي ١: النيوترون.»

## 2. `scenes/u7-radiation-deflection.json` — انحراف ألفا وبيتا وجاما

* **Lesson / page:** u7l2, PDF page 180 (fig. 1 and table 1; properties on pp.178–179).
* **What it shows:** a lead box (dark grey `#4A4A50` box 1.2×1.4×1.2 with a slot on top) at
  the origin; inside, a glowing radium sample (sphere r 0.15, emissive `#C0FF80`, label «عينة Ra»).
  Above it, a horseshoe magnet: two pole boxes (red `#D04040` N at z = +1.6, grey `#9090A0`
  S at z = −1.6, each 3×5×0.4, y from 1 to 6) joined behind by a grey torus half-arc. Field lines:
  `repeat` of thin dashed lines along z between the poles (direction arrow tips show the
  field). Three particle streams leave the slot upward (+y):
  * α: 30 orange spheres (r 0.09), bending to −x on a circle of display radius `Ra`;
  * β: 40 cyan dots (r 0.05), bending to +x on display radius `Rb`;
  * γ: 30 magenta short dashes going straight up (no bending).
  Each particle k of a stream has path parameter `s = fract(0.35*t + k/count)`, height
  `y = 1 + 6*s`, and lateral offset `x = sgn*(R − sqrt(max(0, R^2 − (y−1)^2)))` (sgn = −1 for α,
  +1 for β; when (y−1) > R the particle is hidden). A shield plane (`plane`, axis y, size 3×3)
  at y = 2.5: paper (white, opacity 0.6), aluminium (silver, 0.8), lead (dark grey, 1).
  Particles above the shield are hidden if stopped: α stopped by every shield, β stopped by
  aluminium and lead, γ passes paper and aluminium and only 1 in 5 γ dashes passes lead.
* **Physics:** radius of a charged particle in a magnetic field r = m v / (q B) = (Bρ)/B. Real
  magnetic rigidities (shown in readouts): α of 5 MeV: Bρ = 0.322 T·m; β of 1 MeV: Bρ = 0.0047 T·m.
  Display radii are compressed so both fit on screen: `Ra = 40/(B*fd + 0.001)`,
  `Rb = 3/(B*fd + 0.001)` (α bends much less than β, opposite directions), `fd` = field direction ±1
  (if fd = −1, swap the bending sides).
* **Sliders:** `B` شدة المجال المغناطيسي 0–1 T (step 0.05, default 0.5); `fd` choice اتجاه
  المجال (+1 / −1); `shield` choice الحاجز: لا يوجد / ورقة / ألومنيوم / رصاص (0–3, default 0);
  toggles `sa`, `sb`, `sg` لإظهار ألفا / بيتا / جاما (default 1).
* **Readouts:** نصف قطر مسار ألفا الحقيقي = 0.322/B (m, 2 d.p.); نصف قطر مسار بيتا = 0.0047/B
  (m, 4 d.p.); انحراف جاما = 0.
* **Guided tour:**
  1. «بدون مجال» — B = 0. Text: «تخرج الجسيمات والأشعة من نافذة صندوق الرصاص في خط مستقيم.»
  2. «في المجال المغناطيسي» — B = 0.5. Text: «تنحرف أشعة ألفا الموجبة عكس انحراف أشعة بيتا السالبة وبزاوية أقل، ولا تنحرف أشعة جاما لأنها موجات كهرومغناطيسية متعادلة.»
  3. «قدرة الاختراق» — B = 0, shield = 1 then 2. Text: «تحجز الورقة جسيمات ألفا، ويحجز الألومنيوم جسيمات بيتا، أما أشعة جاما فقدرتها على الاختراق هائلة.»
  4. «الرصاص» — shield = 3. Text: «حتى الرصاص لا يوقف أشعة جاما كلها بل يضعفها؛ لذلك هي أخطر مكونات النشاط الإشعاعي.»

## 3. `scenes/u7-half-life.json` — عمر النصف

* **Lesson / page:** u7l3, PDF page 181 (definition of half-life).
* **What it shows:** a 20 × 20 grid (`repeat` i 0–19 nested j 0–19) of small spheres
  (r 0.18, spacing 0.5) in the x–z plane = 400 radioactive nuclei. Nucleus n = 20*i + j has a
  pseudo-random decay time `tau = −T/ln(2) * ln(max(1e-6, fract(sin(n*12.9898)*43758.5453)))`.
  Colour `{ "mix": ["#3CB371", "#55505A"], "t": "step(tau, t)" }` (green parent → grey
  daughter), `emissive` flash for 0.2 s after decay (`t > tau && t < tau + 0.2`), and a tiny
  orange α sphere that flies up from the nucleus for 0.6 s after decay. Beside the grid a
  `plot` panel (size 6×4): x from 0 to 5T, y 0–1, function `0.5^(x/T)` (green), dashed guide
  lines y = 0.5, 0.25, 0.125 and x = T, 2T, 3T; marker at x = t.
* **Physics:** N = N₀ (½)^{t/T} (expected value; the definition «الزمن اللازم لانحلال نصف
  كمية المادة المشعة» applied repeatedly). `time.loop = 5*T + 1`.
* **Sliders:** `T` عمر النصف 1–10 s (step 0.5, default 4); `speed` (time.speed) 0.5–3.
* **Readouts:** الزمن t (s); عدد أعمار النصف t/T (2 d.p.); النسبة المتبقية 100*0.5^(t/T) (%);
  عدد الأنوية المتبقية المتوقع 400*0.5^(t/T) (0 d.p.).
* **Guided tour:**
  1. «عمر نصف واحد» — time = T. Text: «بعد مرور عمر نصف واحد انحلت نصف الأنوية تقريباً وبقي ٢٠٠ من ٤٠٠.»
  2. «عمران» — time = 2T. Text: «في عمر النصف التالي ينحل نصف المتبقي فقط: يبقى الربع (١٠٠ نواة) وليس صفراً.»
  3. «لا نعرف أي نواة» — highlight grid. Text: «لا يمكن التنبؤ بأي نواة ستنحل، لكن نصف العدد ينحل خلال كل عمر نصف.»
  4. «مثال عددي» — T = 5, time = 15. Text: «عينة ٨٠ جم عمر نصفها ٥ أيام: بعد ١٥ يوماً (ثلاثة أعمار نصف) يتبقى ٨٠ × ⅛ = ١٠ جم.»

## 4. `scenes/u7-geiger-counter.json` — عداد جيجر

* **Lesson / page:** u7l3, PDF page 181 (fig. 2, «فكرة العمل»).
* **What it shows:** a horizontal metal cylinder (axis x, length 6, radius 1, metallic grey
  `#B0B4BC`, opacity 0.35, label «كاثود أسطواني (−)») closed at both ends; at its left end a
  thin amber disc «نافذة من الميكا» (opacity 0.5). A thin gold wire along the axis (cylinder
  r 0.03, label «أنود (+)»). The gas inside: 150 faint white `particles` jittering randomly
  («غاز خامل عند ضغط منخفض»). Outside: a battery block «450V» connected by `line` objects
  (wire to +, cylinder wall to −) and a black box «العداد» showing the count as a `text`.
  A small radioactive source (glowing green sphere) sits 1.5 units in front of the window.
* **Animation (one event every 1/rate s, k = floor(t*rate), τ = fract(t*rate)/rate):**
  0 ≤ τ < 0.3: a radiation particle (orange) flies from the source through the window along a
  slightly tilted straight line; 0.3–0.4: along its track 8 ion pairs appear; 0.4–0.9: the 8
  electrons (cyan, r 0.05) move radially to the wire and the 8 positive ions (red, r 0.08)
  move slowly to the wall (`lerp` of radius); at τ ≈ 0.9 the wire flashes (emissive) and the
  counter text updates; a small pulse trace is drawn on a `plot` («نبضة»).
* **Physics:** each ionizing particle → ions + electrons; anode (+) attracts electrons, cathode (−)
  attracts positive ions → one current pulse per particle; count = number of particles;
  count rate ∝ شدة النشاط الإشعاعي.
* **Sliders:** `rate` شدة النشاط الإشعاعي للعينة 0.5–5 نبضة/ث (step 0.5, default 1); toggle
  `bat` البطارية موصلة (default 1; when 0 the ion pairs just recombine and no pulse/count).
* **Readouts:** عدد النبضات = bat ? floor(t*rate) : 0; معدل العد = rate (نبضة/ث).
* **Guided tour:**
  1. «تركيب العداد» — highlight cylinder, window, wire. Text: «إسطوانة معدنية مملوءة بغاز خامل عند ضغط منخفض، لها نافذة من الميكا، وفي محورها سلك موجب (أنود) وجدارها سالب (كاثود).»
  2. «التأين» — time at τ = 0.35. Text: «تؤين الأشعة الداخلة ذرات الغاز فتتولد أيونات موجبة وإلكترونات سالبة.»
  3. «النبضة» — time at τ = 0.9. Text: «يجذب الأنود الإلكترونات وتنجذب الأيونات الموجبة إلى الكاثود فتتكون نبضة كهربية يعدها العداد.»
  4. «شدة أكبر» — rate = 4. Text: «كلما زادت شدة النشاط الإشعاعي للعينة زاد عدد النبضات في الثانية.»

## 5. `scenes/u7-mass-defect.json` — النقص في الكتلة وطاقة الربط

* **Lesson / page:** u7l4, PDF page 182 (helium data and طاقة الربط = Δك × ع_ض²; review Q5–Q6).
* **What it shows:** an equal-arm balance: a vertical post, a beam (box 6×0.1×0.2) that tilts by
  `angle = −clamp(dm*60, 0, 12)*deg` (exaggerated) toward the heavier side, two pans (discs r 1.2)
  hanging from the beam ends. Left pan: Z protons and N neutrons lying separately in a row
  («منفردة»). Right pan: the same nucleons packed into a nucleus («مجتمعة»), using the packing
  rule. A «join» animation (toggle `join`): the free nucleons on the left fly to a nucleus shape
  over 2 s, and a burst of 60 yellow `particles` (photons) expands from it labelled «طاقة الربط».
* **Physics:** sum = Z*1.0078 + N*1.0087 (u); Δm = sum − M; E = Δm * 1.66e-27 * (3e8)^2 (J);
  E per nucleon = E/A; E in MeV = E / 1.6e-13.
  Nucleus choice `nuc` (vars with nested `? :`): 0 He-4 (Z 2, N 2, M 4.0026); 1 Li-7 (3, 4, 7.0160);
  2 B-12 (5, 7, 12.0143); 3 C-14 (6, 8, 14.00324).
* **Sliders:** `nuc` choice النواة: هليوم-٤ / ليثيوم-٧ / بورون-١٢ / كربون-١٤ (default 0);
  toggle `join` تجميع المكونات (default 0).
* **Readouts:** مجموع كتل المكونات منفردة (u, 4 d.p.); كتلة النواة مجتمعة (u); Δك (u, 5 d.p.);
  طاقة الربط (J, scientific); طاقة الربط لكل نيوكلون (J); طاقة الربط (MeV, 1 d.p.).
* **Guided tour:**
  1. «الهليوم» — nuc = 0. Text: «مجموع كتل بروتونين ونيوترونين منفردة ٤,٠٣٣٠ و.ك.ذ، بينما كتلة نواة الهليوم مجتمعة ٤,٠٠٢٦ و.ك.ذ.»
  2. «أين ذهبت الكتلة؟» — join = 1. Text: «فارق الكتلة ٠,٠٣٠٤ و.ك.ذ تحوّل إلى طاقة ربط تساوي Δك × ع_ض² ≈ ٤,٥٤ × ١٠⁻¹² جول.»
  3. «الكربون-١٤» — nuc = 3. Text: «طاقة ربط نواة الكربون-١٤ نحو ١,٦٩ × ١٠⁻¹¹ جول، ومتوسطها لكل نيوكلون نحو ١,٢١ × ١٠⁻¹² جول (السؤال الخامس).»
  4. «تفكيك البورون-١٢» — nuc = 2. Text: «أقل طاقة تلزم لتفكيك نواة البورون-١٢ تساوي طاقة ربطها ≈ ١,٢٨ × ١٠⁻¹¹ جول (السؤال السادس).»

## 6. `scenes/u7-chain-reaction.json` — التفاعل المتسلسل

* **Lesson / page:** u7l5, PDF page 183 (fig. 3; fission p.182–183, reactors p.184).
* **What it shows:** a branching tree of U-235 nuclei (green packed clusters, 12 spheres each,
  r 0.12) on a pastel background `#F4ECF6`. Generation g = 0…4 is placed on a ring of radius
  `2.2*g` around the first nucleus; node j of generation g sits at angle
  `2*pi*(j + 0.5)/k^g`. A neutron (cyan sphere r 0.08, trail) flies from each parent to each of its
  k children during [gΔ, (g+1)Δ] (Δ = 1.5 s). When a nucleus is hit it splits into two fragments
  (orange «Ba», purple «Kr» smaller clusters) that fly apart 0.6 units and fade, with a yellow
  flash. With control rods on (`ctrl` = 1), grey rods (cylinders) appear between the rings and
  all but one neutron per fission is absorbed (they stop at a rod and vanish), so only one
  branch continues.
* **Physics:** example fission ¹₀n + ²³⁵₉₂U → ¹⁴¹₅₆Ba + ⁹²₃₆Kr + 3 ¹₀n. Effective neutrons
  per fission `keff = ctrl ? 1 : k`; fissions in generation g = keff^g; total after g
  generations = (keff^(g+1) − 1)/(keff − 1) (or g + 1 when keff = 1). Energy ≈ 200 MeV
  (3.2 × 10⁻¹¹ J) per fission — an added typical value (not in the book), shown as an
  order-of-magnitude readout. `time.loop = 5*Δ + 2`.
* **Sliders:** `k` النيوترونات التي تسبب انشطاراً جديداً 1–3 (choice, default 2); toggle `ctrl`
  قضبان التحكم (المفاعل) (default 0).
* **Readouts:** الجيل g = min(4, floor(t/Δ)); عدد الانشطارات في هذا الجيل; العدد الكلي
  للانشطارات; الطاقة المتحررة التقريبية (J, scientific).
* **Guided tour:**
  1. «الانشطار» — time = 1. Text: «يصطدم نيوترون بطيء بنواة اليورانيوم-٢٣٥ فتنشطر إلى نواتين أخف (الباريوم والكربتون) وتنطلق نيوترونات وطاقة كبيرة.»
  2. «تفاعل متسلسل» — k = 2, ctrl = 0. Text: «النيوترونات الناتجة تشطر أنوية جديدة: ١ ثم ٢ ثم ٤ ثم ٨… فيصبح التفاعل شديداً جداً خلال زمن قصير.»
  3. «القنبلة النووية» — k = 3. Text: «في القنبلة يترك التفاعل المتسلسل دون تحكم فتتحرر طاقة هائلة في لحظة.»
  4. «المفاعل السلمي» — ctrl = 1. Text: «في المفاعل النووي يتم التحكم في التفاعل فيستمر انشطار واحد في كل جيل، وتستخدم الطاقة في توليد الكهرباء وتحلية المياه.»

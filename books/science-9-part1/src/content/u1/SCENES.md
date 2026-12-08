# Unit 1 «المحاليل وطرق تحضيرها»: 3D scene proposals

Four scenes. Each already has a `scene3d` placeholder block in the lesson JSON (`origin: added`).
Particles are drawn with `particles` (shape `sphere` for the close-up views, `dot` for large counts).
Colours used throughout the unit: water molecules `#5DADE2` (light blue, small, semi-transparent
0.35), sugar `#F4F6F7` (white), sand `#C8A165` (tan), salt (Na⁺/Cl⁻ simplified as one particle)
`#ECF0F1` with a grey outline, copper sulfate solution `#1F6FD1` (blue), CO₂ `#7F8C8D` (grey bubbles).
All motion is driven by `t`, the params and `rand(i)` (repeatable random numbers per particle).

---

## 1. `scenes/u1-mixture-vs-solution.json`: heterogeneous mixture or solution?

- **Lesson / page:** u1l1, PDF p12, right after نشاط (٢) and its expected-observation note (it also
  replays نشاط (١), p10).
- **What it shows:** two transparent beakers side by side (cylinders, radius 1, height 3, opacity 0.2),
  each filled with water (inner cylinder, `#5DADE2`, opacity 0.25). Left beaker «رمل + ماء»: 150 sand
  grains (`particles`, size 0.09, `#C8A165`). Right beaker «سكر + ماء»: 150 sugar particles (size 0.05,
  white). On the wall of each beaker three small rings mark the holes **أ** (y = 2.6, near the mouth),
  **ب** (y = 1.5, middle) and **جـ** (y = 0.4, near the bottom), with `text` labels as in شكل (٣).
- **Motion / rules:**
  - Stirring phase (while `stir` = 1): every particle moves on a random swirl
    (`x = r_i·cos(ω t + φ_i)`, `z = r_i·sin(ω t + φ_i)`, `y` random 0.1–2.9) in both beakers.
  - Settling phase (`stir` = 0, time since release τ): sand grains fall,
    `y_i = max(0.05 + 0.15·rand(i+7), y0_i − v·τ)` with `v = 0.6·size factor`, so they pile on the
    bottom (larger grains first). Sugar particles keep a slow random walk filling the whole volume
    uniformly (they never settle): `y_i = 0.1 + 2.8·fract(rand(i) + 0.05·sin(t + i))`.
  - Sugar particles shrink to size 0.02 during the first 3 s after adding («تذوب»), so the right
    beaker looks clear.
- **Params:**
  - toggle `stir` «تحريك الخليط», value 1 at start.
  - slider `amount` «عدد الملاعق», 1–4, step 1, value 2 (scales the particle count: 75 per spoon).
  - choice `probe` «الثقب»: أ / ب / جـ (value 0/1/2); highlights a thin horizontal slab (box, height
    0.5) at that hole's height in both beakers.
- **Readouts:** for the selected hole, the share of particles inside the slab, as a percentage of all
  particles in that beaker: «نسبة الرمل عند الثقب» and «نسبة السكر عند الثقب». (vars: count with the
  closed forms of the settled heights; for sugar it stays ≈ 33 % at every hole, for sand it is ≈ 0 % at
  أ and ب and ≈ 100 % near جـ after settling.)
- **Guided tour (Arabic):**
  1. «في الكأس اليسرى رمل وماء، وفي اليمنى سكر وماء. اضغط تحريك الخليط وشاهد الحبيبات تدور في
     الكأسين.» (`stir` = 1)
  2. «أوقف التحريك واترك الخليط يسكن: حبيبات الرمل تهبط وتتجمع قرب القاع، أما السكر فلا نراه، فقد
     ذاب وتوزعت دقائقه في الماء كله.» (`stir` = 0, playing)
  3. النشاط (٢) من الكتاب: «ملعقتان من السكر (amount = 2). اختر الثقب أ ثم ب ثم جـ: نسبة السكر
     واحدة عند الثقوب الثلاثة، فطعم المحلول واحد في كل أجزائه.» (`amount` = 2, `probe` = 0 → 2)
  4. «قارن بالرمل: نسبته عند الثقب جـ أكبر كثيراً منها عند أ. هذا مخلوط غير متجانس، أما مخلوط السكر
     فمتجانس ويسمى محلولاً.» (`probe` = 2, highlight the left beaker)
- **Camera:** perspective, position [0, 2, 8], target [0, 1.5, 0], fov 45; both beakers within the
  central 60 % of a portrait screen (place them at x = ±1.3).

---

## 2. `scenes/u1-dissolving-particles.json`: how salt dissolves (solvent and solute)

- **Lesson / page:** u1l1, PDF p14, after the box «يتكون المحلول من (مذيب + مذاب)», following نشاط (٣).
- **What it shows:** a close-up «microscope» cube (box 4 × 4 × 4, wireframe) of a salt solution.
  Water molecules: `particles` count `nw` (light blue spheres, size 0.12) in random thermal motion.
  A salt crystal: a `repeat` 3 × 3 × 3 cube of particles (white spheres, size 0.15) at the cube's
  bottom. Over time the outer particles of the crystal detach one by one and drift into the water,
  until they are spread evenly through the cube.
- **Rules:** particle k of the crystal (k = 0…26, outer ones first) leaves at time `k·0.4/speed`; after
  leaving it moves to a random target position (`rand(k)`, `rand(k+50)`, `rand(k+100)` scaled to the
  cube) with smoothstep easing, then jiggles like the water molecules. The crystal's remaining
  particles count = `max(0, 27 − floor(t·speed/0.4))`.
- **Params:**
  - slider `salt` «كمية الملح (عدد الدقائق)», 9–27, step 9, value 27 (crystal size 1, 2 or 3 layers).
  - slider `nw` «كمية الماء (عدد الدقائق)», 50–200, step 25, value 150.
  - slider `speed` «سرعة الذوبان (التحريك)», 0.5–3, step 0.5, value 1.
  - toggle `labels` «إظهار الأسماء»: labels «المذيب: الماء» and «المذاب: الملح».
- **Readouts:** «دقائق الملح الذائبة» (= salt − remaining), «نسبة الماء في المحلول» = `nw/(nw+salt)` as
  a percentage, «المذيب» = text from a var: water when nw > salt, otherwise the salt (shown with
  `visible` expressions on two `text` objects).
- **Guided tour (Arabic):**
  1. «هذه نظرة مكبرة إلى كأس فيها ماء وبلورة ملح. الكرات الزرقاء دقائق الماء، والبيضاء دقائق الملح.»
  2. النشاط (٣): «ملعقة صغيرة من الملح في كمية كبيرة من الماء (salt = 27, nw = 150). شاهد دقائق
     الملح تنفصل عن البلورة وتنتشر بين دقائق الماء حتى تتوزع بالتساوي: هذا هو الذوبان.»
  3. «اقرأ نسبة الماء: أكثر من ٨٠٪. المادة الموجودة بنسبة كبيرة هي المذيب (الماء)، والموجودة بنسبة
     قليلة هي المذاب (الملح).»
  4. «زد سرعة التحريك: يذوب الملح أسرع، لكن النتيجة واحدة: مخلوط متجانس يصعب فيه التمييز بين
     دقائق المواد المكونة له.» (`speed` = 3)
- **Camera:** perspective, [5, 4, 7] looking at the cube centre, slow `autoRotate` off by default.

---

## 3. `scenes/u1-copper-sulfate-solution.json`: preparing a copper-sulfate (salt) solution

- **Lesson / page:** u1l2, PDF p17, after نشاط (١) (شكل (١)).
- **What it shows:** a glass beaker (cylinder, radius 1.2, height 3, opacity 0.2) with distilled water
  (colour mixes from clear `#EAF2F8` to blue `#1F6FD1` with concentration), a white dish beside it with
  a heap of white anhydrous CuSO₄ powder (`particles`, white), a glass stirring rod (thin cylinder)
  that rotates in the beaker while `stir` = 1. When `add` is switched on the powder particles fly from
  the dish into the beaker, sink, shrink and disappear (dissolve) while the water turns blue.
- **Rules:** `m` grams of CuSO₄ in `V` mL of water; concentration `c = m / V · 1000` (g/L). Water colour
  `{"mix": ["#EAF2F8", "#1F6FD1"], "t": "clamp(c/80, 0, 1) * dissolved"}`, where
  `dissolved = clamp((t − t_add)·rate/ m, 0, 1)` and `rate` increases with `stir`.
  The second half of the activity is a toggle `solute` (choice): «كبريتات النحاس» / «هيدروكسيد
  الصوديوم»; with NaOH the powder is white and the solution stays colourless (and a small
  thermometer readout rises by ~ 2 °C as a hint of the warmth, with a caution label «مادة كاوية»).
- **Params:** `m` «كتلة المذاب», 1–20 g, step 1, value 5; `V` «حجم الماء», 50–250 mL, step 25,
  value 100; toggle `add` «أضف المذاب»; toggle `stir` «حرّك بالساق الزجاجية»; choice `solute`.
- **Readouts:** «كتلة المحلول» = V + m (g, water 1 g/mL), «التركيز» = c g/L (digits 0), «المذيب: الماء»,
  «المذاب: …» (text by `solute`), «نوع المحلول: ملحي / قلوي».
- **Guided tour (Arabic):**
  1. «كبريتات النحاس اللامائية مسحوق أبيض على الورقة. لاحظ لونها قبل إضافتها إلى الماء.» (`add` = 0)
  2. النشاط (١): «أضف ٥ جم من كبريتات النحاس إلى الماء المقطر وحرّك بالساق الزجاجية: يختفي المسحوق
     ويتلون الماء بالأزرق، فقد تكوّن محلول ملحي متجانس.» (`m` = 5, `V` = 100, `add` = 1, `stir` = 1)
  3. «زد كتلة المذاب إلى ١٥ جم: يصبح اللون أزرق أغمق لأن المحلول أكثر تركيزاً. كتلة المحلول =
     كتلة الماء + كتلة المذاب.» (`m` = 15)
  4. «اختر هيدروكسيد الصوديوم: يذوب أيضاً ويتكون محلول قلوي عديم اللون. في الحالتين الماء هو
     المذيب والمادة الصلبة هي المذاب.» (`solute` = 1)
- **Camera:** perspective, [0, 2.5, 7], target [0, 1.3, 0], fov 45.

---

## 4. `scenes/u1-fizzy-drink.json`: a gas dissolved in a liquid (the fizzy drink)

- **Lesson / page:** u1l2, PDF p19, after نشاط (٣) (شكل (٣)).
- **What it shows:** a bottle (lathe-like `surface` of revolution, transparent 0.25) filled with a
  brown drink, a cap (cylinder) on top. Inside the liquid `nd` dissolved CO₂ molecules (small grey dots,
  `particles`) moving randomly. Above the liquid a thin gas space whose dot density shows the pressure.
  When `open` = 1 the cap lifts away; the dissolved molecules above the equilibrium amount gather into
  bubbles (spheres growing from 0.02 to 0.15) that rise and leave the neck; if `shaken` = 1 many bubbles
  form at once and a foam column (stacked translucent spheres, colour `#F5E6CA`) spurts out of the neck
  and runs down the side, as in the photo.
- **Rules:** dissolved amount at equilibrium `n_eq = k·P` (Henry-like, k chosen so that P = 4 atm
  gives 200 dots); `P` = `p0` while closed and 1 atm after opening. After opening the dissolved count
  decays `n(t) = n_eq(1) + (n_eq(p0) − n_eq(1))·exp(−(t − t_open)/τ)`, with `τ = 6 s` normally and
  `τ = 1 s` when shaken. Bubble emission rate ∝ −dn/dt. Temperature slider multiplies k by
  `1 − 0.02·(T − 20)` (warm drinks hold less gas).
- **Params:** `p0` «الضغط داخل القارورة المغلقة», 1–5 atm, step 0.5, value 4; toggle `shaken` «رجّ
  القارورة قبل فتحها»; toggle `open` «افتح القارورة»; slider `T` «درجة الحرارة», 5–40 °C, step 5,
  value 20.
- **Readouts:** «الضغط فوق السائل» (atm), «جزيئات CO₂ المذابة» (n), «المذاب: ثاني أكسيد الكربون»،
  «المذيب: الماء».
- **Guided tour (Arabic):**
  1. «القارورة مغلقة: غاز ثاني أكسيد الكربون مذاب في الماء تحت ضغط مرتفع، فلا نرى فقاعات. هذا
     محلول غاز في سائل.» (`open` = 0)
  2. «افتح القارورة دون رجّ: ينخفض الضغط، فيخرج الغاز الزائد ببطء على شكل فقاعات.» (`open` = 1,
     `shaken` = 0)
  3. النشاط (٣) من الكتاب: «أعد غلق القارورة، رجّها ثم افتحها: تتكون فقاعات كثيرة دفعة واحدة
     فيندفع الشراب بقوة ويفور، كما في الشكل (٣).» (`open` 0 → 1, `shaken` = 1)
  4. «ارفع درجة الحرارة إلى ٤٠ °س: يذوب من الغاز أقل، لذلك يفور المشروب الدافئ أكثر من البارد.»
     (`T` = 40)
- **Camera:** perspective, [0, 3, 8], target [0, 2, 0], fov 45; keep the foam inside the upper 60 %.

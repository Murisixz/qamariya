# Unit 6 — 3D scene proposals (QScene) — «الإخراج في الكائنات الحية»

Four scenes. Each has a `scene3d` placeholder block (`origin: "added"`) at the place given.
All labels and tour texts in Arabic; unit colour `#2E7D4F`. Common colour code: water
molecules = small light-blue spheres `#5DADE2`, carbon dioxide = grey `#7F8C8D`, ammonia /
urea (nitrogenous waste) = yellow `#F4D03F`, oxygen = red-white `#E74C3C`, blood vessels red
`#C0392B` (arteries) / blue `#2E5FA8` (veins), salts = small white cubes. The book has no numeric
worked examples in this unit; each tour reproduces one of the book's figures or activities.

---

## 1. `scenes/u6-amoeba-vacuole.json` — الأميبا والفجوة المنقبضة

* **Lesson / page:** u6l1, PDF page 112 (fig. 1 on p.111, text p.111–112, the نشاط on p.112).
* **What it shows:** a flattened, wobbling amoeba (a `surface` blob of radius ≈ 3 whose radius is
  modulated `r(u,v,t) = 3 + 0.4*sin(3u + t) + 0.3*sin(5v − 0.7t)`, translucent grey `#D5D8DC`,
  opacity 0.6) with: a dark-purple nucleus (sphere r 0.7), 4 small brown food vacuoles (spheres
  r 0.25), two pseudopodia (cones sticking out, slowly extending), and a **contractile vacuole**
  (yellow sphere) whose radius follows a fill-and-empty cycle. Around the cell: 120 water
  `particles` in the medium; 30 of them stream into the cell through the membrane. Inside the
  cell 15 yellow ammonia and 15 grey CO₂ particles drift outward through the membrane into the
  water (diffusion arrows: thin arrows from inside to outside). A tank (transparent box) shows
  the medium; its tint is pale blue for fresh water and pale green for salt water.
* **Model:** `medium` 0 = ماء عذب, 1 = ماء مالح. Water inflow rate `win = (1 − medium)*k` with
  `k = 1`. Vacuole cycle period `T = 6/max(win,0.05)` s; radius `rv = (medium==0) ? 0.2 + 0.6*fract(t/T) : 0`
  (in salt water there is no vacuole — the object is hidden with `visible: "medium==0"`).
  When `fract(t/T)` passes 0.95 the vacuole "empties": a burst of 10 water particles is ejected
  outward (particles with position `rv`-based offsets). Diffusion of wastes is the same in both
  media: particle i moves outward `r_i(t) = 1 + 3*fract(t/8 + i/15)`.
* **Sliders / toggles:** `medium` choice «ماء عذب» (0) / «ماء مالح» (1); `k` سرعة دخول الماء
  0.5–2 (relative, default 1); toggle `labels` الأسماء (نواة، فجوات غذائية، أقدام كاذبة، فجوة
  منقبضة، غشاء الخلية).
* **Readouts:** «حجم الفجوة المنقبضة» = `rv` (relative), «زمن الدورة» = `T` s, «التخلص من
  ثاني أكسيد الكربون والأمونيا: بالانتشار».
* **Guided tour:**
  1. «الشكل (١): الأميبا» — highlight nucleus, food vacuoles, pseudopodia, contractile vacuole.
     «كائن من الطلائعيات يتكون من خلية واحدة ويعيش في المياه العذبة.»
  2. «الماء الزائد» — medium 0, highlight the water particles and the vacuole. «يدخل الماء
     الخلية باستمرار، فتمتلئ الفجوة المنقبضة ثم تنقبض وتطرده: هذا هو التنظيم الاسموزي.»
  3. «الانتشار الغشائي البسيط» — highlight yellow/grey particles. «تنتقل الأمونيا وثاني أكسيد
     الكربون من داخل الخلية (تركيز أكبر) إلى الماء (تركيز أقل) عبر سطح الجسم مباشرة: هذا هو
     الإخراج.»
  4. «أميبا المياه المالحة» — medium 1. «لا يدخلها ماء زائد، فلا توجد بها فجوة منقبضة، لكن
     الفضلات تستمر في الخروج بالانتشار.»
  5. «النشاط: ماء البركة تحت المجهر» — medium 0, camera from top (microscope view). «هذا ما
     تراه في الشريحة: راقب الفجوة المنقبضة تمتلئ وتفرغ، ثم ارسم الكائن.»

## 2. `scenes/u6-leaf-stomata.json` — الثغور والنتح في ورقة النبات

* **Lesson / page:** u6l2, PDF page 114 (fig. 1 p.113, النشاطان ١ و٢ p.113–114).
* **What it shows:** a 3D block cut from a leaf (box 8 × 1.2 × 5, green `#58D68D`) with a
  transparent upper surface; on the **lower surface** a row of 5 stomata (each two kidney-shaped
  guard cells = two half-`torus` objects, the gap between them `g` opens and closes). Above and
  below the leaf, particles: water vapour (light blue) leaving the stomata downward-sideways,
  CO₂ (grey) leaving at night / entering by day, O₂ (red) leaving by day. A small sun (yellow
  emissive sphere) moves on an arc; a stem (brown cylinder) brings water from below (blue
  particles rising in a vertical tube). A side panel (`plot`) draws the cumulative water lost.
* **Model:** `light` 0–100 %; `temp` 15–45 °C. Stomatal opening `g = 0.15 + 0.85*light/100`.
  Transpiration rate `E = g*(temp − 10)/35` (relative); water vapour particles count/speed ∝ E.
  Photosynthesis `P = light/100`, respiration `R = 0.3` (constant): net CO₂ out = `R − P`
  (positive → grey particles leave; negative → they enter), O₂ out = `max(P − R, 0)`.
  Plot: `x` = time 0–24 h, `functions: [{expr: "E*x"}]`.
* **Sliders / toggles:** `light` شدة الضوء 0–100 % (default 70); `temp` درجة الحرارة 15–45 °C
  (default 30); toggle `bell` «الناقوس وكبريتات النحاس» (shows the bell-jar of نشاط ٢ with a
  small dish whose colour mixes from white `#FDFEFE` to blue `#2E86C1` with `t = clamp(E*t/20, 0, 1)`);
  toggle `dark` «تغطية الناقوس» (forces light = 0, for نشاط ١ with lime water: a beaker whose
  colour mixes from clear to milky white as CO₂ accumulates).
* **Readouts:** «فتحة الثغر» (%), «معدل النتح» (relative), «اتجاه CO₂: خارج/داخل», «لون
  كبريتات النحاس».
* **Guided tour:**
  1. «الشكل (١)» — default values. «يصعد الماء والأملاح من الجذور إلى الأوراق، ويخرج من الورقة
     الأكسجين وثاني أكسيد الكربون وبخار الماء.»
  2. «الثغور في السطح الأسفل» — highlight the stomata. «من هذه الفتحات يتخلص النبات من الغازات
     الزائدة ومن الماء الزائد: النتح.»
  3. «النشاط (١): ماء الجير» — dark = 1. «في الظلام يخرج ثاني أكسيد الكربون من الثغور فيتعكر
     ماء الجير.»
  4. «النشاط (٢): كبريتات النحاس اللامائية» — bell = 1, time jump to 24 s (= 24 h). «يتحول لون
     كبريتات النحاس من الأبيض إلى الأزرق لأن الماء خرج من الأوراق (التربة مغطاة بالشمع).»
  5. «تلطيف الحرارة» — temp 45. «في الحر يزيد النتح فيلطف درجة حرارة النبات.»

## 3. `scenes/u6-kidney-nephron.json` — الكلية والنيفرون

* **Lesson / page:** u6l3, PDF page 117 (figs. 1–3 on p.116–117; text p.117–118).
* **What it shows:** two views switched by a choice parameter. **View 1 (الجهاز البولي):**
  two bean-shaped kidneys (scaled spheres 1.2 × 2 × 0.8, dark red `#922B21`), the left one 0.6
  higher than the right (the liver, a brown box above the right kidney), renal artery (red tube)
  and vein (blue tube) joining the aorta and vena cava, two ureters (yellow tubes) to the bladder
  (pale yellow sphere that slowly fills, scale ∝ volume), and the urethra. Yellow particles flow
  along the ureters. **View 2 (قطاع الكلية والنيفرون):** a cut kidney showing cortex (outer
  shell, dark), medulla (8 pyramids, lighter, striped), pelvis (central cavity); one nephron
  enlarged beside it: Bowman's capsule (cup, `surface`), glomerulus (red knot, `tube`), proximal
  convoluted tubule (`tube` coil), loop of Henle (U-shaped `tube` dipping into the medulla), distal
  tubule, collecting duct, peritubular capillaries. Particles: urea (yellow) and water (blue)
  enter the capsule from the glomerulus; along the tubules most water particles and salt cubes
  leave the tubule back into the capillaries (reabsorption); what remains flows into the
  collecting duct as urine.
* **Model:** filtrate per cycle 100 units; reabsorbed fraction of water `rw = 0.90 + 0.09*ADH`
  where `ADH` (الهرمون المقلل لإدرار البول) 0–1; urine volume `V = 100*(1 − rw)`; urine colour
  mixes from pale `#FCF3CF` to dark amber `#B9770E` with `t = 1 − V/10`. Bladder fills at rate ∝ V.
* **Sliders / toggles:** `view` choice «الجهاز البولي» / «النيفرون»; `ADH` الهرمون المقلل لإدرار
  البول 0–1 (default 0.5); `drink` شرب الماء 0–2 لتر (sets ADH = 1 − drink/2); toggle `labels`.
* **Readouts:** «الماء المعاد امتصاصه» = `100*rw` %, «حجم البول» (relative), «لون البول».
* **Guided tour:**
  1. «الشكل (١): الجهاز البولي» — view 1. «كليتان وحالبان ومثانة بولية وقناة مجرى البول؛ الكلية
     اليسرى أعلى من اليمنى بسبب الكبد.»
  2. «النشاط (١): شق الكلية طولياً» — view 2, highlight cortex/medulla/pelvis. «القشرة في
     الخارج، ثم النخاع، ثم الحوض الذي يتجمع فيه البول.»
  3. «الشكل (٣): النيفرون» — highlight capsule. «في محفظة بومان تُستخلص اليوريا وحمض البوليك
     من الدم.»
  4. «إعادة الامتصاص» — highlight tubules; ADH 1. «تعيد الأنابيب الملتفة والتواء هنلي معظم
     الماء والأملاح إلى الدم، فيخرج البول مركزاً.»
  5. «اشرب ماءً كثيراً» — drink 2. «يقل الهرمون، فيزيد حجم البول ويصبح لونه فاتحاً: لون البول
     يتغير تبعاً لتركيز المواد فيه.»

## 4. `scenes/u6-skin-sweat.json` — الجلد والغدة العرقية وتبريد الجسم

* **Lesson / page:** u6l4, PDF page 121 (fig. 1 p.120, النشاط p.120, text p.121).
* **What it shows:** a skin block as in fig. 1 (box 6 × 3 × 4): epidermis (thin top layer,
  beige `#F5CBA7`), dermis (thick layer, pink-blue), three sweat glands (coiled `tube` knots in
  the dermis, purple) with ducts rising to pores on the surface, hairs (thin brown cylinders),
  capillaries (red/blue tubes). Sweat droplets (light-blue spheres) appear at the pores, grow,
  and evaporate (shrink and rise as faint particles). A thermometer (cylinder with a red column)
  shows skin-surface temperature; heat arrows (orange) leave the skin upward with the vapour.
* **Model:** `air` 15–45 °C; sweat rate `S = max(0, (air − 25)/20)` (relative); evaporation
  cooling `C = 3*S*(1 − hum/100)` °C; surface temperature `Ts = 33 + 0.25*(air − 25) − C`;
  salt lost per hour ∝ S (readout). Droplet size `0.05 + 0.15*S`.
* **Sliders / toggles:** `air` درجة حرارة الجو 15–45 °C (default 30); `hum` الرطوبة 20–90 %
  (default 40); toggle `alcohol` «مسح اليد بالكحول» (adds a fast-evaporating film: extra cooling
  2 °C for 5 s).
* **Readouts:** «كمية العرق» (relative), «حرارة سطح الجلد» `Ts` °C, «الأملاح المفقودة» (relative).
* **Guided tour:**
  1. «الشكل (١): مقطع في الجلد» — highlight epidermis, dermis, glands. «البشرة طبقة خارجية
     رقيقة، والأدمة طبقة داخلية فيها الغدد العرقية.»
  2. «المسام» — highlight pores. «فتحات الغدد العرقية على سطح البشرة، وتكثر في الجبهة وتحت
     الذراع وراحة اليد وأخمص القدم.»
  3. «النشاط: الكحول على اليد» — alcohol = 1. «تشعر بالبرودة لأن الكحول يأخذ الحرارة من الجلد
     عندما يتبخر.»
  4. «يوم صيفي حار» — air 42. «يزيد العرق، وتبخره يخفض حرارة الجسم؛ ويفقد الجسم أملاحاً فيُنصح
     بزيادة الملح وشرب الماء.»
  5. «في الشتاء» — air 15. «يقل العرق، فيتخلص الجسم من الماء الزائد بالبول ويكثر التبول.»

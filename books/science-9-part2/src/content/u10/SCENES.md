# Unit 10 «الهالوجينات»: 3D scene proposals

Four scenes; each has a `scene3d` placeholder in the lesson JSON (`origin: added`). Common colours:
fluorine `#D4E157` (pale yellow), chlorine `#9CCC65` (yellow-green), bromine `#8D3B2F` (red-brown),
iodine `#4A3B6B` (dark violet-grey), sodium `#B0BEC5` (silver), nucleus `#E53935`, electrons `#1E88E5`,
glass `#CFE8F5` at opacity 0.25, background `#F7F9FC`.

---

## 1. `scenes/u10-halogen-atoms.json`: the electron shells of the halogens

- **Lesson / page:** u10l1, PDF p34, after the expected-observation note of نشاط (١).
- **What it shows:** a Bohr-style atom. A red nucleus `sphere` (r 0.4) with a `text` label of the
  symbol and atomic number; up to five shells as thin `torus` rings (radius 1.0, 1.6, 2.2, 2.8, 3.4;
  tube 0.015; axis `z`); electrons as `particles` (shape `sphere`, size 0.12) placed on the rings and
  rotating slowly (`θ = 2π·k/N_s + 0.3·t/s`). The outer shell is drawn brighter (emissive) and its 7
  electrons are a different shade, with one empty «hole» marked by a dashed circle.
  When the toggle `gain` is on, an extra electron flies in from outside (`arrow` + moving sphere, 1.5 s)
  and fills the hole; the label changes to the ion (e.g. $Cl^{-}$) and the outer shell shows 8.
- **Params:** `element` (`type: choice`: الفلور 9، الكلور 17، البروم 35، اليود 53); `gain` toggle
  «اكتساب إلكترون».
- **Vars / shell populations (by element):** F: 2,7 · Cl: 2,8,7 · Br: 2,8,18,7 · I: 2,8,18,18,7;
  shells beyond the last are hidden (`visible` on the element value).
- **Readouts:** «العدد الذري» (9/17/35/53); «التوزيع الإلكتروني» (text); «إلكترونات المستوى الأخير»
  = 7 (8 with `gain`); «الشحنة» = 0 or −1; «التكافؤ» = 1; «الحالة في درجة حرارة الغرفة»
  (غاز / غاز / سائل / صلب).
- **Guided tour (Arabic):**
  1. «هذه ذرة الفلور: عددها الذري ٩، فتوزيعها ٢، ٧. لاحظ الإلكترونات السبعة في المستوى الأخير.»
     (`element` = 9, `gain` = 0)
  2. «انتقل إلى الكلور والبروم واليود كما في جدول (١) من النشاط: يزداد عدد المستويات، لكن المستوى
     الأخير يبقى فيه ٧ إلكترونات دائماً.» (`element` = 17, then 35, 53)
  3. «لذلك تكافؤ الهالوجينات أحادي: تحتاج كل ذرة إلى إلكترون واحد فقط ليكتمل مستواها الأخير بثمانية.»
     (`element` = 17, highlight the hole)
  4. «شغّل اكتساب إلكترون: تصبح ذرة الكلور أيون كلوريد سالباً $Cl^{-}$ فيه ١٨ إلكتروناً، وهذا ما يحدث
     عند اتحادها بفلز كالصوديوم.» (`gain` = 1)

---

## 2. `scenes/u10-ozone-cfc.json`: freon and the ozone layer

- **Lesson / page:** u10l2, PDF p36, after the note «الفريون وطبقة الأوزون».
- **What it shows:** a side view of the atmosphere: the Earth's surface as a curved green/blue
  `surface` at the bottom, with a small house and an air-conditioner `box`; a translucent band at
  height 6–8 labelled «طبقة الأوزون» filled with ozone molecules (`particles`, 300, each drawn as three
  small linked spheres via `repeat` of O₃: three red spheres r 0.08). Yellow `arrow`s from the Sun at the
  top represent ultraviolet rays; most stop at the ozone band, a fraction (driven by the ozone amount)
  passes to the ground.
  Freon molecules ($CCl_{2}F_{2}$: grey C sphere with two green Cl and two yellow F spheres) leak from
  the air-conditioner when `leak` is on and drift upward slowly (`y = 0.5 + 0.4·t·rate`). When one
  reaches the band, a UV arrow hits it, a green Cl sphere breaks free and moves to the nearest O₃,
  which turns into O₂ + O (the ozone particle fades); the same Cl atom moves on to the next O₃.
- **Params:** `leak` toggle «تسرّب الفريون»; `rate` «كمية الفريون المتسربة», 0–10, step 1, unit
  «وحدة»; `years` «الزمن»، 0–50, step 1, unit «سنة» (drives how many ozone particles have been
  destroyed: ozone fraction `oz = exp(-0.004·rate·years)`).
- **Readouts:** «نسبة الأوزون المتبقية» = `100·oz` %; «الأشعة فوق البنفسجية الواصلة إلى الأرض»
  = `100·(1 - 0.97·oz)` % of the incoming UV (illustrative model, labelled as such);
  «جزيئات أوزون أتلفتها ذرة كلور واحدة» counter (illustrative, grows with time up to «آلاف»).
- **Guided tour (Arabic):**
  1. «طبقة الأوزون في أعلى الجو تمتص معظم الأشعة فوق البنفسجية الضارة القادمة من الشمس.» (`leak` = 0)
  2. «الفريون مادة تبريد في الثلاجات والمكيفات (شكل ٣)، وهي تحتوي على الكلور والفلور.» (highlight
     the air-conditioner and one freon molecule)
  3. «شغّل التسرب: تصعد جزيئات الفريون ببطء إلى طبقة الأوزون، فتفككها الأشعة وتتحرر ذرات الكلور.»
     (`leak` = 1, `rate` = 5)
  4. «ذرة الكلور الواحدة تُتلف جزيء أوزون ثم تنتقل إلى غيره، فترقّ الطبقة وتزداد الأشعة الواصلة إلى
     الأرض. هذا هو أثر الفريون على البيئة (اختبر نفسك س٤).» (`years` = 40)

---

## 3. `scenes/u10-chlorine-preparation.json`: preparing chlorine in the laboratory

- **Lesson / page:** u10l3, PDF p39, after the expected-observation note of نشاط (١).
- **What it shows:** the apparatus of شكل (١) p38 in 3D, left to right: a stand (`rod`s), a round-bottom
  flask (`sphere` r 0.9, glass) with a black powder layer (MnO₂, `disc`) and a liquid level (HCl,
  pale yellow), a dropping funnel with tap (`cone` + `cylinder`) on top, a Bunsen burner below with a
  flame (`cone`, emissive orange, visible when `heat` = 1); delivery tubes (`tube` along polylines) to
  a wash bottle with water (light blue), then a second bottle with concentrated sulfuric acid (pale
  yellow), then a gas jar (open cylinder) standing upright.
  When heating, yellow-green gas `particles` rise in the flask, bubble through the water (white HCl
  particles disappear there), then through the acid (small blue «H₂O» particles disappear there), and
  collect at the **bottom** of the jar, pushing grey «air» particles up and out (upward displacement
  of air), so the jar fills with a yellow-green colour from the bottom (`opacity` of a yellow-green
  cylinder grows with `fill`).
- **Params:** `heat` toggle «التسخين»; `acid` «حجم حمض الهيدروكلوريك المركز», 0–60, step 5, unit «مل»,
  value 60; `mno2` «كتلة ثاني أكسيد المنجنيز», 0–10, step 1, unit «جم», value 10; `washes` toggle
  «زجاجتا الغسل والتجفيف» (off → the collected gas is drawn with white and blue impurity particles).
- **Vars:** `t` runs while `heat` = 1; `fill = min(1, t/20)` (jar fill fraction).
- **Readouts:** «المعادلة الموزونة» (text: $4HCl + MnO_{2} \rightarrow MnCl_{2} + Cl_{2} + 2H_{2}O$);
  «امتلاء المخبار» = `100·fill` %; «الكلور أثقل من الهواء بنحو» 2.5 «مرة».
- **Guided tour (Arabic):**
  1. «هذه أدوات النشاط (١): ضع ٦٠ مل من حمض الهيدروكلوريك المركز مع ١٠ جم من ثاني أكسيد المنجنيز في
     الدورق.» (`acid` = 60, `mno2` = 10, `heat` = 0)
  2. «سخّن الخليط: يتصاعد غاز أصفر مخضر هو الكلور.» (`heat` = 1)
  3. «يمر الغاز أولاً في الماء فيذوب فيه كلوريد الهيدروجين، ثم في حمض الكبريتيك المركز فيجف من بخار
     الماء.» (highlight both bottles; compare with `washes` = 0)
  4. «يُجمع الكلور بإزاحة الهواء إلى أعلى لأنه أثقل من الهواء. لا تستنشقه: إنه غاز سام.» (highlight the
     jar, `fill` → 1)

---

## 4. `scenes/u10-salt-formation.json`: sodium + chlorine → sodium chloride

- **Lesson / page:** u10l3, PDF p40, at the end of the lesson (after the safety note).
- **What it shows:** two stages chosen with `stage`:
  1. *Electron transfer:* a sodium atom (shells 2,8,1; silver nucleus label «Na») and a chlorine atom
     (2,8,7; green label «Cl») side by side, shells as `torus` rings, electrons as `particles`. Pressing
     `transfer` moves the single outer electron of Na along a `curve` arc into the hole of the Cl outer
     shell (1.5 s). The labels become «$Na^{+}$» (2,8) and «$Cl^{-}$» (2,8,8); a dashed `line` with the
     label «تجاذب» appears between them.
  2. *Crystal:* a cubic lattice built with nested `repeat` (n × n × n, n from `size`): alternating
     small silver spheres (Na⁺, r 0.18) and larger green spheres (Cl⁻, r 0.3) at positions
     `(i, j, k)·0.6`, colour chosen by `(i + j + k) mod 2`. The crystal rotates slowly.
  A side panel shows the balanced equation $2Na + Cl_{2} \rightarrow 2NaCl$ with atom counters.
- **Params:** `stage` (`type: choice`: «انتقال الإلكترون» 1، «بلورة الملح» 2); `transfer` toggle
  «انقل الإلكترون»; `size` «حجم البلورة», 2–6, step 1, value 4.
- **Readouts:** «إلكترونات Na» (11 → 10), «إلكترونات Cl» (17 → 18), «شحنة Na» (0 → +1), «شحنة Cl»
  (0 → −1); in stage 2, «عدد أيونات الصوديوم» and «عدد أيونات الكلوريد» (= ⌈n³/2⌉ and ⌊n³/2⌋) and
  their ratio «١ : ١» (the formula $NaCl$).
- **Guided tour (Arabic):**
  1. «الصوديوم مادة حارقة والكلور غاز سام (اختبر نفسك س٢ في الدرس الثاني). انظر إلى إلكترون الصوديوم
     الوحيد في مستواه الأخير، وإلى المكان الفارغ في المستوى الأخير للكلور.» (`stage` = 1, `transfer` = 0)
  2. «انقل الإلكترون: يصبح الصوديوم أيوناً موجباً والكلور أيوناً سالباً، فيتجاذبان.» (`transfer` = 1)
  3. «جزيء الكلور فيه ذرتان، لذلك تحتاج إلى ذرتي صوديوم: $2Na + Cl_{2} \rightarrow 2NaCl$، وهي معادلة
     النشاط في الجدول (١) (الخطوة ٦).» (highlight the equation panel)
  4. «تترتب ملايين الأيونات بنسبة ١ : ١ في بلورة مكعبة هي ملح الطعام المفيد.» (`stage` = 2, `size` = 5)

# Unit 2 — 3D scene proposals (QScene) — «التنظيم الهرموني»

Five interactive scenes for the hormonal-regulation unit. A `scene3d` placeholder block
(`origin: "added"`) is already in the lesson at the place given below. Labels, readouts and
tour texts are in Arabic; UI accents use the unit colour `#B5383A`. Units follow the book:
blood glucose in «ملليجرام / ١٠٠ مل», masses in جم. Colour code used in every scene so the
student can recognise the same thing everywhere: hormone molecules = small glowing spheres
(peptide hormones blue `#3D7DD8`, steroid hormones yellow `#F2C230`), receptors purple
`#7A4FB5`, blood vessels red `#C0392B`, nerve impulses white flashes, auxin orange `#F08A24`.

The book has no numeric worked examples in this unit; each tour reproduces one of the book's
own figures or stated cases (fig. 1 and 2, fig. 5 with the testosterone example, fig. 6 with
its 90 mg/100 ml set point, fig. 9 with the suckling example, table 2).

---

## 1. `scenes/u2-tropism-auxin.json` — الأوكسينات والانتحاء

* **Lesson / page:** u2l1, PDF page 40 (figs. 1 and 2; text on pages 39–40).
* **What it shows:** a soil block (brown box, 6 × 1.5 × 3) with a bean seed (red-brown
  ellipsoid) at its centre. From the seed grow a **stem** (green `tube`, radius 0.12, length up
  to 4) with two small leaves at the tip, and a **root** (cream `tube`, radius 0.08, length up
  to 3). Each organ is drawn as a `curve`/`tube` of constant length L whose curvature κ is
  computed below, so the organ visibly bends as time runs. Auxin is shown as ~60 orange
  `particles` inside each organ; their density on the left/right (or upper/lower) half follows
  the auxin share f. A yellow emissive sphere (the light, «ضوء») sits on a circle of radius 7
  around the seedling at angle `light` from the vertical, with 3 pale-yellow arrows (rays)
  pointing at the stem. A white arrow «الجاذبية الأرضية» points down beside the seed. In
  «بادرة أفقية» mode the whole seedling starts horizontal (stem and root along +x / −x), as in
  fig. 1 (seed in a glass tube).
* **Model (qualitative, from the book's text):**
  * share of auxin on the side away from the stimulus: `f = 0.5 + 0.3*s` where the stimulus
    strength `s = sin(light*deg)` for light (mode 1) or `s = 1` for gravity when the organ is
    horizontal (mode 2); in mode 0 (light from above) `s = 0`.
  * stem (auxin promotes elongation): elongation of shaded/lower side `g1 = k*A*f`, other
    side `g2 = k*A*(1−f)`; bending rate `κs = (g1 − g2)/w` → stem curves **toward** the light /
    **upward** (negative geotropism).
  * root (the same auxin concentration inhibits): `g1 = k*(1 − c*A*f)`, `g2 = k*(1 − c*A*(1−f))`
    → lower side grows less → root curves **downward** (positive geotropism).
  * bend angle after time t: `θ(t) = clamp(κ*L*(1 − exp(−t/T6)), 0, 90°)` with a time constant `T6 = 6` s,
    `k = 1`, `c = 0.6`, `w = 0.25`. Loop every 14 s.
* **Sliders / toggles:** `mode` choice: «ضوء من أعلى» (0), «ضوء جانبي» (1), «بادرة أفقية» (2);
  `light` زاوية الضوء 0–90° (step 5, default 90; used in mode 1); `A` تركيز الأوكسينات
  0.5–1.5 (relative, default 1); toggle `labels` الأسماء.
* **Readouts:** «الأوكسينات في الجانب البعيد عن المؤثر» = `100*f` %, «الأوكسينات في الجانب
  القريب» = `100*(1−f)` %, «انحناء الساق» θs (°), «انحناء الجذر» θr (°).
* **Guided tour:**
  1. «الشكل (٢): نبات على النافذة» — mode 1, light 90, highlight the light and stem. Text:
     «يسقط الضوء على الساق من جانب واحد، فتتركز الأوكسينات في الجانب البعيد عن الضوء.»
  2. «استطالة غير متساوية» — highlight the auxin particles. Text: «تستطيل خلايا الجانب
     المظلل بمعدل أعلى من الجانب المضاء، فينحني النبات نحو الضوء: الساق موجبة الانتحاء
     الضوئي.»
  3. «الشكل (١): بذرة نبتت أفقياً» — mode 2. Text: «بفعل الجاذبية تتركز الأوكسينات في
     الجانب السفلي من الجذر والساق.»
  4. «تركيز واحد وأثران متعاكسان» — highlight root and stem. Text: «زيادة الأوكسينات في
     الجانب السفلي تثبط استطالة خلايا الجذر فينحني إلى أسفل (موجب الانتحاء الأرضي)، وتنشط
     استطالة خلايا الساق فتنحني إلى أعلى (سالبة الانتحاء الأرضي).»
  5. «لماذا تُلقى البذور عشوائياً؟» — mode 2, then rotate the seed (camera step). Text: «مهما
     كان وضع البذرة يتجه الجذر إلى أسفل والساق إلى أعلى.» (answers تقويم الوحدة س١).

## 2. `scenes/u2-hormone-receptors.json` — كيف يؤثر الهرمون في الخلية الهدف؟

* **Lesson / page:** u2l3, PDF page 44 (figs. 5‑أ and 5‑ب; text on page 43).
* **What it shows:** a target cell cut open: a translucent pink hemisphere shell (radius 4,
  `opacity` 0.35) for the cell membrane with a thin darker rim (phospholipid layer), a violet
  sphere (radius 1.3) for the nucleus with a darker opening (nuclear pore), a small red
  ribosome near the nucleus. On the membrane: a purple **receptor protein** (cone + cup) with
  a small green «G» sphere and a violet **أدنيل سايكليز** blob next to it. Inside the
  cytoplasm: a second purple cup = **cytoplasmic receptor** (for steroids).
  * Peptide path (fig. 5‑أ, numbered 1–7 with `text` labels ①…⑦): blue hormone spheres
    («رسول أول») arrive from outside (t 0–2 s) and dock on the membrane receptor (①);
    G lights up (②); orange ATP spheres flow into adenylyl cyclase (③④) and leave as red
    **CAMP** spheres («رسول ثانٍ», ⑤) whose number grows ×10 per bound hormone
    (amplification); they light up an enzyme ring («ينشط أنزيماً معيناً», ⑥) then a second
    ring («ينشط أنزيمات أخرى»); grey «مادة متفاعلة» spheres turn green «مادة ناتجة» (⑦).
  * Steroid path (fig. 5‑ب): a yellow «S» sphere passes **through** the membrane (no
    surface receptor needed), binds the cytoplasmic receptor (complex = yellow+purple), the
    complex moves into the nucleus and touches a chromosome (blue `tube` coil); a green
    `tube` «mRNA» grows out to the ribosome; a purple «بروتين» blob grows (`scale` with time).
* **Model / timing:** `phase = floor(t/2)` (0…6) drives visibility and positions; bound
  hormones `B = min(H, R)`; second messengers `cAMP = 10*B`; activated enzymes `E = 10*cAMP`
  (readout shows the amplification); protein amount `P = clamp((t − 8)/4, 0, 1)*B`.
  If `R = 0` nothing binds and no response appears (target-cell specificity).
* **Sliders / toggles:** `kind` choice: «هرمون ببتيدي» / «هرمون ستيرويدي»; `H` عدد جزيئات
  الهرمون 1–8 (default 3); `R` عدد المستقبلات في الخلية 0–8 (default 4); `speed` 0.5–2.
* **Readouts:** «الهرمونات المرتبطة» B; «جزيئات الرسول الثاني CAMP» (peptide only);
  «الأنزيمات المنشطة»; «كمية البروتين الناتج» (steroid only, %).
* **Guided tour:**
  1. «الرسول الأول» — kind peptide, time 0, highlight receptor. Text: «يرتبط الهرمون الببتيدي
     بمستقبل بروتيني على سطح غشاء الخلية؛ فهو لا يدخل الخلية.»
  2. «الرسول الثاني» — time 4. Text: «ينشط الارتباط أنزيم أدنيل سايكليز الذي يحول ATP إلى
     Cyclic AMP (الرسول الثاني)، فتستجيب الخلية للهرمون.»
  3. «الهرمون الستيرويدي» — kind steroid. Text: «الهرمونات الستيرويدية مشتقة من الكولستيرول
     فتنفذ عبر الغشاء وترتبط بمستقبل في السيتوبلازم.»
  4. «مثال الكتاب: التستوستيرون» — kind steroid, time 10. Text: «يدخل معقد الهرمون والمستقبل
     إلى النواة فيحفز الجين الخاص ببناء بروتين العضلات، وهي من الصفات الجنسية الثانوية في
     سن البلوغ.»
  5. «لا مستقبل = لا استجابة» — R = 0. Text: «لماذا تستجيب الغدة الدرقية لهرمون TSH دون
     غيره؟ لأن الهرمون لا يؤثر إلا في الخلايا التي تملك مستقبلات خاصة به.»

## 3. `scenes/u2-glucose-feedback.json` — التغذية الراجعة لمستوى الجلوكوز

* **Lesson / page:** u2l3, PDF page 45 (fig. 6; table 4 on page 53; diabetes on page 55).
* **What it shows:** the see-saw of fig. 6 in 3D: a brown plank (box 6 × 0.2 × 1.2) on a
  black triangular prism, tilting by `tilt = clamp((G − 90)/60, −1, 1)*20°` (left side down =
  «ارتفاع»، right side down = «انخفاض»); a `text` on it «الاتزان الداخلي: ٩٠ ملليجرام / ١٠٠ مل».
  Left: a yellow pancreas (elongated ellipsoid) with a cluster of blue spheres «خلايا بيتا»
  and orange spheres «خلايا ألفا». Right: a red liver (flattened ellipsoid) with a stack of
  small white cubes = glycogen (count grows with stored glycogen), and a block of pink cells
  «معظم خلايا الجسم». A red `tube` loop = blood vessel connecting pancreas → liver → cells;
  white dots in it = glucose (`particles`, count ∝ G). Blue insulin particles flow when I is
  high; orange glucagon particles flow to the liver when Gn is high. A `plot` panel
  (size 6 × 3) above shows G(t) (red) and the line y = 90 (grey), x from 0 to 20 s
  (= «ساعات» in the story), y from 40 to 260.
* **Model (closed form, so no ODE is needed):** event at t0 = 2 s.
  * effectiveness `eff = beta*sens` (β-cell function × receptor sensitivity), clamped ≥ 0.05.
  * meal: `s1 = max(0, t − t0)/tg`, `tg = 1.5 + 4*(1 − eff)` (do **not** name these `u`/`tau`:
    reserved), `G = 90 + (carbs*0.8/(0.3 + 0.7*eff))*s1*exp(1 − s1)`; for eff < 0.3 add a persistent offset
    `+ 80*(0.3 − eff)/0.3` (diabetes: glucose stays high, «يخرج مع البول» readout when G > 180).
  * fasting / effort: `G = 90 − 35*s1*exp(1 − s1)*(1 − 0.8*glucagonOK)`.
  * insulin `I = beta*max(0, G − 90)/40`; glucagon `Gn = max(0, 90 − G)/20` (relative units).
* **Sliders / toggles:** `event` choice: «وجبة غنية بالكربوهيدرات» / «صيام أو مجهود»;
  `carbs` كمية الكربوهيدرات 20–150 جم (default 75); `beta` كفاءة خلايا بيتا 0–1 (default 1);
  `sens` مستقبلات الأنسولين على الخلايا 0–1 (default 1); toggle `glucagonOK` خلايا ألفا تعمل.
* **Readouts:** «جلوكوز الدم» G (ملليجرام / ١٠٠ مل, 0 d.p.), «الأنسولين» I, «الجلوكاجون» Gn,
  «الانحراف عن نقطة التوازن» G − 90, «سكر في البول» = G > 180 ? 1 : 0.
* **Guided tour:**
  1. «نقطة التوازن» — t = 0. Text: «نسبة الجلوكوز الطبيعية في الدم ٩٠ ملليجرام / ١٠٠ مل؛ أي
     ارتفاع أو انخفاض عنها يُعد عدم توازن.» (fig. 6)
  2. «بعد الوجبة» — event meal, carbs 75, playing. Text: «يرتفع الجلوكوز فتنشط خلايا بيتا
     ويتحرر الأنسولين، فيدخل الجلوكوز إلى الخلايا ويحوله الكبد إلى جلايكوجين.»
  3. «في الصيام» — event fasting. Text: «ينخفض الجلوكوز فتحفَّز خلايا ألفا ويتحرر الجلوكاجون
     إلى الكبد فيحول الجلايكوجين المخزن ويطلق الجلوكوز إلى الدم.»
  4. «تلف خلايا β» — beta 0.1. Text: «يصاب الإنسان بمرض السكر إذا تلفت خلايا β؛ يبقى الجلوكوز
     مرتفعاً ويخرج مع البول، ويعالج بحقن الأنسولين.»
  5. «نقص المستقبلات» — beta 1, sens 0.15. Text: «قد يحدث المرض رغم توافر الأنسولين في الدم
     إذا نقصت مستقبلاته على الخلايا.»

## 4. `scenes/u2-endocrine-map.json` — خريطة الغدد الصماء في الجسم

* **Lesson / page:** u2l3, PDF page 46 (fig. 7, table 2; details on pages 47–54).
* **What it shows:** a translucent human figure built from primitives (`opacity` 0.25,
  skin colour): head sphere (r 0.9, y 7.2), neck cylinder, torso (cylinder r 1.6, h 4.5, y 4),
  pelvis, arms and legs as cylinders. Inside, coloured glands at their real positions, each with
  `label` and tap-`info` (gland, location from table 2, hormones and functions from the
  lesson):
  * النخامية: small pink sphere (r 0.12) at the base of the brain (y 7.0), under an orange
    «تحت المهاد» sphere;
  * الدرقية: red butterfly of two ellipsoids joined by a thin bar in front of the windpipe
    (white cylinder «القصبة الهوائية»), y 6.0;
  * الجاردرقية: four tiny yellow spheres behind the thyroid (visible when the camera goes
    behind);
  * الكظريتان: two orange cones on top of two dark-red kidney ellipsoids (y 3.6);
  * البنكرياس (جزر لانجرهانز): yellow elongated ellipsoid behind the stomach (y 3.9);
  * غدد القناة الهضمية: highlighted patches on a pink stomach and a tube intestine;
  * المناسل: testes (two small spheres) or ovaries (two small ellipsoids) by the `sex` toggle;
  * المشيمة: a disc inside a uterus, visible only when `pregnant` = 1 and sex = female.
  Optional purple arrows from the pituitary to the thyroid (TSH), adrenal cortex (ACTH),
  gonads (FSH, LH/ICSH), breasts (البرولاكتين) and long bones (STH), and from the posterior
  lobe to the kidneys (ADH) and uterus (الأوكسيتوسين).
* **Sliders / toggles:** `sex` choice «ذكر» / «أنثى»; toggle `pregnant` أثناء الحمل; toggle
  `control` أسهم سيطرة النخامية; toggle `labels`.
* **Readouts:** «عدد الغدد الظاهرة» (count of visible glands) — optional.
* **Guided tour:**
  1. «الجدول (٢)» — all labels on. Text: «الغدد الصماء منتشرة في الجسم: غدد كاملة كالدرقية
     والنخامية، أو نسيج في عضو كالمعدة والأمعاء، أو نسيج داخل غدة قنوية كالبنكرياس.»
  2. «ملكة الغدد» — control = 1, highlight pituitary and arrows. Text: «تسيطر النخامية على
     معظم الغدد الصماء بهرمونات حافزة: TSH للدرقية، و ACTH لقشرة الكظرية، و FSH و LH للمناسل.»
  3. «الدرقية وجاراتها» — camera behind the neck. Text: «الجاردرقية أربعة فصوص صغيرة على السطح
     الخلفي للغدة الدرقية تفرز الباراثورمون الذي ينظم الكالسيوم.»
  4. «فوق الكلية والبنكرياس» — highlight adrenals and pancreas. Text: «الكظرية: قشرة ونخاع
     لكل منهما هرموناته؛ والبنكرياس غدة قنوية وصماء في الوقت نفسه.»
  5. «المناسل والمشيمة» — sex female, pregnant 1. Text: «المبيض يفرز الإستروجين والبروجسترون،
     والمشيمة تفرز البروجسترون داخل الرحم أثناء الحمل.»

## 5. `scenes/u2-hypothalamus-pituitary.json` — تحت المهاد والغدة النخامية

* **Lesson / page:** u2l3, PDF page 48 (figs. 8 and 9, table 3; thyroid page 50; goitre page 54).
* **What it shows:** a sagittal half-brain (cream half-ellipsoid, `opacity` 0.4) with an
  orange «تحت المهاد» region; below it the pituitary on a stalk (`tube`): a large light
  «الفص الأمامي» sphere and a green «الفص الخلفي» sphere. Two neuron groups in the
  hypothalamus: group 1 = three white `tube` axons running down the stalk into the posterior
  lobe (white flashes travel along them = nerve impulses; green granules = hormone);
  group 2 = short axons ending on a red capillary `tube` (portal vessel) that runs to the
  anterior lobe carrying small purple spheres «هرمونات الإطلاق». Outputs leave through a red
  vein: ADH (cyan spheres) to a kidney ellipsoid with tubules; oxytocin (pink spheres) to a
  uterus shape and a breast with milk ducts (white `particles` flow out = milk); TSH (blue
  spheres) from the anterior lobe to a thyroid butterfly in the neck, which releases thyroxine
  (yellow spheres). The thyroid `scale` grows when iodine is low (goitre).
* **Model:** `ADH = clamp(dehydration/100, 0, 1)`; «حجم البول» = `1.5*(1 − 0.8*ADH)` لتر/يوم
  (illustrative); `OXY = suckling` (toggle, impulses run along group‑1 axons first, then the
  hormone, delay 1.5 s); thyroxine output `T4 = TSH*min(1, iodine/100)`; thyroid scale
  `1 + 0.7*TSH*(1 − min(1, iodine/100))` (low iodine → more stimulation → enlargement).
* **Sliders / toggles:** `dehydration` نقص ماء الجسم 0–100 % (default 20); toggle `suckling`
  مص الطفل للثدي; toggle `TSH` الهرمون الحافز للدرقية (default 1); `iodine` اليود في الغذاء
  0–150 % of need (default 100).
* **Readouts:** «مستوى ADH» (relative), «حجم البول» (لتر/يوم), «إطلاق الحليب» (0/1),
  «إنتاج الثيروكسين» (%), «حجم الغدة الدرقية» (×).
* **Guided tour:**
  1. «مجموعتان من الخلايا العصبية الفارزة» — highlight both groups. Text: «تصل محاور
     المجموعة الأولى إلى الفص الخلفي، وتفرز المجموعة الثانية هرمونات الإطلاق التي تصل
     بالدم إلى الفص الأمامي.»
  2. «الهرمون المضاد للتبول» — dehydration 80. Text: «عند نقص ماء الجسم يزداد ADH فيعاد
     امتصاص الماء في الأنابيب الكلوية ويقل حجم البول.»
  3. «مثال الكتاب: مص الطفل لثدي أمه» — suckling 1. Text: «تتولد إشارات عصبية ترسل إلى تحت
     المهاد فيُفرز الأوكسيتوسين الذي يطلق الحليب: علاقة وظيفية بين التنظيم العصبي والهرموني.»
  4. «الفص الأمامي والدرقية» — highlight TSH path. Text: «يحفز TSH الغدة الدرقية على إنتاج
     الثيروكسين وتجميع اليود.»
  5. «نقص اليود» — iodine 20. Text: «يقل الثيروكسين لأن اليود يدخل في تركيبه بنسبة ٦٥٪،
     فتتضخم الغدة الدرقية (التضخم الدرقي) — وتكون الوقاية بإضافة اليود إلى ملح الطعام.»

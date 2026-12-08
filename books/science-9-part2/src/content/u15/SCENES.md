# Unit 15 — 3D scene proposals (QScene)

Three interactive scenes for «رعاية الأمومة والطفولة». This is a sensitive unit, so the scenes are
schematic and clinical: food on a plate, a microscopic view of antibodies and germs, and a timeline.
No human bodies or reproductive anatomy are shown. A `scene3d` placeholder block (`origin: "added"`)
is already in each lesson at the place given below. Labels, readouts and the tour are in Arabic;
accents use the unit colour `#2E7D4F`. All content comes from the book's text; nothing beyond it.

---

## 1. `scenes/u15-balanced-meal.json` — الوجبة المتوازنة للأم الحامل

* **Lesson / page:** u15l1, PDF page 130 (نشاط (١), figure 1 p.129, جدول (١) and the box on p.130).
* **What it shows:** a large round plate (`cylinder`, flat, white) divided into three coloured sectors
  (three `cylinder` sectors with `arc`/`thetaLength` or three wedge-shaped `box` groups):
  * «مجموعة البناء والنمو» (red `#C8553D`): small models of a fish, an egg, a glass of milk, a chicken leg,
    peanuts (simple spheres/cylinders with labels).
  * «مجموعة الطاقة» (golden `#E3A33B`): bread loaf, corn cob, potato, a honey jar, an oil bottle.
  * «مجموعة الحماية والوقاية» (green `#3FA34D`): orange, tomato, carrot, banana, grapes, lettuce.
  * The height (pile) of each sector grows with its slider (`scale` on y).
  * Four small icon cards float above the plate: «المواد البروتينية — لتكوين الجنين»، «المواد النشوية —
    الطاقة»، «الفيتامينات — النمو والوقاية»، «الأملاح المعدنية — العظام والدم»; each card lights up
    (emissive) when its food group's share is adequate.
  * A balance gauge (`torus` arc with a needle `arrow`) shows how balanced the meal is.
* **Rules:** shares `p1, p2, p3` (sliders, 0–10 portions each). `total = p1+p2+p3`;
  `balance = 1 - (abs(p1/total-1/3)+abs(p2/total-1/3)+abs(p3/total-1/3))*1.5` clamped 0–1
  (a simple "all three groups present in similar amounts" score, not a nutritional model). Card
  "proteins" lights when `p1 ≥ 2`, "starches" when `p2 ≥ 2`, "vitamins" and "minerals" when `p3 ≥ 2`.
* **Controls:** sliders «البناء والنمو» 0–10 (3), «الطاقة» 0–10 (3), «الحماية والوقاية» 0–10 (3).
* **Readouts:** «توازن الوجبة» (٪), and a text readout naming the missing group when one is 0.
* **Guided tour:**
  1. «المجموعات الثلاث» — highlight each sector in turn with its foods from figure 1.
  2. «جدول (١) من الكتاب» — the cards show the four nutrients and their uses (box p.130).
  3. «وجبة غير متوازنة»: p1 = 0, p2 = 8, p3 = 1 — «ينقص البروتين الضروري لتكوين الجنين.»
  4. «الوجبة المتوازنة»: all = 3 — «تحتاج الأم الحامل إلى وجبات غذائية متوازنة للحفاظ على صحتها وصحة الجنين.»

## 2. `scenes/u15-colostrum-protection.json` — كيف يحمي حليب الأم الرضيع؟

* **Lesson / page:** u15l2, PDF page 133 (the box on اللبأ p.133 and the box on p.134).
* **What it shows:** a schematic microscopic "field" (dark blue background, `grid` off):
  * Germs: green rod and sphere shapes (`particles` with `shape: sphere`, count `g`) drifting slowly.
  * Antibodies from mother's milk: small yellow Y-shaped objects (three `rod`s in a `repeat`) that
    move towards nearby germs and stick to them; a stuck germ turns grey and stops (neutralised).
  * Mode toggle «رضاعة طبيعية / رضاعة صناعية». In the bottle mode there are no antibodies; a bottle
    icon at the edge adds new germs when «زجاجة غير نظيفة» is on.
  * A shield outline around a "baby" icon (a simple rounded shape, not anatomical) glows when active
    germs are few.
* **Rules:** antibodies `a = breast ? 30 : 0`; new germs per second from the bottle
  `src = (!breast && dirty) ? 2 : 0`; each antibody neutralises one germ within reach (distance < 0.3)
  per 2 s; readouts count active germs `G` (start 20). Purely illustrative.
* **Controls:** choice «نوع الرضاعة» (طبيعية / صناعية); toggle «زجاجة غير نظيفة» (only in bottle mode);
  toggle «اللبأ (الأيام الثلاثة الأولى)» that doubles the antibody count `a` in breast mode.
* **Readouts:** «الجراثيم النشطة», «الأجسام المضادة».
* **Guided tour:**
  1. «اللبأ» — «سائل رقيق يميل إلى الاصفرار يفرز في الأيام الثلاثة الأولى، غني بمناعة طبيعية.»
  2. «الأجسام المضادة تعمل» — breast mode: germs are neutralised one by one.
  3. «الرضاعة الصناعية» — no antibodies: the germs stay active.
  4. «زجاجة غير نظيفة» (from the book p.134) — new germs arrive: «يصاب الطفل بالإسهال نتيجة استخدام
     الزجاجات غير النظيفة والحلمات القذرة.»

## 3. `scenes/u15-birth-spacing.json` — المباعدة بين الولادات

* **Lesson / page:** u15l3, PDF page 135 (نشاط (١): the verse of البقرة ٢٣٣ and the calculation
  «سنتان + تسعة أشهر»).
* **What it shows:** a long horizontal timeline (a `box` bar) marked in months (0–48) with year ticks.
  * A green segment «الرضاعة الطبيعية» from month 0 to `L` (slider), then an orange segment «الحمل
    بالطفل الثاني» of 9 months.
  * Two simple child markers (a large and a small sphere with labels «الطفل الأول», «الطفل الثاني») at
    month 0 and at month `L + 9`; a double-headed `arrow` between them labelled with the gap.
  * A small 3D calendar of stacked month tiles above the bar that fills as the animation runs.
* **Rules:** `gap = L + 9` months; `years = floor(gap/12)`, `months = gap - 12*years`.
* **Controls:** slider `L` «مدة الرضاعة الطبيعية» 0–24 months (24), step 1; play/pause.
* **Readouts:** «الفارق بين الطفلين» (شهراً), «بالسنوات والأشهر» (e.g. «٢ سنة و٩ أشهر»).
* **Guided tour:**
  1. «حولين كاملين» — L = 24: «حددت الآية فترة سنتين لرضاعة الطفل.»
  2. «الحساب من الكتاب» — show 24 + 9 = 33 months = سنتان وتسعة أشهر.
  3. «رضاعة أقصر» — L = 6: «يقل الفارق إلى ١٥ شهراً.»
  4. «لماذا المباعدة؟» — «حتى تتمكن الأم من إعطاء كل طفل حقه من الرعاية والحنان.»

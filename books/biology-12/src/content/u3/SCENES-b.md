# Unit 3 (part B) — 3D scene proposals (QScene) — «التكاثر الجنسي في الحيوانات»

Part B covers lesson u3l4 (PDF pages 75–88, printed ٧٩–٩٢) and the unit review (PDF 89–91).
Three scenes are proposed; a `scene3d` placeholder block (`origin: "added"`) is already in
`content/u3/l4.json` at the place given below. Labels, readouts and tour texts are in Arabic.

Colour code shared by the three scenes (it matches part A where it can, so the student recognises
ploidy everywhere): **haploid (n) = green `#3FA34D`**, **diploid (2n) = orange `#E08A2B`**; male line
(sperm, spermatocytes) = lapis `#4C7BD9`; female line (oocytes, ovum, follicle) = pomegranate/pink
`#C0453F`/`#E58FA8`; chromosomes are short `rod`s (two homologous pairs as in the book's simplified
drawings: pair 1 saffron `#E3A33B`, pair 2 turquoise `#2FA39A`); background `#0E1626`; neutral tissue
gypsum `#FFF6E6`. Every scene says in its `description` that sizes are not to scale.

The lesson has no numeric worked examples. Each tour therefore contains one step that reproduces the
book's own numbers: the book's simplification «اختصرت عدد الكروموسومات في الإنسان (٤٦) إلى (٤)»
(scene 1), the 28-day cycle with ovulation in mid-cycle, the corpus luteum shrinking on day ٢٤ and
menstruation lasting (٣–٥) days (scene 2), and fertilisation in the first third of the Fallopian tube,
a 16-cell morula on day ٣ and implantation on day ٦ (scene 3).

---

## 1. `scenes/u3-gametogenesis.json` — تكوين الحيوانات المنوية وتكوين البويضات

* **Lesson / page:** u3l4, PDF pages 79–82 (spermatogenesis table p.79, oogenesis fig. 20 and
  table (٦) p.82). Placeholder after جدول (٦) on p.82.
* **Why 3D/interactive:** on paper the two processes are two separate tables; the student does not
  *see* that the same meiosis gives four equal sperm in the male but one large ovum and small polar
  bodies in the female, nor how the chromosome number halves exactly at the first meiotic division.
* **Objects (two lanes side by side, time flows downward):**
  * Left lane «تكوين الحيوانات المنوية» (x = −3), right lane «تكوين البويضات» (x = +3); lane titles
    as `text`. Thin vertical stage bands (`plane`, opacity 0.08) with labels on the far left:
    «التضاعف»، «النمو»، «النضج» (the book's stage names, p.79).
  * Cells are spheres; each cell has a translucent membrane (opacity 0.35) and inside it chromosome
    `rod`s (length 0.25, radius 0.03): diploid cells show 4 rods (2 pairs), haploid cells 2 rods
    (one of each pair). Cell colour = ploidy colour (orange 2n, green n).
  * Left lane chain: primordial germ cell (r 0.35) → spermatogonium (r 0.35, with a small curved
    arrow «انقسام متساوٍ» back to itself) → primary spermatocyte (r 0.45) → 2 secondary spermatocytes
    (r 0.32) → 4 spermatids (r 0.22) → 4 sperm (head = ellipsoid 0.12 × 0.2, midpiece = short
    orange-brown `rod`, tail = `curve` with `y` wave `0.05*sin(10*u - 6*t)` so the tails beat).
  * Right lane chain: primordial germ cell → oogonium → primary oocyte (r 0.55) → secondary oocyte
    (r 0.6, large) + first polar body (r 0.15) → mature ovum (r 0.6) + second polar body (r 0.12);
    optional toggle: the first polar body divides into two (the book: «وقد ينقسم الجسم القطبي الأول
    إلى جسمين قطبيين»). A small yellow sperm (from the left lane colour) touches the secondary oocyte
    before the second division, with a label «الإخصاب».
  * Division arrows between rows (`arrow`, white) labelled «منصف أول» / «منصف ثانٍ» / «انقسام متساوٍ».
* **Driving rules:**
  * `stage` (choice 1–6): 1 primordial cells, 2 mother cells (multiplication by mitosis), 3 growth
    (primary cell), 4 after meiosis I, 5 after meiosis II, 6 differentiation (spermatids → sperm;
    ovum only). Cells of rows `> stage` are hidden (`visible: "stage >= k"`); the newest row pulses
    (`scale: "1 + 0.05*sin(4*t)"`).
  * Ploidy of the newest row: `ploidy = stage <= 3 ? 2 : 1`.
  * Chromosome counts shown: `realCount = toggle real ? (ploidy == 2 ? 46 : 23) : (ploidy == 2 ? 4 : 2)`.
  * Gametes per primary cell: male `stage >= 5 ? 4 : (stage == 4 ? 2 : 1)`; female
    `stage >= 5 ? 1 : 1` (always one functional cell; polar bodies counted separately:
    `polar = stage == 4 ? 1 : (stage >= 5 ? (split ? 3 : 2) : 0)`).
  * During meiosis I the 2 pairs line up in the middle of the dividing cell (rods move with
    `lerp`), then one rod of each pair goes to each daughter (show this with a short animation driven
    by `fract(t/4)` while `stage == 4`).
* **Sliders / toggles:** `stage` (choice, labels «١ خلايا تناسلية أصلية»، «٢ التضاعف»، «٣ النمو»،
  «٤ المنصف الأول»، «٥ المنصف الثاني»، «٦ التمايز»); toggle `real` «العدد الحقيقي للكروموسومات في
  الإنسان»; toggle `split` «انقسام الجسم القطبي الأول»; toggle `lanes` choice «كلاهما / الذكر / الأنثى».
* **Readouts:** «عدد الكروموسومات في الخلية الأحدث» = `realCount`; «حيوانات منوية من خلية منوية
  ابتدائية واحدة» = male count; «بويضات ناضجة من خلية بيضية أولية واحدة» = 1; «أجسام قطبية» = `polar`.
* **Guided tour:**
  1. «التضاعف» — stage 2. «تتمايز الخلايا التناسلية الأصلية لتنتج الخلايا المنوية الأم في الخصية
     والخلايا البيضية الأم في المبيض، وتتكاثر بالانقسام المتساوي (2n).»
  2. «النمو» — stage 3, highlight both primary cells. «تنمو الخلية فتصبح خلية منوية ابتدائية أو خلية
     بيضية أولية (ابتدائية)؛ لاحظ أن الخلية البيضية أكبر بكثير.»
  3. «المنصف الأول: نصف العدد» — stage 4, `real` = 0. «من الكتاب: اختُصر عدد الكروموسومات في الإنسان
     (٤٦) إلى (٤) للتبسيط. انظر: الخلية (2n) فيها ٤ كروموسومات، وكل خلية ناتجة فيها ٢ فقط (n).
     فعّل "العدد الحقيقي" لترى ٤٦ ← ٢٣.» (params `real`: 0 then the student toggles.)
  4. «المنصف الثاني» — stage 5, highlight right lane. «في الذكر تنتج أربع طلائع منوية متساوية، أما
     في الأنثى فتنتج بويضة ناضجة واحدة كبيرة وجسم قطبي ثانٍ صغير، ولا يكتمل هذا الانقسام إلا عند
     الإخصاب.»
  5. «التمايز» — stage 6. «تتحول الطلائع المنوية إلى حيوانات منوية لها رأس وقطعة وسطى وذيل؛ فمن خلية
     منوية ابتدائية واحدة: ٤ حيوانات منوية، ومن خلية بيضية أولية واحدة: بويضة واحدة.»
* **Legend:** 2n (orange), n (green), male line, female line, chromosome pairs.

---

## 2. `scenes/u3-menstrual-cycle.json` — دورة الحيض: الهرمونات والمبيض والرحم

* **Lesson / page:** u3l4, PDF pages 83–84 (fig. 21, «دورة المبيض», «دورة الرحم»), review question
  ٧ on p.90. Placeholder right after الشكل (٢١) on p.83.
* **Why 3D/interactive:** fig. 21 stacks four graphs on one time axis; students struggle to read
  vertically «what is happening on day d». A single day slider that moves a cursor through all
  graphs while the ovary and the uterine lining change in 3D makes the cause–effect chain visible
  (FSH → follicle → estrogen → LH surge → ovulation → corpus luteum → progesterone → lining → fall
  of hormones → menstruation).
* **Objects:**
  * Upper half: a `plot` panel (size [6, 2.6]) «تركيز الهرمونات» with x = day [0, 28], y [0, 11],
    four functions (book colours of fig. 21 are black/pink; use LH `#FFF6E6`, FSH `#E58FA8`,
    estrogen `#E3A33B`, progesterone `#4C7BD9`) and `marker: {x: "d"}` on LH. Under it a thin bar
    of three coloured segments «طور الحوصلة» (0–13)، «طور الإباضة» (13–15)، «طور الجسم الأصفر»
    (15–28), and a second bar «طور الطمث» (0–5)، «طور نمو بطانة الرحم» (5–14)، «طور إفرازي» (14–28),
    exactly the bands of fig. 21. A vertical `line` at x = d crosses both bars.
  * Lower left: the **ovary** (ellipsoid, sphere r 1 scaled [1.4, 0.9, 0.9], pink, opacity 0.35)
    with: 3 small primary follicles (r 0.08); the **growing follicle** (sphere radius `Rf`, pink,
    opacity 0.5) containing the oocyte (sphere r 0.07, pink) and a fluid cavity; at ovulation the
    follicle surface opens and the oocyte (with a halo = corona radiata, `particles` 40 dots) moves out
    toward a short `tube` = the fimbriae of the Fallopian tube; then the **corpus luteum** (sphere radius
    `Rcl`, saffron) grows in its place and shrinks if there is no pregnancy.
  * Lower right: a block of **uterine lining** (`box` 2.5 × `Th` × 1.2 on a muscle base box,
    pomegranate), with 8 spiral arteries (`curve`s) whose height follows `Th`; during menstruation
    red `particles` (60) fall from the lining (visible when `d < 5`).
* **Driving rules (fit to fig. 21, checked in Python: LH peak d = 14, estrogen peaks d = 13 and
  d = 21, progesterone peak ≈ d 21.5):**
  * `d` = day (param, or animated: `d = mod(t*speed, 28)` when `play` = 1).
  * `LH = 1 + 9*exp(-((d-14)/0.9)^2)`;
    `FSH = 2 + 1.2*exp(-((d-4)/4)^2) + 2.5*exp(-((d-14)/0.8)^2) - 0.6*smoothstep(15,20,d)`;
    `E = 1 + 5*exp(-((d-13)/2.5)^2) + 2.5*exp(-((d-21)/3)^2)`;
    `P = preg ? (d < 14 ? 0.3 : 0.3 + 6*smoothstep(14,21.5,d)) : 0.3 + 6*exp(-((d-21.5)/3)^2)`.
    With `preg` = 1, after d = 15 FSH and LH stay at their base level (inhibited) and E stays high.
  * Follicle `Rf = d < 14 ? 0.1 + 0.45*smoothstep(1,13.5,d) : 0`; ovulation animation for
    14 ≤ d < 15; corpus luteum `Rcl = d >= 14 ? 0.45*smoothstep(14,16,d)*(1 - (1-preg)*smoothstep(22,25,d)) : 0`
    (it shrinks around day ٢٤, as the book says).
  * Lining `Th = d < 5 ? 1 - 0.8*smoothstep(0,5,d) : (d < 14 ? 0.2 + 0.4*smoothstep(5,14,d) : 0.6 + 0.4*smoothstep(14,22,d))`
    (values 1 → 0.2 during the 5 days of bleeding, back to 0.6 by day 14 and 1.0 by day 22; with
    `preg` = 1 the lining never sheds).
  * Status text (`text`, top): «طور الطمث» / «طور نمو بطانة الرحم» / «الإباضة» / «الطور الإفرازي» /
    «ضمور الجسم الأصفر» chosen from `d`; with `preg`: «حمل: يستمر الجسم الأصفر ويُثبَّط FSH وLH».
* **Sliders / toggles:** `d` «اليوم من الدورة» 0–28 step 0.5 (يوم); toggle `play` «تشغيل الدورة»;
  `speed` 0.5–4 يوم/ث; toggle `preg` «حدوث الإخصاب والحمل».
* **Readouts:** «اليوم» = `d` (0 digits); «الطور الحالي في المبيض»; «سمك بطانة الرحم (نسبي)» =
  `100*Th` (%); «الهرمون الأعلى تركيزاً الآن» (computed with nested `?:` over LH, FSH, E, P).
* **Guided tour:**
  1. «طور الحوصلة» — d = 7. «يحفز FSH نمو إحدى الحوصلات في المبيض حتى تصبح حوصلة جراف، وتفرز
     الحوصلة النامية الإستروجين؛ لاحظ ارتفاع منحنى الإستروجين ونمو بطانة الرحم.»
  2. «الإباضة» — d = 14, highlight the follicle and the LH curve. «الزيادة المفاجئة في LH في منتصف
     الدورة تفجّر حوصلة جراف فتخرج الخلية البيضية الثانوية نحو قناة فالوب.»
  3. «طور الجسم الأصفر» — d = 20. «تلتئم الحوصلة الخالية فتكوّن الجسم الأصفر الذي يفرز البروجسترون
     والإستروجين؛ فيزداد سمك بطانة الرحم وتغنى بالأوعية الدموية، ويُثبَّط FSH وLH فلا تنضج حوصلة
     جديدة.»
  4. «أرقام الكتاب: دورة طولها ٢٨ يوماً» — d = 24 then 28 → 3 (play on, speed 1). «إذا لم تخصب
     البويضة يضمر الجسم الأصفر في اليوم ٢٤ تقريباً، فينخفض البروجسترون وتنسلخ بطانة الرحم مع نزيف
     يستمر (٣–٥) أيام: طور الحيض، ثم تبدأ دورة جديدة.»
  5. «ماذا لو حدث الحمل؟» — `preg` = 1, d = 26. «يستمر الجسم الأصفر ويبقى البروجسترون مرتفعاً، فلا
     تنسلخ البطانة ولا تتكون بويضات جديدة في أثناء الحمل (سؤال التقويم ٢).»
* **Legend:** LH, FSH, estrogen, progesterone, follicle/oocyte, corpus luteum, uterine lining.

---

## 3. `scenes/u3-fertilization-implantation.json` — من الإباضة إلى الانغراس

* **Lesson / page:** u3l4, PDF pages 84–86 (fertilisation steps p.84–85, جدول (٧) p.85, figs. 22–24
  p.84/86). Placeholder after الشكل (٢٤) on p.86.
* **Why 3D/interactive:** fig. 23 squeezes a week of events and a 50-fold change of scale into one
  drawing. The scene follows the egg along the tube day by day, counts the cells, and can zoom into
  the moment of fertilisation (corona radiata → zona pellucida → fusion), so the student links the
  place, the day and the stage.
* **Objects:**
  * **Uterus and Fallopian tube**: uterus = `surface` of revolution (pear shape, pink `#E58FA8`,
    opacity 0.25, double sided); one Fallopian tube = `tube` along a curve from the uterine corner to
    the ovary (radius 0.12, opacity 0.35), ending in fimbriae (`repeat` of 8 short curves); **ovary**
    = ellipsoid near the fimbriae. A dashed tick on the tube at one third of its length (from the
    ovary end) labelled «الثلث الأول».
  * **Egg/embryo** moving along the tube: position `along(s)` where `s(d)` = path parameter
    (0 at the ovary, 1 at the uterine cavity), then into the uterine wall.
  * The embryo itself is a `repeat` of up to 16 small spheres (green until fertilisation, then orange
    = 2n) arranged by `cells`: 1 (sphere r 0.12), 2, 4, 8 (cube corners), 16 (two layers); after
    day 4 replaced by a **blastocyst**: hollow sphere (opacity 0.4) with an inner cell mass (cluster of
    6 spheres on one side) and a cavity; around it the zona pellucida (`sphere` wireframe, white).
  * **Sperm** (`particles`, 60, lapis) swimming from the uterus up the tube during 0 ≤ d < 0.6;
    one reaches the egg at s = 1/3.
  * **Zoom view** (choice `view` = «تكبير الإخصاب»): a large secondary oocyte (sphere r 1.2,
    pink) with zona pellucida (shell r 1.35, white, opacity 0.3) and corona radiata (`particles`
    80 orange dots on r 1.6–1.8); a sperm (head ellipsoid + midpiece + tail `curve`) advances
    through the four book steps: `fstep` 1 crosses the corona and reaches the zona (acrosome glows =
    enzymes), 2 membranes fuse and the zona turns opaque white (cortical reaction, «طبقة قاسية»), 3 the
    head enters, the tail stays outside and the second polar body appears, 4 the two nuclei (green
    spheres) move to the centre and fuse into one orange nucleus = اللاقحة.
* **Driving rules:**
  * `d` = day 0–7 (param or `d = min(7, t*0.5)` when playing).
  * Fertilisation at d = 0.5 at s = 1/3 (the book: «في الثلث الأول من قناة فالوب»).
  * `s = d < 0.5 ? (d/0.5)/3 : (d < 4 ? 1/3 + (2/3)*smoothstep(0.5, 4, d) : 1)`; for 4 ≤ d < 6 the
    blastocyst drifts in the uterine cavity; at d ≥ 6 it sinks into the lining (implantation).
  * Cell number (checked in Python): `cells = d < 1 ? 1 : min(16, 2^(1 + floor((d-1)*1.5)))`
    → 2 at day 1, 4 at ≈1.7, 8 at ≈2.4, **16 at day 3** (التوتة); blastocyst from d = 4.
  * Stage name: «إباضة» (d < 0.5)، «إخصاب» (0.5–1)، «تفلج» (1–3)، «توتة» (3–4)، «بلاستيولا» (4–6)،
    «انغراس» (≥ 6).
* **Sliders / toggles:** `d` «اليوم بعد الإباضة» 0–7 step 0.1 (يوم); toggle `play`; `view` choice
  «الرحلة كاملة» / «تكبير الإخصاب»; `fstep` 1–4 «خطوة الإخصاب» (only in the zoom view).
* **Readouts:** «اليوم» = `d` (1 digit); «عدد الخلايا» = `cells` (before the blastocyst); «المرحلة»;
  «العدد الكروموسومي للخلية» = `d >= 0.5 ? "2n = 46" : "n = 23"` (as two readouts or a text object).
* **Guided tour:**
  1. «الإباضة» — d = 0. «تخرج الخلية البيضية الثانوية من حوصلة جراف وتلتقطها زوائد قمع فالوب.»
  2. «أرقام الكتاب: أين ومتى؟» — d = 0.5, highlight the «الثلث الأول» tick. «يتم الإخصاب في الثلث
     الأول من قناة فالوب؛ وبعده تبدأ عملية التفلج: انقسامات متساوية (اليوم الأول).»
  3. «خطوات الإخصاب» — `view` = zoom, `fstep` 1→4. «١– يخترق الحيوان المنوي المنطقة الشعاعية بمساعدة
     إنزيمات الجسم القمي، ٢– يلتحم الغشاءان وتتكون طبقة قاسية تمنع دخول حيوان منوي آخر، ٣– يدخل الرأس
     ويتكون الجسم القطبي الثاني، ٤– تندمج النواتان فتتكون اللاقحة.»
  4. «التوتة في اليوم الثالث» — `view` = journey, d = 3. «كتلة من (١٦) خلية تسمى التوتة Morula؛ لاحظ
     أن حجمها الكلي لا يزيد كثيراً لأنها داخل الطبقة الشفافة.»
  5. «البلاستيولا والانغراس في اليوم السادس» — d = 6.5. «يتكون تجويف مملوء بسائل (البلاستيولا)،
     وتنغرس في بطانة الرحم؛ وتكوّن كتلتها الداخلية القرص الجنيني الذي يتميز إلى الطبقات الجنينية الثلاث.»
* **Legend:** n (green), 2n (orange), sperm, zona pellucida, corona radiata.

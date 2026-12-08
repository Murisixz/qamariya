# الوحدة التاسعة «تفاعلات العناصر والمركبات» — extraction notes

Book: science-9-part2 (PDF index = printed + 2). Unit PDF 9–31. This unit also carries the **front** duty (`content/front.json`).

**Page geometry:** the PDF pages of this book have a CropBox (487.8 × 687.6 pt at offset 56.4, 78.6) inside a 595 × 842 MediaBox. The page images used for reading show the whole MediaBox (with crop marks), so view-image fractions are not crop fractions. All manual crops were converted to `page.rect` (CropBox) fractions and rendered with pymupdf before use; the auto boxes in `figures.json` are in the same CropBox frame and were used where they hug a single figure.

## Lessons
| id | title | PDF pages | notes |
|---|---|---|---|
| u9l1 | أكاسيد العناصر | 10–14 | activities (١) burning metals (table 1 with one filled row) and (٢) burning sulfur (table 2); two warnings; boxes on metal and non-metal oxides; «اختبر نفسك» p14 |
| u9l2 | آثار ضارة للأكسدة | 15–18 | activities (١)–(٣); box on sodium/aluminium/iron; box of useful oxides (p17–18); «اختبر نفسك» p18; no figures |
| u9l3 | الكربون | 19–21 | activity (١) with figures ١–٣; crystal structures (figures ٤–٥); box on allotropy; «اختبر نفسك» p21 |
| u9l4 | غاز ثاني أكسيد الكربون | 22–24 | activities (١) preparation and (٢) properties (table 1 empty); «اختبر نفسك» p24 incl. «نشاط تقويمي» (figures ٤ and ٥ are used only as question images) |
| u9l5 | النفط | 25–28 | activities (١)–(٢); refinery; «مراحل تكرير النفط» with table 1; box; «اختبر نفسك» p28 |
| u9l6 | التلوث الناتج عن الصناعات الكيميائية | 29–30 | figures ١–٣; activities (١)–(٢); «اختبر نفسك» p30 |
| review | تقويم الوحدة | 31 | 7 questions → 12 items (`u9-r01`, `u9-r02a–c`, `u9-r03`, `u9-r04a–d`, `u9-r05`…`u9-r07`) |

Unit opener (PDF 9): the 5 unit questions → `unit.json` `objectives`; the rusted-truck photo → `image` (manual crop). No verse, so no `intro`.

**Questions inside activities / the running text** are transcribed as lists or activity steps and grouped into book questions of kind «سؤال في متن الدرس (نشاط n)», one model answer each. Activity observations are answered by the «ماذا يُتوقَّع أن تلاحظ/تجد؟» notes (with the book's empty tables filled in). l1 `اختبر نفسك` س٥ (three equations) → three open questions (q14–q16).

## Counts
* u9l1: 30 blocks, 2 figures, 16 book questions, 8 added.
* u9l2: 15 blocks, 0 figures, 11 book questions, 7 added, 1 scene.
* u9l3: 17 blocks, 5 figures, 8 book questions, 8 added, 1 scene.
* u9l4: 17 blocks, 3 figures in blocks (+2 question-only figures: شكل ٤ and شكل ٥ on p24), 8 book questions, 7 added, 1 scene.
* u9l5: 24 blocks, 4 figures, 8 book questions, 7 added, 1 scene.
* u9l6: 9 blocks, 3 figures, 5 book questions, 6 added.
* review: 12 book question items.
* Unit total: 112 blocks, 17 figures in blocks (+2 question-only figures + opener), 68 book questions, 43 added questions, 4 scene placeholders.

## Added content (origin: added)
* Expected-observation notes after every activity (l1 ١–٢ with balanced equations and filled tables; l2 ١–٣; l3 ١; l4 ١–٢ with the filled observation table; l5 ١–٢; l6 ١–٢).
* l1: a `definition` block for الأكسدة taken from the book's own box sentence.
* l2 p15: «للتوضيح» — rusting does release heat (slowly, so it is not felt) and needs both oxygen and water; the book says it is "not accompanied by any heat or light".
* l3 p20: «للتوضيح» — what isotopes are (the book asks «فما المقصود بالنظائر؟» without answering) and how they differ from allotropes; coal/coke are not pure carbon; newer allotropes; how ordinary (amorphous) carbon is obtained (lesson objective ٣ is not covered by the book's text).
* l4 p22: «للتوضيح» — CO₂ in air is now above 0.04 % (the book's 0.03 % is an older value).
* l4 p24: a `summary` callout with the properties of CO₂ and the three equations the book asks for (with water, lime water, NaOH).
* l5 p26: «تصحيح علمي وتنبيه» — methanol boils at about 65 °C, so heating "to no more than 50 °C" distils almost nothing; use 65–70 °C, a water bath, and supervision (methanol is toxic and flammable).

## Book questions answered with an assumption / notes
* **u9l1-q04 (rank metals by burning speed):** answered with the reactivity order Na > Ca > Mg > Fe (consistent with the lesson-2 box used by u9l2-g07); magnesium gives the brightest flame.
* **u9l1-q03, q10:** iron is answered with $4Fe + 3O_2 \rightarrow 2Fe_2O_3$ (the book names the product only «أكسيد الحديد»); q03 adds that burning iron wool mainly gives $Fe_3O_4$.
* **u9l3-q06 (rank by hardness):** answered الماس > الفحم الحجري > الفحم النباتي > الجرافيت (graphite taken as the softest, as it is used as a lubricant and in pencils); the book gives no values.
* **u9l3-q02, u9l4-q02, u9l5-q07, u9l6-q03:** the book asks but does not answer (uses of carbon forms; benefits/harms of CO₂; oil and energy; chemical industries in Yemen); answered from general knowledge.
* **u9l4-q07 (شكل ٥):** the photo is unclear; it is read as a family warming their hands round a brazier in a closed room (fits the next question on gases from burning wood). The answer discusses ventilation and CO/CO₂ danger.
* **u9l6-q02 (شكل ٣):** the factory's product is not stated; answered as soap/detergents or packaged food (any reasonable product accepted).
* **u9-r04c «يختلف الجرافيت والفحم في تركيبهما البلوري»:** answered true (graphite crystalline, charcoal non-crystalline).

## Errors / oddities in the book (kept as printed)
* p11: the symbolic equation to complete is printed «Mg + …… → 2MgO» (coefficient of Mg missing on purpose — the student balances it).
* p13: «S + …… →Δ ……↑» kept with the up-arrow written as `\text{↑}`.
* p15 «امسك», p23 «اشعل», p23 «القِ» etc. kept as printed.
* p25 «للإجابة على هذا السؤال» (sic) kept.
* p27 table 1 boiling ranges are approximate (kerosene 200–325, diesel 325–400 °C); kept as printed.
* l5 activity (٢) calls a simple distillation set-up «جهاز التقطير التجزيئي»; kept.

## Front matter (`content/front.json`)
* credits from PDF 3 (title page: authors, reviewers, coordination, checking, art production, design checking) and PDF 4 (أعضاء اللجنة العليا للمناهج + «قررت اللجنة العليا للمناهج طباعة هذا الكتاب»); the national anthem on PDF 4 is not transcribed (not part of credits/foreword/preface).
* edition «١٤٣٨هـ – ٢٠١٧م» (title page).
* foreword «تقديم» (PDF 5, signed وزير التربية والتعليم / رئيس اللجنة العليا للمناهج), preface «مقدمة» (PDF 6, signed فريق التأليف), both verbatim.
* PDF 1 (cover), PDF 2 (web-address page), PDF 7–8 (contents) and PDF 154–156 (closing/back pages) are not transcribed.

## Figures
All figures were rendered on contact sheets and checked. Auto boxes used: p012-4, p019-3, p019-4, p019-5, p020-2, p020-3, p022-4, p023-3, p025-3, p026-3, p027-2, p029-2, p029-4, p030-3. Manual crops (CropBox fractions): opener p9, شكل (١) p11, the three figures of p24 (شكل ٣، ٤، ٥), شكل (٢) p26, and the combined شكلان (٤، ٥) p20 for a question image.

## Verification
Verified by T4 on 2026-12-08 (9:53 AM).

What was checked:
* Every page PDF 9–31 against the 150-dpi page images (and the OCR where the image was small): unit opener and objectives, all six lessons block by block (paragraphs, activities with their materials and steps, the boxes, table 1 of lesson 5, all equations), and «تقويم الوحدة» (PDF 31). No missing or mis-transcribed text was found.
* All figures and crops rendered on contact sheets: every caption matches its picture (diamond = fig:p020-2, graphite = fig:p020-3, the three p24 crops, شكل (٢) p26, etc.).
* Every equation re-balanced: 4Al + 3O₂ → 2Al₂O₃, 4Na + O₂ → 2Na₂O, 2Ca + O₂ → 2CaO, S + O₂ → SO₂, 2Mg + O₂ → 2MgO, CaCO₃ + 2HCl → CaCl₂ + H₂O + CO₂, CO₂ + Ca(OH)₂ → CaCO₃ + H₂O, CO₂ + 2NaOH → Na₂CO₃ + H₂O, CO₂ + H₂O ⇌ H₂CO₃.
* All 111 answers rechecked (68 book, 43 added), including the numeric ones (u9l1-g05 = 6, u9l4-g03: 10000 × 0.03 % = 3 L, u9l5-g07: 2 fractions fully boiled off at 250 °C) and every true/false of تقويم الوحدة س٤.
* `content/front.json` against PDF 3–6: credits (order and names), edition «١٤٣٨هـ – ٢٠١٧م», «تقديم» and «مقدمة» verbatim. Correct; no change.
* The four built scenes (rusting, carbon allotropes, CO₂ candles, fractional distillation) read for scientific errors: none (CO₂/air density ≈ 1.5; 250 mL over a 50 cm² base = 5 cm, so two of the four candles go out; diamond 4 bonds at 109.5°, graphite 3 bonds at 120°; methanol boils at about 65 °C).

Corrections made:
1. l2 p15: the added callout that corrects the book's claim that rusting is «لا يكون مصحوباً بانبعاث أي حرارة» was titled «للتوضيح»; retitled «تصحيح علمي» and it now quotes the book's statement before correcting it (rusting is exothermic but too slow to feel).
2. u9l2-g07 (order question «الصوديوم > الكالسيوم والماغنيسيوم > الحديد … كما ورد في الدرس») replaced by an mcq on the lesson's own example of fast oxidation (اشتعال الماغنيسيوم في الهواء vs صدأ الحديد). The book does not rank iron against calcium and magnesium (at room temperature magnesium is protected by its oxide film and can be slower than iron rusting in moist air), and the reactivity order is already asked in u9l1-q04. The note above about u9l1-q04 being «consistent with u9l2-g07» no longer applies; u9l1-q04 itself (Na > Ca > Mg > Fe, the reactivity series) was checked and kept.

Checked and left as is:
* l3 «للتوضيح» on isotopes and l4 «للتوضيح» on today's CO₂ level (> 0.04 %) are explanations, not corrections of a book error, so their titles were kept.
* l4 p24 the nested list in the «ماذا يُتوقَّع أن تلاحظ؟» callout carries page 23 (it answers activity ٢ on p23); harmless.
* l5 «تصحيح علمي وتنبيه» (variant warning) combines a correction with a safety warning; kept.

Still uncertain:
* u9l3-q06 (rank by hardness الماس > الفحم الحجري > الفحم النباتي > الجرافيت): the book gives no data; the order of coal and charcoal is a reasonable guess, not established.

للمراجع المشاهد: nothing.

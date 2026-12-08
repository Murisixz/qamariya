# الوحدة الحادية عشرة «خواص الأجسام» — extraction notes

Book: science-9-part2 (PDF index = printed + 2). Unit PDF 42–77.

**Page geometry:** the PDF pages have a CropBox inside a larger MediaBox (see u9 NOTES). Manual crops were converted to CropBox (`page.rect`) fractions and rendered to check them.

## Lessons
| id | title | PDF pages | notes |
|---|---|---|---|
| u11l1 | بعض خواص الأجسام الصلبة | 43–54 | 6 «نتوقع منك» questions (they introduce the whole unit, incl. surface tension, viscosity and capillarity); activities (١)–(٧); box «بعض خواص المادة» (6 definitions, p51–52); جدول (١) empty; «اختبر نفسك» p52–54 |
| u11l2 | الغشاء المشدود لسطوح السوائل | 55–60 | activities (١)–(٣); box with the formulas ق = ك × د and ش = ق ÷ ٢ل (p58–59); «اختبر نفسك» p59–60 |
| u11l3 | قوى التماسك والتلاصق بين جزيئات السائل | 61–63 | activity (١) (glass rod in mercury and water); box p62; «اختبر نفسك» p63; no figures |
| u11l4 | ارتفاع الماء في الأنابيب الضيقة | 64–66 | photo (شكل ١), activity (١) (شكل ٢); box; «اختبر نفسك» p66 |
| u11l5 | الجريان الانسيابي المنتظم للسوائل خلال الأنابيب | 67–69 | activity (١) with three manometers (شكل ١); box; «اختبر نفسك» p69 |
| u11l6 | للسائل خاصية لزوجة | 70–73 | activities (١) (falling balls, جدول ١ empty) and (٢) (inclined boards); box; «اختبر نفسك» p73 |
| u11l7 | الانتشار في السوائل | 74–75 | activities (١)–(٢); box; «اختبر نفسك» p75 |
| review | تقويم الوحدة | 76–77 | 2 questions → 13 items (`u11-r01a–d`, `u11-r02a–i`) |

Unit opener (PDF 42): 6 unit questions → `unit.json` `objectives`; bridge photo → `image` (`fig:p042-3`). No verse.

The activity sub-questions (lines starting with «–» between numbered steps) are kept inside the step text after a line break when they follow a step, and as bullet lists when they follow the activity; each group became one book question «سؤال في متن الدرس (نشاط n)». Activity observations are answered by «ماذا يُتوقَّع أن تلاحظ/تجد؟» notes.

## Counts
* u11l1: 34 blocks, 7 figures, 32 book questions, 9 added, 1 scene.
* u11l2: 19 blocks, 4 figures (incl. manual crop of شكل ٤ p58 — the auto box merged it with the running header, and شكل ٢ p56 cropped to drop its caption), 13 book questions, 7 added, 1 scene.
* u11l3: 9 blocks, 0 figures, 7 book questions, 6 added.
* u11l4: 10 blocks, 2 figures, 8 book questions, 6 added, 1 scene.
* u11l5: 11 blocks, 1 figure, 10 book questions, 6 added, 1 scene.
* u11l6: 13 blocks, 2 figures, 11 book questions, 6 added, 1 scene.
* u11l7: 12 blocks, 1 figure (manual crop to drop the activity bar), 6 book questions, 6 added.
* review: 13 book question items.
* Unit total: 108 blocks, 17 figures (+ opener image), 100 book questions (87 lesson + 13 review), 46 added questions, 5 scene placeholders.

## Added content (origin: added)
* Expected-observation notes after every activity (17 notes).
* Safety notes: razor blade (l2), mercury (l3).
* l1 p52 «تصحيح علمي»: the book says malleability/ductility «تقل بارتفاع درجة الحرارة» — in fact it generally **increases** with temperature (metals are forged hot); and 1 g of gold can be drawn much longer than 60 m (~2 km), the book's figure is kept as printed.
* l2 p59 «تصحيح علمي»: in ق = ك × د the book calls (ك) «كتلة الغشاء»; it is the **added (balancing) mass**, i.e. the difference between the two balance readings. Also a molecular explanation of the inward pull on surface molecules (the book's sentence «قوى الجذب … على سطحه أقل من تلك الجزيئات الداخلية» is kept).
* l3 p62 «تصحيح علمي»: the book attributes cohesion to «قوة التجاذب بين الذرات المكونة لجزيئات المادة»; cohesion is attraction **between molecules**, not the bonds between atoms inside a molecule. Added definition blocks for التماسك/التلاصق and a fact box answering the two lesson objectives (water-repellent fabrics, oiled feathers of water birds) that the lesson text never answers.
* l4 p65 «للتوضيح»: mercury is depressed in capillaries; capillarity alone cannot lift water to the top of tall trees (transpiration pull, root pressure); everyday examples.
* l5 p68 «للتوضيح»: the box says the speed is inversely proportional to the area «بسبب تغير الضغط» — the reason is continuity (same volume per second through every section, م₁ع₁ = م₂ع₂); the pressure drop is a consequence. Added the continuity equation.
* l6 p72 «للتوضيح»: why viscosities differ (intermolecular attraction, molecule size), viscosity falls with temperature, applications.
* l7 p75 «للتوضيح»: diffusion is faster when warm; in plants salts rise in the xylem mainly with the water stream (the book attributes it to diffusion).

## Book questions answered with an assumption / notes
* **u11l1-q05** (which body is most elastic in activity 1): answered «الخيط المطاطي» (then the sponge); the book gives no answer.
* **u11l1-q10/g09** (thread strength ranking): typical result copper > nylon > cotton > rubber for equal thickness; marked as depending on the actual threads.
* **u11l1-q16, q26** (glass vs iron hardness): answered glass is harder than ordinary iron (glass scratches an iron sheet / common nail), consistent with activity 7; note that hardened steel can scratch glass.
* **u11l1-q25** «الخيط المصنوع من القطن متانته أكبر من الخيط المصنوع من الزجاج»: answered **false** from the known tensile strength of glass fibres; the book never discusses glass threads, so its intended key is uncertain.
* **u11l3-q03** (fill about water-repellent fabrics): the book's text never mentions this; blanks accepted: مقاومة/مواد/التلاصق/والقماش/قطرات with alternatives.
* **u11l3-q07** (mercury cohesion is much greater than …): keyed «جزيئات الزئبق وجزيئات الزجاج» as in the box; mercury's cohesion is also larger than water's, which the explanation mentions only implicitly — kept as single-answer to match the book.
* **u11l5-q02/q03**: manometers — higher at the wide sections (أ، جـ), lowest at the narrow section (ب); a small drop from جـ to أ due to friction is mentioned.
* **u11l6**: the expected-results example (ف = ٢٠ سم, 4 s in motor oil) is illustrative.

## Oddities in the book (kept as printed)
* l1 p44: «مـاذا يحدث للعجينتين … عندما تضغط عليها» (sic); p45 «مسطرة بلاستيكيـة»; activity 4 materials «أثقالاً … تعادل الأثقال: [¼ كجم …]» kept as one sentence each.
* l1 p49: figure 5 labels «ساق حديد مطاوع» while the materials list says «ساقاً من الحديد من مخلفات البناء المسلح».
* l6 p72: activity (٢) numbers its first two steps both «١»; rendered as consecutive steps 1–4.
* l6 جدول (١): two-level header flattened into one row (ز١ … ز٥، متوسط الزمن under «الزمن الذي استغرقته الكرة …»), explained in the caption.
* Book decimals «٧٥ ر٠ لتر» rendered «٠٫٧٥ لتر».
* «اختبر نفسك» l1 س٣ is labelled ( ) without numbers for the tf items; transcribed as أ–هـ.

## Verification
Verified by T4 on 2026-12-08 (9:57 AM).

What was checked:
* Every page PDF 42–77 against the 150-dpi page images: unit opener and its 6 objectives, the seven lessons block by block (objectives, all activities with materials, steps and the «–» sub-questions, the boxes, جدول (١) of l1 and l6, the formulas ق = ك × د and ش = ق ÷ ٢ل, the decimals ٠٫٧٥ لتر), and «تقويم الوحدة» (PDF 76–77). No missing or mis-transcribed text was found.
* All 17 figures + the opener photo rendered on contact sheets: each matches its caption, with labels and without caption or body text (including the manual crops p56 شكل ٢, p58 شكل ٤, p74 شكل ١).
* Book coverage: all «اختبر نفسك» items of the seven lessons (l1: 1أ–جـ، 2أ–د، 3أ–هـ، 4أ، ب، جـ١، جـ٢; l2: 1، 2أ–جـ، 3أ–جـ، 4; l3: 1أ، ب، 2أ–جـ; l4: 1أ، ب، 2أ–جـ; l5: 1، 2أ–و; l6: 1أ–جـ، 2أ–هـ; l7: 1–3), every in-text question, and تقويم الوحدة س١ أ–د، س٢ أ–ط are present with correct refs; fill blanks counted against the dotted gaps on the page.
* All 146 answers rechecked (100 book, 46 added), numerics recomputed: u11l1-g03 13.5 − 10 = 3.5 سم; u11l1-g04 60 × 5 = 300 م; u11l2-g02 0.0003 × 9.8 ÷ 0.12 = 0.0245 نيوتن/م; u11l2-g03 0.004 ÷ 0.2 = 0.02 نيوتن/م; u11l5-g02 4 × 0.5 ÷ 1 = 2 م/ث; u11l6-g03 24 ÷ 6 = 4 سم/ث.
* The five built scenes read for scientific errors: none (capillary heights by Jurin's law 5.9 / 2.9 / 0.6 cm for water and −2.2 cm for mercury in a 0.5 mm tube; continuity 40 cm/s × π cm² ≈ 126 cm³/s and 40 ÷ 0.3 ≈ 133 cm/s, Bernoulli drop ≈ 8 cm; soap-film example ش = 0.0245 N/m).

Corrections made:
1. u11l3-q07 (اختبر نفسك س٢ جـ): the key «جزيئات الزئبق وجزيئات الزجاج» is kept (it is what the box states), but the explanation now says plainly that mercury's cohesion is also much larger than water's, so a student who doubts the choice «الماء مع بعضها البعض» sees why the lesson's answer is the mercury–glass comparison.
2. l5 p68 added «ماذا يُتوقَّع أن تلاحظ؟» note: the unclear phrase «كمية الماء التي تمر في كل ثانية واحدة عند جميع المقاطع» reworded to «كمية الماء التي تمر في الثانية الواحدة متساوية عند جميع المقاطع».

Checked and left as is:
* The three «تصحيح علمي» callouts (l1 p52 malleability increases with temperature and the 60 m gold wire; l2 p59 ك is the added balancing mass; l3 p62 cohesion is between molecules) are correct and needed. They use variant `warning`, as in other units.
* u11l1-q20 keeps the single key «الحديد الصلب» from the box «فالحديد الصلب يكون أكثر صلابة من النحاس والألومنيوم».

Still uncertain:
* u11l1-q25 «الخيط المصنوع من القطن متانته أكبر من الخيط المصنوع من الزجاج»: keyed false (glass fibre is far stronger in tension than cotton). The lesson never discusses glass threads, so the book's intended key is unknown.
* u11l1-q10 / g09 and the l1 p48 note: the thread-strength order copper > nylon > cotton > rubber is a typical result, not given by the book; it depends on the threads used (the text says so).

للمراجع المشاهد: nothing.

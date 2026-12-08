# Unit 7 — extraction notes (البيئة ومشكلاتها, PDF pages 158–182, printed ١٦٢–١٨٦)

One agent converted the whole unit (lessons, `unit.json`, `review.json`, scenes).

## Files and lessons

| Lesson | Title | PDF pages (stub → final) | Blocks | Figures | Tables | Book Qs | Added Qs |
|---|---|---|---|---|---|---|---|
| u7l1 | المقصود بالبيئة ومشكلات التلوث | 159–160 → **159–161** | 23 | 2 (figs 1–2) | 0 | 3 | 9 |
| u7l2 | ملوثات الهواء | 161–166 | 52 | 2 (figs 3–4) | 2 | 10 | 10 |
| u7l3 | تلوث الماء | 167–168 → **167–169** | 25 | 3 (figs 5–7) | 0 | 3 | 8 |
| u7l4 | التلوث الضوضائي | 169–171 | 21 | 1 (fig 8) | 0 | 2 | 8 |
| u7l5 | التلوث الإشعاعي | 172–173 → **172–174** | 18 | 2 (figs 9–10) | 0 | 0 | 9 |
| u7l6 | ملوثات الغذاء | 174–175 | 13 | 0 | 0 | 0 | 9 |
| u7l7 | تلوث التربة | 176 → **176–177** | 8 | 3 (figs 11–13) | 0 | 0 | 7 |
| u7l8 | مشكلات استنزاف الموارد البيئية | 177–181 | 43 | 3 (figs 14–16) | 2 | 13 | 10 |
| review.json | تقويم الوحدة | 182 | — | — | — | 23 | — |

Totals: 203 top-level blocks (no nested blocks: the unit has no worked examples), 16 book
figures (figs ١–١٦) + the unit opening photo, 4 tables, 5 activities (أنشطة ١–٥),
2 «قضية للبحث» boxes, 4 definitions, 8 added correction notes, 5 `scene3d` placeholders,
54 book questions (31 in lessons + 23 review parts from the 14 printed review questions),
70 added questions (6–10 per lesson).

* No merges or splits; ids follow the stubs. Only the page ranges were corrected, because
  each topic runs onto the next page: the concept map (fig. 2) and the sentence «وهذه
  الملوثات إما أن تلوث الهواء…» are on p.161 (end of u7l1); water pollution (heavy metals,
  groundwater, protection) continues on p.169 before «ثالثاً: التلوث الضوضائي»; the list of
  radiation health effects (١–٤) is at the top of p.174 before «خامساً: ملوثات الغذاء»;
  soil pollution ends with fig. 13 on p.177 before «مشكلات استنزاف الموارد البيئية».
* The book's own section title on p.159 is «البيئة ومشكلاتها» (heading of u7l1); the TOC
  title of u7l1 is kept as the lesson title.
* `titleEn`: «Air Pollution», «Water Pollution», «Noise Pollution» are printed in the book;
  the unit `titleEn` and the lesson `titleEn` of u7l1, u7l5–u7l8 are my translations (not
  printed).
* `unit.json`: 7 objectives verbatim (lead-in sentence «يتوقع منك بعد دراستك…» not repeated);
  no intro text in the book; `image` and one opener `blocks` image = the waste-on-fences
  photo `crop:158:0.19,0.25,0.81,0.577` (no printed caption; alt added).
* `review.json`: «تقويم الوحدة» p.182, 14 questions → 23 entries: Q1 split into a–d (four
  terms), Q3 into a–c (three pollutants), Q7, Q10, Q11, Q13 into a/b (two questions each).
  Every entry has `lesson` except r14 («المشكلات البيئية في منطقتك», whole unit).

## In-text questions treated as book questions

The book asks many questions inside the text, each line starting with «–» (e.g. «– ما
المقصود بالبيئة؟»). They are kept in the blocks as paragraphs exactly where printed and are
also converted to `open` book questions (`source.ref` = «سؤال في متن الدرس — …») with model
answers. The two «قضية للبحث» boxes (pp.164, 166) and activities (١)–(٥) (pp.179–181) are also
book questions. Questions whose answer is not in the book (مصادر الطاقة، النظام البيئي،
كيف تكون البيئة المائية متزنة، كيف تكونت أحواض المياه الجوفية، لماذا لم يحصل تناقص قبل هذه
الفترة، مظاهر التصحر، أمراض تنتقل مع الهواء) were answered from general Grade-12 knowledge
and say so in the explanation.

Numeric book answers (computed in Python):
* Activity (١): deficit 800 − 265 = 535 million m³/yr; 10 000 / 535 = 18.69 yr →
  2018.7. Answer stored as `value 2018.7, absTolerance 0.75` so that **2018 and 2019** are
  both accepted (depends on whether the 10 billion m³ is taken at the start or end of 2000).
* Activity (٢) Q1: 137/3500 = 3.91 % (≈ 1 : 25.5); Q3: 137/1400 = 9.79 %; Q4: Arab world
  950–1025 vs developed world 2000 → 47.5–51.25 %, stored as 49.4 % ± 4 % ("about half").
  The book does not say whether a percentage or a ratio is expected; the stems add
  «(اكتب الناتج نسبة مئوية)» and the explanations also give the ratio.

## Figures

All 16 figures are included. Auto boxes used as-is: p160-1 (fig 1), p161-1 (fig 3), p162-1
(fig 4), p167-2 (fig 5), p168-1 (fig 6), p168-2 (fig 7), p171-1 (fig 8), p172-1 (fig 9),
p172-2 (fig 10), p176-1 (fig 11), p176-2 (fig 12), p177-1 (fig 13), p178-1 (fig 14),
p180-1 (fig 15), p180-2 (fig 16). Manual crops:
* fig 2 (concept map «مصادر تلوث البيئة وأنواعها») `crop:161:0.186,0.168,0.812,0.49` — no
  auto box. The caption «الشكل (٢) مصادر التلوث في البيئة» is printed inside the map's frame
  (bottom-left, level with the lowest boxes) and could not be excluded. The alt text gives
  the whole tree in words.
* unit photo `crop:158:0.19,0.25,0.81,0.577` (no auto box).
* fig 5: the caption is printed inside the photo frame (white corner) and is part of the box.

Auto boxes not used: p159-1 (the «البيئة ومشكلاتها» title panel), p167-1 (the Qur'anic
verse calligraphy — the verse is typed in the paragraph instead: ﴿...وَجَعَلْنَا مِنَ
الْمَاءِ كُلَّ شَيْءٍ حَيٍّ...﴾ (الأنبياء: ٣٠)).

## Errors / doubtful statements in the book (printed text kept, added `callout` note)

1. p.163, sentence before table: «ولاحظ إسهام ثاني أكسيد الكبريت تقل في نواتج الصناعة» is
   confusing (industry gives 19 % SO₂ vs 12 % NOx). Kept; an added note states what the
   table actually shows (power stations 71 % of SO₂, vehicles 1 % of SO₂ but 45 % of NOx).
2. p.164: «البنزوبيرين Benzoperene» — the usual spelling is Benzopyrene (benzo[a]pyrene). Kept; note.
3. p.164: «والدخان (Smog)» — smoke is *Smoke*; *Smog* is the smoke-fog mixture (الضباب الدخاني,
   as used correctly on the same page). Kept; note.
4. p.165, table 2: «قطرها يزيد عن ١٠ مليميكرون» for settling dust is inconsistent with the
   suspended dust range (٠٫١–١٠ ميكرون); almost certainly «١٠ ميكرون». «فتعيق ثبات الغازات»
   probably means «تبادل الغازات». The «السناج» row actually describes lead particles from
   tetraethyl-lead fuel. All kept as printed; one note after the table. (The table's decimal
   «١ ر٠» is written ٠٫١.)
5. p.169: nitrates «تتحول بفعل بعض أنواع البكتيريا إلى أملاح نترات سامة» — should be
   nitrites (النتريت). Kept; note.
6. p.171: «أصوات … تزيد شدتها عن (١١٥) ديسيبل تعمل على تمزيق غشاء الطبلة» — eardrum rupture
   normally needs much higher levels (≈150 dB+); >115 dB causes rapid hearing damage. Kept; note.
7. p.174: «فطر النسييوم» — almost certainly a misprint of البنسيليوم (Penicillium). Kept; note.
   (Added question u7l6-g02 avoids this name as an answer.)
8. p.179: soil erosion «يقدر بـ ٢٥ مليون طن كل عام على مستوى العالم» — current estimates
   (UNCCD) are ≈ 24 **billion** tonnes of fertile soil per year. Kept; note.

Not flagged (plausible or dated but not clearly wrong): CO–haemoglobin affinity «٢٥٠ مرة»;
«٢٠ مليون هكتار» of forest cut yearly (older estimate); «٩٧٪» of Yemen threatened by
desertification; per-capita water table of activity (٢) (the «العالم المتقدم ٢٠٠٠» figure is
lower than the world average 7500 as printed).

## Obvious typos corrected silently

«انتفاخ الرئه» → «الرئة» (p.162); «المهيجه/المسببه» → «المهيجة/المسببة» (p.164);
«الآلات والمعدات الثقلية» → «الثقيلة» (p.170); «أشعة الفا» → «ألفا» (p.172);
«الأنشطةالصناعية» → «الأنشطة الصناعية», «الإربعينات» → «الأربعينات» (p.173);
«تودي» → «تؤدي» (p.174); «الجوفيه» → «الجوفية» (pp.169, 178); «النسبه» → «النسبة» (p.175);
«أوبعض / أوالماء» spacing (pp.161, 166). Spelling variants the book uses consistently were kept
(الأوكسجين/الأكسجين، كاربوكسي هيموجلوبين، الخضروات/الخضراوات، أراض).

## Notation

* Chemical formulas inline as QMath LTR: `$SO_{2}$`, `$SO_{3}$`, `$H_{2}SO_{4}$`, `$NO_{2}$`,
  `$CO_{2}$`, `$CH_{4}$`, `$C_{2}H_{6}$`, `$C_{2}H_{4}$`. Headings are plain text, so the
  headings «ثاني أكسيد الكربون CO₂» and «أول أكسيد الكربون CO» use Unicode subscripts.
* Units with Arabic superscripts as RTL QMath: `$١٢ كم^{٢}$`, `$١٠٠٠ م^{٣}$`.
* Table 1 (p.163) is printed with Western digits (1, 71, 45 …) and is kept that way; all
  other numbers use Arabic-Indic digits as printed. Ranges are written in reading order as
  printed («٢٨٠٠ – ٣٤٠٠», «١٠٢٥ – ٩٥٠»).
* Lists: the book's «أ، ب، ج» lists → `abjad`; numbered lists → `number`; dashed lists →
  `bullet`. Where a numbered list is split by a page break with a figure (water sources
  item ٦ on p.168), item ٦ is a paragraph starting «٦–» so the numbering stays right.
* The table header of table 1 has a spanning header «النسبة المئوية المساهمة» over two
  columns; it is written into both column headers.

## Uncertain / illegible

Nothing illegible. All numbers were checked on 300 dpi crops: ٢٥٠ (p.163), ١٢ كم² (p.168),
٩٠ and ١١٥ ديسيبل (pp.170–171), الكربون (١٤) / البوتاسيوم (٤٠) / اليود ١٣١ (pp.172–173),
١٣ ألف بئر، ١٣٧، ١٠٠٠، ١٤٠٠ م³ (p.178), activity (١) numbers ١٠ مليار، ٨٠٠، ٢٦٥ (p.179),
table of activity (٢), ٢٥ مليون طن، ٩٧٪، ٢٠ مليون هكتار (pp.179–180).

## Scenes

5 proposals in `SCENES.md`: `u7-acid-rain` (u7l2 p.162), `u7-thermal-inversion` (u7l2 p.166),
`u7-marine-pollution` (u7l3 p.168), `u7-noise-levels` (u7l4 p.171), `u7-groundwater-basin`
(u7l8 p.179). Placeholders are in the lessons. Several coefficients in these scenes are
illustrative (the book gives no model), which SCENES.md marks explicitly.

## Validation

`python3 tools/qbook.py validate books/biology-12/src --source --partial` → 0 errors; the only
u7 warnings are the 5 «scene not written yet» placeholders.

## Verification

Independent check of the whole unit (PDF 158–182): `unit.json`, l1–l8, `review.json`,
`SCENES.md`. Done by a second agent, without spawning helpers.

**What was checked**

* Every page image 158–182 (150 dpi) was read next to the lesson that covers it, block by
  block: headings, paragraphs, lists, definitions, tables, activities, «قضية للبحث» boxes,
  captions and every in-text question. An automatic word-level comparison against the OCR of
  each page found no missing or extra book words (only OCR noise and blocks that run onto the
  next page). The data tables (p.163 emissions, p.165 table 2, p.178 deficit, p.179 activity
  (٢)) and their numbers were checked again on 200 dpi crops. Nothing is missing. The ranges
  are stored in the order they are read («٢٨٠٠ – ٣٤٠٠», «١٠٢٥ – ٩٥٠»).
* Book coverage: all 31 in-text questions, boxes and activities (pp.159–181) and the 14
  review questions (p.182, 23 entries) are present with `source.kind: "book"`, `page` and
  `ref`. Totals: 54 book questions, 70 added questions (6–10 per lesson).
* All 17 image references were rendered the way `build_book.py` does (fig boxes with 3 pt
  padding, crops as page fractions) and looked at. All are whole and contain no body text.
  The captions of fig. 2 and fig. 5 are printed inside the figure frames and cannot be
  cropped out, as the converter noted. The opener crop is correct.
* Every numeric answer was recomputed in Python: 10000/535 = 18.69 → 2018.7; 137/3500 = 3.91 %;
  137/1400 = 9.79 %; 950/2000 = 47.5 %, 1025/2000 = 51.25 %; 7500/137 = 54.74; 25 × 12 = 300;
  3000 − 2300 = 700; 6000/300 = 20; 71 + 19 = 90; 45/1 = 45; table columns sum to 100;
  2800 − 2100 = 700, 3400 − 2500 = 900. Scene numbers were checked too (105 − 20 log 3 ≈ 95 dB,
  170 − 20 log 50 ≈ 136 dB, 2000 + 10000/135 ≈ 2074). Every MCQ key, true/false value and
  correction, fill accept list, match and order key and every model answer was reread.
* Notation: the only math is LTR chemical formulas, Arabic units (`م^{٣}`, `كم^{٢}`) and
  fractions in explanations. There are no relations or arrows in RTL math.

**Corrections**

1. **Grading bug (answers), u7l8-q04, Activity (١), p.179.** The question had only
   `absTolerance: 0.75`. The app grades with `max(|v|·tolerance, absTolerance)` and a default
   `tolerance` of 0.02, so 2018.7 accepted any year from about 1978 to 2059. Added
   `"tolerance": 0`, so the question now accepts only 2018 and 2019, as intended.
2. **Same fix (answers)** for the integer answers that relied on `absTolerance: 0.5`:
   u7l2-g03 (90 %), u7l2-g04 (45 times), u7l4-g01 (90 dB), u7l4-g02 (115 dB). Each now has
   `"tolerance": 0`.
3. **Fill accept lists (answers):** u7l2-g06 adds `SO₃` and `H₂SO₄` with Unicode subscripts;
   u7l5-g05 accepts «شدة» as well as «درجة» for «درجة الإشعاع»; u7l6-g05 adds `KMnO4`.
4. **Explanation arithmetic (answers), u7l8-q08, p.179:** 1025/2000 × 100 is exactly 51.25 %,
   not «≈ ٥١٫٢». The explanation now gives the exact value and the accepted range
   (47.5–51.25 %).
5. **The 115 dB claim (answers and added questions), p.171:** the model answers of u7l4-q02 and
   u7-r07b stated as fact that sounds above 115 dB tear the eardrum, which contradicts the
   unit's own correction note. They now say these sounds cause hearing loss and that rupture
   happens at much higher levels. Added question u7l4-g02 was reworded so that it asks only
   for the book's 115 dB figure, and its explanation refers to the note.
6. **Transcription, p.169:** the definition of «الضجيج» began with the conjunction
   («والضجيج عبارة عن…»). The «و» was removed so the definition stands alone; the wording is
   otherwise unchanged.
7. **Placement, pp.179–180:** the added note on «٢٥ مليون طن» sat between «من أهمها:» and
   the list (أ–ج) it introduces. It was moved after the list and keeps `page: 179`.
8. **SCENES.md:** (a) `u7-acid-rain`: with the old transport rule
   `xRain = clamp(-6 + wind*0.9, -6, 9)`, rain at the default wind fell in the gap before the
   forest. Changed to `clamp(-2 + wind, -2, 10)`, so wind 8 → x = 6 (forest) and wind 18 → x = 10
   (lake). (b) `u7-marine-pollution` tour step 2: oil = 25 t gives O₂ = 5 mg/L, so no fish die
   although the text says they do. The step now goes on to oil = 50 t (600 km², O₂ = 2 mg/L < 3).

No other errors were found. The transcription, page attributions, figure choices, lesson page
ranges, book-error notes and added questions were all confirmed.

**Still uncertain**

* The book's own doubtful statements are kept as printed, with the converter's notes (SO₂
  sentence p.163, Benzoperene, «الدخان (Smog)», «١٠ مليميكرون» / «ثبات الغازات» / السناج row,
  «أملاح نترات», 115 dB, «فطر النسييوم», «٢٥ مليون طن»). Their readings are the most likely
  ones but are not confirmed by the publisher.
* The answers to Activity (٢) are stored as percentages (the stems say so). A student who gives
  a ratio such as «١ : ٢٥» must rely on the explanation.
* Some book questions have no answer in the book (energy sources, ecosystem, balanced aquatic
  system, aquifer formation, signs of desertification, airborne diseases). Their model answers
  use general knowledge, which seemed correct on review.

Validation after the fixes: `python3 tools/qbook.py validate books/biology-12/src --source
--partial` gives 0 errors. The only u7 warnings are the 5 expected «scene not written yet»
placeholders.

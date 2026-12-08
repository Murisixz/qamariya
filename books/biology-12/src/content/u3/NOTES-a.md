# Unit 3, part A — extraction notes (التكاثر في الكائنات الحية, PDF pages 57–75, printed ٦١–٧٩)

Part A of a split unit: unit opener (`unit.json`, owned by part A) and lessons u3l1–u3l3.
Part B owns u3l4 «التكاثر الجنسي في الحيوانات» and the unit review.

## Files and lessons

| Lesson | Title | PDF pages (printed) | Blocks | Figures (image refs) | Tables | Book Qs | Added Qs |
|---|---|---|---|---|---|---|---|
| unit.json | opener | 57 (٦١) | 2 | 1 (opening photo) | — | — | — |
| u3l1 | التكاثر اللاجنسي | 58–65 (٦٢–٦٩) | 65 | 8 book figures (figs 1–8; fig 5 = gallery of 7 panels → 14 image refs) | 1 (جدول ١) | 19 | 10 |
| u3l2 | التكاثر الجنسي في البدائيات | 65–68 (٦٩–٧٢) | 22 | 2 (figs 9–10) | 0 | 4 | 9 |
| u3l3 | التكاثر الجنسي في النباتات | 68–75 (٧٢–٧٩) | 65 | 6 (figs 11–16) | 0 | 17 | 10 |

Totals: **152 lesson blocks** + 2 unit blocks; **16 book figures** (22 image references incl. the
7-panel gallery) + the unit opening photo; 1 table; 11 activities (النشاط ١–١١); 3 `scene3d`
placeholders; 4 added content blocks (3 correction callouts + 1 lead-in line for fig. 14); **40 book
questions** (all `open` except one `mcq`); **29 added questions** (mcq 8, truefalse 7, match 3,
order 4, fill 3, numeric 4).

### Page ranges changed (own lessons only; ids, order and the lesson list unchanged)

* u3l1 stub 58–64 → **58–65**: p.65 (printed ٦٩) still belongs to asexual reproduction:
  «التطعيم بالقلم», «شروط نجاح التطعيم», reasons for grafting and «٦– التكاثر العذري».
* u3l2 stub 65–67 → **65–68**: it starts at «التكاثر الجنسي: Sexual Reproduction» in the lower
  half of p.65, and the top of p.68 («– ما أعراض مرض الملاريا؟», «تبادل الأجيال», النشاط (٦))
  closes the Plasmodium section.
* u3l3 stub 68–74 → **68–75**: see the next point.

### ⚠ Coordination with part B: the top of PDF p.75 (printed ٧٩)

The first third of p.75 completes u3l3 («تكوين الثمرة»): the answer to «هل تعتبر حبة القمح بذرة أم
ثمرة؟» and the paragraph + 3-item list on **الثمار العذرية Parthenocarpic Fruit**. My range was
57–74, but cutting the lesson there would leave the book's own question unanswered and the fruit
section incomplete, so I transcribed these 4 blocks (p.75) at the end of **u3l3** and added a book
question on them (u3l3‑q17). u3l4 should start at the banner «التكاثر الجنسي في الحيوان: Sexual
Reproduction in Animal» on p.75. If part B also transcribed the parthenocarpy text at the start of
u3l4, one copy should be removed when the parts are merged. I did not touch u3l4.

### Structure decisions

* The general opening of p.58 («التكاثر Reproduction», the guiding question and the paragraph on the
  two kinds of reproduction) opens **u3l1** as a level‑2 heading, because the stub assigns p.58 to
  u3l1. `unit.json` therefore has no `intro`.
* The general paragraph «التكاثر الجنسي: Sexual Reproduction» (p.65) opens **u3l2**. The book's own
  heading for this lesson's body is «التكاثر الجنسي في الطلائعيات» (p.66); the stub title
  «التكاثر الجنسي في البدائيات» (from the table of contents) is kept and the printed heading is
  copied verbatim as a level‑2 heading.
* No lessons merged or split.
* `unit.json`: `titleEn` «Reproduction» (printed on the banner); the 7 objectives verbatim (lead-in
  «يتوقع منك بعد دراستك لهذه الوحدة أن تكون قادراً على أن:» not repeated); `image` = `fig:p057-2`
  (the cats photo); `blocks` = the Quranic verse printed under the banner (﴿وَمِن كُلِّ شَيْءٍ
  خَلَقْنَا زَوْجَيْنِ لَعَلَّكُمْ تَذَكَّرُونَ﴾ [الذاريات: ٤٩]) + the photo (no printed caption, so
  only `alt`). `id`, `number`, `color`, `pages`, lesson includes and `questions` kept.
* Lesson `titleEn` only where the book prints it (u3l1 «Asexual Reproduction», u3l3 «Sexual
  Reproduction In Plants»); none for u3l2.

## Transcription decisions

* As in units 1–2, the book's guiding questions printed in the text («– ما المقصود بالتكاثر
  اللاجنسي؟», «لماذا؟» …) are kept verbatim in the paragraphs **and** turned into book questions
  (`source.ref` «سؤال في متن الدرس»; the three questions after جدول (١) as «أسئلة الجدول (١) — السؤال
  …»; the «موضوع للمناقشة» box as a `callout` `think` + question u3l3‑q08). Two «لماذا؟» questions in
  «التطعيم بالقلم» became u3l1‑q17/q18. The rhetorical «فتخيل ماذا يحدث إذا لم تستطع … التكاثر؟»
  is u3l1‑q02. u3l3‑q16 («هل تعتبر حبة القمح بذرة أم ثمرة؟») is an `mcq` with the two printed options.
* «النشاط (١)…(١١)» boxes only refer to the activity book → `activity` with one step each.
* The book prints chromosome sets in Latin (n), (2n), (3n), (2N); kept as plain text, as in the other
  biology units. The number «500.000» is kept as printed (Western digits, dot separator); «٢٥سم»
  and «٢سم» as printed.
* Lists: «أ – هـ» steps of conjugation → `abjad`; the malaria steps, pollination steps, embryo
  parts, fruit layers → `number`; dash lists → `bullet`. The pollination list (items ١–٢ on p.72,
  ٣–٤ on p.73) is one numbered list with `page: 72` so the numbering does not restart.
* **Fig. 14** carries five numbered sentences that are the only description of embryo-sac
  formation; they are copied after the figure as a numbered list (book wording), introduced by one
  added line «النص المكتوب على مراحل الشكل (١٤):» (`origin: added`). The side label «تضمحل الثلاث
  الخلايا القريبة من النقير» is appended to step 2.
* Obvious typos corrected: «توجدعند» → «توجد عند», «ينمومن» → «ينمو من», «الكورمه» → «الكورمة»
  (جدول ١), «أوالساق», «أوالشغالات», «أويُطعم» (spaces), a stray full stop after «منها» on p.58
  (the sentence continues «لتضمن …»), «مانوع» → «ما نوع»; in fig. 14's text «أنقسام منصف» →
  «انقساماً منصفاً», «انقسامين متساو» → «انقسامين متساويين», «على حده» → «على حدة».
* Kept as printed (not obvious enough to change, or the book's own wording): «ليعطي فطر جديد»
  (p.59), «لتكون نبات جديد» (جدول ١), «Zygot» in «2n (Zygot)» (p.66), «Monosexual» (p.70),
  «Megaspore Mother Cell (2n)», «نشؤ البويضه» in the caption of fig. 13 (written «نشؤ البويضة»),
  «كالنشو» (= Kalanchoe), «تحتوي على (2n)».
* **«Slipsor»** (p.63, heading «التعقيل: Slipsor») is printed exactly so (confirmed in
  `figures.json`); it is probably a garbled «Slips»/«Cuttings». Kept as printed.

## Figures

All 16 numbered figures and the opening photo are included with the book captions and Arabic `alt`.

* Auto boxes used: `p057-2` (opener), `p058-2` (fig 1), `p058-3` (fig 2), `p059-1` (fig 3),
  `p060-1` (fig 4), `p063-1` (fig 6), `p064-1` (fig 7), `p064-2` (fig 8), `p066-1` (fig 9),
  `p067-1` (fig 10), `p070-1` (fig 12), `p071-1` (fig 13), `p072-1` (fig 14), `p073-1` (fig 15),
  `p074-1` (fig 16). False positives ignored: `p057-1` (banner), `p057-3` (objectives heading),
  `p058-1` (heading panel).
* **Fig. 5** (p.62, «شكل (٥) التكاثر الخضري الطبيعي») is a 7-panel plate; the auto boxes merged
  panels (p062-1 = runner + tuber, p062-4 = bulb + Kalanchoe). It is a `gallery` of 7 manual crops,
  one per panel, each captioned «شكل (٥) التكاثر الخضري الطبيعي — <panel title>» (the panel titles
  are printed vertically beside the panels and are not in the crops). All crops were rendered and
  checked.
* **Fig. 11** (p.69) manual crop `crop:69:0.186,0.217,0.812,0.745`: the auto box included the
  «النشاط (٧)» heading bubble. The figure's own caption is printed *inside* its frame (bottom left)
  and could not be excluded; a 2–3 px sliver of the activity bubble remains at the bottom-right
  corner because it overlaps the photo.
* Fig. 14 labels are small (≈6 pt); legible at 200 dpi.

## Book errors and how they were handled

1. **p.70 — «أزهار ثنائية الجنس … كما في نباتات الفول والمشمش والصنوبر»**: pine is a gymnosperm with
   no true flowers; its cones are unisexual. Kept, plus an added `callout` (note) that also gives
   the usual English term «Unisexual» for «Monosexual».
2. **p.67 — malaria «تقتل عدة ملايين من البشر سنوياً»**: outdated; recent WHO estimates are about
   600 000 deaths per year among 200+ million cases. Kept, plus an added `callout` (note).
3. **p.60 — «يستطيع الفرد الواحد من عش الغراب أن ينتج 500.000 بوغ»**: a mushroom releases many
   millions to billions of spores. Kept, plus an added `callout` (note).
4. Not given a callout (doubtful rather than clearly wrong), only noted here:
   * p.65 — «يمكن تطعيم … التفاح على الكمثرى»: apple and pear are different genera, which contradicts
     the book's own rule in the same sentence, and apple/pear grafts are usually poorly compatible.
     The added question u3l1‑g09 uses only the safe example (orange on lemon).
   * p.71 — «وتتناثر حبوب اللقاح لتنتقل إلى البويضة»: pollen is carried to the stigma; the model
     answer of u3l3‑q07 explains pollination to the stigma and the pollen tube to the ovule.
   * p.61 (جدول ١, البصلة) — «ويحيط بهذه الأوراق برعم طرفي وبراعم جانبية» reads as if the buds
     surround the leaves (it is the other way round); kept verbatim, no question depends on it.

## Book questions answered with an assumption or outside knowledge

* u3l1‑q16 «كيف يتم تحفيز … نمو الجذور في … عُقل النباتات»: not answered on the page; answered with
  the auxins (unit 2, «تطبيقات عملية للهرمونات النباتية»).
* u3l1‑q06 «ماذا يطلق على البروز الناتج؟»: the book never names it; answer «البرعم».
* u3l1‑q17/q18 (why the scion is cut like a pencil; why the graft is tied and waxed): reasoned
  answers (cambium contact; protection from drying and infection).
* u3l2‑q01 «ما نوع الانقسام الذي يؤدي إلى تكوين الأمشاج؟»: the book does not answer it; answered
  «الانقسام المنصف», with a note that in plants with alternation of generations gametes form by
  mitosis in the haploid gametophyte.
* u3l2‑q04 «ما أعراض مرض الملاريا؟»: the book only says the fever is periodic; the symptom list
  (chills → fever → sweating, headache, anaemia) is general health knowledge.
* u3l3‑q08 «موضوع للمناقشة: ما آلية انفتاح أكياس حبوب اللقاح»: anther dehiscence by drying of the
  fibrous layer (endothecium) — general botany, not in the book.
* u3l3‑q14 «اذكر الهرمون …» (fruit growth): auxins (with gibberellins), from unit 2.
* All numeric added questions were computed in Python (bee drone n = 32/2 = 16; meiosis products 4;
  endosperm 3n = 3 × 14/2 = 21; embryo-sac cells 1+2+3+1 = 7, nuclei 8).

## Not done / open points

* No scenes were built (proposals only, in `SCENES-a.md`: `u3-plasmodium-cycle`,
  `u3-funaria-life-cycle`, `u3-double-fertilization`). The three placeholders produce the expected
  «scene not written yet» warnings.
* The overlap of p.75 with part B (see above) needs a check when the parts are merged.

## Validation

`python3 tools/qbook.py validate books/biology-12/src --source --partial` → **0 errors**; the only
warnings from my files are the 3 expected «scene not written yet (partial mode)» placeholders.

## Verification

An independent verifier checked part A (unit opener and lessons u3l1–u3l3, PDF pages 57–75) against the books.

### What was checked

* **Text, page by page (PDF 57–75).** I read every page image at 150 dpi next to the lesson JSON
  and zoomed to 300 dpi where the print was small (the step boxes of fig. 14). I compared every
  paragraph, heading, list item, table cell (جدول ١, all 7 rows × 4 columns), activity box (النشاط
  ١–١١), the «موضوع للمناقشة» box and every guiding question with the printed page. A script also
  compared the OCR word lists of each page with the JSON words. The only words missing from the
  JSON were OCR noise, figure labels (covered by the images) and part B's text on p.75. No
  paragraph, list item, question or figure is missing.
* **Unit opener.** I checked the 7 objectives word for word, the verse, `titleEn` «Reproduction» and the opening photo.
* **English terms.** I checked every Latin term against `figures.json`: Slipsor, Zygot, Monosexual,
  Micro-Spore, Megaspore Mother Cell, Parthenocarpic Fruit and the others. All are as printed.
* **Notation.** These pages have no relations or arrows. Chromosome sets ((n), (2n), (3n), 2N/3N in
  the figures) match the print.
* **Figures.** I rendered all 23 image references (the opening photo, 15 auto boxes, the 7 gallery
  crops of fig. 5 and the crop of fig. 11) with pymupdf and looked at each one. At 200–300 dpi I
  checked the top and bottom edge of every auto box for caption slivers. All 16 numbered figures
  are present, with their labels and the book captions.
* **Answers.** I re-derived all 69 answers (40 book, 29 added) from the book text, and from unit 2
  for the auxin and gibberellin answers (u3l1‑q16, u3l3‑q14). I computed the numeric ones in Python:
  drone n = 32/2 = 16, meiosis gives 4 nuclei, 3n = 3 × 14/2 = 21, embryo sac 1+2+3+1 = 7 cells
  with 2³ = 8 nuclei. I checked every mcq key, truefalse value and correction, fill accept list,
  order and match key. All are correct.
* **Book coverage.** All 40 questions printed in the range are present (u3l1 19, u3l2 4, u3l3 17).
  Each has `source.kind: "book"`, a page and a ref.
* **Book-error callouts.** The pine, malaria and mushroom-spore callouts are correct. Malaria:
  WHO 2024 gives about 597 000 deaths and 263 million cases for 2023.
* **Scenes.** The 3 `scene3d` placeholders sit next to fig. 10, fig. 11 and fig. 15.
  `SCENES-a.md` uses only SPEC §8.3 objects and is concrete enough to build.

### Corrections

1. **Figures, p.70 (fig. 12) and p.72 (fig. 14):** with their 3 pt padding, the auto boxes
   `p070-1` and `p072-1` showed the tops of the cyan caption letters under the frame. I replaced them
   with manual crops that end at the frame line: `crop:70:0.188,0.556,0.818,0.806` and
   `crop:72:0.185,0.254,0.815,0.528`. I rendered both: every label is kept and the caption is gone.
   (This changes the «Auto boxes used» list in the Figures section above.)
2. **Structure, p.70:** the heading «تكوين حبوب اللقاح والبويضات في الزهرة» is printed in the same
   large style as «التلقيح والإخصاب في النباتات الزهرية» (p.72, level 2), but it was level 3. I made
   it level 2 so that «أولاً/ثانياً» sit under it.
3. **Added question u3l3‑g10:** it repeated the book question u3l3‑q16 (is a wheat grain a fruit?).
   I replaced it with a new truefalse on the fruit layers, p.74: «الطبقة التي تؤكل … هي الطبقة
   الخارجية الجلدية» → false, the edible layer is the middle fleshy one. It keeps the same id; the
   type counts are unchanged.

I found no transcription errors in the body text, tables, lists or questions, and no wrong answers.

### Still uncertain or open

* **Fig. 11 (p.69):** the crop still shows the top 1–2 mm of the «النشاط (٧)» bubble at its
  bottom-right corner. A tighter crop would cut the label «نبات مشيجي مؤنث» and the moss photo.
  The caption printed inside the frame also stays. Both were left as they are.
* **p.75 overlap with part B:** this is still open. u3l4 is still an empty stub, so there is no
  duplicate yet. If part B also copies the top third of p.75 (the wheat-grain answer and الثمار
  العذرية), one copy must be removed when the parts are merged.
* The doubtful statements listed above (apple grafted on pear, p.65; «لتنتقل إلى البويضة», p.71;
  the wording of the bulb row in جدول ١) are kept without a callout. They are doubtful rather than
  clearly wrong; pear is commonly grafted on quince, which is also a different genus.

### Validation

`python3 tools/qbook.py validate books/biology-12/src --source --partial`: **0 errors**. The only
warnings from part A's files are the 3 expected «scene not written yet (partial mode)» warnings for
the scene placeholders.

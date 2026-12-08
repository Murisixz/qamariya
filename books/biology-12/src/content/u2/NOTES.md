# Unit 2 — extraction notes (التنظيم الهرموني, PDF pages 36–56, printed ٤٠–٦٠)

One agent converted the whole unit (lessons u2l1–u2l4, unit.json, review.json).

## Files and lessons

| Lesson | Title | PDF pages (printed) | Top-level blocks (incl. nested) | Figures | Tables | Book Qs | Added Qs |
|---|---|---|---|---|---|---|---|
| u2l1 | التنظيم الهرموني في النبات | 37–41 (٤١–٤٥) | 38 (38) | 2 (figs 1–2) | 1 (جدول ١) | 14 | 10 |
| u2l2 | التنظيم الهرموني في الحيوان | 41–42 (٤٥–٤٦) | 12 (12) | 2 (figs 3–4) | 0 | 0 | 8 |
| u2l3 | التنظيم الهرموني في الإنسان | 42–54 (٤٦–٥٨) | 105 (106) | 11 (figs 5‑أ, 5‑ب, 6–14) | 5 (جداول ٢–٦) | 36 | 10 |
| u2l4 | أمراض الجهاز الهرموني وصحته | 54–55 (٥٨–٥٩) | 14 (14) | 1 (fig 15) | 0 | 0 | 9 |
| review.json | تقويم الوحدة | 56 (٦٠) | — | — | — | 27 | — |
| unit.json | opener | 36 (٤٠) | 1 | 1 (opening picture) | — | — | — |

Totals: 169 top-level lesson blocks (170 including the list nested in the «قضية للبحث» box) +
1 unit block; 16 book figures + the unit opening picture = 17 image references; 6 tables;
3 activities (النشاط ١–٣); 1 definition; 5 `scene3d` placeholders; **77 book questions**
(50 in lessons + 27 in the review); **37 added questions** (10 + 8 + 10 + 9).

* **Page ranges changed** (allowed because this agent owns the whole unit; ids and order unchanged):
  * u2l1 stub said 37–40 → now **37–41**: the section «تطبيقات عملية للهرمونات النباتية» and
    النشاط (٣) at the top of p.41 belong to the plant lesson.
  * u2l2 stub said 41–41 → now **41–42**: «غدد لا قنوية (صماء)» with fig. 4 is on p.42.
  * u2l3 stub said 42–53 → now **42–54**: «٧– هرمونات المناسل» with fig. 14 and جدول (٦) is at
    the top of p.54.
  * u2l4 unchanged (54–55); it starts at the heading «أمراض الجهاز الهرموني وصحته» half-way
    down p.54. The figure of goitre (fig. 15) is printed on p.55 and is placed after the goitre
    list with `page: 55`.
* No merges or splits. u2l2 is short (about one page) but is its own TOC entry, so it is kept.
* **Unit opening text.** p.37 starts with a general banner «التنظيم الهرموني Hormonal
  Regulation», four paragraphs and the boxed definition of hormones, then the lesson heading
  «التنظيم الهرموني في النبات». Because the skeleton puts p.37 in u2l1 and the definition of
  hormones is needed by questions, this text opens **u2l1** (as a level‑2 heading + paragraphs +
  `definition`). `unit.json` therefore has no `intro` (to avoid duplicating it).
* `unit.json`: `titleEn` «Hormonal Regulation» (from the page); the 6 printed objectives
  verbatim (lead-in «يتوقع منك بعد دراستك لهذه الوحدة أن تكون قادراً على أن:» not repeated);
  `image` and one unit `blocks` image = manual crop of the opening picture (no printed caption,
  so the block has only an `alt`). Lesson includes, `id`, `number`, `color`, `pages`, `questions`
  kept.
* Validation: `python3 tools/qbook.py validate books/biology-12/src --source --partial` →
  **0 errors**; the only warnings from u2 files are the 5 expected «scene not written yet»
  placeholders.

## Transcription decisions

* The book's guiding questions printed with a dash inside the text («– من المسئول عن …؟»,
  «– كيف تفسر الانتحاء الأرضي في النبات؟» …) are kept verbatim as paragraphs **and** converted to
  book questions (`open`, `source.ref` «سؤال في متن الدرس», or the figure/table they belong to,
  e.g. «أسئلة الجدول (١) — السؤال الثاني», «الشكل (٦) — السؤال الثالث»). The research box
  «قضية للبحث» (p.45) is a `callout` (`think`) and its two items are book questions too; the
  green box of questions on p.51 is a `callout` (`think`) and gives three questions (the second
  line holds two questions, split into u2l3‑q25 and q26).
* u2l1‑q09 joins the two consecutive lead-in questions of p.39 («هل تساءلت يوماً عن السبب …؟» +
  «كيف تؤثر الهرمونات على هذه العمليات؟») into one question, because the second only makes sense
  with the first.
* «مثال» boxes on pp.43–44 are illustrations, not worked problems → `callout` (`note`) titled
  «مثال». The fact box on p.50 (iodine 65 %) and the closing box on p.55 (genetic engineering)
  → `callout` (`fact`). النشاط (١)–(٣) only refer to the activity book → `activity` with one step.
* Tables: every row and cell copied. The «تابع» rows of جدول (٣) (FSH and LH/ICSH have one row
  for the ovary and one for the testis, the hormone cell spanning both) are written as two rows;
  the second row's first cell is the short label «(FSH)» / «(ICSH)» because rowspan cannot be
  expressed. English names printed under the Arabic hormone names are kept in the same cell
  after a line break.
* Greek letters: «خلايا β», «خلايا ألفا α» → inline `$\beta$`, `$\alpha$`.
* English as printed (from figures.json): «Endocrine System», «Hormones», «Auxins»,
  «Cytokinins», «Gibberellins», «Abscisic Acid», «Ethylene», «Stimulus», «Response»,
  «Geotropism», «Phototropism», «Glands», «Exocrine Glands», «Endocrine Glands», «Peptide
  Hormones», «Steroids Hormones», «ATP», «Cyclic AMP», «Pituitary Gland», «Vasopressin»,
  «ADH», «STH/FSH/LH/ICSH/TSH/ACTH/MSH», «Thyroid Gland», «Thyroxin», «Parathyroid Glands»,
  «Parathormone», «Adrenal Gland», «Suprarenal Gland», «Cortex», «Medulla», «Glucocorticoids
  Hormones», «Cortisol», «Mineralo Corticoids Hormones», «Aldosterone», «Sex Hormones»,
  «Oestrogen» (p.51) but «Estrogen» (p.54), «Androgen», «Adrenaline», «Islands of
  Langerhans», «Glucagon», «Insulin», «Gastrin», «Secretin», «Cholecystokinin», «Enterocrinin»,
  «Testosterone», «Progesterone». The book's own spellings are kept («Steroids Hormones»,
  «Mineralo Corticoids», «Thyroxin»).
* Obvious typos corrected: «وقدتم» → «وقد تم» (p.41), «مايضخه» → «ما يضخه» (p.52),
  «منتشره» → «منتشرة» (p.46), «الستيرويديه» → «الستيرويدية» (p.43), «وتتميزالرسائل» →
  «وتتميز الرسائل» (p.42), «الخليةالمستهدفة» → «الخلية المستهدفة» (p.43), «الغدةالكظرية»
  (جدول ٣). Kept as printed: «كولسستوكينين» (for كوليسيستوكينين), «الاثنى عشر», both
  «المسئول» and «المسؤول», «إنتحاء/انتحاء», «جزر لانجر هانز / لانجرهانز / لنجرهانز», «الجارد
  درقية / الجاردرقية», «حامض الأبسيسك» (table) and «حمض الأبسيسك» (question).
* No illegible text in this unit; all pages were read at 150 dpi and checked at 300 dpi where
  needed (p.38 table, p.45 fig. 6 labels, p.47). The OCR was compared line by line with the
  JSON (script check): every body-text line of pp.37–55 is present.

## Figures

All 16 book figures are included with their printed captions and an Arabic `alt`.
Auto boxes used as-is (checked by rendering): p040-1 (fig 1), p040-2 (fig 2), p041-2 (fig 3),
p042-1 (fig 4), p044-1 (fig 5‑أ), p044-2 (fig 5‑ب), p045-1 (fig 6), p046-1 (fig 7), p047-1 (fig 8),
p048-1 (fig 9), p050-1 (fig 10), p050-2 (fig 11), p051-1 (fig 12), p052-1 (fig 13), p054-1 (fig 14),
p055-1 (fig 15).

* Manual crop: unit opening picture `crop:36:0.207,0.267,0.791,0.602` (no auto box on p.36).
* Fig. 6 (p045-1): the printed caption «الشكل (٦) تنظيم مستوى الجلوكوز في الدم.» is drawn
  inside the figure frame (top-right box) and cannot be cropped out without cutting the
  diagram; it is therefore visible in the image as well as in `caption`.
* Auto boxes not used (heading banners, not figures): p037-1, p041-1, p054-2.
* The same figures are reused in some question `image`s and in the `explanation` blocks of the
  review's drawing questions (r04 → fig 7, r13 → fig 9, r15 → fig 6).

## Errors and imprecisions in the book

Kept as printed, with a short `callout` (`note`, `origin: "added"`, title «تصحيح علمي»):

1. p.41 — the **gallbladder** («المرارة»، fig. 3 «غدة المرارة») is given as an example of an
   exocrine gland; it stores bile, the gland that secretes it is the liver.
2. p.42–43 — **acetylcholine** is called a hormone used by the nervous system; it is a
   neurotransmitter acting across the synaptic cleft, not carried by blood.
3. p.47 — «تحت المهاد طبقة الهيبوثالامس **(الحُصين)**»: الحُصين is the hippocampus, not the
   hypothalamus (الوِطاء).
4. p.52 — adrenaline is said to **dilate the blood vessels of the skin**; it constricts skin
   (and gut) vessels and dilates those of skeletal muscle.

Imprecise but left without a note (simplifications, mentioned here only):
* p.40: «تتميز الأوكسينات بقدرة حساسيتها للضوء» — light is sensed by photoreceptors and auxin
  is redistributed; acceptable at this level.
* p.47: the hypothalamus is said to regulate the heart rate (the cardiac centre is in the
  medulla; the hypothalamus acts through the autonomic system).
* p.49 جدول (٣): LH «يحفز الخلايا البينية على تكوين الجسم الأصفر» (the corpus luteum forms from
  the follicle cells); FSH «يساعد على تكوين الأنيبيبات المنوية»; MSH listed under the anterior
  lobe.
* p.54 جدول (٦): oestrogen secreted by «الخلايا البينية» of the ovary (mainly the follicle cells).
* p.42: endocrine hormones «تنتشر بسرعة … محدثة فعلاً سريعاً» sits oddly with the «slow,
  long-lasting» hormonal regulation of p.37; kept.

## Book questions answered with an assumption

* u2l3‑q10 (قضية للبحث: causes of diabetes «في منطقتك») and u2l3‑q24 («ما شعورك عند دخولك
  الامتحان؟») are personal/research questions; the model answers give the general expected
  content and say so.
* u2-r07 «اثبت بتجربة عملية الانتحاء الضوئي» — the book only refers to the activity book; the
  model answer describes the standard one-sided-light box experiment with a control.
* u2-r14c «المانع لإدرار البول» — the book says the hypothalamic axons reach the posterior lobe
  «لتفرز» ADH; both «الفص الخلفي للغدة النخامية / الغدة النخامية» and «تحت المهاد» are accepted
  and the explanation states that ADH is made in the hypothalamus and released from the
  posterior lobe.
* u2-r01h (TSH) is answered with the book's target-cell/receptor idea.
* Review split: س١ (8 «علل» items) → r01a–h; س١١ → r11a–b; س١٢ → r12a–c; س١٤ → r14a–c (`fill`);
  the three «ارسم» questions (r04, r13, r15) and «وضح بجدول» (r10) are `open` with a text model
  answer and the book's figure/table in the `explanation`.

## Added questions

37 `generated` questions (mcq 15, truefalse 10, match 5, fill 3, open 2, order 1, numeric 1 —
the numeric one is the 90 mg/100 ml set point of fig. 6). The iodine share of thyroxine
(٦٥٪) was checked with Python: C15H11I4NO4 → 4 × 126.90 / 776.87 = 65.3 %.

## Scenes

5 proposals in `SCENES.md`: `u2-tropism-auxin` (u2l1 p.40), `u2-hormone-receptors` (u2l3 p.44),
`u2-glucose-feedback` (u2l3 p.45), `u2-endocrine-map` (u2l3 p.46), `u2-hypothalamus-pituitary`
(u2l3 p.48). Placeholders are in the lessons; the scene files themselves are not written.

## Not done

* No scene JSON files (proposals only, by design).
* No lesson `titleEn` (the book prints English only for the unit title and for u2l3's heading
  «Hormonal Regulation», which is kept inside the heading text).

## Verification

An independent check of the whole unit (PDF pp. 36–56, printed ٤٠–٦٠) against the page images,
the OCR, `figures.json` and the original PDF. I checked u2l1–u2l4, `review.json`, `unit.json` and
`SCENES.md`.

**What was checked**

* **Completeness and order.** I compared every page image (pp. 36–56) block by block with the
  lesson files: headings, paragraphs, the definition box, the two «مثال» boxes, النشاط (١)–(٣),
  tables ١–٦ (every cell), the boxes on pp. 45, 50, 51 and 55, all 16 figures with their
  captions, and every dash question. A script then matched every OCR line of pp. 36–56 against
  the JSON text of the same page and its neighbours (fuzzy match, with a word diff for close
  matches). Every remaining difference is an OCR error, a table layout difference or a label
  inside a figure. Nothing is missing. Every Latin term in `figures.json` for these pages is in
  the files.
* **Accuracy.** No transcription errors were found. I zoomed in at 300 dpi on the cells of
  جدول (٣) on p.49. The book prints «التستوسيترون» there; the converter silently corrected it to
  «التستوستيرون» (obvious typo, kept). The objectives in `unit.json` are verbatim. Every block
  `page` and every lesson page range is correct.
* **Notation.** The unit has no relations or arrows in QMath (only `$\alpha$`, `$\beta$`). The
  plain-text «←» chains in r13, r15, u2l3‑g04 and u2l4‑g04 read correctly from right to left.
* **Answers.** I re-read all 114 questions (77 book, 37 added) against the book: every
  `modelAnswer`, every `mcq` key, the `truefalse` values and corrections, the `fill` accept lists
  (r14a–c, u2l1‑g06, u2l2‑g03, u2l4‑g05), the `match` and `order` keys, and the one `numeric` (90).
  I recomputed the iodine share of thyroxine with Python: C15H11I4NO4, M = 776.87, I = 65.34 %,
  which agrees with the book's ٦٥٪. No wrong answers were found. The four «تصحيح علمي» notes are
  correct. I agree with leaving the smaller simplifications without notes (LH / «الخلايا البينية»
  and the corpus luteum, oestrogen from «الخلايا البينية», MSH listed under the anterior lobe,
  the hypothalamus and the heart rate).
* **Figures.** I rendered every `fig:`/`crop:` reference exactly as `tools/build_book.py` does
  (bbox + 3 pt padding) and looked at each one. All labels are inside the images. Three auto
  boxes took a sliver of the printed caption (the coloured tops or dots of the caption letters)
  because of the 3‑pt padding; I measured where each caption starts and replaced those boxes
  with tight manual crops (see below). Fig. 6 still shows its caption inside the frame; this
  cannot be avoided, as the converter noted.
* **Coverage.** All 50 dash questions in the lessons and all 15 numbered review questions
  (split into 27 items) are present with `source.kind: "book"`, `page` and `source.ref`.
* **Scenes.** The 5 placeholders sit next to the figures they explain. The proposals in
  `SCENES.md` are concrete, with objects, formulas, sliders, readouts and 5-step Arabic tours.

**Corrections made**

1. Figures (caption slivers removed; all crops checked by rendering):
   * p.41 fig. 3: `fig:p041-2` → `crop:41:0.1849,0.6230,0.3714,0.8114` (l2). The caption
     starts at y = 683.4 pt; the padded box ran to 685 pt.
   * p.44 fig. 5‑ب: `fig:p044-2` → `crop:44:0.1882,0.4125,0.6272,0.7350` (l3). The descender
     dots of the fig. 5‑أ caption reach y = 346.8 pt; the padded box started at 345.9 pt.
   * p.54 fig. 14: `fig:p054-1` → `crop:54:0.1849,0.1475,0.5208,0.3801` (l3 block and the
     image of u2l3‑q35). The caption starts at y = 320.4 pt; the padded box ran to 321 pt.
2. Added question u2l1‑g08 (p.38) rewritten. «الهرمون النباتي الذي يُفرز من الجذور» was not
   clean, because جدول (١) also gives the root tips as a site of gibberellin secretion. It now
   asks for the site of secretion of cytokinins: «الجذور», with the sites of the other hormones
   as distractors. The explanation is extended.
3. Explanations added to 53 book questions that had a model answer but no `explanation`. Each
   new explanation points to the paragraph, figure or table that holds the answer:
   * u2l1: q04, q08, q09, q11–q14;
   * u2l3: q02–q09, q11–q20, q23, q25–q36;
   * review: r01b–e, r01g, r03, r05, r06, r08, r09, r11a–b, r12a–c.

   The u2l3‑q03 explanation also repeats that acetylcholine is a neurotransmitter.

**Still uncertain**

* u2‑r14c accepts both «الفص الخلفي للغدة النخامية / الغدة النخامية» and «تحت المهاد»,
  because the book's wording «تصل محاور المجموعة الأولى … إلى الفص الخلفي … لتفرز هرمونين» is
  ambiguous. Kept as the converter set it.
* The unit-opening text of p.37 is kept at the start of u2l1, not in `unit.json` `intro`.
  `intro` is a single rich-text string and cannot hold the definition box. Kept.

Validation after the corrections: `python3 tools/qbook.py validate books/biology-12/src --source
--partial` → 0 errors. The only u2 warnings are the 5 expected «scene not written yet»
placeholders.

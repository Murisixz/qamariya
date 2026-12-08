# Unit 4 «أساسيات علم الوراثة», part A: extraction notes

Part A covers PDF pages 92–106 (printed ٩٦–١١٠). Page numbers in the JSON are PDF page indexes, where
printed = PDF + 4.

## Lessons written

| id | title | PDF pages | top-level blocks (with nested) | image blocks | book Q | added Q |
|---|---|---|---|---|---|---|
| u4l1 | المقصود بالوراثة وتطور علم الوراثة الحديث | 93–99 | 50 (52) | 6 | 11 | 10 |
| u4l2 | الشكل الجيني والشكل الظاهري | 100–106 | 60 | 6 | 25 | 10 |
| unit.json | unit opener | 92 | 1 | 1 | – | – |

* There was no merge or split. The lesson ids and the unit's lesson list are unchanged.
* Totals: 110 top-level blocks in the two lessons (112 counting the 2 blocks inside the Mendel callout).
* There are 12 image blocks for the book's 11 numbered figures plus Mendel's portrait, and 1 more image for the
  unit opener photo.
* There are 9 tables:
  * the contents of Fig. 3
  * the Punnett squares of Figs. 7 and 8
  * the contents of Fig. 9
  * the two outcomes of Fig. 10
  * the 4 × 4 Punnett square of Fig. 11
  * جدول (١)
  * 2 small Punnett tables inside the model answers of النشاط (٣) and (٤)
* Questions: 36 book questions and 20 added questions.
* There are 3 scene placeholders. Their proposals are in `SCENES-a.md`:
  * `scenes/u4-pea-crossing.json` (u4l1, p97)
  * `scenes/u4-test-cross.json` (u4l2, p104)
  * `scenes/u4-dihybrid-peas.json` (u4l2, p105)

  Part B's `u4-chromosome-cross` already covers meiosis and a sampled mouse cross with a 4 × 4 mode, so the part A
  scenes cover Mendel's technique, the test cross as an inference game, and the seed sorting of Fig. 11 /
  جدول (١).

### unit.json (owned by part A)

* `titleEn` is «Principles of Genetics», read from `figures.json`. The book prints «Principles Of Genetics».
* `objectives` holds the 7 objectives of «أهداف الوحدة», verbatim.
* `image` and the opener `blocks` are the cat photo, `crop:92:0.188,0.264,0.812,0.536`, with its printed caption
  «جيل الأبناء يحمل صفات الآباء».
* There is no `intro`, because the unit opener has no paragraph text.
* `id`, `number`, `color`, `pages`, the lesson includes and `questions` are unchanged.

## Lesson boundary with part B

u4l2 ends with the box of «قانون التوزيع الحر للصفات» at the bottom of PDF 106. The closing sentence of that
topic and النشاط (٥) (top of PDF 107) are in part B's range. Part B already transcribed them at the start of
`l3.json` (blocks 1–2 and `u4l3-q01`), so I did **not** repeat them, and nothing is duplicated.

## In-text questions

The book scatters many questions through the text. Some are guiding questions that the next paragraph answers;
others are questions about a figure, research questions, or activities. I kept every one of them **in the text**
at its place, and also converted every one into a book question (`source.kind: "book"`) with a model answer:

* u4l1: 11 questions
* u4l2: 25 questions, including the five «ادرس الشكل (٦)» questions and the five questions beside Fig. 8

Two Fig. 6 counts are `numeric`: 2 phenotypes and 3 genotypes. The rest are `open`, because the answers are
genotypes, ratios or explanations. I did not use `fill` for genotype answers, because the normalised text match
is case-insensitive and would accept `RR` for `rr`.

## Typos in the book, corrected silently in the text

| page | printed | written |
|---|---|---|
| 93 | الشكل (١) «الابناء تشبه الآباء» | الأبناء |
| 94 | اصبح راهباً | أصبح |
| 94 | Pisum Sativum | Pisum sativum (the species name is lower case) |
| 95 | «ما المقصود بالأزهار الخنثى؟ لاحظ الشكل (١)» | الشكل (٢): the flower drawing is Fig. 2, and Fig. 1 shows people |
| 97 | تأكدمن | تأكد من |
| 98 | وأعتبرت / أعتبر | واعتُبرت / اعتبر |
| 98 | المتنحيه | المتنحية |
| 98 | عند تزاوج فردان | فردين |
| 99 | ينعزلان عن بعضها (law box) | بعضهما |
| 99 | أومتنحية | أو متنحية |
| 100 | يدل عل / إلتقاء / البـازلا / قدتكون | على / التقاء / البازلاء / قد تكون |
| 101 | Punnet Square | Punnett Square |
| 101 | المونثة / معرفه | المؤنثة / معرفة |
| 102 | «…في جيل الأبناء الثاني، وذلك كما في الشكل (٧)» | الشكل (٨): Fig. 8 is the F1 × F1 square, and Fig. 7 is P × P |
| 103 | أن كثير من الصفات | أن كثيراً من الصفات |
| 105 | أجرى تلقيح خلطي | أجرى تلقيحاً خلطياً |

These spellings are kept exactly as printed:

* «كروموزوم» and «كروموسوم»: the book uses both
* «فينا» for Vienna
* «النبات ذات الأزهار»
* «(Rr + RR)» on p100
* the law statement on p106, which begins «العاملين الوراثيين…»: it is the accusative after «ينص على أن» in the
  sentence before it

## Scientific and historical errors in the book (handled with added `note` callouts)

1. **Mendel's biography (p94).** The box says Mendel «اصبح راهباً ومدرساً للعلوم والرياضيات في جامعة فينا عام
   ١٨٤٣م». He actually entered St Thomas's Abbey in Brno in 1843, studied (as a student, not a teacher) at the
   University of Vienna in 1851–1853, and then taught at a secondary school in Brno. He became abbot in 1868, and
   he presented his results in 1865 before they were published in 1866. The callout «تدقيق تاريخي» says this.
   The box is kept as printed.
2. **Fig. 4 (p97)** is captioned «التلقيح الذاتي للأزهار», but it shows an insect carrying pollen from one lily-like
   flower to another, which looks like cross-pollination. The callout «ملاحظة على الشكل (٤)» explains that in pea,
   self-pollination happens inside the closed flower, and that insect transfer between two flowers is
   cross-pollination unless both flowers are on the same plant.
3. **«وقد سمى مندل العامل الوراثي للصفة (أليل Allele)» (p99).** Mendel did not use this word. «allelomorph»
   comes from Bateson (1902) and «gene» from Johannsen (1909). An allele is one alternative form of a gene. The
   callout «تدقيق تاريخي» says this.
4. **Human examples of Mendel's first law (p103).** The book gives «لون العين العسلي على الرمادي أو الأزرق» and
   «لون الجلد الأصفر على الأبيض». Both are polygenic, and the book itself treats skin colour as polygenic in u4l4.
   The callout «تبسيط علمي» says so and gives albinism as a true single-gene human example. The book's sentence is
   kept.

These are noted here only, with no callout:

* p96 says Mendel obtained pure lines «متبعاً نظام التهجين». Pure lines come from repeated self-pollination, as
  the book's own step ١ on p97 says. The next page corrects it in effect, so I added no callout.
* p103 «تسود صفة الأنف المدببة على الأنف المفلطحة» is a folk example of doubtful genetics. The «تبسيط علمي» callout
  covers the human examples in general, and this one is not named.
* p98, sub-step د ends «(تلقيح ذاتي)» after describing the bag that keeps out foreign pollen. The meaning is
  unclear, and the words are kept as printed.

## Questions answered with an assumption

* **`u4l1-q02`, `q03`, `q04`** (the three guiding questions on p93: how genetics developed, how offspring inherit,
  how similarity and variation arise). The answers are compiled from the lesson's own text.
* **`u4l1-q07`** «ما المقصود بالأزهار الخنثى؟». The book gives no definition here, so the answer comes from the
  flower anatomy of unit 3 and Fig. 2.
* **`u4l1-q09` (النشاط ١)** and **`u4l2-q19`** («ابحث عن صفات أخرى…») are open-ended. The model answers use the
  book's own examples and add a few safe single-gene examples:
  * albinism in humans
  * vestigial wings in Drosophila
  * black/white coat in guinea pigs
  * brown/white in mice (from u4l3)
  The explanation of `u4l2-q19` warns against polygenic examples.
* **`u4l2-q10`** is built from the book's own procedure steps ١, ٢ and ٦ for Fig. 7. The book prints these as
  instructions, not as a numbered question.
* **`u4l2-q22`** «اذكر أمثلة أخرى لزوجين من الصفات المتضادة»: I read this as two-trait combinations, like the
  book's own example «زهرة وردية إبطية وزهرة بيضاء قمية».

All genetics answers were verified in Python with exact fractions:

* RR × rr, Rr × Rr, rr × rr and Rr × rr
* TT × tt → Tt → 1 : 2 : 1 and 3 : 1
* GG × gg → the same pattern
* the dihybrid RrYy × RrYy:
  * 9 : 3 : 3 : 1
  * 12 yellow : 4 green and 12 round : 4 wrinkled
  * genotype counts 1/2/2/4, 1/2, 1/2 and 1, matching جدول (١)
* all 16 cells of the Fig. 11 grid checked against their gametes
* added numerics: 924/4 = 231, 25 %, 80/2 = 40, 560/16 = 35

## Figures and crops

* `fig:` boxes from `figures.json`:
  * p093-2 (Fig. 1)
  * p094-1 (Mendel's portrait, which has no caption in the book)
  * p095-1 (Fig. 2)
  * p097-1 (Fig. 4)
  * p097-2 (Fig. 5)
* p092-1 (a box on the «أهداف الوحدة» label) and p093-1 (the «أساسيات علم الوراثة / Principles of Genetics»
  banner) are decorative, so they are not used. The banner is written as a level-2 heading.
* Manual crops, used because there is no `figures.json` box (pages 98–106 have none; the figures are vector
  drawings) or because the box was wrong. All were rendered and checked: labels are inside, and no caption or body
  text is included.
  * unit photo: `crop:92:0.188,0.264,0.812,0.536`
  * Fig. 3: `crop:96:0.19,0.177,0.812,0.637`. The title bar «الشكل (٣) الصفات المتضادة…» is left out, because it is
    the caption.
  * Fig. 6: `crop:101:0.188,0.149,0.623,0.427`
  * Fig. 7: `crop:102:0.188,0.159,0.487,0.387`
  * Fig. 8: `crop:102:0.188,0.549,0.487,0.759`
  * Fig. 9: `crop:103:0.188,0.150,0.487,0.273`
  * Fig. 10: `crop:104:0.188,0.458,0.812,0.698`. The caption «الشكل (١٠)» is printed **inside** the figure frame,
    between the two Punnett squares, and cannot be cut out without cutting labels, so it stays in the crop.
  * Fig. 11: `crop:105:0.188,0.149,0.592,0.582`
* The vector figures (3, 7, 8, 9, 10, 11) are also given as `table` blocks, so their content is searchable and
  readable without the image.

## Layout decisions

* Mendel's numbered steps (p97–98, and p105 for the two-trait experiment) are interrupted by figures, a sub-list
  (أ–د) and page breaks. They are written as paragraphs that start with the printed number («١– …»), because list
  blocks cannot start at a given number. Other units do the same. The sub-steps أ–د are one `abjad` list on
  page 97. Sub-step د is printed at the top of p98.
* Item ٥ of «اختار مندل نبات البازلاء…» (p95) carries the two sub-questions printed under it, as line breaks inside
  the list item.
* The p94 box about Mendel's life is a `callout` `history`, with a bullet list and the portrait.
* In Fig. 6 the figure itself is on p101 after the questions about it (p100). The book's order is kept.
* In جدول (١) the merged cells (phenotype and ratio) are written once, in the first row of each group, and left
  empty in the rows below.

## Illegible or uncertain text

* No body text was illegible. The OCR of the figure labels on pp. 96 and 101–106 is garbled. I read those labels
  from 150 dpi images and from 250 dpi crops of the PDF (pp. 94, 97 and 99), and checked the genotype letters
  against the `english` entries of `figures.json`.
* On p98, in step ٥, the printed order of «(F2)» and «(Second Filial Generation)» is read from the layout as
  «(F2) (Second Filial Generation)». In step ٤ it is «(First Filial Generation) أو (F1)».

## Not done / left for others

* The three scenes are proposals only. No scene JSON was written. The validator shows the expected «scene not
  written yet» warnings for them.
* `review.json` is part B's duty and was not touched. Its questions tagged u4l1/u4l2 agree with the text written
  here.
* Validation: `python3 tools/qbook.py validate books/biology-12/src --source --partial` gives **0 errors**. The
  only warnings from part A are the three expected «scene not written yet» warnings.

## Verification

An independent verifier checked part A (PDF 92–106) against the page images, with 250–600 dpi zooms of the
PDF where the 150 dpi image was not clear enough.

### What was checked

* **Completeness and order.** Every page from 92 to 106 was compared block by block with `u4/l1.json`,
  `u4/l2.json` and `unit.json`. All paragraphs, guiding questions, the Mendel box, the lists, the 4 activities,
  both law boxes, the 11 numbered figures, the portrait and جدول (١) are present and in order. The boundary with
  part B (the closing sentence and النشاط (٥) at the top of PDF 107) is in `l3.json` and is not duplicated.
* **Wording.** A word-level diff against the OCR was run for every page. Every difference was read on the image.
  Apart from the correction below, all differences were OCR noise or typo fixes already listed above.
* **Genetics.** Every cross was recomputed in Python with exact fractions: RR × rr, Rr × Rr, rr × rr, Rr × rr,
  TT × tt → Tt × Tt, GG × gg → Gg × Gg, and RrYy × RrYy. The dihybrid cross gives 9 : 3 : 3 : 1, 12 : 4 for colour
  and 12 : 4 for shape. The genotype counts 1/2/2/4/1/2/1/2/1 match جدول (١). All 16 cells of the Fig. 11 table
  were checked against their gametes. The added numerics are correct: 924/4 = 231, 25 %, 80/2 = 40 and
  560/16 = 35. The mcq keys, truefalse values and corrections, fill accept lists, match pairs and order keys were
  also checked.
* **Book questions.** All in-text questions and activities in the range are present, with `source.kind: "book"`,
  `page` and `ref`: 11 in u4l1 and 25 in u4l2.
* **Added questions.** All 20 were checked. Each has one defensible answer and agrees with the text.
* **Figures.** All 13 image references were rendered from the PDF and inspected.
* **Scenes.** The 3 placeholders sit next to Fig. 5, Fig. 10 and Fig. 11. The proposals in `SCENES-a.md` are
  concrete enough to build.
* **unit.json.** The 7 objectives were compared word for word with p92.

### Corrections

| page | file | what |
|---|---|---|
| 100 | l2.json block 4 | transcription: «ستلاحظ» → «سنلاحظ», as printed (checked at 600 dpi) |
| 101 | l2.json block 12 | transcription: the book's «Reginald Crundell Punnett» is a misspelling of the geneticist's name and is now «Reginald Crundall Punnett» (an obvious typo, like «Punnet Square») |
| 101 | l2.json Fig. 6, and `image` of u4l2-q02…q06 | figure: the crop's bottom edge (y1 = 0.427) caught the top of the «ل» of the caption «الشكل (٦)». y1 is now 0.425 in all 6 references. |
| 94 | l1.json u4l1-q06 | metadata: `page` 95 → 94. The question «لماذا اختار مندل نبات البازلاء لتجاربه؟» is printed at the bottom of PDF 94, and its answer list is on 95. |

No answers, notation or added questions needed changes.

### Still uncertain

* Nothing new. The items in «Illegible or uncertain text» above still stand: the order «(F2) (Second Filial
  Generation)» on p98 agrees with the bidi layout of the printed line.
* The validator gives 0 errors. The only part A warnings are the 3 expected «scene not written yet» warnings.

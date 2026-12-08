# Unit 4 «أساسيات علم الوراثة», part B: extraction notes

Part B covers PDF pages 107–126 (printed ١١١–١٣٠). Page numbers in the JSON are PDF page indexes, where
printed = PDF + 4.

## Lessons written

| id | title | PDF pages | top-level blocks (with nested) | image blocks | book Q | added Q |
|---|---|---|---|---|---|---|
| u4l3 | دور الكروموسومات في الوراثة | 107–117 | 66 (74) | 5 | 21 | 10 |
| u4l4 | الوراثة والجنس | 118–124 | 55 | 7 | 30 | 10 |
| review | تقويم الوحدة | 125–126 | – | – | 32 | – |

Totals: 121 top-level blocks (129 counting the blocks inside examples). There are 12 image blocks covering the
book's 11 figures (الشكل ١٢ to الشكل ٢٢). Fig. 22 is split into two crops. The tables are: جدول (٢), جدول (٣),
the Punnett squares of figures 14, 15, 18 and 22, and one added summary table. There are 83 book questions (21 +
30 + 32 review) and 20 added questions. There are 3 scene placeholders, and their proposals are in `SCENES-b.md`:

* `scenes/u4-chromosome-cross.json` (u4l3, p109)
* `scenes/u4-blood-groups.json` (u4l3, p115)
* `scenes/u4-linkage-crossover.json` (u4l4, p123)

The review has 32 questions:

* Q1 is split into r01a–r01f, and Q3, Q16 and Q19 are each split into a and b.
* Each question carries a `lesson` tag:
  * Q1 a, c, e and Q3 → u4l1
  * Q1 b, d, f, Q2, Q4 and Q11–Q13 → u4l2 (Q1 b moved from u4l1 in verification)
  * Q14–Q20 and Q24 → u4l3
  * Q5–Q10 and Q21–Q23 → u4l4

Q1–Q4 and Q11–Q13 belong to part A's lessons. I answered them from the text on PDF pp. 93–106 and wrote them
in that text's wording.

## Lesson boundary (please read, part A)

The top of PDF 107 (printed ١١١) is **not** the start of «دور الكروموسومات في الوراثة». It holds the closing
paragraph of the previous topic «قانون التوزيع الحر» and **النشاط (٥)** (green/inflated × yellow/constricted pea
pods, $GG\,II$ × $gg\,ii$). The lesson banner appears only below it.

* Page 107 is in my range, and u4l2's stub page range is [100, 106]. So I kept this material at the start of
  u4l3, with an added callout «تتمة الموضوع السابق» that explains it.
* When I checked, part A's `l2.json` was still an empty stub, so the content is not duplicated.
* If part A also transcribes النشاط (٥), one copy should be dropped. In my file it is block 1–2 and question
  `u4l3-q01`.

I did not edit `unit.json`, `l1.json` or `l2.json`.

## Typos in the book, corrected silently in the text

| page | printed | written |
|---|---|---|
| 107 | Allels | Alleles |
| 107 | Bovri | Boveri |
| 108 | Johanson | Johannsen (the fill question `u4l3-g03` accepts both spellings) |
| 110 | HaemogIobin (capital I) | Haemoglobin |
| 115 | Rheusus Factor | Rhesus Factor |
| 107 | «تم حصول تلقيح ذاتي» | «ثم حصول تلقيح ذاتي» |
| 118 | (y) in one place, for the Y chromosome | (Y) |
| 119 | جدول (٣) prints the male genotypes as $X^{B}y$ / $X^{b}y$ | $X^{B}Y$ / $X^{b}Y$ |
| 124 | Fig. 22 grid, row aBc / column Abc: «AcBabc» | $AaBbcc$ |
| 124 | Fig. 22 grid, row abC / column abC: «aabbcC», which would be a duplicate of the cell to its left | $aabbCC$ |

All 64 cells of the corrected grid were checked in Python against the gamete products. Cells such as «aABbcc»
keep the printed letter order and were not re-sorted.

## Scientific errors and simplifications in the book (handled with added `note` callouts)

1. **Co-dominance definition (p112).** The first sentence of the co-dominance section says the hybrid's
   phenotype is *between* those of the two pure parents («يكون شكله وسطاً بين شكلي الأبوين النقيين»). That is the definition of incomplete dominance. The callout «تصحيح علمي»
   gives the correct meaning: both alleles are fully expressed, like the roan cow's red and white hairs and blood
   group AB. The book's own example sentence («شعرة حمراء وشعرة بيضاء») already supports this.
2. **Thalassemia (pp. 110–111).** The book presents $H^{A}$ / $H^{F}$ as an incomplete-dominance pair: an
   "adult haemoglobin" gene and a "fetal haemoglobin" gene. The callout «تبسيط علمي» explains the real mechanism:
   a β-globin mutation reduces adult haemoglobin, and fetal haemoglobin persists. I kept the book's symbols and
   answered the activities in the book's model.
3. **Diabetes listed as X-linked (p119).** «مرض البول السكري» is not an X-linked trait. The callout «تصحيح علمي»
   names the X-linked condition (nephrogenic diabetes insipidus). The book's sentence is kept as printed.
4. «صفة الشعر الكثيف في الأذن» (hairy ears) is presented as Y-linked. This is a classic textbook claim that is now
   doubted, but I left it without a callout because it is a common syllabus statement.

## Questions answered with an assumption

* **النشاط (٧)** (hospital report on thalassemia and sickle-cell anaemia) is a field activity. `u4l3-q08` is
  open and lists what the report should contain. Numbers come from the hospital, and the causes and symptoms
  come from the book.
* **النشاط (١٠)**: the father is group A, Rh⁺ hybrid, and the mother is AB, Rh⁻. The activity's expected answer
  includes group B, which is possible only if the father is $I^{A}i$, so I assumed that. If the father were
  $I^{A}I^{A}$ no B would appear. The assumption is stated in the answer.
* **Corn lethal-gene question (p117) and review Q24**: the book gives no symbols. I used G / g and said so in the
  explanation.
* **Review Q1 «الصفة»**: the book gives no explicit definition. The answer is built from the u4l2 text.
* **Review Q3b** (why humans are poor experimental material): the book gives no answer. The answer is inferred
  by contrast with the pea's advantages, and the explanation says so.
* **Review Q23** (white forelock as X-linked recessive) is hypothetical as printed («إذا كانت…»). I used the
  symbols $X^{W}$ / $X^{w}$.
* Some answers add short explanations that are not in the book, and each explanation marks them as additions:
  * crossing over increases variation, which aids adaptation (`u4l4-q22`)
  * chiasma / breakage detail (`u4l4-q23`)
  * nutrition also affects height (`u4l4-q25`)
  * premarital screening (`u4l3-q08`)

All genetics answers were verified in Python with exact fractions. This covers:

* the 9 : 3 : 3 : 1 crosses and the ABO and Rh crosses
* Activity 10: A⁺ ¼, A⁻ ¼, and AB⁺, AB⁻, B⁺, B⁻ ⅛ each
* lethal genes: 2 : 1 for yellow mice, 3 : 1 at germination for corn
* colour blindness and baldness: ¾ of sons and ¼ of daughters bald from $b^{+}b$ × $b^{+}b$
* the polygenic 1 : 6 : 15 : 20 : 15 : 6 : 1 distribution, where $AaBbCc$ = 8/64 and the 3-capital class =
  20/64
* every review problem (Q11–Q24)

## Figures and crops

* `fig:` images from `figures.json`: p109-1 (Fig. 12), p117-1 (Fig. 16), p119-1 (Fig. 17), p120-1 (Fig. 18),
  p121-2 (Fig. 19), p122-1 (Fig. 20) and p123-1 (Fig. 21).
* The banners p107-1, p118-1, p121-1 and p123-2 are decorative lesson and section title bars, so they are written
  as headings, not images.
* Figures 13, 14 and 15 (pp. 112, 114, 115) are vector drawings with no entry in `figures.json`. They are
  `crop:` images inside the example blocks, and each Punnett square is also given as a table.
* Fig. 22 (p124) has no `figures.json` entry. It is two crops:
  * parents and F1: `crop:124:0.188,0.258,0.532,0.428`
  * the 8 × 8 grid with its gamete labels: `crop:124:0.188,0.424,0.812,0.705`, re-rendered and checked; all
    labels are inside.
  The full grid is also a `table`. The two crops overlap by a few pixels at the F1-gametes arrow.
* An added summary table (`origin: added`) under Fig. 22 groups the 64 offspring by number of capital alleles.
  The colour names for the 1-, 2-, 4- and 5-allele classes (أبيض، فاتح، أسمر داكن، أسود) are my wording, because the
  figure shows these only as shading.

## Notation

* Genotypes are inline QMath, Latin left to right as printed: $I^{A}i$, $X^{B}X^{b}$, $b^{+}b$, $H^{A}H^{F}$,
  $Rh^{+}$. In the linkage figures, linked pairs are written $(AB)(ab)$ as in the book's labels.
* Ratios are written with spaces around the colon («٣ : ١») so they read correctly in RTL. Percentages are kept
  outside math.
* In Punnett tables the corner cell is «♀ \ ♂» or «♂ \ ♀» as the figure shows: rows \ columns.

## Illegible or uncertain text

* No body text was illegible. The OCR of the figure labels on pp. 112, 114, 115, 121, 122 and 124 is garbled. I
  read those labels from the page images, and the alt texts and tables reflect the images.
* In Fig. 18 (p120), the woman in the $bb$ cell is drawn with thin hair rather than clearly bald. I described the
  cell as the text says (امرأة صلعاء).

## Not done / left for others

* The three scenes are proposals only. No scene JSON was written, and the validator shows the expected
  "scene not written yet" warnings for them.
* `glossary`, `front` and `unit.json` are not my duties and were not touched.

## Verification

Independent check of part B (PDF 107–126, printed ١١١–١٣٠) against the 150 dpi page images, 250–300 dpi crops
of the original PDF where needed, the OCR and the `english` entries of `figures.json`.

### What was checked

* **Completeness and wording, page by page.** Every block of `l3.json` (pp. 107–117) and `l4.json`
  (pp. 118–124) was compared with the page image. A word-level diff against the OCR found no missing paragraph,
  list item, activity, table or question.
* **Book questions.** Every in-text question, activity and review question in the range is present with
  `source.kind: "book"`, a `page` and a `ref`:
  * u4l3 has 21
  * u4l4 has 30
  * the review has 32 (Q1–Q24, with Q1, Q3, Q16 and Q19 split)
* **Answers.** Every genetics answer was recomputed in Python with exact fractions, including:
  * the dihybrid crosses for النشاط ٥ and ٦
  * Fig. 12, النشاط ٨, Fig. 14 and النشاط ٩
  * Fig. 15 and النشاط ١٠ (¼, ¼, ⅛ × 4)
  * the lethal genes (2 : 1 among survivors; 3 : 1 for corn at germination)
  * the colour-blindness, haemophilia and white-forelock crosses
  * baldness (¾ of sons, ¼ of daughters)
  * the 64-cell polygenic grid (1 : 6 : 15 : 20 : 15 : 6 : 1, and the seven 3-capital genotypes 8 + 6 × 2)
  * review Q11–Q24: Q12 gives 5474 / 1850 = 2.96 and an expected 5493 : 1831; Q15 gives the possible-group sets
    of each family
  All agree with the model answers. The answers to review Q1–Q4 (part A's topics) were checked against the
  text of PDF 93–106.
* **Fig. 22 grid.** All 64 cells were re-read from `figures.json` and checked locus by locus against their row
  and column gametes. The converter's two corrections («AcBabc» → $AaBbcc$ and the duplicate «aabbcC» →
  $aabbCC$) are right. No other cell is wrong.
* **Figures.** All 12 image references were rendered and inspected: the `fig:` boxes p109-1, p117-1, p119-1,
  p120-1, p121-2, p122-1 and p123-1, and the `crop:`s for Figs. 13, 14, 15 and the two halves of 22. Each shows
  the whole figure with its labels and no caption or body text, so no crop needed changing.
* **Notation.** There are no QMath relations or arrows in these files. The «←» arrows in RTL answers point in the
  reading direction. The ratios read correctly: the printed «٢:١» in review Q14 is black : yellow = ١ : ٢, which
  was confirmed from the PDF text layer.
* **Added questions.** Each lesson has 10. Each was re-solved and has exactly one defensible answer. None needed
  rewriting.
* **Scenes.** The three placeholders sit next to their content. The proposals are concrete.

### Corrections made

1. **p122, Fig. 20: a book error the converter missed** (figures/science). The figure prints «سوداء اللون طويلة
   الأجنحة» under $(Ab)(ab)$ and «رمادية اللون قصيرة الأجنحة» under $(aB)(ab)$. With A = grey and B = long (the
   parents' symbols), these two labels are swapped. I made these changes:
   * added a `note` callout «ملاحظة على الشكل (٢٠)» after the figure
   * added a remark to the figure's alt text
   * fixed the model answer of `u4l4-q19` (it had copied the swapped labels) and added a warning to its
     explanation
   * fixed the same swap in scene 3 of `SCENES-b.md`, so the flies are built from the alleles
2. **review `u4-r03a`** (answer): «يمكن زراعته أكثر من مرة في العام الواحد» → «٣–٤ مرات في العام الواحد», as
   printed on PDF 95.
3. **p119, hairy ears** (science): extended the existing «تصحيح علمي» callout with one sentence. It says that the
   Y-linkage of hairy ears is an old textbook example that modern studies have not confirmed.
4. **review `u4-r20`** (answer explanation): added a note that the pink snapdragon is incomplete dominance,
   although the book's co-dominance paragraph describes an "intermediate" hybrid.
5. **p117, block 60** (transcription): removed the dash the converter had added before «ما نتيجة تزاوج…». The
   book prints no dash here.
6. **`u4l3-q03`, `u4l3-q04` and `u4l4-g07`** (answers, format): exact counts now use `absTolerance: 0.5` instead of
   `tolerance: 0`, as SPEC §7.3 recommends.
7. **review `u4-r01b`** («الصفة»): `lesson` changed from u4l1 to u4l2, because the answer is built from the u4l2
   text (PDF 100).

### Still uncertain

* As before, part A's `l2.json` is still an empty stub. If part A also transcribes النشاط (٥) (top of PDF 107),
  one copy, `u4l3-q01` and blocks 1–2 of `l3.json`, should be dropped.
* There are four assumptions that the book does not settle:
  * النشاط (١٠) assumes the father is $I^{A}i$
  * the G/g symbols for corn are our own
  * the answer to review Q3b is inferred
  * the answer to review Q1 «الصفة» is built from the text
* The colour names for the 1-, 2-, 4- and 5-allele classes in the added Fig. 22 summary table are the
  converter's wording, not the book's.
* Validation: `python3 tools/qbook.py validate books/biology-12/src --source --partial` gives 0 errors. The only
  warnings from part B are the three expected «scene not written yet» warnings.


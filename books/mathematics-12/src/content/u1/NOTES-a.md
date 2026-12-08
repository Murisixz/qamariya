# Unit 1 «الأعداد المركبة», part A: extraction notes

Part A covers PDF pages 9–25 (printed 7–23): lessons u1l1–u1l3, plus `unit.json` and the front matter
(`content/front.json`, PDF 3–8). Part B (u1l4–u1l6, `NOTES-b.md`, `SCENES-b.md`) belongs to another
agent and was not touched.

## Lessons written

| id | title | PDF pages | blocks (top level / all, nested included) | figures | book questions | added questions |
|---|---|---|---|---|---|---|
| u1l1 | العدد المركب | 9–14 | 50 / 76 | 3 | 45 | 9 |
| u1l2 | جمع وطرح الأعداد المركبة | 14–18 | 40 / 64 | 2 | 17 | 9 |
| u1l3 | ضرب وقسمة الأعداد المركبة | 18–25 | 59 / 98 | 1 | 51 | 10 |
| **total** | | | **149 / 238** | **6** | **113** | **28** |

Scenes: 3 placeholders (`scenes/u1-powers-of-i.json` in u1l1 p10, `scenes/u1-add-subtract.json` in
u1l2 p16, `scenes/u1-conjugate.json` in u1l3 p21), described in `SCENES-a.md`.

Book questions are counted per item: each «تدريب» part and each lettered part of an exercise is one
question (e.g. تمارين (١ – ١) [١] has ten parts أ–ي → `u1l1-q05a`…`q05j`). One more book question per
lesson comes from a question the text asks the reader: u1l1-q04 («هل √−٥٠ تخيلي صرفاً ؟»), u1l2-q01
(«وعلى الطالب إثبات ذلك» for associativity), u1l3-q02 («وليس (٢ت + ٥) ……. لماذا ؟»).

### Page ranges changed from the stubs

The stubs gave l1 [9, 13], l2 [14, 17], l3 [18, 24]. In the book each lesson's exercises run onto the
first page of the next lesson, so the ranges are now:

- u1l1 [9, 14]: تمارين ومسائل (١ – ١) start at the bottom of p13; parts [٣](جـ)–[٦] are on p14, above
  the heading «١ – ٢».
- u1l2 [14, 18]: تمارين ومسائل (١ – ٢) are all on p18, above the heading «١ – ٣».
- u1l3 [18, 25]: تمارين ومسائل (١ – ٣) start on p24 ([١]–[٣]); parts [٤]–[١٢] are at the top of p25,
  above the heading «١ – ٤». Part B's u1l4 starts with that heading on p25 and does **not** contain
  these exercises, so they are in u1l3 (`u1l3-q07a` … `u1l3-q15`, page 25). Nothing in part B's files
  was changed. The lesson list in `unit.json` is unchanged.

### unit.json

Added `titleEn: "Complex Numbers"`. The book prints no unit objectives, no unit introduction text and no
opening photo for unit 1 (PDF 9 starts directly with the unit banner and lesson ١ – ١), so `objectives`
stays `[]` and there is no `intro`, `image` or opener `blocks`. `id`, `number`, `color`, `pages`,
`lessons` and `questions` are unchanged.

### front.json (front duty)

- `credits`: title page (PDF 3: authors, reviewers, coordination, proof-reading, supervision, design)
  and the higher curriculum committee from PDF 4, one group per line, with the line «قررت اللجنة العليا
  للمناهج طباعة هذا الكتاب». The national anthem on PDF 4 is not transcribed (as in the other books).
- `edition`: «١٤٣٨هـ - ٢٠١٧م».
- `foreword`: «تقديم», PDF 5, complete (5 paragraphs and the minister's signature lines).
- `preface`: «المقدمة», PDF 6, complete (the book signs it «المؤلف», singular; kept as printed).
- `sourcePages`: title 3, anthem and committee 4, foreword 5, preface 6, contents 7–8.
- Names on PDF 3 were read from the page image because the OCR is badly broken there (e.g. «عوض حي بن
  البك ري»). Spelling follows the image: «حُمد», «القلذي», «مصفر».

## Notation decisions

- **Rationals:** the book prints the set of rational numbers with a special dotless glyph «ں» (and
  irrationals as «ں» with a bar). It is written **ن** and `\bar{ن}` here. Naturals ط, integers ص, reals
  ح, complex م, `م^{*}` (non-zero complex numbers), `ص^{+}`, `ح^{+}` as printed.
- **Point label «ء»:** figure (١ – ٣) and Example (١ – ٤) label the fourth point «ء» (the traditional
  abjad letter after جـ). Kept as `ء` ($\overrightarrow{و ء}$).
- **Mirrored symbols:** the book's right-to-left typesetting prints ∈ as «∋», ∉ as «∌», and ⇒ as «⟸».
  They are written with their logical meaning (`\in`, `\notin`, `\Rightarrow`).
- The bullet «•» used for multiplication of complex numbers (ع١ • ع٢) is written `\cdot`.
- Mixed numbers are kept as printed: «٣ ½» → `٣ \frac{١}{٢}`, «٨ ½» → `٨ \frac{١}{٢}`.
- Side notes in brackets after equations («[ تعريف ( ١ – ٣ ) ]», «[الجمع تبديلي على ح]») are kept with
  `\qquad [\text{…}]`, as in part B.
- Pairs are written «(س ، ص)» with the Arabic comma, as printed.

## Added content (origin "added")

- One exercise-section paragraph per lesson («حل التمارين والمسائل (١ – x) في قسم الأسئلة …»).
- Three short callouts (`variant: "note"`):
  - u1l1 p11 «تنبيه»: why √−٢ × √−٨ ≠ √١٦ (the rule √أ √ب = √(أب) needs non-negative numbers). The
    book's working is correct; the note only explains the step, because it is the classic error.
  - u1l2 p17 «تنبيه»: the bars in the book's proof of the additive inverse ((س̄ ، ص̄)) are just names
    for unknowns, not the conjugate defined in u1l3.
  - u1l3 p20 «توضيح»: meaning of م* and why 0 has no multiplicative inverse.
- The three `scene3d` placeholders.
- Every book question's worked answer and explanation is mine (the book gives no answers).

## Errors in the book and how they were handled

- **PDF 20 typo:** «للاعداد» (missing hamza) was corrected silently to «للأعداد».
- **تمارين (١ – ٣) [٨], second part (PDF 25):** the book asks for «٢٥ ( أ² + ب² − ٤٨ أ ب )». With
  أ = (٧ + ت)/١٠ and ب = (٧ − ت)/١٠ (conjugates, as the first part shows) the expression as printed is
  ٢٥(٠٫٩٦ − ٢٤) = **−٥٧٦**. The neat result the authors probably meant is ٢٥(أ² + ب²) − ٤٨ أب =
  ٢٤ − ٢٤ = **٠** (the closing bracket in the wrong place). `u1l3-q11b` is a numeric question with
  answer −576, as printed, and its explanation gives the other reading and its value 0.
- Lesson ١ – ٢, the additive inverse proof (PDF 17) ends «−ع = −س − ت ص = −(س + ت ص) = −ع», which is
  circular as written. Transcribed as printed.
- Properties (١), (٢), (٤) of the conjugate (PDF 22) are stated «ع ∈ م*», although they also hold for
  ع = 0. Transcribed as printed; no note.

## Questions answered with an interpretation

- `u1l1-q06e` («−٢ت + √−٢ ت»): read as −٢ت + (√−٢)·ت = −√٢ − ٢ت (real part −√٢, imaginary part −٢).
- `u1l1-q07a`: the result (٣√٧/٢٨)ت is also given in the equivalent form (٣/(٤√٧))ت.
- `u1l1-q07g` (∀ س ∈ ح⁺): simplified to √٥ س⁴ (٣ − ت); the condition makes √(س⁸) = س⁴ unambiguous.
- `u1l3-q07c` (inverse of (٦ + ٥ت)²): first (٦ + ٥ت)² = ١١ + ٦٠ت, then the inverse
  (١١ − ٦٠ت)/٣٧٢١.
- `u1l3-q07d`, `q07e`, `q07f`: the inverse of a fraction is taken as its reciprocal, then simplified.
- Questions whose answer is a drawing (تمارين (١ – ١) [٦], Argand vectors) are `open`: the model answer
  gives the point, its quadrant or axis, and how to draw the vector.
- Questions whose answer is one real number are `numeric` (e.g. `u1l1-q05b` = −1, `q05d` = 0, `q05j` = 0,
  `q07b` = −90, `q07e` = 324; `u1l3-q05a` = 32, `q06d` = −3, `q11b` = −576). Complex-number results and
  proofs are `open` with the full working.

All book answers and all added-question answers were checked with sympy.

## Figures

All 6 figures are `crop:` boxes checked against 150–300 dpi renders:

| figure | page | box | note |
|---|---|---|---|
| (١ – ١) Venn diagram | 9 | 0.09,0.192,0.425,0.336 | caption «شكل (١ – ١)» included |
| (١ – ٢) point (س ، ص) | 12 | 0.105,0.085,0.43,0.325 | clean |
| (١ – ٣) four vectors | 12 | 0.09,0.442,0.492,0.806 | the figure sits beside the text of Example (١ – ٤): a few letters of the body text («.[(» and part of a word) show at the top right of the crop; a tighter box cuts the figure's axis labels. Caption included. |
| (١ – ٤) sum ٥ + ٤ت | 15 | 0.088,0.658,0.4495,0.884 | clean |
| (١ – ٥) difference ١ − ٢ت | 16 | 0.265,0.162,0.63,0.402 | caption included |
| (١ – ٦) conjugate | 21 | 0.09,0.675,0.465,0.902 | caption included |

## Uncertain text

None of the text in PDF 9–25 was illegible. The OCR of these pages is poor for formulas, so all
mathematics was read from the page images (and 2× crops where needed), not from the OCR.

## Not done

Nothing left undone in this part. The scenes themselves are only proposed (placeholders and
`SCENES-a.md`), as the brief asks.

## Verification

Independent check of part A (PDF 3–8 front matter, PDF 9–25 lessons u1l1–u1l3, `unit.json`,
`SCENES-a.md`) by a second agent.

### What was checked

- **Pages.** Every page from PDF 9 to 25 was compared with l1/l2/l3: headings, paragraphs,
  definitions (١ – ١)…(١ – ٥), law boxes, all 13 worked examples (every solution step), تدريب boxes,
  notes, figures and all exercises. Nothing is missing and the order is right. PDF 3–8 were compared
  with `front.json` (credits, edition, تقديم, المقدمة, sourcePages). Mathematics was read from the page
  images and 250–300 dpi crops, not from the OCR.
- **Answers.** All 141 questions (113 book, 28 generated) and the 13 worked examples were recomputed
  independently with sympy: products, quotients, inverses, conjugates and powers of ت; the systems in
  u1l2-q04, u1l3-q08 and q12; Example (١ – ١٠) (two solutions); u1l3-q11 (أ and ب are conjugates; the
  printed bracket gives −576, the other reading gives 0). mcq keys and distractors, truefalse values and
  corrections, match pairs, numeric values and tolerances, and the one fill list (u1l3-g08) were
  checked as well, together with every modelAnswer and explanation.
- **Notation.** No mirrored ∋, ∌ or ⟸ is left; `\in`, `\notin` and `\Rightarrow` are used with
  their logical meaning.
- **Figures.** All 6 crops were rendered and inspected.
- **Scenes.** The three placeholders sit next to the content they explain (the rule for ت^ن on p10;
  after Example (١ – ٧) on p16; after the conjugate definition and «… لماذا ؟» on p21).
  `SCENES-a.md` is concrete. Its formulas were checked, for example the quotient for Example
  (١ – ١٣)(ب): numerator −4 + 19ت, denominator 29, quotient −0.138 + 0.655ت.
- **`unit.json`.** Checked against PDF 9: no objectives, intro or opener image are printed, so the
  current file (titleEn only) is right.
- **Generated questions.** There are 9 in u1l1, 9 in u1l2 and 10 in u1l3; each has one defensible answer.

### Corrections

1. **`front.json`, PDF 5 and 6 (transcription).** In `foreword` and `preface`, the heading
   («تقديم» / «المقدمة») came before «بسم الله الرحمن الرحيم». The pages print the basmala first, so
   the two blocks were swapped in both sections.
2. **u1l1-q08c, PDF 14, تمارين (١ – ١) [٤](جـ) (notation).** The index letter was written ك. On the
   page it is the Baghdad-font glyph with code 0xCA, which is **ن**. The same glyph is used in
   de Moivre's theorem (PDF 35) and in «ن ل ر = ن!/(ن − ر)!» (PDF 53). The stem now reads
   `(١ + ت + ت^{٣})^{٤ ن} = ١ حيث ن ∈ ص^{+}`.
3. **u1l3-q10c, PDF 25, تمارين (١ – ٣) [٧](جـ) (answers).** The modelAnswer began with an
   unfinished fragment («باستخدام الخاصيتين (٥) و (٦): $\overline{(\frac{ع}{\bar{ع}})}$ ؛») that
   stated nothing and was not used. It was replaced by the real first step, «نضرب بسط كل كسر ومقامه
   في مقام الكسر الآخر:». The rest of the proof was already correct.

Two points in the converter's figure table above are wrong; no file change was needed:

- **(١ – ١), p9:** the crop does **not** include the caption. It ends just above «شكل (١ – ١)», so it
  is clean.
- **(١ – ٣), p12:** the crop shows more body text than the table says. The top right holds parts of
  the two problem lines of Example (١ – ٤) («… منها بمتجه قياسي :», «د) −٤ − ٢ت»), at the height of
  the ص label and the ٥/٦ tick labels. The right edge shows «.[(» from «[كما في الشكل (١ – ٣)]».
  Any rectangle that leaves these out cuts ص, the tick labels or the س label, so the box was kept.

Corrections by kind: missing content 0, transcription 1, notation 1, answers 1, figures 0, added
questions 0.

### Still uncertain

- **u1l3-q11b:** the answer is −576, read as printed; the intended value is probably 0. The
  explanation gives both.
- **Figures:** the captions of (١ – ٣), (١ – ٥) and (١ – ٦), and the body text in (١ – ٣), cannot be
  left out with a rectangular crop.

### Validation

`python3 tools/qbook.py validate books/mathematics-12/src --source --partial` gives 0 errors. The only
warnings from part A's files are the three expected «scene not written yet (partial mode)» warnings for
the proposed scenes.

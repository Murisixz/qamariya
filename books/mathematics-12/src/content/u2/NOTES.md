# Unit 2 «مبدأ العدّ ومبرهنة ذات الحدين»: extraction notes

Source: `original/mathematics-12.pdf`, PDF pages 47–75 (printed pages 45–73). One agent did the
whole unit. Its duty was `review`.

## Lessons written

| id | title | PDF pages | remarks |
|---|---|---|---|
| u2l1 | مبدأ العدّ | 47–50 | Tree figure (٢ – ١), the counting principle, examples 2-1 to 2-4, the factorial, exercises 2-1 |
| u2l2 | التباديل | 51–57 | Exercises «تمارين ومسائل (٢ – ٢)» continue on p57 (Q11–Q19), so `pages` is [51, 57] instead of the planned 51–56 |
| u2l3 | التوافيق | 57–66 | Starts just below the end of exercises 2-2 on p57 |
| u2l4 | مبرهنة ذات الحدين | 67–75 | Exercises 2-4 are on p74–75 |

No lessons were merged or split.

`unit.json`:
- `titleEn` is «The Counting Principle and the Binomial Theorem».
- `objectives` stays `[]`, because the book prints no unit objectives.
- There is no `intro`, no `image` and no opener `blocks`. The unit has no opening page or photo; the
  first lesson heading appears directly on PDF p47.

`review.json` stays `{"questions": []}`. The book has no review exercises at the end of unit 2;
unit 3 starts directly on p76.

## Counts

| | l1 | l2 | l3 | l4 | total |
|---|---|---|---|---|---|
| top-level blocks | 21 | 41 | 51 | 43 | **156** |
| blocks incl. nested (example solutions, callouts) | 34 | 69 | 94 | 110 | 307 |
| figures (image blocks) | 1 | 0 | 0 | 0 | **1** |
| book questions | 20 | 37 | 34 | 41 | **132** |
| added questions (`generated`) | 10 | 10 | 10 | 10 | **40** |
| scene3d placeholders | 1 | 1 | 1 | 2 | **5** |

**Book questions.** These are one question per answerable part, numbered `u2lK-qNN` in book order,
with a letter suffix for the parts (`u2l2-q04e` = Exercise 2-2, Q3 (هـ)).
- The تدريب exercises are the first questions of each lesson's list, at the place where the book
  prints them, through a `check` block: u2l1-q01 (تدريب ٢-١); u2l2-q01 (تدريب ٢-٢); u2l3-q01…q05
  (تدريب ٢-٣ to ٢-٧); u2l4-q01…q04 (تدريب ٢-٨ to ٢-١١).
- `source.ref` reads «تدريب (٢ – k)» or «تمارين ومسائل (٢ – k) — السؤال n (part)».
- Every answer was computed or checked with sympy: factorials, ⁿل_ر and ⁿق_ر values, the equations in
  ن and ر (checked by substitution), every binomial expansion (`sympy.expand`), every general/middle/
  constant term, and the numerical approximations.
- `numeric` is used only for single exact numbers (tolerance 0, absTolerance 0.0001). Decimal
  approximations in Exercise 2-4 Q7 accept ± half a unit in the last requested place.
- Expressions, proofs, multi-valued answers (e.g. «ن = ٧ أو ٨», «س = ± ٢») and fractions are `open`
  with a full worked `modelAnswer`.

**Added questions.** Ten per lesson (`u2lK-g01…g10`), mostly `mcq`, `numeric` and `truefalse`, plus
one `fill` per lesson and one `match` in l2. The distractors come from typical mistakes (adding
instead of multiplying, ل instead of ق, taking ر = rank instead of rank − 1, forgetting the circular
division by ن).

## Notation decisions

- Factorial: the book prints the old angle notation everywhere; written `\fact{…}`. An added note
  in l1 (p48) says that $\fact{ن}$ and ن! mean the same thing.
- Permutations `{}^{ن}ل_{ر}` and combinations `{}^{ن}ق_{ر}` (pre-superscript ن), as the book prints them.
- The multinomial coefficient in the ملاحظة on p62 is printed as ن over a list of ن₁ ، ن₂ …;
  written `\binom{ن}{ن_{١} ، ن_{٢} ، \ldots ، ن_{م}}`.
- The summation sign «مجـ» with limits is written `\overset{ن}{\underset{ر = ٠}{مجـ}}`.
- The general term is `ح_{ر + ١}`.
- Definitions (تعريف ٢-١ … ٢-٤) are `definition` blocks. The block has no title field, so the
  book's label «تعريف (٢ – x)» is not shown. The theorem «مبرهنة ذات الحدين (٢ – ١)» and the boxed
  formulas are `law` callouts. The book's box with the counting principle (p48) has no title; I gave
  it the title «المبدأ الأساسي للعد» taken from the sentence that introduces it.

## Figures

- The only figure in the unit is the tree diagram شكل (٢ – ١) on p47: `crop:47:0.16,0.455,0.86,0.665`.
  The end of the body sentence «[انظر شكل (٢ – ١)] :» is printed inside the drawing area at its top
  right. A small piece of it («شكل(٢ – ١)] :») stays in the crop, because cutting it off would also
  cut the top branch of the tree or the word «البداية». The caption itself, below the tree, is not
  in the crop.
- The unit has no other graphs or drawings. Every other boxed item is text or math and is
  transcribed.

## Errors found in the book and how they were handled

1. **p58, definition 2-4.** The condition is printed with the inequality visually inverted (it reads
   as ر ≥ ن). Written as $ر \leq ن$, the only meaningful condition. Not flagged in the text
   because it is a print-direction artefact.
2. **p68, the general term.** The book says «حيث $ر + ١ \leq ن$». This is wrong: the last term is
   ح_{ن+١}, so the condition is $٠ \leq ر \leq ن$. The printed text is kept and an added `note`
   callout («تصحيح») states the correct range.
3. **p59, example 2-11.** ${}^{٦٠}ق_{٢٠}$ is given with «=» although the printed value is approximate
   (and truncated: rounding gives 4.191845 × 10¹⁵). Kept, with an added note giving the exact value
   4191844505805495 and its correct rounding.
4. **p63, example 2-17.** A doubled multiplication sign «× ×» in one line. Fixed silently.
5. **p64, example 2-19 (جـ).** ${}^{٤}ق$ is printed without its subscript ٠. Written ${}^{٤}ق_{٠}$.
6. **p62, ملاحظة.** It speaks of «العناصر المتماثلة» for the multinomial formula, which is confusing
   (example 2-17 distributes *different* people). Kept, with an added note explaining both correct
   readings.
7. **Typos fixed:** «إختيار» → «اختيار»; «للإختيار» → «للاختيار»; «لإنه» → «لأنه»; «من بين ثلاثون» →
   «من بين ثلاثين».

## Book questions answered with an assumption

- **u2l1-q09 (Exercise 2-1, Q8),** six-digit phone numbers ending in ٣ or ٤: 200000, assuming any
  digit may start the number. With no leading zero it would be 180000; both are given in the
  explanation.
- **u2l2-q04e (Exercise 2-2, Q3 هـ):** both roots ن = ٧ and ن = ٨ satisfy the equation, so the
  question is `open` with both values.
- **u2l3-q13 (Exercise 2-3, Q8),** «٣ كتب على الأكثر» from ٨: 92, not counting the empty choice
  (93 if it counts). Both are given in the explanation.
- **u2l3-q16 (Exercise 2-3, Q11),** two committees of four from ten: 3150, treating the committees
  as distinguishable (1575 if they are not). Both are given.
- **u2l4-q06e (Exercise 2-4, Q2 هـ):** the book prints «٣٠ س» as the first term. I checked it at
  500 dpi and it is really «٣٠». The answer comes out awkward, $\frac{٥١٢٠٠٠٠}{٢٧} س^{-١١}$, which
  suggests a misprint (perhaps «٣ س»). The question is answered as printed.
- **u2l4-q11a–c (Exercise 2-4, Q7):** the requested rounding is used as the answer (1.344, 0.99,
  676.52), with the tolerance set to half a unit in the last place.

## Illegible or uncertain text

- None of the text is illegible. The OCR of the math lines is unusable (reversed RTL order, glyph
  substitutions), so every formula was read from the page images and from the PDF's own glyph
  stream (custom font, decoded digit by digit). Where the two disagreed, the glyph stream decided.
- p67–75: superscripts on fractions (for example the exponent of $(\frac{٢س}{٣} - \frac{٣}{٢س})^{٦}$) were
  checked against zoomed crops.

## Anything not done

- The five 3D scenes are proposals only (see `SCENES.md`). The lesson JSON has `scene3d`
  placeholders, so the validator gives «scene not written yet» warnings in partial mode.
- No unit objectives, intro or review questions, because the book has none for this unit.

## Verification

An independent verifier checked the whole unit after conversion.

**What was checked**
- Every page image of PDF 47–75 was compared with the four lesson files, block by block: headings,
  paragraphs, the counting-principle box, definitions 2-1 to 2-4, the theorem and law boxes, every
  solution line of examples 2-1 to 2-32, and every تدريب and exercise part. Unclear places were
  zoomed at 200–500 dpi (p53 numerator of ${}^{ن}ل_{ر}$, p58 ordered pairs, p74 Exercise 2-4 Q1 جـ and
  Q2 هـ). The PDF character positions confirmed the order of the twelve ordered pairs on p58. An
  automatic word comparison against the OCR found no missing paragraph.
- Notation direction: every `\leq`, `\geq`, `<`, `>`, `\in`, `\neq` and arrow in the unit was
  checked. All are in their logical sense (ر ≤ ن on p52, p53, p58; ن، ر ∈ ص⁺ / ط; the arrows
  between solution steps are `\Rightarrow`). p68 «ر + ١ ≤ ن» is the book's own reading (the PDF
  positions put ن to the left of the glyph), so the converter's «تصحيح» note stays.
- Answers: all 172 questions (132 book, 40 added). The 97 `numeric` values were recomputed in
  Python (`math.comb`, `math.perm`, brute-force enumeration for the digit problems of exercises 2-1,
  search over n and r for the equations of exercises 2-2 and 2-3) and tested against the grader's
  tolerance; all match. Every expansion, general, middle and constant term of exercises 2-4 and the
  تدريب 2-8 to 2-11 was recomputed with sympy (`expand`, term formula); all open model answers,
  mcq keys, truefalse values and corrections, the fill accept lists and the match pairs were checked.
  All worked examples 2-1 to 2-32 were recomputed.
- Figure: the only crop (p47, tree diagram) was rendered with pymupdf and viewed.
- Coverage: تدريب 2-1 to 2-11 and all parts of exercises 2-1 to 2-4 are present with `page` and
  `source.ref`. Exercise pages are right (2-2 Q11–Q19 are on p57, 2-3 Q14–Q18 on p66, 2-4 Q4–Q12 on
  p75). The unit has no objectives, opener or end-of-unit review (p46 ends unit 1, p76 starts unit 3).
- Scene placeholders sit next to the content they explain; the numbers in the guided tours were
  checked (e.g. 4 + 6 = 10 in scene 3; 27 : 36 : 32 and ح٦ the largest term in scene 5).

**Corrections**
1. **Answer note, p59, مثال (٢ – ١١)** (`u2l3`): the added note said the printed ٤٫١٩١٨٤٤ × ١٠¹⁵ is
   «rounded to six decimals». It is truncated: 4191844505805495 rounds to ٤٫١٩١٨٤٥ × ١٠¹⁵. The note
   now says so, and the example's `answer` gives the exact value with the correct rounding.
2. **Answer assumption made explicit, p64, مثال (٢ – ١٩) ب** (`u2l3`): the book's 630 silently assumes
   that the president is one of the 7 male students. An added paragraph in the solution states the
   assumption and gives the other reading (president may be a female student: 630 + 4 × ⁷ق₂ × ³ق₂ =
   882).
3. **Added question `u2l3-g09`**: «ⁿقᵣ أكبر من أو يساوي ⁿلᵣ» was false only as a universal claim
   (it holds with equality for ر = ٠ ، ١). It now reads «إذا كان ٢ ≤ ر ≤ ن فإن ⁿقᵣ أكبر من ⁿلᵣ»
   (false), with a correction and an example (⁵ق₂ = ١٠ ، ⁵ل₂ = ٢٠).
4. **SCENES.md**: scenes 2 and 5 used a param named `n`, which SPEC §8.1 forbids for params read
   inside `repeat` (there `n` is the repeat count). Renamed to `np` and `nn`, with a note at the top.
   Scene 5: `p` now ranges 1–4 (the ratio divides by `p`) and `sel` starts at 2 (the ratio needs a
   previous term). Scene 2: `k` is clamped to the number of arrangements.
5. **NOTES.md**: three statements of the converter were wrong and are corrected above: exercises 2-2
   continue on p57 with Q11–Q19 (not Q18–Q20); the text left in the p47 crop is the end of the body
   sentence «[انظر شكل (٢ – ١)] :», not the caption; the ⁶⁰ق₂₀ value is truncated, not rounded. The
   nested block count for l3 is now 94 (307 in total).

Counts by kind:
- missing content: 0
- transcription: 0
- notation: 0
- answers: 2 (corrections 1 and 2)
- figures: 0
- added questions: 1
- scene proposals: 1 (correction 4)

**Still uncertain**
- p47 figure: the crop keeps the fragment «شكل(٢ – ١)] :» of the body sentence. It overlaps the top
  branch vertically and «البداية» horizontally, so no rectangle removes it.
- Exercise 2-4 Q2 (هـ) prints «٣٠ س» (confirmed again at 500 dpi); the awkward answer
  $\frac{٥١٢٠٠٠٠}{٢٧} س^{-١١}$ suggests a misprint, but the printed text is followed.
- Ambiguous book questions keep the converter's reading, with the other value in the explanation:
  2-1 Q8 (200000 / 180000), 2-3 Q8 (92 / 93, the `numeric` grader accepts only 92) and 2-3 Q11
  (3150 / 1575).
- p58 definition 2-4: the PDF puts ر and ن in the opposite order to the paragraph above it; the
  meaning ر ≤ ن is certain either way.

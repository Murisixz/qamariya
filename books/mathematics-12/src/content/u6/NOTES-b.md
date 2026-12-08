# Unit 6 «التفاضل» — part B notes (PDF 185–211, printed 183–209)

## Lessons written

| id | title | PDF pages | blocks (top / all) | figures | tables | book Qs | added Qs |
|---|---|---|---|---|---|---|---|
| u6l7 | مبرهنتا رول والقيمة المتوسطة | 185–189 | 25 / 57 | 3 | 0 | 6 | 9 |
| u6l8 | القيم القصوى | 189–202 | 60 / 161 | 10 | 5 | 21 | 10 |
| u6l9 | دراسة تغيّر الدالة | 202–211 | 32 / 129 | 6 | 6 | 17 | 9 |
| **total** | | | **117 / 347** | **19** | **11** | **44** | **28** |

"all" counts the blocks nested inside examples and callouts too, which is how the validator counts.

### Lesson structure

* There are no merges or splits, and the lesson list in `unit.json` (owned by part A) was not
  touched.
* Two page ranges were widened because the end-of-lesson exercises run onto the first page of the
  next lesson:
  * u6l7 became **[185, 189]**: «تمارين ومسائل (٦ − ٧)» is printed at the top of PDF 189, above
    lesson ٦ − ٨.
  * u6l8 became **[189, 202]**: «تمارين ومسائل (٦ − ٨)» questions ٥–١٢ are at the top of PDF 202,
    above lesson ٦ − ٩.
  * u6l9 stays [202, 211].

### Unit review

* **There is no unit review in the book.** PDF 211 holds «تمارين ومسائل (٦ − ٩)» (the lesson
  exercises of ٦ − ٩), and PDF 212 opens unit 7 «التكامل». So `review.json` stays
  `{"questions": []}`. This is the same situation as units 3 and 4.

### In-text exercises

* تدريب (٦ − ٣) (p191) and تدريب (٦ − ٤) (p196) are book questions u6l8-q01 and u6l8-q02.
* Each has a bold label paragraph and an inline `check` block at its place in the text, as part A
  did.

### Added content in the lesson blocks

Everything else in the lesson blocks is the book's own text. The additions (`origin: "added"`) are:

* 3 scene placeholders
* 4 short correction or clarification callouts, listed below

### Definitions

* There are six definitions (تعريف ٦ − ١ … ٦ − ٦). Each is a `definition` block with
  `title` «تعريف (٦ − n)».
* The book prints **no English terms** on these pages: `figures.json` has only π and the website
  URL. The `termEn` values are standard English names that I added myself:
  * Critical point
  * Inflection point
  * Infinite branch
  * Horizontal asymptote
  * Vertical asymptote
  * Oblique asymptote

## Figures

All 19 figures use **manual crops**, each checked by rendering it with pymupdf. The
auto-detected boxes on these pages either included the caption or body text, cut labels, or were
false positives on heading panels («مثال», «تدريب», «تعريف» frames).

| figure | ref | page | notes |
|---|---|---|---|
| ٦ − ٢ | `crop:185:0.085,0.478,0.499,0.728` | 185 | The «س» axis label is slightly clipped at the right edge. |
| ٦ − ٣ | `crop:187:0.09,0.305,0.381,0.544` | 187 | |
| ٦ − ٤ | `crop:188:0.095,0.075,0.50,0.366` | 188 | |
| ٦ − ٥ | `crop:192:0.13,0.577,0.885,0.776` | 192 | |
| ٦ − ٦ | `crop:193:0.06,0.163,0.50,0.313` | 193 | **The «ص» label at the top of the y-axis is left out.** It sits right under the body-text line «(الافتراضية) أن:», so a rectangle that kept it would include that text. |
| ٦ − ٧ | `crop:194:0.095,0.058,0.41,0.285` | 194 | |
| ٦ − ٨ | `crop:194:0.12,0.383,0.45,0.503` | 194 | |
| ٦ − ٩ | `crop:194:0.12,0.562,0.45,0.645` | 194 | |
| ٦ − ١٠ | `crop:195:0.115,0.258,0.488,0.604` | 195 | |
| ٦ − ١١ | `crop:196:0.094,0.400,0.35,0.565` | 196 | |
| ٦ − ١٢ أ | `crop:198:0.13,0.362,0.41,0.505` | 198 | |
| ٦ − ١٢ ب | `crop:198:0.13,0.558,0.415,0.702` | 198 | |
| ٦ − ١٣ | `crop:200:0.095,0.668,0.365,0.892` | 200 | |
| ٦ − ١٤ | `crop:202:0.095,0.722,0.448,0.868` | 202 | |
| ٦ − ١٥ | `crop:203:0.097,0.615,0.439,0.848` | 203 | |
| ٦ − ١٦ | `crop:204:0.122,0.262,0.409,0.525` | 204 | |
| ٦ − ١٧ | `crop:207:0.095,0.068,0.405,0.31` | 207 | |
| ٦ − ١٨ | `crop:208:0.09,0.52,0.43,0.752` | 208 | |
| ٦ − ١٩ | `crop:210:0.16,0.52,0.63,0.878` | 210 | |

Figures that belong to a worked example are placed inside that example's `solution`:

* ٦ − ٣ in مثال ٦ − ٣١
* ٦ − ١٠ in مثال ٦ − ٣٦
* ٦ − ١١ in مثال ٦ − ٣٧
* ٦ − ١٣ in مثال ٦ − ٤٢
* ٦ − ١٧ in مثال ٦ − ٤٤
* ٦ − ١٨ in مثال ٦ − ٤٥
* ٦ − ١٩ in مثال ٦ − ٤٦

## Tables (sign / variation tables ٦ − ٢ … ٦ − ١٢)

The tables are `table` blocks that reproduce the book's layout.

### Column order

* The columns are given in RTL order. The first cell is the row label (rightmost), then `+∞`, …,
  `−∞` (leftmost), exactly as printed.
* The book's x-axis increases from left to right, and the boundary values have their own columns.
  The empty cells between them hold the interval entries: signs and arrows.

### Symbols

* Arrows are the visual glyphs ↗ (increasing) and ↘ (decreasing), as printed. They are not
  mirrored characters.
* Concavity arcs are written «+ (∪)» and «− (∩)».
* Where the book draws a vertical bar, I wrote «‖». This happens at points where د' and د'' do not
  exist (٦ − ١١ at ٠ and ٥) and at the vertical asymptote (٦ − ١٢ at ١, where the د row holds
  «+∞ ‖ −∞»).
* Point labels and the words «صغرى / عظمى / انعطاف» under values go in the same cell after a line
  break (`\n`).

### Individual tables

* **Table ٦ − ١٠:** the book writes the expressions between the boundary columns 0 and 5. They are
  given in the in-between cells in the same way.
* **Table ٦ − ٥:** it has a fourth, unlabelled row with «صغرى محلية / عظمى محلية / صغرى محلية»,
  kept as printed.

## Answers

* Every book answer and every added numeric or MCQ answer was computed or checked with sympy. The
  checks covered:
  * mean value and Rolle values of جـ (roots, and which lie inside the open interval)
  * critical points, the signs of د' and د''
  * values of the extrema and inflection points
  * limits and asymptotes (a = lim f/x, b = lim (f − ax))
  * intercepts
  * the optimisation problems
* The 17 functions of تمارين (٦ − ٩) were each analysed in full, with domain, limits, one-sided
  limits, f', f'', critical and inflection points and intercepts. Each became an `open` question
  whose model answer follows the book's seven steps.
* The model answers skip the table step and **describe the graph in words**. There are no drawn
  graphs for the exercise answers, so students have to sketch from the description.
* Book exercises whose answer is not a single number are `open`. Only ٦ − ٧ Q1 (أ) (جـ = ٢) is
  `numeric`.

## Book errors, typos and assumptions

### Mathematical errors kept as printed, each with an added `callout` (variant `note`, title «تصحيح» or «تنبيه»)

1. **Table ٦ − ٤ (مثال ٦ − ٣٦, p195):** the د' row shows «٠» under س = −١. But −١ is only an
   endpoint, and د'(−١) = ٨.
2. **مثال ٦ − ٣٨ (p197):** the book says «ليس للدالة قيم قصوى مطلقة». But
   د(س) = س⁴ − ٢س² = (س² − ١)² − ١ has the **absolute minimum −١** at س = ±١. Only an absolute
   maximum is missing.
3. **Table ٦ − ٩ (مثال ٦ − ٤٤, p207):** the د'' row shows «٠» under س = ١. But د''(١) = ٦; the
   second derivative is zero only at ٠.
4. **مثال ٦ − ٣٤ (p191):** «الدالة تزايدية على الفترة ]−∞ ، −١] ∪ [١/٣ ، ∞[». A function is not
   increasing on this union, because د(−١) = ١ > د(١/٣) = −٥/٢٧. It is increasing on each interval
   separately. The added note says so.
   * The same union notation appears again without a note, to keep additions few: مثال ٦ − ٤٠
     (concavity on ]−∞ ، ٠] ∪ [٣ ، ∞[) and مثال ٦ − ٤٥ (intervals of increase and decrease).
   * Answers that I wrote myself say «على كل من … و …».

### Inaccuracies kept without a note

* **مثال ٦ − ٤٥ (p207):** the book says the function has no asymptotes «لأنها كثيرة حدود»
  (because it is a polynomial). In fact |−س² + ٥س| − ٤ is only piecewise polynomial, but the
  conclusion is right.
* **مثال ٦ − ٤٥:** the book calls the corner points (٠ ، −٤) and (٥ ، −٤) both «قصوى» and
  «نقطتا انعطاف». This follows the book's own definition ٦ − ٢, so I kept it. My answers to
  exercises ٦ − ٩ Q5 and Q6 apply the same definition to the corners of |…| and say so.
* **p185:** «لذلك فإن المماس للمنحنى عند النقطة هـ … يساوي ميل القاطع» means *the slope of* the
  tangent. It is kept as printed.

### Obvious typos corrected in the text

* **p187 (مثال ٦ − ٣١), p207 and p208 (مثال ٦ − ٤٥, twice):** «أما» → «إما» (as in «إما … أو …»).
* **p203:** «إما إذا كانت الدالة …» → «أما إذا كانت …».
* **p195, step ٣ of the procedure for absolute extrema:** «د(أ) ، د(جـ)» → «د(أ) ، د(ب)». The
  interval is [أ ، ب].
* **p200, مثال ٦ − ٤١:** the book prints «د (س) = ١٠ − ٢س = ٠» without the prime. It is written
  «د'(س)».
* **p190, مثال ٦ − ٣٣, bullet ٣:** a malformed glyph «ﮐ(س)» stands for د'(س).
* **p195–197:** «الأن» → «الآن», «اطراف» → «أطراف», «يعنى» → «يعني», «التالى» → «التالي».
* **p201, تمارين ٦ − ٨ Q1 (ب):** «٣س٢» is printed without the superscript. It is read as ٣س². The
  question's explanation mentions this.

### Book questions answered with an assumption

* **تمارين (٦ − ٧) Q4 (p189):** «د(س) = س + ١/س تحقق شروط رول ∀ س ∈ [−٢ ، ب]».
  * If ب > ٠, the interval contains ٠, where د is undefined. So the only sensible reading is
    −٢ < ب < ٠.
  * Then د(ب) = د(−٢) = −٥/٢ gives ب = −½ (ب = −٢ is the degenerate root), and جـ = −١.
  * The explanation states the assumption.
* **تمارين (٦ − ٨) Q9:** the book says «نقاط الانقلاب». This is kept, and the answer explains that
  it means «نقاط الانعطاف».
* **تمارين (٦ − ٩) Q10:** «د(س) = س(س + ١)/س». The domain excludes ٠, so the graph is the line
  ص = س + ١ with a hole at (٠ ، ١) and no y-intercept. The answer says so.
* **تمارين (٦ − ٨) Q11 and Q12, and all of (٦ − ٩), «ارسم»:** the sketches are described in words,
  with key points, monotonicity, concavity and asymptotes. Q11 also gives a sample function,
  د(س) = ٤ − (س − ٣)², that satisfies all the conditions.

## Notation decisions

These follow part A where it had decided.

### Derivatives and limits

* Derivatives are written `د'(س)` and `د''(س)`; the book prints دً for the second derivative.
* Limits are written `\underset{س \to …}{نها}`. One-sided limits use `٠^{+}` and `٠^{-}`.

### Intervals and sets

* Intervals use the book's French notation in logical order: closed `[أ ، ب]`, open `]أ ، ب[`.
  Each bracket's orientation was checked with a glyph detector on 400-dpi renders, not by eye.
* The book prints set difference with «/», and it is kept: `ح / \{٢\}`.
* The domain abbreviation is `م.ت`, and the non-zero reals are `ح^{*}`.

### Points and geometric notation

* Points are written (س ، ص) in logical order, which is how the book reads them right-to-left.
* The secant through م and ء is `\overline{م ء}`.
* p208 prints «مَص» with an arrow above it for the y-axis. It is written `\overrightarrow{م ص}`.

### Letters and symbols

* The book's stylised function letters are kept as ر(س) and و(س); هـ is the other function letter.
* Relation symbols are written by meaning: ≥/≤ in مبرهنة ٦ − ٧, ⊂ in مبرهنة ٦ − ١١, ∈/∉, ⇒.

## Not done / limitations

* The model answers to the exercises have no drawn graphs (see above).
* `termEn` values are not printed in the book (see above).
* Scenes: only proposals were written (SCENES-b.md, 3 scenes). The scene JSON files do not exist
  yet, so the validator reports the expected "scene not written yet" warnings in partial mode.

## Verification

An independent check of part B (PDF 185–211, lessons u6l7–u6l9), done after the conversion.

### What was checked

* **Completeness and wording.** Every page image (150 dpi) was read next to the lesson JSON block
  by block, with 220–400 dpi crops where the text was dense. An OCR word diff (Arabic words of each
  OCR page that do not occur in the files) found no missing paragraph, list item, note or question.
  All 18 worked examples (٦ − ٣٠ … ٦ − ٤٦) carry every solution step, and all 11 tables match the
  printed cells (signs, zeros, arrows, labels, the «‖» bars).
* **Notation.** Every `<`, `>`, `\leq`, `\geq` in the blocks was checked against its meaning in
  context (theorems ٦ − ٦, ٦ − ٧, ٦ − ١٠, ٦ − ١١, the piecewise definitions, the notes on
  asymptotes). All are logical. Interval brackets were checked for mathematical sense (open at ∞,
  at excluded points and for جـ); I did not re-run the glyph detector.
* **Answers.** Every book answer and every added answer was recomputed with sympy: the Rolle and
  mean value جـ values, all critical points, extremum values, inflection points, concavity signs,
  asymptotes (a and b limits) and intercepts of the 17 functions of تمارين (٦ − ٩), the
  optimisation problems, the numeric and MCQ keys, and the true/false values.
* **Added questions.** I checked each one for exactly one defensible answer and for agreement with
  the book.
* **Figures.** All 19 crops were rendered with pymupdf and viewed. Each one was checked for the
  whole figure with labels, no caption and no body text.
* **Coverage.** All 44 book questions are present with `page` and `source.ref`: تدريب ٦ − ٣ and
  ٦ − ٤, تمارين ٦ − ٧ (6), ٦ − ٨ (19) and ٦ − ٩ (17).
* **Scenes.** The three placeholders sit next to their examples, and the proposals were read for
  buildability.

### Corrections

1. **u6l8-g06 (added MCQ, p190):** the distractor «]−∞ ، ٠]» was also correct, because
   س² − ٦س is decreasing on every subinterval of ]−∞ ، ٣]. It was replaced by «]−∞ ، ٦]», and the
   explanation was rewritten.
2. **u6l8-q20 (تمارين ٦ − ٨ Q11, p202, model answer):** the sample function ٤ − (س − ٣)² has
   د'(٣) = ٠, so it breaks the condition د'(س) > ٠ for all س ∈ [١ ، ٣]. It was replaced by
   د(س) = (س − ١)(٧ − س)/٢, which has د(١) = ٠, د(٣) = ٤, د'(س) = ٤ − س ≥ ١ and د'' = −١. The
   explanation now shows these checks.
3. **u6l9-q04 (تمارين ٦ − ٩ Q4, p211, model answer):** the sketch step was missing. A step ٦
   now describes the graph through its intercepts, extrema and inflection point, like the other
   sixteen answers.

No transcription, notation, missing-content or figure errors were found. The converter's book-error
notes (tables ٦ − ٤ and ٦ − ٩, مثال ٦ − ٣٨, the union in مثال ٦ − ٣٤) and its typo fixes
(أما/إما, د(ب), the prime in مثال ٦ − ٤١) were all confirmed against the page images.

### Still uncertain or not fixable

* **Axis labels.** Four crops cannot hold a full axis label without also holding body text, which
  sits beside the label at the same height. I tried wider and taller rectangles at 200–400 dpi.
  * الشكل ٦ − ٢: the «س» label is clipped. Widening to x1 = 0.512 pulls in the ends of three text
    lines.
  * الشكل ٦ − ٣: the x-axis arrow tip and the «س» label are cut. The text «]π ، ٠[» lies at the
    same height.
  * الشكل ٦ − ٦: the «ص» label is left out.
  * الشكل ٦ − ١١: the «س» label is left out. The text «٠ > س» lies just above the «ص» label.
  * The figures are otherwise complete, so the crops were kept.
* **Bracket orientation.** The orientation of interval brackets was not re-measured glyph by
  glyph. Every interval was checked only for mathematical sense.

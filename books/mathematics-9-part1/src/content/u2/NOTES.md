# Unit 2 «تحليل المقادير الجبرية»: extraction notes

**Source:** `original/mathematics-9-part1.pdf`, PDF pages 61–114 (printed 59–112; PDF = printed + 2).
One agent (batch A) converted the unit. Duty: `review`.

## Lessons written

| id | title | PDF pages | remarks |
|---|---|---|---|
| u2l1 | مراجعة | 61–62 | The unit title band and «٢ : ١» start on PDF 61. Two «تدريب» and the «تمارين» list ١–٢٢ on PDF 62. |
| u2l2 | المقدار الثلاثي | 63–75 | The exercises «تمارين ومسائل» ١٧–٣٣ are printed at the top of PDF 75, above the heading of «٢ : ٣». |
| u2l3 | التحليل بإكمال المربع | 75–83 | Starts lower on PDF 75. Exercise [٤] ٦–١٠ is at the top of PDF 83, above «٢ : ٤». |
| u2l4 | مجموع مكعبين والفرق بينهما | 83–88 | Starts lower on PDF 83. Exercises [٣] ١٨–[٧] are at the top of PDF 88. |
| u2l5 | التحليل بالتجميع | 88–92 | Starts lower on PDF 88. Exercises ١٣–٢٠ are at the top of PDF 92. |
| u2l6 | ضرب وقسمة الكسور الجبرية | 92–101 | Starts lower on PDF 92. Exercise ثانياً [١٢] is at the top of PDF 101. |
| u2l7 | المضاعف المشترك الأصغر | 101–104 | Starts lower on PDF 101. Exercises ١١–١٢ are at the top of PDF 104. |
| u2l8 | جمع وطرح الكسور الجبرية | 104–110 | Starts lower on PDF 104. Exercises ١٥–١٦ are at the top of PDF 110, above «٢ : ٩». |

- **Page ranges.** No lesson was merged or split. The page ranges in the task were widened where a
  lesson's exercises spill onto the next page. A page that two lessons share is given to both.
- **unit.json.** The unit opener is only a title band: there is no «نتوقع منك…» list and no picture. So
  `unit.json` gets `titleEn` "Factorising Algebraic Expressions" and `objectives: []`, and has no `image`
  or `intro`.
- **Lesson objectives.** The lessons have no objectives list.
- **English titles.** Each lesson has a `titleEn`.

## Counts

| | l1 | l2 | l3 | l4 | l5 | l6 | l7 | l8 | review | total |
|---|---|---|---|---|---|---|---|---|---|---|
| top-level blocks | 11 | 50 | 23 | 26 | 18 | 18 | 9 | 11 | – | 166 |
| blocks incl. nested | 14 | 153 | 85 | 55 | 40 | 53 | 26 | 35 | – | 461 |
| figures (image blocks) | 0 | 3 | 0 | 0 | 0 | 0 | 0 | 0 | – | 3 |
| book questions | 29 | 36 | 31 | 40 | 20 | 24 | 13 | 22 | 68 | 283 |
| added questions (`generated`) | 8 | 8 | 8 | 8 | 8 | 8 | 8 | 8 | – | 64 |
| scene3d placeholders | 1 | 1 | 1 | 1 | 0 | 0 | 0 | 0 | – | 4 |

### Book questions

- **Exercises.** Every «تمارين» / «تمارين ومسائل» item is converted, one question per item. Items that ask
  for two things are split:
  - l2 [٣٣]: the side length, and the value of س;
  - l8 [٧]: (أ), then (ب) ١–٤;
  - review [٥٥] and [٥٦]: an expression, then a number.

  Refs follow the book's section names:
  - «تمارين — السؤال N» in l1;
  - «تمارين ومسائل — السؤال N (part)» in l2–l8;
  - «تمارين ومسائل — أولاً — السؤال N» and «… — ثانياً — …» in l6, whose exercises are numbered in two
    series.
- **«تدريب».** Every «تدريب» is a book question:
  - l1: (١) أ–هـ and (٢) أ–ب;
  - l2: the product (٢س + ٣)(س + ٢) and the factorisation of س² + ٦س + ٩;
  - l4: the two divisions;
  - l6: the two numeric products;
  - l7: م.م.أ of ٨ ، ١٢ ، ١٨;
  - l8: the two numeric sums.
- **review.json.** It holds 68 items, each with `lesson`:
  - «تمارين ومسائل عامة» (PDF 110–113): items ١–٥٧, 59 questions, because ٥٥ and ٥٦ are split;
  - «اختبار الوحدة» (PDF 114): ١ (أ، ب), ٢ (أ–د), ٣ (أ، ب), ٤, which makes 9 questions.

  The refs are «تمارين ومسائل عامة — السؤال N» and «اختبار الوحدة — السؤال N (part)».
- **Question types.** «حلّل» and «اختصر» are `open`, with a full model answer that shows the
  intermediate step (the factored form, or the completed square).
  - «أكمل» items and the numeric «تدريب» sums and products are `fill`: l2 [١]–[٧]; l3 [١] (seven of its
    eight items) and [٣](٣); the two «تدريب» of l6 and of l8; and test ١(ب).
  - l3 [١](٥), «أكمل المقدار ل² + ٨١ إلى مربع كامل», is `open`. It has two answers (±١٨ل), and the model
    answer gives both.
  - Single-number answers are `numeric`: l1 [١٣] and [١٧], l2 [٣٣], l3 [٣](٢), l7 تدريب, review
    ٥٥ and ٥٦, and test ٤.
  - l4 [١] and [٢] ask which expressions are a sum (or difference) of cubes. They are `open`, one per
    expression: «yes + factorisation» or «no + reason».
- **Verification.** Every factorisation, simplification and L.C.M. in the lessons, exercises, review
  and test was checked with sympy (scratch scripts `verify/u2*.py`), about 300 identities in all.
  Every model answer agrees with sympy.

### Added content (`origin: added`)

- **Added questions.** There are 8 per lesson (mcq, truefalse, numeric, fill), with distractors taken
  from typical mistakes:
  - sign errors in the second factor of a³ ± b³;
  - adding the denominators of fractions;
  - cancelling a term instead of a factor;
  - confusing the H.C.F. with the L.C.M.
- **«ماذا يُتوقَّع أن تلاحظ؟» notes.** There are four, in places where the book leaves a question open:
  - l2 مثال (١): «التحقق … ماذا تجد؟»;
  - l3 مثال (٣): «قارن النتيجتين»;
  - l4: the «تدريب» «اقسم (أ³ − ب³) على (أ − ب) ماذا تلاحظ؟»;
  - l5 مثال (١): «حل آخر … ونترك تكملة الحل كنشاط للطالب».
- **«think» callouts.** They explain a step the book skips:
  - l1: how to check a factorisation;
  - l3 مثال (٥): why the ordinary method fails;
  - l4 مثال (٢) جـ: why the two routes give different-looking answers. ص⁴ + ٤ص² + ١٦ factors
    further by completing the square;
  - l7 مثال (٤): the rule "each factor at its highest power";
  - l8 مثال (٣): why 9 − س² flips the sign;
  - l8 مثال (٤): why the minus becomes plus.
- **A note in l6 مثال (١).** The book shows cancellations as blue strike-through marks on factors. These
  cannot be shown in QMath, so every cancellation is written as a step with the factored form and the
  result.

## Figures

There are only three figures, all in l2, and all manual crops checked on a contact sheet:
- PDF 68: the line «٢س² + (٤ + ٣)س + ٦» with its two connecting arrows, which show ٢ × ٦ and ٤ × ٣. The
  same line is also written as an equation.
- PDF 70 top: the «مقص» (scissors) cross for ٢س² + ٧س + ٦.
- PDF 70 bottom: the four scissors diagrams of مثال (٦), with their «الحد الأوسط = …» captions. The alt
  text spells out all four.

The factor tables (عوامل العدد ٦ ، ١٠ ، −١٥ ، −١٢) are `table` blocks, not images. The highlighted row is
named in the caption. All other content is text or math. Decorations (title bands, «مثال» and «الحل» tabs,
page footers, the e-learning logo) are skipped.

## Reading the RTL math

The PDF's Arabic fonts cannot be decoded (text extraction gives no usable Arabic). Every expression was
therefore read from 150-dpi page images and, where in doubt, from 300–500-dpi zooms. The math is written in
logical order:
- terms right to left (for example «٢س² + ٧س + ٦»);
- a printed «٧–» is −٧;
- the glyph «ء» (the book's د) is written د;
- fractions are written as `\frac{numerator}{denominator}`.

Multiplication signs printed as «X» are `\times`, and «∴ ، ∵» are `\therefore ، \because`. Adjacent
variables are separated by a thin space in QMath (أ ب). The book prints them joined (أب). The meaning
is the same.

## Irregularities in the book (kept as printed)

- **l3 تمارين [٤] (١٠): جـ⁴ + ٣جـ²د − ٤د².** The middle term is printed with د, not د². With د as
  printed, it is a simple trinomial in جـ² (and also yields to completing the square):
  (جـ² + ٤د)(جـ² − د). The answer follows the printed text.
- **l5 تمارين [٤]: أ²ب² − ١ − أ² + ب.**
  - It may have been meant as «… + ب²», which would give (ب² − ١)(أ² + ١).
  - As printed it still factors by grouping: أ²(ب² − ١) + (ب − ١) = (ب − ١)(أ²ب + أ² + ١).
  - The answer follows the printed text.
- **l5 تمارين [٧]: ٤أ³ + ١٢أ + ٩ − أ⁴.** The ٤أ³ was confirmed at 500 dpi. It factors by grouping:
  - ٤أ(أ² + ٣) − (أ² − ٣)(أ² + ٣) = (أ² + ٣)(٣ + ٤أ − أ²);
  - the quadratic factor has irrational roots, so this is the final form.

  (If the book meant ٤أ², the answer would be (٣ − أ)(١ + أ)(أ² + ٢أ + ٣).)
- **Exercises whose result does not simplify to a tidy form.** These were probably misprinted or meant
  with other brackets. The model answer gives the correct simplest form of the printed expression and
  says that it does not reduce further:
  - l6 ثانياً [٧] → س²(س² + س + ١)/(س² + ٢)²;
  - l8 [٩] → أ(أ − ٤)(أ + ٤)(أ + ٢)/[(أ + ١)²(أ − ٢)];
  - l8 [١٠] → (س³ − ٢س² + ٢س − ١٦)/[(س + ١)(س − ٢)];
  - l8 [١٢] → (س³ − ٨س² + ١٣٧س − ١٢٦)/[٢س(س + ٧)(س − ٢)];
  - review [٤٥] → −(س² − ٣س + ١)/[(س − ١)(س − ٢)(س − ٣)];
  - review [٤٨] → (٢ص³ + ٣ص² − ١٠ص + ٣)/[(ص + ١)(ص² − ص + ١)];
  - review [٥٠] → (س − ٣ص)²(س + ص)(س + ٣ص)²/(٣٦س ص).

  The bracket in review [٥٠] differs from the similar l6 ثانياً [٨], which simplifies to س(س + ص)/ص.
  The model answer points this out.
- **Review [٣٤]: ٤س⁴ + ٩ص⁴.** Completing the square needs ١٢س²ص² = (٢√٣ س ص)², so the factors have
  the irrational coefficient √٣. The answer is given that way, with a remark.
- **Example numbering in l6.** The lesson restarts its numbering at «مثال (١)» in the section «ثانياً:
  الضرب والقسمة». The titles are kept exactly as printed, so l6 has two «مثال (١)» and two «مثال (٢)».
- **Spelling.** The book's spellings are kept: «أكتب», «اما», «فأن», «باخذ», «حده». So are the
  section names, such as «تمارين» in l1 against «تمارين ومسائل» in l2–l8.

## Uncertain readings

None remain open. The bracket placement in l8 [١٢] and review [٥٠]/[٥١] was checked at 400 dpi.

## Verification

Verified by T1 on 2026-12-08. Every page from PDF 61 to PDF 114 was compared with the files: l1–l8, review.json and
unit.json. Doubtful glyphs were checked on zoomed crops.

**What was checked**
- The text, equations, tables and callouts of every lesson, in book order.
- Block page order and page ranges. There is no page decrease, and every block and question is inside
  its lesson's `pages`.
- All 347 questions (283 book, 64 added):
  - every factorisation, simplification and L.C.M. was recomputed: by hand, and for the `open` model
    answers with a sympy script that compares every «=» link of each model answer with the stem
    expression;
  - every numeric value, mcq key and true/false answer was recomputed;
  - every `fill` accept list was run through the app's normaliser (`ArabicText.normalize`).
- The three crops, on a contact sheet.
- The four scene proposals in SCENES.md.
- Validation: `qbook.py validate … --source --partial` reports 0 errors in u2. The only warnings are
  scenes that are not written yet.

**Corrections**
1. **PDF 61, تدريب (١)(ب): transcription.** The book prints «٧أ ب − ٣أ جـ»: the glyph before جـ is أ,
   confirmed at high zoom. The files had «٧أ ب − ١٣أ جـ». This is fixed in the list item, in the stem of
   u2l1-q02 and in its model answer, which is now أ(٧ب − ٣جـ).
2. **PDF 68 crop: figure.** The crop of the line with the arrows cut off «٦» and «=». It was widened to
   `crop:68:0.44,0.405,0.85,0.495`.
3. **u2l8-q01: answers.** The accept list contained «−١/٦» and «−1/6», written with U+2212. The
   normaliser strips U+2212 as a symbol, so these became «1/6», and the wrong answer +1/6 was graded
   correct. Only the hyphen-minus forms are kept now.
4. **u2-t01b: answers.** The explanation says that −١٢س ص is also accepted, but the accept list had only
   +١٢س ص. The negative forms (and «+١٢س ص», «١٢ص س») are added.
5. **u2l8-q18, u2-r45 and u2-r48: answers.** These explanations told the student «انظر ملاحظات
   التحويل», a reference to these notes, which students never see. It is replaced by «الناتج لا يختصر
   أكثر من ذلك» (or simply removed).
6. **l2 مثال (١): added content.** The added note «ماذا يُتوقَّع أن تلاحظ؟» stood after (أ). It already
   showed the check of (ب) = (م − ٣)(م + ٥), before (ب) is worked. The note now covers (أ) only. A
   second note after «كيف ستتحقق من صحة إجابتك ؟» of (ب) gives the check of (ب).

**Still uncertain / for the maintainers**
- **App normaliser and the minus sign.** `ArabicText.normalize` does not map «−» (U+2212) to «-», so it
  drops it. A student who types U+2212 in a `fill` blank is compared without the sign. For u2l8-q01 this
  now means that «−1/6» typed with U+2212 is marked wrong. Normal keyboards type «-», and that is
  accepted.
- **Book irregularities kept as printed** (see above). For each one I confirmed that the model answer is
  the correct simplest form of the expression as printed:
  - l3 [٤](١٠);
  - l5 [٤] and [٧];
  - l6 ثانياً [٧];
  - l8 [٩], [١٠] and [١٢];
  - review [٤٥], [٤٨] and [٥٠].

**للمراجع المشاهد** (scene reviewer)
- `u2-difference-of-squares`: tour step 5 sets `pa` = 6.5, but the `pa` slider runs from 2 to 6.
- `u2-algebra-tiles`: the readout «حاصل ضرب العددين» is `p*q`, which is the constant term.
  - For the non-simple options (٢س² + ٧س + ٦ and ٣س² + ٥س + ٢), the two numbers whose sum is the
    middle coefficient are `p*rb` and `q*ra` (٤ and ٣). Their product is ١٢, as in the book's
    «٢ × ٦ = ١٢ = ٤ × ٣».
  - The readout should therefore be `(p*rb)*(q*ra)`. Otherwise it shows ٦ next to «مجموعهما = ٧».

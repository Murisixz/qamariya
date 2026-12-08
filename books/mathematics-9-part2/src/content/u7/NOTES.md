# Unit 7 — extraction notes (الإحصاء, PDF pages 113–143, printed ١١١–١٤١)

One agent (convert batch B) converted the whole unit: four lessons, unit.json and review.json. Every page
was read from the 150-dpi page images (data grids zoomed to 200 dpi); the OCR text was not used. Every
statistic in the examples, the answers and the added questions was computed with Python (exact fractions)
and checked by `assert`s in the build scripts: means, modes, medians (raw and grouped, with both the
ascending and the descending formula), cumulative frequencies and the crossing points of the cumulative
curves.

## Files and lessons

| Lesson | Title | PDF pages (printed) | Top-level blocks (incl. nested) | Images | Book Qs | Added Qs |
|---|---|---|---|---|---|---|
| u7l1 | المتوسط الحسابي | 113–122 (١١١–١٢٠) | 31 (65) | 0 | 16 | 9 |
| u7l2 | المنوال | 122–125 (١٢٠–١٢٣) | 15 (24) | 0 | 12 | 8 |
| u7l3 | التكرار المتجمع | 125–131 (١٢٣–١٢٩) | 12 (24) | 2 (شكل ٧–١ ، ٧–٢) | 15 | 8 |
| u7l4 | الوسيط | 131–140 (١٢٩–١٣٨) | 26 (63) | 1 (شكل ٧–٣, inside example ٤) | 16 | 8 |
| review.json | تمارين ومسائل عامة + اختبار الوحدة | 140–143 (١٣٨–١٤١) | — | — | 35 | — |

Totals: **84 top-level lesson blocks** (176 counting nested blocks); **3 book figures** (all cropped);
4 `scene3d` placeholders; **94 book questions** (59 in lessons + 35 in the review); **33 added
questions**. In addition, 21 exercise tables are attached to their questions as table crops (`image`),
see below.

* **Page ranges changed** (each lesson's exercises run onto the page where the next lesson starts):
  * u7l1 113–121 → **113–122** (exercise [٦] أ – جـ is at the top of p.122);
  * u7l2 122–124 → **122–125** (exercises [٣]–[٥] are on p.125, above the title of lesson 3);
  * u7l3 125–130 → **125–131** (the table and the parts أ – ء of exercise [٤] are on p.131);
  * u7l4 131–139 → **131–140** (exercise [٤ ب] and exercise [٥] are on p.140).
  * Review: «تمارين ومسائل عامة» PDF 140 (bottom) to 142 (top), «اختبار الوحدة» PDF 142 (bottom) to 143.
  No merges or splits.
* `unit.json`: `titleEn` «Statistics»; the unit banner and the «مقدمة» paragraph on p.113 (above the title
  of lesson 1) → `intro`. No printed objectives (`objectives` stays empty) and no opener picture.
* Validation: `python3 tools/qbook.py validate books/mathematics-9-part2/src --source --partial` → 0
  errors; the only warnings from u7 files are the 4 expected «scene not written yet» placeholders.

## Transcription decisions

* Notation as printed: mean `\bar{س}`; observations `س_{١} ، س_{٢} ، \ldots ، س_{ن}`; frequencies `ك_{ر}`;
  the sum «مجـ» with its limits `\overset{ن}{\underset{ر = ١}{مجـ}} س_{ر} ك_{ر}` (same command as the other
  units of this book); the median formulas with the book's letters أ ، ب ، ن ، ك١ ، ك٢ ، ك٣ ، ل. Word
  formulas («المتوسط الحسابي = مجموع البيانات ÷ عددها», «طول الفئة», «مركز الفئة») are `\text{…}` equations.
* Decimals are written with the decimal comma «٫» (the book prints «,» e.g. «٣٤,٥»); class intervals as
  plain text in logical order «٣٠ – ٣٤» (printed «٣٤ – ٣٠» right-to-left).
* The blue boxes → `callout` `law` (formulas) or `definition` blocks (المنوال، المنوال في التوزيعات ذات
  الفئات، الوسيط); the «تذكر أن» boxes → `callout` `remember`; «ملحوظة / ملاحظة» → `callout` `note`.
* **Tables in example statements.** An example's `problem` is rich text and cannot hold a table, so the
  data table of examples ٣ and ٤ (lesson 1), ٤ and ٥ (lesson 2), ١ (lesson 3) and ٢ – ٤ (lesson 4) is a
  `table` block placed immediately before the example, captioned «جدول المثال ( n )», and the problem
  refers to it with «( الجدول أعلاه )» / «أعلاه» instead of «التالي». Tables that belong to a solution are
  inside the solution. The data grid of example ٥ (lesson 1) is written row by row in the problem text.
* The marks «ك١ ، ك٢ ، ك٣» that the book draws in small boxes next to table cells (examples ٢ and ٣ of
  lesson 4) are written in the cell after the number: «٣٥ ( $ك_{١}$ )».
* Figure (٧ – ٣) is inside the solution of example (٤) of lesson 4, where the book prints it.
* **Exercise tables.** Each exercise with a table has the table as a question `image` (a crop of the page)
  **and** the data written in the stem in parentheses, so every part is self-contained. Table crops:
  p.120 ×3, p.121 ×2, p.124 (the three tables of [٢]), p.125 ×3, p.128, p.129, p.130, p.131, p.139 ×2,
  p.140, p.141 ×2, p.143 ×3.
* Every part (أ، ب، جـ …) of an exercise is a separate question with `source.ref` «تمارين ومسائل — [n]
  part». Exercises [٥] (lesson 1), [٣] and [٤] (lesson 2) ask two things in one sentence (complete the
  table / find the mode, then the mean) and are split into two questions each.
* «أكمل الجدول» → `open` with the completed table as `modelAnswer`; «ارسم» → `open` with the points to
  plot and the shape of the curve; numerical answers → `numeric` (tolerances given below) or `fill`;
  "how many modes" items → `mcq` (one / two / three modes / no mode).
* In-text items: «رتب هذه الأوزان تنازلياً» (p.131) → an `order` question; the two «تدريب» of lesson 4
  (p.137 and p.138) → `numeric` questions.
* Review ids: `u7-r01` … `u7-r07` follow «تمارين ومسائل عامة» [١]–[٧] (parts as a, b, c …), and
  `u7-r08` … `u7-r11` are «اختبار الوحدة» [١]–[٤] with refs «اختبار الوحدة — السؤال k ( part )». Every review
  question has `lesson`.
* Spelling kept as printed: «فيمايلي» (p.118), «لايمكننا … علينا ان» (p.132), «يساوى» (p.135). Corrected:
  «المنحنين» → «المنحنيين» (p.138, solution of example ٤).

## Errors in the book

* **Lesson 4, example (٢) (pp.134–135) gives the wrong median.** The observations are listed from ٥ down to
  ١, and the column the book calls «التكرار المتجمع الصاعد» (٥ ، ١٥ ، ٣٥ ، ٦٠ ، ١٠٠) accumulates from the
  largest observation, i.e. it counts the observations ≥ each value (the opposite of the book's own
  definition on p.126); the «النازل» column (١٠٠ ، ٩٥ ، ٨٥ ، ٦٥ ، ٤٠) is in fact the ascending one. With
  these columns the book gets ٢٫١ by both formulas. With the observations in ascending order the median
  class is still ( ١٫٥ – ٢٫٥ ) but ك١ = ٤٠ and ك٣ = ٣٥, so الوسيط = ١٫٥ + (٥٠ − ٤٠) ÷ ٢٥ = **١٫٩** = ٢٫٥ −
  (٥٠ − ٣٥) ÷ ٢٥. The example is transcribed as printed; an added `warning` callout right after it
  explains the slip and gives the correct value ١٫٩.
* Lesson 1, example (٥) (p.118): part (أ) says «ثم أوجد المتوسط الحسابي للدرجات» and the solution table's
  header is «الدرجات», although the data are numbers of pieces (القطع). Kept as printed.
* Lesson 1, example (٥) (جـ): «تلاحظ أن المتوسطين متساويان» — true for these data, but in general the mean
  of a grouped table is only an approximation; an added `note` says so (exercise [٦] shows a case where
  they differ: ٢٤٫٧٧ and ٢٤٫٦٧).
* Lesson 4, example (٢), step ٢: the sentence «وحيث إن ترتيب الوسيط يساوى ترتيب الفئة الوسيطية .» is
  incomplete in the book; kept as printed.

## Book questions answered with an assumption

* **Grouped tables whose first class is not given** — lesson 1 [٦ ب] (length ٥), review [٥ ب] (length ٤),
  review [٧ ب] (length ٢): the model answers start at ٢٠ (temperatures ٢٢ … ٣٠), at the smallest value ١٣٢
  and at the smallest value ١, and say that another start changes the results slightly (for [٦ ب] the
  alternative start ٢٢ is worked out too). These are `open` questions.
* **Median of an ungrouped frequency table by the formula** (lesson 4 [٣] and [٥], the تدريب of p.138,
  review [٤ هـ] and [٦], test [٤ ب]): the book's method of example (٢) is used — each value is a class
  of length ١ around it (or of length ٥ / ٣ when the values are ٥ / ٣ apart: lesson 4 [٣], تدريب p.138).
  The numeric tolerances also accept the plain "middle value" answer and the length-١ variant: [٣] ٤٢٫٥
  ±٠٫٤٥; تدريب ١٤٫٣ ±٠٫٢٥; [٥] ٣٤٫١٤ ±٠٫١٥; review [٤ هـ] ٤٢ ±٠٫١٥ (middle values ٤٢، interpolation ٤١٫٨٨);
  review [٦] ٣٢٫٧٥ ±٠٫٣; test [٤ ب] ٧٫٢٢ ±٠٫٢٥ (middle value ٧).
* **Cumulative curves for grouped tables** (lesson 3 [٢]–[٤], lesson 4 [٤ ب], review [٧ جـ]): the book
  only shows curves for ungrouped data, plotted at the values. For classes the model answers plot the
  ascending curve at the upper real limits and the descending curve at the lower real limits, so that the
  curves cross at height ن ÷ ٢ above the median (an added tip in lesson 3 explains this). Lesson 3 [٢ جـ]
  «ما النقطة التي يتقاطع عندها المنحنيان» → ( ٢٧٫٤ ، ٣٥ ); the explanation gives the point obtained
  when plotting at class centres too (≈ ( ٢٧٫٣ ، ٤١ )). Lesson 3 [٣ جـ] → ( ٢١٫٥ ، ٢٥ ) and the foot
  ( ٢١٫٥ ، ٠ ).
* Several "find the mode" items have more than one mode (lesson 2 [١ جـ]: ٩ and ٤; [٢ ب]: ١٧ and ٢٧;
  review [٣ ب]: ١٣ and ١٤; review [٧ أ]: three modes ٣ ، ٤ ، ٥; test [٣ ب]: ٧ and ١٠) or none (lesson 2
  [١ ب] and [٢ جـ], review [٣ جـ]); they are `mcq` questions whose right choice names all the modes, in line
  with example (٣) of lesson 2 («يكون للقيم منوالان»).
* Lesson 3 [٤ ء] (mean of the ages) is answered from the completed grouped table (٦٩٥ ÷ ٣٠ ≈ ٢٣٫١٧); the
  explanation also gives the mean of the raw ages (٦٨٠ ÷ ٣٠ ≈ ٢٢٫٦٧).

## Figures

* شكل ٧–١ (p.127), شكل ٧–٢ (p.128) and شكل ٧–٣ (p.138) are cropped from the page. The text column to the
  right of each graph overlaps the end of the horizontal axis, so the axis label «الدرجة» of figures ٧–١
  and ٧–٢ is left out of the crop and the label «الملاحظة» of figure ٧–٣ is cut to «…حظة»; the captions
  and the `alt` texts name the axes.
* There are no other pictures in the unit (the histograms/ogives of the exercises are to be drawn by the
  student). Nothing illegible.

## Activities

* The unit has no «نشاط» blocks, so there are no expected-observation notes. Added content: the note on
  grouped means (lesson 1), the note on one / several / no modes (lesson 2), the tip «كيف نرسم منحنى
  التكرار المتجمع ؟» (lesson 3) and the warning on example (٢) (lesson 4), all `origin: added`.

## Scene proposals

See SCENES.md: `u7-mean-balance` (l1), `u7-mode-bars` (l2), `u7-cumulative-curves` (l3),
`u7-median-grouped` (l4).

## Verification

Verified by track T2 on 2026-12-08 (finished 9:45 AM), independently of the conversion.

**What was checked**

* Every page from PDF 113 to 143 (printed ١١١–١٤١) was read from the page images, as trimmed pairs, and
  compared line by line with unit.json (title and intro), l1–l4 and review.json. That covers every
  paragraph, formula, definition, callout and example; every data table and data grid, cell by cell
  (examples ٣–٥ of lesson 1, ٤–٥ of lesson 2, ١ of lesson 3 and ٢–٤ of lesson 4); the in-text item and the
  two «تدريب» of lesson 4; every exercise part of the four «تمارين ومسائل»; «تمارين ومسائل عامة» [١]–[٧];
  and «اختبار الوحدة» [١]–[٤]. No book text is missing and no transcription errors were found.
* All 127 questions (94 book, 33 added) were recomputed in Python from the printed data: means (raw,
  ungrouped tables and grouped tables, including the converter's choice of first class), modes (single,
  multiple, none), cumulative tables, medians by position and by both grouped formulas, and the crossing
  points of the cumulative curves. Every value, accept list and model table is correct. The added
  `warning` on example (٢) of lesson 4 is right: with the observations in ascending order, ك١ = ٤٠ and
  ك٣ = ٣٥, so the median is ١٫٩, not the book's ٢٫١. The other added notes are correct too (the grouped
  mean is an approximation; one, several or no modes; plotting cumulative curves at real limits so they
  cross at ن ÷ ٢).
* All 24 crops (3 figures and 21 exercise tables) were rendered. Each table crop shows its whole table, and
  each alt text matches its figure.
* `source.ref` prefixes («تمارين ومسائل», «سؤال في متن الدرس», «تدريب», «تمارين ومسائل عامة», «اختبار
  الوحدة») match the book. Every book question has a page, and every review question has a lesson.

**Corrections**

* Numeric tolerances: `absTolerance` changed from 0.01 or 0.02 to 0.05 for the means that do not
  terminate. These are l1 q14 (٢٤٫٧٧, p.121), l2 q11 (٢٫٩٤, p.125), l3 q06 (٢٦٫٨٦, p.129), l3 q15 (٢٣٫١٧,
  p.131), review r04c (٤٠٫٠٤, p.141), r09a (٢٫٨٧٥, p.143) and r10c (٨٫٧٦, p.143). The stems give no
  rounding instruction, and the book itself rounds such means to one decimal («٤٣٫٣ تقريباً», example ٤).
  Before this change, the one-decimal answers (٢٤٫٨، ٢٫٩، ٢٦٫٩، ٢٣٫٢، ٤٠٫٠، ٢٫٩، ٨٫٨) were marked wrong.
* l4 g08 (added question): the stem now says that the curves are drawn for a grouped table at the real
  class limits. Without that condition the blank «مجموع التكرارات = ٤٠» (height × ٢) contradicts the book's
  own شكل ٧–٣, where n = ٣٠ but the curves plotted at the values cross near height ٢٠.
* l4 شكل ٧–٣ (p.138): crop bottom 0.81 → 0.818. The old crop cut the printed caption «شكل ( ٧ – ٣ )» in
  half; the new one keeps it whole and still excludes the next text line. The label «…حظة» stays cut, as
  the converter noted, because the text column overlaps it.

**Still uncertain**

* The grouped-table answers that depend on the first class (l1 [٦ ب], review [٥ ب], [٧ ب]) and the
  length-١ / length-٥ convention for medians of ungrouped tables. Both are the converter's documented
  assumptions, the tolerances cover the alternatives, and they look reasonable.

**للمراجع المشاهد:** 4 placeholders: `u7-mean-balance` (l1), `u7-mode-bars` (l2),
`u7-cumulative-curves` (l3) and `u7-median-grouped` (l4). Their text and positions were checked and
left unchanged. For `u7-cumulative-curves` and `u7-median-grouped`, note that the book plots
ungrouped data at the values, where the curves do not cross at ن ÷ ٢ (شكل ٧–٣). Only for grouped data
plotted at the real limits do they cross at ن ÷ ٢.

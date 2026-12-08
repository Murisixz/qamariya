# Unit 4 — extraction notes (حساب المثلثات, PDF pages 167–194, printed ١٦٥–١٩٢)

One agent (convert batch B) converted the whole unit: three lessons, unit.json, review.json. Every page
was read from the 150-dpi page images (zoomed to 200–400 dpi for radicals, decimals and figure labels);
the OCR text of these pages is unusable and was not used. Every length, ratio and value in the answers
was checked (Pythagoras and the special-angle values with sympy; the accept lists were checked for
consistency between fraction, surd and decimal spellings).

## Files and lessons

| Lesson | Title | PDF pages (printed) | Top-level blocks (incl. nested) | Images | Book Qs | Added Qs |
|---|---|---|---|---|---|---|
| u4l1 | العلاقات العددية في مثلث قائم الزاوية | 167–175 (١٦٥–١٧٣) | 21 (81) | 6 (شكل ٤–١ … ٤–٦) | 22 | 9 |
| u4l2 | النسب المثلثية للزاوية الحادة | 175–186 (١٧٣–١٨٤) | 65 (102) | 9 block images (شكل ٤–٧ … ٤–١٥) + شكل ٤–١٦ in exercise [١] | 21 | 8 |
| u4l3 | النسب المثلثية للزوايا ٣٠° و٦٠° و٤٥° | 186–189 (١٨٤–١٨٧) | 21 (36) | 2 (شكل ٤–١٧ ، ٤–١٨) | 10 | 8 |
| review.json | تمارين عامة ومسائل + اختبار الوحدة | 189–194 (١٨٧–١٩٢) | — | شكل ٤–١٩ … ٤–٢٢ + the table of [٢] as question images | 37 | — |

Totals: **107 top-level lesson blocks** (219 counting nested blocks); **22 book figures** (شكل ٤–١ …
٤–٢٢, all cropped: 17 as image blocks, 5 as question images; the table of review exercise [٢] is a sixth
question image); 3 `scene3d` placeholders; **90 book questions** (53 in lessons + 37 in the review);
**25 added questions**.

* **Page ranges changed** (exercises run onto the first page of the next lesson):
  * u4l1 167–174 → **167–175** (exercises [٥]–[٨] are on p.175, above the title of lesson 2);
  * u4l2 starts in the middle of p.175 and ends on **186** (exercises [١٠]–[١٥] are on p.186);
  * u4l3 186–188 → **186–189** (its «تمارين ومسائل» [١]–[٥] are on p.189, above «تمارين عامة ومسائل»).
  No merges or splits.
* `unit.json`: `titleEn` «Trigonometry». The unit has no opener page (the unit banner is on the first
  page of lesson 1), no picture and no printed list of objectives, so `objectives` stays empty.
* Validation: `python3 tools/qbook.py validate books/mathematics-9-part1/src --source --partial` →
  0 errors; the only warnings from u4 files are the 3 expected «scene not written yet» placeholders.

## Transcription decisions

* The point the book prints with the «ء»-shaped glyph (its letter دال) is written «ء» as printed (the
  same choice as the other units of these books); in review exercise [٨] the book itself mixes «د» and
  «ء» for the same vertex (د هـ و … ء و = ٣٠سم): written «د» throughout, as in the first mention.
* Lengths `\lvert أ ب \rvert`, segments `\overline{…}`, `\perp`, angles `\measuredangle`, the two
  triangles «ΔΔ» `\triangle\triangle`, ratios as words: `جا جـ`, `جتا^{٢} ٦٠^\circ` (the book writes
  جا²جـ after it introduces the notation on p.183, and (جا جـ)² before it; both kept).
* Theorems (مبرهنة ١ ، ٢ ، ٣ and عكس مبرهنة فيثاغورث) → `callout` `law` with the printed bold text;
  their proofs («المعطيات ، المطلوب ، البرهان / العمل») → `example` blocks titled «برهان المبرهنة (…)»,
  every line kept. The definitions of جيب / جيب تمام / ظل → `definition` blocks (termEn Sine / Cosine /
  Tangent). The blue boxes with the identities and the special values → `callout` `law`.
* The three «(اكمل)» items inside the text (p.177, 179, 180) and the «لماذا ؟» remarks (pp.169, 171,
  175, 183, 187) are kept in the text and are also book questions with `source.ref` «سؤال في متن الدرس
  (…)».
* «تدريب» items are book questions (the four triples of p.167 as true/false; the drawing task of p.173
  as an open question).
* L1 «نشاط» (draw a 3–4–5 triangle): the book gives its own result right after it; an added «ماذا
  يُتوقَّع أن تلاحظ؟» note gives the squares and the measured angles.
* Added content: the summary table of special values in u4l3 (`callout` summary, `origin: added`).
* Answers with surds are `fill` questions whose accept lists contain the exact forms (e.g. «1/√5»,
  «√5/5», with Arabic digits too) and the decimal value rounded to 1, 2 and 3 places; each such stem says
  «اكتب الناتج كسراً أو بصورة جذر، أو عدداً عشرياً مقرباً لأقرب جزء من مئة».
* Exercise [٢] of lesson 1 (which triples are right triangles) is a `multi` question (two correct
  choices: ب and د).
* Review ids: `u4-r01` … `u4-r24` follow the book's numbers (parts split as `r03a/b`, `r08a/b`,
  `r09a/b/c`, `r21a–d`); «اختبار الوحدة» [١]–[٥] are `u4-r25` … `u4-r29b` with refs «اختبار الوحدة —
  السؤال k».

## Uncertain readings

* p.173, «تدريب: ارسم قطعة مستقيمة طولها √٢ سم»: zoomed to 400 dpi; the radicand under the vinculum is
  the single digit ٢ (the mark next to it is the radical sign, not a ٧). Read as √٢ (constructed as the
  hypotenuse of a right isosceles triangle with legs ١ سم).

## Errors and typos in the book

* p.190, review exercise [٢]: the filled first row of the table prints «٢٥ + ١٤٤ = ١٩٦»; the sum is
  **١٦٩** (equal to |س ع|² = ١٦٩ in the same row). The question image shows the printed table; the
  explanation and the model answer give ١٦٩ and point out the misprint.
* p.172 «عكس المبرهنه» (for «المبرهنة»), p.176 «يمكن ان», p.184 «ولايجاد»,
  p.188 «الطرف الايسر»: kept as printed (spelling only).

## Book questions answered with an assumption

* Review [١٨] (isosceles trapezoid, find جتا ب and ظا أ): the angle of the trapezoid at أ is obtuse
  (أ ء is the shorter base, otherwise ب would not be acute and جتا ب would not be defined at this level),
  and the lesson defines the ratios for acute angles only. «ظا أ» is answered as the tangent of the acute
  angle at أ in the right triangle formed by the height from أ (ظا (ب أ هـ) = ٢/√٢١); the stem says so
  and the explanation explains why.
* Review [٩ (جـ)] («ما العلاقة …؟») is answered with جا of one angle = جتا of the other and ظا of one =
  the reciprocal of ظا of the other.

## Figures

* All 22 figures are cropped from the page (`crop:P:…`). Two crops include their printed caption because
  a vertex label (ب) sits at the same height as the caption top: شكل ٤–١٥ (p.182) and شكل ٤–٢٢ (p.194).
* شكل ٤–٤ (p.170): the end of the text line «… في أ ،» stands inside the figure's bounding box (to the
  right of the vertex أ); it cannot be cut out with a rectangle without losing the labels أ or ب, so the
  crop keeps the stray «، أ».
* Nothing illegible.

## Scene proposals

See SCENES.md: `u4-right-triangle-altitude` (l1), `u4-trig-ratios-angle` (l2), `u4-special-triangles`
(l3).

## Verification

Verified by track T2 on 2026-12-08 (finished 9:29 AM), independently of the conversion.

**What was checked**

* Every page from PDF 167 to 194 (printed ١٦٥–١٩٢) was read from the page images, as trimmed pairs, and
  compared line by line with unit.json, l1.json, l2.json, l3.json and review.json: headings, paragraphs,
  equations, the three definitions, the theorem and identity callouts, examples 1–5 of lesson 2 and
  examples 1–2 of lesson 3, every «(اكمل)» and «لماذا ؟» item, every exercise of the three
  «تمارين ومسائل» sections, «تمارين عامة ومسائل» [١]–[٢٤] and «اختبار الوحدة» [١]–[٥]. No book text is
  missing and no transcription errors were found. The «د / ء» choice in review [٨] and the ١٩٦ → ١٦٩ note
  for review [٢] are correct.
* All 115 questions (90 book, 25 added) were re-solved by hand and checked numerically (Pythagoras, the
  altitude theorems, the trigonometric ratios, the identities and the special-angle values). Every
  accept list was checked by script: each fraction, surd and decimal spelling evaluates to the same value
  as the exact answer, and the value rounded to two places is present after the grader's normalisation.
  All model answers of the proofs were checked.
* Added content (the special-values summary table, the l1 «نشاط» note) and the 25 added questions: all
  correct.
* All 23 crops (22 figures and the table of review [٢]) were rendered. Each shows the whole figure with
  all its labels, and each alt text matches its figure. The stray «، أ» in شكل ٤–٤ cannot be avoided, as
  the converter noted.
* `source.ref` prefixes («تدريب», «سؤال في متن الدرس», «تمارين ومسائل», «تمارين عامة ومسائل», «اختبار
  الوحدة») match the book's section names. Every book question has a page, and every review question
  has a lesson.

**Corrections**

* l2 q16 (p.186, [١٠]), review r14 (p.192, [١٤]) and review r15 (p.192, [١٥]): removed «1» and «١» from
  the accept list of جتا جـ (= ٢√٦/٥ ≈ ٠٫٩٨), جتا س (= √١٥/٤ ≈ ٠٫٩٧) and جا س (= √٠٫٩٩ ≈ ٠٫٩٩). The
  stems ask for hundredths, and an answer of 1 for these ratios is wrong.
* l2 q16 blank «ظا جـ» (≈ ٠٫٢٠٤) and review r12 blank «ظا جـ» (= ٣/√٥٥ ≈ ٠٫٤٠٤): added «0.20 / ٠٫٢٠» and
  «0.40 / ٠٫٤٠». The grader keeps trailing zeros («0.20» does not match «0.2»), so a student who
  correctly rounded to hundredths, as the stem asks, would have been marked wrong.
* Added two-place forms with a trailing zero for terminating decimals (0.60, 0.80, 0.50, 3.20, 2.40, 4.50,
  1.50, −0.50, 0.40, with Arabic digits) in l1 q16; l2 q07, q08, q10, q11, q15 and g07; l3 q02–q05; and
  review r08a, r08b, r10, r13 and r18. Removed duplicate accept entries in l2 q16 and r12.
* review r20 ([٢٠], 2 ظا هـ = 3 جا هـ): `lesson` u4l3 → **u4l2**. It practises ظا = جا ÷ جتا and
  جا² + جتا² = ١ (lesson 2), not the special angles.

**Still uncertain**

* Review [١٨]: the interpretation of «ظا أ» as the acute angle ب أ هـ (the converter's assumption,
  explained in the stem). The trapezoid's angle at أ is obtuse, and its tangent is not defined at this
  level.
* Review [٩ (جـ)] is open-ended. The model answer (the complementary relations) is the expected one.

**للمراجع المشاهد:** 3 placeholders: `u4-right-triangle-altitude` (l1, already built in scenes/),
`u4-trig-ratios-angle` (l2) and `u4-special-triangles` (l3). Their text and positions were checked and
left unchanged.

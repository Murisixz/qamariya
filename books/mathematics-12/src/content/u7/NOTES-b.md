# Unit 7 «التكامل»: notes for part B (PDF 237–259)

## Lessons written

| id | title | PDF pages | printed pages |
|---|---|---|---|
| u7l3 | التكامل بالتعويض (titleEn "Integration by Substitution") | 237–242 | 235–240 |
| u7l4 | التكامل بالتجزئة (titleEn "Integration by Parts") | 242–245 | 240–243 |
| u7l5 | تكامل الدوال الكسرية (titleEn "Integration of Rational Functions") | 246–249 | 244–247 |
| u7l6 | تطبيقات التكامل: المساحات والحجوم الدورانية (titleEn "Applications of Integration: Areas and Volumes of Revolution") | 250–258 | 248–256 |

I did not merge or split any lessons. Two lesson `pages` ranges differ from the task:

* **u7l3 ends on 242, not 241.** Exercises [٣٠]–[٣٧] of «تمارين ومسائل (٧ − ٣)» are printed at the top of PDF 242, above the heading «٧ − ٤ التكامل بالتجزئة». u7l4 therefore also starts on 242.
* **u7l6 ends on 258, not 259.** PDF 259 is the back cover and has no lesson content. PDF 258 ends with «تمارين ومسائل (٧ − ٦ − ٢)» and the closing words «تم بحمد الله». I left out that closing line because it is decoration.
* **u7l3 starts on 237.** Exercises [٤٧] and [٤٨] at the top of PDF 237 belong to «تمارين ومسائل (٧ − ٢)». Part A converted them in u7l2, so I did not convert them again.

Following u6 and part A, the section title boxes («٧ − ٣ التكامل بالتعويض» and so on) are not repeated as heading blocks, because they are the lesson titles. u7l6 does have heading blocks for its two subsections: «٧ − ٦ − ١ حساب مساحات المناطق المستوية» and «٧ − ٦ − ٢ الحجوم الدورانية».

**review.json:** the book has **no unit review** for unit 7. PDF 258 ends with the 7-6-2 exercises and «تم بحمد الله», and 259 is the back cover. `review.json` stays `{"questions": []}`.

## Counts

| | u7l3 | u7l4 | u7l5 | u7l6 | total |
|---|---|---|---|---|---|
| top-level blocks | 9 | 14 | 15 | 33 | 71 |
| worked examples | 5 (٧-١٧ … ٧-٢١) | 4 (٧-٢٢ … ٧-٢٥) | 2 (٧-٢٦، ٧-٢٧) | 11 (٧-٢٨ … ٧-٣٨) | 22 |
| figures (image blocks) | 0 | 0 | 0 | 14 | 14 |
| tables | 0 | 0 | 0 | 1 (text version of شكل ٧-٩) | 1 |
| book questions | 37 | 18 | 16 | 22 | 93 |
| added questions (`generated`) | 9 | 9 | 8 | 10 | 36 |
| scene placeholders | 0 | 0 | 0 | 3 | 3 |

Counting the blocks nested in examples and callouts as well gives about 297 blocks.

Book questions:
* **u7l3:** «تمارين ومسائل (٧ − ٣)» [١]–[٣٧]. The ids follow the exercise numbers: `u7l3-q01` … `q37`. Types: 31 open, 6 numeric (the definite integrals [١٠]، [١٤]–[١٧] and [٢٨]).
* **u7l4:** «تمارين ومسائل (٧ − ٤)» [١]–[١٨] → `u7l4-q01` … `q18`. Types: 15 open, 3 numeric ([٢]، [٦]، [١٤]).
* **u7l5:**
  * The «تدريب» at the start of the section is `u7l5-q01`.
  * «تمارين ومسائل (٧ − ٥)» [١]–[١٥] are `u7l5-q02` … `q16`, so the id number is the exercise number + 1. The `source.ref` always gives the book's own number.
  * All 16 are open questions, because each answer is an expression.
* **u7l6:**
  * «تمارين ومسائل (٧ − ٦ − ١)»: [١] (أ، ب، جـ) and [٢]–[٩] → `q01`–`q11`.
  * «تمارين ومسائل (٧ − ٦ − ٢)»: [١] (أ … هـ), [٢] (أ، ب) and [٣]–[٦] → `q12`–`q22`.
  * Areas and volumes are numeric, with the unit «وحدة مربعة» or «وحدة مكعبة». The stem asks for a decimal, and the exact value is given in the explanation.
  * The «بيّن» question ([٥]), the «أثبت» question ([٣] of 7-6-2) and the general area [٦] (ب² لو ٢) are open.

Every answer was checked with sympy:
* every indefinite answer by differentiating it at sample points (61 antiderivatives, 0 mismatches);
* every numeric value against its sympy definite integral (all numeric book and added questions, 0 mismatches).

The scripts are in the agent scratch folder (`gen/chk_added.py`, `chk2.py`, `chk3.py`).

## Errors in the book and how I handled them

1. **Example (٧ − ٣٥), PDF 255.** The book prints the volume as «٢٥ π وحدة مكعبة». The bracket $[٦٠ س + ٨ س^{٢} - س^{٣} - \frac{س^{٥}}{٥}]_{-٢}^{٣}$ gives 176.4 − (−73.6) = **250**, so the volume is **250π**.
   * I kept the printed «٢٥ π» in the solution.
   * The example's `answer` field says that the correct value is 250π.
   * I added a `callout` note (`origin: "added"`, title «تصحيح») right after the example.
   * Added question `u7l6-g10` asks for the correct value.
2. **Caption «شكل (٧ − ١٩)», PDF 257.** The figure of Example (٧ − ٣٨) is captioned «(٧ − ١٩)». The text refers to it as «الشكل (٧ − ١٦)», and the previous figure is (٧ − ١٥). I used the caption «شكل (٧ − ١٦)».
3. **Obvious typos I corrected silently:**
   * «تطبيقيات» → «تطبيقات» (PDF 250).
   * «تم نوجد» → «ثم نوجد» (PDF 246).
   * «الداله … مشتقه» → «الدالة … مشتقة» (PDF 246).
   * «مثلثيه … وتشبة» → «مثلثية … وتشبه» (PDF 244).
   * «المستويه محصوره» → «المستوية محصورة» (PDF 256).
   * «لاتوجد» → «لا توجد» and «مايلي» → «ما يلي» (PDF 239).
   * «أحسب» → «احسب» (PDF 248).
4. **Example (٧ − ٢٠), PDF 239.** The book prints the condition as «الأس ≤ ٢», which is the mirrored glyph in RTL. The sentence before it says «أكبر من أو يساوي ٢», so I wrote `الأس \geq ٢`. This follows the brief's "write meaning, not appearance" rule.

## Notation choices and uncertain readings

* **The looped letter in by-parts and related forms** is read as «ق». This gives:
  * the by-parts formula $\int ف \, ءق = ف ق - \int ق \, ءف$ (PDF 242–245);
  * the denominator $ق(س)$ in lesson 5;
  * $ق(س) = س^{٢} - ٢ س$ in Example (٧ − ٣١);
  * the radius «نق».
  This matches the brief's notation (`ق(س)`) and the «نق» used in u6.
* **General index in formula (٧ − ٥) (PDF 237) and in the partial-fraction sums (PDF 246).** The printed letter is a small glyph that looks like «ﻫ», as in $م_{ﻫ}$ and $أ_{ﻫ}$. It is used as a general integer index, so I wrote «ن» (for example $[د(س)]^{ن}$, $ن \neq -١$, and $م_{ن}$, $أ_{ن}$). This avoids confusing it with هـ, which the book uses for $e$ and for the numerator function $هـ(س)$.
* Area is written $سط_{أ}^{ب}$ as printed. A volume about the y-axis uses $تا(ص)$, and the inner function is $هـ(س)$ or $هـ(ص)$, all as printed.
* The strike-through cancellations in Example (٧ − ١٧) (ب) and Example (٧ − ٢١) are written as the simplified steps.
* In Example (٧ − ٢٦) the printed denominator is «(س² − ١)(س − ٢)». The first solution line rewrites it as «(س − ١)(س + ١)(س − ٢)», and I transcribed it the same way.

## Book questions answered with an assumption

* **(٧ − ٦ − ١) [١] (جـ):** the region bounded by $س = (ص - ١)^{٢}$, $س = ٠$ and $ص = ٢$. The parabola touches the y-axis at $ص = ١$, so the closed region is $١ \leq ص \leq ٢$, with area **1/3**. If the x-axis were also taken as a boundary, the area would be 2/3. The explanation mentions this.
* **(٧ − ٦ − ١) [١] (ب):** the region bounded by $ص = \sqrt{س + ١}$, $ص = ٠$ and $س = ٠$. This is the region on $[-١ ، ٠]$, with area 2/3.
* **(٧ − ٦ − ١) [٣]:** the region bounded by $ص^{٢} = ٤ س$, $س = ٤$ and $س = ٩$. I used both branches of the parabola (symmetric about the x-axis), giving **152/3**. The upper branch alone gives 76/3, which the explanation mentions.
* **(٧ − ٦ − ١) [٦]:** the hyperbola $س ص = ب^{٢}$ between $س = أ$ and $س = ٢ أ$. I assumed $أ > ٠$, and the answer is $ب^{٢} لو ٢$.
* **(٧ − ٦ − ١) [٩]:** «المنحنى $ص = س^{٢} + ٢ س - ٨$ والمستقيم $ص = ١٦$ ومحور السينات السالب». The wording does not describe a closed region. I took the region in the second quadrant: the left branch of the curve, $ص = ١٦$, the negative x-axis and the y-axis. Its area is **244/3**. If the whole region between $ص = ١٦$, the curve and the x-axis were meant, the area would be 392/3. Both are stated in the explanation.
* **(٧ − ٦ − ٢) [٤]:** I read «المنطقة الواقعة في الربع الأول والمحصورة بين جتا س و جا س ومحور الصادات» as $٠ \leq س \leq \frac{\pi}{٤}$, which gives π/2.
* **(٧ − ٦ − ٢) [٥]:** I read «جا س ومحور السينات في الربع الأول» as the arch on $[٠ ، \pi]$, which gives π²/2.
* **(٧ − ٤) [٨]:** the book asks for $\int جا^{٣} س \, ءس$ «بالتجزئة». The model answer uses parts, $ف = جا^{٢} س$, and also gives the equivalent form $-جتا س + \frac{١}{٣} جتا^{٣} س$.
* **(٧ − ٤) [١٢]:** $\int س^{٣} جا س^{٢} \, ءس$ is read as $جا(س^{٢})$, as printed. It is solved by substitution and then by parts.
* **(٧ − ٥) [١٤]:** $\int \frac{قتا^{٢} س}{١ - ظتا^{٢} س} \, ءس$ is solved with the substitution $ع = ظتا س$ and then partial fractions.

## Figures

All 14 figures are in u7l6. I placed most of them inside the example solution, at the line «ومن الشكل … نجد أن». Figures (٧ − ٣), (٧ − ٩) and (٧ − ١٥) are top-level blocks. Every crop was rendered with pymupdf and checked.

* (٧ − ٣) through (٧ − ٨) and (٧ − ١٠) through (٧ − ١٦) are manual crops (`crop:P:…`). The auto boxes either included the caption or cut the axis labels.
* (٧ − ٦) and (٧ − ١٠): the right-hand «س» axis label is slightly trimmed so the crop does not take in body text beside it. The figure is still fully readable.
* (٧ − ٩) «أشهر الأجسام الدورانية» is the whole table, using the auto box `fig:p253-2` (it excludes the caption). It is preceded by a text `table` block with the columns الجسم الدوراني / طريقة توليده / حجمه, so the volume formulas can be searched and read aloud. The drawings themselves (cylinder, cone, ball) are only in the image.

Lessons u7l3–u7l5 have no figures in the book.

## Added content

* **Added questions:** 36 in total.
  * u7l3: 9 (4 mcq, 2 numeric, 2 truefalse, 1 fill).
  * u7l4: 9 (3 mcq, 2 numeric, 2 truefalse, 1 fill, 1 order).
  * u7l5: 8 (3 mcq, 2 numeric, 2 truefalse, 1 fill).
  * u7l6: 10 (3 mcq, 4 numeric, 2 truefalse, 1 match).
* **Added blocks:** 3 `scene3d` placeholders in u7l6 (see SCENES-b.md) and the 250π correction callout. All are marked `origin: "added"`.

## Not done / open points

* No scene JSON files were written. The scenes are proposals only; the placeholders give the expected "scene not written yet" warnings in `--partial` validation.
* Validation: `python3 tools/qbook.py validate books/mathematics-12/src --source --partial` reports 0 errors. The only warnings from my files are the 3 expected "scene not written yet (partial mode)" warnings.

## Verification

An independent verifier checked part B (u7l3–u7l6, PDF 237–259) after conversion.

### What was checked

* **Text and equations.** Every page image of PDF 237–259 was read next to `l3.json`–`l6.json`. Equations were compared symbol by symbol, with 300 dpi crops where the 150 dpi page was unclear (the formula box (٧ − ٥) on 237, the by-parts formulas on 242, the solution line on 243, and the box of مبرهنة (٧ − ١١) on 253). PDF 259 is the back cover and has no content.
* **Glyph readings.** These were compared with part A's pages:
  * the looped letter in the by-parts formula is «ق», the same glyph as the radius «نق» on 253;
  * the general-index glyph is written «ن», as part A does for rule (٧ − ٣) on 225.
* **Questions.** All 93 book exercises (7-3 [١]–[٣٧], 7-4 [١]–[١٨], the تدريب and 7-5 [١]–[١٥], 7-6-1 [١]–[٩], 7-6-2 [١]–[٦]) are present in book order, with the right `page` and `source.ref`.
* **Answers.** Every answer was recomputed with sympy in the verifier's own scripts (`chk/anti.py`, `chk/anti2.py`, `chk/l6.py`):
  * all 22 worked-example results;
  * all 93 book answers and all 36 added answers;
  * each antiderivative by differentiating it at sample points;
  * each definite integral, area and volume against sympy's exact value and the stored `numeric` value.

  There were 0 mismatches. Example (٧ − ٣٥) gives 250π, which confirms the converter's correction of the printed 25π.
* **Distractors and assumptions.** The mcq distractors, `truefalse` corrections and `fill` accept lists were checked. The converter's readings of the ambiguous 7-6-1 [١ جـ], [٣] and [٩] questions were checked against the alternatives, and both values given in each explanation are correct.
* **Figures.** All 14 figure crops were rendered. Every crop was also tested against the PDF text-span boxes, to find body text inside a crop.
* **Scenes.** The scene placeholders and SCENES-b.md were reviewed. They are concrete and buildable, and each tour reproduces a book example with its numbers.

### Corrections made

1. **Transcription, PDF 248, مثال (٧ − ٢٧).** The second solution line was rewritten by the converter as «∫ س ءس + ٢ ∫ ٢س/(س² − ٤) ءس». The book prints **«∫ س ءس + ٤ ∫ س/(س² − ٤) ءس»**, and the line now follows the book.
2. **Notation, PDF 237, formula (٧ − ٥).** The set of the exponent was written `ن \in ح` (reals). The printed glyph is the stylised rational-numbers letter, the same as in rule (٧ − ٣) on PDF 225, not «ح» (which is printed as a plain ح, for example on 225). It is now `ن \in \underset{\sim}{ن}`, consistent with part A.
3. **Transcription, PDF 258, 7-6-2 [١] (u7l6-q12 … q16).** The common stem had been changed to the singular («احسب الحجم المتولد من دوران المنطقة …»). It is restored to the book's wording: «احسب الحجوم المتولدة من دوران المناطق المستوية المحددة بالمنحنيات والمستقيمات التالية حول محور السينات دورة كاملة:».
4. **Figure, شكل (٧ − ٥), PDF 250.** The top edge of the crop took in the descenders of the equation line above (small ticks), and the right edge took in the first letter of the body line «لاحظ …». The crop is now `crop:250:0.09,0.6925,0.473,0.900`.
5. **Figure, شكل (٧ − ٧), PDF 251.** A one-pixel sliver of a body-text «س» was at the right edge. The crop is now `crop:251:0.082,0.628,0.398,0.897`.
6. **Figure, شكل (٧ − ١٤), PDF 256.** The top-right corner contained «نق» from the body line «… نصف قطر قاعدتها نق». The crop is now `crop:256:0.085,0.660,0.394,0.900`. It also now includes the whole «ص» label at the top and the «ص̄» label at the bottom. The right-hand «س» axis label is left out, because it sits beside body text.

Counts:

| kind | corrections |
|---|---|
| missing content | 0 |
| transcription | 2 (items 1 and 3; item 3 covers 5 stems) |
| notation | 1 |
| answers | 0 |
| figures | 3 |
| added questions | 0 |

### Still uncertain

* **Volume theorem on PDF 253.** The condition in مبرهنة (٧ − ١١) is kept as `د(س) > ٠` (f positive), which is the sensible meaning.
* **Exercise 7-6-1 [٩].** The region is ambiguous. The converter's second-quadrant reading (244/3) is kept, and the explanation also gives the other reading (392/3).
* **Cosmetic crop trims.** Some figures lose an axis-end label so that body text stays out of the crop:
  * the right «س» label of (٧ − ٥), (٧ − ٦), (٧ − ٧), (٧ − ١٠), (٧ − ١١) and (٧ − ١٤);
  * the top «ص» label of (٧ − ١٣).

### Validation

After the fixes, `python3 tools/qbook.py validate books/mathematics-12/src --source --partial` reports 0 errors. The only warnings from part B are the 3 expected "scene not written yet (partial mode)" warnings for u7l6.

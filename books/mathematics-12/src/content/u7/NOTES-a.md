# Unit 7 «التكامل» — part A notes (PDF 212–237)

## Lessons written

| id | title | PDF pages | printed pages |
|---|---|---|---|
| u7l1 | التكامل المحدد (titleEn "The Definite Integral") | 212–224 | 210–222 |
| u7l2 | التكامل غير المحدد (titleEn "The Indefinite Integral") | 224–237 | 222–235 |

No merges or splits. The lesson `pages` differ from the stubs (and the task's ranges) by one page each:
* **u7l1 ends on 224, not 223:** exercise 5 parts جـ–ي of «تمارين (٧ – ١)» are printed at the top of
  PDF 224, before u7l2 starts on the same page.
* **u7l2 ends on 237, not 236:** exercises [٤٧] and [٤٨] of «تمارين ومسائل (٧ – ٢)» are printed at the
  top of PDF 237, above the heading «٧ – ٣ التكامل بالتعويض». I put them in u7l2 (questions
  `u7l2-q47`, `u7l2-q48`). **Part B (u7l3, starts on PDF 237) should not convert them again.**
  (When I checked, `l3.json` was still the empty stub.)

The section-title boxes «٧ – ١ التكامل المحدَّد» (PDF 212) and «٧ – ٢ التكامل غير المحدَّد» (PDF 224)
are not repeated as heading blocks because they are the lesson titles (same as u6).

**unit.json:** PDF 212 has only the banner «الوحدة السابعة: التكامل», which is decoration. The book
prints **no objectives, no intro text and no opening photo** for this unit. I added only
`"titleEn": "Integration"`; `objectives` stays `[]` and there is no `intro` or `image`. Lesson
includes and `questions` are unchanged.

## Counts

| | u7l1 | u7l2 | total |
|---|---|---|---|
| top-level blocks | 56 | 57 | 113 |
| blocks incl. those nested in examples and callouts | 162 | 151 | 313 |
| worked examples | 7 (٧-١ … ٧-٧) | 9 (٧-٨ … ٧-١٦) | 16 |
| figures (image blocks) | 1 | 1 | 2 |
| tables | 0 | 1 (الجدول ٧ – ١) | 1 |
| book questions | 25 | 48 | 73 |
| added questions (`generated`) | 10 | 9 | 19 |
| scene placeholders | 1 | 2 | 3 |

* u7l1 book questions: «تمارين (٧ – ١)» 1 (أ–هـ), 2 (أ–ب), 3 (أ–ب), 4 (أ–و), 5 (أ–ي). One question
  per part. Types: 3 numeric, 2 mcq («أيهما أكبر» → mcq with the two integrals plus «متساويان»),
  20 open (proofs, bounds, symbolic answers).
* u7l2 book questions: «تمارين ومسائل (٧ – ٢)» [١]–[٤٨]. Types: 16 numeric (definite integrals with one
  real value), 32 open (indefinite integrals, mean-value c values, which can be two numbers, and curve
  equations).
* The lesson body has no «تدريب» items in this range.

## Figures

Both figures use manual crops, because the automatic boxes cut the axis labels:
* `crop:212:0.16,0.4505,0.835,0.697` for شكل (٧ – ١), the Riemann rectangles. The body text line
  above the figure ends at y≈0.454, and the axis label «ص» starts at y≈0.451, so the two overlap
  vertically. A few tiny fragments of the descenders of that text line remain at the top right of
  the crop. Cropping lower would cut «ص». This is cosmetic.
* `crop:230:0.14,0.31,0.455,0.437` for شكل (٧ – ٢), the mean-value rectangle. It is clean.

## Notation decisions

* «ن» (number of sub-intervals, printed as a stylised ring-with-dot glyph) is written `ن`. The index
  is `ر`, and the sample point is `س_{ر}^{*}`.
* Σ is written `\underset{ر = ١}{\overset{ن}{مجـ}}` and the limit `\underset{ن \to \infty}{نها}`. The
  area is `سط_{أ}^{ب}`, and an evaluation bar is `\Big|_{أ}^{ب}`.
* The set in the power rule (٧ – ٣) is `\underset{\sim}{ن}` (the rationals, the same glyph and
  convention as u6).
* Relations and arrows are in logical form. The book prints them mirrored in RTL (e.g. «٣ ≥ س ≥ ١»
  → `١ \leq س \leq ٣`, «⟸» → `\Rightarrow`, «∋» → `\in`, «⟺» → `\Leftrightarrow`). I checked this
  against the context of every inequality in مبرهنة (٧ – ٥) and (٧ – ٦) and in examples ٧-٦ and ٧-٧.
* Points are written in logical (س ، ص) order. A pixel crop of مثال (٧ – ٩) confirmed that the first
  coordinate is printed on the right.
* Open intervals are written `]أ ، ب[`, as in u6.
* `لو` is kept as printed. The book uses it for the natural logarithm (∫ ءس/س = لو|س| + ث;
  ٥^{٣ع} = هـ^{٣ع لو ٥}). Numeric answers use ln.

## Book errors, typos and how I handled them

* PDF 216, مثال (٧ – ٣): «في أى موضع» → corrected to «أي».
* PDF 221–222, مثال (٧ – ٧): «[إستناداً إلى المبرهنة …]» → normalised to «استناداً». The text
  «اذا كانت» in مبرهنة (٧ – ٣) (PDF 218) is kept as printed.
* PDF 216, تعريف (٧ – ٢) refers to «النهاية (٧ – ٢)», although the formula is numbered (٧ – ٢أ)/(٧ – ٢ب).
  It is kept as printed.
* PDF 215 and 217, examples ٧-٢ and ٧-٣: the book shows cancellation strokes inside fractions. I wrote
  the expressions without the strokes; the next line of the book already shows the simplified form.
* PDF 223, exercise 4: the fourth part is labelled «ء» (a typo for «د»); it is written as part د.
* PDF 225, proof of مبرهنة (٧ – ٧): the proof concludes «(ل١ − ل٢)' = ٠ ⇒ (ل١ − ل٢) ثابت» because
  «مشتقة الثابت تساوي صفراً», which is the converse of what is needed. The printed text is kept. I added
  a short `note` callout (`origin: "added"`) explaining that the step really uses «a function with zero
  derivative on an open interval is constant», a consequence of the mean value theorem.
* No numerical errors were found in the worked examples. Every result was re-derived with sympy: ٧-١ = ١٢,
  ٧-٢ = ٤٤/٣, ٧-٣ = (ب³ − أ³)/٣, the four ٧-٧ bounds with the exact values inside them, ٧-٩ ث = −١٦,
  ٧-١٠ ث = −٤, ٧-١١ = ١٠ ، ١٤/٣ ، ١٠, ٧-١٢ ك = ٤, ٧-١٣ جـ = ٤, ٧-١٤ جـ = −٢ ، ٤/٣, ٧-١٥ ب = هـ + ٢,
  د = π²/٩ + √٣, هـ = π²/١٨ − ١, and ٧-١٦ ب = π/٤, هـ = ٠. All rows of الجدول (٧ – ١) were checked by
  differentiating and integrating.

## Book questions answered with an assumption

* **(٧ – ٢) [١١]** is the piecewise function {س² + ١ ، س ≥ ٢ ؛ ٣س − ١ ، س ≤ ٢}. I read the printed
  «≤/≥» glyphs with the RTL mirror rule, giving س² + ١ for س ≥ ٢ and ٣س − ١ for س ≤ ٢. Both
  branches equal ٥ at ٢, so this reading is continuous. Answer: ٣٤/٣. The opposite reading would
  give ٦٧/٦; the explanation mentions this.
* **(٧ – ١) [١] د** «∫_{−١}^{٠} أ ص² ءص»: أ is treated as a constant, giving أ/٣.
* **(٧ – ١) [٣]** «أيهما أكبر» is made an mcq with a third choice «التكاملان متساويان» and
  `shuffle: false`.
* **(٧ – ١) [٥]** «الحدين الأدنى والأعلى» use the actual minimum and maximum of the integrand on the
  interval, as in مثال (٧ – ٧). For جـ (س² + ٢س on [−٢ ، ٣]), the minimum is −١ at س = −١, not at an
  endpoint, giving −٥ ≤ ∫ ≤ ٧٥. For ط and ي, monotonicity of لو and هـ^س is used.
* **(٧ – ٢) [٣٦] and [٣٨]**: the negative root is rejected because it is outside the interval.
  **[٤٧]** gives ص² = س² + ٩; the branch ص = −√(س² + ٩) is chosen because the point (٤ ، −٥) has
  ص < ٠. **[٤٦]** gives |ص| = |س|; ص = س is chosen through (٢ ، ٢).
* Indefinite-integral answers are given with + ث. Their correctness was checked by differentiating
  in sympy.

## Added content (`origin: "added"`)

* 3 `scene3d` placeholders (see SCENES-a.md): `scenes/u7-riemann-sum.json` (u7l1, p213),
  `scenes/u7-antiderivative-family.json` (u7l2, p225), `scenes/u7-integral-mean-value.json` (u7l2, p230).
* 1 note callout (proof of مبرهنة ٧ – ٧, p225).

## Not done or uncertain

* Nothing in the range was skipped. Equations I was least sure of on first reading (the ٧-٧ د
  trigonometric rewriting, example ٧-١٦ جـ with ٥^{٣ع}, and exercise [١١]) were re-checked against
  zoomed renders of the page.
* The validator reports only the expected "scene not written yet (partial mode)" warnings for my three
  scene files, and 0 errors.

## Verification

Independent check of part A (u7l1, u7l2; PDF 212–237) against the page images, with 200–600 dpi
renders of the original PDF where a detail was unclear.

### What was checked

* **Every page 212–237**, block by block: headings, paragraphs, the «تذكّر أن» box, definitions
  (٧ – ١) … (٧ – ٤), theorems (٧ – ١) … (٧ – ١٠), the rule (٧ – ٣), the notes, الجدول (٧ – ١) (all 9 rows
  × 3 columns), all 16 worked examples (٧ – ١ … ٧ – ١٦) line by line, and all 73 book exercises with
  every part. Nothing is missing and the order matches the book. Lesson page ranges (212–224 and
  224–237) are correct: exercise 5 جـ–ي is on PDF 224, and [٤٧]/[٤٨] are on PDF 237. Part B's `l3.json`
  does not repeat [٤٧]/[٤٨].
* **Notation direction:** every inequality and arrow in مبرهنة (٧ – ٥) and (٧ – ٦), examples ٧-٦ and ٧-٧,
  exercises (٧ – ١) [٢] and [٤] (300 dpi crop: the printed glyphs alternate ≥/≤ exactly as the logical
  statements require), and the piecewise conditions in مثال (٧ – ١١) جـ and exercise (٧ – ٢) [١١]. The
  reading of [١١] (س² + ١ when س ≥ ٢) uses the same printed glyph pattern as مثال (٧ – ١١) جـ on PDF 228,
  where the meaning is forced (|س − ٢| = س − ٢ when س ≥ ٢), so it is the right reading.
* **Answers:** all 73 book answers and all 19 added answers were recomputed with sympy. Definite
  integrals were evaluated exactly. Every indefinite-integral model answer was differentiated back to
  its integrand. The mean-value c-values were solved and filtered to the interval. The (٧ – ١) [٥] bounds
  were checked against a dense numerical min/max of the integrand. The four curve equations were checked
  through their points and slopes. All worked-example results were also re-derived: ٧-١ … ٧-١٦,
  ٧-٩ ث = −١٦ and ٧-١٤ جـ = −٢ ، ٤/٣. No wrong value, mcq key, truefalse value or match pair was found.
* **Figures:** both crops were rendered. شكل (٧ – ٢) is clean. شكل (٧ – ١) is kept: an ink scan at 600 dpi
  shows the «ص» label starts at y = 0.4510 and the text line above ends at y = 0.4543, so a rectangular
  crop has to include either a sliver of that line (top right) or cut «ص». The current y0 = 0.4505 keeps
  «ص» whole. No other educational figure is in the range; the other auto boxes are heading panels or
  formula boxes.
* **Scene placeholders and SCENES-a.md:** the placeholders are in the right places (PDF 213, 225, 230).
  The numbers in the proposals were recomputed: Sₙ = (١٢ن + ٨)/ن gives ١٤، ١٢٫٨، ١٢٫٠٨; c = 2/ln2 − 1 ≈ 1.885;
  ٧-٩ ث = −١٦. They are correct and buildable.

### Corrections made

* **Line breaks (rendering bug, 10 strings):** several strings had the literal two characters `\n`
  (JSON `\\n`) in place of a real line break. The app's rich-text parser treats `\n` as a break only
  when the next character is not a letter, so before an Arabic letter (`\nب)`, `\nأوجد`, `\nومن`) it
  would have printed «\n» as text. All were replaced by real newlines:
  * u7l1: the problems of examples ٧-٤ (PDF 218), ٧-٥ (219), ٧-٦ (220) and ٧-٧ (221), and the explanations
    of q01, q02 and q05;
  * u7l2: the problems of examples ٧-١١ (228), ٧-١٥ (232) and ٧-١٦ (233).
* **u7l1-q05 (PDF 223, تمارين (٧ – ١) [١] هـ):** the stem was shortened to «احسب:». The book's instruction
  «باستخدام تعريف التكامل المحدّد احسب» covers all parts of [١], so it was restored. The explanation
  already builds on the definition-derived result of [١] جـ.
* **Numeric tolerances (u7l2 q05, q16, q22, q29, q32):** these answers are smaller than 1 in absolute
  value (0.114, 0.268, 0.307, 0.217, −0.386). The relative tolerance of 0.01 rejected correct answers
  rounded to two decimals (e.g. 0.11 or 0.22). `absTolerance: 0.005` was added.
* **u7l1-q03 explanation:** the unclear phrase «اختيار نهاية كل فترة الجزئية اليمنى» was reworded to
  «اختيار الطرف الأيمن لكل فترة جزئية».

### Still uncertain

* The faint text sliver at the top right of the شكل (٧ – ١) crop (cosmetic, see above).
* The set symbol in the rule (٧ – ٣) is written `\underset{\sim}{ن}` (the rationals), following u6.
  The printed glyph is a stylised letter, and the meaning is clear from context.

After the fixes, `python3 tools/qbook.py validate books/mathematics-12/src --source --partial` reports
0 errors. The only warnings from these files are the three expected «scene not written yet» warnings.

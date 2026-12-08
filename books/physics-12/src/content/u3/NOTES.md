# Unit 3 «الإلكترونيات» (Electronics): extraction notes

PDF pages 63–86 (printed ٦١–٨٤). All page numbers below are PDF page indexes.

## Lessons created

| id | title | pages | notes |
|---|---|---|---|
| u3l1 | أشباه الموصلات وأشباه الموصلات النقية | 64–66 | **Merged** two TOC entries, «أشباه الموصلات» and «أشباه الموصلات النقية», which both start on page 64. The general part is only one page long. |
| u3l2 | أشباه الموصلات غير النقية | 66–69 | Includes the two transition sentences at the top of page 69 («إن من شأن هذه الخصائص…»، «فماذا يقصد بالوصلة الثنائية؟»). They come before the «الوصلة الثنائية» heading. |
| u3l3 | الوصلة الثنائية | 69–72 | Includes the forward- and reverse-bias sections. |
| u3l4 | استخدام الوصلة الثنائية في تقويم التيار المتردد | 72–72 | Short: 2 paragraphs and figure (٩). I kept it as its own lesson because it is a separate TOC entry. |
| u3l5 | الترانزستور | 73–75 | Ends just before the heading «استخدامات الترانزستور» on page 75. |
| u3l6 | استخدامات الترانزستور | 75–81 | Covers the amplifier, the common-base and common-emitter methods, the comparison table, «فوائد استخدام الترانزستور», and the closing activity. |
| review | تقويم الوحدة | 82–86 | `review.json`: 61 questions. Each one has a `lesson` link. |

The unit opening page (63) is in `unit.json`. It holds all 9 objectives verbatim. Objective 6 keeps its two sub-items as `\n`-separated lines. `image` points to the opening photo. The page has no introductory paragraph, so there is no `intro`.

## Counts

* **Blocks:** 131 top-level lesson blocks, plus 13 blocks inside the 2 worked examples.
  * u3l1: 25 · u3l2: 17 · u3l3: 25 · u3l4: 5 · u3l5: 24 · u3l6: 35
* **Figures:** 17 `image` blocks, covering every figure in the book: الشكل (١) to (١٧).
  * The comparison table on page 80 is a real `table` block.
  * The unit photo is a crop.
  * Question u3-r03h has a crop of the four circuit symbols.
* **Worked examples:** 2. Both are copied with their full solutions: «مثال» on page 75 (Kirchhoff) and page 77–78 (common-base gains).
* **Equations:** 13 display equations, all in QMath with the book's Arabic symbols:
  * ت = current, م = resistance, جـ = voltage.
  * Latin E, B, C subscripts are used, as printed.
* **Book questions:** 86 in total.
  * 25 in-lesson questions: u3l1 7, u3l2 6, u3l3 7, u3l4 0, u3l5 3, u3l6 2.
  * 61 unit-review questions. The review has 14 questions (س١–س١٤); I split their parts, giving 13 fill, 10 true/false, 10 mcq, 23 open and 5 numeric.
* **Generated questions:** 55. Per lesson: u3l1 10, u3l2 9, u3l3 9, u3l4 8, u3l5 9, u3l6 10.
  * Types used: mcq, multi, truefalse, fill, numeric, match, order, open.
* **3D scenes:** 6 `scene3d` placeholder blocks, one per lesson, each marked `origin: added`. They are described in `SCENES.md`.

The validator reports **0 errors** for u3. The only u3 warnings are the 6 "scene not written yet" warnings.

## In-lesson questions

The lessons have no formal «أسئلة / تدريب» boxes. Instead the text asks guided-inquiry questions, for example the questions under figures (١), (٣), (٤), (٥), (٧), (٨), (١٠), (١٢), (١٤), and «فكيف تتم عملية التكبير؟».

* These questions stay in the lesson blocks, word for word.
* They are also converted into `uNlK-qNN` questions with `source.kind: "book"`. Their refs read like «متن الدرس — أسئلة الشكل (٣)».
* The book usually answers them in the next paragraph. The model answers follow that text.

## Figures

* Most figures use the auto-detected box (`fig:pPPP-K`). I checked every one visually.
* Manual crops:
  * Unit photo: `crop:63:0.183,0.18,0.813,0.366`. The auto box `p063-1` is the title banner, not the photo.
  * Figure (١٧): `crop:79:0.225,0.485,0.81,0.69`. The auto-detector split it into `p079-2` (the circuit) and `p079-3` (the output-signal sketch), so the crop joins them.
  * The symbol row in review question س٣(٨): `crop:85:0.26,0.074,0.84,0.137`. The transistor symbol (د) reaches up to the level of the question line, so the crop also includes the printed line «أحد هذه الرموز الآتية هو رمز الترانزستور:»; cutting it off would also cut the symbol. I set `shuffle: false` because the choices are «الرمز (أ)… (د)».
* Auto boxes that are not figures, so I did not use them:
  * `p064-1`: a heading box.
  * `p075-2` and `p077-1`: the «مثال» icon.
  * `p078-1`: an empty false detection.
  * `p080-1`: the table, which is now a table block.
  * `p083-*` to `p086-*`: page-border ornaments.
* Figure (١١) (`fig:p073-2`): the labels «الباعث / المجمع» touch the top edge of the box but are fully legible.
* Most figure captions are just «الشكل (n)», as printed. Every image has a descriptive `alt`.

## Corrections of obvious typos

| Page | Printed | Corrected to |
|---|---|---|
| 64 | «Insula-tors» (hyphenated at a line break) | Insulators |
| 69 | «وتعرف البلورتين الملتحمتين… بأسم» | «تعرف البلورتان الملتحمتان… باسم» (in the definition block) |
| 71 | «الإنحياز» | «الانحياز» |
| 76, 79 | «Amplificatioin» | «Amplification» |
| 80 | «أن أكثر الدوائر شيوعاً» | «إن أكثر الدوائر شيوعاً» |

Other changes:

* Page 68: the parenthesis opened in «(أي تكون ذرة الجاليوم…» is never closed. I closed it after «غير مكتملة».
* Pages 76–78: the book mixes lower-case «c» and upper-case «C» as the subscript of ت, م and جـ. I normalised everything to `_{C}`.
* Pages 69, 72, 73: line-break hyphens and a few double spaces were removed.

## Things kept as printed but worth knowing

* **Page 73, the transistor's inventors:** the text says «براتينيان وباردين عام ١٩٤٨م».
  * The spelling of Brattain is kept as printed.
  * Historically, the transistor was invented at Bell Labs in December 1947 (Bardeen, Brattain and Shockley) and announced in 1948.
* **Page 69, depletion-region width:** the book gives about «(٢) ميكرومتر». Real widths depend on doping and are often smaller. I kept the book's value and used it in question u3l3-g01.
* **Page 77, worked example:** the substitution writes «(فولت)» after both the numerator and the denominator of the voltage-gain fraction. I kept it.
  * The results are 50000/11 = 4545.4 and 500000/121 = 4132.2. I checked both with Python and they are correct.
* **Page 80, comparison table:** it gives the common-emitter input resistance as «منخفضة», the same as common base. I kept it.
* **Page 73:** «وهي من نوع (P)، (N) تعالج بطريقة معينة…» is awkward but kept.

## Book questions answered with an assumption

* **س١ (ز)**, «تمتلك ….. عالية، …… خدمة طويلة»: I accepted «قدرة» for the first blank and «فترة / مدة» for the second. This follows page 76: «وقدرته العالية… ويعمل لفترة زمنية طويلة».
* **س١ (ب), (ح), (ل):**
  * (ب) is graded in the order the book's definition uses (الخامسة then الثالثة). The explanation says so.
  * (ح) and (ل) accept the end crystals and the three amplifier methods in any order.
* **س٢ (ط)**, «معامل تكبير التيار = تيار المجمع ÷ تيار الباعث»: I marked it **true**.
  * This holds for the common-base method, the one the book derives gain formulas for.
  * The explanation notes that in common-emitter the ratio is ت_C ÷ ت_B.
* **س٤**: the book has no explicit definition for «أشباه الموصلات النقية» or «معامل تكبير الترانزستور». I composed both model answers from the lesson text, and the explanations say so.
* **س٩, س١١, س١٢** ask for drawings. They are `open` questions, and the model answer describes the drawing and points to figures (٩), (١٠), (١١) and (١٥).
* **س١٣**: «تيار المخرج / تيار المدخل» in a common-base circuit is read as ت_C = 40 µA and ت_E = 50 µA. Results:
  * current gain 0.8
  * voltage gain = (40e-6 × 130e3) / (50e-6 × 40) = 2600
  * power gain 2080
* **س١٤ (common emitter)**: the book gives no explicit common-emitter formulas. I used its definitions:
  * gain = output ÷ input, so current gain = ت_C / ت_B = 100
  * «تكبير القدرة = معامل تكبير الجهد × معامل تكبير التيار»
  * voltage gain = (1e-3 × 25e3) / (10e-6 × 1e3) = 2500, so power gain = 2500 × 100 = 250000

Every numeric answer, in the book questions and the generated ones, was computed in Python.

## Other notes

* `titleEn` comes from the English printed in the book (`figures.json`) for u3l1–u3l5. u3l6 has no printed English title, so «Uses of the Transistor» is my own.
* The book gives no per-lesson objectives, so the lessons have no `objectives` field. The unit objectives are in `unit.json`.
* The only additions are the 6 `scene3d` placeholders. There are no added explanatory blocks.

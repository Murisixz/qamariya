# Unit 3 — extraction notes (المعادلات, PDF pages 115–166, printed ١١٣–١٦٤)

One agent (convert batch B) converted the whole unit: four lessons, unit.json, review.json. Every page
was read from the 150-dpi page images (zoomed to 170–200 dpi where the print is small); the OCR text
was used only as a hint. All numbers in examples and every answer were checked with sympy.

## Files and lessons

| Lesson | Title | PDF pages (printed) | Top-level blocks (incl. nested) | Images | Book Qs | Added Qs |
|---|---|---|---|---|---|---|
| u3l1 | معادلة الدرجة الأولى ذات متغيرين | 115–127 (١١٣–١٢٥) | 20 (93) | 4 (شكل ٣–١ … ٣–٤) | 32 | 9 |
| u3l2 | نظام المعادلات من الدرجة الأولى في متغيرين | 127–143 (١٢٥–١٤١) | 39 (170) | 4 (شكل ٣–٥ … ٣–٨) | 19 | 9 |
| u3l3 | معادلات الدرجة الثانية في متغير واحد | 143–154 (١٤١–١٥٢) | 34 (114) | 0 | 30 | 9 |
| u3l4 | مسائل تطبيقية | 154–161 (١٥٢–١٥٩) | 7 (88) | 0 | 14 | 8 |
| review.json | تمارين ومسائل عامة + اختبار الوحدة | 162–166 (١٦٠–١٦٤) | — | — | 45 | — |

Totals: **100 top-level lesson blocks** (465 counting nested blocks), **8 figures** (all the book's
figures of the unit; the opener page 115 has no picture), 4 `scene3d` placeholders, **140 book
questions** (95 in lessons + 45 in the review), **35 added questions**.

* **Page ranges changed** (the stubs were based on the table of contents; each lesson's exercises run
  onto the first page of the next lesson):
  * u3l1 115–126 → **115–127** (exercises [٤]–[٦] are on p.127, above the title of lesson 2);
  * u3l2 127–142 → **127–143** (exercises ثالثاً [٢]–[٨] and رابعاً are on p.143);
  * u3l3 143–153 → **143–154** (exercises [٣]–[١٤] of «القانون العام» are on p.154);
  * u3l4 starts in the middle of p.154 (its title is below them) and ends on p.161.
  No merges or splits.
* `unit.json`: `titleEn` «Equations». The book prints no list of unit objectives and no opener picture,
  so `objectives` stays empty and there are no unit blocks.
* Validation: `python3 tools/qbook.py validate books/mathematics-9-part1/src --source --partial` →
  0 errors; the only warnings from u3 files are the 4 expected «scene not written yet» placeholders.

## Transcription decisions

* Worked solutions are `example` blocks; each line of working is an `equation` block with the book's
  bracketed reason (« ( بطرح ص من الطرفين ) ») kept as `\text{…}` on the same line; the book's
  numbering (١) (٢) (٣) of equations is the `label`. Tables of values (س ، ص ، (س ، ص)) are `table`
  blocks inside the examples.
* Relations are written in logical order inside math: the book prints right-to-left forms such as
  «ص ∋ {…}» and «٠ < Δ»; they are written `ص \in \{…\}` and `\Delta > ٠`.
* Ordered pairs: the book's pairs are read right-to-left ((س ، ص) with س on the right); in math they are
  written `(س ، ص)` with س first. The pairs of exercise [١٠] of «تمارين ومسائل عامة» were checked against
  the equations to be sure of the order.
* u3l1: the five «تدريب» items (which of these is a first-degree equation in two variables?) are mcq
  questions; the items that are not first degree have three choices (first degree in two variables /
  first degree in one variable / not first degree).
* u3l2: the «نشاط» (graphs of the two equations of example (٦)) is followed in the book by its own answer;
  that answer is kept as a paragraph and an added «ماذا يُتوقَّع أن تلاحظ؟» callout gives the two value
  tables and the meeting point. The two notes of p.142 (parallel lines → ∅, coincident lines → infinitely
  many solutions) are a list.
* u3l3 has two separate «تمارين ومسائل» sets (after the factoring method, p.147, and after the general
  formula, pp.153–154) plus two «تدريب» items; their `source.ref`s say which set:
  «تمارين ومسائل (طريقة التحليل) — السؤال k» and «تمارين ومسائل (القانون العام) — السؤال k».
* Quadratic answers are `fill` questions with the blanks «الحل الأكبر … الحل الأصغر» so the order of
  the roots is fixed. Where the book approximates a square root (√٧ ≈ ٢٫٦٥ …), the accept lists contain
  the spellings from the book's approximation and from the exact value, rounded to 1, 2 and 3 decimals.
* u3l4 example (٢): the book's «مرفوض لماذا ؟» is also a book question (`source.ref` «سؤال في متن
  الدرس»), and an added «think» callout explains why −٥٠ is rejected and checks the answer (the book
  leaves the check «على الطالب»).
* Review (`u3-r01` … `u3-r45`, each with `lesson`): graphing exercises [١]–[٦], [٩] and «اختبار الوحدة»
  [١ (أ)] are open questions with model answers (value tables / example equations); exercise [١٠] is a
  `match` question. The book's table has a fifth set «(١ ، ٤) ، (٤ ، ١)» that fits none of the four
  equations (it is a distractor); the match type has no place for an extra item, so it is named in the
  stem. Exercises [٢٠] and [٢٨] have no real solution (Δ = −١٩ and −٢٤); they are mcq with ∅ as the answer.
  «اختبار الوحدة» questions have ids `u3-r41a`, `u3-r41b`, `u3-r42` … `u3-r44` and refs
  «اختبار الوحدة — السؤال k».

## Errors and typos in the book

* p.132 (u3l2, example (٣)): a division step is printed «٢ص/−٢» while the line before has −٢ص; written
  with the correct sign `\frac{-٢ص}{-٢}`.
* p.153 (u3l3): «أما س = …» for «إما س = …» → written «إما».
* p.160 exercise [٤]: «مكملتها» is the **supplement** (الزاويتان المتكاملتان: sum ١٨٠°), so the answer is
  ١٣٥° (and the supplement ٤٥°). If the authors meant the complement (المتممة), the answer would be ٦٧٫٥°;
  the explanation uses the meaning of the word as printed.
* Several small spelling slips kept as printed in the stems because the meaning is clear: «باحدى»،
  «الى» (p.154–155), «فاوجد قياس كلاً من» (p.160), «اذا كان» (p.161), «أحسب» (p.161).

## Book questions answered with an assumption

* u3l4 exercise [١] (two pens and four rulers cost ١٠٠ ريال; find each price) has only one equation in two
  unknowns, exactly like the book's own example (١ – أ). It is an open question; the model answer gives
  the equation ق + ٢م = ٥٠ and several solution pairs and says that a second piece of information would
  be needed.
* u3l4 exercise [٦] (difference ٧, product ١٤٤, the smaller number): both ٩ and −١٦ are accepted
  (the book does not say «طبيعيان»); likewise [١٣] accepts −٩ ، −٧ as well as ٧ ، ٩.
* Review [٧]: ل = ١ or ل = −١ (both valid; the stem asks for the larger first).
* Review [٣٩]: read as «the enemy counted ¼ of the vehicles and ⅓ of the bulldozers, ٥ in all»
  → ١٢ vehicles and ٦ bulldozers.

## Figures

* `crop:121` (شكل ٣–١), `crop:122` (شكل ٣–٢), `crop:125` (شكل ٣–٤) — graphs; the crop of p.125 keeps a
  thin sliver of the text line above it so the ص label of the axis is not cut.
* `crop:124` (شكل ٣–٣) includes its printed caption because the caption sits inside the figure frame.
* `crop:138`, `crop:139`, `crop:140`, `crop:141` (شكل ٣–٥ … ٣–٨) — graphs of systems; the crop of p.140
  starts below the table above it.
* Nothing illegible. No figure could not be cropped.

## Scene proposals

See SCENES.md: `u3-line-from-equation` (l1), `u3-two-lines-system` (l2), `u3-completing-square-tiles`
(l3), `u3-parabola-roots` (l3).

## Verification

Independent check by verify batch T2 (2026-12-08, about 9:15 AM).

**What was checked.** Every page PDF 115–166 against `l1.json`–`l4.json` and `review.json`, symbol by
symbol: every worked line of every example (signs, coefficients, the bracketed reasons), every table of
values (pairs read right-to-left in the book and written (س ، ص) in math), the general forms, the
derivation of the general formula, the Δ cases (> / = / <), the lists and «تذكر» box, and every exercise
stem (the fraction ٣/٢ in ثانياً [٤] of lesson 2 checked on a 200 dpi crop). All answers recomputed with
sympy: the 19 systems of lesson 2 (incl. the coincident and parallel cases), the 30 quadratics of
lesson 3 (with the book's root approximations and the exact roots), the 14 word problems of lesson 4,
the 45 review items (incl. the four-equation match of [١٠] — the fifth set (١ ، ٤) ، (٤ ، ١) indeed fits
none) and all 35 added questions. All 8 figures rendered. Every book question has `source.kind`
"book", a PDF `page` and a `source.ref` naming its set; review items carry `lesson`.

**Corrections.**
* l2, شكل (٣ – ٥) (p.138): alt text said «مستويان إحداثيان» (two coordinate planes); the figure is one
  plane with two lines → «مستوى إحداثي فيه مستقيمان».
* l1, شكل (٣ – ٣) (p.124): the crop started in the descenders of the text line above; top moved from
  0.16 to 0.164 (the ص label and arrow stay whole).
* l1, «التحقق» of example (٥) (p.121): the pair «( ١ ، ٠ )» was plain text while all other pairs are math;
  now `$(١ ، ٠)$`.
* l3, q16, q19, q23, q28 (pp.148, 154): these stems ask for hundredths, and with the book's approximations
  the answers are 3.70 / 0.30, −0.70 / −4.30, −0.20, 7.40 / 0.60; the grader compares strings, so the
  trailing-zero spellings were added to `accept`.

**Still uncertain (unchanged).** l4 [٤] «مكملتها» read as the supplement (١٣٥°); l4 [١] has only one
equation (open question); review [٢٤] needs √١٧٧, which the book does not approximate (the stem asks
for hundredths). The «قرّب الناتج لأقرب جزء من مئة» lines in the stems are the converter's additions,
not printed.

Validation: `python3 tools/qbook.py validate books/mathematics-9-part1/src --source --partial` → 0 errors;
the only u3 warnings are the 4 expected «scene not written yet» placeholders.

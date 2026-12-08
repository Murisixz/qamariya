# Unit 5 — extraction notes («الهندسة», PDF pages 9–66, printed ٧–٦٤)

Converted by batch agent C (lessons u5l1–u5l9, review.json, unit.json, SCENES.md, and the book's
`content/front.json`).

## Lessons

| Lesson | Title | PDF pages (stub) | Blocks | Figures (crops) | Book Qs | Added Qs | Scenes |
|---|---|---|---|---|---|---|---|
| u5l1 | الدائرة | 9–12 (9–11) | 25 | 6 (5-1…5-6) | 17 | 7 | u5-line-circle |
| u5l2 | العمود النازل من مركز الدائرة على الوتر | 12–18 (12–17) | 8 | 8 (5-7…5-14) | 11 | 7 | u5-chord-perpendicular |
| u5l3 | أوتار الدائرة | 18–23 | 11 | 9 (5-15…5-23) | 7 | 6 | — |
| u5l4 | الزاوية المركزية والأقواس | 24–29 (24–28) | 21 | 12 (5-24…5-35) | 14 | 8 | — |
| u5l5 | القطاع الدائري | 29–32 (29–31) | 13 | 13 (5-36…5-42, 5-41/5-42 as 4 crops each) | 16 | 8 | — |
| u5l6 | الزاوية المحيطية | 32–38 (32–37) | 32 | 19 (5-43…5-55, sub-figures separate) | 10 | 8 | u5-inscribed-central |
| u5l7 | الشكل الرباعي الدائري | 38–45 (38–44) | 18 | 11 (5-56…5-66) | 5 | 7 | — |
| u5l8 | المماس | 45–54 (45–53) | 29 | 10 (5-67…5-76) | 17 | 8 | u5-tangent-radius |
| u5l9 | الأوضاع النسبية لدائرتين | 54–62 | 32 | 14 (5-77…5-89, 5-83 أ/ب separate) | 10 | 8 | u5-two-circles |
| review.json | تمارين ومسائل عامة (٥ : ١٠) + اختبار الوحدة (٥ : ١١) | 63–66 | — | 7 (5-90…5-96) | 35 | — | — |

Totals: **189** top-level lesson blocks, **109** distinct figure crops (block images + question
images, lessons and review), **142 book questions** (107 in lessons + 35 in the review),
**67 added questions**, **5** scene placeholders (SCENES.md).

* **Page ranges extended.** Every lesson's «تمارين ومسائل» spill onto the first page of the next
  lesson (the new lesson starts lower on that page), so the shared page belongs to both:
  l1 [9,12], l2 [12,18], l4 [24,29], l5 [29,32], l6 [32,38], l7 [38,45], l8 [45,54]. l9 ends on 62;
  the review starts on PDF 63.
* `unit.json`: `titleEn` "Geometry"; no objectives (the unit has no opener page — PDF 9 starts directly
  with «٥ : ١ الدائرة»), so no opener image.
* Lesson titles follow the contents page. The in-page heading of lesson 9 reads «الأوضاع المختلفة لعلاقة
  دائرتين» while the contents page has «الأوضاع النسبية لدائرتين»; the stub/contents title is kept.
* Theorems, converses and corollaries («مبرهنة», «عكس المبرهنة», «نتيجة») are `callout` `law`; their
  proofs (المعطيات / المطلوب / العمل / البرهان) are `example` blocks titled «برهان المبرهنة (…)» with the
  figure inside the solution.
* Activities: every «نشاط» is an `activity` block; an expected-observation note («ماذا يُتوقَّع أن
  تلاحظ؟», `origin: added`) follows each activity whose answer the book does not give (l6 activities
  1–3, 5, 6; l7 activity). l6 activity 4 and the l8 activity are answered in the book's own text right
  after them, so no note was added there.
* Multi-part book questions are split one question per part (ref «… — السؤال ٤ (ب)», or «(أولاً)»
  where the book uses أولاً/ثانياً). Proofs («أثبت», «برهن») are `open` with complete model proofs.

## Letters and notation

* The book's fourth letter is «ء» (أ ، ب ، جـ ، ء …), kept as printed everywhere.
* The second centre in lessons 8–9 and the review is printed in the Baghdad font as a glyph that looks
  like «دَ»; it is **ن** (the font's ن), written «ن».
* l5 uses «ط» as the book does for π where the book writes it (ط = ٣٫١٤ or ٢٢/٧); answers use the
  value the exercise states.
* The book prints the empty set as «Φ»; written `\emptyset`.
* Relations in RTL expressions were read by meaning (e.g. l9 case 1 «أكبر من» is `>`; the other two
  `<`), checked against the words around them.

## Errors in the book and how they were handled

* **l9, p.55 (one circle inside another):** the book says the distance between the centres is «أصغر من
  مجموع نصفي قطريهما», `|م₁ م₂| < نق₁ + نق₂`. Kept as printed; added a note «تنبيه»: the correct
  condition is `|م₁ م₂| < نق₁ − نق₂` (smaller than the sum is also true of intersecting circles).
* **l9, p.56 (intersecting circles):** `|م₁ م₂| < نق₁ + نق₂` is printed without the lower bound; added a
  note «تنبيه» with `نق₁ − نق₂ < |م₁ م₂| < نق₁ + نق₂`, and a summary «تذكّر» callout of all five cases.
* **l8, theorem 5-10:** printed «يكون عمودي» — grammatical typo, written «يكون عمودياً».
* **l7 exercises:** the numbering jumps from [٢] to [٤]; there is no exercise [٣] in the book. Refs use
  the printed numbers (السؤال ١، ٢، ٤، ٥، ٦).
* **l6, p.37:** the «تدريب» box label has no number (blank); ref «تدريب».
* **Review, test Q1 (أ):** «تستخدم العلاقة طول القوس ÷ محيط الدائرة = س° ÷ ٣٦٠° عند حساب» offers
  (١) مساحة القطاع (٢) طول قوس القطاع الصغير (٣) طول قوس القطاع الكبير and asks for one answer. The
  relation gives the arc of either sector (the book itself uses it for the major arc in l5 example 2),
  so the question is a `multi` with answers ٢ and ٣, explained.
* **Review Q11:** «أ س ، أ ء في جهتين مختلفتين من أ جـ» does not say on which side of أ جـ the point س
  lies. The reading that makes part (ب) true (س on the side away from ب) gives ق(∡ جـ أ ن) = ٦٠°;
  stated in the explanation.
* **Review Q9 and l9 Q4:** some givens (point جـ and the equal angles in review Q9; the line of centres
  and point س in l9 Q4) are not needed for the proofs; the review Q9 (ب) explanation says so.
* **l9 example 2:** the book's step «م ن ينصف ء جـ ، جـ هـ» is unjustified; added a «note» explaining
  that ء جـ and جـ هـ are diameters because ق(∡ ء ب جـ) = ٩٠°.

## Book questions answered with an assumption / verification

All numeric answers were computed in Python; angle answers checked with coordinates where the figure
decides the configuration (l8 Q9 = ٧٧°, l8 Q10 triangle = ٤٦° ، ٧٩° ، ٥٥°, review Q4 (ب) = ٥٠°,
review Q6 ص = ٤٠°). Review Q6 (ص) uses the exterior angle of the triangle at the chords' crossing, as a
grade-9 student would. l8 Q4 (fig. 5-75): the triangle with sides ٧ ، ١٠ ، ٩ has its angle at ب ≈ ٦٠٫٩°,
not exactly the printed ٦٠°; the requested ق(∡ هـ م و) = ١٢٠° uses the printed ٦٠°.

## Figures that could not be cropped cleanly

This book places figures tight against the text; rectangular crops sometimes keep a fragment:

* **Text fragments kept** (to avoid cutting labels or the drawing): 5-11 and 5-19 (a few letters at the
  top right), 5-27 (a «)»), 5-31 (a comma and period), 5-47 («هـ أ ) .»), 5-54 ب («ين :»), 5-71 (the end
  of the line «… ب ، جـ على التوالي .» above label ب), 5-73 (three short word ends «عند / فيها» to the
  right of the circle, the arrow and label أ share their rows), 5-74 («أ ء مماس لها» above label أ and
  «ب أ ء ) .» at the bottom right), 5-75 («كلٍّ من :» at the top right), 5-80 («( ٨٠» of the caption at
  the bottom right), 5-81 (the word end «ي» at the top right), 5-85 (one dot at the top right), 5-87 (a
  period at the top right).
* **Captions included** because the caption shares rows with labels or the drawing: 5-27, 5-29, 5-33,
  5-41, 5-42, 5-59, 5-60, 5-70, 5-71, 5-72, 5-76, 5-77, 5-81, 5-89, 5-95.
* **5-83 أ:** the top arrowhead of the common tangent is cut off (it shares rows with the word «في»),
  the line itself is complete.
* 5-41 and 5-42 (four small circles each) and 5-44, 5-52, 5-54, 5-59, 5-83 sub-figures are separate
  crops or one crop with their sub-captions, as the questions use them.

## Front matter (duty `front`)

`content/front.json`: description; credits from PDF 3–4 (authors, reviewers, committee); edition
«١٤٣٨هـ – ٢٠١٧م»; «تقديم» (PDF 5) as foreword; «المقدمة» (PDF 6) as preface. PDF 1 (cover), PDF 2,
the national anthem on PDF 4 and the contents (PDF 7–8) are not content blocks. PDF 144–146 (blank page
and the book-evaluation questionnaire) are excluded. **PDF 147 is the back cover**: a decorative copy of
the two cumulative-frequency curves (ogives) from the statistics unit with the printing-house seal; it is
not unit 5 content and is not included (the statistics unit has its own copy of that graph).

## Not done / open points

* Scenes are proposals only (SCENES.md); the five placeholders give "scene not written yet" warnings in
  partial validation, as expected.

## Verification

Verified by T3 (independent pass) against PDF 9–66 page by page, plus the front matter (PDF 1–8, 144–147).

* **Completeness and text:** every paragraph, theorem box, proof step, worked example, activity and
  exercise of lessons 5-1 … 5-9, «تمارين ومسائل عامة» and «اختبار الوحدة» was compared with the page
  images; nothing missing and no transcription or notation errors found. The book has no exercise [3]
  in lesson 5-7 (it goes [2] → [4]); kept as noted above.
* **Answers:** all 209 questions (142 book + 67 added) recomputed or re-proved, including the
  configuration-dependent ones (l6 fig. 5-52 جـ = ٦٥° / ١٣٠° and 5-52 ء = ٤٢° / ٨٤° checked against the
  drawn line segments; l8 Q9 = ٧٧° from fig. 5-76 (central ٧٠° between م ء and م ب); review Q6 ص = ٤٠°
  from fig. 5-93, where ء أ is a diameter through م; review Q4 ∡ س ص ع = ٥٠° with ع ص between ص م and
  ص س). All correct; no answer changed.
* **Figures:** all 109 crops rendered with their surroundings. Four crops cut a label and were widened:
  - 5-14 (l2, used by q06/q07): `crop:17:0.137,0.659,0.396,0.858` → `…,0.404,0.858` (label ب was cut).
  - 5-20 (l3 q02): `crop:22:0.113,0.408,0.336,0.545` → `…,0.336,0.549` (label جـ was cut).
  - 5-22 (l3 q05): `crop:23:0.182,0.104,0.386,0.296` → `…,0.395,0.296` (label أ was cut).
  - 5-27 (l4): `crop:25:0.124,0.526,0.393,0.767` → `…,0.393,0.7398` (removes the caption «شكل (٥ – ٢٧)»
    and a «(ف» text fragment; label ء stays whole).
* **Kept as they are** (no rectangle avoids them), in addition to the converter's list above:
  - 5-23 keeps the text line «أثبت أن |س ص| = |جـ ء| .» (it shares rows with circle ن).
  - 5-66 keeps the upper half of its caption (it shares rows with label و).
  - 5-22's bottom arrowhead and 5-44 ب's arrow tip (about 2 pt) are cut; 5-12's construction line end
    is cut to avoid the text «(ة». The drawings stay readable.
* **Front matter:** `content/front.json` matches PDF 3–6 (authors, reviewers, committee, «تقديم»,
  «المقدمة»); PDF 7–8 (contents) agree with the lesson titles; PDF 147 is the back cover, correctly left
  out. No change.
* **Validation:** `python3 tools/qbook.py validate books/mathematics-9-part2/src --source --partial`:
  0 errors and no warnings from unit 5 files.

### للمراجع المشاهد

* The five scenes (u5-line-circle, u5-chord-perpendicular, u5-inscribed-central, u5-tangent-radius,
  u5-two-circles) were read for numbers: the book values they quote (نق ١٠ والبعد ٦ → وتر ١٦ سم؛ ٨٠° →
  ٤٠°؛ مثال المماسين ٧٠° → ١١٠°؛ دائرتان ٣ و٢ سم: ١ سم و٥ سم) are correct. Nothing to fix. The lesson
  placeholders still carry the converter's captions; apply `SCENES-BUILT.json` as planned.

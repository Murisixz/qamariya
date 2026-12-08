# Unit 6 — extraction notes («الإخراج في الكائنات الحية», PDF pages 110–126, printed ١٠٩–١٢٥)

Converted by batch agent C (lessons u6l1–u6l4, unit.json, review.json, SCENES.md).

## Lessons

| Lesson | Title | PDF pages (printed) | Blocks | Figures | Book Qs | Added Qs | Scenes |
|---|---|---|---|---|---|---|---|
| u6l1 | الإخراج في الطلائعيات (الأميبا) | 111–112 (١١٠–١١١) | 10 | 1 | 8 | 7 | 1 |
| u6l2 | الإخراج في النبات | 113–115 (١١٢–١١٤) | 12 | 1 | 8 | 7 | 1 |
| u6l3 | الإخراج في الإنسان | 116–119 (١١٥–١١٨) | 18 | 3 | 12 | 8 | 1 |
| u6l4 | الإخراج عن طريق الجلد (+ خلاصة الوحدة) | 120–123 (١١٩–١٢٢) | 8 (+8 nested in the summary callout) | 1 | 15 | 7 | 1 |
| review.json | تقويم الوحدة | 124–126 (١٢٣–١٢٥) | — | — | 23 | — | — |
| unit.json | opener | 110 (١٠٩) | — | 1 (opener picture, `image`) | — | — | — |

Totals: 48 top-level lesson blocks, 6 lesson figures + 1 opener image = 7 image references,
**66 book questions** (43 in lessons + 23 in the review), **29 added questions**, 4 scene placeholders.

* No merges or splits; stub page ranges kept.
* «خلاصة الوحدة» (p.122–123) is printed after the last lesson's «اختبر نفسك»; it is placed at
  the end of u6l4 as a `callout` (variant `summary`, title «خلاصة الوحدة») with its 8 paragraphs.
* `unit.json`: `titleEn` "Excretion in Living Organisms"; the 6 opener questions («نتوقع منك بعد
  دراسة هذه الوحدة…») verbatim in `objectives`; `image` = manual crop of the opener picture (skin
  section and urinary system). No `intro` (the opener has no text besides the objectives).
* Each lesson's «نتوقع منك بعد الانتهاء من هذا الدرس…» list is in `objectives`.
* In-text questions that the lesson text answers (e.g. «ما المقصود بالانتشار الغشائي البسيط؟»,
  «ما الفرق بين عمليتي الإخراج والتبرز؟», «ماذا يوجد على سطح الطبقة الخارجية؟») are kept in the
  blocks as printed and also added as book questions with `source.ref` «سؤال في متن الدرس»
  (as in the Grade 12 model). Questions printed inside activity boxes stay in the activity.
* Ids: book questions `qNN` and added questions `gNN` share one running number per lesson.

## Added material (`origin: "added"`)

* An expected-observation callout «ماذا يُتوقَّع أن تلاحظ؟» after every activity (6 activities:
  u6l1 نشاط، u6l2 نشاط ١ و٢، u6l3 نشاط ١ و٢، u6l4 نشاط). For u6l2's two activities the book
  itself explains the result right after; the callouts there are kept short.
* u6l1: a «تنبيه» note: the sentence on p.111 can be read as if only salt-water amoebae excrete
  CO₂/ammonia by diffusion; the note says all amoebae do, and the contractile vacuole only removes
  excess water.
* u6l2, activity 1: the note says the lime-water result is clearest if the bell jar is kept in
  the dark (in light the plant uses CO₂ in photosynthesis). The book does not mention darkness.
* 4 `scene3d` placeholders (see SCENES.md).

## Errors / doubtful statements in the book and how they were handled

* **p.118 (printed ١١٧):** «وتوجد الكليتان في أسفل التجويف البطني» — kept; a «تصحيح علمي» callout
  says the kidneys lie in the upper posterior part of the abdominal cavity on both sides of the
  spine. The same callout clarifies the next sentence («يعمل [النيفرون] على امتصاص الماء والأملاح
  من الشعيرات الدموية»): blood is filtered in Bowman's capsule and water/salts are reabsorbed
  **into** the capillaries.
* **p.119:** «وللبول رائحة مميزة تسمى برائحة اليوريا» — kept; a «تنبيه» note says pure urea is
  almost odourless and the sharp smell is ammonia (النوشادر) from urea breakdown (the unit summary
  itself says «رائحة النوشادر أو اليوريا»).
* **p.118–119, نشاط (٢):** materials list «أنزيم اليوريا» but step 4 says «أضف بضعة بلورات من
  اليوريا»; the observation note reads this as the enzyme (urease) and says so.
* **p.118:** «وتتكون الكلية من القشرة، وتوجد بها النيفرونات…» — the sentence is incomplete in the
  book (the medulla and pelvis follow in later sentences); transcribed as printed.
* Obvious typos corrected silently: «شاه» → «شاة» (p.117), «إمتصاص» → «امتصاص», «المكونه» →
  «المكونة», «خطر» → «خطراً» (p.123), «المياة» → «المياه» (p.112, in question text).

## Questions answered with an assumption

* **u6l4-q07** (اختبر نفسك ٤ أ «الغدة العرقية تعمل على تنظيم سوائل الجسم»): marked **true**
  (sweat removes water and salts); the book stresses temperature regulation. Explanation says so.
* **u6-r03c** («يتم تخزين المواد الإفرازية في النبات الناتجة عن …… في …… و ……», printed without a
  letter; given ref «(جـ)»): answered from the lignin sentence (أكسدة الغذاء وإنتاج الطاقة؛
  الأوراق؛ السيقان), with alternatives accepted.
* **u6-r01d** («الفضلات الإخراجية في النبات أقل سمية…»): reasoning answer built from the lessons
  (the book gives no direct statement).
* **u6-r08** (طرق الإخراج في الإنسان): the book covers the urinary system and the skin; the model
  answer adds the lungs in parentheses as extra information.
* Review question 2 has parts أ، ب، جـ، هـ (no «د» in the book); ids u6-r02a–d, refs keep «(هـ)».
* «اختبر نفسك» of u6l3 has only «س٢ — جـ» (no أ/ب); ref kept as printed.

## Figures

All figures are manual crops, rendered and checked at 110–200 dpi: amoeba (p.111), tree with
gas/water arrows (p.113, auto box `fig:p113-2` was correct), urinary system (p.116), kidney section
and nephron (p.117, two separate crops), skin section (p.120, crop widened to keep the right-hand
labels البشرة/الأدمة/الغدة العرقية), opener picture (p.110). The tree figure includes its thin blue
frame. The faint diagonal watermark of the scanned book is visible on some crops (unavoidable).

## Illegible / uncertain

Nothing illegible. Fig. 1 on p.113 has circled numbers ①–⑥ that the text never explains; the
alt text mentions them only as numbered positions.

## Verification

Independent check by verifier T3 (2026-12-08).

**What was checked.** Every page of the unit (PDF 110–126) was read next to `unit.json`, `l1`–`l4`
and `review.json`: unit and lesson objectives (verbatim), every paragraph, list, activity (materials
and steps), note, the «خلاصة الوحدة» box and every printed question and choice. All 7 image
references were rendered and looked at (opener, amoeba, tree, urinary system, kidney section,
nephron, skin section; the skin crop was re-checked at 200 dpi: the labels البشرة/الأدمة are
inside it). All 97 questions (68 book + 29 added, after the additions below) were re-answered:
`mcq` keys, `truefalse` values and corrections, `fill` accept lists, the one `numeric`
(1.5 L × 0.95 = 1.425 L), `match` and `order` keys, model answers and explanations. The added
callouts («ماذا يُتوقَّع أن تلاحظ؟» ×6, «تنبيه» ×2, «تصحيح علمي» ×1) were checked for correctness.
Validation: `qbook.py validate … --source --partial` → 0 errors, 0 warnings.

**Corrections.**
* Missing content (p.116, p.118, u6l3): two printed in-text questions were not converted while
  their neighbours were: «ما وظيفة الكلية؟» (p.116) → added as `u6l3-q21`; «ما الرائحة التي
  تتميز بها رائحة البول؟» (p.118) → added as `u6l3-q22` (answer follows the book, «رائحة
  اليوريا»، and explains that the sharp smell is ammonia, consistent with the lesson's «تنبيه»).
* Answers (p.124, `u6-r01c`): the explanation said the kidney is made of «آلاف» nephrons; the
  book says about one million → corrected.

**Checked and left as is.** The converter's readings of the ambiguous review items
(`u6-r03c` unlabelled «أكمل» item read as the lignin sentence; `u6-r04a` «تعادل الضغط الاسموزي»;
`u6l4-q07` true) are the most sensible readings. Text transcription, figures and notation
(`CO_{2}` only) had no errors.

**Still uncertain.** `u6-r03c`: the book gives no direct sentence for «المواد الإفرازية … الناتجة
عن …… في …… و ……»; the lignin reading is an interpretation (as the converter noted).

«للمراجع المشاهد»: nothing to report; the four scene placeholders are in the right places and
the proposals agree with the book.

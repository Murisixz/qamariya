# Unit 13 — extraction notes (الطاقة الشمسية واستغلالها, PDF pages 96–108, printed ٩٤–١٠٦)

One agent (convert batch B) converted the whole unit: three lessons, unit.json, review.json.

## Files and lessons

| Lesson | Title | PDF pages (printed) | Top-level blocks (incl. nested) | Images | Book Qs | Added Qs |
|---|---|---|---|---|---|---|
| u13l1 | الطاقة الشمسية (الإشعاع الشمسي) | 97–100 (٩٥–٩٨) | 16 (19) | 5 (شكل ١–٤ + «ألوان الطيف») | 14 | 9 |
| u13l2 | التحويل الحراري للطاقة الشمسية | 101–104 (٩٩–١٠٢) | 17 (27) | 4 (شكل ١–٤) | 10 | 8 |
| u13l3 | تحويل الطاقة الشمسية إلى طاقة كهربائية | 105–107 (١٠٣–١٠٥) | 10 (14) | 2 (شكل ١–٢) | 6 | 8 |
| review.json | تقويم الوحدة | 108 (١٠٦) | — | — | 17 | — |
| unit.json | opener | 96 (٩٤) | 2 | 1 (opening photo) | — | — |

Totals: 43 top-level lesson blocks + 2 unit blocks; 11 book figures + the unit opening photo = 12
image references; 1 table (جدول ١); 7 activity blocks (نشاط ١–٣ in each lesson; نشاط (٣) of
lessons 1 and 2 is split in two blocks, see below); 1 definition; 4 `scene3d` placeholders;
**47 book questions** (30 in lessons + 17 in the review); **25 added questions** (9 + 8 + 8).

* Lesson page ranges and ids are unchanged from the stubs; no merges or splits.
* `unit.json`: `titleEn` «Solar Energy and Its Uses»; the four printed unit questions
  («نتوقع منك بعد دراسة هذه الوحدة أن تكون قادراً على الإجابة عن الأسئلة الآتية») verbatim as
  `objectives`; `image` and a unit image block = manual crop of the opener photo (no caption in the
  book); the two Qur'anic verses of the opener (النبأ ١٣، الشمس ١) as a paragraph block.
* Validation: `python3 tools/qbook.py validate books/science-9-part2/src --source --partial` →
  0 errors; the only warnings from u13 files are the 4 expected «scene not written yet» placeholders.

## Transcription decisions

* This unit is built almost entirely from activities made of questions («انظر إلى الشكل … وأجب عن
  الأسئلة الآتية»). Each activity is an `activity` block whose `steps` are the lead sentence and the
  questions, followed by its figure and an added `callout` «ماذا يُتوقَّع أن تلاحظ؟» that answers every
  question of the activity (7 such callouts).
* نشاط (٣) of lesson 1 continues after figure 3 with «انظر إلى الشكل (٤)…» without a new heading, and
  نشاط (٣) of lesson 2 likewise continues with figure 4. To keep each figure next to its questions,
  each is written as two activity blocks: «نشاط (٣)» and «تابع نشاط (٣)» (the second title is mine).
  In lesson 1 the two last items of the activity («مِمَّ يتكون الضوء المرئي؟» and the experiment with
  the prism / blue and red glass and a thermometer) come after figure 4 in the book; they are the last
  steps of «تابع نشاط (٣)», placed before the two images.
* The guiding questions printed in the running text outside activities (lesson intros: 4 in u13l1,
  3 in u13l2, 2 in u13l3) are kept verbatim as paragraph/list blocks **and** converted to `open` book
  questions with `source.ref` «سؤال في متن الدرس» (as in the Grade 12 packages).
* نشاط (٢) of lesson 2 numbers its steps «١» and «٣» (there is no step ٢ in the book). The steps are
  written without numbers (the app numbers them). The book does not say that the jar should stand in
  the sun; the expected-observation note says so.
* جدول (١) is an empty table for the student to fill in; it is reproduced with empty cells.
* The framed summary box on p.104 → `callout` `summary`; the framed information box on p.106 → `callout`
  `important`; the framed definition on p.99 → `definition` «الطاقة الشمسية».
* The questions of «تقويم الوحدة» are printed 1–14, then **16**, then **15**. They are kept in the
  printed order with their printed numbers (ids u13-r14, u13-r16, u13-r15). Question 11 has two parts
  (the two cells) → u13-r11a and u13-r11b.
* Lesson tags (`lesson`) are set on every review question except r05 (advantages and disadvantages
  of solar energy, which concerns the whole unit).

## Errors and typos in the book

* p.99, definition of solar energy: «اندماج أنوية **ذات** الهيدروجين» is a typo for «أنوية **ذرات**
  الهيدروجين»; corrected silently in the text.
* p.99, the definition says the energy «تتولد على ظهر الشمس». Nuclear fusion takes place in the Sun's
  core, not on its surface. The printed text is kept; an added callout «تصحيح علمي» states the correct
  fact, and r02's model answer says so too.
* p.103: «مَّم يبنى هذا البيت؟» is a typo for «مِمَّ»; corrected.
* p.98 (نشاط ٢) asks for the percentage of solar radiation reaching the ground and compares reflected +
  absorbed with transmitted, and the self-test on p.100 (item د) says 47 % is reflected, but the book
  never gives any percentages. The answers use the usual approximate budget: ≈47 % absorbed by the
  surface, ≈30 % reflected, the rest absorbed by the atmosphere. Item د is therefore answered **false**
  (47 % is what reaches the surface; reflection also happens in the atmosphere, not «before reaching»
  it). This is an assumption; see u13l1-q08.
* Figure 4 (p.99) places the visible band near 10⁻⁶ m and draws the infrared band over 10⁰–10⁻⁵ m;
  the expected-observation note gives the usual values (visible 4–7 × 10⁻⁷ m, infrared up to ≈1 mm).

## Book questions answered with an assumption

* u13l1-q14 (matching): description (٢) «عبارة عن انتقال الطاقة الإشعاعية على شكل موجات
  كهرومغناطيسية» fits «الإشعاع» better than «الطيف»; it is matched to «الطيف» by elimination (the only
  term left), and the explanation says so.
* u13l2-q04 «البيت الزجاجي يستخدم لتدفئة الحقول» → false (it warms the plants grown inside it, not open
  fields).
* u13l2-q05 «نباتات الزينة في البيت الزجاجي تحصل على طاقتها من التحول الحراري» → true (the warmth comes
  from the thermal conversion; the explanation adds that photosynthesis uses the light itself).
* u13l2-q07 «البيت الشمسي يستخدم الحرارة في تدفئة الماء» → true for the collector type (figure 4); the
  explanation notes that the brick-wall type heats no water.
* u13l2-q08 heat transfer in the house without a collector «بالإشعاع الحراري» → true (figure 3 labels
  the arrows from the wall «طاقة اشعاعية»).
* u13l2-q10 blank «يتم ____ في البيوت الشمسية في خزان الماء» → «تخزين الحرارة» (several spellings accepted).
* u13l2 activity 3: the book speaks of «المضخة رقم (١)» and «رقم (٢)» but figure 4 does not number
  them; the note takes pump 1 as the collector–tank pump and pump 2 as the tank–heating-coil pump.
* u13-r12 (effect of intensity and frequency on the photoelectric effect) goes slightly beyond the text:
  the book only says that certain light (blue, violet) frees electrons. The model answer explains the
  threshold frequency and that intensity changes the number of electrons (the current).
* Research and design questions (r14, r15, r16) have model answers listing the expected content.

## Figures

All crops rendered at 110 dpi and checked. Auto boxes used: `fig:p097-3` (Earth), `fig:p099-2`
(«ألوان الطيف»), `fig:p103-3`, `fig:p103-4`, `fig:p105-3`. Manual crops (auto boxes included captions
or text, or merged the heading panel): opener p.96, the Sun p.98, figure 3 p.98, figure 4 p.99 (caption
excluded), figure 1 p.101, figure 2 p.102 (a text line excluded), figure 2 p.106. No figure was
difficult to crop. The «ألوان الطيف» picture on p.99 has no number; its caption is its own printed
label.

## Not done / limitations

* No illegible text in this unit.
* Activity questions are answered only in the added notes (as the brief asks), not as quiz questions.

## Verification

Independent check by verify batch T2 (2026-12-08, about 8:42 AM).

**What was checked.** Every page image PDF 96–108 against `unit.json`, `l1.json`–`l3.json` and
`review.json`: unit and lesson objectives (verbatim), every paragraph, activity step, table, framed box
and definition, in book order; all 12 image references rendered (opener, شكل ١–٤ of lesson 1 and the
«ألوان الطيف» picture, شكل ١–٤ of lesson 2, شكل ١–٢ of lesson 3): each shows the whole figure with its
labels and no caption or body text. All 47 book questions (14 + 10 + 6 in the lessons, 17 in the review)
are present with `source.kind: "book"`, a PDF `page` and a `source.ref` starting with «اختبر نفسك» /
«تقويم الوحدة» (or «سؤال في متن الدرس» for the guiding questions of the lesson intros); the review keeps the
book's printed order ١–١٤، ١٦، ١٥. Every truefalse value and correction, fill accept list, match and
order key, the two numeric answers (١٫٥ × ١٠¹¹ ÷ ٣ × ١٠⁸ = ٥٠٠ ث; ١٢ ÷ ٠٫٥ = ٢٤ خلية) and every model
answer and expected-observation callout was re-read against the book and physics; the 25 added
questions each have exactly one defensible answer.

**Corrections.**
* review.json, u13-r16 (p.108): the model answer listed «ثلاثة ترمومترات» in the materials but then used
  a fourth thermometer in the shade for comparison; materials changed to «أربعة ترمومترات».

No transcription, notation, figure or answer-key errors were found in this unit.

**Still uncertain (unchanged).**
* The book gives no percentages for the solar-radiation budget (activity 2 p.98, اختبر نفسك ١(د) p.100);
  the answers use ≈٤٧٪ reaching the surface and ≈٣٠٪ reflected (older Arabic texts give ٤٧٪ / ٣٤٪ / ١٩٪).
  Item ١(د) stays **false** under either budget.
* اختبر نفسك ١(جـ)، ١(د) of lesson 2 (glass converts energy → false; the solar house heats water → true)
  follow the most sensible reading; the explanations state the reasoning.

Validation: `python3 tools/qbook.py validate books/science-9-part2/src --source --partial` → 0 errors;
the only u13 warnings are the 4 expected «scene not written yet» placeholders.

# Unit 15 — extraction notes (رعاية الأمومة والطفولة, PDF pages 128–137, printed ١٢٦–١٣٥)

One agent (convert batch B) converted the whole unit: three lessons, unit.json, review.json.
This is a sensitive unit (maternity, breastfeeding, family planning): the book is transcribed
faithfully; everything added (notes, questions, scene proposals) uses only facts the book states.

## Files and lessons

| Lesson | Title | PDF pages (printed) | Top-level blocks (incl. nested) | Images | Book Qs | Added Qs |
|---|---|---|---|---|---|---|
| u15l1 | العناية بالأم الحامل والجنين | 129–131 (١٢٧–١٢٩) | 14 (20) | 2 (شكل ١–٢) | 9 | 8 |
| u15l2 | الرضاعة الطبيعية | 132–134 (١٣٠–١٣٢) | 10 (16) | 1 (شكل ١) | 9 | 8 |
| u15l3 | تنظيم الأسرة | 135–136 (١٣٣–١٣٤) | 8 (11) | 0 | 4 | 7 |
| review.json | تقويم الوحدة | 136–137 (١٣٤–١٣٥) | — | — | 11 | — |
| unit.json | opener | 128 (١٢٦) | 2 | 1 (opening photo) | — | — |

Totals: 32 top-level lesson blocks + 2 unit blocks; 3 book figures + the unit opening photo = 4 image
references; 4 tables of the book (جدول ١ and ٢ of lesson 1, جدول ١ of lesson 2; the review table is
the model answer of r04) plus 2 tables inside added notes; 7 activity blocks; 1 definition (العزل);
3 `scene3d` placeholders; **33 book questions** (22 in lessons + 11 in the review); **23 added
questions** (8 + 8 + 7).

* **Page range changed:** u15l3 stub said 135–135 → now **135–136**: نشاط (٢) (the hadith), the box
  defining العزل and the lesson's «اختبر نفسك» are on p.136, above «تقويم الوحدة». No merges or splits.
* `unit.json`: `titleEn` «Maternal and Child Care»; the 4 unit questions of the opener verbatim as
  `objectives`; `image` and a unit image block = crop of the opener photo (the building of a «مركز رعاية
  الأمومة والطفولة»; no caption in the book); the verse لقمان ١٤ as a paragraph block.
* Validation: `python3 tools/qbook.py validate books/science-9-part2/src --source --partial` → 0 errors;
  the only warnings from u15 files are the 3 expected «scene not written yet» placeholders.

## Transcription decisions

* The lesson intros end with a guiding question and «للإجابة عن هذا السؤال قم بتنفيذ النشاط الآتي:»;
  these are kept as paragraphs, and the guiding questions of lessons 1 and 2 (outside any activity) are
  also book questions with `source.ref` «سؤال في متن الدرس». In lesson 3 the guiding question «ماذا يعني
  تنظيم الأسرة؟» is the same as «اختبر نفسك — السؤال ١», so it was not duplicated.
* The framed boxes of the book (pp.130, 131, 133, 134, 135) → `callout` `important`; the framed box
  «العزل عبارة عن …» (p.136) → `definition`.
* Activities: all seven activities are kept as `activity` blocks; the empty tables to fill in
  (جدول ١ and ٢ of lesson 1, جدول ١ of lesson 2) are reproduced with their printed first entries and
  «…» for the dotted cells. Added «ماذا يُتوقَّع أن تلاحظ؟» notes follow نشاط (١) and (٣) of lesson 1,
  نشاط (١) and (٢) of lesson 2 and نشاط (١) and (٢) of lesson 3; they fill the tables / answer the
  activity questions only with the book's own statements (and the arithmetic 24 + 9 = 33 months).
  نشاط (٢) of lesson 1 (a visit to a health centre) has no note because the box right after it gives
  the answer.
* The verse of lesson 3 and the hadith of نشاط (٢) are inside the activity steps where the book puts them;
  the hadith is bold as printed.
* «تقويم الوحدة» numbers its questions ١، ٢، ٤، ٥، ٦ (there is **no question ٣**). The printed numbers are
  kept (ids u15-r01a…g, r02, r04, r05, r06). The table of question ٤ (البيان: الكلفة، الوقت والجهد،
  النظافة، صحة الطفل) is described in the stem and given filled in as the model answer.

## Errors and typos in the book

* p.135: the verse «وَالْوَالِدَاتُ يُرْضِعْنَ أَوْلَادَهُنَّ حَوْلَيْنِ كَامِلَيْنِ…» is referenced «البقرة: ١٣٣»; the
  correct reference is **البقرة: ٢٣٣**. Written as ٢٣٣.
* p.135: «واسأل الطبيب عن تنظيم الأسرة **لوسائل** التنظيم المتوفرة» → corrected to «**ووسائل** التنظيم».
* p.136, «اختبر نفسك» Q2: «الرضاعة الطبيعية **تساعده** على المباعدة بين المواليد» (should be «تساعد»);
  kept as printed in the stem (the meaning is clear).

## Book questions answered with an assumption

* u15-r01g «تستطيع الأم الاعتناء بأطفالها إذا كثر عددهم» → **false**, following the lesson's reasoning that
  spacing births lets the mother give each child its due care.
* u15l2-q05 «الرضاعة الصناعية قد تعرض الطفل للمرض أو الموت» → true (the book says the bottle-fed child is
  less healthy and more exposed to disease, and gets diarrhoea from dirty bottles).

## Figures

All crops rendered at 110 dpi and checked; all are manual crops (the auto boxes merged headings or
text): opener photo p.128, figure 1 p.129 (four food panels), figure 2 p.130 (drawing of a pregnant
woman), figure 1 p.132 (a mother eating a varied meal). No problems.

## Not done / limitations

* No illegible text.
* The Qur'anic verses are typed in standard Uthmani spelling with full vowels (the book prints them as
  images of the Mushaf script).

## Verification

Independent check by verify batch T2 (2026-12-08, about 8:47 AM).

**What was checked.** Every page image PDF 128–137 against `unit.json`, `l1.json`–`l3.json` and
`review.json`: unit and lesson objectives (verbatim), the verse of the opener, every paragraph,
activity step, framed box, table (جدول ١ و٢ of lesson 1، جدول ١ of lesson 2) and the definition of العزل,
in book order; the 4 image references rendered (opener, شكل ١ and ٢ of lesson 1, شكل ١ of lesson 2): each
is the whole picture without caption or text. All 33 book questions (9 + 9 + 4 in the lessons, 11 in the
review) are present with `source.kind: "book"`, a PDF `page` and a `source.ref` starting with «اختبر نفسك»
/ «تقويم الوحدة» (or «سؤال في متن الدرس» for the two guiding questions); the review keeps the printed
numbering ١، ٢، ٤، ٥، ٦ (the book has no question ٣). Every truefalse value and correction, the fill
accept lists, the two numeric answers (٢٤ + ٩ = ٣٣ شهراً; ٦ أشهر) and every model answer and added note
was re-read against the book; the 23 added questions each have one defensible answer and use only
the book's statements.

**Sensitive content.** The maternity, breastfeeding and family-planning text, the verses and the hadith
are transcribed faithfully; the added notes and questions are factual, respectful and add no detail
beyond the book.

**Corrections.** None were needed: no transcription, notation, figure, answer-key or added-content
error was found. The converter's two silent fixes (البقرة: ١٣٣ → ٢٣٣; «لوسائل» → «ووسائل») are correct.

**Still uncertain (unchanged).** u15-r01g («تستطيع الأم الاعتناء بأطفالها إذا كثر عددهم» → false) follows the
lesson's reasoning about spacing births.

Validation: `python3 tools/qbook.py validate books/science-9-part2/src --source --partial` → 0 errors;
the only u15 warnings are the 3 expected «scene not written yet» placeholders.

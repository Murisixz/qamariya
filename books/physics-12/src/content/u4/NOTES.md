# Unit 4 «الأجهزة الإلكترونية» (Electronic Devices): extraction notes

Source: `physical_12th.pdf`, PDF pages 87–115 (printed ٨٥–١١٣). Unit colour #7A4FA0.

## Lessons created

| id | title | PDF pages | notes |
|---|---|---|---|
| u4l1 | التوصيل الكهربائي في الغازات | 88–91 | Starts with the unit lead-in text and نشاط (١) on p.88 (the ToC places the heading on p.89; p.88 leads into it). Ends with the first paragraph of p.91. |
| u4l2 | أنبوبة أشعة الكاثود | 91–92 | |
| u4l3 | كاشف الذبذبات (الأسيلوسكوب) | 92–93 | |
| u4l4 | الرادار | 94–97 | Ends with the first paragraph of p.97. |
| u4l5 | إرسال الموجات اللاسلكية (الإرسال الإذاعي) | 97–98 | **Merged** two ToC entries that both start on p.97: the section heading «إرسال واستقبال الموجات اللاسلكية (الموجات الراديوية)» (only a heading) and «أولاً: إرسال الموجات اللاسلكية (الإرسال الإذاعي)». |
| u4l6 | استقبال الموجات اللاسلكية (الاستقبال الإذاعي) | 98–101 | Includes «مكبر الصوت الديناميكي في الراديو» and the «ملاحظات» box (p.101), neither of which has its own ToC entry. |
| u4l7 | التلفاز (التليفزيون) | 101–103 | Iconoscope (figure ١١) and the definition of TV transmission. |
| u4l8 | عملية إرسال الصور تلفازياً | 103–106 | Also contains TV scanning and the whole «الاستقبال التلفازي» section (pp.105–106), which has no ToC entry. |
| u4l9 | التلفاز الملون | 107–108 | |
| review | تقويم الوحدة | 109–115 | `review.json` |

`unit.json` holds the title, the 8 objectives (verbatim, p.87), `intro` (the first paragraph of
p.88), and `image` = the opening photo (`crop:87:0.19,0.183,0.812,0.462`). The same intro paragraph is
**also** the first block of u4l1, so the lesson is complete on its own. This is a deliberate
duplicate.

## Counts

* Blocks: 138, counting the blocks inside the example solution and the notes callout. There are 6
  `scene3d` placeholders (`origin: added`). No other added blocks.
* Figures: 16 `image` blocks (book figures ١–١٦) plus the unit opening photo.
* Book questions: 21 in-lesson and 101 in the unit review, 122 in total.
  * In-lesson (`uNlK-qNN`): the questions printed in the lesson text, converted to `open`
    questions with model answers taken from the text. They are the نشاط (١) questions, the
    magenta guiding questions on the CRT, and the «ماذا يقصد … ؟ ممَّ يتركب … ؟ كيف تتم … ؟»
    questions for radio/TV transmission and reception, the loudspeaker and scanning. There are
    none in u4l3, u4l4 and u4l9.
  * Review: س١ fill ×20, س٢ true/false ×18, س٣ MCQ ×16, س٤ define ×11 (the book's «الانبعاث
    الإلكتروني الثانوي والحراري» is split into two), س٥ «علل» ×17, س٦ «اذكر وظيفة» ×10, س٧
    «صف مستعيناً بالرسم» ×6, and س٨, س٩, س١٠.
* Generated questions: 72 (7–9 per lesson). There are 12 numeric questions, all computed in Python
  with the unit's constants (c = ٣×١٠^٨ م/ث, ٦٥٠ lines, ١/٢٥ s). The other types are mcq,
  truefalse, fill, match, order and open.
* The book prints no answers. Every answer and explanation was written by the producer.

## Faithfulness / transcription decisions

* All text is transcribed from the page images. The OCR was used only as a typing aid, because it
  was very poor on pp.91, 95, 99, 102–107 (multi-column layout around figures).
* The subscripted plate labels س١، س٢، ص١، ص٢ are written as inline QMath (`$س_{١}$` …).
* Word equations are written with `\text{…}` in `equation` blocks:
  * «بعد الهدف = سرعة الموجات × نصف زمن ذهاب وإياب الموجات» (p.96)
  * the 4 solution lines of the radar example (p.96)
  * «التيار المعدل = التيار المعبر عن الصورة + التيار الحامل» (p.104). The book prints this one
    in parentheses inside the paragraph. It was moved to a display equation and the paragraph was
    split around it.
* The bold line «أي إن: تيار معبر عن الصوت + تيار حامل = تيار معدل.» (p.98) is kept as a bold
  paragraph.
* Decimal numbers use the Arabic decimal separator «٫» (U+066B), e.g. ١٫٣ × ١٠^{-٤}, matching the
  printed glyph. Other units in this book use «,» or «٫», so a later harmonisation pass may want
  to normalise this.
* The book's «Tunning» (sic, for *Tuning*) and other English terms are kept exactly as printed.
  The book's «فتغير من سعتها» etc. is kept verbatim.
* The two typos fixed in the review are «المرآيا» → «المرايا» (س١) and «الفلوريسة» →
  «الفلوريسية» (س٣-٤).
* The guiding questions on p.91, printed in magenta, are a `callout` of variant `think`.
* The "visit a station/workshop" instructions (pp.97, 98–99, 100, 105) are `activity` blocks
  without a title, because the book prints none. Only نشاط (١) on p.88 has a title.
* The «تحذير» line on p.105 (missed by the OCR) is a `warning` callout.
* The «ملاحظات» box on p.101 is a `note` callout containing a list.
* The numbered iconoscope parts list (p.102–103) is one `number` list with `page: 102`, although
  items ٣–٤ run onto p.103.

## Figures

| Figure | src | note |
|---|---|---|
| unit photo | `crop:87:0.19,0.183,0.812,0.462` | |
| ١ | `fig:p088-2` | |
| ٢ | `fig:p089-2` | |
| ٣ | `fig:p091-1` | two CRT drawings in one box |
| ٤ | `crop:92:0.11,0.335,0.54,0.545` | the auto box cut the left AC-source symbol |
| ٥ | `crop:93:0.115,0.085,0.53,0.255` | |
| ٦ | `crop:95:0.115,0.065,0.555,0.375` | |
| ٧ | `crop:95:0.11,0.65,0.515,0.79` | |
| ٨ | `crop:98:0.115,0.25,0.605,0.465` | |
| ٩ | `crop:99:0.148,0.636,0.855,0.862` | |
| ١٠ | `crop:100:0.115,0.64,0.71,0.865` | the auto box cut the right half, fig ١٠-أ |
| ١١ | `crop:102:0.118,0.598,0.628,0.872` | |
| ١٢ | `fig:p103-1` | the caption «شكل (١٢)» is printed *inside* the figure frame, so it is part of the crop |
| ١٣ | `fig:p104-1` | |
| ١٤ | `crop:105:0.11,0.665,0.595,0.842` | |
| ١٥ | `fig:p107-1` | |
| ١٦ | `fig:p108-1` | |

All crops were checked visually at 300 dpi (crop box) and none cuts a label. The book's captions
are mostly just «شكل (n)», so each `image` also has an `alt` text that I wrote, describing the
labels.

The auto boxes p088-1, p089-1, p097-1, p101-1, p101-2, p115-1 and p115-2 are headings, boxes and
page ornaments, not figures, and are not used.

## Book errors / doubtful points (kept as printed unless stated)

1. **p.89: «في عام (١٨٠٨م) اكتشف العالم الألماني بلوكر»**. Plücker's cathode-ray observations
   date from 1858, so «١٨٠٨» is probably a misprint. It is kept as printed.
2. **p.89: «١٫٣×١٠^{-٤} ضغط جوي أي ١٫٣×١٠^{-٤} بار أي حوالي ٠٫١ ملم زئبق»**. 1 atm ≈ 1.013 bar,
   so the "atm = bar" equivalence is approximate. The value 0.1 mmHg is correct (0.0988).
3. **pp.104 and 106: 650 lines per picture.** Real 25-frame systems use 625 lines. The book's 650
   is kept, and all generated numerics use 650.
4. **Review س١, the last two «ضوء التلفاز الملون» items** are near-duplicates in the book. Both
   were converted (u4-r01r, u4-r01s).
5. **Review س٢ (٧): «بعد الهدف = نصف السرعة × الزمن»**. This is mathematically identical to the
   book's «السرعة × نصف الزمن», so it is answered **true (✓)**. The explanation adds that the
   book may have intended ✗. A teacher may want to check this item.
6. **Review س٣ (٣): «تتكون المجموعة الحارفة … من ملفات عددها»**. The text says «زوجين من
   الملفات», so the answer is «أربعة».
7. **Review س٣ (١): option «بيزوترونات»** (positrons) is kept as printed.
8. **Review س٥ (١٧): «تحوي أنبوبة أشعة الكاثود في التلفاز ثلاثة مدافع»**. This is interpreted as
   the *colour* TV, which the model answer says.
9. **Review fill items with interchangeable answers.** In س١-١ (الأشعة المهبطية / الإلكترونات)
   and the three colour blanks in س١-١٨/١٩, every blank accepts every valid answer, so any order
   is graded correct. The drawback is that a student repeating one answer would also be accepted.
10. **Review س١-٨ (ارتفاع / اتجاه)**: both blanks accept both words, for the same reason.

## Questions answered with assumptions

* **The open questions in س٧, س٩, س١٠ ("describe with a drawing").** The model answers describe
  the structure and stages in words and point to the relevant figure numbers. The app cannot grade
  a drawing.
* **Generated numeric questions** use relations the students already know: wavelength = speed ÷
  frequency, time = distance ÷ speed, and 1 atm = 760 mmHg. They are stated in the stems.
* **u4l3-g02.** "Two complete cycles on the screen" means the unknown frequency is twice the sweep
  frequency. This is consistent with the book's «تساوي أو تضاعف».
* **u4l9-g03** (match: mirrors, filter, lens). The roles of the half-silvered mirror and the lens
  come from figure ١٥'s labels plus standard optics. The text itself only says «أنواع خاصة من
  المرايا والمرشحات».

## Scenes

SCENES.md proposes 6 scenes, and each has a placeholder block:

* `u4-crt` (l2, p.92)
* `u4-oscilloscope` (l3, p.93)
* `u4-radar` (l4, p.96)
* `u4-am-modulation` (l5, p.98)
* `u4-loudspeaker` (l6, p.101)
* `u4-tv-scan` (l8, p.104)

A shadow-mask scene for l9 is listed as an optional extra and has no placeholder.

## Validation

`python3 tools/qbook.py validate src --source --partial` reports 0 errors (whole book at the final
run). The only u4 warnings are the 6 "scene not written yet" warnings.

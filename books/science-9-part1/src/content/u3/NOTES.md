# الوحدة الثالثة «دور التفاعلات الكيميائية للحموض والقواعد في حياتنا» — extraction notes

Book: science-9-part1 (PDF index = printed + 1). Unit PDF 49–69.

## Lessons
| id | title | PDF pages | notes |
|---|---|---|---|
| u3l1 | تفاعل الحموض والقواعد | 50–55 | activities (١)–(٢), law box (حمض + قاعدة ← ملح + ماء), «اختبر نفسك» p55 |
| u3l2 | أثر الحموض في أملاح الفلزات | 56–61 | sub-heading «طريقة أخرى للتعادل»; activities (١)–(٣); «اختبر نفسك» p61 (its Q1 is a «نشاط تقويمي») |
| u3l3 | المطر الحمضي | 62–67 | activity (١); acid-rain text and equations; hard/soft water; «اختبر نفسك» p67 |
| review | تقويم الوحدة | 68–69 | 4 questions (`u3-r01…r04`) |

No merges or splits. Unit opener (PDF 49): Qur'anic verse (الرعد: ٤) in `unit.json` `intro`, the 3 unit questions in `objectives`, orchard photo as `image`.

## Counts
* u3l1: 19 blocks, 3 figures, 7 book questions (3 in-text + 4 «اختبر نفسك»), 8 added.
* u3l2: 18 blocks, 4 figures, 8 book questions (4 in-text + 4 «اختبر نفسك»), 8 added.
* u3l3: 35 blocks, 3 figures, 10 book questions (4 in-text + 6 «اختبر نفسك»), 7 added.
* review: 4 book questions.
* Unit total: 72 blocks, 10 figures in blocks (+ 3 figures used as question images: p055 ant, p061 shower, p068 apparatus; + opener), 29 book questions, 23 added questions, 4 scene placeholders.

## Added content (origin: added)
* «ماذا يُتوقَّع أن تلاحظ؟» after every activity (u3l1 ١–٢, u3l2 ١–٣, u3l3 ١).
* «think» notes: balanced equations for the two printed examples of neutralisation (p54); the completed and balanced LIMEY equation (p59); the names of H₂SO₃/H₂SO₄ (p65); the chemistry of hard water (bicarbonate formation and decomposition) and soft water (p66).

## Book questions answered with an assumption
* **u3l1-q05 (p55 Q2):** «شجرة الحُميِّضة» — from the question («بماذا ستشعر؟») we assumed a stinging plant (nettle-like) whose hairs inject an acid; answered as burning/itching caused by an acidic substance. Flagged in the explanation.
* **u3l1-q06 (p55 Q3, ant sting):** all three options (أوراق العثرب، عصير الليمون، التمر الهندي) are sour plant materials; the book evidently intends «أوراق العثرب» (a dock-type plant used traditionally against stings; review Q2 repeats the idea). Answered «العثرب» because lemon and tamarind are clearly acidic, with an explanatory note that a weak base such as baking-soda solution is the scientifically better choice. Same assumption in **u3-r02**.
* **u3l2-q03:** «أيهما أفضل… حليب الماغنسيا أم الأقراص الفوارة؟» — answered «حليب الماغنسيا» (no CO₂, no bloating), noting that a reasoned answer either way is acceptable.
* **u3-r01 (نشاط تقويمي):** results depend on the leaves the student uses; the model answer gives the method of deciding from litmus colours rather than invented results.

## Errors / notes on the book
* p66: «قيمة pH له حوالي (٦)» for rain water with dissolved CO₂ — the usual textbook value is ≈ 5.6; «حوالي ٦» is an acceptable approximation, kept, and the scene proposal mentions 5.6.
* p65: the book defines acid rain only as rain containing sulfuric acid (nitric acid from nitrogen oxides is not mentioned). Kept as printed; not flagged as an error.
* p52 / p57 / p59 / p54: the book's equations are deliberately left incomplete (with dots) for students; kept as printed, and the completed balanced equations are given only in added notes and answers.
* Spelling as printed: «الماغنيسيوم» and «الماغنسيوم», «سحاحه», «إجرِ» etc.

## Figures
All crops rendered and checked. Auto boxes used: p050-2, p051-1 (the caption «شكل (٢)» sits inside the drawing), p053-1, p055-2 (question image), p056-2, p057-1, p060-1, p061-2 (question image), p062-2, p066-1. Manual crops: شكل (٣) p58 (to include the three labels above the beakers), شكل (٢) p63 (to include the left label «السائل المتكثف»), review figure p68, opener p49.

## Notation
* pH written as «pH» (the book prints «Pᴴ»).
* Word equations in Arabic are RTL `equation` blocks using `\text{}`; symbol equations have `dir: ltr`; `⇌` written as `\rightleftharpoons` as printed for CO₂ + H₂O.

## Verification

Independent check by verify batch T2 (2026-12-08, about 8:50 AM).

**What was checked.** Every page image PDF 49–69 against `unit.json`, `l1.json`–`l3.json` and
`review.json`: the unit and lesson objectives (verbatim), every paragraph, activity (materials and
steps), table, framed box, definition and figure, in book order; every word and symbol equation
compared with the page (formulas, subscripts, coefficients, ⇌ and arrow direction in the RTL word
equations, the `pH < ٦` relation on p.59 checked on a 250 dpi crop). All 38 complete symbol equations in
the unit (book equations, model answers, explanations and added notes) were checked for balance with
a Python atom counter: all balanced. All 14 image references rendered. All 29 book questions are present
with `source.kind: "book"`, a PDF `page` and a `source.ref` starting with «اختبر نفسك» / «تقويم الوحدة»
(or «سؤال في متن الدرس»); the mcq keys (p.55 Q1 → (د); Q4 → (جـ)), the numeric coefficients (2، 3، 2),
fill accept lists and all model answers were rechecked; the 23 added questions each have one defensible
answer.

**Corrections.**
* Figure (p.51, شكل ٢ of lesson 1): the auto box `fig:p051-1` cut through the caption «شكل (٢)» and
  included the activity frame line; replaced by `crop:51:0.212,0.335,0.485,0.555` (whole drawing, no
  caption).
* unit.json `intro` (p.49): the verse reference «[الرعد]» completed to «[الرعد: ٤]» (the verse number is
  printed in the āyah marker).
* review.json u3-r01 (p.68): «كما هو مبين في الشكل (١)» → «في الشكل أعلاه», as printed.
* l1 added note after نشاط (٢) (p.54): the confusing «يظهر حولها لون عديم اللون» rewritten as «يختفي اللون
  الوردي حولها لحظياً».
* l3 alt text of شكل (٣) (p.66): «تتدلى من سقفه الهوابط (الصواعد والنوازل الكلسية)» mixed up stalactites and
  stalagmites; now «تتدلى من سقفه هوابط كلسية».

**Still uncertain (unchanged).** The intended answers of p.55 Q2 (شجرة الحُميِّضة) and Q3 / review Q2
(أوراق العثرب) depend on local plant knowledge; the model answers follow the book's evident intention and
state the scientific basis (a weak base neutralises an acidic sting).

Validation: `python3 tools/qbook.py validate books/science-9-part1/src --source --partial` → 0 errors;
the only u3 warnings are the 4 expected «scene not written yet» placeholders.

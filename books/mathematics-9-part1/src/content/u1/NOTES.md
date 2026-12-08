# Unit 1 «المجموعات والعلاقات»: extraction notes

Source: `original/mathematics-9-part1.pdf`, PDF pages 9–60 (printed 7–58; PDF = printed + 2). One agent
(batch A) converted the unit. Duties: `review` and `front`.

## Lessons written

| id | title | PDF pages | remarks |
|---|---|---|---|
| u1l1 | كتابة المجموعة بالصفة المميزة | 9–12 | the unit title band and lesson «١ : ١» start on PDF 9; exercises «تمارين ومسائل» run onto PDF 12 |
| u1l2 | مجموعة الفرق والمجموعة المتممة | 12–18 | starts lower on PDF 12; أولاً الفرق، ثانياً المتممة، ثالثاً قانونا دي مورجان with the نشاط (PDF 16) |
| u1l3 | العلاقة المتعدية | 19–26 | revision of reflexive and symmetric relations, then the transitive relation; four examples |
| u1l4 | علاقة التكافؤ | 27–34 | exercise ٩ is printed at the top of PDF 34 |
| u1l5 | التطبيق | 34–42 | starts lower on PDF 34; exercise ١٠ ends on PDF 42 |
| u1l6 | مجموعة الأعداد الحقيقية | 42–50 | starts lower on PDF 42; irrational numbers, √٢ on the number line, intervals; exercises end on PDF 50 |
| u1l7 | التطبيق الخطي | 50–55 | starts lower on PDF 50; exercise ٨ (شكل ١ – ٤٧) is printed at the top of PDF 55, above «تمارين عامة ومسائل» |

There is no merge or split. The task's page ranges were widened where a lesson's exercises spill onto the
next page (l1, l4, l5, l6, l7), and pages that two lessons share are given to both. The unit opener is only
a title band (no «نتوقع منك…» list, no picture), so `unit.json` has `titleEn` "Sets and Relations",
`objectives: []`, and no `image` or `intro`. The lessons have no objectives list either.

`front.json`: credits from PDF 3–4 (authors, the committee and the curriculum committee), «تقديم» (PDF 5) as
the foreword, «المقدمة» (PDF 6) as the preface, and edition «١٤٣٨هـ – ٢٠١٧م». The contents pages (PDF 7–8)
are not transcribed, because the app builds its own contents. The national anthem (PDF 4) is not included.

## Counts

| | l1 | l2 | l3 | l4 | l5 | l6 | l7 | review | total |
|---|---|---|---|---|---|---|---|---|---|
| top-level blocks | 11 | 33 | 31 | 11 | 33 | 70 | 9 | – | 198 |
| blocks incl. nested | 17 | 63 | 76 | 61 | 62 | 78 | 38 | – | 395 |
| figures (image blocks) | 0 | 7 | 9 | 2 | 7 | 13 | 3 | – | 41 |
| book questions | 24 | 36 | 29 | 23 | 27 | 25 | 16 | 68 | 248 |
| added questions (`generated`) | 8 | 8 | 8 | 8 | 8 | 8 | 7 | – | 55 |
| scene3d placeholders | 0 | 1 | 1 | 0 | 1 | 1 | 1 | – | 5 |

In addition, 60 questions carry an `image`: a crop of the figure they refer to, such as an exercise's Venn
diagram, arrow diagram or graph.

Book questions:
- **Exercises.** Every «تمارين ومسائل» item is converted and split by part. Refs are written as
  «تمارين ومسائل — السؤال N (part)». A set or relation that is named, such as ع١ or ع٢, counts as a part.
- **In-text questions.** The questions in the text and the «تدريب» items are converted as well:
  - l2: one in-text question and the three «تدريب» parts;
  - l3: five in-text questions;
  - l4: the «تدريب» (أ) and (ب);
  - l5: the in-text gap question about the mapping, as a `fill`;
  - l6: the two «تدريب» sets, six items in all.
- **review.json.** It holds «تمارين عامة ومسائل» (PDF 55–59, questions ١–٢٣, split into 55 items) and
  «اختبار الوحدة» (PDF 60, questions ١–٦, split into 13 items). Each item has `lesson`.
- **Question types.** Nearly all answers are worked solutions, so most questions are `open` with a full
  model answer. Questions that ask to choose (rational or irrational; which rule fits; which region is
  shaded) are `mcq`. Only the true/false items printed as such are `truefalse`.
- **The نشاط of l2.** It is kept in the blocks. It is followed by an added «ماذا يُتوقَّع أن تلاحظ؟» note
  that gives a table of all nine results and the comparison that leads to De Morgan's laws. It is the
  unit's only activity.

## Figures

All figures are manual crops (`crop:`), checked on contact sheets after rendering. Figures with several
panels (أ/ب/جـ) are cropped panel by panel where the panels are separate, for example 1-11, 1-12, 1-13, 1-14,
1-19, 1-27 and the exercise figures 1-15, 1-28, 1-29, 1-50, 1-52 and 1-55. They are kept together where the
labels sit between the panels (1-22, 1-23). The figure captions are written as «الشكل (١ – N)».
Decorations (lesson title bars, «مثال» tabs, page footers) are skipped.

Figures that do not crop perfectly:
- 1-22 and 1-23: each is one combined crop of three arrow diagrams, because the panels share one band.
- 1-52 (أ–د) and 1-55 (أ–جـ): each panel is tight. A few arrowheads touch the crop edge, but all labels are
  inside.

## Reading the RTL math

The PDF stores Arabic mathematics in visual order. Every set, ordered pair, inequality and interval was
read with a logical-order extraction and, where in doubt, checked on the raw glyphs and a 400-dpi zoom.
- **Ordered pairs.** In the visual order the second element is on the left. They are written logically,
  for example $(٧ ، ٤)$ for «٧ is greater than ٤».
- **Inequalities.** Printed «ب ≥ أ» is written as $أ \leq ب$. The geometric statement is read off the
  printed line.
- **Intervals.** A bracket that faces the number (inward) means closed, and one that faces away means
  open. This matches the book's worked intervals on PDF 47–49. They are written in the book's French style:
  $]٥ ، ١٠]$, $[-١ ، ١[$.

## Uncertain readings and decisions

- l6: the book marks a non-ending decimal with a small arrow (→) after its digits. It is written as
  `\ldots`, and an added note «ملحوظة حول الرموز» explains the arrow.
- l6: in $٥,٣٠$ the bar is short and lies over the ٣ only. It was read as covering the repeating block, and
  written $٥,\overline{٣٠}$.
- l6 exercise ١ (جـ): `١٤,١٥١١٥١١١٥` is printed without an arrow or dots, so as a terminating decimal. It
  is answered as rational, and the explanation says that a continuing pattern would make it irrational.
- l4: the relation «يوازي» is treated as an equivalence relation, on the usual school convention that a line
  is parallel to itself. The model answer says so.
- l4 exercise ٥ (ب): the printed «≤» was written as the logical «≥» after checking the glyphs. Both readings
  give the same properties (reflexive, not symmetric, transitive), so the answer does not depend on it.
- l3 and l4: the printed «≥» or «≤» glyphs in relation definitions are mirrored in the PDF. Each was
  resolved from the listed pairs, which are unambiguous.
- l4 figure 1-19 ب: the diagram uses the points أ ، جـ ، د. They are written as printed.
- l5 exercise ٢: the relations are read from the arrow diagrams and written out as sets of pairs in the
  model answers.
- l7 exercise ٧: the constant mapping ل(م) = ٤ is treated as linear, with أ = ٠ in أ س + ب, following the
  lesson's definition.
- l6 (PDF 48): for $]-\infty ، ٢]$ the book says «فترة بدايتها العدد ٢ وليس لها نهاية محددة». This is
  read from right to left along the number line, and it is kept as printed.
- Mixed numbers are written as `٣\frac{١}{٢}`. Example: ت(أ) = أ + ٣½ in l7 مثال (٣).
- **Review ١٤ (ب), figure 1-52 ب.** In this panel the arrowheads point from ص {−٣ ، ٠ ، ٣} to س
  {−١ ، ٠ ، ١}, unlike every other figure. The model answer gives both readings: as drawn, a mapping from ص
  to س with range {−١ ، ٠ ، ١}; read from س to ص, a mapping with range {−٣ ، ٠ ، ٣}. Either way it is a
  mapping.
- **Review ١٤ (أ) and اختبار ٤ (أ).** In each figure one domain element has no arrow, so it is not a
  mapping. This was checked on an enlarged contact sheet of the crops.
- **Review ٢ (ع).** «الأعداد التي تقبل القسمة على ٣» does not name the universal set. The model answer uses
  ص (integers) and mentions ط as an alternative.
- **Review ٦ (ب).** «مثّل س / ص بأشكال فن» has an empty result, because س ⊂ ص. The model answer describes a
  diagram with nothing shaded.

## Errors in the book and how they were handled

- l1 مثال (ب): the letter ص is used both as the name of a set and as the set of integers in «أ ∈ ص». It is
  kept as printed, and an added note points out the two meanings and recalls the symbols ط ، ص ، ن.
- l2 مثال (٢): the text writes the complement with a bar ($\bar{س}$), while the solution uses $س'$. Both are
  kept, with an added note that they mean the same.
- Review ١ (جـ) «{٢ ، ٤ ، ٨} = {ص : ص عدد يقسم العدد ٨}» is false because ١ also divides ٨. This is not a
  book error, but the correction is spelled out.
- Spacing and punctuation inside sets were normalised to «{١ ، ٢ ، ٣}». Arabic-Indic digits and the
  book's letters (س ، ص ، ع ، ش ، ط ، ن ، ح) are kept.

## Added material

- **Added questions.** 6–10 per lesson (55 in all): `mcq`, `truefalse`, `fill` and `numeric`, with
  `absTolerance` 0.5 on the counts. Every answer was checked by hand or with a short Python set
  computation.
- **Added «فكّر» callouts.** In l4 (spotting an equivalence relation in an arrow diagram by its classes),
  l5 (the vertical-line test), l6 (choosing the interval bracket) and l7 (why a discrete domain is not
  linear).
- **Added explanation callout in l3.** Why $ع_{٢} = \{(٣ ، ٢)\}$ is transitive.
- **Scenes.** Five `scene3d` placeholders; see SCENES.md.

## Not done

- The national anthem (PDF 4) and the contents (PDF 7–8) are not transcribed (see above).
- Questions that ask the student to draw (Venn diagrams, arrow diagrams, graphs on the number line) are
  `open`. Their model answers describe the drawing in words and give its points, because no drawn answer
  key exists.

## Verification

Verified by T1 against every page (PDF 3–8 for `front.json`, PDF 9–60 for the unit) at 150 dpi, with zoomed renders of every interval, inequality glyph, ordered pair and figure crop in doubt.

**Checked:** `front.json` (credits PDF 3–4 in order, edition ١٤٣٨هـ – ٢٠١٧م, «تقديم» PDF 5 and «المقدمة» PDF 6 verbatim; unchanged by the converter after my first check); `unit.json` (lessons, pages, no printed objectives); all body text, definitions, worked examples with full solutions, «تدريب» items and notes of l1–l7; every set, ordered pair, inequality and interval re-read from the visual order (pairs: the printed «( X ، Y )» is the logical (Y ، X); intervals: bracket facing the number = closed); every arrow diagram, Venn diagram and graph re-read and compared with the alt text and the model answers; all 303 answers rechecked (248 book + 55 added): every relation's reflexive/symmetric/transitive/equivalence verdict and every mapping verdict, range and rule, set differences and complements, de Morgan checks, interval notation, mcq keys (uniqueness of the key), T/F values, fill accept lists against the app's normaliser, numeric values; all 83 distinct figure references rendered on contact sheets; SCENES.md read.

**Corrections:**
* l1 p12 السؤال ٧ (u1l1-q22 … q24): the book's bracket «[ط مجموعة الأعداد الطبيعية ، ص مجموعة الأعداد الصحيحة]» was missing from the stems; added.
* l4 p27–29 مثال (١): the paragraph «ويمثلها المخطط السهمي في الشكل (١ – ١٧)» and figure 1-17 (printed at the top of PDF 29, after the solution) had been moved up between the reflexive and symmetric steps; moved back to the end of the solution (book order).
* l6 p47 شكل (١ – ٣٨): the book draws the circle at -٣ open although -٣ ∈ جـ (-٣ ≤ س < ٢). The alt text said «دائرة عند -٣»; rewritten to describe the drawing and the correct marking, and a short «تنبيه» callout (`origin: added`) added after the figure.
* Crops: p39 شكل (١ – ٢٧ أ) bottom 0.84 → 0.818 and (١ – ٢٧ ب) bottom 0.845 → 0.828 (both cut through the printed sub-captions); p54 شكل (١ – ٤٦) top 0.622 → 0.617 (the axis label ح was cut).
* u1l3-q06: the explanation mentioned «بالتعداد في Python»; rewritten for the student.
* Added mcqs whose explanations named choices by position («الخيار الثاني»…), which is wrong after the app shuffles the choices: u1l1-g02, u1l1-g06, u1l3-g01, u1l3-g02, u1l4-g03; each now names the set or condition itself.
* u1l6-g05 (added `fill` «ح = ن ∪ ____»): the accepted «ن'» normalises to «ن» (the apostrophe is stripped), so the wrong answer «ن» was graded correct. Rewritten as an mcq (ن' / ص / ط / ن).
* u1l7-g05 (added `fill` «يكفي تعيين ____ نقاط»): two points are enough to draw a line, so «يكفي … ثلاث» marked a correct «نقطتين» wrong. Reworded to what the book did: «في المثال (٣) اختار الكتاب ____ أعداد من مجال التطبيق …» (ثلاثة / ثلاث / ٣).

**Still uncertain:**
* l6 تمارين ١ (جـ) `١٤,١٥١١٥١١١٥` is printed without an arrow, so it is graded «عدد نسبي» (terminating decimal). The book may have meant the pattern to continue (then irrational); the explanation mentions both.
* l4 تمارين ٥ (جـ) «يوازي» is graded as an equivalence relation (a line parallel to itself); the book does not state the convention.
* p34 شكل (١ – ٢١): the right edge of the crop clips part of the x-axis label «ك»; widening it pulls in body text, so it was left.

**للمراجع المشاهد:**
* `u1-linear-mapping-graph`: the plane runs from −5 to 5 on both axes, but tour step 2 (مثال (٢), ت(أ) = ٢أ − ٣ on ص) names the point (−٢ ، −٧), and most of the 11 particles (y = 2x − 3 for x = −5…5, y from −13 to 7) fall outside the view. Widen the y-range for that step (about −8…6) or restrict the particles to x = −2…2.

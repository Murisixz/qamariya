# Unit 6 — extraction notes («الهندسة الإحداثية والتحويلات», PDF pages 67–112, printed ٦٥–١١٠)

Converted by batch agent C (lessons u6l1–u6l6, review.json, unit.json, SCENES.md). Transcribed from
the 150-dpi page renders, with 300–600-dpi zooms wherever a symbol, label or digit was unclear.

## Lessons

| Lesson | Title | PDF pages (stub) | Blocks | Figure crops | Book Qs | Added Qs | Activities (+ observation notes) | Scene |
|---|---|---|---|---|---|---|---|---|
| u6l1 | البعد بين نقطتين | 67–71 (67–70) | 12 | 2 (6-1, 6-2) | 14 | 9 | 2 (+2) | u6-distance-midpoint |
| u6l2 | تنصيف قطعة مستقيمة | 71–75 (71–74) | 11 | 2 (6-3, 6-4) | 7 | 8 | 2 (+2) | — (uses scene 1) |
| u6l3 | الانعكاس | 75–85 | 40 | 14 (6-5…6-15, 6-17, two unnumbered grids) | 22 | 9 | 3 (+3) | u6-reflection |
| u6l4 | الانسحاب | 86–92 (86–91) | 21 | 5 (6-18…6-22) | 13 | 9 | 2 (+2) | u6-translation |
| u6l5 | الدوران | 92–99 (92–98) | 30 | 10 (6-23…6-32) | 10 | 8 | 3 (+3) | u6-rotation |
| u6l6 | التكبير | 99–107 | 35 | 7 (6-33…6-39) | 12 | 9 | 3 (+3) | u6-enlargement |
| review.json | تمارين عامة ومسائل (٦ : ٧) + اختبار الوحدة (٦ : ٨) | 108–112 | — | 4 (6-40…6-43) | 41 | — | — | — |

Totals: **149** top-level lesson blocks, **44** distinct figure crops (block images + question images,
lessons and review: every numbered figure 6-1…6-43 except the missing 6-16, plus two unnumbered
figure grids in l3 exercises [٢] and [٥]), **119 book questions** (78 in lessons + 41 in the review), **52 added
questions**, **5** scene placeholders (SCENES.md).

* **Page ranges extended.** The «تمارين ومسائل» of l1, l2, l4 and l5 continue onto the first page of
  the next lesson (the new lesson starts lower on that page), so the shared page belongs to both:
  l1 [67,71], l2 [71,75], l4 [86,92], l5 [92,99]. l3 and l6 keep their stub ranges. The review starts on
  PDF 108.
* `unit.json`: `titleEn` "Coordinate Geometry and Transformations"; no objectives (the unit has no
  opener page — PDF 67 starts directly with «٦ : ١ البعد بين نقطتين»), so no opener image.
* **l2 title.** The page heading reads «إحداثيات منتصف القطعة المستقيمة» while the contents page and the
  stub have «تنصيف قطعة مستقيمة». The stub/contents title is the lesson title; the page heading is kept
  as a level-2 heading at the top of the lesson.
* Activities: every «نشاط» is an `activity` block followed by an expected-observation note («ماذا
  يُتوقَّع أن تلاحظ؟», `origin: added`), 15 in all. Where the book states the result right after the
  activity («لابد أنك لاحظت …», «تلاحظ أن …») the note gives the concrete numbers of the activity.
* Rules and properties boxes are `callout` `law`; «لماذا؟» questions the book leaves open are answered in
  `think` notes (`origin: added`) next to them.
* «تدريب» boxes are transcribed in the lesson text **and** given as book questions (ref «تدريب (١)»,
  «تدريب (٢)», «تدريب — (أ)», «تدريب»), so the answer can be checked in the app. l3 «تدريب (١)» asks
  for the images in both axes; it is split into two questions (السينات / الصادات) with the same ref.
* Multi-part book questions are split one question per part (ref «… — السؤال ٢ (٣)»). Review questions
  carry a `lesson` field (the lesson whose content they test) and ids `u6-r01a…u6-r15b`.

## Letters and notation

* The book's fourth letter is «ء» (أ ، ب ، جـ ، ء ، هـ …), kept as printed. In the Baghdad-font
  figure labels this glyph is encoded as د; fill-in answers that name points accept both ء and د
  (and ج / جـ, ا / أ, ه / هـ), in any vertex order.
* In figure 6-40 the left-middle label prints like «دَ»; the font encoding (0xE6) and the text
  («المستطيل أ ص ن ء») show it is **ن**.
* Rotation is written `ء(م ، هـ°)` exactly as the book does (ء = دوران); positive measures are
  counter-clockwise, negative clockwise, as the book defines.
* Enlargement is written `ت(م ، ن)` (ت = تكبير, ن = معامل التكبير); the book's examples also write the
  bare pair «(م ، ٢)», kept.
* The origin is «و(٠ ، ٠)». l5 activity 2 calls the origin «م» in its steps while the box after it uses
  «و»; both kept as printed and the observation note says they are the same point.
* Translation is «ح» in l4 exercise 3 (kept).
* Minus signs, «٫» decimals and coordinates in RTL text were read by meaning and checked against the
  printed results.

## Errors in the book and how they were handled

* **l2:** «محور الصادرات» → «محور الصادات» (typo).
* **l4:** «الإنسحاب» → «الانسحاب» (hamza typo in a heading/sentence).
* **l6, p.102:** «(٠,٠)» with a Latin comma → «(٠ ، ٠)».
* **l6, p.102:** «لأي تكبير ت(م ، أ) يكون : ت : م ← م» — the factor is printed as «أ» instead of «ن».
  Kept as printed (it is a general statement and still true); no note added because the meaning is
  clear.
* **l6, p.102:** the notation «ت : (س ، ص) → (ن س ، ن ص)» is stated right after «سنرمز للتكبير الذي
  مركزه م …», which makes it look valid for any centre م. Added a «تنبيه» note: it holds when the
  centre is the origin (as in the box on p.101).
* **l6 تدريب (p.106):** «… = ٢سم» — a ratio of two lengths has no unit. Kept in the transcription,
  added a «تنبيه» note; the book question asks to verify that both ratios equal ٢.
* **l6 exercise [٥]:** «متشابها» → «متشابهان» in the question stem.
* **l3 examples numbering:** the lesson has «مثال (١)» on p.79 and again «مثال (١)» on p.81, then
  «مثال (٣)»; there is no «مثال (٢)». Titles kept as printed.
* **l3, missing figure 6-16:** the figure numbering jumps from (٦ – ١٥) to (٦ – ١٧); nothing is missing
  from the pages, the number was simply skipped.
* **l3 example (١), p.79 (fig. 6-11):** the data «ق(∡ س) = ٨٠° ، |س ص| = |س ع| = ٢٫٥ سم ، |ص ع| = ٣ سم»
  are inconsistent (that isosceles triangle has a vertex angle of about ٧٤°, base angles about ٥٣°).
  Kept as printed — the example only uses the properties of reflection — with a «تنبيه» note.
* **l3 exercise [٥]:** triangle (جـ) is drawn almost equilateral, but its tick marks show only two equal
  sides; it is treated as isosceles (one axis), stated in the explanation.
* **l3 exercise [٤] (fig. 6-17):** the face photograph is symmetric only approximately; the answer says
  «تقريباً».
* **l4 example (٢):** the given «|أ جـ| = ٢سم» is not used by any part of the example; the added
  «توضيح» note after the solution says so.
* **l4 exercise [٤] (٢):** «انسحاب مسافته ٣ وحدات …» does not say whether it acts on the original
  triangle or on its image from part (١). Answered for the original triangle (two separate
  transformations); the explanation also gives the result for the composite reading.
* **Unit test [٤]:** «أي من المستقيمان» → «أي من المستقيمين» in the stem (grammar). The question is an
  `mcq` with four choices written for the app (answer: م only).

## Answers that needed a decision

* **Surds.** Distances that are not whole numbers (√٦٥, √٣٤, …) are `numeric` questions with the value to
  four decimals, `absTolerance` 0.01 and a stem note «اكتب الناتج مقرّباً لأقرب جزء من مائة»; the
  explanation shows the exact surd. Proof-type questions («برهن أن المثلث قائم …») are `open` with full
  model answers.
* **Unit test [٧] (أ، ب)** are fill-ins whose blanks have several correct completions («الدوران يحفظ
  الأطوال ، …… ، ……»: the book's own properties give only one more, قياس الزوايا). They are `open` with
  model answers and keywords instead of `fill`, so a correct but different completion is not marked
  wrong.
* **Review [٥] (fig. 6-40)** was checked with coordinates (square side 2, centre at the origin):
  (أ) م ء ن ، (ب) ء س م ، (جـ) م ص أ ، (ء) أ ب جـ ، (هـ) ك ، (و) ل .
* **Review [٧] (جـ):** the transformation taking أ ء هـ to أ ب جـ is the enlargement ت(أ ، ٢) (an
  `mcq`; ت(أ ، ½) is a distractor for the reverse direction).
* **Review [٣]:** each part is an `mcq` with four transformations written for the app; the example part
  (أ) is given in the stem.
* **Review [٦] / test [٢], [٥]:** drawing tasks are `open`, with step-by-step construction answers.
* All numeric answers were computed in Python from the printed data (distances, midpoints, images of
  points under each rule).

## Figures

* Crops follow the drawing tightly; question figures are attached to their questions (`image`).
* **Captions included** because the caption shares rows with labels or the drawing: 6-1…6-4, 6-25,
  6-29, 6-32, 6-35, 6-36, 6-37, 6-39, 6-40, 6-42, 6-43.
* **6-28:** a thin sliver of the page-number oval stays at the bottom so that label ص١ is not cut.
* **6-40:** a period from the text line «… هي ....» sits at the right edge (it shares rows and columns
  with the arrow label ل).
* **6-41:** a period at the right edge and a 1–3 px stroke of a parenthesis at the bottom right corner
  (from the line «جـ) ء(م ، ٤٥°) ء) ت(س ، ٢) .»), kept so that the lower arrowhead of ل is whole; the
  caption «شكل (٦ – ٤١)» is outside the crop (the stem names the figure).
* The two figure grids of l3 exercises [٢] and [٥] (four and six small drawings on squared paper)
  have no figure number in the book.

## Scenes

Five placeholders, specified in `SCENES.md`: u6-distance-midpoint (l1, p.68), u6-reflection (l3, p.79),
u6-translation (l4, p.89), u6-rotation (l5, p.94), u6-enlargement (l6, p.102). The scene files
themselves are not written (the validator's 5 «scene not written» warnings are expected).

## Verification

Verified by T3 (independent pass) against PDF 67–112 page by page.

* **Completeness and text:** every paragraph, law box, activity, worked example and exercise of lessons
  6-1 … 6-6, «تمارين عامة ومسائل» (6-7) and «اختبار الوحدة» (6-8) was compared with the page images;
  nothing is missing. All coordinate pairs were read right to left (first coordinate on the right) and
  zoomed where the order mattered (تدريب p.86, مثال (٣) p.97, exercises p.98/p.107, review [١]–[٧],
  test [١] and [٦]); all agree with the files.
* **Fixes:**
  - Literal «\n» (backslash + n) in the text of 8 added note callouts (18 occurrences: l1 b2, b5; l2 b3;
    l3 b26 and the callout inside example b30; l4 b14; l5 b27; l6 b28). The app shows a literal «\n»
    as text, so each was turned into a real line break before the «•» bullets.
  - l3 q17–q19: the stems read «كم محور تناظر لـالمربع ؟» (template slip); now «للمربع» ، «للمستطيل» ،
    «للمثلث المتساوي الساقين».
  - Fig. 6-14 (l3 example 3): `crop:82:0.07,0.63,0.703,0.891` → `…,0.7135,0.891`; the right arrowhead
    of the x-axis was cut.
* **Answers:** all 171 questions (119 book + 52 added) recomputed: distances and midpoints, every
  reflection / translation / rotation (±90°) / enlargement image, the symmetry questions (q15: only the
  trapezoid (هـ) is not symmetric — over its height of 3 squares one leg leans 2 squares and the other
  ½ square; the right triangle (أ) has equal legs of 4 squares), the fig. 6-40 transformations (checked with coordinates: م(٠،٠)، أ(١،١)…),
  review [٧] (right angle at أ, midpoints ء(٣ ، ٤٫٥)، هـ(٢٫٥ ، ١)، تكبير ت(أ ، ٢)), test [٤] (only م is
  an axis). All correct; no answer changed. The worked examples and «ماذا يُتوقَّع أن تلاحظ؟» notes
  (e.g. 37°/53°, √32, 3-4-5 → 9-12-15) are also correct.
* **Figures:** all 44 crops rendered with their surroundings. Besides 6-14 above, kept as they are
  (no rectangle avoids the neighbouring text):
  - 6-29 (p.96) stops at x = 0.4641: the last half column of the grid, the x-axis arrowhead and its
    «س» label are cut because the activity text starts there.
  - 6-42 (review r10, p.111) stops at x = 0.5497: the right part of line ل and its arrowhead are cut
    because «[ انظر الشكل (٦–٤٢) ]» shares the rows of point أ. The reflection region is inside.
  - 6-22 and 6-39 end exactly at a line end (no arrowhead lost).
* **Validation:** `python3 tools/qbook.py validate books/mathematics-9-part2/src --source --partial`:
  0 errors, 0 warnings.

### للمراجع المشاهد

* The five scene files now exist (the «not written» remark in the Scenes section above is out of date).
  Placeholders are where SCENES.md puts them (l1 p.68, l3 p.79, l4 p.89, l5 p.94, l6 p.102).
* Numbers quoted in the scenes were checked: √٦٥ ≈ ٨٫٠٦، م(٣٫٥ ، ٨) with |أ م| = ٦٫٥ and |أ ب| = ١٣،
  √١٣ ≈ ٣٫٦١، مثال (٣) of lesson 6-5 (+٩٠° and −٩٠°)، نشاط (٣) of lesson 6-6 (٩ ، ١٢ ، ١٥؛ area 6 → 54)،
  square 2 → 6 cm, 36 cm². All correct.
* The lesson placeholders still carry the converter's captions; apply `SCENES-BUILT.json`. Note that the
  l4 placeholder caption says «بسحب رأس السهم» while the built scene uses the sliders ه ، ك.

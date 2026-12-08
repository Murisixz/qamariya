# Unit 7 — extraction notes — «الذهب الأسود» (The Black Gold)

Book: chemistry-12. Unit range PDF 125–139 (printed 123–137; printed = PDF − 2). All `page` values in
the JSON files are PDF page indexes. Duties: whole unit, `unit.json`, `review.json`.
Every page image of the range (PDF 125–139) was read at 150 dpi; table ٧-١, the equations of PDF 136
and the text of PDF 126 and 133 were checked again in 170–300 dpi crops. The numbers of tables ٧-١ and
٧-٢ were also checked against the PDF text layer (legacy Arabic font encoding, but its digits decode
reliably: ∞±≤≥¥µ∂∑∏π = 0–9).

## Lessons written

| id | title | PDF pages (stub) | PDF pages (written) | why the boundary moved |
|---|---|---|---|---|
| u7l1 | الذهب الأسود مصدر للطاقة وأصل النفط الخام | 126–129 | 126–130 | the boxed summary of the organic theory («تؤكد نظرية الأصل الحي…») and «نشاط (٧-٢)» are at the top of PDF 130, before the heading «الكشف عن وجود النفط» |
| u7l2 | الكشف عن وجود النفط واستخراجه | 130–132 | 130–133 | «نشاط (٧-٣)» (report on oil extraction in Yemen) is at the top of PDF 133, before the heading «تكرير النفط» |
| u7l3 | تكرير النفط | 133–135 | 133–136 | «زيادة إنتاج الجازولين» continues on PDF 136 (thermal cracking, catalytic cracking, reforming) before the heading «النفط كمصدر للطاقة» |
| u7l4 | النفط مصدراً للطاقة وللمنتجات الصناعية | 136–138 | 136–138 | – (starts at the heading «النفط كمصدر للطاقة» in the lower half of PDF 136) |
| review | تقويم الوحدة | – | 139 | – |

No lessons merged or split; ids, titles and the lesson list in `unit.json` are unchanged.
`unit.json`: `titleEn` «The Black Gold» (printed on PDF 125), all 10 objectives verbatim (PDF 125; a
final full stop was added to objective ٥, printed without one), `image` and one opener image block
(`crop:125:0.121,0.196,0.874,0.484`, the refinery photo). No `intro`: the unit has no introduction
text; PDF 126 starts directly with the first lesson.

The printed section heading on PDF 126 is «الذهب الأسود مصدر من مصادر الطاقة» (the table-of-contents
title of the lesson is slightly different); the printed heading is kept as the lesson's first block.

## Counts

* Blocks (top level): l1 36, l2 20, l3 26, l4 10 = **92**, + 1 opener block in `unit.json` = **93**
  (with blocks nested in callouts: l3 28, l4 15).
* Figures: l1 1 (٧-١), l2 1 (٧-٢), l3 2 (٧-٣, ٧-٤), l4 2 (٧-٥, ٧-٦), unit opener 1 = **7** image blocks
  (all 6 numbered figures of the unit + the opener photo). Figure ٧-٣ is reused inside the model answer
  of review question 3 («ارسم شكلاً توضيحياً لبرج التقطير»).
* Tables: 2 (٧-١ on PDF 127, ٧-٢ on PDF 134), copied in full.
* Equations: 9 display equations (6 carbide-theory reactions on PDF 128, 3 gasoline reactions on PDF 136).
* Activities: 4 («نشاط (٧-١)» … «نشاط (٧-٤)»).
* Book questions: l1 1, l2 0, l3 3, l4 7, review 14 = **25**.
  * l1-q01: the in-text question under table ٧-١ (PDF 127).
  * l3-q01: the opening question of «تكرير النفط» («هل يمكن استخدام النفط الخام بشكل مباشر…؟», PDF 133);
    l3-q02, q03: the red box «من خلال الجدول (٧-٢)، حاول استنتاج ما يأتي» (PDF 135).
  * l4-q01…q04: the red box at the top of PDF 137; l4-q05…q07: the red box beside fig. ٧-٦ (PDF 137).
  * review: Q1 split into r01a–r01e (أ–هـ), Q2–Q6 one each, Q7 split into r07a–r07d (أ–د); each has
    `lesson`.
  * The boxed question lists also stay in the lesson text as `callout` `think` blocks (they are printed
    there); the l1 question stays a paragraph as printed.
  * The four activities are research/field tasks without a definite answer; they are `activity`
    blocks only, not questions.
* Added questions (`generated`): l1 10, l2 10, l3 10, l4 8 = **38** (mcq 12, truefalse 8, fill 4,
  numeric 6, match 4, order 3, open 1).
* Scene placeholders: 4 (`u7-seismic-survey`, `u7-oil-reservoir` in l2; `u7-fractional-distillation`,
  `u7-cracking-reforming` in l3), proposals in `SCENES.md`.

## Figures

| figure | page | source | note |
|---|---|---|---|
| opener photo | 125 | `crop:125:0.121,0.196,0.874,0.484` | the auto box p125-1 is the objectives panel, not the photo |
| ٧-١ | 126 | `fig:p126-2` | ok |
| ٧-٢ | 131 | `fig:p131-1` | ok (labels included) |
| ٧-٣ | 133 | `crop:133:0.118,0.203,0.448,0.658` | not detected automatically |
| ٧-٤ | 135 | `crop:135:0.12,0.068,0.516,0.462` | auto box p135-1 merged the figure with the red question box |
| ٧-٥ | 137 | `crop:137:0.121,0.218,0.879,0.418` | auto box p137-1 merged the photo with the red question box |
| ٧-٦ | 137 | `crop:137:0.112,0.553,0.418,0.826` | auto box p137-3 cut into the caption |

All manual crops were rendered with PyMuPDF and checked visually. Not used (false positives /
decorations): p126-1, p126-3, p130-1, p130-2, p132-1, p135-2, p136-1, p137-2, p137-4, p138-1, p138-2,
p139-1 (heading panels, activity boxes, note boxes, question boxes).

## Transcription choices

* Arabic decimal comma: the book prints «٠ر١» (table ٧-١); written as «٠٫١».
* Temperatures «٤٠ْم» written «٤٠°م» as in the other units; ranges written low → high
  («من ٣٠° – ٩٠°م»), matching the logical order of the printed text.
* Chemical equations are left-to-right QMath; those with Arabic conditions under/over the arrow
  («ضغط», «٥٥٠–٦٠٠°م», «٤٥٠°م», «عامل حفاز», «حرارة») have `"dir": "ltr"`. State symbols printed
  in red in the book are written as subscripts: `C_{17}H_{36(l)}`, `H_{2(g)}`. Triple bonds
  `HC \equiv CH`.
* The three «مثال:» labels on PDF 136 introduce illustrative reactions, not worked problems, so they are
  a paragraph starting with «**مثال:**» followed by the `equation` block (not `example` blocks, which
  would hide the equation behind a «show solution» button).
* Lists أ، ب، جـ، د of the carbide theory (PDF 128) are paragraphs with the letter prefix, because display
  equations sit between the steps; the other lettered lists are `abjad` lists.
* The whole «ملاحظة» boxes (PDF 135, 138) are printed in bold; only the item labels of the PDF 138 list
  are kept bold.
* Typo corrected: PDF 133 «خليط من المركبات الهيدروكربونات المشبعة» → «المركبات الهيدروكربونية
  المشبعة»; PDF 127 «قدتختلف» → «قد تختلف». Kept as printed: «بينما نجد في أن التركيب…» (PDF 126),
  «الكلورفيل» / «الكلوروفيل» (both spellings appear on PDF 129), «الإسلفت» (table ٧-٢), the box
  question «ما العلاقة بين درجة غليان المركبات …، عدد ذرات الكربون؟» (missing «و»; the conjunction is
  added only in the stem of question u7l3-q02).

No illegible text in this unit.

## Errors / simplifications in the book and how they were handled

* **Reforming (PDF 136).** The book defines «إعادة التشكيل» as the reverse of cracking (building larger
  molecules from small ones, 2 C₅H₁₂ → C₁₀H₂₂ + H₂). In modern refining «catalytic reforming» means
  rearranging straight-chain gasoline molecules into branched, cyclic and aromatic ones; joining small
  molecules is alkylation/polymerisation. Kept as printed, with one added `callout` (`note`,
  `origin: "added"`, «توضيح إضافي») after the reforming equation that states this and says the book's
  definition is the one required. Mentioned again in the explanation of review question r01d.
* **Thermal cracking example (PDF 136).** The text says «مثل (C15, C18)» but the equation uses C₁₇H₃₆
  (inside that range), and it adds H₂, which is strictly hydrocracking (plain thermal cracking of an
  alkane gives a smaller alkane + an alkene). The equation is balanced and kept as printed; not flagged
  in the lesson.
* **Table ٧-٢ (PDF 134).** Residues «التي لا تتبخر عند درجة أكثر من ٣٧٠م» but boiling point «أكثر من
  ٥٠٠م»; heavy gas oil is «مادة أولية لعمليات التكسير التجزيئي» (probably «التكسير الحفزي» intended);
  overlapping carbon ranges (C₅–C₆ / C₆–C₁₂, C₁₂–C₁₆ / C₁₅–C₁₈). All kept as printed.
* **Engler's date (PDF 129).** The book gives «أنجلر (١٩٠٠م)»; Engler's fish-oil distillation experiments
  are usually dated 1888. Kept as printed, no callout (historical detail).
* **Geophysics (PDF 130–132).** Gravity «تتناسب طردياً مع كثافة الصخور», salt rocks with «مغناطيسية
  عكسية», and porous rocks that «تبطئ انعكاس الموجات الصوتية» are simplifications; kept as printed.
  The added numeric question u7l2-g10 and the seismic scene use the simple two-way travel time
  t = 2d / v, which the book does not state explicitly (it only says the seismograph records the time
  difference).

## Answers written with an assumption

* Several book questions ask for an opinion (l3-q03, l4-q02, l4-q03, l4-q04, l4-q06, l4-q07, review Q2's
  «وجهة نظرك», review Q5 «من بيئتك»). They are `open` with a model answer that gives the expected line
  of reasoning and says that other well-argued answers are acceptable.
* l4-q06 (do the 87 % / 13 % figures apply to Yemen and the Arab world?): answered «not exactly» —
  petrochemical industry is limited in Yemen and most Arab countries (with exceptions), so almost all
  oil used locally is fuel and much crude is exported; kept general, no statistics quoted.
* r07b («الصخور الرسوبية تحت طبقة النفط»): answered from the gravity method (low density → lower
  gravity), with the seismic method added in parentheses.
* r07d (water below / gas above the oil): the book lists the three drive mechanisms without explaining
  them; the answer uses reservoir pressure and gas expansion, the usual explanation.
* r03 («ارسم»): the model answer is a block answer with fig. ٧-٣ and the list of fractions with their
  boiling ranges from table ٧-٢.

## Numeric answers (all computed in Python)

* u7l1-g08: % C in C₈H₁₈ = 96/114 = 84.21 % (tolerance 1 % relative).
* u7l1-g09: 4 mol Al × 3/2 = 6 mol H₂.
* u7l2-g10: t = 2 × 1500 / 3000 = 1 s.
* u7l3-g04: 20 % of 500 barrels = 100 barrels.
* u7l3-g06: x = 26 − 16 = 10 (C₅H₁₀).
* u7l4-g01: 13 % of 1 000 000 barrels = 130 000 barrels.
* Balance of every book equation checked (C and H counts): PDF 128 all six; PDF 136: 17 = 9 + 8 and
  36 + 2 = 20 + 18; 12 = 7 + 5 and 26 = 16 + 10; 5 + 5 = 10 and 12 + 12 = 22 + 2.

## Not done / limitations

* Scenes are proposals only (`SCENES.md`); the four `scene3d` placeholders produce the expected
  «scene not written yet (partial mode)» warnings.
* `qbook.py validate books/chemistry-12/src --source --partial`: 0 errors; the only warnings for unit 7
  are the four scene placeholders.

## Verification

Independent review of the whole unit (PDF 125–139) against the page images (150 dpi) and the PDF
text layer, by a second agent.

* **Text:** every block of `unit.json`, l1–l4 and every stem of `review.json` was compared with the
  page images PDF 125–139. That includes the 10 objectives, both tables (all numbers of ٧-١ and every
  cell of ٧-٢), the 9 display equations with their arrow conditions, the 4 activities, the boxed
  questions, the «ملاحظة» boxes and the lists. No missing text, no transcription errors. The typo
  corrections and the kept-as-printed spellings listed above are right.
* **Notation:** the equations are left to right with `dir: "ltr"` where Arabic conditions sit on the
  arrow (above = `{}`, below = `[]`, as printed). The state subscripts and triple bonds are correct.
  All 9 book equations were re-balanced by script and by hand (C, H, O, Ca, Al).
* **Answers:** all 63 questions were rechecked (25 book + 38 generated; l1 10, l2 10, l3 10 and l4 8
  generated, each `source.kind: "generated"`).
  * The 6 numeric answers were recomputed in Python: 84.21 %, 6 mol, 1 s, 100 barrels, x = 10 and
    130 000 barrels.
  * The tolerance windows contain the exact values.
  * Every mcq, truefalse, fill, match and order key, and every model answer, was checked against the
    lesson text and the tables.
  * Every question has a `page`, and every book question has a `source.ref`.
  * The 14 review items (r01a–e, r02–r06, r07a–d) match PDF 139 one to one.
* **Figures:** all 7 image sources were rendered from the PDF (the crops use `page.rect`, the cropbox)
  and checked for body text cut in. The opener and figures ٧-١ to ٧-٦ are complete and contain no
  body-text fragments. A body-text line touches the top edge of `fig:p126-2`, `fig:p131-1` and the
  ٧-٦ crop, but the overlap is at most 0.003 of the page height (descenders only) and nothing of it is visible in the
  renders.
* **Scenes:** the 4 placeholders match `SCENES.md` (same ids, placed where SCENES.md says). The numbers
  in the proposals were recomputed and agree:
  * seismic: extra delay 25.0 ms, and t = 1.000 s for u7l2-g10;
  * reservoir: P ≈ 1.04 at t = 40, and P = 1.85 with injection;
  * distillation: 24.3 m at 120 °م; the boiling-point fit is within about ±16 °م of the n-alkanes;
  * cracking: the atom counts.
* **Corrections made:** none.
* **Still uncertain:** none in the transcription. The book's own simplifications are kept as printed,
  as described above: the reforming definition, H₂ in the thermal-cracking example, the overlapping
  ranges in table ٧-٢, and Engler's date.
* **Validation:** `python3 tools/qbook.py validate books/chemistry-12/src --source --partial` gives
  0 errors. The only unit 7 warnings are the 4 scene placeholders.

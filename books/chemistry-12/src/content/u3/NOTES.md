# Unit 3 — extraction notes — «الطاقة الكهربائية وتفاعلات الأكسدة والاختزال»

Book: chemistry-12. Unit range PDF 44–70 (printed 42–68; printed = PDF − 2). All `page` values
in the JSON files are PDF page indexes. Duties: whole unit, `unit.json`, `review.json`.

## Lessons written

| id | title | PDF pages (stub) | PDF pages (written) | why the boundary moved |
|---|---|---|---|---|
| u3l1 | الأكسدة والاختزال | 45–47 | 45–48 | the oxidation-number rules end and the sucrose example «مثال» sit at the top of PDF 48, before the heading «تفاعلات الأكسدة والاختزال» |
| u3l2 | تفاعلات الأكسدة والاختزال | 48 | 48 | – (the lesson is only a heading, one sentence and the two types; 3 blocks, as printed) |
| u3l3 | الخلايا الكهروكيميائية والخلايا الجلفانية | 49–54 | 49–55 | the first paragraph of PDF 55 («ولقد قيست جهود الاختزال القياسية … جدول (٣-٢)») closes the series topic, before the heading «مزايا السلسلة الكهروكيميائية» |
| u3l4 | مزايا السلسلة الكهروكيميائية | 55 | 55–56 | the solution of its worked example ends at the top of PDF 56 |
| u3l5 | بعض الخلايا الجلفانية | 56–59 | 56–60 | «من عيوبها» (fuel cells), the solar-energy paragraph and «السيارات الكهربية» are on PDF 60 before «ثانياً: خلايا التحليل الكهربي» |
| u3l6 | خلايا التحليل الكهربي | 60–61 | 60–61 | – ends after fig. ٣-١١ and the boxed questions on PDF 61 |
| u3l7 | تطبيقات على التحليل الكهربائي | 62–66 | 61–67 | starts at «ومن التطبيقات على التحليل الكهربي ما يلي:» and «١- التحليل الكهربي لمصاهير الأملاح» at the foot of PDF 61; Faraday example ١ ends and example ٢ is on PDF 67 |
| u3l8 | تفاعلات غير مرغوبة للتأكسد | 67–68 | 67–68 | – (starts at the heading in the middle of PDF 67) |
| review | تقويم الوحدة | 69–70 | 69–70 | – |

No lessons merged or split; ids, titles and the lesson list in `unit.json` are unchanged.
`unit.json`: `titleEn`, all 12 objectives verbatim (PDF 44), `intro` (the «مقدمة» paragraph,
PDF 45 — not repeated in u3l1), `image` and one opener image block
(`crop:44:0.122,0.22,0.874,0.492`: water electrolysis apparatus + lead accumulator cut-away).

## Counts

* Blocks (top level): l1 35, l2 3, l3 48, l4 3, l5 75, l6 12, l7 74, l8 18 = **268**, + 1 opener
  block in `unit.json` = **269** (l3 includes the table note added during verification). (Nested blocks inside examples/activities are not counted here;
  with them l1 has 42, l4 9, l7 92.)
* Figures: l3 4, l5 6, l6 1, l7 1, unit opener 1 = **13** image blocks (12 lesson figures
  ٣-١ … ٣-١٢ + the opener). u3l1, u3l2, u3l4 and u3l8 have no figures in the book.
* Tables: ٣-١ (common oxidising/reducing agents, l1), ٣-٢ (electrochemical series, 39 rows, l3).
* Book questions: **28** = 2 in u3l1 (the in-text questions on PDF 46), 4 in u3l6 (the boxed
  questions on PDF 61) and 22 in `review.json` (11 numbered review questions, split into parts:
  1 a–f, 2 a–b, 3, 4 a–b, 5, 6, 7 a–e, 8, 9, 10, 11).
* Added questions: **72** (l1 10, l2 8, l3 10, l4 8, l5 9, l6 8, l7 10, l8 9).
* Activities transcribed: نشاط (٣-١) … (٣-٤) (each is one line in the book; the e-learning icon
  beside them is a decoration and is not reproduced).
* Scene proposals: 5 (see SCENES.md), each with a `scene3d` placeholder.

## Figures and crops

Auto boxes used as they are: p049-2, p050-2, p053-1, p056-1, p056-2, p058-1, p059-1, p065-1.
Manual crops (auto box wrong):

* fig. ٣-٣ (PDF 51): auto box p051-1 included part of the caption → `crop:51:0.12,0.042,0.88,0.488`.
* fig. ٣-٧ alkaline cell (PDF 57): auto box p057-1 included the caption → `crop:57:0.118,0.17,0.48,0.408`.
* fig. ٣-٨ mercury cell (PDF 57): auto box p057-3 reached into the equations (red «(s)»
  subscripts visible) → `crop:57:0.112,0.555,0.49,0.69`.
* fig. ٣-١١ (PDF 61): auto box touched its caption → `crop:61:0.122,0.49,0.589,0.729`.
* unit opener (PDF 44): auto box p044-2 included the «الأهداف» panel → `crop:44:0.122,0.22,0.874,0.492`.

Ignored auto boxes (heading banners, activity boxes and ornaments, not figures): p045-1, p047-1,
p048-1, p049-1, p050-1, p050-3, p052-1, p055-1, p057-2, p057-4, p058-2, p060-1, p062-1, p062-2,
p067-1, p068-1.

## Errors in the book and how they were handled

1. **PDF 68, oxygen half-reaction** printed `4H^{+} + O_{2} + 2e^{-} \rightarrow 4H_{2}O` is balanced
   neither in atoms nor in charge. Transcribed as printed and followed by an added note callout
   (`origin: "added"`) giving `O_{2} + 4H^{+} + 4e^{-} \rightarrow 2H_{2}O` (table ٣-٢, +1.23 V).
2. **Table ٣-٢, row «MnO₂ / Mn³⁺»**: the electrode column says Mn³⁺ but the half-reaction
   (`MnO_{2} + 4H^{+} + 2e^{-} \rightleftharpoons Mn^{2+} + 2H_{2}O`, +1.28) produces Mn²⁺. Kept as
   printed (both columns); the half-reaction itself balances. An added note callout after the
   table (PDF 54) gives the correct label `MnO_{2}/Mn^{2+}`.
3. **Table ٣-٢, «PH7»** written for pH 7 in the row `H_{2}O/H_{2}(PH7)` (the row `O_{2}/H_{2}O(pH7)` is
   printed correctly) → normalised to «pH7».
4. **Table ٣-٢ vs. the worked example (PDF 55)**: the table gives Fe³⁺/Fe = −0.036 V, the example
   uses −0.04 V. Both kept as printed; the example's answer (+٠٫٨٤ فولت) uses −0.04.
5. **PDF 50, cell notation** printed with lowercase «zn / zn²⁺» → written `Zn / Zn^{2+}`.
6. **PDF 57, alkaline cell overall equation** prints «H2O» as plain text (no subscript) → `H_{2}O`.
   The zinc–carbon overall equation prints the ion as «Zn⁺²» (charge before the sign) → kept
   as `Zn^{+2}`.
7. **PDF 52, symbol for a porous partition**: the book prints a dashed vertical stroke; written
   as «(¦) (خط متقطع)».
8. **Cancellation strokes**: the book strikes through the electrons/ions that cancel when two
   half-reactions are added (PDF 57, 58, 62, 68). QMath has no `\cancel`, so the equations are
   written in full without the strokes.
9. **PDF 46** «كما أن عناصر أدنى العناصر السالبية الكهربية؛ …» seems to miss a word (probably
   «في» or a group name such as «المجموعة الأولى»). Transcribed exactly as printed.
10. **PDF 47–48, oxidation-number rules**: the list is numbered up to ٧ but has 6 rules (a number
    is skipped); written as a 6-item numbered list.
11. **PDF 60** «تتكَّن الخلية الإلكتروليتية» (typo) → «تتكوَّن».
12. **PDF 66**: 1 فارادي is computed in the book as 1.60219×10⁻¹⁹ × 6.02205×10²³ «= ٩٦٥٠٠ كولوم»;
    the product is 96 484.7 C. Kept as printed (96500 is the rounded value used everywhere);
    all added questions use 96500 like the book.
13. **PDF 66, example (١)**: 0.25 × 63.54 ÷ 2 = 7.9425; the book rounds to «٧٫٩ جم». Kept.

## Equations / text I am less sure about

* Electron configurations printed in red under the symbols on PDF 45 (u3l1) are written with
  `\underset{(2,8,2)}{Mg}`; the inline ones in the paragraph («Mg 2,8,2», «Mg²⁺ 2,8») as a
  subscript / `\underset`. The red colour of the book is not reproduced.
* Table ٣-٢ English column headers («Electrode», «Half-reaction») and the side arrows («تزداد
  القوة المختزلة» up, «تزداد القوة المؤكسدة» down) were read from a 200 dpi render; the arrows
  are given in the table caption. All 39 half-reactions were checked in Python for atom and
  charge balance (all balanced).
* Equations on PDF 63 are numbered «1) … 4)» in the book; written with `label` «(١)…(٤)»
  because the text refers to «المعادلة (٢)» and «(٣)».
* The general law on PDF 66 is plain text in the book; it is given as a `law` callout without
  a title, like the two boxed Faraday laws.

## Book questions answered with an assumption

* **u3l6-q01** «وضح المقصود بخاصية التوصيل الكهربي» refers to earlier study; answered with the
  standard definition (electronic and electrolytic conduction).
* **u3l6-q04** (reactions at the electrodes for CuCl₂): the book gives no products; answered
  Cu at the cathode and Cl₂ at the anode (as for concentrated chloride solutions with carbon
  electrodes, consistent with the NaOH example on PDF 63–64).
* **u3-r02a/b** «مثِّل الخلية الجلفانية»: answered with the cell notation of the book
  (`Mg / Mg^{2+} // 2Ag^{+} / 2Ag`, `Zn / Zn^{2+} // Cu^{2+} / Cu`), the half-reactions and the EMF
  (3.17 V and 1.1 V from table ٣-٢).
* **u3-r04** «أي التفاعلات الآتية تحدث تلقائياً» converted to two true/false parts
  (a: +1.36 V → spontaneous; b: −1.51 V → not spontaneous).
* **u3-r08** «عرِّف القطب»: the book gives no explicit definition; the model answer is built from
  the description of a half-cell on PDF 50. The standard hydrogen electrode answer mentions the
  usual platinum electrode, which the book does not name (its figure ٣-٤ shows only a black
  electrode in «1 M H⁺» with H₂ bubbling).
* **u3-r10**: «فلز أحادي» read as a univalent metal; equivalent mass = 216 ÷ 2 F = 108 g (silver).

All numeric answers (book and added) were computed in Python from the book's own data
(table ٣-٢, 96500 C, atomic masses given in each question).

## Not done / limitations

* The `scene3d` blocks point to scene files that do not exist yet (validator warnings «scene not
  written yet», expected in partial mode).
* No glossary or front-matter duty in this task.

## Verification

Independent check of the whole unit (PDF 44–70) against the page images (150 dpi), 220–300 dpi
renders of the PDF where needed (table ٣-٢, the porous-partition symbol on PDF 52, every crop),
the OCR drafts (word-level diff per page, both directions) and the Latin text of `figures.json`
(per-page check that every formula printed on the page appears in the JSON).

What was checked:

* **Completeness and order**, page by page: every heading, paragraph, definition, list, the two
  tables, all 4 activities, every equation (the cell reactions of all five cell types, the
  electrolysis reactions, the Faraday derivation), the worked examples with every step
  (sucrose, Fe/Ag⁺, NaCl melt, Faraday ١ and ٢), all 12 figures and the opener, the boxed
  in-text questions (PDF 46, 61) and the unit review (PDF 69–70). Nothing missing. The lesson
  boundaries moved by the converter follow the book's headings; agreed.
* **Accuracy**: equations compared symbol by symbol (coefficients, charges, states, arrows,
  ↑), every number in the text, the examples and in all 39 rows of table ٣-٢ (300 dpi; all
  half-reactions re-checked in Python for atom and charge balance). No transcription errors
  found. The 12 objectives are verbatim. The unit title «الكهربائية» matches the book's
  table of contents (PDF 9); the opener panel prints «الكهربية».
* **Notation**: no Arabic text + reaction arrow in an equation without `dir: ltr`; no mirrored
  relations; `\xrightleftharpoons[…]{…}` is supported by the app's QMath.
* **Answers**: every numeric answer recomputed in Python (sympy for the oxidation numbers):
  oxidation numbers (sucrose 0, KMnO₄ +7, H₂SO₄ +6, NH₄⁺ −3, FeCl₃ +3, OF₂ +2, Cr₂O₇²⁻ +6,
  H₂O₂ −1, NaH −1, CO₂ −2), cell EMFs (Zn|Cu 1.1, Mg|Cu 2.71, Zn|Ag 1.56, Mg|Ag 3.17,
  Ni|Ag 1.05, Cu|Ag 0.46, Cu|H −0.34, Fe|Cu 0.79, Fe|H 0.45, H₂+Cl₂ +1.36, F⁻+Cl₂ −1.51,
  book example Fe/Ag 0.84), Faraday problems (example ١ 7.94 ≈ 7.9 g, example ٢ 7.72 g,
  r10 108, g01 10.8 g, g02 19 300 C, g03 9, g04 3.175 g), fuel-cell water 36 g. All keys,
  true/false values, corrections, fill accept lists and match/order keys re-read. All
  correct.
* **Figures**: every `fig:`/`crop:` reference rendered with pymupdf exactly as the build does
  (fractions of the page's crop box) and inspected.

Corrections made:

1. **Figure, PDF 51 (fig. ٣-٣)**: the crop cut off the top of the lamp and its rays →
   `crop:51:0.12,0.042,0.88,0.488` (u3l3).
2. **Figure, PDF 61 (fig. ٣-١١)**: the crop cut off the bottom edge of the beaker →
   `crop:61:0.122,0.49,0.589,0.729` (u3l6; rows below are blank, no caption).
3. **Book error, PDF 54 (table ٣-٢)**: added the missing `callout` note (origin added) after the
   table on the mislabelled electrode `MnO_{2}/Mn^{3+}` (the half-reaction gives Mn²⁺), as the
   brief requires for errors in the book (u3l3, +1 block).
4. **Added question u3l3-g03** (fill): both blanks accepted both salts, so "KCl … KCl" was
   graded correct. Rewritten with one blank for the salt (either accepted) and one for what the
   bridge lets through («الأيونات»).
5. **Added question u3l7-g10** (order): the middle steps (dip the fork / connect it / connect
   the silver anode) could be done in any order, so the key was not the only defensible order.
   Rewritten as 4 stages with a strict order: clean → set up the cell → pass the current
   (Ag⁺ reduced on the fork) → the fork is coated with silver.

Also corrected in these notes: the «PH7» item (only one row of the book prints «PH7») and the
two crop values above.

Counts after verification: blocks 268 in the lessons + 1 opener = 269; figures 13; book
questions 28; added questions 72 (unchanged).

Still uncertain (unchanged from the converter's notes): the probably missing word on PDF 46
(«كما أن عناصر أدنى العناصر السالبية الكهربية»), transcribed as printed; the dashed
porous-partition symbol on PDF 52 is a short broken slash in the book, written «(¦)»; the
assumption-based model answers of u3-r08 (no definition of «القطب» in the book) and u3l6-q04
(Cl₂ at the anode for CuCl₂).


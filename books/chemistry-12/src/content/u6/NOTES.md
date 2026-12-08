# Unit 6 — extraction notes (الكيمياء الحيوية, PDF pages 106–124, printed 104–122)

One agent converted the whole unit: `unit.json`, lessons `l1`–`l6`, `review.json`, this file and
`SCENES.md`. All page numbers below are PDF indexes.

## Files and lessons

| Lesson | Title | PDF pages | Blocks top-level (incl. nested) | Figures | Book Qs | Added Qs |
|---|---|---|---|---|---|---|
| u6l1 | مقدمة عن الكيمياء الحيوية والمواد الأساسية التي يحتاجها الإنسان | 107–108 | 10 (10) | 1 (fig 6-1) | 1 | 8 |
| u6l2 | الكربوهيدرات | 108–114 | 65 (66) | 6 (figs 6-2, 6-3 + 4 structure/equation drawings) | 4 | 10 |
| u6l3 | البروتينات | 114–117 | 22 (24) | 4 (fig 6-4 + 3 equation drawings) | 2 | 8 |
| u6l4 | الليبيدات | 117–120 | 36 (36) | 3 (fig 6-5 + 2 equation drawings) + table 6-1 | 0 | 10 |
| u6l5 | الفيتامينات | 120–121 | 9 (9) | 0 + table 6-2 | 0 | 8 |
| u6l6 | الأنزيمات | 121–122 | 12 (12) | 1 (fig 6-6) | 0 | 8 |
| review.json | تقويم الوحدة | 123–124 | — | (Q6 uses a crop of the four structures) | 21 | — |

Totals: 154 top-level blocks (157 including blocks nested in the two worked examples), 15 figure
images in the lessons + the unit opening photo, 2 tables, 2 worked examples («مثال» p.110 and
p.116, complete), 5 activities (أنشطة ٦-١ … ٦-٥), 4 `scene3d` placeholders, **28 book questions**
(7 in-text questions in the lessons + 21 in the review), **52 added questions** (6–10 per lesson,
mixed mcq / truefalse / fill / numeric / match / order / open).

* **No merges or splits.** Ids and order follow the stubs.
* **Lesson page ranges were extended** to where the content really ends (the stub ranges stopped one
  page early): u6l2 108–113 → **108–114** (polysaccharides, starch and activity 6-4 are on p.114);
  u6l3 114–116 → **114–117** (the red-box question on three glycines, the tri-/polypeptide paragraph,
  the protein note and activity 6-5 are at the top of p.117); u6l4 117–119 → **117–120** (reactions on
  the double bond: hydrogenation, iodination, rancidity are on p.120); u6l5 120 → **120–121** (vitamin
  types and table 6-2 are on p.121). u6l1 107–108 and u6l6 121–122 unchanged. Unit stays 106–124.
* `unit.json`: `titleEn` «Biochemistry» (printed on p.106), the 13 objectives verbatim (without the
  lead-in «نتوقَّع منك بعد الانتهاء من دراسة هذه الوحدة أن تكون قادراً على أن:» and without numbers),
  `image` and one unit `blocks` image = the opening photo (no printed caption, so only `alt`). No
  `intro`: p.106 has no introductory text; the introduction «مقدمة عن الكيمياء الحيوية» on p.107 is
  the start of lesson u6l1.
* Validation: `python3 tools/qbook.py validate books/chemistry-12/src --source --partial` → 0 errors;
  the only u6 warnings are the four "scene not written yet" placeholders.

## Hidden text recovered (activities 6-1 and 6-2, p.112)

On p.112 the two activity boxes «نشاط (٦–١)» and «نشاط (٦–٢)» are printed as solid **black**
rectangles. The PDF text layer still contains their text (black on black, in the book's legacy Arabic
font encoding). I decoded the glyph codes by hand:

* نشاط (٦–١): «اكشف عن وجود السكر في البول.»
* نشاط (٦–٢): «ميِّز عملياً بين الجلوكوز والفركتوز.»

Both agree with objectives 11 and 12 and with the style of activities 6-3 … 6-5. A student looking at
the printed page sees only black boxes.

## Activities: suggested procedures added

The book gives only the title of each activity (the procedures are presumably in the lab manual).
After each activity I added a short `callout` `tip` (`origin: "added"`, titled «طريقة مقترحة
لإجراء النشاط») with the standard school test: Fehling's solution for glucose in urine (6-1), bromine
water / Seliwanoff for glucose vs fructose (6-2), Fehling for maltose vs sucrose (6-3), iodine for
starch (6-4), heat-coagulation with acetic acid or biuret for albumin in urine (6-5). The review asks
for exactly these tests (Q4 أ، ب), and the book never explains them.

## Obvious typos corrected (printed text otherwise kept)

* p.110 «(Stractural Formula)» → «(Structural Formula)»; p.110 question «للجولوكوز» → «للجلوكوز».
* p.116 «مجموعة أمين (NH-)» → «($-NH_{2}$)» (subscript 2 missing in print; the figure right below
  shows NH₂). p.116 «كربون الفا» → «كربون ألفا».
* p.109 «أذ أن» → «إذ أن». p.118 «الدهونوالزيوت» → «الدهون والزيوت».
* p.120 heading «رابعاً: الفيتامينا» → «رابعاً: الفيتامينات».
* p.106 objectives: the number «١٠» is printed twice (no «١١»); objectives are stored without numbers.
* Spellings of names kept as printed: «ألآنين / الألآنين», «أيسوليوسين», «اسباراجين», «الأنيولين»,
  and both «الإنزيمات» and «الأنزيمات» (the book uses both). Review Q2 (جـ) prints «الآنين»; kept.

## Scientific problems in the book and how they were handled

* **Fructose + HIO₄ (p.111–112, and review Q2 أ):** the printed equation (fructose
  $\xrightarrow{HIO_4,\ 4[O]}$ glycolic acid + tartaric acid + H₂O + HI) is atom-balanced
  (C₆H₁₂O₆ + HIO₄ → C₂H₄O₃ + C₄H₆O₆ + H₂O + HI; corrected in verification, the converter first called
  it unbalanced), but these two products are the classic result of strong oxidation such as concentrated HNO₃; periodic
  acid cleaves every C–C bond between carbons bearing OH/C=O and gives mainly formic acid and
  formaldehyde (+ CO₂). The printed equation is kept (as the image) and an added `callout` note
  explains this; the review answer gives the book's equation and repeats the remark in its explanation.
* **Definition of lipids (p.117):** «الليبيدات عبارة عن إستر مكوَّن من … الجليسرول مع ثلاثة جزيئات من
  حمض دهني» describes triglycerides (fats and oils), while the same paragraph says some lipids form
  hormones (steroids are not glycerol esters). Kept; added a short note callout.
* **Glucose redox scheme (p.111):** drawn with $(H-C-OH)_4$ for all four middle carbons, a condensed
  form (C3 of glucose is HO–C–H). It is an image; no change, not flagged in the lesson.
* **Objective 4** mentions «الصيغ التركيبية للسكريات … الثلاثية» (trisaccharides); the unit never
  treats trisaccharides. Objective kept verbatim.
* «يستطيع جسم الإنسان أن ينتج (١٢) نوعاً … أما الثمانية أنواع الأخرى» (12 non-essential + 8 essential)
  is the classic adult count; kept without comment. Vitamin C «مانع للتسمم» and «الزبيب الأسود» kept as
  printed.

## Book questions answered with an assumption

* **u6l3-q01** (p.116, «من الشكل (٦–٤) استخرج الحموض الأمينية الأساسية وغير الأساسية»): the book
  never lists which amino acids are essential. The answer uses the standard list of eight essential
  amino acids: isoleucine, leucine and phenylalanine are essential; alanine, asparagine and tyrosine
  are non-essential (tyrosine is sometimes called conditionally essential).
* **u6l2-q01** (C₃ monosaccharide): `fill`, accepted answers C3H6O3 / (CH2O)3.
* **u6-r02a, u6-r02e** use the book's fructose/HIO₄ equation (balanced, but questionable products) — see above.
* **u6-r04a** (albumin in urine), **u6-r04b** (glucose vs sucrose), **u6-r04c** (fats vs oils): the
  book does not describe the tests; answers use heat coagulation / biuret, Fehling's solution, and
  physical state + saturation + iodine decolourisation (all consistent with the unit's content).
* **u6-r06** (which molecule is an amino acid): the four structures are drawn in the book with Latin
  labels a)–d); the question shows a crop of them (`crop:124:0.4,0.37,0.71,0.745`) and the choices are
  the same molecules in condensed formulas with `shuffle: false`. Answer (b) = alanine.
* All numeric answers (molar masses 342, 146, 256, 189 g/mol; 22 g CO₂ from 31 g H₂CO₃;
  3.6 × 10⁷ molecules per minute; 49 water molecules for 50 residues; 10 H in a C₅ sugar) were
  computed in Python with C = 12, H = 1, N = 14, O = 16.

## Figures

Auto boxes used as-is: p109-2 (fig 6-2), p110-1 (glucose/fructose open ⇄ ring), p111-3 (glucose
oxidation/reduction), p112-1 (fructose + HIO₄), p112-3 (fig 6-3, lactose), p113-1 (sucrose
formation), p116-3 (peptide bond), p116-4 (example glycine + alanine),
p118-1 (fig 6-5, palmitic and linolenic acids — checked: 16 C and 18 C with three C=C), p118-2
(triglyceride formation), p119-1 (hydrolysis), p122-1 (fig 6-6, lock and key).

Manual crops:

* unit photo `crop:106:0.122,0.193,0.874,0.392` — auto box p106-2 included the top of the «الأهداف» panel.
* fig 6-1 `crop:107:0.118,0.318,0.877,0.826` — not detected automatically (p107-1/p107-2 are the
  heading and the red question box).
* fig 6-4 `crop:115:0.118,0.42,0.879,0.864` — auto box p115-1 caught a diacritic of the caption;
  this crop keeps the bottom line of the figure frame and stops above the caption (set in verification).
* acetic acid → glycine `crop:116:0.12,0.231,0.878,0.361` — the padded auto box p116-2 caught the
  descenders of the text line above (set in verification).
* review Q6 structures `crop:124:0.4,0.37,0.71,0.745` (no auto box on p.124).

Auto boxes not used (not figures): p106-1 (title banner), p107-1, p108-1, p114-2, p117-4, p120-2
(section headings), p107-2, p111-1, p116-1, p117-1 (red question boxes), p109-1, p111-2, p113-2,
p117-2 (notes / note + activity), p112-2, p114-1, p117-3 (activity boxes), p108-2 (heading «أولاً:
الكربوهيدرات»), p118-3 (table 6-1, transcribed as a `table`), p121-1 (table 6-2, transcribed),
p121-2 (heading «الأنزيمات»), p123-1 (review heading), p120-1 (a fragment of the hydrogenation
equation; both p.120 equations are written in QMath instead).

## Equations

* Written in QMath: $(C_{n}H_{2n}O_{n})$, $(CH_{2}O)_{n}$, $(C_{6}H_{10}O_{5})_{n}$, the starch
  hydrolysis chain (Arabic words, RTL, arrows mirror as printed), hydrogenation and iodination on p.120
  (with `\overset`/`\underset` for the H and I atoms, `dir: ltr`), $H_{2}CO_{3(aq)}
  \xrightarrow{\text{أنزيم}} H_{2}O_{(l)} + CO_{2(g)}$ and the starch → glucose enzyme scheme on p.122.
* Structural drawings (sugars, amino acids, peptide bond, triglyceride, hydrolysis) are book images.
  Two condensed-formula equations were added (`origin: "added"`, captioned «المعادلة نفسها بالصيغ
  المختصرة»): glycine + alanine → glycylalanine (inside the p.116 example's solution) and glycerol +
  3 RCOOH → triglyceride + 3 H₂O (p.118).
* Large numbers «٦٠٠٬٠٠٠» and «١٨٬٠٠٠» are written with the Arabic thousands separator (the print
  uses a comma-like mark).

## Not done / limitations

* Scenes are proposals only (`SCENES.md`); the four `scene3d` blocks point to files not yet written.
* No text was illegible in this unit.

## Verification

Independent check of the whole unit (PDF 106–124) by a second agent, following
`books/VERIFY_BRIEF.md`.

**What was checked**

* Every page image 106–124 next to `unit.json`, `l1`–`l6` and `review.json`: headings, paragraphs,
  lists, notes, activities, both tables, the two worked examples, all 13 objectives. Doubtful spots
  zoomed at 300 dpi (objective 1, the bottom of fig 6-4, the top of the p.116 glycine drawing).
  An automatic word check (OCR words of each page against all text in the unit's files) found no
  missing sentence.
* Hidden text of activities 6-1 and 6-2 (p.112, black boxes): re-decoded from the PDF text layer
  (font ALBAYAN, legacy glyph encoding, visual order). It does read «اكشف عن وجود السكر في البول.»
  and «ميِّز عملياً بين الجلوكوز والفركتوز.» as the converter wrote.
* Every chemical formula and equation symbol by symbol (all are LTR Latin or RTL Arabic schemes with
  arrows written logically); every `fig:`/`crop:` reference rendered with PyMuPDF and looked at.
* All 80 questions (7 in-text book questions, 21 review questions, 52 added): keys, true/false values
  and corrections, fill accept lists, numeric values; every number recomputed in Python: molar masses
  342 (disaccharide), 146 (Gly-Ala), 189 (Gly₃), 256 (palmitic acid), 62/44 g/mol → 22 g CO₂ from
  31 g H₂CO₃, 600 000 × 60 = 3.6 × 10⁷, 50 − 1 = 49 water molecules, (CH₂O)₅ → 10 H, Gly₃ =
  C₆H₁₁N₃O₄, and the atom balance of the book's fructose/HIO₄ equation.
* `scene3d` placeholders (p.110, 116, 118, 122) sit right after the content they illustrate; the four
  proposals are concrete (objects, formulas, sliders, readouts, tours with the book's numbers).

**Corrections**

* p.117 (u6l3-q02, model answer): the JSON had `\rightarrow` with a single backslash, i.e. a
  carriage-return control character followed by «ightarrow»; the tripeptide equation would have shown
  garbage. Fixed to `\\rightarrow`.
* p.123 (u6-r02a, model answer): `\xrightarrow[4[O]]{HIO_{4}}` — the QMath parser ends the optional
  argument at the first `]`, so the arrow would have shown «4[O» below and «]» above. Now
  `\xrightarrow[{4[O]}]{HIO_{4}}`.
* p.123 (u6-r02e, explanation): an inline `$\xrightarrow{…}$` between Arabic words is laid out LTR
  and would point back to the reactant in the RTL sentence; rewritten with the plain «←» used
  elsewhere in the unit.
* p.112 (u6l2 added note) and p.123 (u6-r02a explanation): the converter called the book's
  fructose + HIO₄ equation «unbalanced». It is atom-balanced: C₆H₁₂O₆ + HIO₄ → C₂H₄O₃ (glycolic) +
  C₄H₆O₆ (tartaric) + H₂O + HI (one HIO₄ supplies the 4[O] and becomes HI). Both texts now say so;
  the remark about the products (typical of HNO₃ oxidation; periodate gives mainly HCOOH + HCHO) is
  kept. The section above was corrected too.
* p.107 (u6l1-q01, model answer): removed «كما يرتبط بها علم الفيزياء عن طريق الكيمياء الفيزيائية»;
  in fig 6-1 physical chemistry receives arrows from physics and chemistry but has no link to
  biochemistry.
* Questions whose stem image *was* the answer: u6l2-q02 (structural formulas, fig p110-1), u6-r02a
  (fig p112-1), u6-r02c (p116-4), u6-r02d (p119-1), u6-r02e (p111-3), u6-r02f (p113-1) — «بيّن
  بالمعادلات …» showed the printed equation next to the question. The `image` was removed; the model
  answers already give the equations in QMath. Questions that need their figure (u6l1-q01, u6l2-q03,
  q04, u6l3-q01, u6-r06) keep it.
* Fill accept lists: u6l1-g03 dropped the too-loose «الكائنات», added «الكائن الحي» and «الطاقة
  والمادة»; u6l2-q01 added «C₃H₆O₃» and «(CH₂O)₃» with Unicode subscripts; u6l4-g06 added «محلول
  اليود» and «I₂».
* u6l2-g08 (added mcq, starch + iodine): the distractor «بنفسجي فاتح» is close to the real
  blue-violet colour; replaced by «أخضر» so only «أزرق» is defensible.
* Figures: p.116 acetic acid → glycine drawing now `crop:116:0.12,0.231,0.878,0.361` (the padded auto
  box p116-2 showed the descenders of the line above); fig 6-4 now `crop:115:0.118,0.42,0.879,0.864`
  (keeps the bottom frame line, still stops above the caption's diacritics).
* SCENES.md, scene 4: the book's fig 6-6 makes the enzyme the *key* and the molecule the *lock*,
  the proposed scene draws the enzyme with a notch; a sentence explains this and tour step 1 now
  states the book's analogy.

**Checked and found correct** (no change): all paragraph text, both tables, objectives, the
glucose/fructose structures and ring alt texts, the hydrogenation and iodination equations, the
starch-hydrolysis and enzyme schemes (RTL arrows written logically), lesson page ranges, the
converter's typo fixes, all mcq keys, true/false values, match/order keys and numeric answers.

**Still uncertain**

* u6l3-q01 relies on the standard list of eight essential amino acids (not given in the book);
  tyrosine is classed non-essential (conditionally essential in some sources).
* Review Q4 answers (albumin test, glucose vs sucrose, fats vs oils) and the suggested activity
  procedures use standard school tests the book never describes.
* The p.111 glucose redox scheme prints (H–C–OH)₄ for C2–C5 (a condensed drawing); left as an image.

# Unit 8 — extraction notes (صناعات كيميائية في خدمة الإنسان, PDF pages 140–168)

## Files and lessons

| Lesson | Title | PDF pages (task) | PDF pages (written) | Blocks | Image blocks | Book Qs | Generated Qs |
|---|---|---|---|---|---|---|---|
| u8l1 | صناعات كيميائية في مجال الزراعة: الأسمدة والمخصبات | 141–144 | 141–144 | 19 | 1 (fig ٨-١) + table ٨-١ | 1 | 9 |
| u8l2 | صناعة الأسمدة النيتروجينية | 145–148 | **145–149** | 52 | 2 (urea equation, fig ٨-٢) | 2 | 10 |
| u8l3 | صناعات كيميائية لمكافحة الحشرات الضارة | 149–151 | **149–152** | 30 | 5 | 0 | 9 |
| u8l4 | مبيدات حديثة غير ضارة بالبيئة والإنسان | 152–152 | **152–153** | 6 | 0 | 0 | 8 |
| u8l5 | صناعات كيميائية في مجال الكساء | 153–158 | **153–159** | 50 | 8 (figs ٨-٣ … ٨-٦ + 4 equation drawings) | 2 | 10 |
| u8l6 | الصناعات الكيميائية للمواد الاستهلاكية | 159–166 | 159–166 | 68 | 13 (figs ٨-٧ … ٨-٩ + 10 structure/equation drawings) | 0 | 10 |
| unit.json | opener (p140) + intro (p141) | 140–141 | 140–141 | 1 | 1 (opening photos) | — | — |
| review.json | تقويم الوحدة | 167–168 | 167–168 | — | — | 24 | — |

Totals: **226 blocks** (all top-level; no nested blocks), **30 image blocks** (all 9 numbered
figures ٨-١ … ٨-٩, the opening photos, and 20 unnumbered equation / structural-formula drawings),
1 table (٨-١, 18 rows), 26 equation blocks (QMath versions of the printed equations, next to the
cropped drawings), 2 activities, 4 `scene3d` placeholders, **29 book questions** (5 in lessons +
24 in the review), **56 generated questions**.

* **No merges or splits.** Lesson ids and titles are unchanged. Only the page ranges were widened,
  because the task ranges cut sections that continue on the next page:
  * u8l2 ends on p149: «صناعة الأسمدة غير الأساسية (الدقيقة)» (with its «استخدم الجدول (٨-١)…» question
    and note) is at the top of p149, before the insecticide heading.
  * u8l3 ends on p152: «٢ – مركبات الفسفور» (trichlorfon, parathion/paraoxon) is printed on p152,
    above «مبيدات حديثة غير ضارة…».
  * u8l4 ends on p153: «الأضرار الناجمة عن استخدام الأسمدة والمبيدات» is the first paragraph of p153.
  * u8l5 ends on p159: the last Dacron paragraph, figs ٨-٥ and ٨-٦ and the science–technology note
    are at the top of p159, above «الصناعات الكيميائية للمواد الاستهلاكية».
* `unit.json`: `titleEn` "Chemical Industries Serving Humanity"; the 13 printed objectives verbatim
  (the lead-in «نتوقَّع منك بعد الانتهاء من دراسة هذه الوحدة أن تكون قادراً على أن:» is not repeated);
  `intro` = the three introduction paragraphs under the unit-title banner on p141; `image` and the
  opener `blocks` image = `fig:p140-2` (both photos: fabric shop, farmer spraying trees). The lesson
  list keeps the includes and now also carries each lesson's `id` and `title`.
* Validation: `python3 tools/qbook.py validate books/chemistry-12/src --source --partial` → 0 errors;
  the only u8 warnings are the 4 "scene not written yet (partial mode)" placeholders.

## Notation decisions

* All chemical formulas and equations are left-to-right QMath with Latin symbols, read from the page
  and `figures.json` (`Ca(H_{2}PO_{4})_{2}`, `CaF_{2} \cdot 3Ca_{3}(PO_{4})_{2}`, `-COO^{-}Na^{+}`).
  Arrow conditions in Arabic use `\xrightarrow[\text{ضغط}]{\Delta}`, `\xrightarrow{\text{ضوء}}`,
  `\xrightarrow[\text{مركز}]{H_{2}SO_{4}}`; every equation block whose `tex` contains Arabic has
  `"dir": "ltr"`. Arabic names of reactants/products (printed under the formulas) are in the
  equation `caption`.
* Structural drawings (benzene rings, chair cyclohexane, epoxide, branched formulas) are kept as
  cropped images; a condensed QMath equation follows each one (e.g. DDT
  `2C_{6}H_{5}Cl + Cl_{3}C-CHO \xrightarrow[-H_{2}O]{H_{2}SO_{4}} (ClC_{6}H_{4})_{2}CH-CCl_{3}`, ethylene
  oxide as `C_{2}H_{4}O`). The tristearin equation is condensed to
  `(CH_{3}(CH_{2})_{16}COO)_{3}C_{3}H_{5} + 3NaOH \longrightarrow 3CH_{3}(CH_{2})_{16}COO^{-}Na^{+} + C_{3}H_{5}(OH)_{3}`.
* The two expanded soap-molecule drawings (p160, p161) and fig ٨-٨ are images only (no QMath; they are
  labelled diagrams, not equations).
* In table ٨-١ the class (أولية، ثانوية…) is written only on the first row of each group, as the
  book's merged cells; element symbols are plain text so single-letter symbols are not italic.
* Digits: Arabic-Indic in Arabic text as printed (٨-١، ١٩٣٩م), Western inside math.
* The p142 note «لاحظ المزارعون… فما السبب في ذلك؟» is kept as a callout and also turned into the book
  question u8l1-q01 (check block after it). «كيف يتمكَّن الصابون من إزالة الأوساخ؟» (p160) is a section
  heading in the book, not an exercise (it is answered by the text that follows, and review Q6 asks it).

## Figures and crops

All figures are included. Auto boxes used as-is: p140-2 (opening photos), p145-1 (urea equation),
p148-1 (fig ٨-٢, width 0.6), p150-1 (DDT), p151-2 (BHC equation), p156-2 (nylon
equation), p157-1 (fig ٨-٤), p157-2 (ester equation), p158-1 (terephthalic acid + glycol), p159-1
(fig ٨-٥), p159-2 (fig ٨-٦), p159-4 (fig ٨-٧), p160-2 (condensed soap molecule), p162-1 (alkylbenzene
sulfonate), p163-2 (nonionic detergent), p164-2 (shampoo amide), p165-1 (styrene, width 0.25),
p166-1 (fig ٨-٩), p166-2 (oil oxidation).

Manual crops (the auto box was missing, merged with text, or split one drawing):

* fig ٨-١ classification chart `crop:144:0.119,0.284,0.877,0.773`
* BHC chair `crop:151:0.127,0.565,0.459,0.677`
* trichlorfon equation `crop:152:0.123,0.310,0.873,0.431`; parathion / paraoxon `crop:152:0.123,0.566,0.873,0.701`
* fig ٨-٣ nylon rope `crop:156:0.118,0.068,0.413,0.294` (verification: the auto box p156-1 took in
  the top of the caption)
* Dacron formula `crop:158:0.122,0.555,0.875,0.600`
* saponification `crop:160:0.123,0.198,0.874,0.314`; expanded soap chain `crop:161:0.123,0.070,0.874,0.200`;
  fig ٨-٨ micelle `crop:161:0.123,0.204,0.483,0.331`
* lauryl sulfate route `crop:162:0.123,0.519,0.876,0.644`; cationic detergent `crop:163:0.123,0.136,0.875,0.378`

Auto boxes that are not figures (note panels / headings) and were ignored: p141-1, p141-2, p146-1,
p146-2, p147-1, p148-2, p151-1, p154-1 (the Qur'an verse panel, transcribed as text), p159-3,
p161-2, p164-1. All crops were rendered and checked on contact sheets.

## Errors found in the book and how they were handled

* **Mica formula (p147)** printed `[KH_{2}Al_{3}(Si_{3}O_{8})_{3}]` (9 Si). Kept as printed and followed by an
  added correction callout (`origin: "added"`): muscovite is `KAl_{2}(AlSi_{3}O_{10})(OH)_{2}` =
  `KH_{2}Al_{3}(SiO_{4})_{3}`.
* **Detergent head groups (p162)**: «مجموعة الكبريتات $-OSO_{3}^{2-}$، ومجموعة الكبريتيت $-SO_{3}^{2-}$… ومجموعة
  الأمونيوم $(-NH_{4}^{+})$». Kept as printed, followed by an added correction callout: the alkyl sulfate
  and sulfonate groups carry −1 (`R-OSO_{3}^{-}`, `R-SO_{3}^{-}`, as in the book's own equations
  `-SO_{3}^{-}Na^{+}`), the 2− charge belongs to the free sulfate/sulfite ions, and the cationic head is
  normally a quaternary ammonium group (`-N^{+}(CH_{3})_{3}`, as in the book's own p163 equation).
  The name «الكبريتيت» for the sulfonate group is also kept as printed.
* **«النوكسافين» (p151)** is a typo for «التوكسافين» (toxaphene); written «التوكسافين».
* **Objective 8 (p140)** printed «تصِّف»; written «تصنِّف».
* **Names (p154–155)**: «أرنست بيفان» Arnest Bevan (the chemist was Edward John Bevan) and «والايس كاروذرس»
  Wallace Carother (Carothers) are kept exactly as printed; not corrected in the text.
* **Styrene and butadiene (p165)** are called «بوليمرات»; they are monomers (the paint binder is their
  copolymer). Kept as printed; no callout (the sentence is still understandable as "polymer-forming
  materials"). Same paragraph: «بولي ڤينيل أسيتات» is followed by the monomer formula
  `CH_{2}=CH-O-CO-CH_{3}` (vinyl acetate); kept as printed.
* **p162 note** «…التي تُحضَّر في سلفونات ألكيل البنزين» («في» probably for «من»); kept as printed.
* **BHC «تسع هيئات فراغية» (p151)** is correct when the chiral α-isomer is counted as two enantiomers
  (8 diastereomers + 1) — checked by enumeration; kept, explained in SCENES.md.
* **Review numbering (p167–168)**: there is no question 11 (the list goes ١٠ → ١٢); the printed numbers
  are kept in the ids and refs (`u8-r10a…e`, `u8-r12a…g`). Question ٩ has the parts أ، ب، جـ، هـ (no د);
  ids `u8-r09a…d` with refs giving the printed letters.
* **Review Q9 (هـ)** asks about «أكاسيد الرصاص», while the lesson (p165) names lead carbonate, hydroxide
  and sulfate. Answered with the lesson's reason (toxicity of lead compounds) and the difference noted
  in the explanation.

## Book questions answered with an assumption

* u8l2-q01 (fig ٨-٢): read directly from the bag (6-12-12 → N 6 %, P₂O₅ 12 %, K₂O 12 %).
* u8l2-q02: the micronutrients are the fourth class of table ٨-١ (B, Cl, Cu, Fe, Mn, Mo, Na, V, Zn);
  the example compounds are the ones printed in the table.
* u8l5-q01: "right" and "left" refer to the printed (left-to-right) formula
  `HO-CO-C_{6}H_{4}-CO-O-CH_{2}-CH_{2}-OH`: right end = alcoholic hydroxyl (-CH₂-OH), left end = carboxyl.
* Review Q10: the first three equations have a single missing formula/coefficient → `fill`
  (r10a asks for `3H2` and the coefficient `2` of NH₃); the last two need a whole product → `open`.
* u8-r12g (nylon 66): the book writes `+ xH_{2}O`; the model answer gives the balanced `2nH_{2}O`
  (≈ 2n − 1 for a finite chain) and says so.
* All equations in answers were checked for atom balance in Python; all numbers (% N in urea 46.67,
  NH₄NO₃ 35; 66 kg (NH₄)₂SO₄ from 17 kg NH₃; BHC 291 g/mol; DDT 50.07 % Cl; nylon repeat unit
  226 g/mol; 44 g ethyl acetate from 30 g acetic acid; 120 g NaOH for 890 g tristearin) were computed
  in Python with the integer atomic masses.

## Added content (`origin: "added"`)

* 2 correction callouts (mica; detergent head-group charges).
* 1 explanatory callout after Activity (٨-١) «حضِّر بوليمر»: the book's activity box has only the title
  and an empty frame; the callout describes the usual nylon-rope demonstration that fig ٨-٣ shows
  (hexamethylenediamine in water + adipoyl chloride in an organic solvent, teacher-only, fume hood).
  Activity (٨-٢) is only «قم بتحضير الصابون في المعمل.» and was transcribed as printed.
* 1 equation: the Dacron repeat unit `[-CO-C_{6}H_{4}-CO-O-CH_{2}-CH_{2}-O-]_{n}` after the cropped formula.
* 4 `scene3d` placeholders (see SCENES.md): u8-npk-code (u8l2 p148), u8-bhc-isomers (u8l3 p151),
  u8-nylon66 (u8l5 p156), u8-soap-micelle (u8l6 p161).

## Uncertain / not done

* Nothing illegible. The OCR was only a typing aid; every page image of 140–168 was read, and the
  final text was cross-checked line by line against the OCR (all non-formula lines matched).
* Fine print inside the drawings (e.g. «جزء كاره للماء» labels, «حمض الأديبيك» under the nylon equation)
  is described in `alt` text and captions rather than transcribed separately.
* The urea route is given both as the cropped drawing and as a QMath equation with the intermediate
  `[H_{2}N-COO^{-}NH_{4}^{+}]` (ammonium carbamate) written on one line.

## Verification

Independent check of the whole unit (PDF 140–168, all six lessons, `unit.json`, `review.json`,
SCENES.md) against the page images, with 250–300 dpi crops where unsure.

**What was checked**

* Every page 140–168 was read next to the JSON. Completeness and wording were also checked
  mechanically in both directions with a word-level diff against the OCR of each page. No
  paragraph, note box, table row, equation, figure, activity or question is missing, and no
  JSON-only words remain that are not OCR misreads or added text. The 300 dpi spot checks were the
  mica formula (p147, confirmed as printed `KH_{2}Al_{3}(Si_{3}O_{8})_{3}`), objective 8 (p140,
  «تصِّف» confirmed), «البيوتادين» (p165) and the detergent head groups (p162).
* All years and figures in the text (١٨٧٤، ١٩٣٩، ١٨٩٢، ١٩١٣، ١٩٢٨، ١٩٣٥، ١٩٣٠، ١٩٤٦، ١٩٧٧، ٦٠٠ سنة،
  ٨٠٠٬٠٠٠ and ٢٠٬٠٠٠ و.ك.ذ، ١٦–٢٠٪ and ٤٠–٥٠٪ P₂O₅، ٩٠٪، ٤٪، ٨ and ٤ كجم، ١٨ and ٩ عناصر، ٥٧ and ١٧ ذرة
  كربون) and all 18 rows of table ٨-١ match the pages.
* Every QMath equation in the lessons and the answers (26 reactions) was checked atom by atom in
  Python, and all are balanced. Every number was recomputed with the book's integer atomic masses:
  urea 46.67 % N, NH₄NO₃ 35 % N, 66 kg (NH₄)₂SO₄, BHC 291, DDT 354.5 and 50.07 % Cl, nylon-66 repeat
  unit 226, 44 g ethyl acetate, tristearin 890 and 120 g NaOH. The SCENES numbers are also correct
  (918 g sodium stearate, 92 g glycerol, P₂O₅→P 0.437, K₂O→K 0.830, KCl 63.1 % K₂O, a mix of
  12.9/26.1/19.0 kg, M = 226n + 18). The BHC isomer table in SCENES.md was confirmed by enumeration:
  8 diastereomers and 9 stereoisomers, with only α (aaeeee) chiral.
* All 29 book questions are present (5 in the lessons and 24 in the review: Q1–8, Q9 أ/ب/جـ/هـ, Q10
  × 5, Q12 أ–ز). Each has `source.kind: "book"`, a `page` and a `ref`. All 56 added questions were
  checked for a single defensible answer, agreement with the book, their keys, accept lists and
  tolerances.
* Every `fig:`/`crop:` reference was rendered and inspected. The figure gaps to adjacent text were
  also measured from the PDF text layer.
* Notation: the unit has no RTL relations or arrows. The chemistry is left-to-right throughout, and
  every equation block with Arabic text carries `"dir": "ltr"`.

**Corrections made**

* Notation (review Q10, p167): in `u8-r10a`, `u8-r10b` and `u8-r10c` the `____` blanks sat between
  separate inline-math pieces of one left-to-right equation, so in the RTL stem the pieces (and the
  reaction arrow) would display in reversed order. Each equation is now one math run with a dotted
  gap (`\ldots\ldots`), followed by a separate Arabic line holding the blank(s). In `u8-r10d` and
  `u8-r10e` the trailing dots, which sat outside the math, were moved inside it. `u8-r10e` also
  gets the printed equation as its image (`crop:167:0.115,0.840,0.850,0.896`, the ethylene oxide
  ring drawing) and a short gloss of $C_{2}H_{4}O$.
* Figure (p156): fig ٨-٣ `fig:p156-1` took in the top of its caption (only 6.7 pt below the photo
  frame, less than the build padding). It was replaced by `crop:156:0.118,0.068,0.413,0.294`.
* Added questions:
  * `u8l6-g04` (order) listed «تتحد الأجزاء الكارهة…» and «تتجه الأجزاء المحبة…» as two
    successive steps, but the book says they happen at the same time («بينما»), so two orders were
    correct. It was rewritten as dirt → soap attaches and orients → emulsion → removal.
  * `u8l6-g05` (fill) had two interchangeable blanks (الكالسيوم / الماغنيسيوم, each accepting both,
    so «الكالسيوم» twice was graded correct). It now has one blank, «الماء العسر».
  * `u8l5-g10` model answer claimed that rayon was developed *because* viscose does not keep the body
    warm; the book only says demand fell. The answer now says that, and mentions Godard's rayon only
    as what came later.
* Answers: an `explanation` was added to the 20 `open` questions that lacked one (`u8l1-g08`,
  `u8l3-g07`, `u8l4-g07`, `u8l5-g10`, `u8l6-g10`, and review `u8-r01`…`r09c`, `r12a`, `r12c`, `r12f`,
  `r12g`). The explanations of `r12c` and `r12g` give the atom balance. `u8-r10a` accepts more
  spellings of 3H₂ (with and without `(g)` and spaces).
* SCENES.md (soap micelle, tour step 2): the step said «مثال الكتاب» for the 890 g / 120 g numbers,
  but the book has no numeric soap example. It now cites the book's saponification equation and
  says that the masses come from the added question `u8l6-g02`.

No errors were found in the lesson text, the table, the lesson equations, the book-question answers
or the numeric keys.

**Still uncertain / left as is**

* The QMath line under the nylon-66 drawing (p156) writes one repeat unit
  `[-CO-(CH_{2})_{4}-CO-NH-(CH_{2})_{6}-NH-]_{n}`, while the printed bracket holds two repeat units
  (the image above it shows the printed form). This is chemically equivalent and was kept.
* «كيف يتمكَّن الصابون من إزالة الأوساخ؟» (p160) stays a heading (the text below answers it, and
  review Q6 asks it). The lesson-1 sentence that runs from list item ٢ (p143) into the first
  paragraph of p144 stays split, as printed across the page break.
* The book errors and kept names listed above (mica, detergent head groups, Bevan/Carothers,
  styrene/butadiene called polymers, the Q9 «أكاسيد الرصاص» wording, the missing Q11) were confirmed
  on the page and kept as handled by the converter.

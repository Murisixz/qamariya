# Unit 9 — extraction notes (الكيمياء والبيئة, PDF pages 169–185; glossary PDF 186–189)

## Files and lessons

| Lesson | Title | PDF pages | Blocks | Figures | Book Qs | Added Qs |
|---|---|---|---|---|---|---|
| u9l1 | مفهوم البيئة والتلوث والملوثات | 170–171 | 11 (2 added) | 1 (fig ٩-١) | 0 | 8 |
| u9l2 | ملوثات الهواء | 171–179 | 86 (5 added) | 4 (figs ٩-٢ … ٩-٥) | 0 | 10 |
| u9l3 | ملوثات الماء | 180–181 | 12 | 0 | 0 | 8 |
| u9l4 | ملوثات التربة | 181–182 | 5 | 0 | 1 (نشاط ٩-١) | 7 |
| u9l5 | الحلول المقترحة للحد من تلوث البيئة | 182–184 | 21 (3 added) | 0 | 3 (فسِّر ذلك…، نشاط ٩-٢ ×2) | 9 |
| review.json | تقويم الوحدة | 185 | — | — | 20 | — |
| unit.json | opener | 169 | 1 (opening photo) | 1 | — | — |

Totals: 135 lesson blocks (+1 unit opener image), 6 figures (5 numbered book figures + the
unit opening photo), 37 equation blocks (35 printed + the 2 equations of fig. ٩-١), 2 activities, 4 `scene3d` placeholders, 24 book
questions (4 in lessons + 20 review parts), 42 added questions (mcq 11, truefalse 7, fill 5,
numeric 7, match 5, order 3, open 4). Glossary: 108 entries (PDF 186–189).

* **Lesson pages adjusted (no merge/split):** the stubs said u9l3 = 180–180 and u9l4 = 181–181,
  but the water-pollution text continues on PDF 181 (المترسبات، تلوث المياه الجوفية، ملوثات المياه
  الجوفية) and the soil-pollution list plus نشاط (٩-١) continue on PDF 182. I set
  u9l3 `pages` = [180, 181] and u9l4 `pages` = [181, 182]. Lesson ids and the unit lesson list are
  unchanged.
* Lesson headings follow the book: «ملوثات المياه» (the TOC/lesson title says «ملوثات الماء»).
* `unit.json`: `titleEn` «Chemistry and the environment» as printed on PDF 169; 9 objectives
  verbatim (lead-in «نتوقَّع منك بعد الانتهاء من دراسة هذه الوحدة أن تكون قادراً على أن:» not
  repeated); no intro text in the book, so `intro` omitted; `image` and one opener image block =
  the opening picture (crop, no printed caption, alt text only).
* Added blocks (`origin: "added"`): in u9l1 the two equations printed inside fig. ٩-١
  (photosynthesis / respiration) as equation blocks; 4 note callouts (see "errors"; the fourth was added during verification); 4 scene
  placeholders.
* Validation: `python3 tools/qbook.py validate books/chemistry-12/src --source --partial` →
  0 errors; the only u9 warnings are the 4 expected «scene not written yet» placeholders.

## Figures

* fig. ٩-١ `fig:p170-2`, fig. ٩-٣ `fig:p176-1`, fig. ٩-٤ `fig:p178-1`, fig. ٩-٥ `fig:p179-1`:
  auto boxes are good (checked by rendering).
* fig. ٩-٢: the auto box `p173-1` included the top half of the caption → manual
  `crop:173:0.12,0.24,0.88,0.614` (checked).
* Opening photo: `p169-2` included the top of the «الأهداف» panel → manual
  `crop:169:0.121,0.196,0.879,0.507` (checked).
* Skipped false positives / decorations: `p169-1` (title banner), `p170-1`, `p180-1`, `p181-1`
  (heading panels), `p182-1`, `p184-1` (نشاط / heading panels). PDF 190 (periodic table), 191
  («تم بحمد الله»), 192–193 (book-evaluation questionnaire), 194 (logo), 195 (back cover) are
  outside the unit and are not glossary content; not converted.

## Notation decisions

* Chemical equations are LTR QMath exactly as printed, state symbols merged into the last
  subscript (`H_{18(l)}`, `O_{2(g)}`, `C_{(s)}`), «Energy» / «heat» / «Heat» as printed
  (`\text{Energy}` where it is a reactant; `\xrightarrow{\text{Energy}}`, `\xrightarrow{\Delta}`,
  `\xrightarrow{\text{heat}}`, `\xrightarrow{\text{عوامل حفازة}}` over arrows).
* Arabic labels printed under formulas («أكسيد النيتريك»، «ثاني أكسيد النيتروجين»، «(أكسجين حر)»،
  «(هيدروكربون)»، «(فوق اكسيد الهيدروجين)») are kept with `\underset{\text{…}}{…}` and the block
  has `"dir": "ltr"`. Labels printed beside equations («– احتراق الفحم»، «حمض الكبريتيت» …) are the
  equation `caption`.
* Lists of formulas inside Arabic sentences (e.g. «(SO₂، CO، CO₂، NO₂)») are written in the
  book's right-to-left reading order (checked against the parenthesis mirroring on the page).
* Numbers were checked against the PDF text layer (legacy font, digits decoded): CO₂ «٠٫٠٣٥٪»,
  S in coal «٦٪», N₂ «٧٨٪», NOx «(٥١٪)» from coal and «(١٤٪)» from vehicle exhaust, rain pH «٥٫٦»,
  thermal pollution «١٥°م», primary treatment «٦٠٪». Decimal mark written «٫».
* Mercury ion charges kept as printed: `Hg_{2}^{+2}`, `Hg^{+2}`, `CH_{3}Hg^{+}`.

## Errors and problems in the book (kept as printed)

1. **p.177 (PDF), hydroxyl radical printed as an ion:** «O + H₂O → 2OH⁻» and
   «RH + O₂ + OH⁻ → RO₂ + H₂O» are atom-balanced but not charge-balanced; the species is the
   neutral radical OH•. Kept as printed; added a `note` callout with the correct radical
   equations. The next equation «RO₂ + NO → (aldehyde & Ketones) + NO₂ + H₂O₂» is schematic and
   unbalanced (said in the same callout).
2. **p.179 (PDF), text cut off:** the smog paragraph ends «…وحرقة العيون ويثير» at the bottom of
   the page and PDF 180 starts the next section; the end of the sentence is missing from the
   book. Transcribed with «…» and an added `note` callout giving the likely meaning
   (respiratory irritation).
3. **p.183 (PDF):** «والهيدروكربونات غير المحترقة فتتأكسد لتعطي ثاني أكسيد الكربون وثاني أكسيد
   الكبريت وماء» — hydrocarbons cannot give SO₂ (it comes from sulfur impurities in the fuel).
   Kept; added a `note` callout.
4. **p.182 (PDF), desulfurisation with CaO:** «2S + 2CaO → 2CaS + O₂» is atom-balanced but is a
   strong simplification (modern refineries remove sulfur as H₂S by hydrotreating). Kept as
   printed (it is the book's method and the review asks for it, r06d); a `note` callout was added
   during verification (the reaction is strongly endothermic, ΔH ≈ +305 kJ, and does not occur
   as written; CaO + H₂S → CaS + H₂O is the realistic capture step).
5. Every printed equation was checked for atom balance with a script: all are balanced except
   the schematic aldehyde/ketone equation (and the two OH⁻ equations are not charge-balanced, item 1).
6. Obvious typos corrected silently in the text: «مكتضة» → «مكتظة» (p.171), «ثابته» → «ثابتة»
   (p.172), «هيدروكسيدالألومينيوم» → «هيدروكسيد الألومينيوم» (p.179), objective 5 «الامثلة» →
   «الأمثلة», objective 6 «الأضرر» → «الأضرار»; heading «Smong» → «Smog» (p.179; the book itself
   writes «(Smog)» later on the same page). Grammatical slips kept as printed: «(اللذان
   يساهمان…)» (p.175), «مسبباً بله عقلي» (p.180), «وقد يحدث تلفاً» (p.181), «الموجودة» after
   «هيدروكسيد الألومينيوم» (p.179).
7. The CO₂ share «٠٫٠٣٥٪» is the book's (older) value; today it is about 0.042 %. Not flagged in
   the text; the greenhouse scene uses the book's value.

## Book questions answered with an assumption

* Review 1(أ) «وضِّح المقصود بالتلوث»: the book never defines التلوث explicitly; the model answer
  is built from «مفهوم التلوث» and the definition of الملوثات (said in the explanation).
* Review 6(ب) «الاحتراق غير التام للجازولين»: answered with the book's equation
  C₈H₁₈ + 12O₂ → 7CO₂ + CO + 9H₂O; the explanation notes that other balanced ratios are possible.
* «فسِّر ذلك في ضوء دراستك للكيمياء النووية» (fusion instead of fission, PDF 183) and the two
  activities (نشاط ٩-١ report on pesticide misuse in Yemen; نشاط ٩-٢ report + proposed solutions)
  are open tasks; the model answers are outlines / key points (the pesticide answer mentions
  local practice such as spraying qat and vegetables shortly before harvest).
* All review items are `open` (explain/discuss/write equations); every numeric added question
  was computed in Python (atomic masses given in the stem: C 12, H 1, O 16, S 32, Ca 40).

## Glossary (duty) — `content/glossary.json`

* 108 entries in book order from PDF 186 (26), 187 (28), 188 (28), 189 (26); `page` = PDF page of
  the glossary page. Arabic copied as printed (including «اللاكتينيدات», «مركب دي.دي.تي.»,
  «مركب (BHC)»). No definitions are printed, so no `definition` fields; no `lesson` links.
* The English column was read from `figures.json` and asserted equal to it by script. Obvious
  English misspellings were corrected in `en` (printed → used): Lanthanids → Lanthanides,
  Actanids → Actinides, Temporature → Temperature, Heat of Condenzation → Heat of Condensation,
  Isotops → Isotopes, Nuclear Fussion → Nuclear Fusion, Catalystic Cracking → Catalytic Cracking,
  Pelution → Pollution, ( IUPAC ) → IUPAC, Hoffman Degradation → Hofmann Degradation,
  Stractural Formula → Structural Formula, Protines → Proteins, Enzimes → Enzymes,
  Co-enzime → Co-enzyme, Vitamines → Vitamins, Dichloro-Diphenyle-Trichloroethane →
  Dichloro-Diphenyl-Trichloroethane. Kept as printed (unusual but not misspelt): Exothermal /
  Endothermal Reactions, Half Reaction Cell, Potash Fertilizations, Trichlorophon, Nylons Poly
  Amides, Petroleum Oil.

## Not done / limitations

* Scenes are proposals only (`SCENES.md`, 4 scenes); the `scenes/*.json` files are not written.
* The model physics in the greenhouse, acid-rain and smog scene proposals is illustrative
  (stated as such in SCENES.md), not from the book.

## Verification

Independent check (second agent) of every page PDF 169–195 against the files: unit.json, l1–l5,
review.json, glossary.json, SCENES.md.

**What was checked**

* Every page image (150 dpi) read next to the lesson JSON, paragraph by paragraph and list item by
  list item; doubtful numbers zoomed at 200 dpi from the PDF (NOx shares «(٥١٪)» coal and «(١٤٪)»
  petroleum on PDF 174–175 confirmed). All headings, paragraphs, lists, equations (with captions and
  Arabic labels), figures with captions, the two activities, the «فسِّر ذلك» question and all 7
  review questions (20 parts) are present and in book order. No missing content found.
* Every equation (35 printed + 2 from fig. ٩-١, plus every inline equation in questions and answers)
  re-checked symbol by symbol against the page and for atom/charge balance with a script: all
  balanced except the ones the book prints wrongly (OH⁻ pair, schematic aldehyde equation), which
  already carry a note callout.
* Formula lists inside Arabic sentences (p.171, 178) checked for right-to-left order; no mirrored
  relation symbols exist in this unit (only reaction arrows, all LTR).
* All 7 numeric answers recomputed in Python (180 g, 12.5 mol, 704 g, 120 kg, 10^2.6 ≈ 398, 112 g,
  200 mg/L): all correct. Every mcq key, truefalse value/correction, fill accept list, match and
  order key and every model answer of the 24 book questions re-read against the text: correct.
* Figures: all six references rendered with pymupdf (crop:169, fig:p170-2, crop:173, fig:p176-1,
  fig:p178-1, fig:p179-1): each shows the whole figure with its labels and no caption or body text.
* Glossary: 108 entries compared with PDF 186–189 (26 + 28 + 28 + 26) and with figures.json `english`;
  only the 16 documented spelling corrections differ. PDF 190–195 confirmed non-glossary (periodic
  table, closing page, questionnaire, logo, back cover).
* SCENES.md: model numbers recomputed (greenhouse Ts = 14.7 °C at 350 ppm, 17.6 °C at 700 ppm;
  acid-rain pH 3.30 / 3.00 / 3.12, ≈ 50 mg CaCO₃ per litre at pH 3; smog O₃ 0.31 → 0.114 ppm).

**Corrections made**

1. Notation (PDF 170, 183): the three equations with Arabic text over the arrow
   (`\xrightarrow{\text{ضوء}}`, two × `\xrightarrow{\text{عوامل حفازة}}`) got `"dir": "ltr"`, as the
   brief requires for LTR equations containing Arabic words.
2. Notation (PDF 172, 173, review 6(ب)): bare `heat` / `Heat` in equations written as
   `\text{heat}` / `\text{Heat}`, consistent with `\text{Energy}` elsewhere.
3. Transcription (PDF 172): the leading list dash «– » removed from the four equation captions
   («احتراق الفحم» …); it is a list marker, not part of the label.
4. Notation (review 1(ج), 7(أ) explanations): bare «CO2» written as `$CO_{2}$`.
5. Missing content / book error (PDF 182): added a `note` callout after the desulfurisation
   equations: «2S + 2CaO → 2CaS + O₂» is balanced but strongly endothermic (ΔH ≈ +305 kJ from
   ΔHf CaO −635.1, CaS −482.4 kJ/mol) and does not occur as written; the realistic step is
   CaO + H₂S → CaS + H₂O after hydrotreating. Review 6(د) explanation now points to it.
6. Added question u9l2-g05: accept lists extended with «حامض الكبريتيت» / «حامض الكبريتيك».
7. Added question u9l5-g05: explanation no longer claims the tertiary treatment is «مكلفة» (not in
   the book); it now lists the book's methods.
8. SCENES.md, catalytic converter tour step 3: the text now matches the readouts (at 95 %
   efficiency 1.9 mol SO₂ captured, ≈ 106 g CaO used; 112 g is the complete-capture value).

**Still uncertain**

* PDF 174–175: the NOx shares «(٥١٪)» for coal and «(١٤٪)» for petroleum are read as printed
  (legacy-font digits); the source of these figures is not given in the book.
* PDF 179: the end of the smog sentence after «ويثير» is missing from the printed book; the added
  note gives the likely meaning only.
* The book's NO₂ is listed among primary pollutants (p.171); the added questions follow the book.

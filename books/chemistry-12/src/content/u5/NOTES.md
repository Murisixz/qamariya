# Unit 5: extraction notes for «مركبات النيتروجين العضوية»

**Scope.** Book chemistry-12, unit range PDF 93–105 (printed 91–103; printed = PDF − 2). Every `page`
value in the JSON files is a PDF page index. One agent did the whole unit: `unit.json`, lessons
`l1`–`l4`, `review.json`, this file and `SCENES.md`. Every page image of the range was read; unclear
places were checked in 300 dpi crops of the PDF.

## Lessons written

| id | title | PDF pages (stub) | PDF pages (written) | why the range changed |
|---|---|---|---|---|
| u5l1 | الأمينات | 94–96 | **94–97** | the top of PDF 97 still belongs to amines: «ثانياً: مع مشتقات الحموض» (amines + acid chlorides, amines + HNO₂) and «استخدام الأمينات وأهميتها» (nylon). The lesson ends before the banner «ثانياً: الأميدات» |
| u5l2 | الأميدات | 97–98 | **97–99** | the end of the Hofmann paragraph, reaction ٢ «التحلل بالماء» and reaction ٣ «بنزع الماء» (with the tautomer drawing) are at the top of PDF 99 |
| u5l3 | النيتريلات | 99 | 99 | none (only the banner, one sentence and two equations) |
| u5l4 | الحموض الأمينية | 99–104 | 99–104 | none |
| review | تقويم الوحدة | — | 105 | none |

No lessons were merged or split; ids, titles and the lesson list in `unit.json` are unchanged. u5l3 is
very short in the book (6 blocks), but it is a separate «ثالثاً» section in the book, so I kept it.

**`unit.json`:**
- `titleEn` "Organic Nitrogen Compounds" (printed on PDF 93).
- All 10 objectives from PDF 93, without the lead-in and numbers. Objective ٥ is printed «تُسمِّي الأمينات
  والإميدات والأحماض الأمينية»: the typo «الإميدات» was corrected to «الأميدات».
- `intro`: the two opening paragraphs of PDF 94 («يوجد النيتروجين في كثير من المركبات العضوية …» and
  «وتتكوَّن أصناف لا حصر لها …»), joined with a line break.
- `image` and the first unit block: the opener panel of five structures (aniline, pyridine,
  cyclopentylamine, nicotinamide, benzamide), `crop:93:0.123,0.196,0.874,0.490` (no printed caption, so
  only `alt`).
- Two more unit blocks (PDF 94): «وسنتعرض هنا لدراسة بعض هذه المركبات، وهي:» and the list «الأمينات /
  الأميدات / النيتريلات والحموض الأمينية».

## Counts

* **Blocks (top level):** unit 3, l1 36, l2 26, l3 6, l4 69 = **140**. By type: 61 paragraph, 26 image,
  20 heading, 15 equation, 9 callout, 5 scene3d, 2 list, 1 definition, 1 table. Nested blocks inside
  model answers are not counted.
* **Figures:** **26 image blocks** (1 in `unit.json`, 6 in l1, 6 in l2, 2 in l3, 11 in l4), all manual
  `crop:` references: the auto-detected boxes on these pages only catch fragments (single rings) or the
  heading banners. The book has no numbered figures or printed captions in this unit; every image is a
  structural formula or a reaction drawing with its own labels, described fully in `alt`. In addition the
  review uses 6 small crops of the Q6 structures (PDF 105) and 5 crops (acetamide, urea, nicotinamide from
  PDF 97, acetanilide from PDF 98, glycine from PDF 101) inside Q7 model answers.
* **Tables:** 1 (the eight essential amino acids, Arabic + English, PDF 102).
* **Book questions: 34.**
  * 4 in-text questions in the lessons:
    * u5l2-q01 (box PDF 98: «لماذا الأمينات الثالثية لا يحضر منها الأميدات؟»)
    * u5l4-q01 (PDF 101: «لاحظ الاختلاف بين تركيب الحمضين، وقارن ذلك بتعريف الحمض الأميني»)
    * u5l4-q02 and u5l4-q03 (box PDF 103: effect of litmus on mono-amino di-carboxylic and on di-amino
      di-carboxylic acids), written as `mcq`.
    The boxes also stay in the lesson text as `think` callouts.
  * 30 in `review.json` from the 11 numbered review questions: 1 a–c, 2 a–b, 3, 4 a–b, 5, 6 a–f, 7 a–i, 8, 9,
    10 a–c, 11. Every review question has a `lesson` link (l1 11, l2 11, l4 8). Types: 25 open, 5 fill.
* **Added questions: 36.** l1 10, l2 9, l3 7, l4 10. Types: mcq 13, truefalse 7, fill 5, numeric 7, match 3,
  open 1 (counted over the four lessons, without the 4 book questions). Every number was computed in
  Python (atomic masses C 12, H 1, N 14, O 16, Cl 35.5): nitrobenzene 123 → aniline 93 (12.3 g → 9.3 g);
  1,6-diaminohexane 116; benzamide 121 → aniline 9.3 g; urea 60; acetamide 59 → acetonitrile 41
  (5.9 g → 4.1 g); glycine 75 → 0.1 mol N₂ = 2.24 L; alanine 89.
* **Equations balanced in Python** (atoms, and charge where relevant): every equation used in the lessons,
  notes and model answers, including the Hofmann equation in the note (C₆H₅CONH₂ + Br₂ + 4NaOH →
  C₆H₅NH₂ + Na₂CO₃ + 2NaBr + 2H₂O) and the copper glycinate equation with 2H⁺.
* **Scenes:** 5 placeholders: `scenes/u5-amine-classes.json` (u5l1, p. 94), `scenes/u5-amide-formation.json`
  (u5l2, p. 97), `scenes/u5-nitrile-dehydration.json` (u5l3, p. 99), `scenes/u5-amino-acid-families.json`
  (u5l4, p. 102), `scenes/u5-zwitterion.json` (u5l4, p. 103). Details in `SCENES.md`.

## How the book elements were encoded

* Linear reaction equations (amine salts, acid chloride, HNO₂, glycine reactions) are `equation` blocks in
  QMath; the Arabic labels printed under the formulas went into the equation `caption`.
* Equations with drawn structures (benzene rings, vertical C=O bonds, the tautomer loop, the red bond-breaking
  slashes on PDF 95, copper glycinate) are cropped images with a full `alt` that also gives the condensed
  formulas.
* The amide functional group printed with the O above the C is written `-\overset{O}{\overset{\parallel}{C}}-NH_{2}`
  inside the two paragraphs of PDF 97–98 (nested `\overset`; check the rendering in the app).
* Numbered items that are followed by equations («١ – تحضر الأمينات …», «٢ – …») are paragraphs that start
  with the number, so that each equation stays under its item. The four physical properties of amines are a
  numbered `list`.
* Book bold phrases (e.g. «أولاً: مع محاليل الحموض:», «تفاعل الاختزال (خسف هوفمان)», «التحلُّل بالماء»)
  are `**bold**`; the five classes of amino acids are level-3 headings.

## Figures that could not be cropped perfectly

* **Hofmann equation (PDF 98, bottom):** the «O» of C=O is on the same line as the end of the paragraph
  text, so no rectangle can contain the drawing without the text. I wrote it as an equation:
  `C_{6}H_{5}-CO-NH_{2} \xrightarrow{OBr^{-}} C_{6}H_{5}-NH_{2}` with a caption saying the book draws the
  benzene ring.
* **Copper glycinate (PDF 104):** the heading «رابعاً: الخاصية الأمفوتيرية» begins right under the second
  glycine and the label «جلايسين نحاسيك», so the drawing is split into two images: left side (two
  glycines + Cu^II) and right side (arrow, complex, + H₂, label). A tiny tanween dot of the heading remains in
  the bottom-right corner of the right image.
* **Tautomer (PDF 99):** the crop starts a little below the top of the magenta loop to keep the descenders
  of the line «المزيج (Tautomer) الأقل ثباتاً» out.
* **Ba(OH)₂ decarboxylation (PDF 104)** and **nitrobenzene reduction (PDF 95):** each crop contains one tiny
  diacritic mark from the neighbouring text line (cannot be excluded without cutting the formula).

## Errors found in the book and how they were handled

All printed text was kept; an `origin: "added"` note callout follows each real error.

1. **PDF 98–99, «تفاعل الاختزال (خسف هوفمان)»:** the Hofmann degradation/rearrangement is not a reduction;
   the carbonyl carbon leaves as CO₂ (carbonate). It is done in practice with Br₂ + NaOH. Note added with the
   balanced equation.
2. **PDF 99, acid hydrolysis of acetanilide:** the product is printed «C₆H₅NH₃» without a charge; it is
   the anilinium ion C₆H₅NH₃⁺. Note added.
3. **PDF 102, label under the indole structure:** printed «فينيل الآنين تريبتوفان»; the structure is
   tryptophan only. Note added. (The English name in the essential-amino-acid list is printed
   «Tryptophane»; kept as printed.)
4. **PDF 104, copper glycinate:** the by-product is printed «+ H₂»; correct is 2H⁺ (and two glycines per
   Cu²⁺). Note added with the corrected equation.
5. **PDF 104, amphoteric reaction with HCl:** printed «H₂N–CH₂–COOH + HCl → NH₂–CH₂–COCl + H₂O». HCl does not
   make an acid chloride; it protonates the amino group (glycine hydrochloride Cl⁻ H₃N⁺–CH₂–COOH). The
   equation is kept as printed, followed by a note with the correct one; review Q11 uses the correct equation
   and says why.
6. **PDF 102, «وعددها ثمانية» (essential amino acids):** the classical adult list. Modern references give
   nine (histidine added). Short note added; not counted as an error.

**Typos corrected silently** (obvious, listed here): PDF 98 «وجود ذرة هيدرجين» → «هيدروجين»; PDF 104 nitrous
acid printed «HO –N–O» → `HO-N=O`; objective ٥ «الإميدات» → «الأميدات». In review Q7 the book prints
«أسيتياميد»; the stem says «أسيتاميد (طُبع في الكتاب «أسيتياميد»)».

**Kept as printed** (not errors worth a callout): «هناك عشرين نوعاً» (grammar); «أسيتا أميد» and «أسيتو
نيتريل» (PDF 99 labels); «الكاربوكسيل» beside «الكربوكسيل» (PDF 100); glycine «درجة انصهاره ٢٥٠°م»
(literature values for glycine are about 233–262 °C with decomposition, so 250 °C is acceptable); the
definition «تحتوي على الكربون والهيدروجين والنيتروجين فقط» (a simplification for simple amines); the
odd charge notation in the two-step mechanism on PDF 95 («H₃N⁺–R⁻–X», kept in the image).

The magenta boxes that the book draws around the atoms forming H₂O/N₂ (PDF 97 HNO₂ equation, PDF 104
esterification) are not reproduced in the equation blocks; for the esterification the caption says which
atoms are framed. The boxed amide-formation equation (PDF 97) and the tautomer loop (PDF 99) are images,
so their boxes are kept.

## Book questions answered with an interpretation

* **u5l4-q02 / q03 (litmus):** answered by counting groups: mono-amino di-carboxylic (e.g. glutamic acid)
  is acidic → blue litmus turns red; di-amino di-carboxylic has equal numbers of groups → neutral, no colour
  change (the book's own rule on PDF 103). Written as `mcq`.
* **Review Q4** («تفاعلات الأميدات مع المحاليل القاعدية والمحاليل الحمضية») is read as acid and base
  hydrolysis; split into r04a (acidic) and r04b (basic), with acetamide and the book's acetanilide examples.
* **Review Q6** split into six parts. (a), (b), (d), (e), (f) are `fill` with several accepted spellings
  (e.g. سايكلو بنتيل أمين / أمينو سايكلو البنتان); (c) «R–CHCOOH(NH₂)» is the general formula of an
  α-amino acid, so it is `open`.
* **Review Q7** split into nine `open` parts (أمين أولي، أمين ثالثي، بروبيل أمين، ميثيل أمين،
  أسيتانيليد، أسيتاميد، يوريا، نيكوتيناميد، جلايسين). For «أمين أولي / ثالثي» the answer gives the general
  formula and an example.
* **Review Q10** split into r10a (amine-group reactions), r10b (carboxyl-group reactions) and r10c (the
  reaction of both groups together: copper glycinate), following the book's headings on PDF 103–104.
* **Review Q1(b)** (define amides): the book never prints a formal definition, so the answer combines the
  functional group (PDF 97) and the way amides are derived (PDF 97–98).

## Anything not done

* No `scene` JSON files (only proposals and placeholders, as asked).
* The amine-classes, amide and amino-acid drawings were not redrawn in QMath; they are images with `alt`
  text that gives the condensed formulas.

## Verification (independent verifier)

**Checked:** every page PDF 93–105 against `unit.json`, `l1.json`–`l4.json` and `review.json`, block by block:

* text, headings, the in-text "think" boxes (PDF 98, 101, 103), the essential amino acid table (PDF 102, order 1–8 as printed) and the unit opener (title, titleEn, 10 objectives, intro, opener image and alt);
* all 39 crop references (37 distinct rectangles), each rendered from `page.rect` (the chem CropBox differs from the MediaBox, so crops were rendered and never measured on the view PNGs);
* all scene placeholders (5), checked against `SCENES.md`;
* review coverage: 11 numbered questions → 30 items (Q1 ×3, Q2 ×2, Q4 ×2, Q6 ×6, Q7 ×9, Q10 ×3, the rest ×1).

**Answers recomputed** (Python): all 70 questions (34 book, 36 generated). Molar masses and the stoichiometry of every numeric question:

* nitrobenzene 123 → aniline 93: 12.3 g → 9.3 g;
* hexane-1,6-diamine 116; benzamide 121 → 9.3 g aniline; urea 60;
* acetamide 59 → acetonitrile 41: 5.9 g → 4.1 g;
* glycine 75 → 0.1 mol N₂ = 2.24 L; alanine 89.

The atom and charge balance of every equation in blocks, model answers and explanations was checked with a formula parser. All balance, except schematic arrows (Hofmann `\xrightarrow{OBr^-}`, the R/R′ general equation). The book's HCl + glycine → acid chloride equation balances atomically but is chemically wrong, as the converter's note says. The MCQ/TF keys, fill accept lists, match pairs and model answers were all reread against the book text. No answer errors found.

**Fixes made:**

* `l4.json` PDF 104 Ba(OH)₂ decarboxylation crop: `crop:104:0.174,0.414,0.778,0.490` → `0.174,0.414,0.778,0.4853`. The old crop showed the tanween of «معاً» from the next heading under the arrow; the new bottom edge is set just below the NH₂ subscript, from a pixel row scan.
* `l4.json` PDF 104 copper glycinate (right half) crop: `crop:104:0.416,0.572,0.866,0.684` → `0.416,0.572,0.866,0.6807`. This removes the tanween of «رابعاً» at the bottom right.

**Confirmed as correct:**

* the converter's documented book errors and note callouts: Hofmann is not a reduction; the C₆H₅NH₃⁺ charge; the «فينيل الآنين تريبتوفان» label; copper glycinate +H₂ → 2H⁺; the HCl equation; essential amino acids 8 vs 9;
* the silent typo fixes listed above.

**Not changed:** the two-image split of the copper glycinate equation (the left and right halves are separate crops because the caption and the next heading crowd the drawing). It reads correctly in order.

**Validation:** `python3 tools/qbook.py validate books/chemistry-12/src --source --partial` → 0 errors. The only warnings for u5 are the 5 expected "scene not written yet (partial mode)" warnings.

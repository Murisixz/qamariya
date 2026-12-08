# Unit 4: extraction notes for «الطاقة والتفاعلات النووية»

**Scope.** Book chemistry-12, unit range PDF 71–92 (printed 69–90; printed = PDF − 2). Every `page` value in the JSON files is a PDF page index. My duties were the whole unit: `unit.json`, all seven lessons and `review.json`.

## Lessons written

| id | title | PDF pages (stub) | PDF pages (written) | why the boundary moved |
|---|---|---|---|---|
| u4l1 | اكتشاف النظائر وأنواعها | 73–74 | 72–74 | PDF 72 holds the unit introduction, the sentence «وقبل أن نتعرَّض للتفاعلات النووية…» and table ٤-١ (chemical vs nuclear reactions). The first paragraph became `unit.intro`; the sentence and the table open u4l1 |
| u4l2 | معادلات التفاعلات النووية | 75 | 75 | none |
| u4l3 | طاقة الترابط النووي وعلاقتها بالكتلة المفقودة | 76–77 | 76–77 | none |
| u4l4 | استقرار النواة | 78–80 | 78–80 | none |
| u4l5 | الجسيمات والإشعاعات الصادرة من الأنوية غير المستقرة | 81 | 81–82 | the upper half of PDF 82 belongs here: «وقد تتساءل…» box, fig. ٤-٤, n → p + β⁻ and the positron note with p → n + β⁺. This lesson ends before the heading «التفاعلات النووية» |
| u4l6 | التفاعلات النووية | 82–88 | 82–89 | starts at the heading in the middle of PDF 82. «تطبيقات على التفاعلات الاندماجية» (the H-bomb) and fig. ٤-٩ are at the top of PDF 89 |
| u4l7 | الوقاية من خطر التلوث الإشعاعي | 89–90 | 89–90 | starts at the banner in the middle of PDF 89 |
| review | تقويم الوحدة | 91–92 | 91–92 | none |

No lessons were merged or split. The ids, the titles and the lesson list in `unit.json` are unchanged.

**`unit.json`:**
- `titleEn` "Nuclear Reactions and Energy".
- All 11 objectives, verbatim from PDF 71.
- `intro`: the first paragraph of PDF 72, «لعلَّك لاحظت … «الكيمياء النووية».», not repeated in u4l1.
- `image` and one opener image block, `crop:71:0.121,0.2,0.873,0.487`. It shows the sun, four H nuclei fusing «تفاعل اندماجي» to He, and «4H → He + 2β». u4l6 refers back to it with «انظر الشكل في بداية الوحدة».
- The banner heading «الطاقة والتفاعلات النووية» on PDF 72 repeats the unit title, so it is not reproduced.

## Counts

* **Blocks (top level):** l1 23, l2 10, l3 29, l4 23, l5 14, l6 75, l7 9 = **183**. With the 1 opener block in `unit.json` the total is **184**. Nested blocks (example solutions, callout bodies) are not counted.
* **Figures:** 9 lesson figures (٤-١ … ٤-٩) plus the opener = **10** image blocks.
  * l1: fig. ٤-١
  * l4: figs. ٤-٢ and ٤-٣
  * l5: fig. ٤-٤
  * l6: figs. ٤-٥ … ٤-٩
* **Tables:**
  * ٤-١ (chemical vs nuclear reactions, 8 rows, l1)
  * ٤-٢ (α, β, γ: symbol, charge, ionising power, speed, penetration; l5)
  * One extra table inside the explanation of u4l6-q01 (changes in Z and A). This one is not a book table.
* **Book questions: 40.**
  * 7 in-text questions:
    * u4l2: q01 and q02 («حاول تطبيق القوانين السابقة», one per equation)
    * u4l3: q01 («ماذا تلاحظ…»)
    * u4l5: q01 («وقد تتساءل…»)
    * u4l6: q01 (changes table) and q02 (the sun's energy)
    * u4l7: q01 (نشاط ٤-١ research)
  * 33 in `review.json`, from the 12 numbered review questions split into parts: 1 a–f, 2 a–e, 3 a–f, 4 a–f, 5, 6 a–b, 7, 8 a–b, 9, 10, 11, 12.
  * Every review question has a `lesson` link.
  * The boxed in-text questions also stay in the lesson text as `think` callouts.
* **Added questions: 65.** By lesson: l1 10, l2 9, l3 9, l4 10, l5 9, l6 10, l7 8.
  * Types: mcq, truefalse with corrections, fill, numeric, match, order, open.
  * Every numeric answer was computed in Python before writing, for example:
    * Ne 20.1973
    * He mass defect 0.030379 u, 4.54×10⁻¹² J, 7.075 MeV/nucleon
    * Li-7 defect 0.04213 u
    * Fe-56 8.791
    * O-16 7.974
    * Pb-206 n/p 1.512
    * the half-life items: 10 g and 11 430 years
    * the inverse-square items: 20 and 10
    * Pu-239 fission x = 3
    * review 8b x = 6
    * review 11: 35.5
* **Activities:** نشاط (٤-١) «قضية للبحث» (PDF 90). It is the only activity in the unit.
* **Scene proposals:** 5 (see SCENES.md), each with a `scene3d` placeholder:
  * `u4-mass-spectrometer` (l1, p74)
  * `u4-binding-energy-curve` (l4, p78)
  * `u4-belt-of-stability` (l4, p80)
  * `u4-half-life` (l6, p84)
  * `u4-chain-reaction` (l6, p86)
* **Validation:** `python3 tools/qbook.py validate books/chemistry-12/src --source --partial` gives 0 errors. The only u4 warnings are the five expected "scene not written yet (partial mode)" lines.

## Figure crops

| figure | ref | remark |
|---|---|---|
| opener | `crop:71:0.121,0.2,0.873,0.487` | sun and the fusion diagram; no caption in the book |
| ٤-١ mass spectrometer | `fig:p073-2` | auto box is good |
| ٤-٢ binding-energy curve | `crop:78:0.12,0.538,0.876,0.884` | manual crop, because the auto boxes on PDF 78 are the formula box and the heading |
| ٤-٣ belt of stability | `fig:p080-1` | shown at width 0.6 |
| ٤-٤ penetrating power | `fig:p082-1` | shown at width 0.7 |
| ٤-٥ chain reaction | `fig:p086-1` | the book prints the caption **inside** the figure frame (bottom-left box), so the crop contains it. The caption is repeated as the block caption |
| ٤-٦ nuclear reactor | `crop:87:0.12,0.247,0.876,0.571` | manual crop that stops above the printed caption |
| ٤-٧ bone scan | `crop:87:0.12,0.601,0.447,0.834` | manual crop, width 0.5 |
| ٤-٨ radiotherapy | `fig:p088-1` | width 0.6 |
| ٤-٩ H-bomb | `fig:p089-1` | width 0.5 |

Boxes that are not figures and were ignored: heading banners, formula boxes, the note/definition/question boxes and tables. These are p072-1, p073-1, p074-1/2/3, p075-1, p076-1/2, p077-1/2, p078-1/2, p079-1, p081-1/2, p082-2/3, p083-1, p085-1, p089-2, p090-1 and p091-1. p072-2 is table ٤-١, which is transcribed as a table.

## Notation choices

* **Nuclide symbols.** The book prints the atomic number at the lower left and the mass number at the upper **right**, as in ${}_{92}U^{235}$.
  * Following the brief, every nuclide uses the standard pre-script form `{}^{A}_{Z}X`.
  * Particles:
    * β⁻ = `{}^{0}_{-1}\beta`
    * β⁺ = `{}^{0}_{+1}\beta`
    * n = `{}^{1}_{0}n`
    * electron = `{}^{0}_{-1}e`
* **Proton symbol.** The proton is printed as lowercase `p` on PDF 82 and as capital `P` on PDF 84–85 (`{}^{1}_{1}P`). It is kept as printed in each place.
* **Equation direction.** Equations with Arabic words were given `dir: "ltr"` so the chemical equation keeps its left-to-right order. Examples: «بطيء/Slow», «سريع/rapid», «مشع», «طاقة», «حرارة عالية جداً», «بوزيترون».
* **Inline math with Arabic.** Inline math cannot take a direction, so it never mixes Arabic words with a nuclear equation.
  * Review 4b: the book's «(سريع rapid)» under the neutron became `(\text{rapid})` inside the math, plus «(النيوترون سريع)» in the text after it.
  * The review 4 blanks: the book's dotted gaps «………» are drawn as `\square` inside the equation, and the fill blank asks «ما الذي يُكتب مكان □ ؟».
* **Alpha symbol.** The book prints the alpha symbol with the proportionality glyph «∝», for example «(ألفا ∝)» on PDF 80 and «جسيم ألفا ( ∝ )» on PDF 83. It is written as `\alpha` everywhere.

## Errors and oddities in the book, and how I handled them

1. **PDF 73, Bainbridge's date.** The book gives «بين بردج Bain Bridge» and the year **١٩٢٣م**. Kenneth Bainbridge built his precision mass spectrometer in 1932–33. The text is kept as printed, with an added note callout (`origin: "added"`) that gives the correct name and date.
2. **PDF 76, helium mass.** The "actual mass" 4.00260 u is the mass of the helium **atom**, not the nucleus (the nucleus is ≈ 4.00151 u). The book adds the 2 electrons to the sum of the parts, so its calculation is consistent. I kept the book's calculation (sum 4.032979, defect 0.030379) and explained this in an added note.
3. **PDF 78, missing «١٠».** The denominator of the MeV conversion is printed «١٫٦٠٢١٧٧ × ⁻¹³» with no «١٠». It is written as $١٫٦٠٢١٧٧ \times ١٠^{-١٣}$. The results 28.3 MeV and 7.075 MeV/nucleon were checked: 4.54×10⁻¹² / 1.602177×10⁻¹³ = 28.34.
4. **PDF 88, spelling.** «تريتيريوم» (tritium) is misspelt; corrected to «تريتيوم».
5. **PDF 90, spelling.** «إرتداء» was corrected to «ارتداء».
6. **PDF 83, electron capture wording.** The heading «جـ – التحوُّل النووي المصحوب باكتساب جسيم بيتا» calls electron capture "gaining a beta particle". The text and equations show capture of an orbital electron `{}^{0}_{-1}e`. The wording is kept as printed, and the question explanations speak of «الأسر الإلكتروني».
7. **PDF 86, fission products differ.** Fig. ٤-٥ draws the first fission as U-235 → Kr-93 + Ba-140, while the equation on PDF 85 gives Ba-141 + Kr-92. Both are real fission channels, so both are kept as printed. The chain-reaction scene offers both pairs.
8. **PDF 92, review 1(c) wording.** The review says «متوسط طاقة الربط» while the lessons say «متوسط طاقة الترابط». The review keeps its own wording, and the model answer uses the lesson's term.

## Book questions answered with an assumption

* **Review 2(e)** «الأنوية الواقعة أسفل حزام الاستقرار تميل إلى إطلاق: جسيمات ألفا / جسيمات بيتا / إشعاعات جاما / لاشيء مما سبق».
  * The book (PDF 80) says nuclei below the belt emit **α if heavy**, and a **positron or electron capture if light**. Beta (β⁻) is for nuclei above the belt.
  * Among the choices given, the expected answer is «جسيمات ألفا» (index 0). Note that the positron is also called «أشعة بيتا الموجبة» (PDF 82), which some teachers may accept as «بيتا».
  * The explanation states this.
* **Review 11.** I read the ratio «٣ : ١» in the order the isotopes are printed: Cl-35 first, then Cl-37, right-to-left. The result is (35×3 + 37)/4 = **35.5**, which is choice (د). The other reading would give 36.5, which is not offered, so this reading is confirmed.
* **Review 1(b) «النشاط الإشعاعي».** The unit never states a one-sentence definition. The model answer is composed from u4l5: Becquerel 1896, spontaneous emission of α/β/γ from unstable nuclei, not affected by pressure or temperature.
* **Review 3(f) «تُعدُّ التفاعلات النووية إحدى البدائل المهمة للطاقة».** The model answer uses the book's facts (huge energy from a small mass, E = mc², reactors for electricity and desalination). The comparison with oil and coal is general knowledge, not from the book.
* **u4l7-q01 (نشاط ٤-١)** is an open research task. The model answer lists common radiation-safety measures that are not in the unit (dosimeters, warning signs, no eating, tongs/shielded boxes, emergency plans, staying indoors, potassium iodide, medical checks). It is marked as one acceptable answer among many.
* **u4l6-q01** asks for a table in the student's notebook. The model answer gives the changes for each reaction (أ – هـ), and the explanation holds a 5-row table.

## Anything not done / limitations

* The scenes themselves are not built (only proposals and placeholders, as the brief asks).
* OCR of the equation-heavy pages (PDF 82–85, 92) was unusable. All equations were transcribed from the page images at 150–250 dpi and each was checked for conservation of A and Z, by eye and in Python for the review fill-ins. No illegible text remained.
* The figures' internal labels (e.g. the reactor diagram in ٤-٦ and the chain reaction in ٤-٥) are described in each image's `alt` text and are not transcribed as separate blocks.

## Verification

An independent check of the whole unit (PDF 71–92) against the page images, following `books/VERIFY_BRIEF.md`.

**What was checked**
* **Pages.** Every page image 71–92 was read next to `unit.json`, `l1`–`l7` and `review.json`, paragraph by paragraph. The calculation lines on PDF 76–77 were also checked in 220 dpi crops.
* **OCR comparison.** The OCR word lists were compared with the JSON text in both directions. Nothing was missing: the only OCR words not in the files are the objectives lead-in «نتوقع منك بعد الانتهاء…», the review instructions and OCR noise.
* **Equations.** Every equation was checked symbol by symbol: nuclide A/Z, particles, arrows, labels «بطيء/Slow», «سريع/rapid», «مشع (radioactive)», «حرارة عالية جداً». 31 nuclear equations were checked in Python for conservation of A and Z: those in the lessons, the review and the added questions, plus the three fission pairs drawn in fig. ٤-٥.
* **Tables and objectives.** Tables ٤-١ and ٤-٢, the 11 objectives, `titleEn` and the intro were checked word by word.
* **Figures.** All 10 image references were rendered from the PDF and inspected. Each shows the whole figure with its labels and no body text. Fig. ٤-٥ includes its in-frame caption, which cannot be cut away without losing part of the figure. The `alt` texts match the figures.
* **Questions.**
  * **Book coverage:** the 7 in-text items (PDF 75, 76, 82, 83, 88, 90) and all 12 review questions (33 parts) are present with `page`, `source.ref` and `lesson`. The MCQ choices are in the book's order.
  * **Answers:** all 105 questions (40 book, 65 added) were recomputed in Python. This covers the Ne, Cu, B and Cl atomic masses, the He mass defect and the J and MeV conversions, Li-7, Fe-56, O-16, Pb-206 n/p, the half-life and inverse-square items, and x in the U, Pu and Sr/Xe fissions.
  * **Other checks:** every mcq key, true/false value and correction, fill accept list (against the app's normaliser in `Grading.kt`, which keeps `+`/`-` and drops `^`), numeric tolerance, and match and order key.
* **Printed-page references.** The «ص ٨١», «ص ٨٦» and «ص ٧٨» references in refs and explanations are printed page numbers. They match what the app shows (`pageLabels`).
* **Scenes.** All five placeholders sit next to the content they explain, and SCENES.md was checked for buildability and numbers. The chain-reaction default of 58 % gives k ≈ 1.00. The semi-empirical formula gives 8.73 at Fe-56 and 7.62 at U-235.

**Corrections made**
1. **u4l6-g01 (PDF 83), added question.** The stem contained a literal `\n` (backslash-n) after the inline equation, which the app would show as text. It is now a real line break.
2. **u4l3-g03 (PDF 77), fill.** Added the accept forms «ع²», «c²», «ع×ع», «(سرعة الضوء)²» and «سرعة الضوء مربع». The superscript ² is not normalised away, so «ع²» was rejected before.
3. **u4-r04c (PDF 92), fill.** Added «ثلاث نيوترونات», «ثلاثة نيوترونات سريعة», «3 نيوترونات سريعة» and «3n10» to the accept list.
4. **SCENES.md, binding-energy curve.**
   * The labelled points now really match fig. ٤-٢ (H-2, He-4, Li-7, B-10, O-16, O-18, Fe-56, Kr-84, U-238) plus the text's Si-28, La-138 and U-235. Each has a value.
   * The semi-empirical formula is now used only for A ≥ 24. For A ≤ 20 a spline through real values is used, blended between A = 20 and 24. The formula alone gives 7.0 at C-12 and 7.5 at O-16, which would have left a visible kink.
5. **SCENES.md, belt of stability.**
   * The proposed belt used `n = p` as its lower edge. That would have put Na-22 and Al-26 (n = p) **inside** the belt, while the tour, the book's PDF 83 and the decay buttons treat them as below it.
   * The belt is now drawn from a table of stable n per Z for Z ≤ 30, and from a smooth band for 31–83. The same rule drives the position readout.
   * Fixed answers are given for the presets, including the book's Cl-36 electron-capture example, which has to be forced.
6. **SCENES.md, chain reaction.** The readout offers the fig. ٤-٥ pair Cs-144 + Rb-90, which balances with **2** neutrons, not 3. The neutron count per pair is now stated.

No transcription, notation or figure errors were found in the lesson files. The converter's transcription matches the pages, including all equations and numbers.

**Still uncertain (unchanged, already listed above)**
* **Review 2(e).** «جسيمات ألفا» is kept as the key. «جسيمات بيتا» can be argued for, because the book calls the positron «بيتا الموجبة» and puts +1β below the belt in fig. ٤-٣. But in the book's own sentence (PDF 80), «إطلاق جسيمات (بيتا)» belongs to nuclei *above* the belt.
* **Review 11.** The ratio is read as Cl-35 : Cl-37 = 3 : 1, giving 35.5. This is also the real natural ratio.
* **Book errors kept as printed, with added notes:** Bainbridge's date «١٩٢٣م» (PDF 73) and the «كتلة نواة» 4.00260 u, which is really the atom's mass (PDF 76).
* **PDF 77, minor.** The «∴» printed before the definition box is not reproduced. It carries no content.

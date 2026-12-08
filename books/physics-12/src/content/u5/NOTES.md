# Unit 5 — الفيزياء الذرية (Atomic Physics): conversion notes

PDF pages 116–145. All page numbers below are **PDF page indexes** (printed page = PDF − 2).

## Lessons created

| id | title | pages | notes |
|---|---|---|---|
| u5l1 | نظرية دالتون الذرية ونموذج تومسون | 117–118 | TOC entries «نظرية دالتون الذرية» and «نموذج تومسون» start on the same page and are short, so they are **merged** into one lesson. |
| u5l2 | إثارة العناصر الكيميائية وطيف المصادر الضوئية | 118–121 | «إثارة العناصر الكيميائية» (p118) is only two paragraphs, so it is **merged** with «طيف المصادر الضوئية» (p119). |
| u5l3 | طيف ذرة الهيدروجين | 121–122 | |
| u5l4 | نموذج رذرفورد | 122–124 | The TOC says p123, but the section «عيوب نموذج تومسون» that leads into Rutherford's experiment starts on p122, so the lesson starts there. |
| u5l5 | إشعاع الجسم الأسود | 125–126 | |
| u5l6 | مبدأ بلانك في تكميم الطاقة | 126–127 | |
| u5l7 | نظرية بوهر لذرة الهيدروجين | 127–133 | |
| u5l8 | مخطط مستوى الطاقة | 133–143 | Includes the hydrogen-series derivation, table 1, worked examples 1 and 2, «عيوب نظرية بوهر وظهور نموذج (بوهر - سمرفيلد)» and «حدود إمكانية نظرية بوهر». |
| review | تقويم الوحدة | 144–145 | `review.json` |

The unit opening page (p116) is in `unit.json`: all 6 objectives verbatim, the opening photo
`fig:p116-2`. The two intro paragraphs at the top of p117 are used as the unit `intro` **and**
kept at the start of lesson u5l1 (they open the Dalton text on the same page).

## Counts

* Blocks: 213 in the 8 lessons, counting blocks nested inside callouts and example solutions
  (173 top-level). That includes 47 equation blocks, 1 table, 2 worked examples.
* Figures: 21 image blocks in lessons + 1 unit image = 22 (figures 1–20 of the book; figure 6
  is split into 6أ and 6ب). 15 use `fig:` boxes from figures.json, 6 are `crop:`.
* Book questions: 32 — 3 in-text questions in u5l4 (p123–124: why lead? why only ~0.01°
  deflection from electrons? why not all the mass in the nucleus?) and 29 in `review.json`
  (the 15 review questions, split into parts: Q1 → 3, Q2 → 8 true/false, Q11 → 2,
  Q13 → 3, Q14 → 3).
* Generated questions: 69 (8, 9, 9, 7, 8, 8, 10, 10 per lesson). Every numeric answer was
  computed with Python using the book's constants.
* Added blocks (`origin: "added"`): 6 `scene3d` placeholders, 2 short clarifying notes
  (u5l2 fig. 5ب is an absorption spectrum; u5l7 the constant ى is Coulomb's constant 1/4πε₀).

## Figures that could not be cropped cleanly

* **Fig. 11 (p124)** `crop:124:0.12,0.64,0.60,0.803` — the figure is set inside the text
  column; the crop still contains a few words of the neighbouring body text on its left
  edge (on the image's right side). No tighter rectangle keeps the whole orbit + photon.
* **Fig. 13 (p125)** `crop:125:0.12,0.455,0.515,0.862` — same issue: some text fragments
  of the adjacent paragraph are inside the rectangle.
* **Fig. 12 (p125)**, **Fig. 5 (p120)**, **Fig. 6أ/6ب (p120)** are `crop:` because
  figures.json had no separate box for them; they look clean.
* Decorative boxes in figures.json that are not figures and were ignored: p116-1, p116-3,
  p132-2, p133-1, p135-1, p138-1, p139-1, p140-2, p140-3, p145-1, p145-2. p136-1 is
  table 1, transcribed as a `table` block instead of an image.

## Symbols and transcription choices

* The book's Arabic symbols are kept: طا (energy), نق (radius), ع (speed), ع_ض (speed of
  light), ك_e (electron mass), ى (constant 9×10⁹), ن (quantum number), ن_θ (azimuthal
  number). The book mixes in Latin symbols R_H, h, f, λ, i/f subscripts and e; kept as printed.
* The electron-charge symbol is a stylised glyph that looks like «س» with subscript e; it is
  transcribed as `س_{e}`. **Uncertain** — it could be intended as another letter.
* The book's decimal comma (e.g. ١٣,٦) is written with the Arabic decimal separator «٫».
* The book writes «(fh)» for hf once on p133; written as hf.
* Abjad lettering in review Q2 is printed in the order أ ب جـ د و هـ ي ز (و before هـ, ي
  before ز). Ids follow the printed order (r02a … r02h), refs keep the printed letters.

## Book errors noticed

1. **p136 (and p122):** the "experimental" Rydberg constant is printed
   R_H = ١٠٩٧٤٧٫٥٨ سم⁻¹; the real value is 109 677.58 cm⁻¹ (the book itself uses ١٠٩٦٧٧٫٥٨
   in example 2). Kept as printed in the text.
2. **Example 1 (p139):** 4/(3R_H) = 1.215023×10⁻⁵ cm is printed as «١٢١٥٫٠٥ أنجستروم»; it
   should be 1215.02 Å. Kept as printed in the solution; the example's `answer` says ≈ ١٢١٥ Å.
3. **Example 2 (p141), transition 3→2:** printed «٦٫٦٥٤٧×10⁻⁵ سم»; 36/(5R_H) =
   6.5647×10⁻⁵ cm (digit transposition; the book's own Å value 6564.7 is right).
   **Corrected** to ٦٫٥٦٤٧ in the transcription.
4. **Review Q2(و) (p144):** the ionization energy appears as «(− ٦,١٣)»; this is a
   right-to-left typesetting reversal of −١٣٫٦. Transcribed as (−١٣٫٦).
5. **p123:** the gold foil thickness is printed «١٠⁻³ م» (1 mm). Rutherford's foil was
   about 10⁻⁶–10⁻⁷ m thick; alpha particles could not cross 1 mm of gold. Kept as printed.
6. **Fig. 5ب (p120)** is described in the text as an emission line spectrum of hydrogen, but
   the picture shows dark lines on a continuous background (an absorption spectrum). Kept,
   with an added note.
7. **p130:** ى (9×10⁹ N·m²/C²) is called «ثابت العزل الكهربائي» (dielectric constant /
   permittivity), but its value is Coulomb's constant k = 1/4πε₀. Kept, with an added note.
8. **p129:** the wave nature of the electron is credited to de Broglie in «١٩٢٦م» and he is
   called «المهندس الفرنسي»; de Broglie's hypothesis dates from 1924 and he was a physicist.
   Kept as printed.
9. **p126:** English heading «Quantiziation»; corrected to "Quantization" in `titleEn`.
10. **Example 2 (p141), transition 2→1:** uses 4/(3R_H) with R_H = 109677.58 →
    1.2157×10⁻⁵ cm = 1215.7 Å (correct); note that example 1 gives 1215.05 Å for the same
    line because it uses the theoretical R_H (and the misprint in item 2).

## Equations I am less sure of

* All numbered equations (1)–(15) are clearly printed; none is uncertain.
* Eq. (14) (p136): R_H = 13.6/(ع_ض h) gives cm⁻¹ only if ع_ض is in cm/s (h in eV·s, as the
  book says). The book does not state the unit of ع_ض; transcribed as printed.
* RTL equation layout: the book prints equations right-to-left (left-hand side on the
  right). Every equation was re-read in RTL order, e.g. eq. (15) is
  1/λ = R_H (1/ن_f² − 1/ن_i²).

## Book questions answered with an assumption

* **u5-r01b (6 eV photon):** answered with the Bohr energy levels: the smallest excitation
  from the ground state is 10.2 eV and 6 eV < 13.6 eV, so it is neither absorbed nor emitted.
* **u5-r09, u5-r14c, u5-r15 (drawing questions):** the app cannot check a drawing, so they
  are `open` questions with a model answer describing the diagram (levels, arrows, orbits).
* **u5-r10, u5-r11a/b:** the book does not say which unit to answer in; the stem adds
  «(أعط الجواب بالأنجستروم)» so the numeric check has a unit. Values: 4862.7 Å,
  8205.9 Å, 18756 Å (R_H = 109677.6 cm⁻¹ as given).
* **u5-r12:** R_H = 4/(3 × 1216×10⁻⁸ cm) = 109 649 cm⁻¹ (assumes the longest Lyman line is
  2→1).
* **u5-r13:** n = 5: r₅ = 25 r₁ = 1.32×10⁻⁷ cm, v₅ = 4.4×10⁷ cm/s, E₅ = −0.544 eV.
* **u5-r14:** E_n = −13.6 + 12.75 = −0.85 eV → n = 4; Balmer lines 4→2 (4862.7 Å) and
  3→2 (6564.7 Å).
* **u5-r15:** for n = 4, n_θ = 1, 2, 3, 4 (one circle, three ellipses, b/a = n_θ/n — the
  ratio b/a = n_θ/n is standard Bohr–Sommerfeld theory, not stated in the book).
* Review Q11 and Q13/Q14 were split into separate parts so each can be auto-checked; the
  shared data is repeated in each part's stem.

## Other remarks

* The book's three in-text questions in u5l4 have no answers in the book; the model
  answers are mine.
* Generated questions in u5l3/u5l8 use R_H = ١٠٩٦٧٧٫٦ سم⁻¹ (the review's value), stated
  in each stem.

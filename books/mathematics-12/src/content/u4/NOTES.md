# Unit 4 «القطوع المخروطية»: conversion notes

- **Range:** PDF pages 106–134 (printed 104–132). The whole unit was converted by one agent.
- **Duties:** `review.json`, plus the `unit.json` fields.
- **Validation:** `python3 tools/qbook.py validate books/mathematics-12/src --source --partial` reports 0 errors.
  The only warnings from u4 files are the five «scene not written yet (partial mode)» warnings for
  the scene placeholders proposed in `SCENES.md`. These are expected.

## Lessons

| id | title | PDF pages | printed | note |
|---|---|---|---|---|
| u4l1 | تمهيد | 106–107 | 104–105 | The task said 106–106. The تمهيد text runs onto the top of PDF 107 (the circle's general form, the set being empty / a point / a circle, and examples of second-degree equations that are not circles), so the lesson's `pages` is [106, 107]. |
| u4l2 | القطع المكافئ | 107–112 | 105–110 | The task said 107–111. Its exercises «تمارين ومسائل (٤-١)» are printed at the top of PDF 112, so `pages` is [107, 112]. |
| u4l3 | القطع الناقص | 112–119 | 110–117 | Starts below the exercises on PDF 112. |
| u4l4 | القطع الزائد | 120–125 | 118–123 | |
| u4l5 | انسحاب المحاور الإحداثية | 126–130 | 124–128 | |
| u4l6 | دوران المحاور الإحداثية | 131–134 | 129–132 | |

There is no merge or split, and lesson ids and titles are as in the stubs. I added `titleEn` and
`keyTerms` to each lesson.

## Counts

| lesson | blocks (all / top-level) | figures | book questions | added questions | scene placeholders |
|---|---|---|---|---|---|
| u4l1 | 16 / 16 | 1 | 0 (the تمهيد has none) | 9 | 1 |
| u4l2 | 67 / 39 | 10 | 14 | 9 | 1 |
| u4l3 | 108 / 42 | 7 | 15 | 9 | 1 |
| u4l4 | 66 / 46 | 6 | 18 | 9 | 1 |
| u4l5 | 67 / 15 | 2 | 14 | 8 | 0 |
| u4l6 | 42 / 26 | 1 | 9 | 8 | 1 |
| **total** | **366 / 184** | **27** | **70** | **52** | **5** |

The "all" block count includes the blocks nested in examples and callouts.

All 21 worked examples (٤-١)…(٤-٢١) are `example` blocks:
- Every solution line is an `equation` block or a `paragraph` with inline math, as printed.
- Each example has an `answer`.

Other block types:
- Definitions (٤-١), (٤-٣) and (٤-٥) are `definition` blocks, with titleEn Parabola / Ellipse / Hyperbola.
- The multi-item definitions (٤-٢), (٤-٤) and (٤-٦) are `callout` blocks with `variant: "definition"`.
- Boxed equations (٤-١)…(٤-١١) are labelled `equation` blocks.
- «ملاحظة / ملاحظات» are a note callout or a level-3 heading followed by a list.

## Unit file and review

- **`unit.json`:** I added only `titleEn: "Conic Sections"`. The book prints no unit objectives, no
  introduction text and no opening photo for this unit: PDF 106 opens directly with the unit title
  bar and «٤-١ تمهيد», and PDF 105 is the end of unit 3. So `objectives` stays `[]` and there is no
  `intro`, `image` or opener blocks.
- **`review.json`:** the book has no end-of-unit review for unit 4. PDF 134 ends with «تمارين ومسائل
  (٤-٥)» and the rest of that page is blank; PDF 135 starts unit 5. It stays `{"questions": []}`.

## Notation decisions

- **Variables, constants and points:**
  - Variables are س، ص; constants are أ، ب، جـ; the radius is نق.
  - Foci are `و_{١}`, `و_{٢}`. The book uses the same letter «و» (in another font) for the origin and the centre; I kept «و» for all three.
  - The moving point is د; vertices are `هـ_{١}`, `هـ_{٢}`; the ends of the minor or conjugate axis are `ع_{١}`, `ع_{٢}`.
  - The directrix is `\overleftrightarrow{ل}` where the book puts the double arrow over ل.
  - Eccentricity is ى.
- **Primes:** the book's «سَ، صَ، هـَ» (a prime-like stroke on top) are written `س'`, `ص'`, `هـ'`, and `س'^{٢}` gives س′².
  The translation point is `م(ء، ك)`, using the hamza glyph ء as printed.
- **Coordinates:** printed in RTL visual order. I verified that the logical order is (س، ص) against the
  examples (e.g. Ex (٤-٤) point (٢، ٣) with ٩ = ٨أ, and Ex (٤-١٠)) and against the PDF text layer.
- **Relations:** written in logical form per SPEC §6.2 (e.g. the printed «١ < ٥/٣ = ى» is `ى = \frac{٥}{٣} > ١`).
- **Signs:** the book uses ∵ and ∴ (`\because`, `\therefore`) and the arrow ⇐ (`\Rightarrow`).
- **Other symbols:** trig is جا، جتا، ظا; the discriminant is `\Delta`; degrees are `^{\circ}`.
- **Same letter, two meanings:** in lesson 6 the book uses «هـ» both as the rotation angle and as the coefficient of س
  in the general equation (٢). I kept this as printed.

## Figures

There are 27 crops with the `crop:` source, listed in order:
- p106: (٤-١)
- p107: (٤-٢ أ) and (٤-٢ ب), two separate images
- p108: (٤-٣), (٤-٤)
- p109: (٤-٥), (٤-٦), (٤-٧)
- p110: (٤-٨), (٤-٩)
- p111: (٤-١٠)
- p112: (٤-١١ أ) and (٤-١١ ب)
- p113: (٤-١٢)
- p114: (٤-١٣)
- p115: (٤-١٤)
- p116: (٤-١٥)
- p119: (٤-١٦)
- p120: (٤-١٧ أ), (٤-١٧ ب), (٤-١٨)
- p121: (٤-١٩)
- p122: (٤-٢٠)
- p124: (٤-٢١)
- p126: (٤-٢٢)
- p128: (٤-٢٣)
- p131: (٤-٢٤)

The automatic figure boxes were often wrong: they merged neighbouring figures, cut labels or
included captions. I set every crop by hand and checked it on rendered images.

Known compromises, all cases where a rectangle cannot separate the figure from text that touches it:
- **(٤-١٠) p111:** includes a little of the example text next to it («دليله ص = ٢ .» and «. ]»).
- **(٤-١٥) p116:** includes a tiny fragment «١٤» from the text column.
- **(٤-٢١) p124:** includes the text fragment «النقطتان (٠، ٥±» from the solution beside it.
- **(٤-٢٢) p126:** includes the fragment «: أن».
- **(٤-٦), (٤-١٨), (٤-٢٠):** the س axis-arrow label at the far edge was cut off to avoid body text.
  The axes are still clear.

## Errors and imprecisions in the book, and how they were handled

1. **p106, تمهيد, statements (٣) and (٤).**
   - Statement (٣): «قطع ناقص عندما يكون المستوى مائلاً على المحور ولا يوازي أي راسم» is
     imprecise, because a steep plane is also «مائل» and gives a hyperbola.
   - Statement (٤): «قطع زائد عندما يكون المستوى موازياً لمحور المخروط» is only a special case.
   - I transcribed both as printed and added a note callout (`origin: "added"`) with the precise
     angle conditions.
2. **p114, ملاحظات item 1.** The book says replacing س by −س shows symmetry «حول محور السينات». In
   fact it shows symmetry about the y-axis. Replacing ص by −ص shows symmetry about the x-axis. The
   conclusion, symmetry about both axes, is right. I kept the text and added a note callout.
3. **p121.** The derivation line «٤جـ س − ٤أ² = + ٤أ√(…)» has a redundant leading «+»; I omitted it.
4. **p132 typo.** «زاوية الدوارن» is corrected to «زاوية الدوران».
5. **Grammar kept as printed:**
   - p122: «بؤرتي القطع الزائد هما»
   - p122: «معادلتي الدليلين هما»
   - p115: «رأسي القطع هما النقطتين»
   - Exercise (٤-٣)[١] says «المستقيمين التقاربيين», meaning المقاربين.
   - Exercise (٤-٢)[٢] prints «الشروط المعطاه»; this one spelling slip is corrected to «المعطاة» in the question text.
6. **Ex (٤-١٣).** The book's ى = ٠٫٠١٧ is rounded; the exact value is 2543130/149595870 ≈ 0.0170000.
7. **p123.** The book gives no heading and no definition for «المستقيمان المقاربان». I added a
   short note callout that explains the asymptote and the auxiliary rectangle. I also added a note
   that the parabola's ى = ١ comes from the definition, because the book uses ى = ١ without stating it.
8. **Inverse rotation formulas.** Exercise (٤-٥)[١] needs س′, ص′ in terms of س, ص, which the
   book does not give. I added a note callout after (٤-١٠) with the inverse formulas, and used them
   in the model answer.

## Book questions answered with an assumption or with a degenerate result

- **(٤-١)[٣]** (vertex at the origin, axis on the x-axis, through (−٦، ٨)): the answer is ص² = −(٣٢/٣)س, so the
  parabola opens left and أ = ٨/٣ in the book's form ص² = −٤أس.
- **(٤-١)[٤]** «أثبت أن (٣، ٣) تقع داخل القطع»: «inside» is read as the focus side,
  ص² < ٤أس. The answer gives two arguments: comparing ٩ < ١٨, and comparing the distances to the
  focus and to the directrix.
- **(٤-٢)[٢] و and ح** give unfriendly numbers. They are answered exactly, with the directrices also in decimals:
  - و: ٧س² + ١٥ص² = ٢٤٧
  - ح: ٧س² + ١٦ص² = ٥٠٨
- **(٤-٢)[٥] Pluto** is a `numeric` question: ى = ٠٫٢٥.
- **(٤-٣)[٦]** gives ٣٦ص² − ٨١س² = ٨٣٢, with أ² = ٢٠٨/٩ and ب² = ٨٣٢/٨١. I checked it with sympy.
- **(٤-٣)[٧]**: the difference of the distances equals ١, so ٢أ = ١. The result is
  ٢٥٢س² − ٤ص² − ٣٠٢٤س + ٩٠٠٩ = ٠, i.e. ٤(س − ٦)² − ٤ص²/٦٣ = ١.
- **(٤-٤)[٢] هـ** is degenerate: two lines intersecting at (−١، ٢).
- **(٤-٤)[٣] أ** asks for «الرأسين والبؤرتين» of a curve that is a single point, (٢، ١). The answer says so:
  there are no vertices or foci.
- **(٤-٥)[٢]:**
  - أ and و are the empty set.
  - ب is two intersecting lines, (٣س + ص − ٥)(س + ٣ص + ١) = ٠.
  - جـ is two perpendicular lines through the origin.
  - ح is the line ص = س with the origin removed, because the original equation is undefined there.
  - ز is the same equation as Example (٤-٢١) أ.
  - جـ, د and هـ need هـ = ٦٠°, from ظا ٢هـ = −√٣. The book says it uses only «زاوية شهيرة», and 60° is one.
- **Identification and sketch exercises** («بيّن نوع المنحنى»، «ارسم»): every answer is an `open`
  question with the full worked solution (completing the square or rotating), as the brief
  requires for non-numeric answers.

## Verification

Every book answer and every added question was checked with sympy. The scripts are in the agent's
scratch folder, `verify/v1…v6.py`. They checked:
- the completed squares
- the rotations at 45° and 60°, by substitution
- the solutions for أ² and ب² in the through-point problems
- the directrices and eccentricities
- the Earth and Pluto orbits

## Added content (origin "added")

- **Note callouts:**
  - u4l1: the exact cone-section conditions
  - u4l3: the symmetry correction
  - u4l4: the asymptotes, and the parabola's ى = ١
  - u4l6: the inverse rotation formulas
- **`scene3d` placeholders:** 5, see `SCENES.md`:
  - `u4-double-cone`
  - `u4-parabola-focus-directrix`
  - `u4-ellipse-string`
  - `u4-hyperbola-asymptotes`
  - `u4-rotation-of-axes`
- **Added questions:** 52, 8–9 per lesson. Most are mcq, numeric and truefalse; there are also fill and match questions. The mcq distractors come from typical
  mistakes: 4أ instead of أ, forgetting to halve 2هـ, using أ² − ب² for a hyperbola, sign errors when completing the square.

## Not done

- No text was illegible.
- I did not render the lessons in the app; I did not touch the emulator, as instructed.

## Verification (independent review)

An independent verifier re-checked the whole unit, PDF pages 106–134, against the files.

**What was checked**

- **Pages:** every page image (150 dpi), with 200–300 dpi zooms where unclear. Every paragraph, definition, boxed
  equation, worked example step, note, figure and exercise is present and in book order. No missing content.
- **Text:** a word-level comparison against the OCR found no typos beyond OCR noise. Every equation was compared
  symbol by symbol.
- **Coordinates:** the PDF text layer stores each line in visual left-to-right order with mirrored brackets. Decoding
  it confirms the logical (س، ص) order of every printed point, including:
  - (٤-٢)[٢] و, ز, ح
  - (٤-٢)[٣]
  - (٤-٣)[٣] و, [٤], [٧]
  - (٤-٤)[١] أ–د
  - Examples (٤-٤), (٤-٥), (٤-١٠), (٤-١٢)
- **Relations:** every `<`, `>` and arrow is in logical form. Examples: ى < ١ for the ellipse, ى > ١ for the
  hyperbola, ٥٢ > ١٣, ى = ٥/٣ > ١.
- **Answers:** all 70 book answers and 52 added answers were recomputed. Methods:
  - sympy for rotations by 30°, 45° and 60°
  - exact solves for (٤-٢)[٢] و/ح
  - directrix values √51870/28 ≈ 8.134 and 8√889/21 ≈ 11.358
  - (٤-٣)[٦] a²/c = 4
  - numerical checks of the locus answers (٤-٢)[٣] (sum = 12) and (٤-٣)[٧] (|difference| = 1)
  - the Earth and Pluto eccentricities

  Every result agrees. Every mcq key, truefalse value, numeric value and match key is correct.
- **Figures:** all 27 crops were rendered. The compromises listed above, stray fragments and cut س labels, were
  confirmed. Alternative rectangles were tried for (٤-١٨) and (٤-٢٠), and none is cleaner, so no crop was changed.
- **Scenes:** all five placeholders sit next to the content they explain. The formulas in `SCENES.md` were checked,
  including:
  - the cone eccentricity sin τ / cos α
  - the rotated coefficients أ′, ب′, جـ′
  - each tour's book numbers

**Corrections made**

1. **Line breaks in model answers (l2–l6).** 66 book-question model answers contained 157 literal backslash-n
   sequences, i.e. the two characters `\` `n`, instead of real line breaks.
   - The app's rich-text parser renders `\n` as a break only when the next character is not a letter. Most of these
     were followed by an Arabic letter, so the answers would have shown a stray "\n".
   - All were converted to real newline characters, as the physics-12 model does. The `\neq` math commands were left
     untouched.
2. **u4l2-g05 (fill), p108.** The old stem had two blanks: «بين ____ و ____». Each blank accepted both «البؤرة» and
   «الدليل», so the answer «الدليل / الدليل» was graded correct. It is rewritten with one blank, «… بين البؤرة و
   ____», which accepts «الدليل / دليل القطع / دليل القطع المكافئ».
3. **u4l3-g05 and u4l4-g04 (fill).** «جـ²» and «جـ² − أ²» were added as accepted forms and put first, so the shown
   answer reads naturally. The grader keeps the superscript ², so typed answers like «جـ²» failed before.
4. **Fig (٤-٢٣) alt text, p128.** The alt text said the parabola passes through the origin. It does not:
   (س + ٢)² = −١٢(ص − ٣) meets the x-axis at س = ٤ and س = −٨. The alt text was rewritten.
5. **`SCENES.md`.** Four fixes:
   - **Double cone:** the cutting plane was described as passing through (0, 0, d), which contradicts its equation
     n·P = d when τ ≠ 0. It is now centred on d·n.
   - **Parabola:** the slider step for أ was changed to 0.125, so the tour value ٩/٨ is reachable. The vague «table
     on page 109» was replaced by the four foci and directrices.
   - **Hyperbola:** the vertical-position rectangle corners and directrices were added.

**Still uncertain / not changed**

- Figure crops (٤-١٠), (٤-١٥), (٤-٢١) and (٤-٢٢) keep small stray text fragments. (٤-٦), (٤-١٥), (٤-١٨) and (٤-٢٠)
  lose the س axis label. No single rectangle avoids both problems.
- The ∵ / ∴ glyphs in Example (٤-١) are tiny in print. The 200 dpi zoom shows ∵, as transcribed.
- **Validation:** `python3 tools/qbook.py validate books/mathematics-12/src --source --partial` gives 0 errors. The
  only u4 warnings are the 5 expected «scene not written yet» warnings.

## Post-verification correction (lead editor)

**The moving point is «ن», not «د».** The book prints it with the Baghdad-font glyph coded 0xCA (a looped
noon with the dot inside). The same glyph is the «ن» of «ن ل ر = ن!/(ن − ر)!» on PDF 53 and of de Moivre's
theorem on PDF 35. The verifiers of units 1 and 5 identified it independently, and for this unit the
text layer has the glyph exactly where the files had «د» (PDF 107, 112, 120 and others). Every point label
in l2–l6, the alt texts, the four u4 scenes and SCENES.md now use «ن» (د١…د٤ → ن١…ن٤, د(س، ص) → ن(س، ص),
|د و| → |ن و|, «موضع د» → «موضع ن»). Item labels «د)» and «(د)», and the figure panel «شكل (٤-١) د», are
unchanged.

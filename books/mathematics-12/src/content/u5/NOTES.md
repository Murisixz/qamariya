# Unit 5 «الهندسة الفضائية» (Solid Geometry): conversion notes

I converted the whole unit: PDF pages 135–155 (printed 133–153). I read every page from the page
images and checked details in 300 dpi crops. The PDF text layer uses a legacy Arabic font encoding and
cannot be used, so the OCR draft was only a typing aid. The lesson files are generated from small
Python sources in my scratch directory (`agents/mathematics-12-u5/build/`), which expand a math
shorthand into QMath.

## Lessons

| id | title | PDF pages | printed | notes |
|---|---|---|---|---|
| u5l1 | المستقيم العمودي على مستوى | 135–143 | 133–141 | exercises (٥ – ١) on p143 |
| u5l2 | العمود والمائل | 144–**149** | 142–147 | the stub said 144–148; exercises (٥ – ٢) are printed at the top of p149, so I extended the range to 149 |
| u5l3 | الزاوية الزوجية | 149–155 | 147–153 | starts in the lower half of p149; exercises (٥ – ٣) on p155 |

No lessons were merged or split.

**unit.json:**
- Page 135 has only the unit banner «الوحدة الخامسة — الهندسة الفضائية» followed directly by
  lesson ٥ – ١. The book prints **no unit objectives, no intro text and no opening picture**.
- `objectives` therefore stays `[]`, and there is no `intro`, `image` or opener `blocks`.
- I added only `titleEn: "Solid Geometry"`. This is my own translation, because `figures.json` has
  no English text on these pages.

**review.json:**
- The unit has **no end-of-unit review**: p155 ends with «تمارين ومسائل (٥ – ٣)» and p156 starts
  unit 6.
- `review.json` stays `{"questions": []}`. The `review` duty had nothing to convert.

## Counts

| | u5l1 | u5l2 | u5l3 | total |
|---|---|---|---|---|
| top-level blocks | 88 | 34 | 51 | 173 |
| all blocks, including those inside example solutions | 135 | 97 | 92 | 324 |
| figures (image blocks) | 11 | 7 | 7 | 25 (شكل ٥ – ١ … ٥ – ٢٥, all of them) |
| book questions | 14 | 14 | 18 | 46 |
| added questions (`-gNN`) | 10 | 9 | 8 | 27 |
| scene3d placeholders | 3 | 1 | 1 | 5 |

### Book questions

**u5l1**
- تمارين (٥ – ١): السؤال ١ (أ–ط) as 9 `fill`.
- Questions ٢–٦ as `open` proofs.

**u5l2**
- تدريب (٥ – ١) and تدريب (٥ – ٢) as `open`.
- تمارين (٥ – ٢): ١، ٢، ٣ أولاً، ٣ ثانياً، ٤ أولاً، ٤ ثانياً as `open`.
- Question ٤ ثالثاً is split into 4 `numeric` questions:
  - |د هـ| = ٥ سم
  - the areas ٦، ١٥، ٩ سم²
- Questions ٥ and ٦ as `open`.

**u5l3**
- تمارين (٥ – ٣): السؤال ١ (١–٧) as 7 `fill`. Item ٧ has two blanks.
- Questions ٢–٤ as `open`.
- Question ٥:
  - (أ) is `numeric` 10 سم
  - (ب) is `open`
  - (جـ) is `numeric` 60°
- Question ٦ is split into 5 questions:
  - (أ) prove, `open`
  - (أ) the measure, `numeric` 45°
  - (ب) `open`
  - (جـ) identify, `open`
  - (جـ) the measure, `numeric` 60°

### Checking the answers

- I computed every numeric result with sympy. The dihedral angles of example (٥ – ١٠) and exercise
  (٥ – ٣) ٦ were also checked with normal vectors in coordinates.
- The values:
  - √٣ س (example ٥ – ٣)
  - ٤ سم (example ٥ – ٥)
  - ٦٠° (example ٥ – ١٠)
  - ٥ ، ٦ ، ١٥ ، ٩ ، √٣٤ (exercise ٥ – ٢ / ٤)
  - |أ ء| = ٣|ب جـ| (exercise ٥ – ٢ / ٥)
  - ١٠ سم and ٦٠° (exercise ٥ – ٣ / ٥)
  - ٤٥° and ٦٠° (exercise ٥ – ٣ / ٦)
  - all the added numeric questions

## Notation decisions

**Lines, segments and lengths**
- **Lines** carry the book's double arrow: `\overleftrightarrow{ل}_{١}` and
  `\overleftrightarrow{أ ب}`.
- **Segments** carry a bar: `\overline{م ب}`.
- **Lengths** are `\lvert أ ب \rvert`.
- I followed the book line by line. Where it prints a bar I wrote a segment, and where it prints an
  arrow I wrote a line.

**Planes and points**
- Planes are `ے` (U+06D2, as in the book), `س_{١}`, `ص_{٢}`, `ك` and so on.
- Points use the book's letters, with «جـ» and «هـ» written with tatweel as in the other units, and
  «ء» for the fourth point.

**The glyph «ق»**
- The Baghdad font prints one special glyph (dotless, deep bowl; the text layer codes it as «·»).
- The book uses it both for the line names ق١، ق٢، ق and for the measure of an angle ق(∢ …).
- I wrote it as «ق» everywhere: `\overleftrightarrow{ق}_{١}` and `ق(\measuredangle أ ب جـ)`.

**The point «د»**
- Example ٥ – ٨, example ٥ – ١٠ and exercise ٥ – ٢ / ٤ use a point printed as a dal with an extra
  mark.
- I wrote it «د». It is the label in Figs ٥ – ١٨ and ٥ – ٢١.

**Other symbols**
- ∢ is `\measuredangle`.
- Δ is `\triangle`, ≅ is `\cong`, ∦ is `\nparallel` and // is `\parallel`.
- ∴ and ∵ are `\therefore` and `\because`.
- Degrees are `^{\circ}`.

**Mirrored relations**
- Relations are written in logical form; the book prints them mirrored in RTL:
  - printed «ق١ ⊃ ے» is `\subset`
  - printed «ب ∋ ے» is `\in`
  - printed «أ ∌ س» is `\notin`
  - printed ⟸ is `\Rightarrow`
  - printed ⟺ is `\Leftrightarrow`
- Theorem (٥ – ٧) prints «|ب جـ١| > |ب جـ٢|» in RTL, which means |ب جـ١| < |ب جـ٢|. I wrote it with
  `<` (logical form) throughout the statement and the proof.

**Symbols with no QMath command**
- **«ل ⊥̸ ص»** (theorem ٥ – ٩, p153): QMath has no "not perpendicular" symbol, and `\not` is not
  allowed. I wrote it in words: «نفرض أن : ل ليس عمودياً على ص».

**Layout**
- Theorems and results («مبرهنة»، «حقيقة»، «عكس حقيقة»، «نتيجة»، «نتائج») are `callout` `law` blocks.
- Each proof follows as المعطيات / المطلوب paragraphs and one `equation` per printed proof line.
  Arabic words inside these equations are in `\text{}`.
- «تدريب (٥ – ١)» and «تدريب (٥ – ٢)» appear only as book questions in u5l2, as the brief says.
  There is no block at their printed position.

**Definitions**
- Each definition has `termEn`, which is my own translation because the book prints no English:
  - المائل: Oblique line
  - الزاوية الزوجية: Dihedral angle
  - الزاوية الخطية: Plane angle of a dihedral angle
  - تعامد مستويين: Perpendicular planes
  - الزاويتان الزوجيتان المتطابقتان: Congruent dihedral angles
- The definition text starts with the book's number, e.g. «تعريف (٥ – ٣):», because proofs refer to
  definitions by number.

## Errors and oddities in the book

For citation errors I kept the printed text and added a short `callout` note with `origin: "added"`.

1. **p141, proof of theorem (٥ – ٥).** It cites «[نتيجة (٥ – ٤)]». The result used is result **(٥)**:
   only one perpendicular to a plane passes through a point. There is no "نتيجة (٥ – ٤)". I added a
   note.
2. **p150, example (٥ – ٩).** It cites «[تعريف (٥ – ٤)]» for the linear angle. That is definition
   **(٥ – ٣)**; definition (٥ – ٤) is perpendicular planes. I added a note inside the solution.
3. **p144 theorem (٥ – ٦) and p153 theorem (٥ – ٨).** These steps cite «حقيقة (٥ – ١)», but the
   reasoning ("a line perpendicular to a plane is perpendicular to every line in it") is the
   **converse** «عكس حقيقة (٥ – ١)». I added one short note after each proof.
4. **Spelling and printed forms.**
   - **Corrected:** the obvious typo «حقيقه» → «حقيقة» (p136 title, p144 citations).
   - **Kept as printed:**
     - «اضلاع» and «وايضاً» (p137)
     - «يقتضى» (p136)
     - «(هـ.ط أولاً)» (p147, short for «وهو المطلوب أولاً»)
5. **p149.** «عرفت أن هناك أربعة أوضاع نسبية للمستويين». This is kept as printed and has no note; it is
   a reference to earlier study, not a mathematical claim used later.
6. **p153, proof of theorem (٥ – ٩).** It starts «نفرض أن ل ⊥̸ ص», but it never reaches a
   contradiction: the proof shows directly that ل coincides with the perpendicular أ ب. I kept it as
   printed and added no note.
7. **p151, example (٥ – ١٠).** The book prints «∵ ب جـ ء Δ متساوي الساقين», with Δ after the
   letters, a typesetting slip. I wrote «Δ ب جـ ء».

## Book questions answered with an assumption

The explanations also state these assumptions.
- **u5l1-q10 (تمارين ٥ – ١ / ٢):** «ثلاثة مستقيمات متعامدة» is taken as three lines that are
  perpendicular in pairs and meet at one point. Otherwise two of them need not span a plane.
- **u5l2-q04 (تمارين ٥ – ٢ / ٢):** ب is taken as the foot of the perpendicular in ے.
- **u5l3-q06 (تمارين ٥ – ٣ / ١ – ٦) and u5l3-q08 (السؤال ٢):** the conclusion «ق // ے» assumes
  that ق does not lie in ے. The model answer says that otherwise ق ⊂ ے.
- **u5l3-q09 (السؤال ٣):** the conclusion «ل // ك» likewise allows ل ⊂ ك. Item ١ – ٧ of the same
  exercise states exactly this, with two blanks.
- **Fill-in answers:**
  - Several items have more than one correct wording, and `accept` lists the reasonable variants.
  - For ١ (ط) I also accept «عمودياً على جميع مستقيمات المستوى», which is fact (٥ – ١).

## Figures

**Sources**
- 25 figures; every «شكل» of the unit is included.
- The auto-detected boxes were usable for Figs ٥ – ٩، ١٢، ١٨، ١٩، ٢٢، ٢٣.
- All the others are manual `crop:` rectangles. I chose them with the PDF drawing and text
  coordinates and checked each one by rendering it.
- The automatic boxes were wrong in several ways:
  - p137 found a text line instead of Fig ٥ – ٣
  - p141 merged Fig ٥ – ٨ with the text beside it
  - pages 147, 150 and 154 had nothing detected

**Crops that are not perfectly clean.** The figures sit beside right-column text, and one rectangle
cannot always avoid it.
- **Fig ٥ – ٣ (p137):**
  - The top-right corner shows the givens line «ل ∩ ے = {م} ، ل ⊥ ق٢».
  - There are small word fragments at the right edge.
  - The caption is included.
  - The apex أ and the label أ١ needed the full height.
- **Fig ٥ – ١٠ (p142):** the words «في جـ» from the text appear at the bottom-right corner. The cube's
  vertex labels needed the full rectangle.
- **Fig ٥ – ١٦ (p147):** the fragment «لا ).» («(هـ.ط أولاً).») is at the right edge, at the height of
  vertex جـ.
- **Fig ٥ – ٢٣ (p152, auto box):** the fragment «( ق ك ).» is at the bottom right.
- **Figs ٥ – ١٣ (p144), ٥ – ٢٤ (p153) and ٥ – ٢٥ (p154):** a bracket or dot from the neighbouring
  text is at the right edge.
- **Captions inside the drawing area:** Figs ٥ – ٤، ١١، ١٢، ١٧، ٢٠، ٢١، ٢٢ include their own
  caption «شكل (٥ – …)», because it sits inside the drawing's bounding box.

## Additions (`origin: "added"`)

- 4 `callout` notes about wrong citations, listed above.
- 5 `scene3d` placeholders, described in `SCENES.md`:
  - `scenes/u5-angle-between-lines.json`
  - `scenes/u5-line-perpendicular-plane.json`
  - `scenes/u5-cube-diagonal.json`
  - `scenes/u5-three-perpendiculars.json`
  - `scenes/u5-dihedral-angle.json`
- 27 added practice questions:
  - u5l1: 10
  - u5l2: 9
  - u5l3: 8
- The added questions use mcq, truefalse, numeric, fill, match and order. All numeric values were
  computed in Python.

## Not done or uncertain

- The scene JSON files are not written; this is expected, because a separate team builds them. The
  validator reports these 5 placeholders as "scene not written yet (partial mode)".
- I am sure of all the transcribed equations. The only symbol I could not reproduce is ⊥̸, which I
  wrote in words (see above).
- Validation: `python3 tools/qbook.py validate books/mathematics-12/src --source --partial` reports
  0 errors. The only warnings from my files are the 5 expected "scene not written yet" warnings.

## Verification

An independent check of the whole unit (PDF 135–155). `unit.json`, `review.json` and `SCENES.md` were checked too.

**What I checked**

* Every page image (PDF 135–155) against `l1.json`, `l2.json` and `l3.json`. This covers:
  * every paragraph, definition, theorem, converse, result and note box;
  * every proof step and its bracketed reason;
  * the worked examples (٥ – ١) to (٥ – ١١);
  * every exercise item in تمارين (٥ – ١), (٥ – ٢) and (٥ – ٣).
* I compared notation with the page symbol by symbol: ↔ for lines, a bar for segments, ⊥, ∥, ⊂, ∈, ∉ and ∩. Where the 150-dpi image was unclear, I read the
  glyph codes and positions in the PDF text layer. For example, theorem (٥ – ٧) uses «<», and the arrow
  over «م ن» in example (٥ – ٨) is a double arrow.
* There is no unit opener and no unit review in the book. PDF 134 ends unit 4, PDF 135 starts at
  lesson ٥ – ١, and PDF 156 starts unit 6. The empty `objectives` and the empty `review.json` are
  therefore correct.
* Results (٢)–(٥) are printed in the «نتائج» box on p140. So the citations of «نتيجة (٣)», «(٤)» and «(٥)»
  in the model answers point to real, correctly numbered results.
* I recomputed every numeric answer in Python (sympy):
  * examples:
    * (٥ – ٣): the cube diagonal is √٣ س;
    * (٥ – ٥) part 2: |أ ب| = √(٨ + ٨) = ٤ سم;
    * (٥ – ١٠): tan هـ = √٣, so هـ = ٦٠°;
  * l1: 4√3 ≈ 6.93, 13, 17 and 45°;
  * l2:
    * book questions: 5, 6, 15, 9, and |أ ء| = 3|ب جـ|;
    * generated questions: 13, √34 ≈ 5.83, 6 and 13;
  * l3:
    * book questions: 10 سم, 60°, 45° and 60°;
    * generated questions: 30°, 110° and 60°.
* I re-read every mcq key, every truefalse value and correction, the order keys, the match pairs and
  every model answer.
* I ran every `fill` accept list through a copy of the app's `ArabicText.normalize` to catch variants
  that collapse to something too short.
* Questions: all 73 were checked, 46 from the book and 27 generated (at least 8 per lesson).
* Figures: all 25 figure references were rendered and inspected at 90–300 dpi.

**Corrections**

* `l2.json`, the problem of example (٥ – ٨): the book prints «م ن» with a double arrow (a line), and the
  conversion had a bar (a segment). It now reads `\overleftrightarrow{م ن}`. The givens in the solution
  keep the bar, as printed.
* **The point written «د» is the letter ن.** The conversion wrote it «د» (see "The point «د»" above). It is
  the Baghdad-font glyph with code 0xCA, a looped noon with the dot inside. The book uses the same glyph
  for n in three other places:
  * «ن ل ر = ن! / (ن − ر)!» in the permutations lesson (PDF 53);
  * de Moivre's theorem «عن = رن (جتا ن هـ + ت جا ن هـ)» (PDF 35);
  * «ن ∈ ص+» (PDF 14).

  The labels in example (٥ – ٨) are م، ن، هـ, three consecutive letters of the alphabet, and the book's
  «ء» already stands for د (أ ب جـ ء). Every occurrence (40 in `l2.json`, 16 in `l3.json`, 11 in
  `SCENES.md`) is now «ن». This covers:
  * examples (٥ – ٨) and (٥ – ١٠);
  * exercise (٥ – ٢) [٤];
  * the alt texts of Figs (٥ – ١٨) and (٥ – ٢١);
  * u5l3-g01;
  * the dihedral-angle scene proposal.

  The exercise letter «(د)» in `source.ref` was not changed.
* `l3.json` u5l3-q07: the accept variant «⊂ ك» for the second blank was removed. The app's
  normalisation strips «⊂», so it became the bare letter «ك» and would have accepted «ك» alone as the
  answer.
* Figure crops:
  * Fig (٥ – ١٢): `fig:p144-2` → `crop:144:0.119,0.135,0.42,0.339`. The auto box included the caption,
    and the new crop leaves it out. The two lines are slightly shorter below the plane.
  * Fig (٥ – ١٦): `crop:147:…,0.305` → `…,0.318`. The vertex label «هـ» was cut off.
  * Fig (٥ – ١٧): `crop:147:…,0.91` → `…,0.918`. The vertex label «هـ» was cut off.

No transcription errors, wrong answers or missing content were found otherwise.

**Figures that cannot be cropped cleanly (left as they are).** On these pages the body text or the caption wraps
into the figure's bounding box, so no rectangle can include the whole figure without some of it:

* **Caption inside the box.** Figs (٥ – ٣), (٥ – ٤), (٥ – ١١), (٥ – ١٦), (٥ – ١٧), (٥ – ٢٠), (٥ – ٢١) and
  (٥ – ٢٢) include the caption, because it sits beside a vertex label.
* **Body text inside the box.** Figs (٥ – ٣), (٥ – ١٠), (٥ – ١٦), (٥ – ١٧), (٥ – ١٩), (٥ – ٢٠), (٥ – ٢٣) and (٥ – ٢٥)
  show a few text fragments at an edge.
* **Plane corner cut.** For figs (٥ – ٣), (٥ – ٨), (٥ – ١٣), (٥ – ١٤) and (٥ – ٢٤), the converter cut a
  plane's corner by 0.005–0.03 of the page width instead of taking in more text. I kept that choice.

**Still uncertain:** nothing new. The four citation notes and the other book oddities listed above stay
as the converter handled them. The ⊥̸ in the proof of theorem (٥ – ٩) is written in words, because QMath
has no "not perpendicular" command.

Validation: 0 errors. The only u5 warnings are the 5 expected "scene not written yet" placeholders.

# Unit 1 «الأعداد المركبة», part B: extraction notes

Part B covers PDF pages 25–46 (printed 23–44). Part A (u1l1–u1l3, `unit.json`) belongs to another
agent; I did not touch those files.

## Lessons written

| id | title | PDF pages | top-level blocks (all blocks incl. example solutions) | figures | book questions | added questions |
|---|---|---|---|---|---|---|
| u1l4 | الصورة القطبية للعدد المركب | 25–34 | 55 (151) | 6 | 40 | 10 |
| u1l5 | القوى والجذور | 35–42 | 39 (105) | 0 | 54 | 10 |
| u1l6 | حل المعادلة من الدرجة الثانية | 42–46 | 11 (63) | 0 | 17 | 10 |
| **total** | | | **105 (319)** | **6** | **111** | **30** |

- **Page range change for u1l5.** The stub said u1l5 = PDF 35–41. The exercises «تمارين ومسائل (١ – ٥)»
  continue on PDF 42 (questions ٧–١١), and lesson ١ – ٦ starts lower on the same page. So u1l5 has
  `pages: [35, 42]` and u1l6 keeps `[42, 46]`. PDF 42 belongs to both lessons. The lesson list and ids
  are unchanged.
- No lessons were merged or split.
- **Review (`review.json`).** Unit 1 has no end-of-unit review («تقويم الوحدة» / «تمارين عامة»): PDF 46
  ends with «تمارين ومسائل (١ – ٦)» and PDF 47 starts unit 2. `review.json` stays `{"questions": []}`.
- **Question ids.** In-text exercises come first in each lesson's numbering, so the ids do not match
  the book's exercise numbers. For example, in u1l5 the «تدريب (١ – ٨)» is `q01` and exercise [1] is
  `q03a…f`. Every question's `source.ref` gives the book's own number and part letter, for example
  «تمارين ومسائل (١ – ٥) — السؤال ٥ (ي)». A multi-part exercise becomes one question per part, with a
  letter suffix (`q07a` … `q07i`).
- **In-lesson questions.** u1l4 has «تدريب (١ – ٦)» (`q01`) and «تدريب (١ – ٧)» (`q02a`, `q02b`). u1l5 has
  «تدريب (١ – ٨)» (`q01`), and also the book's «لماذا ؟» in the derivation of the roots formula, which
  I made a book question (`u1l5-q02`). Each one has a `check` block where it appears in the text.
- **Figures.** u1l4 has six: figures (١ – ٧) … (١ – ١٢). Figures (١ – ٨) … (١ – ١٢) are inside the
  solutions of their examples. All six are manual `crop:` boxes. u1l5 and u1l6 have no figures.

## Figures that could not be cropped cleanly

- **Figure (١ – ٩), p28,** `crop:28:0.10,0.0585,0.415,0.235`. Stray text «( π/٢» from the neighbouring
  equation lies right beside the figure. To keep it out, the crop stops just before the label «س» at
  the right end of the real axis. The axis itself and every other label are inside the crop.
- **Figure (١ – ١٠), p30,** `crop:30:0.10,0.07,0.405,0.29`. The caption is printed inside the drawing's
  bounding box, so the crop includes it as well (a small duplicate of the `caption`).
- The other figures (١ – ٧, ١ – ٨, ١ – ١١, ١ – ١٢) were rendered and checked. They are clean.

## Uncertain readings and how they were settled

Some glyphs look mirrored in RTL, and small signs are hard to see at 150 dpi. Where that was a
problem, I checked against the PDF text layer (the Symbol-font characters) or with 300 dpi crops and
pixel analysis:

- **Inequality signs.** p26: جتا هـ < ٠ ، جا هـ > ٠ (second quadrant). p27: both > ٠. p38 (Example
  ١ – ٢٦): جتا هـ > ٠ ، جا هـ < ٠ (fourth quadrant). All confirmed from the text layer.
- **Interval brackets.** I read which way each bracket's serifs point:
  - p32/p33 (Example ١ – ٢١ and exercise): the open interval $]\pi ، \frac{٣\pi}{٢}[$;
  - p34 exercise ٦: $]٠ ، \frac{\pi}{٢}[$;
  - p34 exercise ٩ (جـ) and p42 exercise ١٠ (u1l5): the half-open $[٠ ، \frac{\pi}{٢}[$.
- **p42, exercise ٩ (هـ) of u1l5.** At 150 dpi the factor looks like «(−٣ − ٢ت)²». Segment analysis
  at 300 dpi shows it is «(٣ − ٢ت)²», which gives $(س + ت ص)^{٢} = \frac{٥ - ١٢ ت}{٤}$. Exercise ٩ (ب)
  was confirmed as $(س + ت ص)^{٢} (ت - ٣) = ٥ (٣ ت - ١)$.
- **p41, exercise ٥ (هـ).** The «٢» before the parenthesis in $\frac{٢ (٥ - ٣ \sqrt{٣} ت)}{١ + ٢ \sqrt{٣} ت}$
  is a coefficient, not an exponent. It sits to the right of the opening parenthesis, and it gives the
  clean value $-٢ - ٢ \sqrt{٣} ت = [٤ ، ٢٤٠^{\circ}]$.
- The book separates the polar pair with «؛» in the De Moivre box on p35 and with «،» elsewhere. I wrote
  «،» everywhere: $[ر ، هـ]$.
- p37: the book writes the set difference $ط \setminus \{٠ ، ١\}$ with a slash «/». I used `\setminus`.

## Errors and imprecisions in the book

- **p37 (u1l5), roots theorem.** «… فإن المعادلة $ع^{ن} = أ$ يوجد لها ن من الجذور» leaves out the
  condition $أ \neq ٠$. For $أ = ٠$ the only root is $ع = ٠$. I kept the printed text and added a short
  `callout` note (`origin: "added"`) right after it.
- **Small typos fixed silently:** «ولايجاد» → «ولإيجاد» (p43). The exercise letters on p41 go
  أ ب جـ د هـ و ز ح ي (there is no ط). I kept the book's letters in `source.ref`.
- I found no mathematical errors in the worked examples. Every example result was re-checked with sympy.

## Answers that rest on an assumption or are approximate

- **u1l5, exercise ٩ (`q11a`–`q11e`).** «أوجد قيمة س ، ص» does not say that س and ص are real. I
  assumed real numbers (the usual meaning of $س + ت ص$), wrote this into the stem, and gave both
  solution pairs.
- **u1l5, exercise ٦ (هـ), $(١ + \sqrt{٣} ت)^{\frac{٥}{٢}}$.** Answered as the two square roots of
  $(١ + \sqrt{٣} ت)^{٥} = [٣٢ ، ٣٠٠^{\circ}]$: $[٤ \sqrt{٢} ، ١٥٠^{\circ}]$ and $[٤ \sqrt{٢} ، ٣٣٠^{\circ}]$.
  Taking the fifth power of the two square roots gives the same set.
- **u1l5, exercise ١ (جـ) and exercise ٢ (و).** The results $[٢٥ ، ٨٠^{\circ}]$ and $[١ ، ١٤٧^{\circ}]$ have
  no exact algebraic form with standard values. The answer gives the polar form plus a decimal
  approximation.
- **u1l5, exercise ١١.** Here «س ، ص» are complex numbers (س = $\frac{١ + ٢ ت}{١ - ت}$ …), not the real
  and imaginary parts. The answer gives both square roots: $\pm \frac{\sqrt{٢}}{٢} (١ + ٣ ت)$.
- **Questions whose answer is several values** (all roots of an equation, both square roots, both
  polar forms) are `open` questions with full worked model answers. `numeric` is used only where the
  answer is one real number: u1l5 `q04d` = −0.125 and `q04e` = −1. In u1l4 and u1l5, `numeric` is also
  used in some added questions.

## Verification

- Every answer to a book question and every added question was computed or checked in sympy: the
  quadratic and polynomial solutions, the nth roots, the De Moivre powers, the polar forms and the
  algebraic square roots. The scripts are in the scratch directory (`verify.py` … `verify4.py`).
- `python3 tools/qbook.py validate books/mathematics-12/src --source --partial`: 0 errors. My files
  cause only the three expected warnings «scene not written yet (partial mode)», one for each scene
  proposed in `SCENES-b.md`.

## Scenes

These are proposed in `SCENES-b.md`, and each has a placeholder block in its lesson:
- `scenes/u1-polar-form.json` (u1l4, p26),
- `scenes/u1-multiply-rotate.json` (u1l4, p28),
- `scenes/u1-demoivre-roots.json` (u1l5, p38).

## Not done

- No scene JSON files. The scene team builds them later, as the brief says.
- `unit.json` was not edited (part A owns it).

## Verification (independent verifier)

**What was checked.** Every page of PDF 25–46 (150 dpi images, 300–500 dpi crops where unsure) against
`l4.json`, `l5.json`, `l6.json`: every paragraph, heading, definition, law box, worked example
(14 – 31, every solution line, symbol by symbol), «تدريب» (١ – ٦ … ١ – ٨), the «لماذا ؟» question, and
all exercises of «تمارين ومسائل (١ – ٤)، (١ – ٥)، (١ – ٦)» (40 + 54 + 17 book questions, all present
with `source.kind: "book"`, `page` and `source.ref`). Every relation and arrow was checked for logical
direction; the interval brackets on p32, p33, p34 (×2) and p42 were re-read by pixel analysis of the
glyphs (vertical stroke side) and confirm the converter's readings: $]\pi ، \frac{٣\pi}{٢}[$ ,
$]٠ ، \frac{\pi}{٢}[$ (ex. ٦) and $[٠ ، \frac{\pi}{٢}[$ (ex. ٩ (جـ) of 1-4 and ex. ١٠ of 1-5).
p42 ex. ٩ (هـ) re-read at 300 dpi: $(٣ - ٢ ت)^{٢}$ (confirmed); p41 ex. ٤ (و) $١ - ٢ ت - ٢ ت^{٢} + ٢ ت^{٣}$
(confirmed).

**Answers.** Every book and added answer was recomputed independently in sympy
(a throwaway verification script plus hand checks):
all polar forms, quotients and products (1-4), every De Moivre power, every square/nth root, the
equations of ex. ٧ and ٩ of 1-5, all quadratic equations, conjugate equations and constructed equations of
1-6, and the worked examples (١ – ١٩، ٢١، ٢٨ ب، ٢٩). No wrong answer, key or tolerance was found. The 30
added questions (10 per lesson) each have one defensible answer and carry `source.kind: "generated"`.

**Figures.** All six crops were rendered and inspected.
- p30, fig. (١ – ١١): the crop cut off the axis label «س» at the right end of the real axis →
  widened to `crop:30:0.09,0.335,0.405,0.555`.
- p30, fig. (١ – ١٢): the crop cut the top of the label «ص» and the label «س» at the right →
  `crop:30:0.10,0.6535,0.345,0.81` (both labels inside, no neighbouring text).
- Fig. (١ – ٩) (no «س» label, see above) and fig. (١ – ١٠) (caption inside the drawing) cannot be improved
  with a rectangle; kept as the converter left them.

**Other corrections.**
- u1l5 questions: `u1l5-q04f` (exercise ٢ (و)) stood between (جـ) and (د); moved after `q04e` so the
  questions follow the book's order. Ids unchanged.

**Counts of corrections:** missing content 0, transcription 0, notation 0, answers 0, figures 2,
added questions 0 (plus 1 ordering fix).

**Still uncertain:** nothing new. Validation: `python3 tools/qbook.py validate books/mathematics-12/src
--source --partial` → 0 errors; my files give only the three expected «scene not written yet» warnings.

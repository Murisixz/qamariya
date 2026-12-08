# Unit 6 «التفاضل» — part A notes (PDF 156–184, printed 154–182)

## Lessons written

| id | title | PDF pages | blocks | book Qs | added Qs |
|---|---|---|---|---|---|
| u6l1 | نهايات واتصال الدوال المثلثية | 156–161 | 44 | 27 | 9 |
| u6l2 | المشتقات | 162–163 | 3 | 11 | 8 |
| u6l3 | مشتقة تركيب دالتين (قاعدة التسلسل) | 164–168 | 24 | 15 | 9 |
| u6l4 | مشتقة الدالة الضمنية | 168–172 | 22 | 9 | 9 |
| u6l5 | مشتقة الدالة اللوغاريتمية والأسية | 173–176 | 13 | 27 | 9 |
| u6l6 | مشتقة الدوال المثلثية | 177–184 | 28 | 32 | 10 |
| **total** | | | **134** (top level) | **121** | **54** |

* No merges or splits. u6l3's page range was widened to [164, 168] because exercises
  (٦ − ٣) questions ٢–٤ are printed at the top of PDF 168, above the start of lesson ٦ − ٤.
* Figures: one book figure, شكل (٦ − ١) on PDF 159, which holds two separate graphs (جا س and
  جتا س). I made two manual crops (`crop:159:0.52,0.751,0.94,0.893` and
  `crop:159:0.13,0.733,0.50,0.893`), each captioned «شكل (٦ − ١): …» with the function name.
  There are no other figures in PDF 156–184. All the other auto-detected boxes on these pages
  (p156–p183) are false positives on heading panels, formula boxes or page ornaments.
* Tables: جدول (٦ − ١) on PDF 157.
* Scene placeholders (3): `scenes/u6-sinx-over-x.json` (u6l1, p157),
  `scenes/u6-implicit-tangent.json` (u6l4, p171) and `scenes/u6-secant-tangent-trig.json`
  (u6l6, p177). See SCENES-a.md.
* Unit file: only `titleEn: "Differentiation"` was added. The book prints **no unit
  objectives, intro text or opener image** for unit 6. PDF 156 has only the unit banner and then
  goes straight into lesson ٦ − ١. So `objectives` stays `[]` and no intro, image or opener blocks
  were added.
* In-text exercises: تدريب (٦ − ١) (4 parts, p157) and تدريب (٦ − ٢) (p170) are book questions in
  their lessons, with inline `check` blocks at their places in the text.
* Added items in lesson blocks: one `remember` callout in u6l2 (a summary of the basic
  differentiation rules, `origin: added`) and the three scene placeholders. Everything else is the
  book's own text.

## Answers

Every book answer and every added numeric/MCQ answer was computed or checked with sympy:
limits, derivatives (difference against the stated result simplified to 0), implicit derivatives
at points, tangent/normal equations, proofs of the identities in تمارين (٦ − ٦) Q3, and the
nth-derivative formulas of تمارين (٦ − ٦) Q4, which were checked for n = 1…6 by direct
differentiation.

## Book errors, typos and assumptions

1. **تمارين (٦ − ١) Q1 (٨), p161:** `(س + ١) جتا(١ ÷ (س + ١))`, س → ∞. As printed (جتا) there is no
   indeterminate form and the expression tends to +∞. The intended function is almost certainly
   جا, which gives ١. The question (u6l1-q12, type `open`) answers the printed version (∞) and
   explains the جا reading with its answer ١.
2. **تمارين (٦ − ١) Q1 (٧), p161:** `√(١ − جتا ٢س) ÷ س`, س → ٠. The two one-sided limits are √٢
   and −√٢, so **the limit does not exist**. The answer says so (open question) and shows both
   sides.
3. **قاعدة (٦ − ١), p165:** the box prints «ءص/ءس = هـ'(ع) ، ع' = ءص/ءع × ءع/ءس», with a comma
   between هـ'(ع) and ع'. Read literally, this would say ع' = ءص/ءس. I transcribed it as the
   intended product «ءص/ءس = هـ'(ع) ع' = ءص/ءع × ءع/ءس» (an obvious typographic slip).
4. **p174:** «الدلة الأسية» was corrected to «الدالة الأسية», and «لايجاد»/«لانستطيع» were
   written «لإيجاد»/«لا نستطيع».
5. **Factorial, p181:** the book prints the old angle-factorial (e.g. «لـ٥»). It is written
   `\fact{٥}`, `\fact{ن}` as the brief requires. The answers of تمارين (٦ − ٦) Q4 use `\fact{…}`
   too.
6. **Set of rationals, p166 (نتيجة (١)):** the book prints «∀ ن ∈ ن» with a stylised letter ن for
   the rational numbers. It is kept as `\forall ن \in ن`. The integers set «ص» with a tilde under
   it is written `\underset{\sim}{ص}`. On p164 the interval names «س، ع، ص» also carry a tilde and
   are written `\underset{\sim}{س}` etc.
7. **تمارين (٦ − ٥) Q5 (٣), p176:** `لو س ÷ هـ^{٢س + ١}`. The «+ ١» sits at the height of the
   exponent, so I read the exponent as (٢س + ١). It is slightly ambiguous at print resolution; the
   explanation says which reading was used.
8. **تمارين (٦ − ٤) Q1 (د):** `س² + ص² = ٢سص` is really the line ص = س (the equation is
   (س − ص)² = ٠). The implicit derivative is ١. The answer notes this.
9. **تمارين (٦ − ٦) Q2 (جـ):** the point and slope involve π and √٣ (no neat numbers). The exact
   tangent and normal equations are given, with decimals for the point and slope.
10. Points: the book prints coordinate pairs right to left. They are written in logical order
    (س ، ص) in Arabic text, which reproduces the printed appearance.

## Uncertain or illegible text

* Nothing is illegible. The OCR text for this unit is unusable for mathematics, so every
  equation was read from the 150 dpi page images, with 300 dpi zooms of dense lines
  (p162, p164, p165, p168, p176 and others).
* p170: the rule box «ءص/ءس = − (مشتقة المعادلة على أساس أن ص ثابت) ÷ (مشتقة المعادلة على اساس أن
  س ثابت)» is transcribed with `\text{…}` inside the fraction.
* p171 and p181: the book's evaluation bar «ءص/ءس |(٠ ، ٠)» is written `\Big|_{(٠ ، ٠)}`.

## Not done / limitations

* The three scenes are proposals only (placeholders); the validator reports «scene not written
  yet (partial mode)» for them, which is expected.
* The unit review (`review.json`) and lessons u6l7–u6l9 belong to part B and were not touched.

## Verification

Independent check of part A (PDF 156–184, lessons u6l1–u6l6), done by a second agent.

**What was checked**

* Every page image 156–184 was compared with the lesson JSON, block by block. Dense lines were
  zoomed at 250–500 dpi: p157 (نتيجة (١)), p161 (Q1 (٧)/(٨)), p162 (مثال (٦ − ٥)), p166
  (نتيجة (١)), p168 (تمارين (٦ − ٣) Q3), p170 (the point in تدريب (٦ − ٢)), p173 (تذكّر أن),
  p176 (تمارين (٦ − ٥) Q3 and Q5), p180 (مثال (٦ − ٢٥) ي) and p184 (تمارين (٦ − ٦) Q4 and Q5).
* Completeness: all paragraphs, rules, examples with every solution step, the table and the figure
  are present and in order. No unit objectives, intro or opener exist in the book. Units 1–5 and 7
  have none either.
* Book coverage: 121 book questions, each with `page` and `source.ref`, matching the printed
  exercises: تدريب (٦ − ١) 4 and تمارين (٦ − ١) 19 + 3 + 1; تمارين (٦ − ٢) 11; تمارين (٦ − ٣) 4 + 3 + 2 + 6;
  تدريب (٦ − ٢) 1 and تمارين (٦ − ٤) 5 + 2 + 1; تمارين (٦ − ٥) 8 + 4 + 7 + 2 + 6; تمارين (٦ − ٦) 7 + 4 + 6 + 10 + 5.
* Answers: all 175 questions (121 book, 54 added) were recomputed independently with sympy
  (scratch scripts `chk.py`, `chk2.py`, `chk3.py`). This covered:
  * every limit, including both one-sided limits of Q1 (٧) and the جتا/جا versions of Q1 (٨);
  * every derivative, implicit derivative and value at a point;
  * the tangent and normal data;
  * the four "أثبت" identities of تمارين (٦ − ٦) Q3 and the value أ = −٤/٧;
  * every nth-derivative formula of تمارين (٦ − ٦) Q4, checked for n = 1…6;
  * every worked example in the lesson text.
  Every MCQ key, true/false value and correction, fill accept list, numeric tolerance, match and
  order item was also checked.
* Notation: every `<`, `>`, `\leq`, `\geq`, `\in`, `\to`, `\Rightarrow`, `\Leftrightarrow` is in
  logical form. Points are written (س ، ص) in logical order, checked against the curve equations,
  for example (−٢ ، ١) on ص² − ٢س − ٤ص = ١.
* Figure شكل (٦ − ١): both manual crops on p159 were rendered and inspected. They hold the whole
  graphs with their labels and no caption or body text. They were kept unchanged.
* Scene placeholders sit next to the content they explain. SCENES-a.md is concrete and buildable.

**Corrections made**

1. **p168, تمارين (٦ − ٣) Q3 (ب) (u6l3-q09), transcription and answer:**
   * The book prints «ء/ءس (ر'(ع))», with the prime, like part (أ). The file had dropped the prime
     and answered ء/ءس (ر(ع)) = ٣٦س − ٩.
   * The stem now reads ء/ءس (ر'(ع)). The answer is ر''(ع) × ءع/ءس = ٤ × ٣ = **١٢**.
   * A note in the model answer gives ٣٦س − ٩ for the ر(ع) reading.
2. **p166, نتيجة (١) (u6l3), notation:** the exponent set is the stylised «ن» with a tilde, the
   rationals, printed like the integers «ص~». It was `\forall ن \in ن` and is now
   `\forall ن \in \underset{\sim}{ن}`, consistent with `\underset{\sim}{ص}`. Item 6 above is
   superseded on this point.
3. **p180, مثال (٦ − ٢٥) (ي) (u6l6), transcription:** the minus sign is printed inside the numerator,
   «−[٠ − (−جا(س + ص))]». The file had it in front of the whole fraction. It is now as printed;
   the value is unchanged.
4. **p179, نتائج (٤) (u6l6), wording:** each of the 8 items was rewritten from «ص = … ⇒ ص' = …»
   to the book's wording «إذا كانت ص = … فإن ص' = …».
5. **Composition symbol (u6l3, u6l5 q20–q21, u6l6 q30–q32), notation:** the raw Unicode «∘» inside
   QMath was replaced by the QMath command `\circ`, in 38 strings. In the two plain-text places
   (the paragraph on p164 and مبرهنة (٦ − ٣)), «(هـ ∘ د)» is now inline math `$(هـ \circ د)$`.
6. **p172, تمارين (٦ − ٤) Q1 (د) (u6l4-q05), model answer:**
   * The old answer divided by (٢ص − ٢س) "where ص ≠ س". But the curve is exactly ص = س, because
     the equation is (س − ص)² = ٠, so that divisor is zero at every point.
   * The answer now shows the formal implicit step and then justifies ءص/ءس = ١ rigorously from
     ص = س. The result is unchanged.

No missing content and no wrong figure crops were found. The added questions (54, 8–10 per
lesson) were all correct and unambiguous, so none were rewritten.

**Still uncertain (unchanged from the conversion)**

* p161 Q1 (٨): the book prints جتا, which gives +∞. جا, giving ١, is probably intended. Both are
  answered.
* p165 قاعدة (٦ − ١): the printed comma between هـ'(ع) and ع' is read as a product.
* p176 Q5 (٣): the exponent is read as (٢س + ١).
* p168 Q3 (ب): the printed ر'(ع) may itself be a slip for ر(ع). The printed version is answered
  and the other is noted.

Validation: `python3 tools/qbook.py validate books/mathematics-12/src --source --partial` gives
0 errors. The only warnings from this part's files are the three expected «scene not written yet
(partial mode)» warnings for the scene placeholders.

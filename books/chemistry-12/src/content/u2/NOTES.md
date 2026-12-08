# Unit 2: extraction notes for «الطاقة الحرارية المصاحبة لتغيرات المادة»

- **Book:** chemistry-12.
- **Unit range:** PDF 24–43 (printed 22–41, so printed = PDF − 2). Every `page` value in the JSON files is a PDF page index.
- **Duties:** the whole unit, `unit.json` and `review.json` (تقويم الوحدة, PDF 42–43).

## Lessons written

| id | Title | PDF pages (stub) | PDF pages (written) | Why the boundary moved |
|---|---|---|---|---|
| u2l1 | صور الطاقة وتحولاتها | 25–27 | 25–28 | The definition of «درجة الحرارة» sits at the top of PDF 28, before the heading «السعة الحرارية والحرارة النوعية». |
| u2l2 | السعة الحرارية والحرارة النوعية | 28 | 28–29 | The worked copper example «مثال» is on PDF 29, before «التفاعلات الكيميائية وحرارة التفاعل». |
| u2l3 | التفاعلات الكيميائية وحرارة التفاعل | 29–32 | 29–32 | No change. |
| u2l4 | أنواع التغيرات الحرارية | 33–36 | 33–37 | The end of the bomb-calorimeter text and «أهمية معرفة حرارة الاحتراق القياسية للمواد» are at the top of PDF 37, before the «حرارة التكوين القياسية» banner. |
| u2l5 | حرارة التكوين القياسية وعلاقتها بثبات المركب | 37 | 37–38 | The «ملاحظة» on the standard state, table ٢-٢ and its footnote are on PDF 38, before «حساب حرارة التفاعل». |
| u2l6 | حساب حرارة التفاعل | 38–41 | 38–41 | No change. It starts at the banner near the foot of PDF 38. |
| review | تقويم الوحدة | 42–43 | 42–43 | No change. |

- No lessons were merged or split. The ids, the titles and the lesson list in `unit.json` are unchanged.

`unit.json` now has:
- `titleEn` «Thermochemistry»;
- all 9 objectives copied word for word from PDF 24, except for the typo fix listed below;
- `intro` «الكيمياء الحرارية (Thermochemistry)», the opener's subtitle;
- `image` and one opener image block, `fig:p024-2`: four photos labelled «تفاعلات طاردة للحرارة» and «تفاعلات ماصة للحرارة».

The `titleEn` values for lessons l2 («Heat Capacity and Specific Heat») and l5 («Standard Heat of Formation…») come from the English words printed in the book's banners. I translated the others (l1, l3, l4, l6).

## Counts

| Item | l1 | l2 | l3 | l4 | l5 | l6 | Unit / review | Total |
|---|---|---|---|---|---|---|---|---|
| Top-level blocks | 38 | 14 | 43 | 55 | 10 | 34 | 1 opener | **195** |
| Image blocks | 4 | 0 | 1 | 2 | 0 | 0 | 1 opener | **8** |
| Book questions (in lessons) | 9 | 2 | 5 | 6 | 1 | 0 | — | 23 |
| Review questions | — | — | — | — | — | — | 20 | 20 |
| Added questions | 9 | 9 | 9 | 9 | 9 | 9 | — | **54** |

- **Blocks:** with the blocks nested inside examples, l2 has 18 blocks and l6 has 49.
- **Images:** the figure blocks are figs. ٢-١ to ٢-٧ plus the opener.
- **Book questions:** 23 in the lessons plus the 20 review questions gives **43**.
  - The 20 review questions are the 11 printed questions, with Q3 split into a–e, Q5 into a–c, Q9 into a–c and Q10 into a–b.
  - Every in-text question gets a `check` block at its position, except u2l1-q06, as explained under "Questions answered with an assumption".
- **Added questions:** each one has `source.kind: "generated"`, a difficulty and an explanation.
- **Scene placeholders:** 5, in l2, l3, l4 (two) and l6. See SCENES.md.
- **Added callouts:** 6, all marked `origin: "added"`:
  - l1: NH₄NO₃ decomposition;
  - ~~l2: the copper arithmetic~~ (removed at verification, so there are now 5 added callouts);
  - l3: HI and I₂(g);
  - l4: the NaOH value;
  - l4: the bomb pressure;
  - l6: the Hess cancellation tip.
- **Numeric answers:** I checked every numeric answer and every worked example in Python:
  - example (١) gives −847.6;
  - example (٢) gives −566;
  - the Hess sum gives −1367;
  - r07 gives −74.3, r10a gives −56.47 and r10b gives −6535.6;
  - the r11 sum gives −890.8;
  - the added questions: 178.4, −726.5, −26.8, −110.5, −112.94, +44.0, −92.38, 363.3, 11.54, 132, 5225, 20, 0.45, 80 and 898.

## Figures

- Every figure uses the auto-detected box from `figures.json`:
  - `p024-2` (opener);
  - `p025-3` (٢-١);
  - `p026-1` (٢-٢);
  - `p026-3` (٢-٣);
  - `p027-2` (٢-٤);
  - `p031-1` (٢-٥);
  - `p034-1` (٢-٦);
  - `p036-3` (٢-٧).
- I ignored the other boxes in the range. They are banners, title bars, objective, note and question frames, table ٢-١, table ٢-٢ and equation lines, all of which were transcribed as text, tables or equations.
- I did not need any manual `crop:`.
- Fig. ٢-٥ (two enthalpy diagrams) and fig. ٢-٦ (the heating curve) contain Arabic labels. I kept them as images and described them in the alt text.

## Errors found in the book and how I handled them

**Errors I explained in an added note or in the answer**

| Page | Problem | Handling |
|---|---|---|
| ~~PDF 29~~ | **Withdrawn at verification:** this was a misreading, not a book error. The mass is printed ٩٥٫٤٩ جم (95.49 g), and 849 / (95.49 × 23) = 0.387, as the book says. See the Verification section. | The mass is corrected, and the note «تنبيه على أرقام المثال» and the scene-tour step that relied on it are removed. |
| PDF 33 | The heat of solution of NaOH is printed as **−445.1** KJ/mole. The real value is about −44.5 kJ/mol, so the decimal point is misplaced. | Transcribed as printed, with an added note. No question uses the value. |
| PDF 32 | ½H₂(g) + ½I₂(g) → HI(g) is given ΔH = +25.9. That is the formation value from solid iodine. From iodine vapour the reaction is slightly exothermic (about −5). | Added a note. Book questions q04 and q05 use the printed +25.9, as the book intends. |
| PDF 26 and the opener | The decomposition of NH₄NO₃ to N₂O and H₂O is presented as needing heat. The opener calls it «ماصة». It needs heat only to start; overall it is exothermic (about −36 kJ/mol from heats of formation). | Added a note. The text is unchanged. |
| PDF 36 | The bomb calorimeter is said to work with oxygen at «(١ جو)». Real bombs are filled at about 20–30 atm. | Added a note. The text is unchanged. |
| PDF 43, Q11a | CH₄ → **C(g)** + 2H₂ with +74.3. It should be C(s), since +74.3 is −ΔH°f(CH₄) and step b starts from C(s). | The stem is transcribed as printed. The model answer uses C(s) and the explanation says why. |

**Errors I corrected silently, and also list here**

| Page | Problem | Handling |
|---|---|---|
| PDF 41, eqs. (2) and (4) | The state of H₂O and CH₃COOH is printed as «(1)», the digit one. | Written as `(l)`. |
| PDF 42, Q7 | The state of H₂O is printed as «(1)». | Written as `(l)`. |
| PDF 42–43, Q7 and Q10 | They cite «جدول (٢)». | The stems say «الجدول (٢-٢)», which is the only table of formation heats, and the explanations mention the change. |

**Typos corrected**

| Where | Printed | Corrected to |
|---|---|---|
| PDF 25 | «الطاقة الحررية» | «الطاقة الحرارية» |
| PDF 25 | «القدرنفسه» | «القدر نفسه» |
| PDF 24, objective 3 | «قانون الحراررة النوعية» | «قانون الحرارة النوعية» |
| PDF 28, specific-heat definition | «لرفع درجة جرام» | «لرفع درجة حرارة جرام» |

**Spelling kept as printed**
- The book spells aluminium «الألومنيوم» in table ٢-١ but «الألومينيوم» in table ٢-٢ and example (١). I kept each spelling as printed.

## Questions answered with an assumption

- **Standalone stems:** in-text questions that say «الشكل السابق» (for example u2l1-q01 on PDF 25) name the figure instead, «الشكل (٢-١)», so the question makes sense in the question bank.
- **u2l1-q06, «ما علاقة حدوث التفاعل الكيميائي بالطاقة؟» (PDF 26):** this is printed as a heading-question that the next paragraph answers. I kept it as a sub-heading and also as a book question, without a `check` block, because the answer immediately follows.
- **r09b, NaHCO₃:** «الحرارة الممتصة هي ١٢٩ كيلو جول/مول». I wrote 2NaHCO₃ → Na₂CO₃ + H₂O(g) + CO₂ with ΔH = +129 kJ for the equation as written (per mole of reaction). This is the usual textbook value; the explanation says so.
- **r09a:** I assumed CaO(s) + H₂O(l) → Ca(OH)₂(s).
- **r09c:** I assumed water is liquid, to match the book's propane equation on PDF 36.
- **r10b:** the answer is −6535.6 kJ for the equation as written (2 mol C₆H₆). The explanation also gives −3267.8 kJ per mole of benzene.
- **r05c and u2l3-q04/q05 (drawing questions):** the model answers describe the diagram in words, by analogy with fig. ٢-٥.
- **u2l3-q04 and q05:** they use the printed ΔH = +25.9.

## Presentation decisions

- **Illustrative «مثال» passages that ask no question:**
  - These are H₂/O₂ (PDF 31), HI (PDF 32) and NH₄NO₃/NaOH dissolution (PDF 33).
  - Each is written as an h3 «مثال:» followed by paragraphs and equations.
  - I used `example` blocks only for real worked problems: copper (PDF 29) and مثال (١) and مثال (٢) (PDF 39–40).
- **Hess's law (PDF 41):** the book strikes out CH₃CHO and CH₃COOH with blue strokes in eqs. (2)–(4). There is no strike-out command in QMath, so I did not reproduce the strokes. An added tip callout explains the cancellation instead.
- **Activity «نشاط (٢-١)» (PDF 33):** the book prints only «نفِّذ النشاط الخاص بحرارة الذوبان.», and that is transcribed as is. The activity itself is not in this book (probably in the lab manual), so it has no steps.
- **Equations that mix Arabic words with ΔH:**
  - The renderer lays out RTL math token by token. To keep these equations from being mirrored:
    - Equations containing Latin symbols use `dir: "ltr"` with the Arabic inside `\text{}`.
    - In purely Arabic word-equations, ΔH is written as `\text{ΔH°}`.
  - This affects the l3 ΔH equations with `\underset`, the l4 vaporisation equation, the three ΔH°f lines in example (٢), and the RTL working lines of examples (١) and (٢).
  - The digits and the Arabic decimal separator «٫» follow the book.
- **Table ٢-٢:**
  - Formulas are inline math.
  - Signed values are written as math, for example `$-٢٨٥٫٨$`.
  - The «٠٠٫٠٠» entries and the asterisks on «البروم *» and «الكربون *» are kept, and the asterisk footnote follows the table as a paragraph.

## Uncertain or illegible text

- Nothing illegible. Every page was read from the rendered page and zoomed where needed: the equation subscripts on PDF 33–36 and 40–41, and the activity label on PDF 33.
- On PDF 41 the blue cancellation strokes partly cover some state symbols. I read them from context: all are (l).

## Not done

- The 3D scenes themselves. The five proposals are in `SCENES.md`, and placeholders are in the lessons; the validator warns «scene not written yet» in partial mode, which is expected.
- The physical activity «نشاط (٢-١)», which has no content in this book.

## Verification

An independent check of the whole unit, PDF 24–43, against `VERIFY_BRIEF.md`.

### What I checked

- **Text:** every page image from PDF 24 to 43, side by side with `unit.json`, `l1`–`l6` and `review.json`. I compared every paragraph, definition, note box, list, table cell, equation, example step and question with the page. I zoomed into the page at 300–600 dpi wherever a detail was in doubt.
- **Numbers:** I decoded every Arabic-Indic number in the PDF's text layer, with the characters sorted by their x position, so the digit groups come out in their true order. Every number in the unit matches the transcription, except the copper mass below. The Latin equations (ΔH values, formulas, coefficients and state symbols) match `figures.json` `english` on every page.
- **Answers:** I recomputed in Python all 21 `numeric` answers, the three worked examples (copper, −847.6, −566), the Hess sums (−1367 and −890.8) and the values in the added notes (NH₄NO₃ ≈ −36, HI from I₂(g) ≈ −5). I also reviewed every `mcq` key, `truefalse` value and `correction`, `fill` accept list, `match` and `order` key and every `modelAnswer`, 97 questions in all. r09b's +129 kJ is consistent with 2 NaHCO₃ → Na₂CO₃ + H₂O(g) + CO₂ (+129.4 with ΔH°f(NaHCO₃) = −947.7).
- **Figures:** I rendered all 8 figure references (opener, ٢-١ to ٢-٧). Each contains the whole figure with its labels and no caption or body text. No figure is missing.
- **Math direction:** I scanned all QMath in the unit for right-to-left expressions that mix Latin symbols with Arabic, which would be mirrored. None remain; the arrow-condition `\text{حرارة}` in u2l1-q05 does not make that formula right-to-left.
- **Structure:** every book question has a `page` and a `source.ref`, and every `check` id resolves. Each `fill` has as many blanks as accept lists, and each lesson has 9 added questions.

### Corrections

| Page | Where | What was wrong | Fix |
|---|---|---|---|
| PDF 29 | u2l2, copper example (the problem and solution lines 2–3) | **Misread number.** The mass is printed ٩٥٫٤٩ جم. I confirmed this in the text layer (`95[49` in visual order) and in a 600 dpi crop, where the group «٩٥» stands to the left of «٤٩». The converter read it as ٤٩٫٩٥. With 95.49 g, 849 / (95.49 × 23) = 0.3866 ≈ **0.387**, so the book is right. | Wrote ٩٥٫٤٩ in all three places. Removed the added note «تنبيه على أرقام المثال», which claimed a book error, and removed the cross-reference in the example's `answer`. |
| PDF 29 | SCENES.md, specific-heat scene, tour step 3 | The step was built on the misreading: it computed 0.739 and then "fixed" the mass to 95.4 g. | Rewritten with m = ٩٥٫٤٩ جم, giving c ≈ ٠٫٣٨٧. The page reference now cites the book's real questions «قارن بين الحرارة النوعية للماء…» and «عند تسخين جرام واحد من الرصاص…» instead of a nonexistent «ابحث في الجدول…». |
| PDF 35 | u2l4, heading «حرارة الاحتراق القياسية» | The symbol was written ΔH°c, but the book prints ΔH°C. | ΔH°C. |
| PDF 33 | u2l4, added NaOH note | It argued from an unrelated comparison with H₂ combustion. | Reworded: the decimal point is shifted one place, and the known value is ≈ −44.5 kJ/mol. |
| PDF 36 | u2l4-g06 (fill) | Both blanks accepted both answers, so "CO2 / CO2" or "الماء / الماء" were graded correct. | Rewritten with two distinct blanks: water (from organic combustion) and oxides (from burning elements). |
| PDF 39 | u2l6-g02 (numeric, −726.5) | «احسب حرارة احتراق الميثانول» invites the positive magnitude 726.5, which the grader would reject. | The stem asks for $\Delta H^{\circ}$ of the combustion. |
| PDF 42 | u2-r05a | The book's «− ٥٦٫٥» was written in Western digits. | `$-٥٦٫٥$` as printed. r05b and r05c keep `$\Delta H = -56.5$`: they are written by the converter, and Arabic digits there would make the formula right-to-left and mirror ΔH. |
| PDF 26 | u2l1-q06 `source.ref` | It cited the printed page «ص ٢٤», which conflicts with the PDF-index `page` values used everywhere else. | «سؤال داخل الدرس — قبل تعريف النظام والوسط المحيط». |

Earlier sections of these notes were amended to match: the PDF 29 row in "Errors found in the book" is marked withdrawn, and the list of added callouts drops the copper note, leaving 5.

### Still uncertain or kept as printed

- **PDF 33, NaOH heat of solution −445.1:** kept as printed, with the added note. No question uses the value.
- **PDF 32, HI from I₂(g), +25.9:** kept as printed, with the added note. Questions q04, q05 and g04 use the printed value.
- **PDF 38, ΔH°f(NO₂) = +33.9:** this is an older table value (modern tables give ≈ +33.2). It is kept, because the review answers (r10a −56.47) and g08 follow the book's table.
- **r09b:** "129 kJ/mol" is read as per mole of reaction (2 mol NaHCO₃). This is still an assumption, stated in the explanation.
- **u2l1-q06:** a heading-question answered by the next paragraph. It has no `check` block, as before.
- **Validator:** 0 errors. The only u2 warnings are the 5 expected «scene not written yet» placeholders.

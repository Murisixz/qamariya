# Unit 3 «الاحتمالات»: extraction notes

Source: `original/mathematics-12.pdf`, PDF pages 76–105 (printed pages 74–103). One agent did the
whole unit. Its duty was `review`.

## Lessons written

| id | title | PDF pages | remarks |
|---|---|---|---|
| u3l1 | بعض المبرهنات الأساسية في الاحتمالات | 76–80 | Theorems 3-1 to 3-4, Results 1–3, تدريب 3-1 to 3-3, Examples 3-1 and 3-2, exercises 3-1 |
| u3l2 | بناء النموذج الاحتمالي | 81–88 | The exercises «تمارين ومسائل (3 – 2)» continue onto the top of p88 (Q10 ثانياً, Q11), so `pages` is [81, 88] instead of the planned 81–87 |
| u3l3 | الاحتمال الشرطي وقانون الضرب والحوادث المستقلة | 88–94 | Starts halfway down p88 |
| u3l4 | متتاليات التكرارات المستقلة وقانون الاحتمال الثنائي | 95–99 | |
| u3l5 | السحب مع الإعادة وبدون إعادة | 100–105 | |

No lessons were merged or split.

`unit.json`:
- `titleEn` is «Probability».
- `objectives` stays `[]`, because this book prints no unit objectives.
- There is no `intro` and no `image`. The unit has no opening page or photo; the first lesson heading
  appears directly on PDF p76.

`review.json` stays `{"questions": []}`. The book has no review exercises at the end of unit 3; the
next unit starts right after p105.

## Counts

| | l1 | l2 | l3 | l4 | l5 | total |
|---|---|---|---|---|---|---|
| top-level blocks | 50 | 23 | 25 | 19 | 19 | **136** |
| blocks incl. nested (example solutions, callouts) | 71 | 78 | 90 | 62 | 58 | 359 |
| figures (image blocks) | 1 | 1 | 1 | 0 | 2 | **5** |
| book questions | 20 | 40 | 21 | 14 | 35 | **130** |
| added questions (`generated`) | 10 | 9 | 10 | 9 | 9 | **47** |
| scene3d placeholders | 1 | 1 | 2 | 1 | 1 | 6 (5 distinct scenes) |

**Book questions.** These are one question per answerable part, numbered `uNlK-qNN` in book order.
Each `source.ref` reads «تمارين ومسائل (3 – k) — السؤال n (part)».
- The تدريب exercises are u3l1-q01…q03 (تدريب 3-1 to 3-3, proofs) and u3l2-q01 (تدريب 3-4). They
  are placed in the text with `check` blocks.
- Every numeric answer was computed with exact fractions in Python (`fractions.Fraction`, `math.comb`).
- Numeric questions expect a decimal. The tolerance is relative 0.01, absolute 0.0006; for very
  small answers the absolute tolerance is 0.0002. The hint tells the student to enter the fraction as
  a decimal, and the explanation gives the exact fraction.

**Figures.** All five are manual `crop:` boxes. The automatic boxes were wrong or missing. Each crop
was rendered and checked by eye.
- شكل (3 – 1), p77: Venn diagram.
- شكل (3 – 2), p85: tree for the three children.
- شكل (3 – 3), p91: tree for مثال (3 – 10).
- شكل (3 – 4), p102: general rhombus.
- شكل (3 – 5), p102: rhombus with the numbers of مثال (3 – 19).

The printed caption «شكل (3 – n)» is left out of the crop. It is given as the `caption`.

## Errors in the book and how they were handled

- **p77, proof of Theorem 3-2:** the last two lines print «جا(أ)» (sine) instead of «حا(أ)», as in
  `1 = حا(أ) + جا(أ̄)` and `حا(أ̄) = 1 − جا(أ)`. Corrected to حا silently in the equations.
- **p93, مثال (3 – 11):** the second-to-last line prints «− جا(أب)» instead of «− حا(أب)». Corrected.
- **p90, مثال (3 – 9):** the book writes `حا(ب₂) = 4/51 = حا(ب₂ | ب₁)`. Strictly, 4/51 is only the
  conditional probability. It is transcribed as printed; the final answer 8/663 is correct. (Verification added an `origin: "added"` note callout after the example that states this.)
- **p102, مثال (3 – 19):** the book gives 1088/2300 = 0.4730. The exact value is 0.47304…, so the
  printed figure is rounded. It is kept as printed.
- No other arithmetic errors were found. Every worked example was re-computed:
  - 3-7: 1/2, 1/3, 1/7, 3/4
  - 3-9: 8/663
  - 3-10: 17/50, 21/50, 12/25, 7/8
  - 3-12: 1/4 ≠ 1/12
  - 3-13: 15/64, 11/32, 1/64, 63/64
  - 3-14: 0.216, 0.288, 0.432, 0.648
  - 3-15: 560/2187, 128/2187, 2059/2187
  - 3-16: 1/16, 15/16, 3/8
  - 3-17: 0.216, 0.288, 0.784
  - 3-18: 4/9, 2/9, 4/9, 5/9, 8/9, 5/9
  - 3-19: 1088/2300
  - 3-20: 3/10, 3/5
  - Examples 3-1 to 3-6 in l1 and l2

## Notation decisions

- **Mirrored relation glyphs.** The RTL book prints ⊃ ⊇ ≤ ≥ mirrored. They are written in their
  logical sense, with the open side facing the larger set or quantity, and checked against the
  context:
  - مثال (3 – 12): أ ⊂ ب, since 1/4 < 1/3.
  - Result 2: ب ⊆ أ ⇒ حا(ب) ≤ حا(أ).
  - «على الأقل» → `\geq`.
- **⟸ / ⟹.** The book's blue arrow is written `\Rightarrow`, which is its logical meaning.
- **Combinations.** Written `{}^{ن}ق_{ر}` as printed. The alternative binomial notation on p102 is
  `\binom{ن_{1}}{س}`. Permutations, used in one of my explanations (3-5 Q12), are written
  `{}^{9}ل_{5}`.
- **Event labels.** These are kept as printed: أ، ب، جـ، ء، هـ، و، and ط، ك in مثال (3 – 18). Note
  the hamza «ء» for the fourth event.
- **Highlights.** The book's blue highlighted terms are marked `==…==`: الاحتمال الشرطي، حادثتان
  مستقلتان، قانون الاحتمال الثنائي، السحب مع الإعادة، السحب بدون إعادة.
- **Missing fields.** No `termEn` is given, because the unit prints no English terms. Definitions
  carry their number inside the text: «تعريف (3 – 3): …».

## Book questions answered with an assumption

The book prints no answers. Where the wording is ambiguous, the explanation states the reading used,
and gives the alternative result where one exists.

- **3-2 Q4(د)** «ظهور كتابتين متتاليتين»: read as *at least* two consecutive tails, giving 3/8. If it
  means exactly two consecutive tails, the answer is 1/4. The explanation mentions this.
- **3-2 Q11 ثانياً (أ)** «لدى الأسرة بنتان»: read as exactly two girls, giving 3/8. Boy and girl are
  assumed equally likely, giving 16 equiprobable points.
- **3-3 Q4, Q5** («واحد تلو الآخر»): drawn without replacement, since nothing says the items are put
  back.
- **3-3 Q8:** each box is chosen with probability 1/2, which follows from «متجانسان». Bayes' rule
  gives 10/19.
- **3-3 Q11:** the 9 ordered pairs of winners are *not* equiprobable. The two races are taken as
  independent: حا(جـ ثم أ) = 1/6 × 1/2 = 1/12.
- **3-4 Q4** (6 children): boy and girl equally likely (p = 1/2), as in مثال (3 – 16). This gives
  5/16 and 11/32.
- **3-5 Q3:** the 3 balls are drawn together (without replacement), giving 10/21. The explanation
  also gives the with-replacement value, 100/243.
- **3-5 Q5 (ب)** «إحدى الكرات المسحوبة سوداء»: read as *exactly one* black, giving 36/125 with
  replacement and 27/91 without.
- **3-5 Q8:** drawn without replacement, giving 4/13 and 9/13.
- **3-5 Q9 (2)** «من عدن أو صنعاء»: all three members come from Aden or Sana'a, i.e. none from Taiz,
  giving ¹⁶C₃/²⁵C₃ = 28/115. The alternative reading, «all from Aden or all from Sana'a», gives 7/115;
  it is mentioned in the explanation.
- **3-5 Q9 (3)** «من صنعاء وتعز»: all three come from Sana'a and Taiz with *both* represented, giving
  765/2300 = 153/460. If all three may come from the same one of these two governorates, the answer
  is ¹⁹C₃/²⁵C₃ = 969/2300. The explanation mentions this.
- **3-5 Q12:** five-digit numbers with distinct digits from {1…9}. By symmetry each digit is equally
  likely in the units place: 5/9, 4/9, 1/9.

## Other remarks

- **Exercise headings.** Each «تمارين ومسائل (3 – k)» heading is followed by a short pointer
  paragraph (`origin: "added"`) that sends the student to the questions section, where the exercises
  are.
- **Scene placeholders.** Five scenes are proposed in `SCENES.md`. `u3-venn-probability` is placed
  twice: in l1 p79, and in l3 p89 for its conditional mode. All validator warnings for u3 are the
  expected «scene not written yet (partial mode)».
- **Uncertain text.** No text was illegible. The page images are clean, and all pages 76–105 were
  compared with the JSON after writing.
- **Validation.** `python3 tools/qbook.py validate books/mathematics-12/src --source --partial` gives
  0 errors in the u3 files. The only u3 warnings are the six scene-not-written-yet placeholders.

## Verification

An independent verifier checked the unit after conversion.

**What was checked**
- Every page image of PDF 76–105 was compared with the five lesson files: text, headings, theorem,
  result and definition boxes, every example solution line, and every question and part. Details
  were zoomed at 300–900 dpi where the 150 dpi image was unclear (p80 exercise parts, p81 sum
  limits). An automatic word comparison against the OCR found no missing paragraphs.
- Notation direction: every `\subset`, `\subseteq`, `\leq`, `\geq`, `\in` and arrow was checked against
  the printed glyph and the context. All are written in their logical sense: p77 Result 2
  (ب ⊆ أ), p80 Q4(2) (ب ⊂ أ) and Q6 (أ ⊂ ب), p89 مثال (3 – 8) and p93 مثال (3 – 12) (أ ⊂ ب),
  p96, p97 and p98 «على الأقل» (س ≥ k).
- Answers: every numeric answer (book and added, 127 questions) was recomputed with exact fractions in Python
  (`fractions`, `math.comb`, enumeration of dice/coin spaces). All match except the one fixed
  below. The open model answers (sample spaces, proofs, independence check 3-3 Q10(4)), the mcq
  keys, the truefalse values and corrections, and the fill accept lists were checked by hand. The
  worked examples 3-1 to 3-20 were recomputed.
- Rounding: each numeric value was tested against the app's grader (`max(rel·|v|, abs)`), to
  confirm that the answer rounded as the hint asks is accepted.
- Figures: all five `crop:` references were rendered with pymupdf and viewed. Each shows the whole
  figure with its labels, and no caption or body text.
- Coverage: all exercise sets 3-1 to 3-5 and تدريب 3-1 to 3-4 are present (130 book questions).
  The unit has no objectives, no opener and no end-of-unit review: p106 starts unit 4.
- Scene placeholders and SCENES.md: the placement and the example numbers were checked
  (e.g. 3 × 0.68² × 0.32 ≈ 0.444 in scene 5).

**Corrections**
1. **Transcription, p80, تمارين (3 – 1) Q6(2)** (`u3l1-q19`): the book prints حا(أ̄ب), with the bar
   over أ; this was confirmed at 900 dpi. The file had حا(أب̄), answer 0. The stem now reads
   `حا(\bar{أ}ب)` and the answer is **0.4**. The explanation notes that this event is the same as part
   (3), and that the reading حا(أب̄) would give 0.
2. **Transcription, p82** (`u3l2`, uniform probability paragraph): «الفضاءات ذات الاحتمالات
   المتساوية» and «دالة الاحتمال المنتظمة» were marked `==highlight==`, but the book prints them as
   plain text. The highlight was removed.
3. **Book error made explicit, p90, مثال (3 – 9)** (`u3l3`): an added `note` callout after the
   example explains that 4/51 is the conditional probability حا(ب₂ | ب₁), not حا(ب₂).
4. **Added question, `u3l3-g06`**: the answer 1/221 ≈ 0.0045 was rejected when rounded to three
   decimals (0.005), which is what the hint asked for. The hint now asks for four decimals.
5. **Added question, `u3l2-g02`**: the explanation named the choices «الثالث / الثاني / الرابع»,
   which breaks when the app shuffles them. It now names each choice by its values.
6. **Added question, `u3l3-g05`**: the correction was unclear about the case حا(أب) = 0. It now
   reads: when حا(أب) ≠ 0, the two conditional probabilities are equal only if حا(أ) = حا(ب).
7. **Added question, `u3l4-g08`**: the accept list now also takes the exact fraction ٨/١٢٥.

Counts by kind:
- missing content: 0
- transcription: 2
- notation: 0
- answers: 1 (`u3l1-q19`, as part of correction 1)
- figures: 0
- added questions: 4
- book-error note: 1

**Still uncertain**
- p80 Q6(2) and Q6(3) now ask for the same event (أ̄ب = بأ̄). The book probably meant حا(أب̄) = 0
  for part (2), but the printed text is followed.
- The ambiguous readings listed above stay as the converter chose them, with the alternative
  answers given in the explanations: 3-2 Q4(د), 3-5 Q5(ب), and 3-5 Q9(2) and (3).


# Unit 1 «المحاليل وطرق تحضيرها»: extraction notes

Source: `original/science-9-part1.pdf`, PDF pages 8–21 (printed 7–20; PDF = printed + 1). One agent
(batch A) converted the unit. Duties: `review`, `front`.

## Lessons written

| id | title | PDF pages | remarks |
|---|---|---|---|
| u1l1 | المحلول ومكوناته | 9–15 | نشاط (١)–(٣), the framed boxes on p12 and p14, «اختبر نفسك» (p14–15) |
| u1l2 | أهم أنواع المحاليل وطرق تحضيرها | 16–20 | نشاط (١)–(٣), «تحذير» box, and «خلاصة الوحدة» (p20) |

No merge or split. «خلاصة الوحدة» (PDF 20) is printed at the end of lesson 2's pages; it is kept at the
end of u1l2 as a `callout` (`variant: summary`, title «خلاصة الوحدة»), every paragraph verbatim.

`unit.json`: `titleEn` "Solutions and Methods of Preparing Them"; `objectives` = the four questions of
the unit opener (PDF 8) verbatim; `image` = the opener photo (coloured solutions in laboratory glassware),
`crop:8:0.19,0.364,0.813,0.666`. No `intro` (the opener has no text besides the objectives).

`front.json` (front duty): description (written), credits from PDF 2 (authors, reviewers, coordination,
proof-reading, art direction), edition «١٤٤٢هـ – ٢٠٢١م», foreword «تقديم» (PDF 4) and preface «مقدمة»
(PDF 5) as paragraph blocks. The national anthem (PDF 3), contents (PDF 6–7), closing page (169) and
back page (170) are not transcribed.

## Counts

| | u1l1 | u1l2 | review | total |
|---|---|---|---|---|
| top-level blocks | 27 | 17 | – | 44 |
| blocks incl. nested (callout blocks) | 34 | 22 | – | 56 |
| figures (image blocks) | 6 | 3 | – | 9 (+1 unit opener image) |
| book questions | 14 | 3 | 10 | 27 |
| added questions (`generated`) | 9 | 10 | – | 19 |
| scene3d placeholders | 2 | 2 | – | 4 |

Book questions:
- u1l1: «اختبر نفسك» س١–س٦ (س٤ split into its four ✓/✗ statements → 4 `truefalse`), plus five
  in-text questions printed outside the activities (p9 «متى يكون المخلوط محلولاً؟», the p10 box
  «فلماذا يا ترى؟», the p13 questions on figures ٤ and ٥ (two questions), «مم يتكون المحلول؟»),
  `source.ref` «سؤال في متن الدرس».
- u1l2: three in-text questions that introduce the activities (salt solution, acid solution, gas in
  liquid). The lesson has no end-of-lesson exercises.
- review.json «تقويم الوحدة» (PDF 21): س١, س٢, س٣ split into its three «علّل» parts (r03a–c), س٤ split
  into acid / salt / alkaline solution (r04a–c), س٥, س٦ (model answer is a comparison table). Each has
  `lesson`.
- The questions inside the activities stay in the activity `steps`; after each of the six activities an
  added «ماذا يُتوقَّع أن تلاحظ؟» callout gives the expected observation and conclusion.
- The p9 prompts «انظر إلى الشكل (١)، وصف ما تشاهده فيه» and «أي من هذه المواد نقية؟…» are kept in the
  text but not made quiz questions: the photo (glass with white sediment, glass with brown water and
  sediment, a metal strip with nails, blue-black rock) does not identify its substances clearly enough
  for a reliable answer.

## Figures

All nine lesson figures were rendered and checked. Auto boxes used where they were exact: `fig:p009-2`
(شكل ١), `fig:p017-1`, `fig:p018-1`, `fig:p019-1`. Manual crops: p10 شكل (٢) (the auto box clipped into
the text), p11 شكل (٣) (the caption is inside the blue frame, so the crop stops above it), p13 شكل (٤)،
(٥)، (٦) (not detected). The auto boxes p014-1 (the «اختبر نفسك» heading panel) and the footer
ornaments (pNNN-2/-3) were rejected.

## Text decisions, typos

- Obvious typos corrected: p9 «غير نقيه» → «نقية»; p17 «إملأ» → «املأ»; p16 objective «لأجراء» →
  «لإجراء»; p20 «هيدوركسيد» → «هيدروكسيد», «الايثر» → «الإيثر»; p16 «(Na OH)» → `NaOH`.
  Front matter: «أعتمد» → «اعتمد», «بأذن الله» → «بإذن الله», «الإعتبار» → «الاعتبار», «علي تنمية» →
  «على تنمية».
- Kept as printed (style, not errors): «وكثيراً من المخاليط تسمى محاليل» (p9), «كأساً آخراً» (p18).
- The framed boxes (p12, p14) are `callout` `important` with their paragraphs; the definition of المحلول
  inside the p12 box is a `definition` block.
- The «تحذير» box (p18) is a `callout` `warning` (book text).

## Errors in the book / additions

- No scientific errors found. Safety notes were added inside the expected-observation callouts:
  tasting in نشاط (٢) of u1l1 (do it at home with kitchen sugar only), and the caustic sodium hydroxide in
  نشاط (١) of u1l2.
- The book calls the copper-sulfate solution a «محلول ملحي» and also dissolves NaOH in the same
  activity: the expected-observation note names the NaOH solution an alkaline solution, as the summary
  (p20) does.

## Answers written with an assumption

- u1l1-q13 (س٥): «مسحوق البن الصافي» is read as ground coffee (not instant coffee): it colours the water
  but most of it does not dissolve and settles, so it is classed with chalk as a heterogeneous mixture.
  The explanation says so.
- u1l1-q12: the statement says «من مادتين»; it is accepted as true (a solution may contain more than two
  substances, the explanation notes this).

## Not done

- Nothing outstanding. The four scenes are proposals only (see SCENES.md).

## Verification

Independent check by verifier batch T1 (2026-12-08).

**Checked:** every page image PDF 8–21 against `unit.json`, `l1.json`, `l2.json`, `review.json`
(objectives, every paragraph, the framed boxes, the three activities of each lesson with all steps and
materials, the «تحذير» box, «خلاصة الوحدة», «اختبر نفسك» س١–س٦, «تقويم الوحدة» س١–س٦); `front.json`
against PDF 2 (credits: both author columns, reviewers, coordination, proof-reading, art direction,
design proof, edition), PDF 4 «تقديم» and PDF 5 «مقدمة» paragraph by paragraph; the book description
against the contents (PDF 6–7). All ten figure references (opener + 9) rendered and inspected: each
shows the whole figure with its labels and no caption or body text. Every answer (27 book, 19 added)
re-read and checked; the one numeric answer (u1l2-g09: 100 + 5 = 105 جم) recomputed. Validation: 0
errors; the only warnings from this unit are the four «scene not written yet» placeholders (expected
in partial mode).

**Corrections:**
- review.json u1-r03a (PDF 21): the stem had an inserted «(غير المتجانس)» not printed in the book;
  restored the book's wording «تنفصل مكونات المخلوط إذا تركت ساكنة لفترة من الزمن» and moved the
  clarification (only a heterogeneous mixture separates) into the model answer.

**Still uncertain:** nothing. (Front matter: the anthem PDF 3, the contents PDF 6–7, PDF 169–170 are
not transcribed, as the front duty requires only credits, foreword and preface.)

**للمراجع المشاهد:** no problems found in the four scene proposals or placeholders.

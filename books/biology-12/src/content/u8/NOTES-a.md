# Unit 8, part A — extraction notes (تاريخ الأرض, PDF pages 183–202, printed ١٨٧–٢٠٦)

Part A covers the unit opener and lessons u8l1–u8l3. Part B (PDF 203–218) covers u8l4–u8l6 and the
unit review. I own `unit.json`; I did not touch l4–l6, `review.json` or part B's notes.

## Files and lessons

| Lesson | Title | PDF pages (stub → final) | Top-level blocks | Figures | Tables | Book Qs | Added Qs |
|---|---|---|---|---|---|---|---|
| u8l1 | الصخور الرسوبية | 184–186 → **184–187** | 36 | 5 (figs ١–٥) | 0 | 7 | 9 |
| u8l2 | الأحافير | 187–197 → **187–198** | 124 | 20 (figs ٦–٢٥) | 0 | 16 | 10 |
| u8l3 | التاريخ المطلق للصخور | 198–202 (unchanged) | 35 (+4 inside the two examples) | 2 (figs ٢٦–٢٧) | 1 (جدول ١) | 3 | 10 |
| unit.json | opener (PDF 183) | — | 1 | 1 (opening spiral time-scale picture) | — | — | — |

Totals: 196 top-level blocks (195 in lessons + 1 in unit.json) plus 4 nested example-solution blocks;
28 image blocks (27 numbered book figures + the opener); 1 table; 14 definitions; 4 «law» callouts
(superposition, faunal succession, inclusion, cross-cutting); 2 activities; 2 worked examples;
4 added note callouts; 3 `scene3d` placeholders; **26 book questions, 29 added questions**.

* **No merges or splits; ids follow the stubs.** Only page ranges were corrected because a topic runs
  onto the next page:
  * u8l1 ends on PDF 187: the bold definition of «سطح عدم التوافق» continues at the top of p.187,
    followed by the paragraph «والتعرف على سطح عدم التوافق ميدانياً…», before «ثانياً: الأحافير».
  * u8l2 ends on PDF 198: «٥– مبدأ القاطع والمقطوع» (figs ٢٤–٢٥, two in-text questions) and
    «النشاط (٢)» are at the top of p.198, before «ثانياً – التاريخ المطلق للصخور…», which is where the
    TOC (printed ٢٠٢ = PDF 198) starts u8l3. The lesson list in `unit.json` is unchanged.
* The page-184 panel «تاريخ الأرض» with its definition and the two questions under it are the opening
  of u8l1 (heading + definition + list), not a unit `intro`, because they are on the lesson's first page;
  the unit opener (PDF 183) has only the picture and the objectives, so `intro` is not set.
* `unit.json`: `titleEn` «History of the Earth» is my translation (not printed). 7 objectives verbatim
  (the lead-in «يتوقع منك بعد دراستك…» not repeated; objective 1 keeps its eight dash items on one line).
  `image` and one opener image block = the spiral picture `crop:183:0.185,0.224,0.818,0.545`; its printed
  title «السلم الزمني لتاريخ الأرض» (inside the picture) is used as the caption.
* Lesson `titleEn`: «Fossils» is printed (heading on PDF 187); «Sedimentary Rocks» and «Absolute Dating
  of Rocks» are my translations (the book prints «Stratum» and «Absolute Ages» only).

## Figures

* Auto boxes used: p186-1/2/3, p188-1/2/3, p189-1/2/3, p190-1/2/3, p191-1/2, p192-1, p194-1, p195-2,
  p196-1, p197-4, p198-2, p199-1 (all rendered and checked; labels س، أ، ب… included).
* Manual crops (all rendered and checked):
  * `crop:183:…` opener (no auto box).
  * fig ١ `crop:184:0.188,0.403,0.486,0.55` and fig ٢ `crop:185:0.188,0.29,0.524,0.427`: the auto boxes
    p184-2 / p185-1 included a sliver of body text. p184-1 is a false positive (the «تاريخ الأرض» panel).
  * fig ١٩ `crop:195:0.188,0.148,0.472,0.382`: the auto box cut the right part of the frame.
  * fig ٢٢ `crop:197:0.188,0.414,0.81,0.637`: one crop for the whole panel with its three printed
    sub-labels (الأمونيت، صورة الترايلوبيت، صورة جرابتوليت) instead of the three separate auto boxes.
  * fig ٢٤ `crop:198:0.188,0.148,0.46,0.322`: the auto box p198-1 included the caption.
  * fig ٢٧ `crop:202:0.187,0.435,0.43,0.606` (no auto box).
* Fig. ٢٢ has only «الشكل (٢٢)» as printed caption; I joined the three sub-labels into the caption.
* Table ١: the magenta arrows from the parent to the daughter isotope are omitted (the two columns say
  the same thing); nuclides are written `{}^{238}_{92}U` etc.

## Errors in the book and how they were handled

Scientific errors (printed text kept, short added `callout` note):
1. **PDF 199 — radium:** «عمر النصف للراديوم ٢٢٤ هو ١٦٢٠ سنة». 1620 (now ≈1600) years is the half-life
   of **Ra-226**; Ra-224 has ≈3.6 days. Note added. Added question u8l3-g01 says «نظير الراديوم» with the
   book's 1620 years, avoiding the wrong mass number.
2. **PDF 202 — carbon-14:** «لصغر نصف العمر للكربون المشع إذ يبلغ حوالي (٦٠) ألف سنة» contradicts the
   book's own table ١ (٥٧٣٠ سنة). Note added: 5730 years is the half-life; ≈60 000 years (≈10
   half-lives, 1/1024 left) is the practical upper limit of the method.
3. **PDF 199 — «الانحلال لا يكون خطياً بل رأسياً»:** «رأسياً» must mean «أُسّياً» (exponential). Kept
   as printed with a short «توضيح» note.
4. **PDF 191 — casts:** «تنتج أحفورة تسمى نموذجاً تحمل جميع التفاصيل الداخلية للقوقعة». A cast formed in
   an external mould reproduces the shell's **external** shape; internal details are kept by an internal
   mould. Note added.

Obvious typos corrected silently in the text (listed here):
* PDF 197: «والشكل (٢٢) يعطينا مثالاً» (principle of inclusion) → «(٢٣)», the figure that shows it.
* PDF 198: «انظر الشكل (٢٣) تلاحظ أن الصخر (جـ) اندفع…» → «(٢٤)» (fig. ٢٣ is the inclusion figure).
* PDF 192: «Palaeoeclogy» → «Palaeoecology».
* PDF 199: «(الفا، بتيا، جاما)» → «(ألفا، بيتا، جاما)».
* PDF 191: «وتتملئ بالرواسب» → «وتمتلئ».
* PDF 189: «حجرجيري مارلي» → «حجر جيري مارلي»; PDF 184 «الإمام بتاريخ» (OCR) checked as «الإلمام».

Kept as printed (not errors worth a note, or unclear intent):
* PDF 184: «وقد تكون كُتلية أو تحوي تراكيب داخلية محددة أو تكون كتلية» — «كتلية» appears twice;
  the intended second word is unknown, kept.
* PDF 185: «قم بزيارة وزملاؤك» (grammar) kept.
* PDF 186: fig. ٥ caption «عدم التوافق المتباين» while the heading says «اللاتوافق (Nonconformity)»; both
  kept (they are synonyms).
* PDF 202: the text says «والطفل أحدث من (٦٠) مليون سنة» while fig. ٢٧ labels that layer «غضار»; kept
  (both are fine-grained clay rocks).
* PDF 200: K-40 half-life «١١٩٣ مليون سنة»; the accepted value is ≈1250 million years (1.25 × 10⁹). Kept
  without a note (a 4 % difference; possibly an older value). Not used in any added question.
  *(Superseded in verification: a note callout was added after table ١, see «Verification».)*
* PDF 200–201, worked example: the book adds the masses of U-235 and Pb-207 to get the original 100 g,
  i.e. it treats grams of lead as grams of decayed uranium. Exactly (by numbers of atoms, 235 vs 207 g/mol)
  the ratio is 0.0276 → 5.18 half-lives → ≈3645 million years instead of 3520. This is the standard
  simplification of this level; the book's solution is kept exactly and no note was added. Added question
  u8l3-g02 says «بطريقة المثال المحلول».
  *(Superseded in verification: a short note callout was added after the example, see «Verification».)*
* PDF 202: «نورد المثالين التاليين» but **only one example («١–» with fig. ٢٧) is printed**; p.203 starts
  the next lesson («التقسيم الحديث للسجل الجيولوجي»). Nothing could be added for the missing example.

## Book questions

There are no end-of-lesson exercise sets in PDF 183–202 (the unit review is part B's). Converted as book
questions (`source.ref` «سؤال في متن الدرس — …», «النشاط (١)», «النشاط (٢)», «مبدأ … — …»):
* every question asked inside the text (lines with «–» or questions inside paragraphs), kept in the
  blocks exactly where printed **and** added as questions. Combined questions were split into one
  question per part («ما المقصود بالأحافير؟ وكيف تم حفظها؟ وما فوائدها؟» → 3; «ما المقصود بالمضاهاة؟
  وما أنواعها؟» → 2; «ما أنواع عدم التوافق؟ وما المقصود بسطح عدم التوافق؟» → 2; «كيف تتكون الطبقات؟
  وبماذا تختلف…» → 2; «فما هو النشاط الإشعاعي؟ وكيف يمكن حساب أعمار الصخور؟» → 2; «ما أقدم الصخور هنا؟
  ماذا يسمى الصخر (جـ)؟» → 2);
* the two activities (النشاط ١ field visit; النشاط ٢ refers to the separate activity book, so its
  model answer gives the general procedure for reading a section with the relative-dating principles).

Answers given with an assumption:
* u8l2-q05 / q06 (fig. ١٨): the figure does not name the layers. Oldest = bottom, youngest = top
  (superposition). Rock names (طفل، حجر جيري، حجر رملي) are inferred from the standard lithology symbols
  used throughout the unit (dashes = shale, dots = sandstone, brick = limestone) and are said to be
  inferred in the explanation. q06 is an `order` question numbering the five layers 1–5 from the bottom.
* u8l2-q14 (fig. ٢٤): «ماذا يسمى الصخر (جـ)؟» answered «قاطع» (سد ناري, dike), the book's own word
  in «مثل القاطع أو الصدع».
* u8l2-q15 (fig. ٢٥): order أ → ب → جـ → الصدع س → التعرية → د → هـ, from the book's own description.
* u8l1-q01, q02 (asked on PDF 184, answered later in the unit) and u8l3-q03 are answered from the
  lessons' content (relative and absolute dating, fig. ٢٧).

All numeric answers (fig. ٢٦ values, worked example 1/32 → 5 → 3520, added u8l3-g01 0.125 g,
g02 2816 Myr, g03 25 %, g04 96.875 %, C-14 limit 57 300 years and 1/1024) were computed in Python.

## Added content

* 4 note callouts (above), one added paragraph inside the worked-example solution (the halving chain
  100 → 3.125 g and the formula check (1/2)^5 = 1/32), 3 `scene3d` placeholders.
* Added questions: u8l1 9 (mcq ×3, truefalse ×2, fill ×2, match, order), u8l2 10 (mcq ×4, match ×2,
  truefalse ×2, fill, order), u8l3 10 (numeric ×4, mcq ×2, truefalse ×2, match, fill).

## Scenes (SCENES-a.md)

`scenes/u8-unconformities.json` (u8l1, p.186), `scenes/u8-relative-dating.json` (u8l2, p.198),
`scenes/u8-half-life.json` (u8l3, p.201).

## Not done / limits

* Nothing in the range was illegible; all text was read from the 150-dpi pages and checked at 160–300 dpi
  where dense (PDF 187, 190, 194, 198–202).
* The second example promised on PDF 202 does not exist in the book (see above).

## Verification

Independent check of part A (PDF 183–202) against the page images (150 dpi, with 300-dpi zooms of
PDF 184, 192, 193 and the fig. ٢٦ axis), `figures.json` and the original PDF.

**What was checked**
* Every page 183–202 read side by side with `unit.json`, `l1.json`, `l2.json`, `l3.json`: every
  heading, paragraph, list item, definition, law box, activity, table cell, worked-example step,
  caption and in-text question, in order. Nothing is missing; the moved lesson boundaries (u8l1 → 187,
  u8l2 → 198) match the page content and the TOC start of u8l3 (PDF 198). PDF 203 was opened to confirm
  that the second example promised on PDF 202 does not exist (p.203 starts «التقسيم الحديث للسجل
  الجيولوجي»).
* All 28 figure references rendered from the PDF with the build tool's own rectangle logic
  (`fig:` bbox + 3 pt pad, `crop:` page fractions) and inspected: each shows the whole figure with its
  own labels (س، أ، ب، جـ، د، هـ، صخور رسوبية، قالب/نموذج, axis labels of fig. ٢٦, sub-labels of
  fig. ٢٢), no caption and no body text; crop edges of figs ١, ٢ checked at 200 dpi. No figure missed
  (PDF 187, 193, 200, 201 have none). Alt texts checked against the drawings.
* Notation: the only displayed formula (م' = م × (١/٢)^ن), the inline fractions on PDF 199, the
  worked-example line and table ١ nuclides checked symbol by symbol; no relations/arrows in QMath;
  plain-text arrows (←, ⇐) point in the reading direction.
* All 55 questions (26 book, 29 added) re-solved; numbers recomputed in Python (fig. ٢٦ series,
  1/32 → ن = 5 → ٣٥٢٠، atom-based check ≈ ٣٦٤٥، g01 ٠٫١٢٥ جم، g02 ٢٨١٦، g03 ٢٥ ٪، g04 ٩٦٫٨٧٥ ٪،
  10 × ٥٧٣٠ = ٥٧٣٠٠ and 2¹⁰ = 1024). mcq keys, truefalse values and corrections, fill accept lists,
  match pairs and order keys all correct; every added question has one defensible answer and
  `source.kind: "generated"`. Every in-text question of the range is present with `source.kind: "book"`,
  `page` and `source.ref`.
* Scene placeholders sit after fig. ٥ (PDF 186), after fig. ٢٥ (PDF 198) and after the worked example
  (PDF 201); SCENES-a.md re-read for buildability against SPEC §8.

**Corrections made**
1. PDF 192 (u8l2 block 58): «صخور العصر الكرتياسي» → «الكريتاسي» (letter transposition; the rest of
   the book, part B included, prints «الكريتاسي»). «الجوارسي» (PDF 193) is left as printed because the
   book uses this spelling repeatedly (also in part B).
2. Question `page` values set to the page where the book prints the question: u8l1-q04 185 → 184
   («وبماذا تختلف الطبقات…» is on PDF 184), u8l1-q06 and u8l1-q07 186 → 185 (the question line is the
   last line of PDF 185), u8l2-q03 191 → 187 («وما فوائدها؟» is on PDF 187).
3. PDF 200, table ١ (u8l3): added a `note` callout after the table: the K-40 half-life is ≈ ١٢٥٠
   million years, not ١١٩٣. (The printed 1193 is not an older total value: it looks like the 11.93-Gyr
   partial half-life of the K → Ar branch with a misplaced digit.) Printed value kept in the table.
4. PDF 200–201, worked example (u8l3): added a short `note` callout after the example explaining that
   the book assumes mass of Pb-207 = mass of decayed U-235; by numbers of atoms the original uranium is
   ≈ ١١٣ جم, the remaining fraction ≈ 1/36, ≈ ٥٫٢ half-lives, age ≈ ٣٦٤٥ million years; students are
   told to follow the book's method in exercises. Book solution kept unchanged.
5. SCENES-a.md made concrete where it was not buildable as written:
   * `u8-relative-dating`: default fault throw 1.0 → 0.6 (with E = 4.0 a throw of 1.0 removes جـ and
     part of ب from the raised block, contradicting "keeps a thin band of جـ as in the book's drawing");
     the erosion bullet now states the resulting layer heights.
   * `u8-unconformities`, tour step 5: replaced "set the wave amplitude low (or camera far away)"
     (no such parameter) with concrete params `type 2, tilt 0, erode 1, stage 4`.
   * `u8-half-life`: the metamorphism toggle could not "restart the clock when switched on" with
     stateless expressions; added slider `hm` (moment of metamorphism), var `hRel`, the escaped-argon
     opacity rule, choice values for `iso` and var `T`, a "measured age" readout and concrete tour step 5.

Counts after verification: u8l3 has 37 top-level blocks (total 198 incl. unit.json); 6 added note
callouts; 26 book and 29 added questions (unchanged).

**Still uncertain / left as is**
* PDF 184 «وقد تكون كُتليه … أو تكون كتلية» (word repeated in the book; intended word unknown) — kept.
* Fig. ١٨ names no rocks; u8l2-q05/q06 infer shale/limestone/sandstone from the lithology symbols
  (stated in the explanations). The order answer itself (bottom = 1 … top = 5) is certain.
* PDF 199 «رأسياً» read as «أسّياً» (kept, with the converter's clarification note).

# Unit 6 «التقانة الحيوية» (biology-12) — extraction notes

Whole unit, PDF pages 140–157 (printed ١٤٤–١٦١), with the `review` duty and ownership of
`unit.json`. Every page image was read at 150 dpi; numbers, Latin names and figure labels were
checked on 200–250 dpi crops of the PDF.

## Lessons written

| id | title | PDF pages (stub → final) |
|---|---|---|
| u6l1 | المقصود بالتقانة الحيوية والهندسة الجينية | 141–142 → **141–143** |
| u6l2 | استخدام التقانة الحيوية في إنتاج الغذاء | 143–147 → **143–148** |
| u6l3 | استخدام التقانة الحيوية في إنتاج الدواء | 148–150 (unchanged) |
| u6l4 | استخدام التقانة الحيوية في إنتاج الوقود | 151 (unchanged) |
| u6l5 | استخدام التقانة الحيوية في معالجة المخلفات الملوثة | 152–153 → **152–154** |
| u6l6 | استخدام التقانة الحيوية في إنتاج بعض المواد الصناعية | 154–156 (unchanged) |
| review | تقويم الوحدة | 157 |

No merges or splits. The `pages` ranges were widened to where the book's text really is:
l1 continues on p143 up to the heading «استخدام التقانة الحيوية في إنتاج الغذاء» (bottom of
p143); the food lesson continues on p148 (GM crops paragraph end, figs ٦–٧, animal production);
the waste lesson ends on p154 (last paragraph and fig. ١١). The book has no separate lesson for
cloning: «الاستنساخ» (pp. 154–156) is a sub-section (pink panel) after the industrial-materials
paragraph, so it stays inside u6l6 as a level-2 heading.

`unit.json`: `titleEn` "Biotechnology" (printed on p140), all 7 objectives verbatim, opener photo
(square watermelons) as `image` and as the only unit block (no caption, no intro text in the book).

## Counts

* Blocks: 133 in lessons (l1 25, l2 56, l3 14, l4 5, l5 15, l6 18) + 1 unit block.
* Figures: 12 in lessons (شكل ١–١٢) + 1 unit opener photo = 13 images.
* Equations: 2 (the lactose → lactic acid equation, printed twice: yogurt p145 and cheese p146).
* Activities: 5 (النشاط ١–٤ and «قضية للبحث»), kept as `activity` blocks, not as questions.
* Book questions: 34 — 20 in-text questions (l1 5, l2 13, l3 2) + 14 review items
  (`u6-r01a`, `r01b`, `r02`–`r06`, `r07a`–`r07d`, `r08`–`r10`).
* Added questions: 51 (l1 8, l2 10, l3 8, l4 9, l5 8, l6 8): mcq 18, truefalse 11, fill 6,
  numeric 6, order 5, match 3, open 2.
* Scene placeholders: 5 (see SCENES.md).

The in-text questions («– ما الذي يضيفه الخباز…؟» etc.) are kept as paragraphs in the book's order
and also converted to `open` book questions with model answers. Lessons 4–6 contain no in-text
questions; they are covered by the unit review.

## Figures

* All auto boxes used (`fig:`) were checked by rendering the `bbox` (the build uses `bbox`; note
  that the `frac` values in `figures.json` do **not** equal `bbox`/page size for these pages, so
  they were ignored).
* `p152-1` included the caption and the edge of the body text → replaced by the manual crop
  `crop:152:0.188,0.26,0.525,0.492` (photo frame measured on the page image).
* The opener photo on p140 was not detected → `crop:140:0.19,0.268,0.81,0.556` (frame measured).
* False-positive boxes ignored: `p140-1` («أهداف الوحدة» panel), `p141-1`, `p142-2` (heading
  panels), `p154-2` («الاستنساخ» panel).
* Fig. ٩ (p150) and fig. ١٢ (p155) carry many Arabic labels inside the image; they are cropped with
  all labels and the labels are written out in the `alt` text. Fig. ٩ contains the label
  «بكتيريا أميبية» (odd wording: bacteria are not amoeboid) — it is part of the image and is
  reported in the alt text as printed.

## Obvious typos corrected (printed form → written form)

* p141 «في جوانب حياتة» → «حياته».
* p142 English «Molecul a r Biology» (letter-spaced in the PDF text layer) → «Molecular Biology».
* p146 «البكتيربا» → «البكتيريا»; «شبه صلبه» → «شبه صلبة»; «اللاكتوبا سيلوس» → «اللاكتوباسيلوس»;
  caption «الاجبان» → «الأجبان».
* p148 caption «تم أنتاجه» → «تم إنتاجه».
* p149 «حتى يتم من القضاء عليها» → «حتى يتم القضاء عليها».
* p150 English «Bovine Somatotraphin (BST)» → «Bovine Somatotropin (BST)» (the Arabic
  transliteration «البوفين سوماتورافين» is kept as printed).
* p151 «وبقايا الأوارق» → «الأوراق».
* p152 English «(Mo- thanogenic)» → «(Methanogenic)».
* p155 «ثم انتزعت منهما النواة» → «منها».
* p156 «أبنتها» → «ابنتها».
* p157 review: «باستخدم» → «باستخدام», «إنتاجة» → «إنتاجه».

Kept exactly as printed (not obvious typos or a deliberate spelling): «حوالى» (p143), the garbled
transliterations «الاستربتوكوكاس ثيرمونيلومس» and «الاكتوباسيلوس بولي بكوس» (p145, an added note
gives the Latin names *Streptococcus thermophilus* and *Lactobacillus bulgaricus*), «الكلورامفنيكول»
(p149) vs «الكلورامفينكول» (p150), «هرمون الإنسولين» next to «الأنسولين» (p150), «بنسليوم ناتاتوم
وبنسيوليوم كريسوجنيوم» (p149), «الاستروديون» (p150), «تتدخل» (p147), «ثم تنشيط أنواع أخرى» (p152),
«مشابه تماماً» (p154).

## Book content that is outdated / imprecise (kept as printed, added `note` callouts)

* p143: «الجينات… التي يبلغ عددها مائة ألف جين» and «تم اكتشاف حوالى ٩٧٪… لم يبق منها سوى ٣٪» —
  outdated. Note added: the Human Genome Project was completed in 2003; humans have about 20 000
  (≈ 20–25 thousand) protein-coding genes.
* p152: methanogenic bacteria convert the products «إلى غاز الميثان (CH₄) والماء». Note added:
  biogas is mainly CH₄ (≈ 50–70 %) plus CO₂ (acetate → CH₄ + CO₂; CO₂ + H₂ → CH₄ + H₂O).
* p153: Nitrobacter, Zoogloea and Nitrosomonas are all said to oxidise the organic matter. Note
  added: Zoogloea-type bacteria oxidise organic matter; Nitrosomonas and Nitrobacter are nitrifying
  bacteria (ammonia → nitrite → nitrate).
* p151: «إنتاج الكحول (الميثانول والإيثانول)» — methanol is not a yeast-fermentation product (it is
  made from biomass by other processes); the book does not claim fermentation for it, so no note was
  added.
* Added fact (p156, «هل تعلم؟»): Dolly was born on 5 July 1996 at the Roslin Institute, Scotland
  (the book only says «قبل عدة سنوات»).
* The lactose equation `C₁₂H₂₂O₁₁ + H₂O → 4CH₃CHOHCOOH` was checked: balanced (C 12, H 24, O 12 on
  both sides; 342 + 18 = 4 × 90).

## Book questions answered with an assumption

* u6l1-q02 (who discovered penicillin): the book gives the year and fungus but not the name; the
  answer uses general knowledge (Alexander Fleming, contaminated *Staphylococcus* plate).
* u6l1-q04 («كيف يتم إنتاج الحموض الأمينية؟ والبروتينات عن طريق الحموض النووية؟»): read as a
  reminder question on protein synthesis (transcription/translation) from the molecular-genetics unit.
* u6l2-q04 (rural woman churning milk): interpreted as churning to separate butter (the opposite of
  the factory's step ٣ that keeps fat dispersed).
* u6l2-q05 (steps of pasteurisation): the book does not describe them; the answer uses the standard
  values (63 °C / 30 min or 72 °C / 15 s, then rapid cooling).
* u6-r04 (penicillin in 1928 vs now): 1928 is read as the discovery stage (Fleming's plates), with
  commercial production from the 1940s (both stated in the book).
* u6-r10 (antibiotic from the bacteria of the human large intestine): assumed to mean
  *Escherichia coli* engineered as in fig. ٩; the explanation notes the practical caveats.
* Added numeric questions u6l2-g03 (mass of lactic acid, atomic masses given in the stem) and
  u6l3-g08 (2⁹ = 512 bacteria, 20-min doubling time stated as an assumption) go slightly beyond the
  text; all numeric answers were computed in Python.

## Illegible or uncertain text

None of the body text was illegible. Numbers checked on zoomed crops: ٤٦ °س (p145), ٥ درجات
(p145), ٤٠ °س (p146), ٢٤ °س and (٣٠) ساعة (p149), (٥٠٠٠) / (١٠٠) (p149), ١٩٧٥م and ٤٠٠ (p151),
٢٥ °س (p152). The decimals «٩٩٫٩٪» and «٠٫١٪» (p143) are printed with the Arabic decimal comma
written as «ر» in the OCR; written with «٫».

## Not done

* Scenes are proposals only (SCENES.md); the five `scene3d` blocks are placeholders, which is why the
  validator reports 5 «scene not written yet» warnings for this unit (expected in partial mode).

## Verification

Independent review of the whole unit (PDF 140–157, printed ١٤٤–١٦١) against the page images
(150 dpi), with 300–800 dpi PDF crops where a detail was unclear, by a second agent.

* **Text:** every block of `unit.json` and l1–l6 was compared with PDF 140–156, and every review stem
  with PDF 157. That covers:
  * the 7 objectives, all paragraphs and headings, the 3 definitions and the 5 activities;
  * the yogurt (١–٩) and cheese (١–١١) steps;
  * the two lactose equations (with the labels under each term);
  * the cloning steps ١–٥ and all 20 in-text questions.

  No missing content and no transcription errors. The typo corrections listed above are right. The
  kept-as-printed spellings were confirmed on the page, including the label «بكتيريا أميبية» in
  fig. ٩, which reads the same at 800 dpi.
* **Notation:** the formulas are left to right (`CH_{4}`, the lactose equation with `dir: "ltr"`). The
  lactose equation is balanced (C 12, H 24, O 12) and 342 + 18 = 4 × 90.
* **Answers:** all 85 questions were rechecked (34 book + 51 generated; generated l1 8, l2 10, l3 8,
  l4 9, l5 8, l6 8, all `source.kind: "generated"`).
  * The 6 numeric answers were recomputed in Python: 0.1 %, 4 molecules, 720 g, 2 %, 66 h and
    2⁹ = 512. The tolerance windows contain the exact values.
  * Every mcq, truefalse, fill, match and order key was checked against the text. Every model answer
    and explanation was checked too: Fleming 1928, DNA structure, protein synthesis, the
    pasteurisation values 63 °C / 30 min and 72 °C / 15 s, the cheese and yogurt steps, the insulin
    steps of fig. ٩, the anaerobic and aerobic sewage treatment, and the Dolly steps.
  * Every question has a `page` and every book question a `source.ref`. The 14 review items match
    PDF 157 one to one: Q1 is split in two and Q7 into أ–د.
* **Figures:** all 14 image sources were rendered: 12 figures and the opener, which is used both as
  `image` and as a block. `fig:` refs were rendered with `bbox` ± 3 pt, as `tools/build_book.py`
  does. Every figure is complete with its labels and has no caption.
  * The text-span check found body text touching the boxes of `fig:p146-1` (overlap ≤ 0.001 of the
    page height) and of the crop of fig. ١٠ (≤ 0.001).
  * The overlap with `fig:p148-2` is larger, but the overlapping text line ends at x ≈ 300 pt, to the
    right of the figure's x1 = 287 pt.
  * Nothing of these lines is visible in the renders.
* **Scenes:** the 5 placeholders sit where `SCENES.md` says. The proposals are concrete, with
  primitives, parameters, rules and tours. Their book numbers (46 °C, 5 °C, 30 h / 96 h / 144 h,
  24 °C, 25 °C, 512 bacteria after 3 h) match the text. The closed-form penicillin accumulation
  (0.58 / 0.42 split) was re-derived and agrees.
* **Corrections made:** none.
* **Still uncertain:** the fig. ٩ label «بكتيريا أميبية» is odd wording but is printed that way.
  `u6-r10` rests on an interpretation (E. coli, by analogy with fig. ٩), stated in its explanation.
* **Validation:** `python3 tools/qbook.py validate books/biology-12/src --source --partial` gives
  0 errors. The only unit 6 warnings are the 5 scene placeholders.

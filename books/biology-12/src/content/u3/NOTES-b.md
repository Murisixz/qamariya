# Unit 3, part B — extraction notes (التكاثر في الكائنات الحية, PDF pages 75–91, printed ٧٩–٩٥)

Part B of a split unit: lesson u3l4 «التكاثر الجنسي في الحيوانات» and the end-of-unit review
(«تقويم الوحدة», duty `review`). `unit.json` belongs to part A and was not touched.

## Files and lessons

| File | Content | PDF pages (printed) | Blocks | Figures (image refs) | Tables | Book Qs | Added Qs |
|---|---|---|---|---|---|---|---|
| `l4.json` | u3l4 التكاثر الجنسي في الحيوانات (`titleEn` «Sexual Reproduction in Animal», from the banner) | 75–88 (٧٩–٩٢) | 104 | 12 figures (13 image refs) | 9 | 31 | 10 |
| `review.json` | تقويم الوحدة, questions ١–٨ | 89–91 (٩٣–٩٥) | — | 3 used as question images | — | 32 | — |

* **u3l4 blocks (104):** paragraph 53, heading 17, image 11, gallery 1 (2 panels), table 9, list 4,
  callout 5 (3 «قضية للبحث» boxes + 2 added correction notes), activity 1 (النشاط ١٢), scene3d 3
  (added placeholders). Added content blocks (`origin: "added"`): the 3 scene placeholders and 2 notes.
* **Figures:** الأشكال (١٧)–(٢٥) (fig. 18 as a two-image gallery: panel أ, and panels ب–د), plus three
  diagrams printed inside tables: the spermatogenesis stage diagram (p.79), the sperm diagram of جدول (٥)
  (p.80) and the oogenesis stage diagram of جدول (٦) (p.82).
* **Tables (9):** جدول (٢) locust, جدول (٣) male accessory organs, the unnumbered spermatogenesis table
  (p.79), جدول (٥)، (٦)، (٧)، (٨)، (٩)، (١٠).
* **u3l4 questions (41):** 31 book (open 27, match 2, order 1, numeric 1) — the guiding questions
  printed in the text (`source.ref` «سؤال في متن الدرس», as in part A and units 1–2) and the three
  «قضية للبحث» boxes («قضية للبحث (١)–(٣)»); 10 added (mcq 3, truefalse 2, order 2, numeric 1, match 1,
  fill 1).
* **review.json (32):** questions ١–٨ split into parts `u3-r01a … u3-r08c` (open 25, mcq 6, match 1),
  each with `lesson`: u3l1 ×5, u3l2 ×3, u3l3 ×9, u3l4 ×15. Questions ٣, ٧ and ٨ carry their figure as
  `image` on every part (`fig:p089-1`, `fig:p090-1`, `fig:p091-1`) and a one-sentence description of the
  figure's letters in the stem so each part can stand alone.

### Range and coordination with part A

* The lesson starts at the banner «التكاثر الجنسي في الحيوان: Sexual Reproduction in Animal» on p.75.
  The top third of p.75 (end of «تكوين الثمرة» and «الثمار العذرية») was transcribed by part A at the end
  of u3l3 (see NOTES-a.md); it is **not** repeated in u3l4, so there is no duplicate to remove.
* Stub `pages` [75, 88] kept; the review occupies 89–91 (p.92 starts unit 4).

## Transcription decisions

* Guiding questions are kept verbatim in the paragraphs **and** converted to book questions. The
  combined line «– ما مراحل تكوين الحيوانات المنوية؟ – صف أحداث كل مرحلة.» became an `order` (q08) and
  an `open` (q09); «ما أهمية الآتي: الجسم القمي، الميتوكوندريا، الذيل» and «ما الأعضاء والأجهزة التي
  تنشأ من الطبقات الجرثومية الثلاث؟» are `match` questions; «كم عدد الكروموسومات في البويضة الناضجة» is
  `numeric` (23).
* «قضية للبحث» boxes → `callout` `think` titled «قضية للبحث» + an `open` question each; «النشاط (١٢)» →
  `activity` with one step (it only refers to the activity book).
* **جدول (٣)** has a vertical group column «الأعضاء التناسلية المساعدة» with two merged cells
  («القنوات التناسلية الناقلة», «الغدد التناسلية المساعدة»); tables cannot merge cells, so the group
  name is repeated in each row. English names are on a second line in the «الاسم» cell.
* **Spermatogenesis table (p.79)** is printed without number or title (the numbering jumps from
  جدول (٣) to جدول (٥), so this is the missing جدول (٤)); kept without a caption. Its «المرحلة» column is
  a drawing with the stage names printed vertically: the drawing is an `image` (caption = the book's
  note «اختصرت عدد الكروموسومات في الإنسان (٤٦) إلى (٤) للتبسيط.») and the table's «المرحلة» cells hold
  the stage names التضاعف / النمو / النضج.
* **جدول (٥)** (sperm): the first column is a drawing → `image` (caption «أجزاء الحيوان المنوي», the
  column header) followed by the table with the part names الرأس / القطعة الوسطى / الذيل (printed as
  labels in the drawing).
* **جدول (٦)** (oogenesis): the «المرحلة» column is only a drawing; it is an `image` before the table
  (caption = the book's note «اختصر عدد الكروموسومات …») and the stage cells are filled with the cell
  names printed in that drawing («خلية تناسلية أصلية ← خلية بيضية أم» …).
* Table 2: the word «القاذفه.» is printed at the top of the female row's cell, but it is the end of
  the male cell «الوعاءان الناقلان والقناة» (layout overflow); it was moved back: «الوعاءان الناقلان
  والقناة القاذفة.»
* **«(2+9)»** (tail of the sperm, p.80) is printed in visual right-to-left order; it is the 9+2
  arrangement of cilia and flagella and is written «(9+2)» (displays correctly under bidi). Ranges
  are written in logical order: «(٣–٥) أيام», «الشكل (٢٣–٢٤)», «(١٨– أ)», «(الشكل ١٨–جـ)».
* Western digits kept where the book prints them: «(60) ميكرون (0.06) ملم», «(n)», «2n», «ATP».
* Obvious typos corrected: «مَّ يتكون» (p.75) → «ممَّ يتكون»; «مكان الأخصاب» → «الإخصاب»; «القاذفه» →
  «القاذفة»; «مالم» → «ما لم»; «الطورتلتئم» → «الطور تلتئم»; «التوته» → «التوتة»; «الحركه» → «الحركة»;
  «الكره المخية» → «الكرة المخية»; «مملؤ» → «مملوء» (جدول ٧ and ٩); «مملؤ سائل أمنيوني» → «مملوء بسائل
  أمنيوني» (missing ب); «تمتلي» → «تمتلئ» (جدول ١٠).
* Kept as printed: «الخصيتين:» (for الخصيتان), «قناتي فالوب», «اذا», «جسم قطبي ثاني», «تتكون الأذنين»,
  «وتستمر المرحلة الثانوية من الانقسام» (meaning the second meiotic division), «– ما الغدد التناسلية
  الثانوية؟», «حموض دهنية معدلة» (prostaglandins), «Grafian Follicle» (usual spelling *Graafian*),
  «Cowper’s gland», the spelling variants الإستروجين / الاستروجين / الإستيروجين and البروجسترون /
  البروجستيرون / البروجيسترون (all as on their pages).

## Figures

* Auto boxes used: `p079-1` (spermatogenesis diagram), `p080-1` (sperm), `p081-1` (fig 19),
  `p082-1` (fig 20), `p082-2` (oogenesis diagram), `p083-1` (fig 21), `p084-1` (fig 22, both panels
  أ and ب), `p088-1` (fig 25); review: `p089-1`, `p090-1`, `p091-1`. False positive ignored: `p075-1`
  (the banner).
* Manual crops (all rendered and checked):
  * fig 17 `crop:75:0.188,0.597,0.62,0.793` — the auto box `p075-2` touched the body text on its right.
  * fig 18 `p077-1` merged the figure with the body text of p.77 → gallery of two crops:
    `crop:77:0.188,0.148,0.476,0.36` (panel أ) and `crop:77:0.188,0.360,0.811,0.665` (panels ب، جـ، د).
  * figs 23 and 24 were one auto box `p086-1` → `crop:86:0.188,0.148,0.81,0.447` and
    `crop:86:0.188,0.447,0.81,0.736`. **Fig 23's caption is printed inside its own frame** (bottom
    right) and could not be excluded without cutting the label «تجويف البلاستيولا»; it remains in the
    crop (as with fig 11 in part A).
* The review figure of question ٣ is a low-resolution bitmap: the left letter of the bottom row reads
  **ص** (a closed loop with a bowl); in abjad order one would expect ح after ز. The stems use «ص».

## Book errors and how they were handled

1. **p.84, fertilisation step ٢ — «إفراز أنزيمات من خلايا قشرية تقع تحت غشاء الخلية»**: these are
   cortical *granules* in the egg's cytoplasm, not cells. Kept, plus an added `callout` (note).
2. **p.85 — «Plastocyst»** (should be *Blastocyst*) and «Zygot» (p.85, *Zygote*): kept, plus an added
   `callout` (note) with the correct spellings.
3. Not given a callout (simplifications or debatable), noted here only:
   * جدول (٣): «غدة البروستات: إفراز سائل قاعدي» — modern physiology gives prostatic fluid as slightly
     acidic (pH ≈ 6.5) while seminal-vesicle fluid is alkaline and semen as a whole is alkaline. The
     review question «علل: إفرازات الغدد المساعدة … قلوية التأثير» (u3-r02d) is answered as the book
     intends.
   * p.85 step ٣ «يدخل رأس الحيوان المنوي … بعد أن يفقد ذيله»: in humans the whole sperm is usually
     incorporated and the tail degenerates inside; common textbook simplification.
   * p.79, growth stage: the book puts the mitosis of the spermatogonia in the «النمو» stage (normally
     the multiplication stage); kept, it does not affect any answer.
   * جدول (٢): «المبيضان لتخزين البيض» (in the locust the eggs are stored in the ovarioles/oviducts
     before laying) — kept.

## Book questions answered with an assumption or outside knowledge

* u3l4-q03 (sex hormones) and q20 («ما الهرمونات الحافزة … ومن أين تفرز؟»): FSH and LH and their
  source (the anterior pituitary) are not named in this lesson's text (only on fig. 21); answered from
  the pituitary-hormone table of unit 2 (u2l3).
* u3l4-q04 «ما هي هذه الصفات؟» (male secondary sexual characteristics): not listed in the book;
  general knowledge (beard and body hair, deeper voice, muscles, broad shoulders).
* u3l4-q19 «طور الإباضة: … ومتى؟»: «day 14 of a 28-day cycle» read from fig. 21 (the LH peak).
* The three «قضية للبحث» (gamete banks, «الإخصاب خارج الرحم», stages of labour) have outline model
  answers from general knowledge; «الإخصاب خارج الرحم» is read as in-vitro fertilisation (أطفال
  الأنابيب), not ectopic pregnancy. The gamete-bank and IVF answers state the Islamic condition that the
  gametes belong to the married couple.
* u3-r03 (embryo-sac figure): **ز** (middle of the bottom row) is taken as the egg cell because the book
  says the egg lies opposite the micropyle «ويحيط بها خليتان مساعدتان»; د and هـ (centre) are the polar
  nuclei; أ، ب، جـ the antipodal cells. **«التركيب س»** (two layers around the embryo sac) is taken as
  the ovule's integuments → seed coat (القصرة), 2n. The book never uses the word «القصرة»; it mentions
  «غلاف البذرة» (p.75).
* u3-r06a «من حيث عددها»: read as how many times each type of reproduction occurs in the life cycle
  (sexual: once, in the mosquito; asexual: more than once — mosquito stomach wall, human liver, red
  blood cells, repeated).
* u3-r07 (hormone graph): the effects of LH and FSH are taken from unit 2; the review graph puts the
  LH peak at day 15 and fig. 21 at day 14, so the answers say «اليوم ١٤–١٥».
* u3-r08b (division between د and هـ) is an `mcq` rather than a free answer so it can be auto-graded;
  u3-r08a (naming ب، جـ، د، هـ) is a `match`; r03a/b/e/f/g are `mcq` for the same reason.
* Numbers verified in Python: 46 / 2 = 23 (q16); 25 primary spermatocytes × 4 = 100 sperm (g04);
  the hormone-curve formulas proposed in SCENES-b.md (LH peak day 14, estrogen peaks days 13 and 21,
  progesterone peak ≈ 21.5) and the cleavage model (16 cells on day 3).

## Not done / open points

* No scenes were built (proposals only, in `SCENES-b.md`: `u3-gametogenesis`, `u3-menstrual-cycle`,
  `u3-fertilization-implantation`). The three placeholders produce the expected «scene not written
  yet» warnings.
* Table cells cannot be merged (جدول ٣ group column) and the in-table drawings are separate images
  placed just before their tables.

## Validation

`python3 tools/qbook.py validate books/biology-12/src --source --partial` → **0 errors**; the only
warnings from my files are the 3 expected «scene not written yet (partial mode)» placeholders in
`content/u3/l4.json`.

## Verification (independent verifier)

**Checked:**

* every page from PDF 75 to 91 against `l4.json` and `review.json`, block by block: headings, paragraphs, guiding questions, the 9 tables (cells and captions), lists (the abjad list on PDF 83), the activity, the 3 «قضية للبحث» boxes and the 2 added notes;
* all 16 distinct image rectangles (every block and question image reference), rendered from `page.rect` (the bio CropBox equals the MediaBox), including the gallery of fig 18, the in-table drawings and the 3 review figures;
* the 3 scene placeholders against `SCENES-b.md`. The proposed curve and cell-count formulas were re-run in Python: LH peaks at day 14, the estrogen local maxima fall on days 13 and 21, progesterone peaks at 21.5, and the cell count gives 2/4/8/16 with 16 on day 3.

**Coverage:**

* All 31 guiding questions and research boxes of u3l4 have a `book` question, in book order (q01–q31).
* The review has 8 numbered questions with 32 items: Q1 ×6, Q2 ×4, Q3 ×7 (أ ×2, ب ×2, جـ ×3), Q4 ×2, Q5 ×3, Q6 ×3, Q7 ×4, Q8 ×3.
* The `lesson` counts (u3l1 5, u3l2 3, u3l3 9, u3l4 15) match the notes.
* There are 10 added questions (`generated`).

**Answers recomputed or rechecked (73 = 41 + 32):**

* numbers: 46 ÷ 2 = 23 (q16), 25 × 4 = 100 (g04);
* every mcq, truefalse, order and match key, and the fill accept lists, against the tables and text;
* the review's references to part A's lessons, checked in `l1.json`–`l3.json`: rose cuttings (الربع العلوي/السفلي, الورد among the examples), T-budding, honeybee parthenogenesis, periodic malaria symptoms, Plasmodium alternation of generations, the three parthenocarpy methods;
* review Q3, read at 500 dpi: top row أ ب جـ (antipodals), centre د هـ (polar nuclei), bottom row و (right) ز (middle) ص (left). Egg = ز, the cell between the two synergids. The keys r03a = «د و هـ», r03b = ز, r03e = 2n, r03f = n and r03g = 3n are correct.
* review Q7 graph: LH and ovulation peak at day 15, P peak at about day 22, matching the answers' «١٤–١٥» and «٢٢».
* review Q8: ب Spermatogonia, جـ primary spermatocyte, د secondary spermatocytes, هـ spermatids; the second meiotic division between د and هـ.

No errors found.

**Fixes made:** none. The figure crops were scanned row by row. Fig 17, the two fig 18 panels, figs 23 and 24 and the auto boxes contain no outside text. Fig 24's crop starts about 0.7 pt above its own frame, at fig 23's background, which is invisible at app resolution, so it was left.

**Left as the converter decided (agreed):**

* Fig 23's caption is printed inside its frame and cannot be removed with one rectangle without cutting «تجويف البلاستيولا».
* The bottom-left letter of the review Q3 figure is a low-resolution glyph read as «ص»; abjad order would suggest ح. It is used only as a label.
* «(9+2)» is written in logical order.
* The book-error notes are correct: cortical *granules*, not cells; Blastocyst/Zygote.

**Validation:** `python3 tools/qbook.py validate books/biology-12/src --source --partial` → 0 errors. The only warnings from part B's files are the 3 expected "scene not written yet (partial mode)" warnings in `content/u3/l4.json`.

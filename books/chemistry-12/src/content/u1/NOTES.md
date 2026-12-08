# Unit 1: extraction notes («العناصر الانتقالية»)

* **Book:** chemistry-12.
* **Unit range:** PDF 13–23 (printed 11–21; printed number = PDF − 2). Every `page` value is a PDF
  index.
* **Duties:** the whole unit, `unit.json`, `review.json` (review) and `content/front.json` (front,
  PDF 3–12).

## Lessons written

| id | Title | PDF pages (stub) | PDF pages (written) | Why the boundary moved |
|---|---|---|---|---|
| u1l1 | موقع العناصر الانتقالية في الجدول الدوري وخواصها العامة | 14–15 | 14–16 | The paragraphs on groups VIB, VIIB and VIIIB (end of «الخواص العامة») are on the top half of PDF 16, before the «التركيب الإلكتروني وحالات التأكسد» banner. |
| u1l2 | التركيب الإلكتروني وحالات التأكسد | 16–17 | 16–18 | Table (١–٣) «خواص عائلة الحديد» is at the top of PDF 18. The last paragraph of PDF 17 announces it, and it comes before the «الحديد (Fe)» banner. |
| u1l3 | الحديد | 18–22 | 18–23 | «نشاط (١–١) الكشف عن الحديد في أملاحه» is at the top of PDF 23, above «تقويم الوحدة». |
| review.json | تقويم الوحدة | — | 23 | |

* No lessons were merged or split. The ids, titles and the include list in `unit.json` are unchanged.
* `titleEn` is set on each lesson:
  * u1l3 «Iron» comes from the printed «(Fe)».
  * u1l1 and u1l2 are my translations; the book prints no English for them.
* `unit.json`:
  * `titleEn` «Transition Elements» is printed on PDF 13.
  * All 12 objectives are copied word for word. The lead-in «نتوقَّع منك بعد الانتهاء من دراسة هذه
    الوحدة أن تكون قادراً على أن:» is not repeated.
  * There is no `intro`, because the opening page has no text paragraph.
  * `image` and one opener image block are the periodic table on PDF 13, as a manual crop
    `crop:13:0.117,0.1855,0.886,0.491`. The opener has no printed caption, so the block has only `alt`.

## Counts

| Item | u1l1 | u1l2 | u1l3 | unit / review | Total |
|---|---|---|---|---|---|
| Top-level blocks (incl. nested) | 25 (25) | 14 (14) | 56 (60) | 1 opener | 96 (100) |
| Image blocks | 1 (added re-use of the opener table) | 0 | 1 (fig. ١–١) | 1 | 3 |
| Tables | 0 | 3 (١–١, ١–٢, ١–٣) | 0 | — | 3 |
| Equations | 0 | 0 | 17 (+2 in an added callout) | — | 17 |
| Book questions | 4 | 1 | 0 | 15 | **20** |
| Added questions (`generated`) | 10 | 9 | 10 | — | **29** |
| `scene3d` placeholders | 1 | 1 | 2 | — | 4 |

* **Book figures:** there are only two, and both are included.
  * The unit-opening periodic table (PDF 13). It has no auto box, so it uses a manual crop, checked
    by rendering. It is also shown in u1l1 with `origin: "added"`, because the first activity asks the
    student to look at the periodic table.
  * Fig. (١–١) «الفرن العالي (اللافح)», `fig:p020-1`. The auto box is correct: it holds all labels
    and leaves out the caption.
* **Tables:** tables (١–١) and (١–٢) on PDF 17 are printed as images in the PDF (auto boxes
  p017-1 and p017-2). I transcribed them as `table` blocks from 220-dpi crops instead of using images.
  * Table (١–٣) is real text and was checked against the PDF text layer.
  * Its two-level header «نصف القطر (Å): الذري | الأيوني» is flattened into two columns, «نصف القطر
    الذري (Å)» and «نصف القطر الأيوني (Å)».
* **Auto boxes not used, because they are not figures:**
  * p014-1: the lesson banner.
  * p014-2: the two red activity boxes. They are transcribed as `activity` blocks.
  * p016-1: the banner.
  * p018-1: table (١–٣), transcribed.
  * p018-2: the «الحديد (Fe)» banner.
  * p022-1: a Δ over an arrow.
  * p022-2: the «ملاحظة» box, transcribed as a callout.
  * p023-1 and p023-2: the activity and «تقويم الوحدة» banners.
  * Front-matter boxes p003–p012: logos, the anthem frame and the contents banners.
* **Book questions:**
  * u1l1 q01–q04 are the questions inside the two red activity boxes on PDF 14.
  * u1l2-q01 comes from the sentence «… حالات شاذة … يمكنك تحديدها إذا تمعَّنت النظر في الجدول
    (١–٢)». It is an implicit task, and I made it a question.
  * The review is the 11 printed questions, with question 11 (علِّل) split into r11a–r11e: 15 entries.
    Each one has `"lesson"` set.
  * Every in-lesson book question has a `check` block at its place, as in u2.
* **Added questions:** each lesson mixes mcq, truefalse, fill, match, numeric, order and open.
  * Numeric answers were checked in Python with Fe = 55.85 (table ١–٣) and O = 16:
    * 1000 kg Fe₂O₃ gives 699.44 kg Fe.
    * Fe₃O₄ is 72.36 % Fe.
  * Electron counts were checked in Python: every configuration in tables ١–١ and ١–٢, and the
    configurations of Fe, Zn and Hg in the answers, add up to Z.
  * All 20 chemical equations in the unit and in the added callouts were checked for balance in
    Python. All of them balance.

## Notation decisions

* Atomic numbers are printed as a left superscript (²⁶Fe), so they are written `${}^{26}Fe$`.
* The book writes the electron count of a sublevel as `(3d)¹`. I wrote it as `$(3d)^{1}$` where
  the book uses parentheses, and as `$[Ar]\,3d^{6}\,4s^{2}$` in configurations.
* Oxidation states printed over symbols use `\overset{II}{Fe}`:
  * `$(\overset{II}{Fe}O \cdot \overset{III}{Fe}_{2}O_{3})$`
  * magnetite's `$(\overset{II}{Fe} , \overset{III}{Fe})$`
* «FeO. Fe₂O₃» and «Fe₂O₃.nH₂O» use `\cdot`.
* Δ over an arrow is `\xrightarrow{\Delta}`.
* Gas is `\uparrow`. The precipitate arrow `\downarrow` appears only in my added callout.
* The book's unit spelling «Kj/mole» / «Kj» is kept, as `\text{ Kj/mole}`.
* Body digits are as printed. The book uses Western digits in «الدورات 4 ، 5 ، 6», «M⁺¹» and the
  oxidation states of table ١–١, and Arabic-Indic digits elsewhere (٥٥٫٨٥، ١٩٠٠°م، ٧٫٨٧٤ جم/سم٣).
  * The Arabic decimal mark is written «٫».
  * The degree sign (a small circle over م) is written «°م».
* **Reading numbers from the PDF:** the text layer is in a legacy visual-order Arabic font encoding
  (ALBAYAN), so it cannot be copied directly. I decoded only its digits to check every number on
  PDF 18–23 against the images.
  * For example, the limonite line reads «٥٧٫١٤٪ … ٢٥٫٥٣٪» in visual order. A first look at the
    image suggested «١٤٫٥٧».
* The ores (PDF 18–19) and the reactions of iron (PDF 22) are numbered lists that cross page breaks
  or have equations between their items. They are written as paragraphs with the printed «١ –»,
  «أ–» prefixes, so that the numbering does not restart.
* The VIB/VIIB/VIIIB … paragraphs keep the book's bold lead-in «**عناصر المجموعة IB**».

## Errors and doubtful points in the book, and how I handled them

1. **Tc configuration (table ١–٢, PDF 17).** The book prints Tc as [Kr] 4d⁶ 5s¹; the accepted
   configuration is [Kr] 4d⁵ 5s².
   * The table keeps the printed value.
   * An added `note` callout gives the correct one.
   * The answer to u1l2-q01 lists Tc among the anomalies "as printed" and explains this.
2. **Co atomic weight (table ١–٣, PDF 18).** The book prints ٥٨٫٦٢; the accepted value is about
   58.93.
   * The printed value is kept, with an added `note`.
   * The Fe and Ni values (55.85, 58.71) are correct for older tables.
3. **The chromium sentence (VIB, PDF 16)** reads «فإنه ليس من المستغرب ألاَّ يتأكسد الكروم
   بسهولة». The logic needs «من المستغرب», because Cr has the higher oxidation potential, so one
   would expect it to oxidise easily.
   * The printed text is kept.
   * An added `note` explains the meaning, with E°(Cr) ≈ +0.74 V and E°(Cd) ≈ +0.40 V.
4. **3FeO → Fe + Fe₂O₃ (PDF 18).** The equation is balanced. However, FeO is actually known to
   disproportionate into Fe + Fe₃O₄ (4FeO → Fe + Fe₃O₄).
   * The printed equation is kept.
   * An added `note` gives the real products.
5. **Doubtful values, kept without a callout:**
   * Limonite «٥٧٫١٤٪ حديد و ٢٥٫٥٣٪ ماء» (PDF 19). Natural limonite is variable, but these two
     figures are not consistent with a single Fe₂O₃·nH₂O formula.
   * V oxidation potential «ضعف جهد تأكسد الخارصين» (PDF 15). It is about 1.18 V against 0.76 V,
     roughly 1.5 times, not double.
   * Mn as the «13th» most abundant element in the crust (PDF 16). Sources give 12th.
   * Iron's volume increase on melting «٤٫٤٪» (PDF 21). Values of about 3.5–4.5 % are found.
   * Boiling point 2750 °C (PDF 21). An older value; it is now given as about 2860 °C.
   * The pig iron is called «الحديد الفضي» (PDF 21), exactly as printed. The usual term is «الحديد
     الغُفل».
6. **Obvious typos corrected:**
   * PDF 15: «الصوديوم والماغنيسيوم الألومونيوم» → «… والألومونيوم» (missing و).
   * PDF 19: «والفوسفور الألومينيوم» → «والفوسفور والألومينيوم».
   * Review 11 (هـ): «اللانثانيدان» → «اللانثانيدات». «سلسلتي» is kept as printed.
   * Preface (PDF 6): «المسلمات» → «السلسلات».
   * Preface (PDF 7): «الكربوهيدات» → «الكربوهيدرات».
   * Foreword (PDF 5): «وبمايتناسب» → «وبما يتناسب».
7. **The preface's «( المجموعة الأولى (A) والفرعية (B)»** has an unbalanced parenthesis and
   «الأولى» where «الرئيسة» is meant. Kept as printed, apart from the stray space.

## Book questions answered with an assumption

* **u1l1-q01 «كم عددها؟»** The number depends on what is counted. The answer gives:
  * 10 per series;
  * 30 in the three main series;
  * 40 including period 7 as drawn in the book's table;
  * 14 + 14 inner transition elements.
* **u1l1-q04 «هل هذه العناصر انتقالية؟»**
  * Fe is a transition element.
  * Zn and Hg sit in the d-block and the book counts group IIB as main transition elements, but
    by the book's own rule (a partly filled d or f subshell) they do not qualify. The answer
    explains both views.
* **u1-r04** asks the student to draw a table of their own design. The model answer is a
  suggested table, given as blocks.
* **u1-r08** asks for a drawing. The model answer reuses fig. (١–١) and adds all the furnace
  equations.
* **u1-r10 «كيف يمكن الكشف عن الحديد في أملاحه؟»** The book only points to the separate activity
  book (نشاط ١–١) and gives no tests. The model answer, and an added callout after the activity in
  u1l3, give the usual school tests:
  * NaOH (Fe(OH)₂ is greenish white, Fe(OH)₃ is reddish brown);
  * KSCN (blood red with Fe³⁺);
  * ferrocyanide and ferricyanide (blue).

  These are standard chemistry, not text from this book.
* **u1-r11b «يعتبر الحديد من المواد المختزلة»** The book states it but gives no reason. The answer
  uses electron loss (Fe → Fe²⁺ + 2e⁻) and the book's reaction with acids.

## Front matter (`content/front.json`, PDF 3–12)

* **`credits`** has one line per group:
  * ministry;
  * author team (6 names, the head first);
  * review team;
  * coordination;
  * artwork, typesetting and corrections;
  * design supervision;
  * the higher curriculum committee (24 names).

  The committee on PDF 4 is printed in two columns. It is listed row by row (right, then left),
  after the head of the committee and before the last centred name.
* **`edition`:** «١٤٣٨هـ - ٢٠١٧م».
* **`foreword`** «تقديم» (PDF 5): 8 blocks. The text is the same as in the physics book's foreword
  and was checked against the chemistry page.
* **`preface`** «مقدمة» (PDF 6–8): 19 blocks. Paragraphs that cross a page break carry the page they
  start on.
* **`description`** is my own 3-sentence summary built from the preface and the contents.
* **`sourcePages`:**
  * title 3;
  * anthem and committee 4;
  * foreword 5;
  * preface 6–8;
  * contents 9–12.
* The national anthem (PDF 4) and the table of contents (PDF 9–12) are not transcribed. The
  contents only repeat the unit and lesson titles.

## Not done / limitations

* The four scenes are proposals only (see SCENES.md). The validator warns «scene not written yet»
  for the 4 placeholders, which is expected in partial mode.
* Table (١–٢)'s period-5 and period-6 columns are rendered as two plain columns, in the book's
  right-to-left order: the period-5 column comes first.
* Validation: `python3 tools/qbook.py validate books/chemistry-12/src --source --partial` gives
  0 errors. The only u1 warnings are the 4 scene placeholders.

## Verification

An independent check of the whole unit (PDF 13–23) and the front matter (PDF 3–12).

**What I checked**

* Every page image (PDF 3–9 and 13–23) against `unit.json`, `l1.json`, `l2.json`, `l3.json`, `review.json`
  and `content/front.json`: paragraphs, headings, activity boxes, the «ملاحظة» box, all 17 equations, the
  three tables, every review question.
* All numbers on PDF 14–23 were decoded from the PDF text layer. The ALBAYAN font uses the Mac-Arabic code
  page (0xB0–0xB9 = ٠–٩, 0xA5 = ٪). Page numbers and «١٠٪» decode correctly, so the decoding is reliable.
  It confirms:
  * the limonite values ٥٧٫١٤٪ (iron) and ٢٥٫٥٣٪ (water);
  * table (١–٣): ٥٥٫٨٥ / ٥٨٫٦٢ / ٥٨٫٧١, ١٫١٦ / ١٫١٦ / ١٫١٥, ٠٫٧٦ / ٠٫٧٤ / ٠٫٧٢;
  * ٤٠–٧٠٪, ٤٥–٥٠٪, ٢٥–٥٠٪, ١٩٠٠°م, −394 and +173, ٩٥٪ / ٤٪;
  * ٧٫٨٧٤ جم/سم٣ at ٢٠°م, ١٥٣٥°م, ٢٧٥٠°م and ٤٫٤٪.
* Tables (١–١) and (١–٢) were checked digit by digit on 220-dpi crops. In Python, every configuration adds
  up to Z. Tc keeps the book's 4d⁶ 5s¹, with the added note.
* In Python, every chemical equation in the lessons, the added callouts and the review model answers is
  balanced (20 equations).
* The numeric answers were recomputed:
  * u1l3-g06: 699.44 kg;
  * u1l3-g07: 72.36 %;
  * u1l1-g09: 9;
  * u1l2-g03: 7;
  * u1l2-g04: 2.
* I re-read every mcq key, truefalse value and correction, fill accept list, match and order key, and model
  answer against the book. All are correct.
* Figures:
  * The unit opener crop `crop:13:0.117,0.1855,0.886,0.491` and `fig:p020-1` were rendered. Both are
    complete, with labels and without captions.
  * There are no other educational figures in the range.
* The front matter:
  * The credits were checked against PDF 3–4: the 6 authors, 3 reviewers and the art team, and all 24
    committee members, row by row.
  * The foreword (PDF 5) and preface (PDF 6–8) were checked paragraph by paragraph.
* The scene placeholders sit next to their content, and the SCENES.md proposals are concrete.

**Corrections**

* `front.json`: in the foreword (PDF 5) and the preface (PDF 6), the «بسم الله الرحمن الرحيم» line is printed
  above the «تقديم» / «مقدمة» heading. It was placed after it, so the two blocks are now in book order.
* `review.json` u1-r06: the model answer said the f-block elements share the first element's properties
  «إلى حد كبير». The book says «مطابقة إلى حد ما». The model answer now uses the book's wording.

No transcription, notation, answer or figure errors were found in the lessons.

**Still uncertain:** nothing new. The book-error notes above (Tc, Co, the chromium sentence, 3FeO, and the
doubtful values in point 5) remain as the converter handled them.

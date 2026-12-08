# Unit 5 «الوراثة الجزيئية»: extraction notes

This part is the whole unit, PDF pages 127–139 (printed ١٣١–١٤٣). Page numbers in the JSON are PDF page indexes,
where printed = PDF + 4.

## Lessons written

| id | title | PDF pages (stub) | PDF pages (written) | top-level blocks | image blocks | book Q | added Q |
|---|---|---|---|---|---|---|---|
| u5l1 | الكروموسومات والجينات | 128–130 | 128–131 | 35 | 4 | 10 | 10 |
| u5l2 | دور حمض DNA في نقل الصفات الوراثية | 131 | 131 | 4 | 0 | 2 | 6 |
| u5l3 | الحمض النووي الرايبوزي | 132–133 | 132–134 | 29 | 3 | 6 | 10 |
| u5l4 | خطوات بناء البروتين | 134–135 | 134–136 | 12 | 1 | 0 | 9 |
| u5l5 | تطبيقات في الوراثة الجزيئية | 136–138 | 136–138 | 12 | 2 | 0 | 9 |
| review.json | تقويم الوحدة | 139 | 139 | – | – | 7 | – |
| unit.json | unit opener | 127 | 127 | 1 | 1 | – | – |

Totals:

* 92 top-level lesson blocks, plus 1 opener block in `unit.json`.
* 10 image blocks for the book's 10 numbered figures, plus the opener image.
* 25 book questions: 18 in the lessons and 7 in the review.
* 44 added questions. Lessons u5l2, u5l4 and u5l5 have 6–9 each; the others have 10.
* 3 tables:
  * جدول (١) (two-base combinations)
  * the codon dictionary of Fig. 7, written out as a table (Fig. 7 also remains as an image)
  * a table inside the model answer of `u5-r02`
* 5 added `note` callouts (see below).
* 4 scene placeholders. Their proposals are in `SCENES.md`:
  * `scenes/u5-dna-double-helix.json` (u5l1, p129)
  * `scenes/u5-dna-replication.json` (u5l1, p131)
  * `scenes/u5-transcription.json` (u5l3, p133)
  * `scenes/u5-translation.json` (u5l4, p136)

### Lesson boundaries and titles (no merge, no split; ids and the lesson list unchanged)

The stub page ranges follow the table of contents, which gives only the page where each lesson starts. The real
section breaks fall mid-page, so the page ranges are adjusted:

* **u5l1** also covers p131. Steps ٢–٣ of DNA replication, Fig. 4 and النشاط (١) are on p131, above the heading
  «دور حمض DNA في نقل الصفات الوراثية».
  * The unit's introduction on p128 is the start of this lesson:
    * the banner «الوراثة الجزيئية Molecular Genetics», written as a level-2 heading, as in unit 4
    * the opening paragraph
    * the four review questions
* **u5l2** is very short: a heading, one paragraph, two questions and one closing sentence. It is kept as its own
  lesson because the table of contents lists it.
* **u5l3** also covers p134. The section «الشفرة الوراثية The Genetic Code» starts at the bottom of p133 and
  continues on p134 with جدول (١), Fig. 7 and the Stop/Start paragraph. It answers the question that u5l3 itself
  raises at the end of the RNA section, so the whole section is kept together in u5l3. u5l4 starts at the heading
  «خطوات بناء البروتين Protein Synthesis» on p134.
* **u5l4** also covers p136. Steps ٣–٦ and the paragraph after them are at the top of p136. u5l5 starts at the
  heading «تطبيقات في الوراثة الجزيئية» on the same page.
* **Title of u5l2.** The stub (from the table of contents) reads «دورة حمض DNA…». The lesson heading on p131 reads
  «دور حمض DNA في نقل الصفات الوراثية», and «دورة» is a typo, so the title follows the heading.
* **Title of u5l3.** The stub has «الريبوزي». The book's table of contents and heading print «الرايبوزي», and the
  title follows the book.

### unit.json

* `titleEn` is «Molecular Genetics», as printed on p127.
* `objectives` holds the 6 objectives of «أهداف الوحدة». Objective ١ is corrected from «كلاً من» to «كلٍّ من».
* `image` and the opener block are `fig:p127-2`, the three-part DNA picture. It has no printed caption.
* There is no `intro`, because p127 has no paragraph text. The introduction on p128 is in u5l1.
* `id`, `number`, `color`, `pages`, the lesson includes and `questions` are unchanged.

## In-text questions

Every question printed in the text is kept in the text at its place and also converted to a book question
(`open`, with a model answer):

* **u5l1:**
  * the 4 review questions on p128
  * the 2 questions about the other nucleic acid
  * «ما هو تعريف الجين؟ ومم يتكون؟»
  * the 2 cell-cycle questions on p130
  * النشاط (١)
* **u5l2:** the 2 questions on p131.
* **u5l3:**
  * «ما الفرق بين RNA و DNA؟»
  * «ماذا تستنتج من ذلك؟» (embryo cells)
  * «ما دور الريبوسومات في الخلية؟»
  * «كيف يتم نسخ حمض RNA…؟»
  * the Fig. 6 comparison
  * «فكيف تعمل هذه القواعد النيتروجينية…؟»
* **u5l4 and u5l5** print no questions, only «انظر الشكل…/تتبّع…» instructions. They have added questions only.
* **Review (p139):** 7 questions, `u5-r01` … `u5-r07`, each with a `lesson` tag. Question ٢ (fill in the
  scientists' table) is `open`, with a table as its model answer.

## Typos corrected silently in the text

| page | printed | written |
|---|---|---|
| 127 | تبين مكونات كلاً من الكروموسوم والجين | كلٍّ من |
| 128 | علمت اثناء دراستك | أثناء |
| 128 | إن الخلية الحية تحتوي … وإن هذه الكروموسومات | أن … وأن |
| 128 | وقدتمكن | وقد تمكن |
| 129 | للحمض النووي DNA .كانت قد التقطتها روزا ليندا فرنكلين وقد توصل | DNA كانت قد التقطتها روزا ليندا فرنكلين. وقد توصل (the full stop moved to the end of the sentence) |
| 131 | step ٣ ends without a full stop | full stop added |
| 133 | «…وترجمتها إلى بروتينات؟» (a statement) | full stop |
| 134 | «بالشفرة الوراثية ؛ وهكذا TAT,GAC,ATT» (visual order) | «بالشفرة الوراثية TAT, GAC, ATT؛ وهكذا»: the RTL reading order of the printed line |
| 135 | Fig. 8 caption «تخليق جزيئ البروتين» | جزيء |
| 136 | «على حمض DNA والوراثة، الجزيئية» | والوراثة الجزيئية (stray comma) |

These are kept as printed:

* the book's mixed spellings:
  * «الرايبوسومات» and «الريبوسومات»
  * «الشفرة» and «الشيفرة»
  * «روزا ليندا فرنكلين» (p129) and «روزا ليندا فرانكلين» (p139)
  * «آفري» and «افري»
  * «المسئولة»
* number agreement: «بثلاثة روابط هيدروجينية», «تدخل أربعة قواعد»
* «أن للحمض النووي تركيب سُلّمي مؤلف» and «أن لكل إنسان تسلسل محدد»
* «DNA Finger Print»
* the figure labels «إستنساخ» and «شريط DNA الغير فعال»: these are inside the images, and the alt text uses
  «غير الفعال»

## Scientific and historical errors in the book

These have added `note` callouts. The printed text is kept.

1. **p129: «…واطسون … وفرانسيس كريك … في عام ١٩٥٢م».** Watson and Crick published the double helix in *Nature* on
   25 April **1953**. Franklin's X-ray photo (with Raymond Gosling) is from 1952. The callout «تدقيق تاريخي» says
   this and adds the 1962 Nobel Prize. The review answer `u5-r02` gives the book's year and the correct year.
2. **p132, evidence ٣: «علماً بأن الرايبوسومات تمثل ثلثي جزيء حمض RNA».** This is garbled. The fact is that rRNA
   makes up about two-thirds of the ribosome's mass, and that rRNA is the most abundant RNA in the cell (about
   80 %). The callout «تدقيق علمي» says this.
3. **p136: «…أو إنتاج جين جديد للدم…».** Genes do not produce genes; they code for proteins, for example
   haemoglobin. The callout «تدقيق علمي» says this.

These two added `note` callouts are clarifications, not corrections:

* **p128, «توضيح علمي».** The book says chromosomes «تتكون من حموض نووية». The callout adds that a chromosome is
  one long DNA molecule wound around histone proteins, and that genes are segments of that DNA. This supports
  objective ١ and review question ١.
* **p134, «ملاحظة على قراءة القاموس».** The examples TAT, GAC, ATT use DNA letters, but the Fig. 7 dictionary
  uses mRNA codons, where U replaces T. A student who looks up TAT in Fig. 7 will not find it. The callout also
  names the three stop codons and AUG.

These are noted here only, with no callout:

* **p138.** «استبدال ذلك الجين بآخر سليم». The procedure in Fig. 10 inserts a working copy into a chromosome; it
  does not remove the faulty gene.
* **p137.** Matching bands show paternity with very high probability, and a mismatch excludes it. The book says
  «يثبت». The explanation of `u5l5-g03` keeps to the book's logic.
* **p132.** The Central Dogma sentence says that mRNA «يقوم … بترجمة المعلومات», although mRNA is what gets
  translated. The meaning is clear from Fig. 5, so I added nothing.

## Uncertain text

* **p136, «أو طوله أو مقدار دكَانته».** This is clearly printed with a fatha on the kaf. It may be a misprint of
  «ذكائه» (intelligence), or «دُكنة» (darkness of colour). It is kept as printed and not interpreted.
* No other text was illegible. The OCR of the RNA/DNA letters and of the figure labels is garbled, so these were
  read from the 150 dpi page images and from 200–300 dpi renders of the PDF:
  * the base sequences of Fig. 6: inactive strand T G C G G A T G C G, RNA U G C G G A U G C G
  * the labels of Figs. 3, 8, 9 and 10
  * the 64 codons of Fig. 7

## Verification of answers (Python)

* The **Fig. 7 dictionary**, as read from the image, was compared codon by codon with the standard genetic code:
  * 64 codons, 0 differences
  * stops: UAA, UAG, UGA
  * AUG is Met/start

  The table block is generated from the standard code with the book's labels («Met or start», «Stop»).
* **Computed answers:**
  * combinations: $4^{1} = 4$, $4^{2} = 16$, $4^{3} = 64$
  * complement of ATGCCA = TACGGT
  * mRNA from the active strand TACGGA = AUGCCU
  * AUG UUU GGC UAA → Met–Phe–Gly–stop
  * GCA → Ala
  * anticodon of AUG = UAC (as in Fig. 8)
  * hydrogen bonds: 6 C–G + 4 A–T = 26
  * A = 30 % → G = 20 %
  * a 303-base coding region → 101 codons → 100 amino acids
  * codon counts: Leu 6 and Gly 4
* **Fig. 6:** the comparison answer (`u5l3-q05`) uses the sequences read from the 300 dpi render.

## Questions answered with an assumption

* **`u5l1-q01` … `q04`.** These are the unit's review questions on Mendel, gametes, dominance and non-Mendelian
  inheritance. They are answered from unit 4, following u4l3's «التوارث غير المندلي للصفات» for `q04`.
* **`u5l1-q08` / `q09`** (cell cycle). The book of this unit does not name the phases. The answers use G1, S and
  G2 of interphase, with Arabic names («النمو الأولى»، «البناء أو التخليق»، «النمو الثانية»), because the wording of
  the grade-10 book is not available here.
* **`u5l1-q06` and `u5l3-q01`** (DNA vs RNA). They add the sugar difference (deoxyribose vs ribose) to the book's
  two differences. The explanation says that this comes from the names.
* **`u5l3-q04`** («كيف يتم نسخ حمض RNA، وكيف تصنع الخلية البروتين؟») is a lead-in question. Its answer summarises
  Fig. 6 and the protein-synthesis steps of u5l4.

## Figures

All figures use the `figures.json` boxes except Fig. 5. All were rendered and checked:

| figure | box |
|---|---|
| unit opener | `fig:p127-2` |
| Fig. 1 | `fig:p129-1` |
| Fig. 2 | `fig:p130-1` |
| Fig. 3 | `fig:p130-2` |
| Fig. 4 | `fig:p131-1` |
| Fig. 6 | `fig:p133-1` |
| Fig. 7 | `fig:p134-1` |
| Fig. 8 | `fig:p135-1` |
| Fig. 9 | `fig:p137-1` |
| Fig. 10 | `fig:p138-1` |

* **Fig. 5** uses the manual crop `crop:132:0.188,0.4615,0.3195,0.6525`. With the 3 pt padding, the `fig:p132-1`
  box took in the top of the caption and the edge of the next text column.
* **Fig. 8.** The caption «الشكل (٨) تخليق جزيئ البروتين» is printed in a framed box **inside** the figure frame,
  at the top right. It cannot be cut out without cutting the figure, so it stays in the image. The `caption` field
  repeats it, with «جزيء» corrected.
* **Not used** (decorative):
  * `p127-1`, the unit title banner
  * `p127-3`, the «أهداف الوحدة» label
  * `p128-1`, the «الوراثة الجزيئية Molecular Genetics» banner, which is written as a heading
* **Fig. 7** (codon dictionary) is kept as an image and is also written out as a `table`, 16 rows × (first base,
  U, C, A, G, third base), so the codons are readable on a phone and searchable. The table is not marked
  `origin: added`, because its content is the book's; its caption says that it is the text of Fig. 7. This
  matches how unit 4 writes out Punnett-square figures.

## Layout decisions

* DNA replication (steps ١–٣, p130–131) and protein synthesis (steps ١–٦, p134–136) are interrupted by figures
  (Fig. 3, and Fig. 8, which takes the whole of p135). The steps are written as paragraphs that start with the
  printed number («١– …»), as in unit 4, because list blocks cannot start at a given number.
* The question lines that start with a dash in the text are bullet lists where several follow each other, and
  paragraphs starting «– » where one stands alone.
* The definition of the gene (p130) is a `definition` block, because the book introduces it as a definition
  («يمكن تعريف الجين بأنه…»). The question before it stays as a paragraph.
* `$n = 4^{2} = 16$` (p133) and `$٤^{٣} = ٦٤$` (p134) are inline QMath with the book's own digits: Latin on p133
  and Arabic-Indic on p134.

## Not done

* Nothing in the range was skipped.
* The scenes themselves are not written; only the proposals are, which is expected. The validator's four "scene
  not written yet" warnings for u5 are these placeholders.

## Verification

An independent verifier checked the whole unit (PDF 127–139) against the page images, with 300–500 dpi renders of
the PDF where details were small.

### What was checked

* **Completeness and order.** Every page from 127 to 139 was compared block by block with `l1`–`l5.json`,
  `review.json` and `unit.json`. All paragraphs, the definition boxes, the lists, both step sequences
  (replication and protein synthesis), النشاط (١), جدول (١), the 10 figures and the opener are present and in
  order. The adjusted lesson page ranges match where the sections break on the page.
* **Wording.** A word-level diff against the OCR was run for every page. Every difference was read on the image.
  All differences were OCR noise or the typo fixes listed above. No transcription errors were found.
* **Figure data.**
  * **Fig. 6 sequences**, read at 300 dpi: inactive strand T G C G G A T G C G; RNA U G C G G A U G C G, paired
    U-A, G-C, C-G, G-C, G-C, A-T, U-A, G-C, C-G, G-C with the active strand. These confirm the alt text, the
    answer of `u5l3-q05` and the transcription scene.
  * **Fig. 4:** the original C C C pairs with the new G G G, which confirms the example in `u5l1-q10`.
  * **Fig. 8:** anticodon UAC on AUG; stop at UAG after GAC/CUG.
  * **Fig. 9:** of the 3 yellow bands, 2 have no counterpart in the mother's lane.
* **Codon table.** The 64 codons of the table block were checked in Python against the standard genetic code
  (0 differences), and against the image of Fig. 7.
* **Computed answers.** All were recomputed in Python:
  * 4¹, 4² and 4³
  * complement of ATGCCA = TACGGT
  * transcription of TACGGA = AUGCCU
  * AUG UUU GGC UAA = Met–Phe–Gly–stop
  * GCA = Ala
  * codon counts: Leu 6, Gly 4, stop 3
  * 6 × 3 + 4 × 2 = 26 H-bonds
  * A = 30 % gives G = 20 %
  * 303 bases → 101 codons → 100 amino acids
* **Keys and answers.** All mcq keys, truefalse values and corrections, fill accept lists, match pairs, order keys
  and the model answers of the 25 book questions were checked.
* **Book questions.** All 18 in-text questions and the 7 review questions are present, with `page`, `ref` and a
  `lesson` tag in the review.
* **Added questions.** All 44 were checked. Each has one defensible answer, and every lesson has at least 6.
* **Figures.** All 11 image references were rendered and inspected. All are complete with their labels, and none
  includes body text. The caption of Fig. 8 printed inside its frame is unavoidable, as noted above.
* **Scenes.** The 4 placeholders sit next to their content, and the `SCENES.md` proposals are concrete.
* **unit.json.** The 6 objectives were compared with p127.

### Corrections

| file | question | what |
|---|---|---|
| l3.json | `u5l3-g05` explanation | notation: the base mapping was written with Unicode arrows between Latin letters («T ← A، A ← U…»). In an RTL paragraph, bidi lays this run out left to right, so the arrows seemed to point from the mRNA base to the template base. It now says «يقابل T القاعدة A، ويقابل A القاعدة U…». |
| l3.json | `u5l3-g10` explanation | notation: same problem («AUG ← Met…»). It now says «الشفرة AUG تحدد Met (وهي شفرة البدء)، والشفرة UUU تحدد Phe…». |
| l1.json | `u5l1-g06` explanation | notation, for clarity: «A ← T، T ← A…» is now «يقابل A القاعدة T…». For complements the meaning was not wrong, but the arrows were ambiguous in the same way. |

No missing content, transcription errors, wrong answers or bad crops were found.

### Still uncertain

* p136, «مقدار دكَانته»: a 500 dpi render confirms the printed form «دكَانته» (a fatha on the kaf). It is probably a
  misprint of «ذكائه», and it is kept as printed (see «Uncertain text» above).
* p132, «يوراسيل (U) Uracil»: the order of «(U)» and «Uracil» is ambiguous in the RTL layout, and the bidi layout
  of the line suggests «Uracil (U)». It is kept, because the meaning is the same.
* The validator gives 0 errors. The only u5 warnings are the 4 expected «scene not written yet» warnings.

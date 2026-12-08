# Unit 7 — extraction notes (الفيزياء النووية, PDF pages 175–186)

All page numbers are PDF page indexes (printed page = PDF − 2).

## Files and lessons

| Lesson | Title | PDF pages | Blocks | Figures | Book Qs | Generated Qs |
|---|---|---|---|---|---|---|
| u7l1 | تركيب النواة | 176–177 | 17 | 0 | 0 | 9 |
| u7l2 | النشاط الإشعاعي | 177–180 | 37 | 1 (fig 1) + table 1 | 2 | 10 |
| u7l3 | التحلل الإشعاعي وعمر النصف | 181 | 13 | 1 (fig 2) | 0 | 9 |
| u7l4 | طاقة الربط النووية | 182–183 | 16 | 0 | 0 | 9 |
| u7l5 | التفاعل المتسلسل | 183 | 7 | 1 (fig 3) | 0 | 8 |
| u7l6 | المفاعلات النووية السلمية | 184 | 5 | 1 (fig 4) | 0 | 7 |
| review.json | تقويم الوحدة | 185–186 | — | — | 14 | — |

Totals: 95 blocks (none nested: the unit has no worked examples), 4 book figures + the unit
opening photo, 1 table, 1 activity, 7 equation blocks, 6 `scene3d` placeholders,
16 book questions (2 in lessons + 14 in the review), 52 generated questions.

* No merges: every TOC entry is its own lesson. u7l5 (التفاعل المتسلسل, which also
  contains «القنبلة الهيدروجينية») and u7l6 (one page) are short but are separate TOC entries.
* u7l4 «طاقة الربط النووية» also holds the sub-section «الإنشطار النووي» (p.182) and the
  boxed «تعريف الإنشطار النووي» at the top of p.183, because they come before the next TOC
  heading «التفاعل المتسلسل» on p.183.
* `unit.json`: the 7 objectives verbatim (lead-in sentence not repeated), `image` =
  `crop:175:0.126,0.188,0.877,0.568` (the auto box p175-1 was the objectives panel, not the
  photo). The photo has no printed caption, so there is no unit `blocks` image. The five
  introductory paragraphs at the top of p.176 are used as the unit `intro` **and** kept at the
  start of lesson u7l1 (same approach as u4/u5).
* Validation: `qbook.py validate … --source --partial` → 0 errors in u7; the only u7 warnings
  are the 6 "scene not written yet" placeholders.

## Notation decisions (QMath)

* Nuclides are written with prescripts on an empty base, e.g. `{}^{226}_{88}Ra`, with the
  **Western digits the book prints** for mass/atomic numbers (the book typesets all nuclear
  symbols in Latin type with Western digits). Because these expressions contain no Arabic
  characters they lay out left-to-right automatically, so prescripts appear on the left of the
  symbol. The one nuclear equation that ends with the Arabic word «طاقة» (p.176) has
  `"dir": "ltr"` so its prescripts are not mirrored.
* The word equation of p.176 («جسيم الفا + نواة بريليوم ← نواة كربون + نيوترون + طاقة») is an
  RTL equation; the arrow is written `\leftarrow` because the renderer does not mirror arrows in
  RTL, and the book's arrow points left (towards the products in reading direction).
* β⁻ / β⁺ → `\beta^{-}`, `\beta^{+}`; neutrino `\nu`, antineutrino `\bar{\nu}` (the book's glyph
  on pp.178–179 is an italic ν with a bar).
* Binding energy: «طاقة الربط النووية = Δ ك × ع_ض²» → `\text{طاقة الربط النووية} = \Delta ك \times ع_{ض}^{٢}`.
* The book mixes «و.ك.ذ» and «و.ك.د» (unit of atomic mass) on p.182; all written «و.ك.ذ».
* Numbers in the radium paragraph (138, 88, 50) are printed with Western digits in the book and
  kept so; other numbers are Arabic-Indic as printed. Decimal mark «,» as printed.

## Figures

All 4 figures are included with their printed captions; auto boxes were correct for all of them:
fig 1 `fig:p180-1`, fig 2 `fig:p181-1`, fig 3 `fig:p183-2`, fig 4 `fig:p184-1`.
Table (١) on p.180 is a real `table` block (the auto box p180-2 was the table, not used).
Auto boxes not used (not figures): p175-1 (objectives panel), p176-1 (nuclear equation),
p180-2 (table), p180-3 («نشاط» banner), p183-1 (fission definition box), p185-1 (review
banner), p186-1/p186-2 (page border strips). Every image has an `alt` description.

## Illegible / uncertain

Nothing was illegible. Small points:

* p.181 fig 2 labels the gas «غاز مثالي» while the text says «غاز خامل»; both kept as printed
  (alt text quotes the label).
* p.178: the book writes the β⁻ equation with ν̄ and then says «ν̄ يسمى النيوترينو»; on p.179 it
  correctly names ν̄ the «المضاد للنيوترينو (أنتنيوترينو)». Kept as printed.

## Corrections of obvious typos (silently fixed)

* English headings: «Radioactivty Decay» → «Radioactivity Decay» (p.181), «Neuclear Binding
  Energy» / «Neuclear Fission» → «Nuclear …» (p.182). `titleEn` of u7l3 is «Radioactive Decay &
  Half-Life».
* p.182 «عدد النيوتروتان» → «عدد النيوترونات»; «لنواه اليورانيوم» → «لنواة».
* p.179 «إلى مستوي أدنى» → «مستوى»; «وطول موجي قصيراً جداً» → «قصير جداً».
* Spacing and punctuation normalised (Arabic comma after clauses, no space before «.»).

## Book content issues kept as printed

* **p.183 definition of fission:** «نواتين خفيفتين **مجموع عددهما الذري أقل** من العدد الذري
  للنواة الأم». This is physically wrong: the atomic numbers of the fragments add up to the
  parent's (Ba 56 + Kr 36 = U 92, charge conservation); it is the sum of the **mass numbers**
  that is smaller (neutrons are released). The p.182 text («كل منهما له عدداً ذرياً أقل») is
  correct. The definition is kept verbatim and followed by an added note (`origin: "added"`)
  explaining this; no generated question relies on the book's wording.
* p.177: «النواة تميل بشكل طبيعي إلى أن يكون عدد البروتونات فيها مساوي لعدد النيوترونات» —
  true only for light nuclei (heavy stable nuclei have N > Z); kept.
* p.181: «ويتوقف عمر النصف لأي عنصر على عدده الكتلي ونشاطه الإشعاعي» — a simplification
  (half-life is a property of each nuclide); kept.
* p.182 uses atomic masses (1.0078 = hydrogen atom, 4.0026 = helium atom) and calls them
  proton / nucleus masses; this is the usual school approximation (electron masses cancel). Kept.
* p.184 «الإشعاعات النووية المخففة بشدة» (medicine) is ambiguous; kept, and not used in a
  generated question.

## Book questions — where they went and assumptions

In-lesson (source.kind "book"):
* u7l2-q01 — the «لماذا؟» at the end of the β⁻ paragraph (p.178).
* u7l2-q02 — the «نشاط» research task (p.180) as an open question with a model answer
  (Chernobyl 1986, Hiroshima/Nagasaki 1945, environmental and health damage).
The rhetorical questions of the intro («فكيف تنتج هذه الطاقة…؟»، «ممّ تتركب النواة؟»،
«فماذا يحدث للأنوية المشعة…؟») are answered by the text itself and were not made questions.

Review (pp.185–186), 7 questions → 14 entries, all with `lesson`:
Q1 (أكمل) 1–4 → u7-r01a…d (`fill`); Q2 (✓/✗) 1–4 → u7-r02a…d (a, b false with corrections);
Q3 (two statements) → u7-r03 `mcq` with 2 choices, `shuffle: false`; Q4 → u7-r04 `open`;
Q5 → u7-r05 `numeric`; Q6 → u7-r06 `numeric`; Q7 → u7-r07a (mass number), u7-r07b (atomic number).

Assumptions:
* Constants: the unit gives 1 و.ك.ذ = 1.66 × 10⁻²⁷ kg (p.182) but no value for the speed of
  light; c = ع_ض = 3 × 10⁸ m/s is used everywhere (stated in each explanation). MeV values in
  explanations use 1 eV = 1.6 × 10⁻¹⁹ J.
* Q5 «متوسط طاقة الربط النووية» = binding energy per nucleon. Q5 gives the proton and neutron
  masses; Q6 does not, so the same values (1.0078, 1.0087 u) are used. Both use the given
  **atomic** masses as the nucleus mass (book convention). Results: Q5 Δm = 0.11316 u,
  E = 1.691 × 10⁻¹¹ J, per nucleon **1.208 × 10⁻¹² J** (≈ 7.55 MeV); Q6 Δm = 0.0856 u,
  **E = 1.279 × 10⁻¹¹ J** (≈ 80 MeV). Tolerance 3 % to allow rounding of intermediate steps.
* Q1 (٣) has a long answer; `accept` lists the book's phrases («اكتشاف درجة الامتصاص للأملاح
  الكلسية من التربة»، «القضاء على الحشرات الضارة») and short variants.
* Q7 does not state uranium's atomic number; 92 is given in the stem of u7-r07b (it appears in
  the lesson as ²³⁵₉₂U).
* All answers and explanations are written by the converter (the book prints no answers).

## Additions (origin "added")

* Definition blocks «النشاط الإشعاعي الطبيعي» (u7l2, p.177) and «طاقة الربط النووية» (u7l4,
  p.182): the book names these concepts inside paragraphs (and the objectives ask students to
  define them) but has no definition box; the added definitions paraphrase the book's sentences.
  The book's own definitions («عمر النصف», «الإنشطار النووي») are `definition` blocks with the
  book's wording.
* u7l4: a note applying the binding-energy formula to the book's helium numbers
  (≈ 4.54 × 10⁻¹² J), and the fission note described above.
* 6 `scene3d` placeholders (see SCENES.md): u7l1 p.177, u7l2 p.180, u7l3 p.181 (two),
  u7l4 p.182, u7l5 p.183.
* Generated half-life questions use repeated halving only (the book gives no decay formula).

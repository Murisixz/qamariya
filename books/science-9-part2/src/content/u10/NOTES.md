# Unit 10 «الهالوجينات»: extraction notes

Source: `original/science-9-part2.pdf`, PDF pages 32–41 (printed 30–39; PDF = printed + 2). One agent
(batch A) converted the unit. Duty: `review`.

## Lessons written

| id | title | PDF pages | remarks |
|---|---|---|---|
| u10l1 | خصائص الهالوجينات | 33–34 | opening paragraph, نشاط (١) with شكل (١) (periodic table) and جدول (١) to fill, framed box «الهالوجينات عناصر نشطة جداً…», «اختبر نفسك» (p34) |
| u10l2 | الهالوجينات في حياتنا | 35–37 | شكل (١) village photo, objectives list (p35), questions on شكل (٢) and شكل (٣), framed box on acids (p36), «اختبر نفسك» (p36–37) with جدول (١) and جدول (٢) |
| u10l3 | الكلور | 38–40 | objectives list (p38), نشاط (١) preparation of chlorine with شكل (١), word and symbol equation (p39), the activities table جدول (١), the equations to complete (p40), «اختبر نفسك» (p40) |

No merge or split. Lesson 1 has no «نتوقع منك…» list, so `objectives` is left out there; lessons 2 and 3
have the list verbatim in `objectives`.

The figure of نشاط (١) sits between the activity's steps in both u10l1 (p33) and u10l3 (p38–39), so
each activity is written as «نشاط (١)» + the figure + «نشاط (١) — تابع». The empty tables that the
student fills (u10l1 جدول (١), u10l3 جدول (١)) are kept as `table` blocks with empty cells; the added
«ماذا يُتوقَّع أن تلاحظ؟» notes give the filled versions. The framed pink boxes are `callout`
`important`. The tables inside «اختبر نفسك» of u10l2 (جدول ١ list of materials, جدول ٢ report
headings) are reproduced inside the model answers of q09 and q12.

`unit.json`: `titleEn` "The Halogens"; `objectives` = the three opener questions verbatim; `image` =
the opener photo of a salt heap (`fig:p032-3`, checked).

## Counts

| | u10l1 | u10l2 | u10l3 | review | total |
|---|---|---|---|---|---|
| top-level blocks | 11 | 10 | 22 | – | 43 |
| blocks incl. nested | 14 | 10 | 35 | – | 59 |
| figures (image blocks) | 1 | 3 | 1 | – | 5 (+1 unit opener image) |
| book questions | 4 | 13 | 4 | 11 | 32 |
| added questions (`generated`) | 8 | 8 | 9 | – | 25 |
| scene3d placeholders | 1 | 1 | 2 | – | 4 |

Book questions:
- u10l1: the framed-box question «اذكر أمثلة لمركبات هالوجينية» (ref «سؤال في متن الدرس»); «اختبر نفسك»
  س١ → `order`, س٢ and س٣ (report) → `open`.
- u10l2: the five in-text questions after شكل (٢) (2 `fill`, 1 `fill` with two blanks, 2 `open`), the
  framed-box question on acids (`open` with a table), the two questions after شكل (٣) (`open`, `fill`
  with two blanks), all with ref «سؤال في متن الدرس»; «اختبر نفسك» س١ (`open` with the filled table),
  س٢ split into the name of the product (`fill`) and the balanced equation (`open`), both with ref
  «اختبر نفسك — السؤال ٢» (the book does not letter the two parts), س٣ (`open` with the filled
  9-column table), س٤ (`open`).
- u10l3: «اختبر نفسك» س١, س٢, س٣ (أ), س٣ (ب), all `open`.
- review.json «تقويم الوحدة» (PDF 41): س١ split by element (r01a–d), س٢, س٣ split by element (r03a–c),
  س٤ split into «لِمَ؟» (r04a, `open`) and «كبيرة أم صغيرة؟» (r04b, `mcq` with the book's two options,
  `shuffle: false`; both parts keep the ref «تقويم الوحدة — السؤال ٤» because the book does not letter
  them), س٥. Each has `lesson`.
- The questions inside the activities (u10l1 نشاط (١); u10l3 نشاط (١), the activities table and the
  questions under it, the three equations to complete) stay in the lesson blocks and are answered by
  the added «ماذا يُتوقَّع أن تلاحظ؟» notes (one in u10l1, two in u10l3).
- Not made into a quiz item: «انظر الشكل (٢)، ماذا تلاحظ؟» (p35). The photo shows only a face, and the
  signs of thyroid disease cannot be read reliably from it; the questions that follow it are converted.

## Figures

All checked after rendering: `fig:p032-3` (opener, salt heap), `fig:p033-3` (شكل ١، part of the
periodic table with the group numbers and the halogen symbols), `crop:35:0.117,0.153,0.869,0.431`
(شكل ١ of u10l2, village landscape; manual crop, no auto box), `fig:p035-2` (شكل ٢، patient),
`fig:p036-3` (شكل ٣، window air conditioner), `fig:p038-3` (شكل ١ of u10l3, chlorine apparatus with its
Arabic labels and the title panel «تحضير غاز الكلور» that is part of the drawing). The other auto boxes
(heading panels, «نشاط» bars, «اختبر نفسك» bars, footer ornaments) are decorations and were skipped.
The u10l2 village photo has no text reference in the book; it is kept with its caption «شكل (١).».

## Errors in the book and how they were handled

- p33 «والإستالين»: the element is «الإستاتين» (as the book itself writes in جدول (١) on p34). Corrected
  in the text; an added `note` «تصويب» says so and explains that the superscript numbers printed after
  the symbols ($F^{9}$ …) are the atomic numbers.
- p39 the symbol equation $HCl(conc) + MnO_{2} \rightarrow Cl_{2} + MnCl_{2} + H_{2}O$ is printed
  unbalanced, as the step «اكتب معادلة التفاعل ثم زنها» expects. It is kept as printed; the added note
  gives the balanced form $4HCl + MnO_{2} \rightarrow Cl_{2} + MnCl_{2} + 2H_{2}O$ (checked by atom
  count in Python, like every equation in this unit: $2Na + Cl_{2} \rightarrow 2NaCl$,
  $2P + 3Cl_{2} \rightarrow 2PCl_{3}$, $2P + 5Cl_{2} \rightarrow 2PCl_{5}$,
  $H_{2}O + Cl_{2} \rightarrow HCl + HOCl$, $2NaCl \rightarrow 2Na + Cl_{2}$).
- Small spelling normalisations: «بالإشتراك» → «بالاشتراك», «دون ذلك» → «دوِّن ذلك» (u10l2 q12 stem),
  «يكون أملاحاً» kept as printed in the footnote.

## Answers written with an assumption

- p40: the labels «كمية قليلة» / «كمية كبيرة» over the two arrows Cl₂ + P do not say which reactant
  they refer to. They are read as the amount of **phosphorus**, consistent with «اختبر نفسك» س٣ (أ، ب):
  little phosphorus (chlorine in excess) → $PCl_{5}$; much phosphorus (chlorine limited) → $PCl_{3}$.
  The note under the activity states this reading explicitly.
- u10l2 q07 «ما اسم هذه المادة؟» (the stem already names الفريون): answered «الفريون، وهو اسم تجاري
  لمركبات الكلوروفلوروكربون» with $CCl_{2}F_{2}$ as an example.
- u10l2 q09 (جدول ١ of «اختبر نفسك»): the book gives no source for the halogen in each product; the
  model answer uses the usual compounds: dry battery → chlorine (NH₄Cl, ZnCl₂); toothpaste → fluorine
  (NaF); mineral water → chloride and fluoride ions; stain remover → chlorine (chlorinated solvents,
  hypochlorite); lipstick → bromine (eosin dye); photographic film → bromine (AgBr). The lipstick and
  stain-remover entries are the least certain; the explanation says products may contain more than one
  halogen.
- u10l1 q04, u10l2 q12, u10l2 q13 and review r03a–c, r05 are reports / lists: the model answers give
  representative content, not the only acceptable answer.
- The expected observations of the u10l3 activities table (candle burns with a smoky red flame, moist
  litmus turns red then is bleached, the water level rises in the inverted tube, the moist flower is
  bleached, phosphorus keeps burning with white fumes, sodium burns with a yellow flame to a white
  solid) are standard textbook results, written from general chemistry knowledge.
- Colours and states in the filled جدول (١) of u10l1 (F₂ pale yellow gas, Cl₂ yellow-green gas, Br₂
  red-brown liquid, I₂ dark grey solid with violet vapour, At radioactive solid) are general knowledge;
  the book does not print them.

## Additions

Besides the three «ماذا يُتوقَّع أن تلاحظ؟» notes and the «تصويب» note: a `note` «معلومة إثرائية:
الفريون وطبقة الأوزون» in u10l2 (p36, supports q13 and g05) and a `warning` «تنبيه للسلامة» in u10l3
(p40, chlorine and sodium are handled by the teacher in a fume cupboard).

## Not done

Nothing outstanding. Scenes are proposals only (SCENES.md).

## Verification

Independent check by verifier batch T1 (2026-12-08).

**Checked:** every page image PDF 32–41 against `unit.json`, `l1.json`, `l2.json`, `l3.json` and
`review.json`: opener objectives; the l1 opening paragraph (symbols with their printed superscript
numbers, the misprint «الإستالين»), نشاط (١) steps, جدول (١) headings and rows, the footnote and the
framed box; l2 objectives, the five questions after شكل (٢), the box on acids, the two questions after
شكل (٣), «اختبر نفسك» س١–س٤ (with the six materials of جدول (١) and the nine columns of جدول (٢)); l3
objectives, materials and steps of نشاط (١), the word equation (RTL order and the «تسخين» arrow) and the
symbol equation as printed, the six rows of the activities table, the questions under it and the
equations to complete (including the «كمية قليلة / كمية كبيرة» arrows), «اختبر نفسك» س١–س٣; «تقويم
الوحدة» س١–س٥. All six figure references rendered and inspected. Every answer re-checked (32 book, 25
added): electron configurations summed in Python (F 2,7 = 9; Cl 2,8,7 = 17; Br 2,8,18,7 = 35;
I 2,8,18,18,7 = 53; At 2,8,18,32,18,7 = 85); every equation balanced by atom count (4HCl + MnO₂ →
MnCl₂ + Cl₂ + 2H₂O; 2Na + Cl₂ → 2NaCl; 2P + 3Cl₂ → 2PCl₃; 2P + 5Cl₂ → 2PCl₅; H₂O + Cl₂ → HCl + HOCl;
2NaCl → 2Na + Cl₂); numeric answers g06 (l1) 17 + 1 = 18, g06 (l2) 2, g06 (l3) 4. Validation: 0 errors;
only the four expected «scene not written yet» warnings from this unit.

**Corrections:**
- l1.json u10l1-q02 (PDF 34, «اختبر نفسك» س١, `order`): every item printed its atomic number
  («الإستاتين ($At$، ٨٥)» …), so the student only had to sort the visible numbers; the numbers were
  removed from the items (they remain in the explanation).
- l2.json, شكل (٢) (PDF 35): the `alt` said «رجل مسن»; the photo does not show the sex clearly and the
  caption says only «مريض بالغدة الدرقية»; changed to «صورة وجه شخص مسن مريض بالغدة الدرقية.».

**Still uncertain:** as the converter noted, u10l2-q09 (lipstick → bromine via eosin; stain remover →
chlorine) follows the usual textbook answers; other answers are possible.

**للمراجع المشاهد:** no problems found in the four scene proposals or placeholders.

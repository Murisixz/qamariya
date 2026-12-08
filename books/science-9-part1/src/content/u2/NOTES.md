# الوحدة الثانية «الحموض والقواعد» — extraction notes

Book: science-9-part1 (PDF index = printed + 1). Unit PDF 22–48.

## Lessons
| id | title | PDF pages | notes |
|---|---|---|---|
| u2l1 | أهمية وصفات الحموض والقواعد | 23–38 | activities (١)–(٨), «اختبر نفسك» p37–38 |
| u2l2 | تدرج الحموض والقواعد في قوتها | 39–46 | activities (١)–(٣), «اختبر نفسك» p44; the unit summary «خلاصة الوحدة» (PDF 45–47) is placed at the end of this lesson under a level-2 heading, because it sits inside the lesson's page range and before «تقويم الوحدة». |
| review | تقويم الوحدة | 47–48 | `review.json`, 13 questions (Q1, Q8 split into parts) |

No merges or splits. Unit opener (PDF 22): objectives list copied verbatim into `unit.json`, opener photo (refinery) as `crop:22:…`.

## Counts
* u2l1: 67 blocks, 9 figures, 29 book questions (6 in-text questions + 23 from «اختبر نفسك»), 10 added questions, 3 scene placeholders.
* u2l2: 31 blocks, 2 figures, 8 book questions (1 in-text + 7 from «اختبر نفسك»), 9 added questions, 2 scene placeholders.
* review: 13 book questions (`u2-r01a…r09`), all tied to a lesson.
* Unit total: 98 blocks, 11 figures (+ opener image), 50 book questions, 19 added questions.

## Added content (origin: added)
* «ماذا يُتوقَّع أن تلاحظ؟» notes after every activity that asks for observations (u2l1 activities ١–٨, u2l2 activities ١–٣), plus a short answer note after the «اكتب المعادلة… H₂SO₄ ، H₃PO₄» prompt (p34).
* An "expected results" version of جدول (١) (p31) next to the book's empty table (the book's table is kept empty as printed).
* A «think» note explaining how to read the ← arrows of the strength order (p46).

## Errors in the book and how they were handled
* **p33:** `H₂SO₄ → 2H⁺ + SO₄⁻` — the sulfate ion is printed with a single minus. Kept as printed; added a «تصحيح علمي» callout giving `SO₄²⁻`. In answers (u2l1-q25, notes) the correct `SO₄²⁻` is used.
* **p46 (خلاصة الوحدة):** acid strength order HCl > HNO₃ > H₂SO₄ > H₂CO₃ > CH₃COOH. Acetic acid is actually slightly stronger than carbonic acid, and HCl/HNO₃/H₂SO₄ are all strong acids. Kept as printed; added a «تصحيح علمي» callout. Review Q9 (u2-r09) is answered according to the book's order with the scientific caveat in its explanation (open question, so the wrong order is not auto-graded).
* **p32 (نشاط ٦):** the book expects hydrogen from zinc + nitric acid as with HCl; nitric acid usually gives nitrogen oxides instead. Mentioned inside the expected-observation note, not changed.
* **p37 «اختبر نفسك» ١ (جـ):** «الحموض تتلف المواد غير العضوية» — intended answer ✗ (in activity 2 the acids damaged *organic* materials: cloth, paper, meat, sugar). Answered `false` with a correction about organic materials; the explanation notes that acids can also attack some inorganic materials such as metals. Assumption.

## Notation
* The book prints pH as «Pᴴ» (P with a raised H). Written as the standard **pH** everywhere.
* Equations of dissociation are `equation` blocks with `dir: ltr`. The strength orders (p46) use `\underset{\xleftarrow{…}}{…}` to reproduce the arrow printed under the formulas.
* «اختبر نفسك» ٦ (complete the equations) is split into four questions: three `fill` (q23, q24, q26) and one `open` (q25, H₂SO₄ with two products, to avoid fragile string matching of `SO₄²⁻`).
* Review Q8 uses `multi` (acidic and basic pH values) and `mcq` (neutral value). Review Q7 (write the formulas) is a `match` name ↔ formula.

## Uncertain / odd text
* p24, نشاط (١): «… والطماطم (لفة غير مستقيمة)، حبات من العنب …» — the parenthesis is printed like this and its meaning is unclear; kept verbatim.
* p31/p32: «حمض النتريك» and «حمض النيتريك» both occur in the book; kept as printed in each place.

## Figures
All figures checked by rendering. Auto boxes used where they fit (p023-2, p023-3, p026-1, p028-2, p029-1, p033-1, p035-1, p041-1, p043-1); manual crops for شكل (٤) p28 (to include the «كوب شاي» label) and شكل (٧) p30 (both racks with their labels; the caption «شكل (٧)» printed between the racks is inside the crop). The crop of شكل (٩) p35 also contains the printed caption, which sits inside the figure frame.

## Book questions answered with an assumption
* u2l1-q09 (see above). u2-r02 (wooden rod): answered as "acids char/damage wood (organic), glass is unaffected"; the book gives no answer.
* In-text questions (`source.ref` «سؤال في متن الدرس») were converted where they ask something the student can answer; questions inside activity frames stay in the activity blocks and are answered by the expected-observation notes.

## Verification

Verified by T1 against every page (PDF 22–48) at 150 dpi, with zoomed renders of every figure reference.

**Checked:** unit objectives (p22) and both lessons' objectives (p23, p39) verbatim; all body text, activity materials and steps (u2l1 activities ١–٨, u2l2 activities ١–٣), definitions, the two summaries (p36, p45–47) and both tables of «خلاصة الوحدة»; every equation symbol by symbol (dissociation equations p33–35, strength orders p46); all 50 book questions («اختبر نفسك» p37–38 and p44, «تقويم الوحدة» p47–48, in-text questions) are present with the right page and ref; all 69 answers rechecked (50 book + 19 added): T/F values and corrections, mcq/multi keys, fill accept lists against the app's normaliser, match/order keys, equations balanced (atoms and charge: $2K + 2HCl \rightarrow 2KCl + H_2$, $H_2SO_4 \rightarrow 2H^+ + SO_4^{2-}$, $H_3PO_4 \rightarrow 3H^+ + PO_4^{3-}$), numeric u2l2-g04 (4 ÷ 100 = 4 %); all 12 figure references rendered; SCENES.md read.

**Corrections:**
* p26 شكل (٣): the auto box `fig:p026-1` included the top of the caption line → `crop:26:0.192,0.246,0.525,0.419`.
* p28 شكل (٤): the crop's top edge cut through the text line above the figure → `crop:28:0.39,0.417,0.75,0.57`.
* u2l1-g06 (added): a `match` with duplicate right items («حمض» ×2, «قاعدة» ×2). The app grades match by pair index, so a correct pairing using the "other" «حمض» would be marked wrong. Rewritten as a `multi` («أي المواد الآتية يدخل في تركيبها القواعد؟», six materials from the summary, answers منظف الأفران، ماء الجير، صودا الغسيل).
* u2l2-q08: fill accept lists widened (blank 1: حمضي، المادة الحمضية، المحاليل الحمضية; blank 2: أعلى من 7، أكبر/أكثر من سبعة; blank 3: سبعة).
* p36: the book's summary says «الكواشف عبارة عن صبغات نباتية»; methyl orange and phenolphthalein are synthetic dyes. Added a short «تصحيح علمي» callout after the summary (kept the book text), and the same caveat in the explanation of u2l1-q29.
* p40 (added expected-observation note): universal-indicator colours corrected: NaOH (pH ≈ 13) **بنفسجي**, NH₄OH (pH ≈ 11) **أزرق داكن** (was «أزرق مخضر», which is the colour near pH 8–9).

**Still uncertain:**
* u2l1-q09 «الحموض تتلف المواد غير العضوية» is auto-graded `false` (the book's activity ٢ shows acids damaging organic materials). Scientifically, acids also attack some inorganic materials (metals, marble); the explanation says so, but a student who answers ✓ will be marked wrong. Kept as the converter's assumption.

**للمراجع المشاهد:**
* `u2-acid-strength`: with the default `aw = 0.04` and `c = 0.1` the pH readout is −log(0.004) ≈ 2.4, while tour step 4 says the acetic-acid strip shows orange «pH≈3». Either show "≈ 2.4" in the tour or lower the default (real 0.1 M acetic acid: α ≈ 0.013, pH ≈ 2.9; but then 20 × 0.013 rounds to 0 ionised molecules, so N would need to be 40 or more for one ion to show).

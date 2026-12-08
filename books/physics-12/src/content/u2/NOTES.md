# Unit 2 — «التيار المتردد (المتناوب)»: extraction notes

PDF pages 31–62 · unit id `u2` · colour `#B5383A`

The validator (`qbook.py validate … --source --partial`) reports **0 errors** for u2. The only u2 warnings are the five «scene not written yet» warnings, which are expected.

## Lessons

| id | title | PDF pages | notes |
|---|---|---|---|
| (unit.json) | opening page: title, photo, 10 objectives verbatim | 31 | `image` = `crop:31:…` (power-station transformer photo); no `intro`, because the page has only the objectives lead-in |
| u2l1 | التيار المتردد | 32–33 | |
| u2l2 | مولد التيار المتردد (الدينامو) | 34–38 | ends with the frequency/period definitions and مثال (١) on p38 |
| u2l3 | الأميتر الحراري | 38–40 | **starts on p38**, one page before the TOC entry (p39), because the section «القيمة الفعالة للتيار المتردد» (bottom of p38) leads straight into the hot-wire ammeter and belongs with it |
| u2l4 | مكثف متصل بمصدر تيار متردد | 41–45 | **merged:** the TOC entry «تطبيقات قانون أوم في دوائر التيار المتردد» (p41) is only an intro paragraph plus نشاط (٥), which leads directly into the capacitor lesson. It is kept as the first heading of u2l4. |
| u2l5 | المفاعلة السعوية للمكثف | 45–46 | |
| u2l6 | ملف حثي متصل بمصدر تيار متردد | 46–48 | |
| u2l7 | المفاعلة الحثية للملف | 48–49 | |
| u2l8 | مقاومة أومية وملف حثي ومكثف متصلة معاً على التوالي … | 49–53 | |
| u2l9 | دائرة الرنين | 53–54 | |
| u2l10 | الدائرة المهتزة | 54–55 | |
| u2l11 | المفاعلة الحثية للتيار المتردد في عدة ملفات متصلة معاً | 56–59 | also contains the section «المفاعلة السعوية … في عدة مكثفات متصلة معاً» (p57–59) and مثال (٥), which have no TOC entry of their own |
| review.json | تقويم الوحدة | 60–62 | 7 questions, split into 37 items |

## Counts

### Blocks

| | count |
|---|---|
| top-level lesson blocks | 293 |
| all blocks, including those nested in examples and callouts | 333 |

Breakdown of the 333 blocks:

| block type | count |
|---|---|
| paragraph | 143 |
| equation | 105 |
| heading | 31 |
| image | 20 |
| activity | 8 |
| definition | 7 |
| callout | 5 |
| example | 5 |
| scene3d | 5 (`origin: "added"`) |
| list | 4 |

### Figures

There are **21 figures**: شكل (١)–(٢٠) in the lessons, plus the unit opening photo.

### Book questions: 54

| where | count | details |
|---|---|---|
| in lessons | 17 | |
| u2l1 | 1 | |
| u2l2 | 7 | نشاط ١ and ٢ |
| u2l3 | 2 | نشاط ٣ |
| u2l4 | 3 | نشاط ٥ and ٦ |
| u2l7 | 2 | نشاط ٧ |
| u2l9 | 1 | نشاط ٨ |
| u2l11 | 1 | نشاط (٧) on p56 |
| review | 37 | 14 mcq, 7 truefalse, 7 numeric, 6 open, 3 fill |

### Generated questions: 89

u2l2 has 9 and every other lesson has 8. All numeric answers were computed in Python with the book's π = 22/7.

Generated question types:

| type | count |
|---|---|
| numeric | 29 |
| mcq | 25 |
| truefalse | 13 |
| fill | 9 |
| open | 8 |
| match | 4 |
| order | 1 |

All 17 in-lesson book questions are `open` (activity and discussion questions).

## Policy on in-text questions

I converted questions that the book addresses to the student. These are:

* activity questions
* the in-lesson question «ما أوجه التشابه بين التيار المتردد والتيار المستمر؟» (p33)

I did **not** duplicate the rhetorical guiding questions that the book answers in the very next paragraph. They stay as bold paragraphs in the lesson text. Examples:

* «ما المقصود بالقيمة الفعالة…؟»
* «هل هناك فرق بين المفاعلة السعوية وبين المقاومة الأومية؟ بيِّن…» (p45). Generated question u2l5-g08 covers the same comparison.
* «فيم تستخدم دائرة الرنين في الحياة؟» (p54)

## Book errors / oddities noticed

### Numbering

1. **Activity numbering is irregular.**
   * There is no «نشاط (٤)»: the activity on p41 is printed as «نشاط (٥)».
   * «نشاط (٧)» appears twice: on p49 (u2l7) and again on p56 (u2l11).
   * I kept the numbers exactly as printed.
2. **The capacitor derivation (u2l4, p42–43) has no equation (٤).** The labels jump from (٣) to (٥), with two unlabelled steps in between. I kept the book's labels.
3. **Wrong equation reference in u2l5 (p45–46).** The text says «وبالتعويض في العلاقة (٤)», but the substitution is into relation (٣). I corrected it to (٣) as an obvious typo.
4. **Resonance derivation (u2l9, p53).**
   * The book prints the label (٤) beside the line `2πf_o حث = 1/(2πf_o سع)`.
   * The next paragraph says «العلاقة (٤) تستخدم لحساب تردد الرنين», which refers to the final `f_o = 1/(2π√(حث سع))`.
   * I put label (٤) on the final formula and left the substitution line unlabelled.

### Spelling and wording

5. **Spelling errors.**
   * The heading prints «Tunning Circuit». I wrote it as «Tuning Circuit».
   * «مصد تيار متردد» in figure 12 is an image and was left as is.
6. **Note (١) on p52.** It is written «إذا كان φ > صفراً … φ < صفر», mixing words and symbols. I transcribed it as printed, using `$\phi > صفراً$`.

### Review (تقويم الوحدة) questions

7. **Q6 (p62): «تردده (200 هيرتز)».** With 200 Hz:
   * X_L ≈ 1257 Ω and I ≈ 0.155 A
   * V_L ≈ 194.5 V and V_R ≈ 46.4 V

   These are awkward numbers. The problem was almost certainly meant to say 200/π Hz, which gives X_L = 400 Ω, Z = 500 Ω, I = 0.4 A, V_L = 160 V and V_R = 120 V.

   I answered the question **as printed** (u2-r06a 194.5 V, u2-r06b 46.4 V). The explanation of each answer gives the 200/π reading and its results.
8. **Q5(ب): «فرق الجهد بين طرفي الملف».** The coil has resistance (10 Ω), so the voltage across it is I·√(10² + 40²) ≈ **572 V**.
   * This is the value I used: u2-r05b = 572 V, tolerance 2 %.
   * The explanation also gives the value for the inductive part alone, I·X_L ≈ 554.7 V.
   * Q5(أ) is unambiguous: I ≈ 13.87 A.
9. **Q3(م).** The answer 7.85 Ω matches π = 3.14. With the book's usual 22/7 the result is 7.857 Ω, so the nearest choice is still 7.85. The explanation says this.
10. **Q3(ل) and Q3(ن).** The answers are 318.2 Ω and 32.02 Ω, and match the choices «318» and «32» («تقريباً»).
11. **Q1(ب).** «يتميز التيار المتردد عن المستمر في …» expects a list of advantages, so I converted it to an `open` question (u2-r01b) instead of `fill`.
12. **Q7(ب).** I gave the capacitance in μF: C = 1/(2π·60·20) ≈ 132.6 μF with π = 22/7.

## Figures and crops

* **Automatic figure boxes used:** p032-2, p035-1, p039-2, p041-3, p041-4, p042-1, p043-1, p046-3, p049-3, p050-1, p051-1, p053-2, p057-1, p057-2.
* **Manual crops:** the automatic boxes were missing, merged or oversized for these:

  | page | figure | crop |
  |---|---|---|
  | 31 | opening photo | `crop:31:0.221,0.188,0.78,0.468` |
  | 33 | شكل ٢ | `crop:33:0.119,0.067,0.49,0.232` |
  | 34 | شكل ٣ | `crop:34:0.119,0.296,0.482,0.563` |
  | 47 | شكل ١١ | `crop:47:0.113,0.689,0.494,0.878` |
  | 54 | شكل ١٦ | `crop:54:0.113,0.552,0.492,0.724` |
  | 56 | شكل ١٧ | `crop:56:0.119,0.179,0.551,0.314` |
  | 56 | شكل ١٨ | `crop:56:0.117,0.62,0.426,0.734` |

* **Checks:** all 21 references were rendered on a contact sheet and checked visually.
* **Small known blemishes**, which cannot be removed without cutting into the figure:
  * fig. 11 (p47) has a stray «(٩» equation label in its top-right corner.
  * fig. 12 (p049-3) has a fragment «ف،» of the paragraph above in its top-right corner.
* **Figure labels:**
  * Fig. 1 (p32) has four panels (أ–د); the panel names are in the `alt` text.
  * Fig. 14 (p51) has five panels (أ–هـ), described in `alt`.
  * Many figures carry no printed caption text beyond «شكل (n)». Captions are the printed «شكل (n)», and descriptions are in `alt`.
* **Banners and boxes:** non-figure boxes (unit/lesson banners, equation and note boxes) were not used as images.

## Uncertain transcription

* **p51, equations (٤) and (٥)** are printed as `جـ_ل حث = ت_ع × م_حث جا(ωز + π/2) = جـ_ع حث × جتا(ωز)` and `… = −جـ_ع سع × جتا(ωز)`. I transcribed them as printed. They are mathematically consistent.
* **p59, مثال (٥).** The printed intermediate step for the series case jumps straight to «1000000/2400». This is 1/(2·22/7·35·120/11 ×10⁻⁶), simplified. I kept the book's steps exactly, without inserting the missing simplification.
* **Activity 5 (p41).** The book answers its own question «هل سيضيئ المصباح؟ فسر ذلك.» inside the step. I kept that answer in the step text and also converted it to u2l4-q01.
* **OCR gaps (p55 and elsewhere).** The OCR often dropped whole lines next to equations. All text was typed from the page images, and the OCR was used only as an aid. Checks on p55 and p59 confirm the wording.

## Additions (`origin: "added"`)

* Only the five `scene3d` placeholders: u2l2, u2l4, u2l8, u2l9 and u2l10. They are described in SCENES.md.
* No other added blocks.

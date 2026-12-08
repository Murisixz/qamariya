# Unit 6 — extraction notes (الإشعاع والمادة, PDF pages 146–174)

## Files and lessons

The "Blocks" column gives top-level blocks, with the count including nested blocks in
brackets.

| Lesson | Title | PDF pages | Blocks | Figures | Book Qs | Generated Qs |
|---|---|---|---|---|---|---|
| u6l1 | الظاهرة الكهروضوئية | 147–148 | 9 (9) | 1 (fig 1) | 3 | 8 |
| u6l2 | الخلية الكهروضوئية | 148–149 | 5 (5) | 1 (fig 2) | 2 | 7 |
| u6l3 | تجربة مليكان لدراسة الظاهرة الكهروضوئية | 149–154 | 34 (34) | 6 (figs 3–8) | 0 | 10 |
| u6l4 | تفسير أينشتاين (النظرية الكمية) | 154–157 | 14 (27) | 1 (fig 9) + table 1 | 0 | 10 |
| u6l5 | استخدامات الخلية الكهروضوئية | 158–158 | 7 (7) | 2 (figs 10–11) | 0 | 7 |
| u6l6 | الأشعة السينية | 159–165 | 30 (48) | 3 (figs 12–14) | 0 | 10 |
| u6l7 | الليزر | 165–169 | 25 (25) | 2 (figs 15–16) | 0 | 10 |
| u6l8 | جهاز ليزر الياقوت | 169–172 | 23 (23) | 3 (figs 17–19) | 0 | 10 |
| review.json | تقويم الوحدة | 173–174 | — | — | 31 | — |

**Totals**

* 147 top-level blocks (178 including blocks nested in examples).
* 19 book figures plus the unit opening picture.
* 1 table, 3 worked examples (أمثلة ١–٣, full solutions), 1 activity (نشاط ١).
* 6 `scene3d` placeholders.
* 36 book questions: 5 in the lessons and 31 in the review.
* 72 generated questions: 18 mcq, 17 numeric, 11 truefalse, 11 open, 8 fill, 7 match,
  5 order. These figures cover lesson questions only (the 5 book questions in the lessons
  are counted in the open total). The review has 11 open, 9 truefalse, 7 numeric and
  4 mcq.

**Lesson boundaries and merges**

* No merges; every TOC entry is its own lesson.
* u6l5 is a single page, but it has its own TOC entry, so it stays a lesson.
* The section «التفسير التقليدي (الكلاسيكي) للظاهرة الكهروضوئية» (pp. 153–154) has no
  TOC entry. It stays in u6l3, after result (٧), as a level-2 heading.
* Shared pages are split at the heading:
  * p148: l1 ends with «ملخص الاستنتاجات» and l2 starts at «الخلية الكهروضوئية».
  * p149: l2 ends before «تجربة مليكان».
  * p154: l3 ends before «تفسير إينشتاين».
  * p165: l6 ends with the 4 X-ray properties and l7 starts at «الليزر».
  * p169: l7 ends at «… بلورة الياقوت.» and l8 starts at «جهاز ليزر الياقوت».

**unit.json**

* `objectives` lists the 10 printed objectives verbatim.
* `intro` is the paragraph at the top of p147 («سوف يدرس الطالب في هذه الوحدة…»).
* `titleEn` is the printed English title «Matter and Radiation».
* The opening picture on p146 (a cut-away of the ruby laser) has no printed caption. It
  is `image` and also a unit `blocks` image with `alt` only.

**Validation:** `qbook.py validate … --source --partial` gives 0 errors in u6. The only
u6 warnings are the 6 "scene not written yet" placeholders.

## Notation decisions (QMath)

**Electron and wave quantities**

| Book | Written as |
|---|---|
| electron mass «كe» | `ك_{e}` |
| electron speed «عe» | `ع_{e}` |
| electron charge «سـe» (a ﺳ glyph with a subscript e) | `سـ_{e}` |
| speed of light «عض» | `ع_{ض}` |
| maximum KE «طاع» | `طا_{ع}` |
| work function | `w_{o}` |
| threshold frequency | `f_{o}` |
| wavelength | `\lambda` |
| Ångström | `\text{Å}` |

**Potentials and energy levels**

* The potential difference is «جـ».
* The stopping potential is printed «جـه», «جـ٠» and «جـo» in different places. It is
  unified as `جـ_{ه}`. Headings may not contain math, so headings write «(جـه)».
* Energy levels are `طا_{١}`, `طا_{٢}`, `طا_{٣}`.
* The ruby sub-levels are printed with a fatha mark «طاَ» and a tanween mark «طاً». They
  are written with one and two primes: `طا'_{٢}` / `طا''_{٢}` and `طا'_{٣}` /
  `طا''_{٣}`. In fig. 18 the fatha level is the lower one; it gives the 6943 Å line. An
  `origin: "added"` note in u6l8 explains this mapping.

**Einstein's equation and arrows**

* The book typesets Einstein's equation RTL as «طاع = ½ كe عe² = wo − hf» (pp. 153, 155,
  157), and the text on p155 says «(wo − hf)». Physically and in the book's own
  numbers it is hf − w_o, so it is written `hf - w_{o}` everywhere.
* The book's left-pointing transition arrows on p172 are written with `\leftarrow`,
  because QMath does not mirror arrows. In RTL the transition reads طا'٢ ← طا١, as
  printed.

**Typesetting conventions**

* Decimals are written with «,» (٦,٦٢٥). The book uses «ر», «,» and «٫».
* Units inside equations are Arabic words (جول، فولت، هيرتز، م/ث). «إ.ف» means
  إلكترون فولت.
* ∵ / ∴ are written `\because` / `\therefore`.

**Numbers decoded from right-to-left typesetting**

| Page | Printed | Read as |
|---|---|---|
| p159 | «(١ر٠–١٠٠)» | ٠,١–١٠٠ أنجستروم |
| p159 | «(١٠³–١٠⁶)» | ١٠³–١٠⁶ فولت |
| p169 | «٥٠ر٠٪» | ٠,٠٥٪ Cr |
| p169 | «٥ر٠ سنتيمتر» | ٠,٥ سنتيمتر |

## Figures

All 19 figures are included. Every image has an added `alt` description. The book
prints only «شكل (n)», so the captions are «شكل (n)».

**Auto boxes used as-is:**

| Box | Figure |
|---|---|
| p148-1 | fig 1 |
| p149-1 | fig 2 |
| p149-2 | fig 3 |
| p150-1 | fig 4 |
| p151-1 | fig 5 |
| p152-1 | fig 6 |
| p152-2 | fig 7 |
| p153-1 | fig 8 |
| p156-1 | fig 9 |
| p158-1 | fig 10 |
| p158-2 | fig 11 |
| p159-1 | fig 12 |
| p160-1 | fig 13 |
| p161-1 | fig 14 |
| p167-1 | fig 16 |
| p169-1 | fig 17 |
| p170-1 | fig 18 |
| p171-1 | fig 19 |

**Manual crops:**

* Unit picture: `crop:146:0.122,0.193,0.879,0.47`.
* Fig 15: `crop:166:0.122,0.258,0.879,0.608`. The auto box p166-1 cut off the «قبل» /
  «بعد» labels.
* Fig 8: the printed caption «شكل (٨)» is drawn inside the figure frame and cannot be
  cropped away.

**Not used:**

* p147-1/2, p156-2, p162-1/2, p163-1 and p174-1/2 are headings, example banners,
  equation pieces and the review frame.
* p155-1 is table (١). It became a `table` block, not an image.

## Illegible / uncertain

Nothing was illegible. Uncertain readings:

* p171, ruby step ١: the metastable lifetime is printed «٣٠ × ١٠⁻³ ثانية». The real value
  is ≈ 3 × 10⁻³ s, so a decimal mark («٣,٠») may be missing. It is kept as printed.
  Generated question u6l8-g06 only compares orders of magnitude, so it does not depend
  on this value.
* p170: the xenon lamp wavelength is printed «(٥٤٥١) أنجستروم (أخضر – أزرق)». It is
  read as 5451 Å. u6l8-g08 uses this value and says so in its stem.

## Corrections of obvious typos (fixed in the text)

* p147: «الموجيه» → «الموجية»; «تنبا» → «تنبأ».
* p158: «المستشفات» → «المستشفيات».
* p163, example ٢: «في شحنه الإلكترون» → «شحنة».
* p165: «(الميكرويه)» → «(الميكروويف)».
* p168: «انبعاث أربعة فوتونان» → «فوتونات».
* p169, ruby step ٣: «احداهما عاكسه» → «إحداهما عاكسة».
* p170, ruby step ١: a missing closing parenthesis after «شكل (١٩ب)» was added.
* Headings «الإمتصاص / الإنبعاث / الأنبعاث» → «الامتصاص / الانبعاث». In the review,
  «إعط / اعط» → «أعطِ».
* Kept as printed: «فتنفرج ورقتي الكشاف» (p147, activity step ٢; grammatically ورقتا),
  and the mixed spellings اينشتاين / إينشتاين / اينشتين.

## Book content issues kept as printed (not corrected)

* **Dates and names**
  * p147: Maxwell's prediction of EM waves is dated «١٨٨٤م». It was 1864–65.
  * p169: «Inversion Population» is the book's wording; the usual term is "population
    inversion".
* **Work function of potassium:** table 1 (p155) gives 2.0 eV for potassium, but
  example 1 (pp. 156–157) yields 1.75 eV for potassium from its own data. Both are kept.
  Generated questions use the table value only where they cite the table.
* **X-ray worked examples and the ملاحظة**
  * p162, ملاحظة: «تناقص عجلته» (deceleration) is kept. «ويمكن أن يحسب من العلاقة (٧)»
    is also kept, although λ itself comes from relation (٨); (٧) gives f.
  * p163, example ٢: hf = 19.875 × 10⁻¹⁶ J is printed rounded as «١٩,٩ × ١٠⁻¹⁶», while the
    result «١٢,٤٢ × ١٠³ فولت» uses the unrounded value (19.9/1.6 would give 12.44).
  * p164, example ٣: it uses e = ١,٦٠٢ × ١٠⁻¹⁹ C, while the rest of the unit uses
    ١,٦ × ١٠⁻¹⁹.
* **Laser chapter**
  * p165: the lasers are said to cover "from infrared to ultraviolet, including maser
    rays". Masers are microwaves, outside that range. The wording is kept.
  * p172: the second ruby line is printed 6428 Å. The real R₂ line is ≈ 6929 Å.
* **Review questions and constants**
  * Review Q16 is identical to example ٢.
  * Review Q14–Q17 give no constants, and Q15 gives no electron mass. The book's h, c, e
    and the electron mass from Q18 (٩,١ × ١٠⁻³¹ kg) were used and stated in the stems.
  * Review Q18: the electron's momentum gives v = 7 × 10⁶ m/s and KE ≈ 139 eV, so
    λmin ≈ 89 Å. This is a very soft X-ray, but it is inside the book's 0.1–100 Å range.

## Book questions — where they went and assumptions

**In-lesson questions (source.kind "book"):**

* u6l1-q01…q03: the questions in steps ٣، ٤، ٥ of activity ١.
* u6l2-q01, q02: the two «(لماذا؟)» in the description of the photocell (evacuated
  tube; anode at the centre of curvature). The book gives no answer, so the model
  answers are mine.

**Review (pp. 173–174), split into 31 questions:**

| Book question | Questions | Notes |
|---|---|---|
| Q1–Q3 | u6-r01…r03 | mcq; answers ب، ب، جـ |
| Q4 | u6-r04a…r04i | true/false. False: a, b, d, g. True: c, e, f, h, i |
| Q5–Q12 | u6-r05…r12 | open |
| Q13 | u6-r13a/b/c | open |
| Q14 | u6-r14 | mcq |
| Q15 | u6-r15a…d | numeric |
| Q16 | u6-r16 | numeric |
| Q17 | u6-r17 | numeric |
| Q18 | u6-r18 | numeric |

Every review question has a `lesson` link.

**Assumptions:**

* r04a «طاقة أشعة ليزر الياقوت أكبر من طاقة الأشعة السينية» is read as the energy per
  photon (frequency), so it is false.
* r08 and r11 are drawing questions. Their `modelAnswer` is a description block plus the
  book figure (fig. 3, fig. 18).
* r14 (a yes/no question) is an mcq with reasoned choices: hf ≈ ٣,١١ إ.ف < ٣,٥٤ إ.ف,
  so no emission.
* r15:
  * a: answer in eV (KE ≈ 1.68 eV = 2.689 × 10⁻¹⁹ J).
  * b: v ≈ 7.69 × 10⁵ m/s.
  * c: λ₀ ≈ 5050 Å; the stem asks for Å.
  * d: جـ_ه ≈ 1.68 V.
* r16 ≈ 12422 V. r17 ≈ 6.04 × 10¹⁸ Hz. r18 ≈ 89.1 Å; the stem asks for Å.

## Additions (origin: "added")

* 6 `scene3d` placeholders: l1 p148, l3 p152, l4 p156, l6 p160, l7 p167, l8 p171. They
  are described in SCENES.md.
* u6l8: a short callout «ملاحظة حول الرموز» explaining the prime notation for طاَ / طاً.

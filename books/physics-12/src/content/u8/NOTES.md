# Unit 8 — extraction notes (الطاقة الشمسية, PDF pages 187–199)

All page numbers are PDF page indexes. The printed page number is the PDF page minus 2.

## Files and lessons

| Lesson | Title | PDF pages | Blocks | Figures | Book Qs | Generated Qs |
|---|---|---|---|---|---|---|
| u8l1 | الطاقة | 188 | 7 | 1 (diagram of energy sources, unnumbered) | 1 | 7 |
| u8l2 | أعظم مصدر للطاقة | 189–191 | 24 | 2 (figs 1–2) | 0 | 9 |
| u8l3 | أنواع الإشعاعات الشمسية | 191–193 | 26 | 3 (figs 3–5) | 0 | 9 |
| u8l4 | تطبيقات لاستغلال الطاقة الشمسية في الحياة | 194 | 7 | 1 (fig 6) | 5 | 6 |
| u8l5 | توليد الطاقة الحرارية | 195–196 | 16 | 5 images (figs 7, 8, 9 أ/ب, 10) | 0 | 8 |
| u8l6 | توليد الطاقة الكهربائية | 196–198 | 18 | 5 (figs 11–15) | 0 | 9 |
| review.json | تقويم الوحدة | 199 | — | — | 12 | — |

**Totals**

- 98 blocks, none nested; the unit has no worked examples.
- Figures: 15 numbered figures, shown as 16 images because fig 9 has parts (أ) and (ب), plus the unnumbered diagram on p.188 and the unit opening photo.
- Other blocks: 6 equation blocks, 4 definition blocks, 1 activity, no tables, and 6 `scene3d` placeholders.
- Questions:
  - 18 book questions: 6 in lessons and 12 in the review.
  - 48 generated questions.

**Lesson boundaries**

- No merges: every TOC entry is its own lesson. u8l1 and u8l4 are one page each, but they are separate TOC entries with their own content and book questions.
- The lead-in sentence «ومن استخدامات الطاقة الشمسية في الحياة:» at the top of p.195 is the first block of u8l5, because it introduces «توليد الطاقة الحرارية».
- u8l3 also holds «تجميع الطاقة الشمسية والاستفادة منها؟» with «أ- المسطحات المستوية» and «ب- المرايا المجمعة» (p.193), because it comes before the next TOC heading.
- The bulleted items «البيوت الزجاجية» and «الأفران الشمسية» (p.196) stay in u8l5. u8l6 starts at the heading «توليد الطاقة الكهربائية» in the middle of p.196.

**unit.json and validation**

- unit.json holds:
  - the 7 objectives, verbatim;
  - `image` = `crop:187:0.154,0.180,0.851,0.553` (the opening photo);
  - no `intro`, because the opening page has only the photo, the title and the objectives.
- `qbook.py validate … --source --partial` gives 0 errors. The only u8 warnings are the 6 "scene not written yet" placeholders.

## Notation decisions (QMath)

- The helium nucleus on p.189 is an inline nuclide `{}^{4}_{2}He` with Western digits, as printed. «H» and «4H» are inline `$H$`, `$4H$`.
- p.190: `\frac{٢ \times ٤,١٨}{٦٠} = ٠,١٤ \;\text{جول / الثانية . سم}^{٢}` is an RTL display equation. The unit is written exactly as printed.
- p.191: the Sun's output is split as printed:
  - one paragraph: «∴ الطاقة الصادرة من الشمس = مساحة سطح الكرة الوهمية … »;
  - three RTL equation lines: `= ٤ \pi نق^{٢} \times ٠,١٤`, `= ٤ \times \frac{٢٢}{٧} \times (…)^{٢} \times ٠,١٤`, `= ٣,٩٦ \times ١٠^{٢٦}` جول / الثانية.
- p.192, the near-UV range:
  - The book prints, in left-to-right order, «(٠,٤ ميكرو متر > λ > ٠,٣ ميكرو متر)».
  - It is kept with `"dir": "ltr"` so the `>` signs keep their meaning. The renderer mirrors only brackets, and an Arabic expression would otherwise lay out right-to-left and reverse the inequality.
- p.198: the energy-flow box «طاقة ضوئية → (خلية شمسية) → طاقة كهربائية» is a paragraph plus an RTL equation:
  - The equation is `\text{طاقة ضوئية} \;\leftarrow\; \text{طاقة كهربائية}` with `caption` «خلية شمسية».
  - `\leftarrow` is used because arrows are not mirrored in RTL, so the arrow points from the light-energy side (the right) towards the electrical-energy side.
  - The auto box p198-2 (an image of this box) is not used.
- The Ozone formula is `$O_{3}$`. Arabic-Indic digits and the «,» decimal mark are kept as printed.

## Figures

| Figure | Source | Note |
|---|---|---|
| p.188 diagram | `fig:p188-2` | Shown without a caption, because the book prints none; it has a full alt text. |
| fig 1 | `crop:189:0.122,0.265,0.495,0.489` | Manual crop: the auto box p189-1 included the caption. |
| fig 2 | `fig:p190-1` | |
| fig 3 | `fig:p191-1` | |
| fig 4 | `fig:p192-1` | |
| fig 5 | `fig:p192-2` | |
| fig 6 | `fig:p194-1` | |
| fig 7 | `fig:p195-1` | |
| fig 8 | `fig:p195-2` | |
| fig 9 | `gallery` block | (أ) `fig:p196-1` and (ب) `fig:p196-2`, captioned «شكل (٩) البيت الزجاجي (أ)/(ب)». The book prints one caption «شكل (٩) البيت الزجاجي» for the pair. The gallery comes after the «البيوت الزجاجية» paragraph that refers to it, while the book shows it at the top of p.196. |
| fig 10 | `fig:p196-3` | |
| fig 11 | `fig:p197-1` | |
| fig 12 | `fig:p197-2` | |
| fig 13 | `crop:198:0.19,0.19,0.748,0.428` | Manual crop: the auto box p198-1 also caught the caption and a line of text. |
| fig 14 (calculator) | `fig:p198-4` | The auto-box numbers on p.198 run in the opposite order to the figure numbers. |
| fig 15 (watch) | `fig:p198-3` | |

- Auto boxes not used:
  - p188-1 (heading);
  - p189-1 (replaced by a manual crop);
  - p189-2 (not a figure);
  - p198-1 (replaced by a manual crop);
  - p198-2 (energy-flow box, written as text).
- Every image has an `alt` description that quotes its printed labels.

## Illegible / uncertain

Nothing was illegible. One review question is ambiguous:

- **Review Q1 (د)**, «ينقسم الإشعاع الشمسي الذي يصل إلى الأرض إلى ____ و ____», can be read two ways:
  - by how the radiation arrives (direct / diffuse, p.192–193), which is the primary answer;
  - by wavelength (النافذة الضوئية / منطقة الأمواج الراديوية, p.192), which is accepted as well.
- `accept` is per blank, so a mixed pair (e.g. «المباشر» + «الأمواج الراديوية») would also be marked correct. This is a limitation of the format. The explanation gives both readings.

## Corrections of obvious typos (silently fixed)

- p.189: «الهيدرجين» → «الهيدروجين»; «فاذا» → «فإذا».
- p.192: «هل تصل الأشعاعات» → «الإشعاعات»; p.199 Q1 (جـ): «الأشعاعات» → «الإشعاعات».
- p.193: «باحدى» → «بإحدى»; «للأستحمام» → «للاستحمام»; «سطح معدني اسود» → «أسود».
- p.195: «إستخدامات» → «استخدامات».
- p.197: «فإن تيار كهربائي يمر» → «فإن تياراً كهربائياً يمر».
- p.199: «ماهي» → «ما هي»; «مايقرب» → «ما يقرب»; «بمادرست» → «بما درست».
- Spacing and punctuation were normalised. «(٤٠٠٠ م°)» is written «(٤٠٠٠ °م)».

## Book content issues kept as printed

- **p.189–190, fusion numbers:**
  - The book calls 1.008 u «كتلة نواة ذرة الهيدروجين» and 4.003 u the helium nucleus. These are atomic masses, the usual school approximation also used in Unit 7.
  - Δm = 0.029 u ↔ «٢٧,٠٣٥ مليون إلكترون فولت». With 931.5 MeV/u this gives 27.01 MeV; with the unit 7 constants (1.66 × 10⁻²⁷ kg, c = 3 × 10⁸ m/s, 1 eV = 1.6 × 10⁻¹⁹ J) it gives 27.08 MeV. The printed value is within rounding and is kept.
  - The real p-p chain releases about 26.7 MeV, part of it carried away by neutrinos. This is not mentioned in the lesson.
- p.189: «درجة حرارة باطن الشمس … حوالي ١٣ مليون درجة مطلقة». The modern value is about 15 million K. Kept.
- **p.190, «٢ سعر» per cm² per minute:**
  - The book calls this the *average received on the Earth's surface*. Numerically it is the solar constant, i.e. outside the atmosphere, and the p.191 calculation of the Sun's output uses it that way.
  - 2 × 4.18 / 60 = 0.1393, which the book rounds to 0.14. With 0.14 and π = 22/7 the book gets 3.96 × 10²⁶ J/s; the real value is about 3.85 × 10²⁶ W.
  - Kept as printed. Numeric questions use a 2–3 % tolerance, so both 0.139 and 0.14, and both π values, are accepted.
- p.193: the flat collector's glass cover «يسمح بنفاذ الأشعة … ولكن لا يسمح بخروجها» is a simplification of the greenhouse effect. «قد يصل إلى ٤٠٠٠ °م» for concentrating mirrors is on the high side. Both kept.
- p.196: «حيث يوضع الطعام على الحامل في المرايا الصغيرة، أو بصهر المعادن في الأفران الشمسية الكبيرة» has awkward grammar. Kept.

## Book questions — where they went and assumptions

**In-lesson questions** (source.kind "book"):

- u8l1-q01 — «اذكر بعض فوائد مصادر هذه الطاقة للإنسان، وما أثر ذلك على البيئة؟» (p.188). It is open, with a model answer. The question is also kept in the lesson text as printed.
- u8l4-q01 … q05 — the four questions on fig 6 (p.194). The third question («ما دور أشعة الشمس في إحداث الرياح؟ وكيف يمكن استغلال هذه الرياح في توليد الطاقة؟») is split into q03 and q04. All five are open, carry `image: fig:p194-1`, and are also kept in the lesson text.

**Review** (p.199): 4 printed questions become 12 entries, all with `lesson`.

| Book question | Entries | Type | Notes |
|---|---|---|---|
| Q1 أ–د | u8-r01a…d | `fill` | |
| Q2 ١–٥ | u8-r02a…e | `open`, except Q2 (٤) | Q2 (٤), u8-r02d, is `numeric`: 0.14 J/(s·cm²), tolerance 3 %. |
| Q3 ١–٢ | u8-r03a, u8-r03b | `open` | Images fig 9 (أ) and fig 13. Both ask for drawings, so the model answer describes the drawing and points to the book figures. |
| Q4 | u8-r04 | `open` | The essay, with a model essay and keywords. Its `lesson` is set to u8l5 (applications), although the essay spans u8l3–u8l6. |

**Generated questions**

- Numeric answers are computed in Python with the book's values:
  - 1 سعر = 4.18 J;
  - 0.14 J/(s·cm²);
  - 150 × 10⁶ km;
  - c = 3 × 10⁸ m/s.
- Results:
  - light travel time 500 s;
  - 1393 J/s per m², which accepts 1400;
  - a 2 m² panel receives 1.68 × 10⁵ J per minute;
  - a 1 m² collector receives 5.04 × 10⁶ J per hour;
  - the Sun's output is 3.96 × 10²⁶ J/s;
  - the frequency of 0.5 µm light is 6 × 10¹⁴ Hz.
- The frequency question uses v = f λ from earlier units; it is the only generated question that goes beyond the unit's own formulas.
- All answers and explanations are written by the converter, because the book prints no answers.

## Additions (origin "added")

- 6 `scene3d` placeholders (see SCENES.md):

  | Lesson | Page | Scene |
  |---|---|---|
  | u8l2 | p.190 | Earth's energy budget |
  | u8l3 | p.191 | prism spectrum |
  | u8l3 | p.193 | direct / diffuse radiation |
  | u8l3 | p.193 | parabolic concentrator |
  | u8l5 | p.195 | desalination |
  | u8l6 | p.198 | solar cell |

- No added text blocks. The four `definition` blocks (الطاقة غير المتجددة، الطاقة المتجددة، الإشعاع المباشر، الإشعاع المنتشر) carry the book's own wording, so they are not marked "added". The book's «١-»/«٢-» numbering of these pairs is dropped, because a glossary term should not carry a number.

## Found while making the 3D scenes

- **Solar-cell electrode signs (u8l6, fig. 13):** the book marks the top grid of the silicon cell positive and the
  bottom negative. In an N-on-P cell the top (N side) is negative. The scene `u8-solar-cell` shows the correct signs and
  says so in its description. The ordering exercise in u8l6 keeps the book's labels, so a student may notice the
  difference.

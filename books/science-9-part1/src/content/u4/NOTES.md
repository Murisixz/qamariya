# Unit 4 «الإنسان والفضاء الكوني»: extraction notes

Source: `original/science-9-part1.pdf`, PDF pages 70–80 (printed 69–79; PDF = printed + 1). One agent
(batch A) converted the unit. Duty: `review`.

## Lessons written

| id | title | PDF pages | remarks |
|---|---|---|---|
| u4l1 | الكون | 71–73 | one «نشاط» (questions only, no figure), the definitions box (p72), «اختبر نفسك» (p73) |
| u4l2 | ارتياد الفضاء | 74–79 | نشاط (١) with figures ١–٥ (spread over p74–76), نشاط (٢) with شكل (٦), «خلاصة الوحدة» (p77–78), «اختبر نفسك» (p78–79) |

No merge or split. نشاط (١) of u4l2 runs over three pages with figures beside each group of questions;
it is written as four consecutive `activity` blocks («نشاط (١)», then «نشاط (١) — تابع» ×3), each
followed by its figure(s), so every figure stays next to its questions. The framed sentence inside the
activity (p75, «بعد النجاح الذي حققه العلماء…») is a `callout` `note`.

«خلاصة الوحدة» (PDF 77) and the box «أهم فوائد ارتياد الفضاء» (top of PDF 78, same frame style) are one
`callout` `summary` at the end of u4l2's content, before its questions; the blue key terms (التليسكوب،
القمر الصناعي، المختبر الفضائي) are `definition` blocks inside it.

`unit.json`: `titleEn` "Man and Outer Space"; `intro` = the Quranic verse printed under the opener
photo (سورة الرحمن، آية ٣٣); `objectives` = the three opener questions verbatim; `image` = the opener
photo of an astronaut on the Moon, `crop:70:0.339,0.391,0.66,0.619`.

## Counts

| | u4l1 | u4l2 | review | total |
|---|---|---|---|---|
| top-level blocks | 7 | 18 | – | 25 |
| blocks incl. nested | 11 | 27 | – | 38 |
| figures (image blocks) | 0 | 6 | – | 6 (+1 unit opener image) |
| book questions | 10 | 13 | 12 | 35 |
| added questions (`generated`) | 8 | 8 | – | 16 |
| scene3d placeholders | 2 | 2 | – | 4 |

Book questions:
- u4l1 «اختبر نفسك»: س١ (أ، ب) → 2 `mcq` (book order kept, `shuffle: false`); س٢ (أ، ب، جـ) → 3 `fill`;
  س٣ (أ–هـ) → 5 `truefalse`.
- u4l2 «اختبر نفسك»: س١ `open`; س٢ (أ–د) → 4 short `open`; س٣ `open`; س٤ → `match` (3 pairs; the
  fourth item of column (ب), «رؤية الدقائق الصغيرة جداً», is a distractor and is explained in the
  explanation); س٥ (أ–د) → 4 `fill`, س٥ (هـ) essay → `open`; س٦ `open`.
- review.json «تقويم الوحدة» (PDF 80): س١ (أ، ب، جـ) → 3 `truefalse`; س٢ split into «متى بدأ عصر
  الفضاء؟» (r02a) and the report (r02b); س٣, س٤, س٥ `open`; س٦ split into its four terms (r06a–d).
- The activity questions stay in the `activity` steps; three added «ماذا يُتوقَّع أن تلاحظ؟» callouts
  (after the l1 activity, after نشاط (١) and after نشاط (٢) of l2) answer them.

## Figures

The lesson has six figures, all checked after rendering: `fig:p074-2` (شكل ١، telescope),
`fig:p075-1` (شكل ٢، satellite), `fig:p075-2` (شكل ٣، space shuttle), `fig:p075-3` (شكل ٤، rocket),
`fig:p076-1` (شكل ٥، space probe), and a manual crop for شكل (٦) on p76 (the auto box p076-2 took a
sliver of the caption). u4l1 has no figure. Rejected auto boxes: heading panels (p071-1, p073-1,
p074-1, p078-1), a text line (p072-1) and the footer ornaments.

## Errors in the book and how they were handled

All printed text is kept; one added callout «تصحيح علمي» after the definitions box (p72) states:
- **«ووحدة بنائه هي المجموعة الشمسية»** (definition of الكون): the building unit of the universe is the
  galaxy, not the solar system. Questions u4l1-q02 (س١ ب) and q04 (س٢ ب) are answered «المجرات / المجرة»,
  and their explanations say that the box in the book prints «المجموعة الشمسية».
- **«فبعض المجموعات النجمية تتكون من نجم واحد فقط»** (definition of المجرة): a galaxy never consists of
  one star; dwarf galaxies have millions, the Milky Way about 100–400 thousand million.
- **«يقدر عددها بعشرة آلاف مليون مجرة»**: outdated; current estimates are hundreds of thousands of
  millions for the observable universe.
- **«أقرب مجرة إلينا هي … الأندروميدا»**: Andromeda is the nearest large spiral galaxy (≈ 2.5 million
  light-years); dwarf satellite galaxies (Magellanic Clouds) are nearer. u4l1-q10 (س٣ هـ) follows the
  book (Milky Way is our own galaxy, so the statement is false).
- p77 «المكوك الفضائي أحدث أنواع المركبات الفضائية المطورة» is outdated (the US shuttle programme ended
  in 2011): an added `note` «معلومة حديثة» says so, and adds that the spacesuit also supplies oxygen,
  pressure and temperature control (the book mentions only radiation).

Typos corrected: «الأندرويدا» → «الأندروميدا» (p72), «إتجهت» → «اتجهت» (p75), «الاشعاعات» → «الإشعاعات»,
«لاتحمل/لاتصل» → «لا تحمل/لا تصل» (p77). Kept as printed: «سديم المرأة المتسلسلة» (the usual name is
«المرأة المسلسلة»; the added notes use the usual name).

An added `fact` callout after the definitions box gives the size of the light units (speed of light
≈ 300 000 km/s, light-minute = 18 000 000 km, light-year ≈ 9.46 × 10¹² km; Python: 9 460 730 472 581 km);
it supports two numeric practice questions (g04, g05).

## Answers written with an assumption

- u4l2-q10 (س٥ جـ «المجس الفضائي قمر صناعي يدور حول كوكب غير ……»): the intended word is read as
  «الأرض» (a probe orbits a planet other than Earth); «مأهول» is accepted too, because the sentence also
  reads naturally that way. Explained in the question.
- u4l2-q05 (س٢ د «تدور حول الأرض وتحمل بشراً»): answered «مركبة (سفينة) فضائية مأهولة»; (ب) of the
  same question is the space station.
- u4-r02a «متى بدأ عصر الفضاء؟»: the book does not give the date; the answer (4 October 1957, Sputnik 1)
  is general knowledge and the explanation says so.
- u4-r01b «تزداد قوة جذب الأرض على الأجسام كلما زادت كتلتها» is taken as true (weight ∝ mass).

## Quranic text

The two verses (سورة الرحمن ٣٣ in the unit intro; سورة الدخان ٣٨–٣٩ inside the definition of الكون) are
written in standard vocalised imlāʾī spelling; the book prints them in Uthmani script.

## Not done

Nothing outstanding. Scenes are proposals only (SCENES.md).

## Verification

Independent check by verifier batch T1 (2026-12-08).

**Checked:** every page image PDF 70–80 against `unit.json`, `l1.json`, `l2.json`, `review.json`: the
opener (title, the verse of سورة الرحمن ٣٣ letter by letter, the three objectives), both lessons'
objectives, the l1 activity (12 prompts) and definitions box (including the verse of الدخان ٣٨–٣٩), the
four parts of نشاط (١) and نشاط (٢) of l2 with their figures, the framed sentence (p75), «خلاصة الوحدة»
and «أهم فوائد ارتياد الفضاء», both «اختبر نفسك» (p73: س١–س٣؛ p78–79: س١–س٦ including the matching
column (ب) with its distractor), and «تقويم الوحدة» (p80, all six questions). All seven figure references
rendered and inspected (complete, labels kept, no caption or text). Every answer re-checked (35 book,
16 added); numeric answers recomputed in Python: g04 300000 × 60 = 18 000 000 كم; g05 300000 × 500 s =
1.5 × 10⁸ كم = 150 مليون كم; the light-year in the fact callout (c·365.25·86400 ≈ 9.46 × 10¹² كم). The
«تصحيح علمي» and «معلومة حديثة» callouts were checked against current figures (Andromeda ≈ 2.5 million
ly; Magellanic Clouds ≈ 160 000 / 200 000 ly; Milky Way 100–400 × 10⁹ stars; shuttle retired 2011):
correct. Validation: 0 errors; only the four expected «scene not written yet» warnings from this unit.

**Corrections:**
- l1.json u4l1-q09 (PDF 73), explanation: it said the number of galaxies is estimated at «عشرات الآلاف
  من الملايين بل أكثر», which matches neither the book (عشرة آلاف مليون) nor the lesson's own
  «تصحيح علمي» (hundreds of thousands of millions); rewritten to give both figures consistently.

**Still uncertain:** u4l2-q11 (س٥ د) accepts «الصوت» or «الصورة» in either blank (the format cannot
express "both, in any order"), so «الصوت … الصوت» would also be accepted; left as is.

**للمراجع المشاهد:** `u4-cosmic-scale`: the readout «قطر مدار نبتون ≈ ٩ ساعات ضوئية» is a little high
(Neptune's orbit diameter ≈ 60 AU ≈ 8.3 light-hours); «≈ ٨ ساعات ضوئية» would be closer. Nothing else.

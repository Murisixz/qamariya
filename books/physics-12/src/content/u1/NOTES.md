# Unit 1 — extraction notes (كمية التحرك والمقذوفات, PDF pages 11–30)

## Files and lessons

| Lesson | Title | PDF pages | Top-level blocks (all incl. nested) | Figures | Book Qs | Generated Qs |
|---|---|---|---|---|---|---|
| u1l1 | كمية التحرك | 12–12 | 6 (6) | 0 | 0 | 9 |
| u1l2 | التصادم في بُعدين | 12–16 | 27 (62) | 3 (figs 1–3) | 1 | 9 |
| u1l3 | الصواريخ ذاتية الدفع | 16–19 | 22 (30) | 3 (figs 4–6) | 3 | 9 |
| u1l4 | سرعة الإفلات من الجاذبية | 19–20 | 14 (16) | 0 (+ table 1) | 0 | 9 |
| u1l5 | حركة الأقمار الصناعية حول الأرض | 21–23 | 27 (29) | 3 (figs 7–9) | 2 | 9 |
| u1l6 | كمية التحرك الزاوي | 24–25 | 15 (15) | 1 (fig 10) | 2 | 8 |
| u1l7 | حركة المقذوفات | 25–28 | 26 (53) | 2 (figs 11–12) | 0 | 10 |
| review.json | تقويم الوحدة | 29–30 | — | — | 26 | — |

Totals: 137 top-level blocks (211 including blocks nested in examples / callouts), 12 book
figures + the unit opening photo, 1 table, 6 worked examples (أمثلة ١–٦, full solutions),
3 activities (أنشطة ١–٣), 6 `scene3d` placeholders, 34 book questions (8 in lessons + 26 in
the review), 63 generated questions.

* No merges. «كمية التحرك» (p.12) is only two paragraphs and a law (a recap of grade 10),
  but it is its own TOC entry, so it is kept as a short lesson u1l1 with 9 generated
  questions; it could be merged into u1l2 later without changing ids elsewhere.
* `unit.json`: objectives are the 9 printed objectives verbatim (the lead-in sentence
  «يتوقع من الطالب بعد الانتهاء من دراسة هذه الوحدة أن يكون قادراً على أن:» is not
  repeated). There is no introductory text on p.11, so `intro` is omitted; the opening
  photo is `image` and also a unit `blocks` image with its printed caption.
* Validation: `qbook.py validate … --source --partial` → 0 errors in u1; the only u1
  warnings are the 6 "scene not written yet" placeholders.

## Notation decisions (QMath)

* Velocity after collision is printed as «عَ» (ع with a prime-like mark) → `ع'`.
* Initial projectile velocity is printed «ع.» (subscript Arabic zero) → `ع_{٠}`; its
  components «ع.س», «ع.ص» → `ع_{٠س}`, `ع_{٠ص}`. Resultant velocity «عح» → `ع_{ح}`.
* Gravitational acceleration is printed with the glyph «ء» → `ء`. Angle «هـ» → `هـ`.
* Rocket force «قمحرك» → `ق_{محرك}`; «كت للصاروخ / للغازات» kept as words after كت.
* Orbit radius «نقم» → `نق_{م}`, Earth mass `ك_{أرض}`, satellite mass `ك_{قمر}`,
  forces `ق_{ج}` (attraction) and `ق_{ط}` (centrifugal), as in the book.
* The book mixes «,» and «٫» as decimal mark; all decimals are written with «,» (e.g. ٩,٨).
* ∵ / ∴ are written `\because` / `\therefore`. The book's «⟸» is written `\Rightarrow`.
* The angular-momentum formula is printed with Latin `I ω`; kept as `I \omega`.

## Figures

All 12 figures are included. Auto boxes used as-is: p012-2 (fig 1), p013-1 (fig 2),
p017-1 (fig 4), p017-3 (fig 5), p018-1 (fig 6), p022-2 (fig 9), p025-1 (fig 10).
Manual crops (auto box wrong):

* unit photo `crop:11:0.118,0.193,0.882,0.463` — auto box p011-1 covered the whole title banner.
* fig 3 `crop:15:0.12,0.288,0.52,0.562` — auto box cut the «شمال» label.
* fig 7 `crop:21:0.118,0.585,0.56,0.718` — auto box cut the person's head.
* fig 8 `crop:22:0.118,0.275,0.335,0.445` — auto box cut the «قط» label.
* fig 11 `crop:25:0.118,0.7062,0.586,0.901` — auto box included the heading «Projectiles Equations».
  The very top of the «ص» axis label touches the crop edge (the heading sits directly
  beside it; no rectangle can include one without the other). The printed caption
  «شكل (١١)» is drawn inside the figure frame and could not be excluded.
* fig 12 `crop:27:0.1,0.705,0.512,0.889` — auto box cut the left labels and the «ص» axis label.

Auto boxes not used (not figures): p012-1, p014-1, p015-1, p017-2, p018-2, p019-1,
p020-1, p021-1, p023-1, p023-2, p024-1, p025-2, p027-1, p027-2 (headings, example
banners, activity banners, pieces of equations).

Figure captions: the book prints only «شكل (n)» for figs 1–9, 11, 12; only fig 10 has a
descriptive caption. Every image has an added `alt` description.

## Illegible / uncertain

Nothing was illegible. Small uncertainties:

* p.18–19 example (٣): the given-data line lists «ك٢ للصاروخ = ١٠⁴ كجم» which is not
  in the problem statement (and not needed); kept as printed in `given`.
* p.20 example (٤): the problem gives only g; the solution supplies Earth's radius
  ٦,٤ × ١٠⁶ m. Kept as printed.

## Corrections of obvious typos (silently fixed in the text)

* p.12 «وكتلتة» → «وكتلته».
* p.16 example (٢): «٤٠٠٠ ع' حا ٥٣,١» → «جا».
* p.24 activity (٣): «حول محورها» (الإطار) → «حول محوره».
* p.26 vertical-motion equation (٣) is printed «ف_ص = (ع_{٠ص} جاهـ) ز + ½ ء ز²»; since
  ع_{٠ص} already equals ع_٠ جا هـ this is a typo and is written «(ع_{٠} جا هـ) ز».
* Missing spaces restored (e.g. «أوالسرعة أوكليهما» → «أو السرعة أو كليهما»).

## Book content issues kept as printed (not corrected)

* p.16: the first US satellite (Jan 1958) was Explorer 1 («المستكشف»); the book prints
  the English name «(Discovery)». Kept as printed.
* p.17: «فإن جزيئات الغاز … تبذل قوة دفع الى الأمام» — physically the engine pushes the
  gas backwards and the gas pushes the rocket forwards; wording kept.
* p.19 example (٣): the problem states the gas speed as «٥٠ × ١٠³ م/ث»; the solution uses
  «−٥ × ١٠⁴ م/ث» (same magnitude). The value (50 km/s) is far above real exhaust speeds
  (~3–4.5 km/s) but is the book's number.
* p.23: the satellite derivation balances gravity against a «قوة الطرد المركزية»
  (centrifugal force), i.e. it is written in the rotating frame; kept.
* p.26 states ء = ٩,٨ م/ث² (positive) and p.27 adds the sign rule (negative when thrown
  upward); example (٦) uses ء = −١٠ م/ث². Both kept.
* p.28 example (٦): range = ٧,٢√٣ = ١٢,٤٧ m, printed rounded as «١٢,٥ متراً».
* The review's Q1 (ك) writes ω = L / I as a fraction of words; rendered with `\text{}`.

## Book questions — where they went and assumptions

In-lesson questions converted (source.kind "book"):
u1l2-q01 (describe the collisions of fig 1, p.12), u1l3-q01…q03 (activity ١ questions,
p.17), u1l5-q01 («على ماذا تعتمد السرعة المدارية؟», p.23), u1l5-q02 (activity ٢, p.21),
u1l6-q01, q02 (activity ٣, p.24). The guiding question «ما التصادم في بعدين؟» is answered
by the text itself and was not made a separate question.

Review (p.29–30), split into 26 questions: Q1 أ…ل → u1-r01a…u1-r01l (true/false, with
corrections for the false ones: أ، د، هـ، و، ح false); Q2 → u1-r02; Q3 → u1-r03;
Q4 → u1-r04a/b; Q5 → u1-r05a/b/c; Q6 → u1-r06; Q7 → u1-r07a…d; Q8 → u1-r08a/b.
Every review question has a `lesson` link.

Assumptions:

* Q4: "perpendicular to the second molecule" → the second molecule moves at 60° on the
  other side of the original line; equal masses. Answers ١٢٩,٩ م/ث and ٧٥ م/ث.
* Q5: 5 t and 4 t converted to kg, 36 and 72 km/h to 10 and 20 m/s. Answers ١٠,٤٨ م/ث,
  ٥٨,٠° north of east, KE lost ≈ ٥,٥٦ × ١٠⁵ J.
* Q6 gives no Earth data: used the constants of example (٥) (ج = ٦,٦٧ × ١٠⁻¹¹,
  ك_أرض = ٦ × ١٠²⁴ kg, نق = ٦٤٠٠ km) → altitude ≈ ١٨٦١٢ km (said in the explanation).
* Q7 (جـ, د): t = 35 s is before landing (T = 40 s); answers ٢٥٠ م/ث and ٨٧٥ م.
* Q8 gives no g. The angle (30°) is independent of g. For the speed, g = ٩,٨ (the value
  stated in the lesson) gives exactly ٥٦ م/ث; g = ١٠ gives ٤٠√٢ ≈ ٥٦,٦ م/ث. Value 56 with
  tolerance 1.5 % so both are accepted; explained in the question.
* All book answers and explanations are written by the converter (the book prints no answers).

## Additions (origin "added")

* u1l6: one equation `I ω = (ك نق²) × ع/نق = ك ع × نق` summarising the sentence of the
  book (marked added, with a caption saying so).
* 6 `scene3d` placeholders (see SCENES.md): u1l2 p.13, u1l3 p.18, u1l4 p.20, u1l5 p.22,
  u1l6 p.25, u1l7 p.27.
* Short titles on the two law callouts in u1l1/u1l2 («مبدأ حفظ كمية التحرك الخطي»,
  «قانون حفظ كمية التحرك») and on the u1l6 law callout; the law text itself is verbatim.
* Example `given` lists are taken from the book's «المعطيات» lines; example `answer`
  lines are short summaries of the book's final results (example (١) adds the decimal ≈ ٠,٨٧).
* Definitions: the book's definitional sentences were put in `definition` blocks without
  changing wording (التصادم المرن / غير المرن, القمر الصناعي, كمية التحرك الزاوي, حركة المقذوفات).

# Unit 2 «مبدأ العدّ ومبرهنة ذات الحدين»: 3D scene proposals

There are five scenes. Each one already has a `scene3d` placeholder block (`origin: "added"`) in the
lesson JSON, at the page given below.

The expression language (SPEC §8.1) has no factorial or combination function. Where a scene needs
`n!` or `C(n, r)`, build them in `vars`:

- a factorial table: `f0 = 1`, `f1 = 1`, `f2 = 2`, … `f12 = 479001600`;
- or the multiplicative recurrence `c0 = 1`, `c1 = c0*(n-0)/1`, `c2 = c1*(n-1)/2`, … `c12`.
  This gives `C(n, k)` for every `k ≤ n`. A `ck` with `k > n` comes out 0 automatically,
  because the factor `(n-k+1)` reaches 0.

Then select one entry with nested `?:` (for example
`r==0 ? c0 : r==1 ? c1 : …`). All the values are small (n ≤ 12).

Parameter names: SPEC §8.1 says that a param read inside `repeat`, `particles`, `curve` or `plot` must
not be called `i`, `n`, `u` or `x`, because the local variable of the same name hides it there
(inside `repeat`, `n` is the repeat count). Scenes 2 and 5 draw their pawns and bars with `repeat`,
so their size parameter is called `np` (scene 2) and `nn` (scene 5). In the recurrence above, use
that name in place of `n`.

Notation in the texts follows the book:

- factorial «ن!» (the book prints ن under an angle);
- permutations ${}^{ن}ل_{ر}$ and combinations ${}^{ن}ق_{ر}$;
- the general term $ح_{ر + ١}$.

Colours used throughout the unit:

| Use | Colour |
|---|---|
| first choice / term أ | `#2E86DE` (blue) |
| second choice / term ب | `#E67E22` (orange) |
| third step | `#27AE60` (green) |
| highlight / answer | `#B5383A` (the unit colour) |
| neutral | `#BDC3C7` (grey) |

---

## 1. `scenes/u2-counting-tree.json`: the counting tree (المخطط الشجري ومبدأ العد)

- **Lesson / page:** u2l1, p47. The placeholder sits after the jacket-and-trousers paragraph,
  under figure (٢ – ١).
- **What it shows:** a 3D tree diagram that grows from left to right. The tree is drawn flat in
  the x–y plane and the camera is tilted a little so that depth separates the levels.
  - The root is a grey sphere labelled «البداية» at x = 0.
  - **Level 1:** `a` blue spheres at x = 3, spread evenly in y and labelled أ، ب، ج… Each one is
    joined to the root by a `rod`.
  - **Level 2:** under each level-1 node, `b` orange spheres at x = 6, labelled ١، ٢، ٣… and
    joined by rods.
  - **Level 3:** a third level of green spheres at x = 9, shown only when the toggle `three` is on.
  - **Leaves:** each leaf has a small `text` label with its ordered pair or triple, for example
    «(أ ، ٢)».
  - **Animation:** the branches appear one after another, revealed by `visible: "t > k*0.3"` inside
    `repeat`. A counter of leaves rises as they appear.
- **Construction:** nested `repeat`.
  - Level 1: `count: "a"`, var `i`, y position `"(i-(a-1)/2)*(b*c3)*0.6"`.
  - Level 2: `count: "b"`, var `j`, y offset within its parent.
  - Level 3: `count: "c3"`, var `k`, where `c3 = three ? c : 1`.
- **Params:**
  - `a` «عدد طرق الخطوة الأولى (ن₁)», 1–5, step 1, value 2.
  - `b` «عدد طرق الخطوة الثانية (ن₂)», 1–5, step 1, value 3.
  - `c` «عدد طرق الخطوة الثالثة (ن₃)», 1–4, step 1, value 2.
  - toggle `three` «خطوة ثالثة», value 0.
- **Vars:**
  - `c3 = three ? c : 1`
  - `total = a*b*c3`
- **Readouts:**
  - «عدد النواتج (أوراق الشجرة)» = `total`
  - «ن₁ × ن₂ (× ن₃)» = `total`
  - «ن₁ + ن₂ (خطأ شائع)» = `a+b`, shown to contrast addition with multiplication.
- **Guided tour (Arabic):**
  1. «كل فرع من البداية يمثل طريقة لإجراء الخطوة الأولى، ومن نهاية كل فرع تخرج فروع الخطوة الثانية.»
  2. «مثال الكتاب: جاكتان أ ، ب وثلاثة بنطلونات ١ ، ٢ ، ٣ — عدد الأوراق $٢ \times ٣ = ٦$ وهي الأزواج
     المرتبة (أ ، ١) … (ب ، ٣) [شكل (٢ – ١)].»
     Params for this step: `a = 2`, `b = 3`, `three = 0`. Highlight the leaves.
  3. «تدريب (٢ – ١): أربعة أرقام للآحاد ثم ثلاثة أرقام متبقية للعشرات: $٤ \times ٣ = ١٢$ عدداً.»
     Params: `a = 4`, `b = 3`.
  4. «أضف خطوة ثالثة: كل ورقة تتفرع من جديد، فيُضرب العدد مرة أخرى — هذا هو المبدأ الأساسي للعد
     $ن_{١} \times ن_{٢} \times ن_{٣}$ .» Params: `three = 1`, `c = 2`.
  5. «لاحظ أن عدد الأوراق حاصل ضرب لا مجموع: قارن القراءتين.»

---

## 2. `scenes/u2-circular-permutations.json`: arrangements in a row and around a round table

- **Lesson / page:** u2l2, p55. The placeholder sits after مثال (٢ – ٩) and the added note on
  circular permutations.
- **What it shows:** `np` coloured people, drawn as capped cylinders («pawns») with number labels
  ١…ن.
  - **Row mode:** the pawns stand on `np` seats (small boxes) in a straight line.
  - **Circle mode:** the same pawns sit on `np` seats evenly spaced on a round table
    (a `disc` of radius 2).
  - **Arrangement index:** a slider `k` picks the k-th arrangement. Pawn colours stay fixed; the
    seat each pawn occupies changes with `k`. For np ≤ 5, list the arrangements in lexicographic
    order through vars: each pawn's seat index is a `?:` expression of `k`.
  - **Rotation:** in circle mode a slider `rot` turns the whole table by multiples of
    `360°/np`. Rotating keeps every neighbour relation, so all `np` rotations count as one
    arrangement. A ghost copy, at opacity 0.3, shows the arrangement before the rotation.
  - **Annotation:** a `text` reads «هذا الترتيب الدائري نفسه» whenever two arrangements differ
    only by a rotation.
- **Params:**
  - `np` «عدد الأشخاص», 3–6, step 1, value 4.
  - choice `mode`, with options «صف مستقيم» = 0 and «طاولة مستديرة» = 1.
  - `rot` «تدوير الطاولة (بعدد المقاعد)», range 0 to np−1, step 1, value 0.
  - `k` «رقم الترتيب», 1–24, step 1. Clamp it with `kk = min(k, fn)`; for `np` = 5 or 6 only the first 24 arrangements (lexicographic order) are reachable, which is enough to show the idea.
- **Vars:**
  - `fn = np==3 ? 6 : np==4 ? 24 : np==5 ? 120 : 720`
  - `fn1 = fn/np`
- **Readouts:**
  - «عدد الترتيبات في صف ن!» = `fn`
  - «عدد الترتيبات حول الطاولة (ن − ١)!» = `fn1`
  - «كل ترتيب دائري يقابل ن ترتيباً في صف» = `np`
- **Guided tour (Arabic):**
  1. «في الصف لكل مقعد موقع مميز (أول، ثانٍ، …) فعدد الترتيبات ن! — لأربعة أشخاص ٢٤ ترتيباً.»
     Params: `mode = 0`, `np = 4`.
  2. «انقل الأشخاص إلى طاولة مستديرة وأدرها مقعداً واحداً: بقي كل شخص بجوار جاريه نفسيهما، فالترتيب
     لم يتغير.» Params: `mode = 1`, `rot = 1`.
  3. «كل ترتيب دائري يتكرر ن مرة بين ترتيبات الصف، لذلك نقسم: $\frac{ن!}{ن} = (ن - ١)!$ .»
  4. «مثال (٢ – ٩): سبعة أشخاص — في صف $٧! = ٥٠٤٠$ ، وحول طاولة $٦! = ٧٢٠$ .»
     Seven pawns are too many to step through arrangement by arrangement, so this step keeps
     `np = 6` on screen and shows a `text` object with the book's numbers «٧! = ٥٠٤٠» and
     «٦! = ٧٢٠» (visible only in this step, e.g. through a hidden param `ex9` set to 1).
  5. «جرّب ٦ أشخاص: كم ترتيباً حول الطاولة؟ (١٢٠)» Params: `np = 6`.

---

## 3. `scenes/u2-pascal-karkhi.json`: the Karkhi (Pascal) triangle of combinations

- **Lesson / page:** u2l3, p61. The placeholder sits after «علاقة الكرخي», before «خواص التوافيق».
- **What it shows:** the triangle of ${}^{ن}ق_{ر}$ built as a 3D bar chart.
  - Row `ن` (0…`N`) lies along z.
  - Position `ر` lies along x, centred so that each row is symmetric.
  - **Bars:** each entry is a `box` whose height is proportional to `log2(1 + C(n, r))`, so the
    big middle values stay visible. A `text` label above each box shows the exact value.
  - **Karkhi relation:** for the selected cell (`sn`, `sr`), the two cells above it,
    `C(sn−1, sr−1)` and `C(sn−1, sr)`, glow blue and orange. Two `arrow`s run from them into the
    selected cell, which glows in the unit colour.
  - **Symmetry:** toggle `sym` draws a vertical translucent `plane` through the middle of the
    triangle and highlights the mirror cell `C(sn, sn−sr)`.
  - **Animation:** with `build` on, the rows appear one by one (`visible: "t > n*0.6"`).
- **Construction:** nested `repeat`, rows by `i` and cells by `j` (with `j ≤ i`, through `visible`).
  Each value comes from the recurrence vars `cI_J`, or from the factorial table:
  `f(i)/(f(j)*f(i-j))`, where `f(k)` is a nested `?:` over `f0…f12`.
- **Params:**
  - `N` «عدد الصفوف», 2–12, step 1, value 6.
  - `sn` «ن (الخلية المختارة)», 1–12, step 1, value 5.
  - `sr` «ر (الخلية المختارة)», 0–12, step 1, value 2. Clamp it to `sn`.
  - toggle `sym` «إظهار التماثل», value 0.
  - toggle `build` «بناء المثلث صفاً صفاً», value 1.
- **Readouts:**
  - «${}^{ن}ق_{ر}$» = C(sn, sr)
  - «${}^{ن-١}ق_{ر}$» = C(sn−1, sr)
  - «${}^{ن-١}ق_{ر-١}$» = C(sn−1, sr−1)
  - «المجموع» = their sum, always equal to the first readout
  - «${}^{ن}ق_{ن-ر}$» = C(sn, sn−sr)
- **Guided tour (Arabic):**
  1. «كل صف يبدأ وينتهي بالعدد ١ لأن ${}^{ن}ق_{٠} = {}^{ن}ق_{ن} = ١$ .»
  2. «علاقة الكرخي: كل عدد يساوي مجموع العددين فوقه، ${}^{ن}ق_{ر} + {}^{ن}ق_{ر - ١} = {}^{ن + ١}ق_{ر}$ .»
     Params: `sn = 5`, `sr = 2`, which gives 4 + 6 = 10.
  3. «فعّل التماثل: ${}^{ن}ق_{ر} = {}^{ن}ق_{ن - ر}$ ، فمثلاً ${}^{٧}ق_{٢} = {}^{٧}ق_{٥} = ٢١$ .»
     Params: `sym = 1`, `sn = 7`, `sr = 2`.
  4. «مثال (٢ – ١٤): لجنة من ثلاثة مدراء على الأقل من خمسة: ${}^{٥}ق_{٣} + {}^{٥}ق_{٤} + {}^{٥}ق_{٥} = ١٠ + ٥ + ١ = ١٦$ .»
     Params: `N = 5`. Highlight the last three cells of row 5.
  5. «صفوف المثلث هي معاملات مفكوك $(أ + ب)^{ن}$ في الدرس التالي: الصف الرابع ١ ، ٤ ، ٦ ، ٤ ، ١ .»
     Params: `N = 4`.

---

## 4. `scenes/u2-binomial-cube.json`: the binomial cube $(أ + ب)^{٣}$

- **Lesson / page:** u2l4, p67. The placeholder sits after the expansions of $(أ + ب)^{٢}$ …
  $(أ + ب)^{٤}$.
- **What it shows:** a cube of edge `a + b`, split by three planes into eight boxes.
  - one cube `a³` (blue);
  - one cube `b³` (orange);
  - three boxes `a²b`, each `a × a × b` (light blue);
  - three boxes `ab²`, each `a × b × b` (light orange).
  - **Explode:** a slider `ex` (0–1) pulls the eight pieces apart along their outward diagonal so
    that each piece is visible. Each piece has a `text` label with its volume, for example
    «أ²ب».
  - **2D mode:** toggle `sq` hides the third dimension and shows the square $(أ + ب)^{٢}$ made of
    `a²`, two `ab` and `b²` (flat boxes of height 0.05).
- **Params:**
  - `a` «أ», 0.5–3, step 0.1, value 2.
  - `b` «ب», 0.5–3, step 0.1, value 1.
  - `ex` «تفكيك المكعب», 0–1, step 0.05, value 0.
  - toggle `sq` «المربع (أ + ب)²», value 0.
- **Readouts:**
  - «(أ + ب)³» = `(a+b)^3`
  - «أ³» = `a^3`
  - «٣أ²ب» = `3*a^2*b`
  - «٣أب²» = `3*a*b^2`
  - «ب³» = `b^3`
  - «المجموع» = the sum of the four, always equal to the first readout
- **Guided tour (Arabic):**
  1. «مكعب طول حرفه $أ + ب$ حجمه $(أ + ب)^{٣}$ .»
  2. «فكّك المكعب: قطعة $أ^{٣}$ وقطعة $ب^{٣}$ وثلاث قطع حجم كل منها $أ^{٢}ب$ وثلاث حجم كل منها $أب^{٢}$ .»
     Params: `ex = 0.6`.
  3. «إذن $(أ + ب)^{٣} = أ^{٣} + ٣أ^{٢}ب + ٣أب^{٢} + ب^{٣}$ — المعاملات ١ ، ٣ ، ٣ ، ١ هي ${}^{٣}ق_{٠}$ … ${}^{٣}ق_{٣}$ .»
  4. «في المستوى: $(أ + ب)^{٢} = أ^{٢} + ٢أب + ب^{٢}$ .» Params: `sq = 1`.
  5. «جرّب $أ = ب$: القطع الثلاث المتماثلة تؤكد معاملات الحدود المتناظرة المتساوية.»
     Params: `a = 1.5`, `b = 1.5`, `sq = 0`.

---

## 5. `scenes/u2-binomial-terms.json`: the terms of a binomial expansion as bars

- **Lesson / page:** u2l4, p73. The placeholder sits after مثال (٢ – ٣٢).
- **What it shows:** the `n + 1` terms of $(p\,x + q)^{n}$ for a chosen x, drawn as bars side by side.
  - **Bars:** bar `k` (k = 0…n, the term $ح_{k + 1}$) has height `|C(n,k) p^(n-k) q^k x^(n-k)|`,
    scaled to the largest term. Positive terms are blue and negative terms are red, with a
    `{mix}` colour on the sign.
  - **Labels:** each bar is labelled «ح١»، «ح٢»، …
  - **Middle terms:** a gold ring marks the middle term (n even) or the two middle terms (n odd).
  - **Largest term:** a second marker shows the largest term.
  - **Ratio:** hovering or selecting `k` shows the ratio
    $\frac{ح_{ر + ١}}{ح_{ر}} = \frac{ن - ر + ١}{ر} \times \frac{ب}{أ}$ as a text. While the ratio is
    greater than 1 the bars rise; when it falls below 1 they begin to drop.
  - **Plot panel:** a `plot` beside the bars draws the ratio as a function of `ر` (continuous `x`)
    together with the line y = 1.
- **Params:**
  - `nn` «ن», 1–12, step 1, value 9.
  - `p` «معامل الحد الأول أ», 1–4, step 1, value 3 (never 0, because the ratio divides by `p`; a negative sign is shown through `q`).
  - `q` «الحد الثاني ب», −4 to 4, step 1, value 4.
  - `xv` «قيمة س», 0.1–3, step 0.1, value 1.
  - `sel` «رتبة الحد ر + ١», 2–13, step 1, value 6 (from 2, because the ratio needs a previous term; clamp it with `min(sel, nn + 1)`).
- **Vars:**
  - the coefficient recurrence `c0…c12` for C(nn, k), with `nn` in place of `n`;
  - `T(k)` expressions for each term;
  - `ratio = (nn-sel+2)/(sel-1) * (q/(p*xv))` for the selected term.
- **Readouts:**
  - «عدد الحدود ن + ١»
  - «رتبة الحد الأوسط» (`nn/2 + 1`, or `(nn+1)/2` and `(nn+3)/2`)
  - «قيمة الحد المختار»
  - «النسبة ح(ر+١)/ح(ر)»
- **Guided tour (Arabic):**
  1. «لمفكوك $(أ + ب)^{ن}$ عدد $ن + ١$ من الحدود؛ إذا كان ن زوجياً فله حد أوسط واحد، وإذا كان فردياً
     فله حدان أوسطان.» Params: `nn = 8`, then `nn = 9`.
  2. «مثال (٢ – ٣٢): في $(٣س + ٤ص)^{٩}$ (عند س = ص = ١) معاملات الحدود ح٥ ، ح٦ ، ح٧ بنسبة
     ٢٧ : ٣٦ : ٣٢ — لاحظ أن ح٦ أكبرها.» Params: `nn = 9`, `p = 3`, `q = 4`, `xv = 1`, `sel = 6`.
  3. «النسبة بين كل حد والحد السابق له $\frac{ن - ر + ١}{ر} \times \frac{ب}{أ}$ : ما دامت أكبر من ١
     تزداد الحدود، وعندما تصبح أصغر من ١ تبدأ بالتناقص.»
  4. «اجعل ب سالبة: تتناوب إشارات الحدود كما في مثال (٢ – ٢٢) $(٢س - ٣ص)^{٥}$ .»
     Params: `nn = 5`, `p = 2`, `q = -3`.
  5. «غيّر قيمة س وراقب كيف ينتقل أكبر حد في المفكوك.»

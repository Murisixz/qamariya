# Unit 3 «الاحتمالات»: 3D scene proposals

There are five scenes. Each one already has a `scene3d` placeholder block in the lesson JSON.

The expression language (SPEC §8.1) has no factorial or combination function. Where a scene needs
${}^{n}C_{k}$, build it in `vars` from a factorial table (`f0 = 1`, `f1 = 1`, `f2 = 2` … `f12`) and
pick entries with nested `?:`. Alternatively, compute the probabilities with the multiplicative
recurrence `P(k+1) = P(k)·(n−k)/(k+1)·p/q`, chained in `vars`. All values are small (n ≤ 12).

Colours used throughout the unit: event أ `#2E86DE` (blue), event ب `#E67E22` (orange),
intersection أب `#8E44AD` (purple), complement / outside `#BDC3C7` (grey), success `#27AE60`,
failure `#C0392B`.

---

## 1. `scenes/u3-venn-probability.json`: Venn diagram of probabilities (areas = probabilities)

- **Lessons / pages:** u3l1, p79, after Results 1–3 (Theorems 3-1 to 3-4). The same scene is reused in
  u3l3, p89, in its «conditional» mode.
- **What it shows:** a flat rectangle `ع` (plane, 4 × 3, light grey) with two overlapping discs
  أ (blue) and ب (orange), seen from above.
  - Each of the four regions (أ only, أب, ب only, outside both) is drawn as a thin **prism** whose
    **height is proportional to its probability**. This is a «probability landscape»: the students
    see that the total volume always equals 1.
  - The regions are built from `surface` patches (or stacked discs with partial opacity, if exact
    lens shapes are too costly). The heights are expressions of the params.
  - In **conditional mode**, everything outside ب fades to opacity 0.1. Disc ب rescales so that its
    total height reads 1, and the أب prism is relabelled «حا(أ | ب)».
- **Params:**
  - `pa` «حا(أ)», range 0–1, step 0.05, value 0.3.
  - `pb` «حا(ب)», range 0–1, step 0.05, value 0.2.
  - `pab` «حا(أب)», range 0–1, step 0.05, value 0.1. Clamp it to `min(pa, pb)` and to
    `≥ pa + pb − 1` with vars.
  - toggle `cond` «الاحتمال الشرطي بشرط ب», value 0/1.
  - toggle `comp` «إظهار المتممة $\bar{أ}$», value 0/1.
- **Vars:**
  - `onlyA = pa − pab`
  - `onlyB = pb − pab`
  - `uni = pa + pb − pab`
  - `out = 1 − uni`
  - `cAB = pab / pb` (conditional)
  - `cBA = pab / pa`
- **Readouts:**
  - حا(أ ∪ ب) = `uni`
  - حا(أ $\bar{ب}$) = `onlyA` (Theorem 3-3)
  - حا($\bar{أ}$) = `1 − pa` (Theorem 3-2)
  - حا(أ | ب) = `cAB`
  - حا(ب | أ) = `cBA`
  - check sum: `onlyA + pab + onlyB + out` (always 1)
- **Guided tour (Arabic):**
  1. «فضاء العينة ع مستطيل احتماله الكلي 1؛ ارتفاع كل منطقة يمثل احتمالها، ومجموع المناطق الأربع
     يساوي 1 دائماً.»
  2. «فعّل المتممة: المنطقة الرمادية خارج أ احتمالها $1 - حا(أ)$ [مبرهنة (3 – 2)].»
  3. «مبرهنة (3 – 4): عند جمع $حا(أ) + حا(ب)$ تُحسب المنطقة البنفسجية أب مرتين، لذا نطرحها مرة واحدة.»
  4. Book example, with params `pa = 0.3`, `pb = 0.2`, `pab = 0.1`. These are the numbers of
     مثال (3 – 7), where $حا(أ)$ is found as 0.3:
     «في مثال (3 – 7): $حا(أ \cup ب) = 0.4$ … لاحظ أن $حا(أ \mid ب) = \frac{0.1}{0.2} = \frac{1}{2}$
     و $حا(ب \mid أ) = \frac{1}{3}$.»
     Turn `cond` on in this step.
  5. «جرّب مثال (3 – 1): $حا(أ) = 0.4 \;،\; حا(ب) = 0.2 \;،\; حا(أب) = 0.1$؛ تحقّق أن
     $حا(أ\bar{ب}) = 0.3$ وأن $حا(أ \cup ب)' = 0.5$.»
- **Camera:** perspective, from about [0, 5, 4] looking at the origin; autoRotate off.

---

## 2. `scenes/u3-dice-sample-space.json`: sample space of two dice

- **Lesson / page:** u3l2, p83, after Definition 3-2 (uniform probability $حا(أ) = \frac{ن(أ)}{ن(ع)}$).
- **What it shows:** a 6 × 6 `repeat` grid of small cubes (0.5 size, spacing 0.7) on a floor.
  - Axis labels 1–6 along x read «الحجر الأول», and labels 1–6 along z read «الحجر الثاني».
  - Each cube is a point (س، ص) of ع.
  - Cubes in the selected event rise by 0.4 and glow green (`emissive`). Cubes outside it stay grey.
  - A `text` above the grid shows the fraction ن(أ)/36.
  - A second, optional event ب colours its cubes orange; where both events hold, the cube is purple.
    This connects to Theorem 3-4.
- **Params:**
  - choice `ev` «الحادثة أ», with options:
    - «مجموع العددين = s»
    - «العددان متساويان»
    - «مجموع العددين ≥ s»
    - «أحد العددين على الأقل = 6»
  - slider `s` «المجموع», range 2–12, step 1, value 8.
  - toggle `both` «أضف الحادثة ب: العددان متساويان».
- **Membership expression:** inside the repeat, with `i` and `j` running 0..5, so the dice show
  `i+1` and `j+1`, e.g. `inA = ev==0 ? (i+j+2==s) : ev==1 ? (i==j) : …`. Count ن(أ) in `vars` with
  closed forms:
  - sum = s: `6 − abs(s − 7)`
  - equal: 6
  - at least one 6: 11
  - sum ≥ s: `Σ`, tabulated with a nested `?:`
- **Readouts:**
  - ن(أ)
  - حا(أ) = ن(أ)/36
  - when `both` is on: ن(أ ∪ ب) and حا(أ ∪ ب)
- **Guided tour (Arabic):**
  1. «كل مكعب نقطة من فضاء العينة ع، و $ن(ع) = 6 \times 6 = 36$ نقطة متساوية الاحتمال.»
  2. «اختر "مجموع العددين = 7": تضيء 6 مكعبات على قطر، فالاحتمال $\frac{6}{36} = \frac{1}{6}$.»
  3. Book example (مثال (3 – 2)): `ev` = sum, `s = 8`, `both = 1`.
     «مجموع 8 يعطي 5 نقاط، وتساوي العددين 6 نقاط، والمشترك بينهما (4، 4) فقط:
     $حا(أ \cup ب) = \frac{5}{36} + \frac{6}{36} - \frac{1}{36} = \frac{10}{36} = \frac{5}{18}$.»
  4. «حرّك المنزلق s من 2 إلى 12 ولاحظ أن عدد النقاط يزداد حتى 7 ثم يتناقص.»
- **Camera:** perspective, above and in front, e.g. [3, 6, 7], target at the grid centre.

---

## 3. `scenes/u3-probability-tree.json`: probability tree with flowing balls

- **Lesson / page:** u3l3, p92, right after مثال (3 – 10). The tree of شكل (3 – 3) applies the
  multiplication rule.
- **What it shows:** a horizontal tree drawn with `rod`s (thickness proportional to the branch
  probability), read from right to left as in the book.
  - The start node branches to first-draw nodes ح (red sphere) and ب (white sphere). Each of these
    branches again to second-draw ح / ب. Four leaves are labelled (ح ح)، (ح ب)، (ب ح)، (ب ب).
  - A `particles` stream of 200 small balls leaves the root continuously. At each node a ball
    chooses a branch with that branch's probability, using `rand(i)` against the threshold. The
    leaves therefore collect balls in proportion to the path products.
  - Each leaf has a bar (box) whose height is the path probability. Each branch carries a `text`
    label with its fraction.
- **Params (generalised from the example):**
  - `r` «عدد الكرات الحمراء», range 1–9, value 3.
  - `w` «عدد الكرات البيضاء», range 1–9, value 7.
  - choice `rule` «بعد السحبة الأولى», with options:
    - «تضاف كرة من اللون المخالف» (book case)
    - «إعادة الكرة» (with replacement)
    - «بدون إعادة»
  - choice `event` «الحادثة المحددة», with options:
    - «الثانية حمراء»
    - «الكرتان بيضاوان»
    - «من لون واحد»
    - «بيضاوان بشرط من لون واحد»
- **Vars:**
  - `N = r + w`
  - `p1R = r/N`, `p1W = w/N`
  - Second-draw probabilities depend on `rule`. For the book rule: `pRR = (r−1)/N`, `pRW = (w+1)/N`,
    `pWR = (r+1)/N`, `pWW = (w−1)/N`.
  - Path products: `RR = p1R·pRR`, etc.
- **Readouts:** the four path products, the probability of the chosen event (the highlighted leaves
  are summed), and the conditional probability for the 4th option.
- **Guided tour (Arabic):**
  1. «كل فرع يحمل احتمالاً، واحتمال المسار = حاصل ضرب احتمالات فروعه (قانون حاصل الضرب).»
  2. Book example (مثال (3 – 10)), with `r = 3`, `w = 7` and the book rule:
     «الكرة الثانية حمراء عبر مسارين: $\frac{3}{10} \times \frac{2}{10} + \frac{7}{10} \times
     \frac{4}{10} = \frac{17}{50}$.» Highlight leaves (ح ح) and (ب ح).
  3. «الكرتان من لون واحد: $\frac{6}{100} + \frac{42}{100} = \frac{12}{25}$.»
  4. «بشرط أن الكرتين من لون واحد يصبح هذان المساران فضاء العينة الجديد، فيكون احتمال البيضاوين
     $\frac{21/50}{12/25} = \frac{7}{8}$.»
  5. «غيّر القاعدة إلى "إعادة الكرة": تصبح احتمالات السحبة الثانية مثل الأولى، أي أن السحبتين
     مستقلتان.»
- **Camera:** orthographic, front view.

---

## 4. `scenes/u3-binomial-distribution.json`: binomial distribution as 3D bars

- **Lesson / page:** u3l4, p96, after مثال (3 – 13).
- **What it shows:** a row of `ن + 1` 3D bars (boxes), one for each value س = 0…ن (max ن = 12).
  - The height of each bar is proportional to $حا(س) = {}^{ن}ق_{س} ح^{س} ف^{ن - س}$.
  - Bars inside the selected range are green, the others grey.
  - Behind the bars, an optional row of `ن` coins/marbles replays one random experiment each loop,
    using `rand(floor(t)*13 + k)`. Its success count is marked with an arrow on the matching bar.
    This shows that the bars are long-run frequencies.
  - A `text` shows the formula with the current numbers substituted.
- **Params:**
  - `nn` «عدد المحاولات ن», range 1–12, step 1, value 6.
  - `pp` «احتمال النجاح ح», range 0.05–0.95, step 0.05, value 0.5.
  - choice `mode` «المطلوب», with options:
    - «بالضبط س = k»
    - «على الأقل k»
    - «على الأكثر k»
  - `k`, range 0–12, step 1, value 2. Clamp it to `nn`.
  - toggle `sim` «محاكاة».
- **Vars:**
  - `q = 1 − pp`
  - `P0 = q^nn`
  - `P(j+1) = P(j)·(nn−j)/(j+1)·pp/q`, chained as P1 … P12; set to 0 beyond nn
  - `sel`, the sum of the selected P's
- **Readouts:**
  - ف = q
  - حا(المطلوب) = `sel`
  - احتمال الفشل في جميع المحاولات $ف^{ن}$ = `P0`
  - احتمال نجاح واحد على الأقل = `1 − P0`
- **Guided tour (Arabic):**
  1. «كل عمود يمثل احتمال س نجاحاً في ن محاولة مستقلة؛ مجموع أطوال الأعمدة يساوي 1.»
  2. Book example (مثال (3 – 13)), with `nn = 6`, `pp = 0.5`, `k = 2`, exactly:
     «ظهور صورتين بالضبط: $15 \times (\frac{1}{2})^{6} = \frac{15}{64}$.»
     Then `mode` = «على الأقل», `k = 4`: «$\frac{22}{64} = \frac{11}{32}$».
  3. Book example (مثال (3 – 14)), with `nn = 3`, `pp = 0.6`:
     «إصابة الهدف ثلاث مرات 0.216، ومرة واحدة 0.288، ومرتين على الأقل 0.648.»
  4. «حرّك ح بعيداً عن 0.5 ولاحظ انزياح الأعمدة وعدم تماثلها؛ عند $ح = \frac{1}{2}$ يكون التوزيع
     متماثلاً.»
  5. «شغّل المحاكاة: تكرار التجربة مرات كثيرة يجعل التكرارات النسبية تقترب من أطوال الأعمدة.»
- **Camera:** perspective, slightly from above, e.g. [0, 3, 9].

---

## 5. `scenes/u3-with-without-replacement.json`: drawing with and without replacement

- **Lesson / page:** u3l5, p103, after مثال (3 – 20).
- **What it shows:**
  - **Box:** a transparent box (glass, opacity 0.2) holding `ن` spheres: `ن₁` red and `ن₂` white,
    arranged with `repeat`.
  - **Draw animation:** an animated «hand» (a simple arrow) lifts `ر` balls out one after another
    (time-driven). In «with replacement» mode each ball drops back into the box. In «without
    replacement» mode the balls stay on a tray beside the box, and the counts on the box label
    decrease.
  - **Comparison chart:** to the right, a paired bar chart for س = 0…ر.
    - Green bars: the binomial law ${}^{ر}ق_{س} (\frac{ن_1}{ن})^{س} (\frac{ن_2}{ن})^{ر - س}$
      (with replacement).
    - Blue bars: the without-replacement law
      $\frac{{}^{ن_1}ق_{س} \times {}^{ن_2}ق_{ر - س}}{{}^{ن}ق_{ر}}$.
  - **Rhombus:** a small rhombus diagram (rods and text) like شكل (3 – 4) / (3 – 5) shows the
    current ن، ن₁، ن₂، ر، س.
- **Params:**
  - `n1` «الكرات الحمراء ن₁», range 1–20, value 17.
  - `n2` «الكرات البيضاء ن₂», range 1–20, value 8.
  - `rr` «عدد الكرات المسحوبة ر», range 1–5, value 3. Clamp it to n1 + n2.
  - `ss` «عدد الحمراوات المطلوب س», range 0–5, value 2.
  - choice `mode` «طريقة السحب», with options «مع الإعادة» and «بدون إعادة».
- **Vars:** `N = n1 + n2`; the binomial and without-replacement probabilities for s = 0…5. Use
  falling products for the combinations, e.g. ${}^{n}C_{2} = n(n−1)/2$ and
  ${}^{n}C_{3} = n(n−1)(n−2)/6$, written out for r ≤ 5.
- **Readouts:**
  - حا(س) with replacement
  - حا(س) without replacement
  - the difference between them
  - ${}^{ن}ق_{ر}$
- **Guided tour (Arabic):**
  1. «في السحب مع الإعادة تعود الكرة إلى الصندوق، فيبقى احتمال الحمراء $\frac{ن_1}{ن}$ ثابتاً،
     ونستخدم قانون الاحتمال الثنائي.»
  2. «في السحب بدون إعادة يتغير محتوى الصندوق بعد كل سحبة، فالسحبات غير مستقلة.»
  3. Book example (مثال (3 – 19)), with `n1 = 17`, `n2 = 8`, `rr = 3`, `ss = 2` and «بدون إعادة»:
     «$حا(س = 2) = \frac{{}^{17}ق_{2} \times {}^{8}ق_{1}}{{}^{25}ق_{3}} = \frac{1088}{2300} \approx 0.473$،
     ومع الإعادة $3 \times (0.68)^{2} \times 0.32 \approx 0.444$.»
  4. «كبّر ن₁ و ن₂ معاً مع تثبيت نسبتهما: يقترب العمودان من بعضهما، لأن سحب كرة واحدة من صندوق كبير
     لا يغيّر النسبة كثيراً.»
  5. «مثال (3 – 18) مع الإعادة: $ن_1 = 10 \;،\; ن_2 = 5 \;،\; ر = 2$: احتمال الحمراوين
     $\frac{4}{9}$، وبدون إعادة $\frac{3}{7}$ (التمرين 1).»
- **Camera:** perspective, e.g. [−1, 3, 8], target between the box and the chart.

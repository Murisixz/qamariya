# Unit 4 (أساسيات علم الوراثة), part A: 3D scene proposals

Part A covers u4l1 «المقصود بالوراثة وتطور علم الوراثة الحديث» (PDF 93–99) and u4l2 «الشكل الجيني والشكل
الظاهري» (PDF 100–106). This part proposes three scenes, and a `scene3d` placeholder for each is already in the
lesson files at the place given below.

Part B's `scenes/u4-chromosome-cross.json` already shows chromosomes separating in meiosis, a mouse cross with a
random sample, and a 4 × 4 two-trait mode. To avoid repeating it, the part A scenes are about other things:

* Mendel's **technique** on the pea flower
* the **test cross** used as an inference game
* the **seeds** of Fig. 11 / Table 1, sorted into phenotype groups

Shared conventions (same as part B where they overlap):

* **Alleles** are Latin letters as printed: `R`/`r` for flower colour (pink/white) and seed shape (round/wrinkled),
  `Y`/`y` for seed colour, and `T`/`t` for stem length. Labels use `$…$`, for example `$RrYy$`.
* **Colours:**
  * pink flower `#F06292`
  * white flower `#F5F5F5` with a thin grey outline
  * yellow seed `#E9C53A`
  * green seed `#6BA539`
  * pollen `#FFD54F`
  * dominant-allele token `#D6336C` and recessive-allele token `#2FA84F` (the part B chromosome colours)
* **Random offspring** use `rand(seed)`. Child `i` in sample `s` uses `rand(37*i + s)`, so results repeat when
  the slider returns to the same value.
* **Ratios** are written Arabic-style «٣ : ١» (dominant first). Readouts also give percentages.

---

## 1. `scenes/u4-pea-crossing.json`: «تجربة مندل في زهرة البازلاء»

* **Lesson / page:** u4l1, PDF **97** (printed ١٠١). The placeholder is right after Fig. 5 «عملية التلقيح الخلطي
  بين الأزهار», before step ٤ of Mendel's procedure.
* **Idea:** Figs. 4 and 5 are small flat drawings. The student cannot see why self-pollination happens on its own
  in a pea, or what "removing the stamens before they ripen" means. In this scene the student opens a pea flower,
  finds the stamens and pistil, and carries out Mendel's steps one by one. The scene then grows F1 and F2 plants
  and shows the ٣ : ١ ratio of step ٦.

### Objects

* **Two pea flowers**:
  * pink flower (parent `$RR$`) at x = −3
  * white flower (parent `$rr$`) at x = +3
  * each on a green stem (`cylinder`, r = 0.08, h = 3) with two leaves (`plane`, scaled ellipse texture-free, colour
    `#4C8C3A`)
* **Flower model** (a `group`, about 1.6 units tall):
  * **Standard (banner) petal:** a `surface` that is a curved oval sheet: x = 0.9·sin(u)·cos(v), y = 1.1·cos(u),
    z = 0.25·sin(u)², u ∈ [0, π], v ∈ [−0.9, 0.9].
  * **Two wing petals** (smaller copies of the banner, rotated ±60° about y).
  * **The keel:** two half-ellipsoid `surface`s that close around the reproductive organs.
  * The petals take the flower's colour. Their `opacity` follows the param `petals`.
* **Inside the keel:**
  * **10 stamens:** a `repeat` (count 10) of a thin `cylinder` filament (r = 0.02, h = 0.7) topped by a yellow
    `sphere` anther (r = 0.06), in a fan around the pistil.
  * **The pistil (المتاع):** a green `cylinder` style (r = 0.035, h = 0.8) with a `sphere` stigma (r = 0.07,
    `#7CB342`) and an ovary (`cylinder`, r = 0.09, h = 0.6) holding 5 small white ovule `sphere`s.
  * Every part has `info` text: «المتك: ينتج حبوب اللقاح»، «الميسم: يستقبل حبوب اللقاح»، «المبيض: فيه البويضات».
* **Tweezers:** two thin `box`es (0.02 × 0.6 × 0.05, grey) that move in during stage 2. The stamens of the
  **white** flower slide out along −y and fade (`opacity` → 0).
* **Brush:** a `cylinder` handle plus a `cone` tip. During stage 3 it moves from the pink flower's anthers to the
  white flower's stigma along a `curve` (an arc over the flowers). Pollen `particles` (count 40, size 0.04,
  colour `#FFD54F`) follow the brush tip and settle on the stigma.
* **Bag:** a translucent white `sphere` (r = 1.1, opacity 0.35) that drops over the white flower in stage 4. Its
  label is «غطاء يمنع وصول لقاح آخر».
* **Self-pollination view** (toggle `self`):
  * The keel stays closed and the camera zooms in.
  * Pollen particles drop from the flower's **own** anthers onto its **own** stigma inside the keel.
  * The label reads «تلقيح ذاتي داخل الزهرة المغلقة».
* **F1 row** (stage 5): 8 small pea plants (stem `cylinder` plus one flower `sphere`, r = 0.18), all pink, labelled
  `$Rr$`.
* **F2 field** (stage 6): a `repeat` of N small plants on a 10-column grid. Plant `i` is white when
  `rand(37*i + s) < 0.25`, otherwise pink.

### Parameters

| id | label | type / range | default |
|---|---|---|---|
| `stage` | المرحلة | choice: «الزهرة» (0), «إزالة الأسدية» (1), «نقل حبوب اللقاح» (2), «تغطية الزهرة» (3), «الجيل الأول» (4), «الجيل الثاني» (5) | 0 |
| `self` | تلقيح ذاتي | toggle | 0 |
| `petals` | شفافية البتلات | 0.1 – 1, step 0.05 | 1 |
| `recip` | عكس العملية | toggle: 0 = pollen from the pink flower to the white one, 1 = the reverse (step جـ) | 0 |
| `N` | عدد نباتات الجيل الثاني | 4 – 200, step 4 | 40 |
| `s` | عينة جديدة | 0 – 50, step 1 | 0 |

`recip` = 1 swaps which flower loses its stamens and which gives pollen. F1 is still all pink. This shows the
book's sentence «سواء كانت الأمهات تحمل أزهاراً وردية أو بيضاء».

### Rules

* F1 from `$RR$` × `$rr$` is always `$Rr$`, which is pink.
* F2 from `$Rr$` × `$Rr$`: P(white) = ¼ and P(pink) = ¾.
* The white-plant count W is the number of `i < N` with `rand(37*i+s) < 0.25`. The builder can generate a
  cumulative var chain `w1 … w200` with a script, or show only the expected values if the chain is too long.

### Readouts

* the name of the current stage
* in stage 5: the number of pink plants, the number of white plants, the percentage of white plants, and the
  expected percentage 25 %

### Guided tour (Arabic)

1. **أجزاء الزهرة الخنثى:** «زهرة البازلاء خنثى: فيها الأسدية (أعضاء التذكير) والمتاع (عضو التأنيث). خفّف شفافية
   البتلات لترى الأسدية العشر تحيط بالميسم.» (`stage` = 0, `petals` = 0.3, highlight stamens and pistil)
2. **التلقيح الذاتي والسلالات النقية:** «تبقى الزهرة مغلقة فتسقط حبوب لقاحها على ميسمها هي. بهذا التلقيح الذاتي
   لعدة أجيال تأكد مندل من نقاوة الأزهار الوردية والبيضاء (الخطوة ١).» (`self` = 1)
3. **التلقيح الخلطي:** «أزال مندل الأسدية من الزهرة البيضاء قبل نضجها، ثم نقل حبوب اللقاح من متوك الزهرة الوردية
   إلى ميسمها، وغطّاها حتى لا يصلها لقاح آخر (الخطوات أ، ب، د).» (`self` = 0, `stage` = 1 → 3, playing)
4. **الجيل الأول:** «زرع مندل البذور الناتجة فكانت أزهار جميع نباتات الجيل الأول وردية، حتى عند عكس العملية.
   جرّب مفتاح «عكس العملية».» (`stage` = 4, then `recip` = 1)
5. **الجيل الثاني (مثال الكتاب):** «تركت نباتات الجيل الأول تتلقح ذاتياً. عُدّ النباتات: النسبة ٣ : ١، أي
   $\frac{٣}{٤}$ وردية و $\frac{١}{٤}$ بيضاء كما وجد مندل في الخطوة (٦). زِد العدد إلى ٢٠٠ لترى النسبة تقترب من
   ٧٥٪ : ٢٥٪.» (`stage` = 5, `N` = 40, then 200)

---

## 2. `scenes/u4-test-cross.json`: «التلقيح الاختباري: اكتشف التركيب الجيني»

* **Lesson / page:** u4l2, PDF **104** (printed ١٠٨). The placeholder is right after Fig. 10 and its table, before
  «قانون مندل الثاني».
* **Idea:** Fig. 10 shows the two possible outcomes. Students often do not see why the test cross *works*, or how
  many offspring are needed before they can be sure. The scene turns it into a game:
  * a pink plant of hidden genotype (`$RR$` or `$Rr$`) is crossed with a white `$rr$` plant
  * offspring appear one by one
  * a single white offspring proves the plant is hybrid
  * a long run of pink offspring makes "pure" more and more likely: the chance that a hybrid gives n pink
    offspring in a row is (½)ⁿ

### Objects

* **Mystery plant** (x = −3): a pea plant with a pink flower and a floating «?» `text`. When `reveal` = 1, the «?»
  is replaced by `$RR$` or `$Rr$`.
* **Tester plant** (x = +3): a white-flowered plant labelled `$rr$` «صفة متنحية».
* **Gamete tokens:**
  * below the mystery plant: two `sphere`s (r = 0.25) labelled with its two alleles (hidden as «؟» until
    `reveal`)
  * below the tester: two green `r` tokens
* **Offspring tray:** a `repeat` of up to 30 small plants on a 6 × 5 grid at z = 2. Only plants with `i < n` are
  visible (`visible: "i < n"`). Plant `i` is white when `hid == 2 && rand(37*i + seed) < 0.5`, otherwise pink. A
  short "grow" animation scales each new plant from 0 to 1.
* **Punnett panel** (visible when `reveal` = 1 or `mode` ≠ 0): a 2 × 2 grid of flat `box` cells. Its top row
  holds the mystery plant's gametes and its left column holds `r`, `r`. The cells are labelled `$Rr$` / `$rr$` and
  coloured pink or white, like the two squares of Fig. 10.

### Parameters

| id | label | type / range | default |
|---|---|---|---|
| `mode` | النبات المختبر | choice: «مجهول» (0), «$RR$» (1), «$Rr$» (2) | 0 |
| `seed` | نبات مجهول جديد | 0 – 30, step 1 | 0 |
| `n` | عدد الأبناء | 1 – 30, step 1 | 1 |
| `reveal` | اكشف التركيب الجيني | toggle | 0 |

### Vars

* `hid = mode == 0 ? (rand(1000 + seed) < 0.5 ? 1 : 2) : mode`, which gives 1 = `$RR$` and 2 = `$Rr$`
* `wk = (hid == 2 && rand(37*k + seed) < 0.5) ? 1 : 0` for k = 0 … 29. The builder generates these.
* `W = w0 + … + w(n−1)`, written with `step`: `W = w0 + step(1.5, n)*w1 + step(2.5, n)*w2 + …`

### Readouts

| label | expr | unit |
|---|---|---|
| عدد الأبناء | `n` | |
| أبناء وردية | `n - W` | |
| أبناء بيضاء | `W` | |
| احتمال أن يعطي نبات هجين هذا العدد من الأبناء الوردية فقط | `100*pow(0.5, n)` | ٪ (digits 2) |

### Guided tour (Arabic)

1. **المشكلة:** «زهرة وردية لا نعرف أهي نقية ($RR$) أم هجينة ($Rr$)؛ فالشكلان الجينيان لهما الشكل الظاهري
   نفسه. نلقّحها مع زهرة بيضاء ($rr$) لأنها لا تعطي إلا أمشاجاً $r$.» (`mode` = 0, `n` = 1)
2. **الاحتمال الأول (الشكل ١٠):** «إذا كانت الزهرة $RR$ فكل أمشاجها $R$، وكل الأبناء $Rr$: جميعها وردية.»
   (`mode` = 1, `n` = 4, `reveal` = 1)
3. **الاحتمال الثاني (مثال الكتاب):** «إذا كانت $Rr$ فنصف أمشاجها $r$، فينتج $Rr$ و $rr$ بنسبة ١ : ١، أي ٥٠٪ وردية
   و٥٠٪ بيضاء.» (`mode` = 2, `n` = 4, `reveal` = 1; the Punnett panel shows 2 + 2. With `n` = 30 the sample count
   is close to 15 : 15.)
4. **العب:** «عد إلى النبات المجهول وزِد عدد الأبناء واحداً بعد الآخر. ظهور ابن أبيض واحد يكفي لإثبات أن النبات
   هجين. أما إذا بقيت كل الأبناء وردية فراقب الاحتمال: بعد ١٠ أبناء وردية يكون احتمال أن النبات هجين أقل من ٠٫١٪.»
   (`mode` = 0, `reveal` = 0, `n` = 1 → 10)
5. **اكشف الإجابة:** «اضغط «اكشف التركيب الجيني» وقارن مع استنتاجك، ثم جرّب نباتاً مجهولاً جديداً.»
   (`reveal` = 1)

---

## 3. `scenes/u4-dihybrid-peas.json`: «بذور الجيل الثاني: ٩ : ٣ : ٣ : ١»

* **Lesson / page:** u4l2, PDF **105** (printed ١٠٩). The placeholder is right after Fig. 11 and its 4 × 4
  table, before steps ٢–٥ and Table (1).
* **Idea:** Fig. 11 is a rotated (diamond) Punnett square of letters, and Table (1) lists counts. In 3D, each of
  the 16 cells holds a real-looking pea: round or wrinkled, yellow or green. With one switch the 16 peas walk into
  phenotype piles of 9, 3, 3 and 1. Then they regroup by colour only (12 : 4) and by shape only (12 : 4). This
  shows the paragraph on PDF 106 that leads to the law of independent assortment.

### Objects

* **Pea shapes** (radius 0.32):
  * **round:** a smooth `sphere`
  * **wrinkled:** a `surface`
    `x = r(u,v)·sin(u)·cos(v), y = r(u,v)·cos(u), z = r(u,v)·sin(u)·sin(v)`, where
    `r = 0.32·(1 + 0.09·sin(6u)·sin(7v))`, with u ∈ [0, π] and v ∈ [0, 2π], segments [40, 40]
  * colour yellow `#E9C53A` or green `#6BA539`
* **Parents** (top, y = 5):
  * a round yellow pea `$RRYY$` at x = −2
  * a wrinkled green pea `$rryy$` at x = +2
  * a «×» `text` between them
  * gamete tokens `$RY$` and `$ry$` below them
* **F1** (y = 3.5): one round yellow pea `$RrYy$`, labelled «بذور مستديرة صفراء هجينة».
* **Gametes of F1:** four flat `disc` tokens:
  * `$RY$`, `$Ry$`, `$rY$`, `$ry$` along the left edge of the grid for the female gametes (♀)
  * the same four along the top edge for the male gametes (♂)
* **Grid:** 16 pea objects, written out explicitly so that each can have its own pile target. Cell (row a, column
  b) has a female gamete (row) and a male gamete (column), in the order RY, Ry, rY, ry. Its genotype is the
  table on PDF 105:

| ♀ \ ♂ | RY | Ry | rY | ry |
|---|---|---|---|---|
| RY | RRYY | RRYy | RrYY | RrYy |
| Ry | RRYy | RRyy | RrYy | Rryy |
| rY | RrYY | RrYy | rrYY | rrYy |
| ry | RrYy | Rryy | rrYy | rryy |

  * The cell is round if it has at least one R, and yellow if it has at least one Y.
  * Each pea has a small genotype label beneath it.
  * Grid position: `x = 1.0*b − 1.5`, `y = 1.5 − 1.0*a`.
  * A toggle `diamond` rotates the whole grid group by 45° about z, so it matches the book's figure.
* **Piles** (used by the `sort` param). Each pea moves from its grid position to a pile slot:
  `pos = lerp(grid, pile, k)`, where `k = smoothstep(0, 1.5, t − t0)` animates after the switch.
  * Phenotype piles: round yellow (9 peas) at x = −4.5, round green (3) at x = −1.5, wrinkled yellow (3) at
    x = 1.5, wrinkled green (1) at x = 4.5. Inside a pile the peas stack in rows of 3.
  * Colour only: yellow (12) on the left, green (4) on the right.
  * Shape only: round (12) on the left, wrinkled (4) on the right.
  * Slot order inside a pile is row-major over the grid. For example, the round-yellow slots are filled in this
    order: (0,0), (0,1), (0,2), (0,3), (1,0), (1,2), (2,0), (2,1), (3,0).
* **Pile labels:** a `text` above each pile giving the count and the genotype breakdown from Table (1), for
  example «مستدير أصفر: ٩ = ١ $RRYY$ + ٢ $RRYy$ + ٢ $RrYY$ + ٤ $RrYy$».
* **Probability tree** (optional, visible in tour step 5): two `line` branchings drawn with `text` labels:
  * shape ¾ round / ¼ wrinkled
  * then colour ¾ yellow / ¼ green
  * the leaves are 9/16, 3/16, 3/16 and 1/16

### Parameters

| id | label | type / range | default |
|---|---|---|---|
| `sort` | ترتيب البذور | choice: «مربع بونيت» (0), «حسب الشكل الظاهري» (1), «حسب اللون» (2), «حسب الشكل» (3) | 0 |
| `diamond` | كما في الكتاب (مربع مائل) | toggle | 0 |
| `labels` | إظهار التراكيب الجينية | toggle | 1 |

### Rules

* Each F1 parent `$RrYy$` gives four gametes (RY, Ry, rY, ry), each with probability ¼, because R/r and Y/y
  assort independently.
* P(round) = ¾ and P(yellow) = ¾, so P(round and yellow) = ¾ × ¾ = 9/16, P(round and green) = 3/16,
  P(wrinkled and yellow) = 3/16 and P(wrinkled and green) = 1/16.
* Colour alone: 12/16 yellow : 4/16 green = ٣ : ١. Shape alone: ٣ : ١.

### Readouts

* the counts of the four phenotype piles (9, 3, 3, 1)
* yellow : green (12 : 4)
* round : wrinkled (12 : 4)
* these change with `sort` only through visibility; the numbers are fixed

### Guided tour (Arabic)

1. **جيل الآباء والجيل الأول:** «لقّح مندل بازلاء ذات بذور مستديرة صفراء نقية ($RRYY$) مع بازلاء ذات بذور مجعدة
   خضراء ($rryy$)، فكانت بذور الجيل الأول كلها مستديرة صفراء هجينة ($RrYy$).» (highlight parents and F1)
2. **أربعة أنواع من الأمشاج:** «ينفصل عاملا الشكل ($R$ و $r$) وعاملا اللون ($Y$ و $y$) كلٌّ مستقلاً عن الآخر،
   فتنتج أربعة أنواع من الأمشاج: $RY$ و $Ry$ و $rY$ و $ry$.» (highlight the gamete tokens)
3. **مربع بونيت (الشكل ١١):** «اندماج كل مشيج ذكري مع كل مشيج أنثوي يعطي ١٦ خانة. فعّل «كما في الكتاب» لترى
   المربع مائلاً كما في الشكل (١١).» (`sort` = 0, `diamond` = 1)
4. **الجدول (١) (مثال الكتاب):** «رتّب البذور حسب الشكل الظاهري: ٩ مستديرة صفراء، ٣ مستديرة خضراء، ٣ مجعدة صفراء،
   ١ مجعدة خضراء. داخل كومة المستديرة الصفراء: ١ $RRYY$ و٢ $RRYy$ و٢ $RrYY$ و٤ $RrYy$.» (`sort` = 1)
5. **التوزيع الحر:** «رتّبها حسب اللون وحده: ١٢ صفراء و٤ خضراء = ٣ : ١، ثم حسب الشكل وحده: ١٢ : ٤ = ٣ : ١. النسبة
   نفسها التي حصل عليها مندل مع صفة واحدة، أي إن توارث اللون لا يرتبط بتوارث الشكل.» (`sort` = 2, then 3)

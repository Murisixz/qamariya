# Unit 4 (أساسيات علم الوراثة), part B: 3D scene proposals

Part B covers lessons u4l3 «دور الكروموسومات في الوراثة» (PDF 107–117) and u4l4 «الوراثة والجنس»
(PDF 118–124). This part proposes three scenes. A `scene3d` placeholder block for each is already in the lesson
files at the place given below.

Shared conventions for all three scenes:

* **Chromosome colours** follow the book's figures. Pink/magenta `#D6336C` is the chromosome carrying the
  dominant (capital-letter) allele. Green `#2FA84F` is the chromosome carrying the recessive allele. Gene loci are
  small light bands (`torus` or short `cylinder`, colour `#FFF3B0`) with a `text` label (B, b, A, a …).
* **Genotypes** are shown in labels as Latin letters, left to right, as the book prints them (`Bb`, `IAi`,
  `X^bY`). Text labels use `$…$`, for example `$I^{A}i$`.
* **Random offspring** use `rand(seed)`. Each offspring `i` takes the allele from parent 1 if `rand(2*i+s) < 0.5`
  and from parent 2 if `rand(2*i+1+s) < 0.5`, where `s` is a "new sample" counter param. This keeps the counts
  repeatable.
* **Ratios** are always read right to left in Arabic, for example «٣ : ١» (dominant : recessive). Readouts give
  percentages.

---

## 1. `scenes/u4-chromosome-cross.json`: «الكروموسومات تفسر قوانين مندل»

* **Lesson / page:** u4l3, PDF **109** (printed ١١٣), placed right after Figure (١٢) «انتقال صفات اللون في
  الفئران عبر الكروموسومات» and before النشاط (٦).
* **Idea:** Fig. 12 is a flat diagram. In 3D the student watches what it claims: one homologous pair separates
  in meiosis (law of segregation), gametes carry one chromosome, fertilisation restores the pair, and the 3 : 1 ratio
  appears in F2. A second mode adds a second pair of chromosomes for Activity 6, showing independent assortment and
  9 : 3 : 3 : 1.

### Objects

* **Two parent cells** on the left and right (x = ±4, y = 3). Each is a translucent `sphere`, r = 1.4,
  opacity 0.25. Above each cell is a mouse icon: a small `sphere` body with a `cone` nose, coloured brown `#8B5A2B`
  if the cell holds at least one B, otherwise white `#F2F2F2`. Its label is the genotype.
* **Chromosomes in each parent cell:** two `tube` rods (length 1.6, radius 0.12) side by side, pink for B and
  green for b, each with a locus band and label.
* **Meiosis animation** (time 0–3 s): the two homologues move apart to two **gamete** spheres (r = 0.5) below
  each parent (y = 1). Each gamete holds one chromosome.
* **Fertilisation** (3–5 s): one gamete from each parent slides to the centre and merges into the **zygote/F1
  cell** (x = 0, y = −0.5), which holds two chromosomes.
* **F2 Punnett grid** (5–8 s): a 2 × 2 `repeat` of small cells at y = −3. The top row holds the gametes of F1
  parent ♂ and the left column holds those of parent ♀ (as in Fig. 12). Each cell holds its two chromosomes and a
  phenotype mouse icon.
* **Offspring field** (mode «عينة»): `particles` with count N, laid out as a grid of small dots at z = −3. Each
  dot is coloured brown or white from the random alleles, so the student sees the 3 : 1 ratio emerge as N grows.
* **Mode «صفتان» (Activity 6):** each cell gets a second chromosome pair (A/a = pink/white flower colour,
  R/r = axial/terminal position) on a separate `tube` pair. Meiosis then shows the **two pairs orienting
  independently**: an animated toggle swaps which side the second pair goes to, giving 4 gamete types AR, Ar, aR,
  ar. The Punnett grid becomes 4 × 4 (`repeat` nested). Phenotype icons are flowers: a `sphere` that is pink
  `#F48FB1` or white, set at the side of a stem (axial) or on the top (terminal).

### Parameters

| id | label | type / range | default |
|---|---|---|---|
| `mode` | النمط | choice: «صفة واحدة» (1), «صفتان» (2) | 1 |
| `cross` | التزاوج | choice: «BB × bb» (0), «Bb × Bb» (1), «Bb × bb» (2) (in mode 2: «AARR × aarr», «AaRr × AaRr») | 0 |
| `N` | عدد الأبناء في العينة | 4 – 400, step 4 | 16 |
| `s` | عينة جديدة | 0 – 50, step 1 | 0 |
| `speed` | سرعة الحركة | 0.25 – 2 | 1 |

### Rules and formulas

* Gametes of a parent with genotype `Xx` are X or x, each with probability ½. The child's allele from each parent
  is chosen independently.
* P(dominant phenotype) = 1 − P(both recessive). For Bb × Bb: 1 − ¼ = ¾, so brown : white = ٣ : ١. For
  Bb × bb: ½ : ½.
* Two traits: P = product of the single-trait probabilities, giving 9/16, 3/16, 3/16 and 1/16.

### Readouts

Number of brown and white offspring in the sample; percentage of the dominant phenotype; expected percentage (75 %
for Bb × Bb); in mode 2, the four phenotype counts and the expected 9 : 3 : 3 : 1.

### Guided tour (Arabic)

1. **جيل الآباء (الشكل ١٢):** «فأر بني نقي (BB) وفأر أبيض نقي (bb). لاحظ أن في الخلية الجسدية زوجاً واحداً
   من الكروموسومات يحمل جين اللون.» (`cross` = 0, time = 0, paused)
2. **الانقسام الاختزالي:** «ينفصل الكروموسومان المتماثلان فيحمل كل مشيج كروموسوماً واحداً: B أو b (قانون
   الانعزال).» (time 0 → 3, playing)
3. **الجيل الأول:** «بالإخصاب يعود الزوج من جديد: جميع أفراد الجيل الأول Bb بنية اللون (هجينة) لأن البني سائد.»
   (time 5)
4. **مثال الكتاب: الجيل الثاني:** «تزاوج فأرين بنيين من الجيل الأول (Bb × Bb) يعطي BB و Bb و Bb و bb، أي بني :
   أبيض = ٣ : ١ كما في الشكل (١٢). زد عدد الأبناء إلى ٤٠٠ وراقب اقتراب النسبة من ٧٥٪.» (`cross` = 1, `N` = 400)
5. **النشاط (٦): صفتان:** «أضف زوجاً ثانياً من الكروموسومات (A للون الوردي، R للوضع الإبطي). يتجه كل زوج في
   الانقسام مستقلاً عن الآخر فتتكون أربعة أنواع من الأمشاج، وتظهر في الجيل الثاني النسبة ٩ : ٣ : ٣ : ١، ونسبة
   كل صفة وحدها ٣ : ١.» (`mode` = 2, `cross` = 1)

*Optional extension:* a third mode «مرتبطة بالجنس» could reuse the same machinery with an X (long) and a Y (short)
chromosome to show colour-blindness inheritance (Activity 11, X^bY × X^BX^b: half of the sons and half of the
daughters affected). It is not given a separate placeholder, to keep part B at three scenes.

---

## 2. `scenes/u4-blood-groups.json`: «فصائل الدم والعامل الرايزيسي»

* **Lesson / page:** u4l3, PDF **115** (printed ١١٩), placed after النشاط (١٠) (it covers ABO pp. 112–114 and
  Rh pp. 115–116).
* **Idea:** antigens on the red-cell membrane, antibodies in the plasma, and the inheritance of both systems. The
  student builds any parental genotype, sees the offspring distribution, and sees why some transfusions cause
  agglutination.

### Objects

* **Red blood cells:** biconcave discs. Use a `surface` of revolution, with radius profile
  r(u) = 1, thickness `0.35*(0.3+u^2)` (a flattened torus also works), colour `#C62828`. Three cells are shown:
  father (x = −5), mother (x = 5) and a selected child (x = 0, y = −2).
* **Antigens** on each cell surface use `repeat` (count 10 around the rim):
  * A antigen: small blue `cone` `#1E88E5`, label «A».
  * B antigen: small yellow `box` `#FDD835`, label «B».
  * Rh (D) antigen: small green `sphere` `#43A047`, label «Rh».
  * Visibility follows the genotype. A shows if the genotype has I^A, B if it has I^B, and Rh if it has D.
* **Plasma antibodies** near each cell: Y-shaped glyphs made from three `rod`s. «a» (anti-A) is drawn in blue
  outline and «b» (anti-B) in yellow outline. They are present when the matching antigen is **absent**, as in Table
  (2): group A → b, B → a, O → a and b, AB → none.
* **Punnett grids:** a 2 × 2 grid for ABO (top, y = 4) and a 2 × 2 grid for Rh (beside it). The cells are `box`
  tiles with `text` genotypes.
* **Result bars:** eight `box` bars (height = probability × 4) for A⁺, A⁻, B⁺, B⁻, AB⁺, AB⁻, O⁺, O⁻. Each bar
  carries a `text` percentage.
* **Transfusion mode:** a donor bag (`cylinder`) above the recipient's vessel (a transparent `tube`). Donor red
  cells (`particles`, 40) flow in. If the recipient's plasma has the antibody against a donor antigen, the particle
  positions converge into clumps (agglutination) after 2 s and a red warning text appears.

### Parameters

| id | label | type | default |
|---|---|---|---|
| `fA` | التركيب الجيني للأب (ABO) | choice: IAIA, IAi, IBIB, IBi, IAIB, ii (values 0–5) | 1 (IAi) |
| `mA` | التركيب الجيني للأم (ABO) | choice: same | 3 (IBi) |
| `fD` | الأب (Rh) | choice: DD, Dd, dd | 0 |
| `mD` | الأم (Rh) | choice: DD, Dd, dd | 1 |
| `donor` | فصيلة المتبرع | choice: A, B, AB, O | 0 |
| `recv` | فصيلة المستقبل | choice: A, B, AB, O | 1 |
| `view` | العرض | choice: «الوراثة» / «نقل الدم» | 0 |

### Rules and formulas

* Each parent passes each of its two alleles with probability ½. P(child genotype) = sum over the 4 gamete
  combinations.
* ABO phenotype rules: I^A and I^B are both completely dominant over i and co-dominant with each other. That gives
  I^AI^B → AB, I^A_ → A, I^B_ → B, ii → O.
* Rh: P(Rh⁻) = P(dd); P(Rh⁺) = 1 − P(dd).
* The two systems assort independently: P(A⁺) = P(A) × P(Rh⁺), and so on.
* Transfusion is compatible if no donor antigen meets the matching recipient antibody (simplified to ABO as in the
  book; Rh⁺ → Rh⁻ is flagged as «sensitisation» on the first transfusion and as agglutination on a repeat, following
  p. 116).

### Readouts

The eight phenotype percentages, and P(each ABO group) and P(Rh⁺).

### Guided tour (Arabic)

1. **مولدات الإلصاق والأجسام المضادة:** «لكل فصيلة مولدات إلصاق على غشاء الخلية الحمراء وأجسام مضادة في
   البلازما، كما في الجدول (٢).» (`view` = 0, highlight antigens)
2. **المسألة المحلولة (الشكل ١٤):** «أب IAi × أم IBi: تظهر الفصائل الأربع A و B و AB و O بنسبة ¼ لكل منها، والفصيلة
   AB مثال على السيادة المشتركة.» (`fA` = 1, `mA` = 3)
3. **النشاط (٩):** «أب IAIA × أم ii: جميع الأبناء IAi من الفصيلة A.» (`fA` = 0, `mA` = 5)
4. **مسألة العامل الرايزيسي (الشكل ١٥):** «أب DD × أم Dd: جميع الأبناء موجبون، ٥٠٪ DD و٥٠٪ Dd.» (`fD` = 0, `mD` = 1)
5. **النشاط (١٠):** «أب IAi Dd × أم IAIB dd: A⁺ ٢٥٪، A⁻ ٢٥٪، AB⁺ و AB⁻ و B⁺ و B⁻ ١٢٫٥٪ لكل منها.» (`fA` = 1,
   `mA` = 4, `fD` = 1, `mD` = 2)
6. **نقل الدم:** «انقل دم فصيلة AB إلى شخص فصيلته A: تتفاعل الأجسام المضادة b مع مولد الإلصاق B فتتخثر الخلايا. لهذا لا
   يجوز للأب AB أن يسعف أبناءه من الفصيلة A أو B (تقويم الوحدة، س١٦).» (`view` = 1, `donor` = 2, `recv` = 0)

---

## 3. `scenes/u4-linkage-crossover.json`: «الارتباط والعبور في ذبابة الفاكهة»

* **Lesson / page:** u4l4, PDF **123** (printed ١٢٧), placed after the questions on crossing over (after Figure
  ٢١). It covers Figures (١٩), (٢٠) and (٢١), PDF 121–123.
* **Idea:** the student sees *why* linked genes give 1 : 1 instead of 1 : 1 : 1 : 1, and how crossing over makes
  the 17 % of new combinations in Morgan's experiment.

### Objects

* **Homologous pair in meiosis I:** four chromatids as `tube`s (length 5, radius 0.15). Two pink sister
  chromatids carry **A** (grey body) at height `yA` and **B** (long wings) at height `yB`. Two green sister
  chromatids carry **a** (black body) and **b** (short wings). Each pair of sisters is joined at a centromere
  (`sphere` r = 0.2). Locus bands and labels follow the shared conventions.
* **Chiasma:** when a crossover happens, an inner pink and an inner green chromatid bend towards each other at a
  point between the two loci (a `curve` with a bump driven by `t`). After the exchange, the part of each chromatid
  beyond the chiasma takes the other colour (colour `{mix: [pink, green], t: step(yc, u)}` along the tube's `u`), as
  in Fig. 21.
* **Gametes:** after the animation, four single-chromatid gametes (`sphere` r = 0.6, each with its chromatid)
  move out. They are labelled AB, ab (parental) and Ab, aB (recombinant).
* **Test-cross offspring bars:** a `plot`, or four `box` bars with fly icons above them. Grey-long (AB)(ab) and
  black-short (ab)(ab) are parental. Grey-short (Ab)(ab) and black-long (aB)(ab) are new (A = grey, B = long, as in the parents; Fig. 20 prints
  these two phenotype labels swapped, so build the flies from the alleles, not from the printed labels). Each fly is a body
  `sphere` (grey `#9E9E9E` or black `#212121`) with two wing `plane`s (long or short).
* **Comparison ghost bars:** thin outlined bars at 25 % each, showing what independent assortment would give.

### Parameters

| id | label | range | default |
|---|---|---|---|
| `r` | نسبة العبور (التراكيب الجديدة) | 0 – 50 %, step 1 | 0 |
| `sex` | الفرد الهجين المختبَر | choice: «ذكر (لا يحدث عبور)» (0), «أنثى» (1) | 0 |
| `dist` | المسافة بين الجينين على الكروموسوم | 0.5 – 4 (scene units) | 2 |
| `indep` | الجينان على كروموسومين مختلفين | toggle | 0 |

`r` is forced to 0 when `sex` = 0 (complete linkage in the Drosophila male) and to 50 when `indep` = 1. Otherwise
the default is `r = clamp(8.5*dist, 0, 50)`, so `dist` = 2 gives 17 %, Morgan's value. The student can also set
`r` directly.

### Rules and formulas

* Gametes of the hybrid (AB)(ab): AB = ab = (100 − r)/2 %; Ab = aB = r/2 %.
* The test-cross partner (ab)(ab) gives only ab, so offspring phenotypes have the same percentages as the hybrid's
  gametes.
* Parental types = 100 − r; new types = r. With r = 50 the result equals independent assortment, 1 : 1 : 1 : 1.
* The crossover animation plays with probability r/50 per meiosis cycle (`rand(cycle)` < r/50). This shows that
  only *some* meioses have a chiasma between the two loci.

### Readouts

% parental types, % new types, the four phenotype percentages, and the expected percentages under independent
assortment (25 % each).

### Guided tour (Arabic)

1. **الارتباط التام (الشكل ١٩):** «ذكر ذبابة فاكهة هجين (AB)(ab) في تلقيح اختباري مع أنثى (ab)(ab): لا يحدث عبور، فلا
   ينتج إلا مشيجان AB و ab، والأبناء ٥٠٪ رمادية طويلة الأجنحة و٥٠٪ سوداء قصيرة الأجنحة (١ : ١).» (`sex` = 0)
2. **مقارنة بقانون التوزيع الحر:** «لو كان الجينان على كروموسومين مختلفين لظهرت أربعة أشكال بنسبة ٢٥٪ لكل منها
   (١ : ١ : ١ : ١). قارن الأعمدة.» (`indep` = 1)
3. **مثال الكتاب: الارتباط غير التام (الشكل ٢٠):** «أنثى هجينة (AB)(ab) × ذكر (ab)(ab): يحدث العبور في بعض الخلايا،
   فتظهر تراكيب أبوية بنسبة ٨٣٪ وتراكيب جديدة (سوداء طويلة الأجنحة، رمادية قصيرة الأجنحة) بنسبة ١٧٪.» (`sex` = 1,
   `r` = 17)
4. **كيف يحدث العبور (الشكل ٢١):** «يلتف كروماتيدان غير شقيقين أحدهما حول الآخر، ثم تتبادل القطعتان مواقعهما فتنتقل
   الجينات إلى الكروموسوم المقابل.» (slow motion, highlight the chiasma)
5. **المسافة بين الجينين (إضافة توضيحية):** «كلما تباعد الجينان على الكروموسوم زادت فرصة حدوث العبور بينهما وزادت نسبة
   التراكيب الجديدة، حتى تقترب من ٥٠٪.» (animate `dist` from 0.5 to 4). This step is an added explanation
   that the book does not state; label it «إضافة» in the scene text.

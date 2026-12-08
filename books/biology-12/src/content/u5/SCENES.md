# Unit 5 (الوراثة الجزيئية): 3D scene proposals

The unit is about molecules that students cannot see: the DNA double helix, its replication, transcription to
mRNA, and translation on the ribosome. The book's figures (Figs. 1, 3, 4, 6, 8) are flat and crowded. Four scenes
are proposed. A `scene3d` placeholder for each is already in the lesson files at the place given below.

Shared conventions for all four scenes:

* **Base colours** (one colour per base everywhere in the unit):
  * A `#2E9E4F` (green)
  * T `#D63B3B` (red)
  * G `#F2B705` (yellow)
  * C `#2F6FD6` (blue)
  * U `#9B59B6` (purple, RNA only)
* **Backbone colours:**
  * DNA sugar–phosphate backbone `#8FA3B8`
  * newly built DNA strand `#F4D35E` (yellow, as in Fig. 4 of the book)
  * mRNA `#E0458A` (magenta, as in Fig. 6)
  * tRNA `#2E8B57`
  * ribosome large subunit `#C98A3C`, small subunit `#E8C36A`, both 60 % opaque so the inside stays visible
* **Base geometry:** each base is a flat `box` (0.45 × 0.12 × 0.25) with a `text` label (the letter, size 0.9)
  on it. A base pair is two boxes meeting in the middle of the ladder.
* **Hydrogen bonds:** short dashed `rod`s between paired bases (radius 0.015, colour `#FFFFFF`). There are
  **2** for A–T and A–U, and **3** for C–G (use `rod` `order` 2 or 3). This is the rule on page 129.
* **Helix geometry** (B-DNA, simplified):
  * one base pair per `i`
  * rise 0.34 per pair
  * twist 36° per pair (10 pairs per turn)
  * radius 1
  * strand 1 at angle θᵢ = i·0.628, strand 2 at θᵢ + 2.4 rad, so the minor and major grooves can be seen
* **Sequences** are typed into a text param (`seq`, upper-case letters only, other characters ignored, max 24).
  Default values are taken from the book's figures so that a tour step reproduces each figure.
* Labels are Arabic with the book's Latin terms in parentheses: «منشأ التضاعف (Origin of Replication)».

---

## 1. `scenes/u5-dna-double-helix.json`: «ابنِ حلزون DNA المزدوج»

* **Lesson / page:** u5l1, PDF **129** (printed ١٣٣). The placeholder is right after Fig. 1 «جزء من شريط DNA
  المزدوج».
* **Idea:** Fig. 1 crowds P, S, the bases and the hydrogen bonds into one drawing. In the scene the student:
  * takes one nucleotide apart into its three parts (phosphate, sugar, base), as listed on page 129
  * builds a strand
  * sees the second strand appear with the complementary bases
  * counts the hydrogen bonds

### Objects

* **Nucleotide (exploded view, stage 1).** Three objects at the origin, each with its `info` text:
  * a `sphere` (r 0.25, `#F39C12`) labelled «مجموعة فوسفات»
  * a pentagon prism for the sugar: `cylinder` with 5 radial segments, r 0.3, h 0.12, `#8FA3B8`, labelled «سكر
    الرايبوز منقوص الأكسجين»
  * a base `box` labelled «قاعدة نيتروجينية»

  Param `explode` (0–1) moves them apart along x by `explode·0.8`.
* **Strand 1.** A `repeat` over `i = 0 … len(seq)−1`:
  * a phosphate `sphere` and a sugar prism at (cos θᵢ, 0.34·i, sin θᵢ)
  * the base `box` pointing to the axis
  * a `rod` from each sugar to the next phosphate makes the backbone
* **Strand 2.** The same repeat at angle θᵢ + 2.4, carrying `comp(seq[i])` (A↔T, C↔G). Its visibility follows
  param `pair` (0 = hidden, 1 = shown). When it appears, the pairs fade in one by one: pair `i` becomes visible
  at t = 0.15·i after `pair` is switched on.
* **Hydrogen bonds.** Between the bases of each pair, `order` 2 for A–T and 3 for C–G. They are visible when
  `pair` = 1.
* **Ladder mode.** Param `twist` (0–1) multiplies the angle step 0.628. With `twist` = 0 the molecule is a flat
  ladder (the «درجات السلم» of the book); with 1 it is the double helix.
* **Text tags** that follow their objects: «شريط DNA المزدوج», «رابطة هيدروجينية», «نيوكليوتيدة» (a translucent
  `box` around one sugar + phosphate + base).

### Params

| name | type | range / values | default |
|---|---|---|---|
| `seq` | text | A, T, G, C letters | `TGCGGATGCG` |
| `explode` | slider | 0 – 1 | 0 |
| `pair` | toggle | 0 / 1 | 0 |
| `twist` | slider | 0 – 1 | 1 |
| `showHbonds` | toggle | 0 / 1 | 1 |

### Readouts

* Number of base pairs: `len(seq)`.
* Number of A–T pairs and of C–G pairs.
* Total hydrogen bonds: `2·nAT + 3·nCG`.
* Percentages: %A = %T and %G = %C (computed over both strands). This shows the pairing rule.
* The complementary strand written as text: «الشريط المقابل: ACGCCTACGC».

### Guided tour (Arabic)

1. «النيوكليوتيدة هي وحدة بناء DNA. حرّك منزلق التفكيك لترى أجزاءها الثلاثة: مجموعة فوسفات، وسكر الرايبوز منقوص
   الأكسجين، وقاعدة نيتروجينية.» (`explode` = 1, `pair` = 0)
2. «تتصل النيوكليوتيدات بعضها ببعض عن طريق السكر والفوسفات فتكوّن شريطاً واحداً، وتبرز القواعد إلى الداخل.»
   (`explode` = 0, `twist` = 0)
3. «شغّل الشريط الثاني: كل قاعدة تقابلها قاعدتها المكملة؛ A مع T برابطتين هيدروجينيتين، و C مع G بثلاث روابط،
   تماماً كما في الشكل (١).» (`pair` = 1)
4. «هذا هو تمرين الكتاب في الصورة: جزء فيه ٦ أزواج C–G و ٤ أزواج A–T. عدّ الروابط الهيدروجينية في القراءة
   الحية: (٦ × ٣) + (٤ × ٢) = ٢٦ رابطة.» (`seq` = `CGCGCGATAT`)
5. «أدر الحلزون بالمنزلق: هكذا وصف واطسون وكريك حمض DNA بأنه سلم حلزوني مزدوج.» (`twist` from 0 to 1 over 3 s)

---

## 2. `scenes/u5-dna-replication.json`: «تضاعف DNA خطوة بخطوة»

* **Lesson / page:** u5l1, PDF **131** (printed ١٣٥). The placeholder is right after النشاط (١), below Fig. 4.
* **Idea:** Figs. 3 and 4 show still pictures of a "replication bubble". Students do not see the following:
  * that the bubble grows in **both** directions from the origin
  * that there are **many** origins
  * that each new molecule keeps one old strand

  The scene animates steps ١–٣ of page 130–131 and answers النشاط (١) visually.

### Objects

* **A straight (untwisted) DNA ladder** of 40 pairs along x, from x = −8 to x = 8.
  * The two strands are blue backbones (`#8FA3B8`, as the book's blue).
  * The helix is drawn untwisted so the fork is easy to see; param `twist` re-twists the parts that are not
    being copied, for realism.
* **Origins of replication.** Param `origins` (1–3) places 1, 2 or 3 origins at evenly spaced x positions. Each
  origin has:
  * a small red `cone` marker
  * the label «منشأ التضاعف (Origin of Replication)»
* **Helicase.** At each fork there is a `torus` (r 0.35, tube 0.1, `#E67E22`) labelled «هيليكيسيز (Helicases)».
  * Two helicases leave every origin in opposite directions at speed `v` (pairs per second).
  * Between them the two parental strands separate vertically by ±0.8, which forms the bubble.
  * The hydrogen-bond rods in the bubble disappear.
* **DNA polymerase.** A `sphere` (r 0.3, `#16A085`) labelled «أنزيم بلمرة DNA» follows each helicase. Behind it,
  new bases (yellow backbone `#F4D35E`) snap onto each parental strand with the complementary letter, and
  hydrogen bonds re-form.
* **End state.** When neighbouring bubbles meet, the molecule splits into two complete ladders that move apart in
  y. Each ladder has:
  * one blue strand (old) and one yellow strand (new)
  * the label «جزيء DNA جديد: شريط أصلي + شريط جديد»

### Params

| name | type | range / values | default |
|---|---|---|---|
| `seq` | text | A, T, G, C (top strand, repeated to fill 40 pairs) | `GATCCCAGTA` |
| `origins` | stepper | 1 – 3 | 1 |
| `v` | slider | 1 – 6 pairs/s | 2 |
| `play` | toggle | 0 / 1 | 0 |
| `twist` | toggle | 0 / 1 | 0 |

### Readouts

* Time since start (s).
* Pairs copied so far and percentage of the molecule done: `copied/40·100 %`.
* Time to finish with the current number of origins: `40 / (2·v·origins)` seconds. This shows why many origins
  speed up the copying.
* The sequence of the new strand under each old strand, for example «القالب: GATCCC… / الجديد: CTAGGG…».

### Guided tour (Arabic)

1. «في البداية تنفصل الروابط الهيدروجينية عند نقطة تسمى منشأ التضاعف بفعل أنزيمات الهيليكيسيز (الشكل ٣ أ).»
   (`origins` = 1, `play` = 1 for 2 s, then pause)
2. «لاحظ أن التضاعف يستمر في اتجاهين متضادين من نقطة المنشأ، فتتسع منطقة التضاعف كما في الشكل (٣ ب).»
3. «يعمل كل شريط أصلي (أزرق) قالباً يبني عليه أنزيم البلمرة شريطاً جديداً (أصفر): يقابل كل A القاعدة T، وكل
   G القاعدة C.» (zoom on one fork)
4. «النشاط (١) من الكتاب: قارن الشريط الجديد بالشريط الأصلي الآخر. ستجد أنهما متطابقان.» (readout highlights
   the two equal sequences)
5. «زد عدد نقاط المنشأ إلى ٣ وراقب زمن التضاعف في القراءة الحية: الجزيء الطويل يتضاعف من مئات بل آلاف النقاط
   في وقت واحد.» (`origins` = 3)

---

## 3. `scenes/u5-transcription.json`: «نسخ حمض RNA الراسل»

* **Lesson / page:** u5l3, PDF **133** (printed ١٣٧). The placeholder is right after Fig. 6 «نسخ حمض RNA الراسل».
* **Idea:** The book asks the student (page 133) to compare the RNA strand with the inactive DNA strand. In the
  scene the student watches the enzyme open a short gene and build mRNA on the **active** strand. The student
  then sees the two sequences side by side: they are the same except that U replaces T.

### Objects

* **DNA double helix** of 24 pairs along x, drawn as in scene 1.
  * The active strand (lower, label «شريط DNA الفعال») and the inactive strand (upper, label «شريط DNA غير
    الفعال») have slightly different backbone tints so they can be told apart.
* **The enzyme.** A translucent blue `box` (1.6 × 1.4 × 1.4, `#00A0E0`, 40 % opaque) labelled «الأنزيم المحفز
  لاستنساخ RNA». It moves along x at speed `v`. Inside it, 8 pairs are unwound and separated by ±0.7, and behind
  it the helix closes again.
* **mRNA strand.**
  * A magenta `tube` grows from the enzyme. Each new RNA base `box` is the complement of the active-strand base
    under it: A→U, T→A, G→C, C→G. U is purple.
  * The finished part of the mRNA peels away from the DNA (curving up and out, as in Fig. 6), and its free end
    shows the letters.
* **Comparison panel.** A `text` panel above the scene, in a monospace layout:
  * «غير الفعال: T G C G G A T G C G …»
  * «RNA       : U G C G G A U G C G …»

  Matching letters are shown in grey. Each T/U position is highlighted in purple.

### Params

| name | type | range / values | default |
|---|---|---|---|
| `seq` | text | inactive (coding) strand, A/T/G/C | `TGCGGATGCGATCAGAG` (read from Fig. 6) |
| `v` | slider | 0.5 – 4 bases/s | 1.5 |
| `play` | toggle | 0 / 1 | 0 |
| `showCompare` | toggle | 0 / 1 | 1 |

### Readouts

* Bases transcribed so far.
* The active-strand sequence, the mRNA sequence and the inactive-strand sequence.
* Count of U in the mRNA = count of T in the inactive strand.

### Guided tour (Arabic)

1. «يرتبط الأنزيم المحفز بالجين فيفصل شريطي DNA في منطقة صغيرة فقط.» (`play` = 1 for 2 s)
2. «يُبنى حمض RNA الراسل مكملاً للشريط الفعال: يقابل A القاعدة U، ويقابل T القاعدة A، ويقابل G القاعدة C، ويقابل
   C القاعدة G.»
3. «هذا هو الشكل (٦) من الكتاب: تسلسل الشريط غير الفعال TGCGGATGCG، وتسلسل RNA المستنسخ UGCGGAUGCG. قارن بينهما
   في اللوحة: ماذا تلاحظ؟» (`seq` from Fig. 6, `showCompare` = 1)
4. «التسلسل متطابق، إلا أن اليوراسيل (U) يحل محل الثايمين (T). ويخرج mRNA بعد ذلك من النواة إلى السيتوبلازم.»
   (the finished mRNA floats off to the right)

---

## 4. `scenes/u5-translation.json`: «الرايبوسوم يترجم الشفرة»

* **Lesson / page:** u5l4, PDF **136** (printed ١٤٠). The placeholder is after step ٦ and the paragraph that
  follows it, right after the added note.
* **Idea:** Fig. 8 shows six numbered stages in one crowded picture. In the scene the six steps run one after
  another:
  * an amino acid is loaded onto its tRNA with ATP
  * the ribosome assembles at AUG
  * the ribosome moves one codon at a time (الاستطالة)
  * the ribosome stops at a stop codon and the protein is released

  The codon dictionary of Fig. 7 drives the scene, so every mRNA the student types gives the correct amino-acid
  chain.

### Objects

* **mRNA.** A magenta `tube` along x with base `box`es on top. It is grouped in codons of three; each codon has a
  thin bracket and a `text` with the codon.
* **Ribosome.**
  * The small subunit is a flattened ellipsoid `surface` (3 × 1 × 1.6) under the mRNA.
  * The large subunit is a larger ellipsoid (3.2 × 2 × 2) above it.
  * Labels: «الجزء الأصغر من الرايبوسوم» and «الجزء الأكبر من الرايبوسوم».
  * It has two slots one codon apart. The ribosome moves along the mRNA by one codon per step.
* **tRNA molecules.**
  * Each is a green `cylinder` (r 0.35, h 1.6) with three anticodon bases at its foot (complement of the codon,
    labelled «قارئ الشفرة») and an amino-acid shape on its top.
  * Amino acids are shapes (sphere, cube, pentagon prism, hexagon prism, diamond) in different colours, with the
    three-letter abbreviation from Fig. 7 (Met, Phe, Gly …).
* **Charging station (step ٢).** At the left, an amino acid and an empty tRNA meet with an enzyme `sphere`
  («أنزيم») and a small `ATP` `text` that fades as the bond forms.
* **Polypeptide chain.** Amino acids joined by `rod`s. The chain grows from the large subunit, and a peptide bond
  forms each step. At the end it folds into a loose ball («سلسلة عديد الببتيد (جزيء البروتين)») and floats away
  (step ٦).
* **Genetic-code table.** A small panel listing the 64 codons as in Fig. 7. The codon being read is highlighted.

### Rules

* The ribosome first finds the first `AUG` in `seq` («بداية الشفرة»). Reading is in frame from there.
* Each step:
  * a tRNA whose anticodon is the complement of the codon in the second slot enters and adds its amino acid to the
    chain
  * the ribosome then shifts one codon («بمعدل حركة واحدة لكل شفرة وراثية»)
* At UAA, UAG or UGA no tRNA enters: the subunits separate and the chain is released («توقف قراءة الشفرة»).
* If no AUG is found, show «لا توجد شفرة بدء».

### Params

| name | type | range / values | default |
|---|---|---|---|
| `seq` | text | mRNA letters A/U/G/C (T is converted to U) | `AUGUUUGGCGACUAG` |
| `speed` | slider | 0.3 – 2 codons/s | 0.7 |
| `play` | toggle | 0 / 1 | 0 |
| `step` | button | advances one stage | – |
| `showTable` | toggle | 0 / 1 | 1 |

### Readouts

* Current stage (١ … ٦) with its sentence from the book.
* Codon being read and its anticodon.
* Amino-acid chain so far, for example «Met – Phe – Gly – Asp».
* Number of amino acids and number of codons read. For a coding region of `n` bases from AUG to the stop codon:
  amino acids = `n/3 − 1`.

### Guided tour (Arabic)

1. «يُنسخ RNA الراسل في النواة ثم ينتقل إلى السيتوبلازم، وهناك يرتبط كل حمض أميني بحمض RNA ناقل خاص به بمساعدة
   أنزيم وطاقة من ATP.» (stage ١–٢)
2. «يلتقي RNA الراسل مع أول RNA ناقل ووحدتي الرايبوسوم عند بداية الشفرة AUG، وقارئ الشفرة عليه UAC كما في
   الشكل (٨).» (stage ٣)
3. «الاستطالة: في كل خطوة يدخل RNA ناقل جديد ويضيف حمضاً أمينياً، ويتحرك RNA الراسل شفرة واحدة خلال الرايبوسوم.»
   (`play` = 1)
4. «هذا هو الشكل (٨) من الكتاب: بعد الشفرة GAC يأتي UAG وهي إشارة قف، فينتهي بناء السلسلة ويتحرر البروتين.»
   (default `seq`)
5. «جرّب بنفسك: اكتب AUGUUUGGCUAA وتوقع الناتج قبل التشغيل. باستخدام قاموس الشكل (٧) الناتج Met – Phe – Gly ثم
   يتوقف البناء.»

---

## Not proposed

* **DNA fingerprint (Fig. 9, page 137).** A gel with bands is a flat 2D picture, and 3D adds little. A simple 2D
  band-matching exercise would be better in a later version of the app.
* **Gene therapy (Fig. 10, page 138).** The flow chart is already clear in 2D.

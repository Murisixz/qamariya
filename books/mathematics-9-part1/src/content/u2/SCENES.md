# Unit 2 «تحليل المقادير الجبرية»: 3D scene proposals

There are four scenes. Each one has a `scene3d` placeholder in the lesson JSON (`origin: added`).

All four use area and volume models. The flat ones (1–3) lie in the x–y plane at z = 0. They are seen by
an orthographic camera looking down −z (`camera: {type: "orthographic", position: [0, 0, 20], target:
[0, 0, 0]}`, `autoRotate` false). Scene 4 is a real 3D solid with a perspective camera.

Common colours, matching "algebra tiles":
- س² tiles: `#1E88E5` (blue);
- س-strips (س × ١, or س × ب): `#43A047` (green);
- unit squares / constant tiles: `#FB8C00` (orange);
- the piece that is added or removed (the "missing corner", the cut-out cube): `#E53935` (red);
- outlines: `#263238`, width 2;
- text: `#263238`;
- background: `#FAFAFA`.

Tiles are `box` objects with depth 0.05 and a slightly darker outline drawn as a closed `line`. Labels are
`text` objects (size 1.1–1.3) that use Arabic letters and Arabic-Indic digits, as in the book (س ، ص ، أ ، ب).

**Parameter names.** None of the scenes use `x`, `n`, `i`, `u`, `t`, `e` as a param or var. The
variable side is called `sx` (the length shown for س), and numbers are `pa`, `pb`, `pm`, `pn`.

---

## 1. `scenes/u2-difference-of-squares.json`: the difference of two squares as areas

- **Lesson / page:** u2l1 «مراجعة», PDF p61, after the second «تدريب» (the review of أ² − ب²).
- **What it shows:**
  - A blue square of side `pa` (slider 2–6, default 5), drawn with its lower-left corner at (−3, −3).
  - A red square of side `pb` (slider 0.5 to `pa − 0.5`, default 2) in its upper-right corner. This
    is the square that is cut out.
  - The remaining L-shape is split into two green rectangles:
    - R1, of size (أ − ب) × أ, on the left;
    - R2, of size ب × (أ − ب), at the bottom right.
  - A toggle `rearrange`. When it is on, R2 rotates by 90° and slides to the top of R1 (position
    interpolated with `lerp(…, smoothstep(0,1,k))`, where `k` animates from 0 to 1 over 1.5 s). The
    two pieces then form one rectangle of size (أ + ب) × (أ − ب).
  - Side labels «أ», «ب», «أ − ب», «أ + ب» are placed along the edges and follow the sliders.
- **Readouts:**
  - «أ² − ب²» = `pa^2 - pb^2`;
  - «(أ + ب)(أ − ب)» = `(pa+pb)*(pa-pb)`;
  - both with 2 digits. They are always equal, and that is the point of the scene.
- **Guided tour:**
  1. «مربع كبير مساحته أ² ، نقتطع من ركنه مربعاً صغيراً مساحته ب² . المساحة الباقية هي أ² − ب² .»
  2. «نقسم الشكل الباقي إلى مستطيلين أخضرين.» (`rearrange` = 0)
  3. «ننقل المستطيل الصغير ونديره فيتكوّن مستطيل واحد بعداه (أ + ب) و (أ − ب) .» (`rearrange` = 1)
  4. «إذن أ² − ب² = (أ + ب)(أ − ب) . غيّر أ و ب وتأكد أن القيمتين في الأسفل متساويتان دائماً.»
  5. «تطبيق: (٦٥)² − (٢٥)² = (٦٥ + ٢٥)(٦٥ − ٢٥) = ٩٠ × ٤٠ = ٣٦٠٠ (التمرين ١٣).» (shown with
     `pa` = 6.5, `pb` = 2.5, scaled ×10 in the text)

---

## 2. `scenes/u2-algebra-tiles.json`: factorising a trinomial with algebra tiles

- **Lesson / page:** u2l2 «المقدار الثلاثي», PDF p74, after مثال (٩). The scene serves أولاً and ثانياً of
  the lesson.
- **Model:** the side length of س is shown as `sx` = 3.2 units, chosen so that it does not match any
  whole number of unit tiles. The scene has one `choice` param, `expr`, with four options taken from the
  lesson:
  1. س² + ٥س + ٦ = (س + ٢)(س + ٣) (the text before the rule box);
  2. س² + ٧س + ١٠ = (س + ٢)(س + ٥) (factor table of ١٠ in مثال ١);
  3. ٢س² + ٧س + ٦ = (٢س + ٣)(س + ٢) (مثال ٥ / the scissors note);
  4. ٣س² + ٥س + ٢ = (٣س + ٢)(س + ١) (extra practice).

  For each option, `vars` give:
  - `A`: the number of blue tiles;
  - `p`, `q`: the unit parts of the two factors;
  - `ra`, `rb`: the س-coefficients of the factors.

  The rectangle has width `ra*sx + p` and height `rb*sx + q`.
- **What it shows:**
  - A tile "tray" on the left holds the loose tiles: `A` blue squares, the green strips (the middle
    coefficient) and the orange units (the constant).
  - A toggle `build` moves the tiles into the rectangle (animated as in scene 1):
    - the blue squares go to the top-left block;
    - the green strips go along the right side and the bottom;
    - the orange units fill the bottom-right block.
  - When the rectangle is built, two bracket-lines with labels show its sides, for example «س + ٢» and
    «س + ٣».
  - A second toggle, `split`, shows the middle-term split of the book's method. The green strips are
    coloured in two shades, for example ٤س and ٣س in ٢س² + ٤س + ٣س + ٦. This matches the
    «٢ × ٦ = ١٢ = ٤ × ٣» observation of the تدريب on PDF 68.
- **Readouts:**
  - «حاصل ضرب العددين» = `p*q`;
  - «مجموعهما» = `p*rb + q*ra`, which is the middle coefficient.
- **Guided tour:**
  1. «هذه بطاقات المقدار س² + ٥س + ٦ : مربع واحد س² وخمسة شرائط س وستة مربعات صغيرة.» (`expr` = 1,
     `build` = 0)
  2. «نرتب البطاقات في مستطيل واحد. المربعات الصغيرة الستة تكوّن مستطيلاً ٢ × ٣ ، و ٢ + ٣ = ٥ .»
     (`build` = 1)
  3. «بعدا المستطيل هما العاملان: س² + ٥س + ٦ = (س + ٢)(س + ٣) .»
  4. «في المقدار غير البسيط ٢س² + ٧س + ٦ يوجد مربعان س² . نجزّئ الحد الأوسط ٧س إلى ٤س + ٣س
     لأن ٤ × ٣ = ٢ × ٦ .» (`expr` = 3, `split` = 1)
  5. «فيكون المستطيل (٢س + ٣)(س + ٢) ، وهو التحليل نفسه الذي أعطته طريقة المقص.»

---

## 3. `scenes/u2-completing-square.json`: completing the square

- **Lesson / page:** u2l3 «التحليل بإكمال المربع», PDF p81, after مثال (٨).
- **What it shows:**
  - A blue square س × س, with side `sx` = 4.
  - A green strip of size س × ب, with `pb` a slider from 1 to 4 (step 0.5, default 2).
  - The strip is cut lengthwise into two strips of width ب/٢. A toggle `fold` moves one half to the
    right side of the square and the other half to its bottom.
  - The L-shape now has a missing corner of size (ب/٢) × (ب/٢). It is drawn as a dashed red outline.
  - A toggle `fill` puts in a red tile of side `pb/2`. The full square (س + ب/٢)² is then outlined.
  - A third toggle, `subtract`, applies to the example س² + ٢س − ٨ (`pb` = 2):
    - it shows 8 orange tiles being taken away (fading out);
    - it adds the red corner and also writes «− ١» beside it;
    - the result is labelled «(س + ١)² − ٩» and then «(س + ١ − ٣)(س + ١ + ٣)».
- **Readouts:**
  - «الحد المضاف (ب/٢)²» = `(pb/2)^2`;
  - «نصف معامل س» = `pb/2`.
- **Guided tour:**
  1. «المقدار س² + ب س ليس مربعاً كاملاً: لدينا مربع س² وشريط س × ب .»
  2. «نقسم الشريط نصفين ونضعهما على جانبي المربع.» (`fold` = 1)
  3. «ينقص ركن صغير مساحته (ب/٢)² . هذا هو مربع نصف معامل س .»
  4. «بإضافته نحصل على المربع الكامل (س + ب/٢)² .» (`fill` = 1)
  5. «لتحليل س² + ٢س − ٨ نضيف ١ ونطرحه: (س + ١)² − ٩ = (س − ٢)(س + ٤) ، كما في مثال (٣).»
     (`pb` = 2, `subtract` = 1)

---

## 4. `scenes/u2-cube-decomposition.json`: the cube model of أ³ − ب³

- **Lesson / page:** u2l4 «مجموع مكعبين والفرق بينهما», PDF p86, after مثال (٢).
- **Camera:** `type: "perspective"`, `position: [9, 7, 11]`, `target: [0, 0, 0]`, `fov: 40`,
  `autoRotate: false`. Keep the solid inside the central part of the portrait view (largest edge ≤ 6
  units).
- **What it shows:**
  - A cube of edge `pa` (slider 2–5, default 4), with one corner at the origin. Its walls are drawn
    translucent (opacity 0.25).
  - A red cube of edge `pb` (slider 0.5 to `pa − 0.5`, default 1.5) sits in the far top corner and is
    removed when the toggle `remove` is on. Removing it animates the cube upward by 3 units and fading it.
  - The remaining solid is split into three boxes, each in its own colour:
    1. blue: `pa × pa × (pa − pb)`, the base slab of size أ × أ × (أ − ب);
    2. green: `pa × (pa − pb) × pb`, of size أ × (أ − ب) × ب;
    3. orange: `(pa − pb) × pb × pb`, of size (أ − ب) × ب × ب.
  - A toggle `explode` pulls the three boxes apart by 0.8 units along their own axes.
  - Edge labels «أ», «ب», «أ − ب» follow the sliders.
  - A second `choice` param, `mode`, switches between:
    - «أ³ − ب³», which is the default and described above;
    - «أ³ + ب³», which shows the big and the small cube side by side with the identity
      أ³ + ب³ = (أ + ب)(أ² − أب + ب²) written below. This one is a reminder only, with no
      decomposition.
- **Readouts:**
  - «أ³ − ب³» = `pa^3 - pb^3`;
  - «مجموع حجوم القطع الثلاث» = `pa*pa*(pa-pb) + pa*(pa-pb)*pb + (pa-pb)*pb*pb`;
  - «(أ − ب)(أ² + أب + ب²)» = `(pa-pb)*(pa^2+pa*pb+pb^2)`.
- **Guided tour:**
  1. «مكعب حرفه أ حجمه أ³ . نقتطع من ركنه مكعباً صغيراً حرفه ب .» (`remove` = 0)
  2. «الحجم الباقي هو أ³ − ب³ .» (`remove` = 1)
  3. «نفكك الجزء الباقي إلى ثلاث قطع على شكل متوازي مستطيلات، لكل منها بُعد يساوي (أ − ب) .»
     (`explode` = 1)
  4. «حجومها: أ² (أ − ب) و أب (أ − ب) و ب² (أ − ب) . نخرج العامل المشترك (أ − ب) فنحصل على
     (أ − ب)(أ² + أب + ب²) .»
  5. «قارن الأرقام في الأسفل: القيم الثلاث متساوية دائماً، مهما غيّرت أ و ب .»

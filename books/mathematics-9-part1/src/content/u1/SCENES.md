# Unit 1 «المجموعات والعلاقات»: 3D scene proposals

Five scenes; each has a `scene3d` placeholder in the lesson JSON (`origin: added`). They are flat
diagrams laid out in the x–y plane (z = 0) and seen by an orthographic camera looking down −z
(`camera: {type: "orthographic", position: [0, 0, 20], target: [0, 0, 0]}`; `autoRotate` false).
Common colours:
- universal set ش `#ECEFF1` with border `#607D8B`;
- set س `#1E88E5` (blue) and set ص `#43A047` (green), fill opacity 0.18;
- shaded region / highlight `#FFB300` (amber);
- arrows `#00ACC1` (cyan, as in the book's arrow diagrams);
- «yes» `#2E7D32` and «no» `#C62828`;
- text `#263238`; background `#FAFAFA`.

Arabic labels use `text` objects (size 1.1–1.4). Digits are Arabic-Indic, as in the book.

---

## 1. `scenes/u1-venn-operations.json`: operations on sets with Venn diagrams

- **Lesson / page:** u1l2 «مجموعة الفرق والمجموعة المتممة», PDF p16. Placed after the law box
  (قانونا دي مورجان) that follows the نشاط.
- **What it shows:**
  - A rectangle ش: a `plane` with size [9, 5.6], plus a closed `line` for its border and a label «ش»
    in the top-left corner.
  - Two overlapping circles for س and ص. Each is a `disc` of radius 1.9 at (−1.1, 0) and (1.1, 0),
    with a closed `curve` border and a label «س» or «ص» above it.
  - The elements of the book's نشاط: ش = {١ ، ٢ ، ٣ ، ٤ ، ٥ ، ٦}, س = {١ ، ٢ ، ٣}, ص = {٣ ، ٤ ، ٥}.
    Each element is a small `sphere` (r 0.09) with a `text` label at a fixed place:
    - ١ at (−2.2, 0.5) and ٢ at (−2.1, −0.6): in س only;
    - ٣ at (0, 0): in both sets;
    - ٤ at (2.1, 0.5) and ٥ at (2.2, −0.6): in ص only;
    - ٦ at (3.6, −2.0): outside both.
  - The **shaded region** is drawn as `particles`: count 4800, a 80 × 60 grid over the rectangle.
    Each particle's position is `x = −4.5 + 9*fract(i/80)`, `y = −2.8 + 5.6*floor(i/80)/59`, and
    `z = R(x,y) ? 0.01 : −50`, so particles outside the chosen region are pushed out of view
    (shape `dot`, size 0.06, colour amber).
  - When an element lies in the result, its sphere becomes amber and slightly larger:
    `scale: "1 + 0.6*in_k"`.
- **Region rule (vars):**
  - `inS = hypot(x+1.1, y) < 1.9` and `inP = hypot(x−1.1, y) < 1.9`; these are evaluated inside the
    particle expression, so write them inline with the particle's own `x` and `y`.
  - `op` is a `choice`. `R` per `op`:
    - 1 س ∩ ص → `inS && inP`;
    - 2 س ∪ ص → `inS || inP`;
    - 3 س / ص → `inS && !inP`;
    - 4 ص / س → `inP && !inS`;
    - 5 س' → `!inS`;
    - 6 ص' → `!inP`;
    - 7 (س ∪ ص)' → `!(inS || inP)`;
    - 8 س' ∩ ص' → `!inS && !inP`;
    - 9 (س ∩ ص)' → `!(inS && inP)`;
    - 10 س' ∪ ص' → `!inS || !inP`.
  - The element flags `in_k` use the fixed memberships of each element in the same way.
- **Params:**
  - `op`: `type: choice`, the ten options above, with labels written in math, e.g. «$س / ص$»;
  - `compare`: toggle «قارن بالطرف الآخر من قانون دي مورجان». When it is on, a second, translucent
    copy of the diagram is shown at y − 6.2, holding the other side of the law. For op 7 it shows
    op 8; for op 9 it shows op 10; and the reverse.
- **Readouts:**
  - «عدد عناصر الناتج» (the sum of `in_k`);
  - one readout per element, «٣ ∈ الناتج؟», giving 1 or 0 (`visible` only when `compare` is off,
    so the panel stays short);
  - a `text` object under the diagram that spells the result set for each `op` as a fixed string
    chosen with `visible`, e.g. «$س / ص = \{١ ، ٢\}$».
- **Guided tour (Arabic):**
  1. «هذه المجموعة الشاملة ش = {١ ، ٢ ، ٣ ، ٤ ، ٥ ، ٦} وفيها س = {١ ، ٢ ، ٣} و ص = {٣ ، ٤ ، ٥} من
     النشاط. العنصر ٣ في المنطقة المشتركة.» (`op` = 1)
  2. «الفرق س / ص: عناصر س التي لا تنتمي إلى ص، أي {١ ، ٢}. لاحظ أن ص / س = {٤ ، ٥} مختلفة عنها.»
     (`op` = 3, then 4)
  3. «المتممة س' = ش / س = {٤ ، ٥ ، ٦}: كل ما في المستطيل خارج دائرة س.» (`op` = 5)
  4. «قانون دي مورجان (١): ظلّل (س ∪ ص)' ثم قارنها بـ س' ∩ ص'. كلتاهما {٦}.» (`op` = 7,
     `compare` = 1)
  5. «وقانون (٢): (س ∩ ص)' = س' ∪ ص' = {١ ، ٢ ، ٤ ، ٥ ، ٦}، كما وجدت في (ح) و(و) من النشاط.»
     (`op` = 9, `compare` = 1)

---

## 2. `scenes/u1-relation-properties.json`: reflexive, symmetric and transitive relations

- **Lesson / page:** u1l3 «العلاقة المتعدية», PDF p21. Placed after the definition box of the
  transitive relation.
- **What it shows:** an arrow diagram on a set of three elements, as in the book's figures.
  - **Points.** Three black `sphere`s (r 0.12) at P1 = (−3, 0), P2 = (0, 0) and P3 = (3, 0). Their
    labels depend on the `labels` choice: either ١ ، ٢ ، ٣, or ٧ ، ٤ ، ٢ for example (٢).
  - **Arrows between different points.** Each ordered pair (a, b) with a ≠ b is a `curve`: a circular
    arc from Pa to Pb that bulges up when a < b and down when a > b, so that (a, b) and (b, a) are
    two separate arcs, as in the book. Its arrowhead is a `cone` (r 0.12, h 0.3) placed at the
    middle of the arc and pointing along it.
  - **Loops.** Each pair (a, a) is a small `torus` (radius 0.35, tube 0.02) sitting just above the
    point, with a small cone for its arrowhead.
  - Every arc and loop has `visible: "pab"`, where `pab` is its toggle.
  - **Indicators.** Three indicator `sphere`s (r 0.25) at the bottom, labelled «انعكاسية»,
    «متناظرة» and «متعدية». Their colour is `{mix: ["#C62828", "#2E7D32"], t: "refl"}` (and the same
    with `sym` or `trans`).
  - **Counterexample.** When `trans` = 0, the two arcs of the first pair that breaks transitivity
    glow (emissive), and a dashed `line` shows the missing «short-cut» arc in red.
- **Params:** nine toggles `p11 p12 p13 p21 p22 p23 p31 p32 p33`. Their labels are written with the
  current element names, e.g. «(١ ، ٢)». Then `labels`: `type: choice` with «{١ ، ٢ ، ٣}» or
  «{٧ ، ٤ ، ٢}».
- **Vars:**
  - `refl = p11*p22*p33`;
  - `sym = (p12==p21)*(p13==p31)*(p23==p32)`;
  - `trans` = the product, over all 27 triples (a, b, c), of `(1 − pab*pbc*(1 − pac))`. Write it
    out in full; each factor is 0 exactly when (a, b) and (b, c) are in the relation and (a, c) is
    not;
  - `count` = the sum of the nine toggles.
- **Readouts:**
  - «عدد الأزواج المرتبة» (`count`);
  - «انعكاسية؟», «متناظرة؟» and «متعدية؟», each 1 = نعم, 0 = لا;
  - «تكافؤ؟» = `refl*sym*trans`, which links forward to the next lesson.
- **Guided tour (Arabic):**
  1. «كل سهم زوج مرتب. شغّل الحلقات الثلاث: كل عنصر مرتبط بنفسه، فالعلاقة انعكاسية.» (only `p11`,
     `p22` and `p33` = 1)
  2. «مثال (٢) من الكتاب: علاقة «أكبر من» على ص = {٧ ، ٤ ، ٢} هي {(٧ ، ٤) ، (٤ ، ٢) ، (٧ ، ٢)}. ليست
     انعكاسية ولا متناظرة، لكن الزوجين (٧ ، ٤) و(٤ ، ٢) معهما (٧ ، ٢)، فهي متعدية.»
     (`labels` = ٧ ، ٤ ، ٢; `p12` = `p23` = `p13` = 1, the rest 0)
  3. «أطفئ السهم (٧ ، ٢): أصبح لدينا (٧ ، ٤) و(٤ ، ٢) دون (٧ ، ٢)، فالعلاقة غير متعدية. يظهر السهم
     الناقص متقطعاً.» (`p13` = 0)
  4. «مثال (٣): ع١ = {(١ ، ٢) ، (٢ ، ١) ، (١ ، ١) ، (٢ ، ٢)} متعدية ومتناظرة، لكنها ليست انعكاسية
     على {١ ، ٢ ، ٣} لأن (٣ ، ٣) غير موجود.» (`labels` = ١ ، ٢ ، ٣; `p12` = `p21` = `p11` = `p22` = 1)
  5. «جرّب: (١ ، ٢) و(٢ ، ١) وحدهما. لماذا لا تكون العلاقة متعدية؟ لأن (١ ، ١) يجب أن يكون فيها.»
     (`p12` = `p21` = 1 only)

---

## 3. `scenes/u1-mapping-machine.json`: when is a relation a mapping?

- **Lesson / page:** u1l5 «التطبيق», PDF p35. Placed after the definition box of the mapping.
- **What it shows:** the book's two-box arrow diagram.
  - **Boxes.** Two tall rectangles: a closed `line`, 1.6 wide and 4.4 tall, at x = +2.5 for the
    domain س (on the right, as in the book) and at x = −2.5 for the codomain ص. They carry the
    labels «س (المجال)» and «ص (المجال المقابل)».
  - **Domain elements.** Spheres at y = 1.4, 0, −1.4, labelled أ ، ب ، جـ.
  - **Codomain elements.** Spheres at y = 1.65, 0.55, −0.55, −1.65, labelled ٣ ، ٤ ، ٥ ، ٦.
  - **Arrows.** Each arrow is an `arrow` object from a domain point to the chosen codomain point
    (cyan, `headSize` 0.18). The arrow of أ is hidden when `imgA` = 0, and likewise for ب and جـ.
    One extra arrow goes from ب to ٥ and is visible when `extraB` = 1.
  - **Range.** Elements of the range are drawn amber; the other codomain elements stay grey.
  - **Verdict.** A large `text` at the top reads «تطبيق ✓» or «ليست تطبيقاً ✗». It is shown with
    `visible` on `isMap`, and a second text gives the reason: «عنصر بلا صورة» or «عنصر له صورتان».
  - **Rule mode.** In `mode` = 2 the boxes show ك = {١ ، ٢ ، ٣} and ل = {١ ، ٣ ، ٥ ، ٧}, with the
    arrows fixed by the rule أ ↦ ٢أ + ١.
  - **Graph panel.** A `plot` panel (size [3.2, 3.2], at (0, −4.2)) shows the same mapping as points
    on a grid. Each point is a `sphere` positioned inside the panel's frame. In mode 1 the y-labels
    are ٣–٦; in mode 2 they are ١ ، ٣ ، ٥ ، ٧.
- **Params:**
  - `mode`: choice «يدوي» (1) or «بقاعدة أ ↦ ٢أ + ١» (2);
  - `imgA`, `imgB`, `imgC`: choice «بلا سهم» (0), ٣ ، ٤ ، ٥ ، ٦ (only in mode 1);
  - `extraB`: toggle «سهم ثانٍ من ب إلى ٥».
- **Vars:**
  - `isMap = (imgA>0)*(imgB>0)*(imgC>0)*(1−extraB)` in mode 1, and 1 in mode 2;
  - `rangeCount` = the number of distinct non-zero values among `imgA`, `imgB`, `imgC`, plus the ٥ of
    `extraB` when it adds a new value. Write it with comparisons, e.g.
    `(imgA>0) + (imgB>0)*(imgB!=imgA) + …`.
- **Readouts:** «هل هو تطبيق؟» (1 or 0), «عدد عناصر المدى» (`rangeCount`), and in mode 2 «ت(٢)» = 5.
- **Guided tour (Arabic):**
  1. «الشكل (١ – ٢٢ أ): أ ← ٤ ، ب ← ٣ و ب ← ٥ ، جـ ← ٦. العنصر ب له صورتان، فالعلاقة ليست تطبيقاً.»
     (`mode` = 1, `imgA` = 4, `imgB` = 3, `extraB` = 1, `imgC` = 6)
  2. «الشكل (١ – ٢٢ ب): العنصر جـ بلا سهم، فهي أيضاً ليست تطبيقاً.» (`imgA` = 4, `imgB` = 5,
     `extraB` = 0, `imgC` = 0)
  3. «الشكل (١ – ٢٢ جـ): كل عنصر من س له سهم واحد فقط، حتى لو وصل سهمان إلى ٤. هذا تطبيق، ومداه
     {٣ ، ٤}.» (`imgA` = 3, `imgB` = 4, `imgC` = 4)
  4. «مثال (٤): ت(أ) = ٢أ + ١ من ك = {١ ، ٢ ، ٣} إلى ل = {١ ، ٣ ، ٥ ، ٧}. الصور ٣ ، ٥ ، ٧ هي المدى،
     والعدد ١ من المجال المقابل ليس صورة لأي عنصر. لاحظ النقاط في التمثيل البياني.» (`mode` = 2)

---

## 4. `scenes/u1-sqrt2-number-line.json`: placing √٢ on the number line

- **Lesson / page:** u1l6 «مجموعة الأعداد الحقيقية», PDF p45. Placed after the two construction
  steps (أولاً / ثانياً) and before the مثال.
- **What it shows:** the book's figure (١ – ٣٣), built step by step.
  - **Number line.** A number line from −3 to 3: a `line` with `cone` arrowheads at both ends. Its
    ticks are a `repeat` of 7 short lines, labelled −٣ … ٣. The point و is at 0.
  - **Right triangle.**
    - The base وأ lies along the axis, from 0 to `b`; it is a thick `rod`, blue.
    - The perpendicular أب is a `rod` from (b, 0) to (b, 1), green, with a small square marking
      the right angle.
    - The hypotenuse وب is a `rod` from (0, 0) to (b, 1), amber.
  - **Compass arc.** A `curve` with `x = side*r*cos(u)`, `y = r*sin(u)` for u from 0 to θ₀, where
    θ₀ = atan2(1, b). It is drawn only up to `sweep` (0→1), so the arc «turns» down from ب to the
    axis. `side` = 1 for the right side and −1 for the left side.
  - **Point جـ.** A red `sphere` at (side*r, 0), labelled «جـ» and with the value as text,
    e.g. «$\sqrt{٢}$».
  - **Zoom panel.** A `plot` panel above the line (x from 1.3 to 1.5) shows a magnified ruler with
    ticks every 0.01 and the marker at r. The student sees r fall between ١,٤١ and ١,٤٢.
- **Params:**
  - `b`: choice ١ (gives √٢), √٢ ≈ 1.41421 (gives √٣), ٢ (gives √٥);
  - `sweep`: slider 0–1, step 0.01, «دوران الفرجار»;
  - `side`: choice «يمين الصفر» (1) or «يسار الصفر» (−1), for −√٢.
- **Vars:** `r = sqrt(b^2 + 1)`.
- **Readouts:**
  - «|و ب|» = r, with 5 digits;
  - «مربع الطول» = r², with 4 digits (shows 2.0000, 3.0000 or 5.0000);
  - «(١,٤١)²» = 1.9881 and «(١,٤٢)²» = 2.0164, both `visible` when b = 1.
- **Guided tour (Arabic):**
  1. «نقيم العمود أب عند العدد ١ بحيث |و أ| = |أ ب| = ١ وحدة، كما في الشكل (١ – ٣٣).»
     (`b` = 1, `sweep` = 0)
  2. «طول الوتر و ب = √٢ (ستتعلم السبب في دروس الهندسة). نركّز الفرجار في و ونفتحه بطول و ب.»
     (highlight the hypotenuse)
  3. «ندوّر الفرجار حتى يقطع خط الأعداد في جـ: النقطة جـ تمثل √٢. في المكبّر تراها بين ١,٤١ و١,٤٢
     كما في التدريب: (١,٤١)² = ١,٩٨٨١ < ٢ < ٢,٠١٦٤ = (١,٤٢)².» (`sweep` = 1)
  4. «كرّر الطريقة بقاعدة طولها √٢ وعمود طوله ١: الوتر الجديد √٣.» (`b` = √2, `sweep` = 1)
  5. «ولتمثيل −√٢ ندوّر الفرجار نحو اليسار.» (`b` = 1, `side` = −1)

---

## 5. `scenes/u1-linear-mapping-graph.json`: the linear mapping ت(س) = أ س + ب

- **Lesson / page:** u1l7 «التطبيق الخطي», PDF p53. Placed after the definition box of the linear
  mapping.
- **What it shows:**
  - **Plane.** A coordinate plane from −5 to 5 on both axes: a light `grid`, axes as `line`s with
    arrowheads, and axis labels «س» and «ص».
  - **Domain ح.** The graph is a `curve`, x = u, y = a*u + b for u in [−5, 5], clipped to the
    view by `clamp`; it is a cyan line, 0.04 wide. `visible` when `dom` = 1.
  - **Domain ص or ط.** The graph is `particles`: `count` 11, at x = −5 + i (ص) or x = i (ط, i ≤ 5),
    y = a*x + b, as spheres of size 0.12. In this mode the continuous line is hidden, and a faint
    dashed line through the dots shows that they lie on one straight line.
  - **Intercepts.**
    - The y-intercept (0, b) is a red `sphere` labelled «(٠ ، ب)».
    - The x-intercept (−b/a, 0) is an orange sphere, visible when a ≠ 0.
  - **Marker.** A movable point (x₀, a*x₀ + b) with dashed projections to both axes. Its label
    shows «ت(x₀) = …».
- **Params:**
  - `a`: −3…3, step 0.5, default 1;
  - `b`: −5…5, step 0.5, default 3.5;
  - `dom`: choice ح (1), ص (2), ط (3);
  - `x0`: −4…4, step 0.5, «العنصر».
- **Readouts:**
  - «ت(٠) = ب»;
  - «ت(x₀)» = a*x0 + b, with 2 digits;
  - «نقطة التقاطع مع محور السينات» = −b/a (`visible` when a ≠ 0);
  - «خطي؟» = 1 when `dom` = 1, otherwise 0. This follows the book's remark after مثال (٢).
- **Guided tour (Arabic):**
  1. «مثال (٣): ت(أ) = أ + ٣½ على ح. النقاط (−٢ ، ١½) و(٠ ، ٣½) و(٢ ، ٥½) على مستقيم واحد، والخط
     متصل لأن المجال ح، فهو تطبيق خطي.» (`a` = 1, `b` = 3.5, `dom` = 1, `x0` = −2, then 0, then 2)
  2. «مثال (٢): ت(أ) = ٢أ − ٣ على ص. النقاط (−٢ ، −٧) ، (−١ ، −٥) ، (٠ ، −٣) ، (١ ، −١) ، (٢ ، ١)
     على استقامة واحدة، لكنها منفصلة، فلا يعدّه الكتاب تطبيقاً خطياً.» (`a` = 2, `b` = −3,
     `dom` = 2)
  3. «حرّك أ: هو ميل المستقيم. عندما أ = ٠ يصبح المستقيم أفقياً، كالتطبيق ت(أ) = ٢ في التمرين
     (٧).» (`a` = 0, `b` = 2, `dom` = 1)
  4. «التمرين (٨): المستقيم يقطع المحورين في (−١ ، ٠) و(٠ ، ١)، فقاعدته ت(أ) = أ + ١.» (`a` = 1,
     `b` = 1)

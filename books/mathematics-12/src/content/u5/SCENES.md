# Unit 5 «الهندسة الفضائية»: 3D scene proposals (QScene)

This unit is about lines and planes in space. Students find it hard to see these on paper, so this
unit gets five scenes. Each scene has a `scene3d` placeholder block (`origin: "added"`) in its lesson,
at the place given below.

**Notation.** Labels, readouts and tour texts are in Arabic and use the book's notation:
- planes ے، س١، س٢، ص، ك (the book's ے is U+06D2)
- lines ل، ل١، ل٢، ق، ق١، ق٢, drawn with a double arrow in labels (`$\overleftrightarrow{ل}$`)
- points أ ب جـ ء هـ م ن
- angle measure ق(∢ …)

Numbers use Arabic-Indic digits.

**Shared conventions.** The UI accent is the unit colour `#C77D1A`. The same colour code applies in
every scene:
- **Planes:**
  - translucent `surface` parallelograms (opacity 0.3)
  - the "base" plane is pale grey `#D9D9D9` with a dark grey border `line`
  - a second plane is pale blue `#BEE3F8`
  - the book draws planes as parallelograms, and the scenes keep that look
- **Book lines:** dark `#333333` rods (radius 0.03).
- **Constructed lines** (parallels, perpendiculars): blue `#1E88E5`. This matches the book, whose
  constructions are blue.
- **Right angles:** a small square marker. It is two short `line` segments, orange `#F28C28`.
- **Other angles:** a `curve` arc, orange `#F28C28`.
- **Points:** small black spheres (radius 0.06) with Arabic labels.

Units are arbitrary (1 unit = 1 cm in the readouts), and z points up. The camera starts at an oblique
view (azimuth 35°, elevation 25°) and the student can orbit it.

---

## 1. `scenes/u5-angle-between-lines.json`: الزاوية بين مستقيمين في الفضاء

- **Lesson and page:** u5l1, PDF page 135, after Fig (٥ – ١).
- **What it shows:**
  - **Two skew lines:**
    - **ل١:** a vertical dark rod through (−2, 0, z), z ∈ [−3, 3].
    - **ل٢:** a dark rod through (2, 0, 1) with direction (cos φ, sin φ, 0), long enough to cross
      the view (±4).
    - The lines do not meet. A dashed grey `line` shows their common perpendicular, from (−2,0,1) to
      (2,0,1).
  - **The point م:** a movable sphere at (mx, my, mz).
  - **Parallels through م:** two blue rods:
    - **ق١** through م, parallel to ل١ (direction (0,0,1)).
    - **ق٢** through م, parallel to ل٢ (direction (cos φ, sin φ, 0)).
    - Both rods extend ±2 from م.
  - **Angle arc:** an orange `curve` between ق١ and ق٢ at م, radius 0.5, labelled «هـ».
- **Rules:**
  - The angle between the lines is the angle between their direction vectors **u** and **v**:
    θ = arccos(|u·v| / (|u||v|)).
  - The absolute value makes the angle non-obtuse, as in the book's remark (٢).
  - Here u·v = 0 for every φ, so the angle is 90°.
  - To make the slider interesting, ل١ is tilted by a parameter ψ: its direction is (sin ψ, 0, cos ψ).
    Then θ = arccos(|sin ψ cos φ|).
- **Controls:**
  - **φ** «دوران ل٢»: 0°–180°.
  - **ψ** «ميل ل١»: 0°–90°.
  - **mx, my, mz** «موقع م»: −3 … 3 each.
  - **Toggle** «ضع م على ل١»: snaps م to (−2,0,1).
- **Readouts:**
  - «ق(هـ)» = θ in degrees, plus the supplementary angle «١٨٠° − هـ».
  - A line «الزاوية بين المستقيمين هي الزاوية غير المنفرجة».
- **Guided tour:**
  1. «المستقيمان ل١ ، ل٢ لا يتقاطعان ولا يتوازيان: هما مستقيمان متخالفان. فكيف نقيس الزاوية بينهما؟»
  2. «من نقطة م نرسم ق١ // ل١ و ق٢ // ل٢ ؛ الزاوية بين ق١ ، ق٢ هي الزاوية بين ل١ ، ل٢ .»
  3. «حرّك م إلى أي مكان: قياس الزاوية لا يتغيّر. فعّل "ضع م على ل١" لترى أن م يمكن أن تكون على أحد المستقيمين.»
  4. «المستقيمان يصنعان زاويتين متكاملتين، ونأخذ غير المنفرجة منهما.» Set φ so that the angles are
     70° and 110°. This is added question u5l1-g01.

## 2. `scenes/u5-line-perpendicular-plane.json`: المستقيم العمودي على مستوى

- **Lesson and page:** u5l1, PDF page 136, after «عكس حقيقة (٥ – ١)». Fig (٥ – ٢) and theorem
  (٥ – ١) follow on page 137.
- **What it shows:**
  - **Plane ے:** a grey parallelogram in z = 0.
  - **Book model:** the open book of Fig (٥ – ٢), shown when the toggle «نموذج الكتاب» is on.
    - **Spine:** the segment أ ب, a dark rod from ب = (0,0,0) to أ = (0,0,3).
    - **Pages:** n = 5 rectangles (`surface`, pale blue, opacity 0.35) hinged on أ ب. Page k spans
      x = u·cos(α_k), y = u·sin(α_k), z = v, with u ∈ [0, 2.5] and v ∈ [0, 3].
    - **Page angles:** α_k = α₀ + k·Δ.
    - **Page edges:** the bottom edge of each page is a blue rod in ے.
  - **Theorem view:** shown when the toggle is off.
    - **Line ل:** a rod through م = (0,0,0), with direction (sin β, 0, cos β).
    - **Lines ق١, ق٢:** two fixed non-parallel lines in ے through م, with directions (1,0,0) and
      (cos 60°, sin 60°, 0).
    - **Line ق:** a third line in ے through م at angle γ.
    - **Angle arcs:** an arc and a readout at م for each angle between ل and ق١, ق٢ and ق.
- **Rules:**
  - The angle between ل and a line with direction w is arccos(|d·w|).
  - When β = 0, ل ⊥ ق١ and ل ⊥ ق٢. Then ل ⊥ ق for every γ (theorem ٥ – ١).
  - When β ≠ 0, the angle with ق changes with γ.
  - In the book model, every page edge stays perpendicular to أ ب whatever α₀ and Δ are.
- **Controls:**
  - **Toggle** «نموذج الكتاب / المبرهنة».
  - **α₀** «فتح الكتاب»: 0°–60°.
  - **Δ** «تباعد الأوراق»: 10°–40°.
  - **β** «ميل ل عن العمودي»: 0°–40°.
  - **γ** «دوران ق داخل ے»: 0°–180°, with a play button that sweeps γ.
- **Readouts:**
  - ق(∢ ل ، ق١), ق(∢ ل ، ق٢) and ق(∢ ل ، ق).
  - A status line: «ل ⊥ ے» when all three angles are 90°, otherwise «ل ليس عمودياً على ے».
- **Guided tour:**
  1. «الكتاب المفتوح على الطاولة: كل ورقة مستطيل، فالحافة أب عمودية على الحافة السفلى لكل ورقة.»
  2. «حرّك الأوراق: تبقى أب عمودية على كل مستقيم في ے يمر بـ ب.» Animate α₀.
  3. «الآن ل عمودي على مستقيمين غير متوازيين ق١ ، ق٢ فقط. أدر ق داخل المستوى: الزاوية تبقى ٩٠° (مبرهنة ٥ – ١).»
  4. «أمِل ل قليلاً (β ≠ ٠): لم يعد عمودياً على ق١ ، ق٢ ولا على المستوى.»

## 3. `scenes/u5-cube-diagonal.json`: قطر المكعب

- **Lesson and page:** u5l1, PDF page 142, after Fig (٥ – ١٠), which belongs to example (٥ – ٣).
- **What it shows:**
  - **Cube:** edge س with 12 dark rods. Vertices are labelled as in the book:
    - bottom face أ (s,0,0), ب (0,0,0), جـ (0,s,0), ء (s,s,0)
    - top face أ١ ب١ جـ١ ء١, the same points with z = s
  - **Diagonals:**
    - the base diagonal أ جـ, a blue rod
    - the edge جـ جـ١, highlighted orange
    - the space diagonal أ جـ١, a thick blue rod
  - **Shaded triangles:**
    - triangle أ جـ جـ١ (`surface`, pale blue, opacity 0.4)
    - optionally triangle أ ب جـ, shown with a toggle
  - **Markers:** right-angle markers at ب (in triangle أ ب جـ) and at جـ (in triangle أ جـ جـ١).
- **Rules:**
  - |أ جـ|² = س² + س² = ٢ س².
  - جـ جـ١ ⊥ the plane (أ ب جـ ء), so جـ جـ١ ⊥ أ جـ.
  - |أ جـ١|² = |أ جـ|² + س² = ٣ س², so |أ جـ١| = √٣ س.
  - The general box option uses lengths a, b, c, so the diagonal is √(a² + b² + c²).
- **Controls:**
  - **س** «طول الحرف»: 1–6 cm, step 0.5.
  - **Toggle** «متوازي مستطيلات». It replaces the cube by a box with three sliders a, b, c (1–12).
  - **Toggle** «المثلث أ ب جـ».
- **Readouts:**
  - |أ جـ| = √٢ س
  - |أ جـ١| = √٣ س, with live decimal values
  - in box mode, √(a²+b²+c²)
- **Guided tour:**
  1. «القطر أ جـ١ لا يقع في أي وجه من أوجه المكعب، فلا نستطيع حسابه بمثلث في وجه واحد.»
  2. «الحرف جـ جـ١ عمودي على مستوى القاعدة لأنه عمودي على ء جـ و ب جـ؛ إذن المثلث أ جـ جـ١ قائم في جـ.»
  3. «من المثلث أ ب جـ: |أ جـ|² = س² + س². ومن المثلث أ جـ جـ١: |أ جـ١|² = ٣ س².»
  4. «اجعل س = ٤ سم: القطر = ٤√٣ ≈ ٦٫٩٣ سم.» This is added question u5l1-g05.
  5. «فعّل متوازي المستطيلات واجعل الأبعاد ٣ ، ٤ ، ١٢: القطر = ١٣ سم.» This is added question
     u5l1-g06.

## 4. `scenes/u5-three-perpendiculars.json`: العمود والمائل ومبرهنة الأعمدة الثلاثة

- **Lesson and page:** u5l2, PDF page 144, after «عكس المبرهنة (٥ – ٦)». It also illustrates
  theorem (٥ – ٧) on page 145.
- **What it shows:**
  - **Plane س:** a grey parallelogram in z = 0.
  - **Perpendicular:** ب = (0,0,0) is the foot. The perpendicular أ ب is a dark rod from ب to
    أ = (0,0,h).
  - **Point جـ:** a movable point in س at polar position (r, θ). The segment ب جـ is a dark rod in
    the plane.
  - **Oblique:** the segment أ جـ, a blue rod.
  - **Three-perpendiculars mode:**
    - the line جـ ء through جـ, perpendicular to ب جـ in the plane, a long orange rod
    - right-angle markers at ب (أ ب ⊥ ب جـ), at جـ (ب جـ ⊥ جـ ء) and at جـ between جـ أ and جـ ء
    - the shaded triangle أ ب جـ, as in Fig (٥ – ١٣)
  - **Perpendicular-and-oblique mode:**
    - a second point جـ٢ at radius r₂
    - its oblique أ جـ٢
    - a faint circle of radius r in س. It shows that all obliques of equal length have their feet
      on a circle centred at ب.
- **Rules:**
  - |أ جـ| = √(h² + r²).
  - The angle between جـ أ and جـ ء is computed from vectors. It is always 90°, which shows
    theorem (٥ – ٦).
  - r < r₂ ⇒ |أ جـ| < |أ جـ٢| and r = r₂ ⇔ |أ جـ| = |أ جـ٢| (theorem ٥ – ٧).
- **Controls:**
  - **h** «طول العمود |أ ب|»: 1–12.
  - **r** «|ب جـ|»: 0–10.
  - **θ** «موضع جـ»: 0°–360°.
  - **r₂** «|ب جـ٢|»: 0–10.
  - **Toggle** «الأعمدة الثلاثة / العمود والمائل».
- **Readouts:**
  - |أ جـ| and |أ جـ٢|
  - the comparison sign between them
  - ق(∢ أ جـ ء)
- **Guided tour:**
  1. «من ب يوجد عمود واحد على س؛ وكل مستقيم آخر يمر بـ ب مائل.»
  2. «حرّك جـ بعيداً عن ب: المائل أ جـ يطول (مبرهنة العمود والمائل).»
  3. «اجعل |ب جـ| = |ب جـ٢|: المائلان متساويان، وأقدامهما على دائرة مركزها ب.» With h = 8 and
     |أ جـ| = 10, the radius is 6. This is added question u5l2-g06.
  4. «فعّل الأعمدة الثلاثة: المستقيم جـ ء عمودي على ب جـ، فهو عمودي أيضاً على المائل جـ أ مهما تغيّر h أو موضع جـ.»
  5. «مثال: h = ١٢ ، |ب جـ| = ٥ ⇐ |أ جـ| = ١٣.» This is added question u5l2-g01.

## 5. `scenes/u5-dihedral-angle.json`: الزاوية الزوجية وزاويتها الخطية

- **Lesson and page:** u5l3, PDF page 150, after definition (٥ – ٣). It also reproduces example
  (٥ – ١٠) on pages 150–151.
- **What it shows:**
  - **Faces:**
    - Two half-planes share the edge ل, which is the z-axis (a dark rod).
    - **س١** is the half-plane {(u·cos 0, u·sin 0, v)}, with u ∈ [0, 4] and v ∈ [−2, 2], drawn
      grey.
    - **س٢** is the half-plane at angle ω: {(u·cos ω, u·sin ω, v)}, drawn pale blue.
  - **Linear angle:**
    - A movable point جـ = (0,0,c) on ل.
    - From جـ, two blue rods: جـ ب in س١ and جـ ء in س٢. Both are perpendicular to ل.
    - An orange arc shows the linear angle ب جـ ء.
    - A second copy at جـ١ = (0,0,c₁) shows that the angle is the same.
  - **Example (٥ – ١٠) mode:**
    - The base plane is horizontal and contains the right isosceles triangle ب جـ ء:
      جـ = (0,0,0), ب = (10,0,0), ء = (0,10,0).
    - أ = (0,0,5√6) is drawn above جـ, with أ جـ as a dark rod.
    - The midpoint ن of ب ء is marked.
    - Blue rods show جـ ن and أ ن.
    - Translucent triangles show the faces أ ب ء and جـ ب ء.
    - The arc at ن shows the linear angle هـ = ∢ أ ن جـ.
- **Rules:**
  - In the dihedral mode, the linear angle equals ω for any c.
  - In the example mode:
    - |جـ ن| = |ب جـ|·sin 45° = 10/√2 = 5√2.
    - ظا هـ = |أ جـ| / |جـ ن|.
    - هـ = arctan(|أ جـ| / |جـ ن|).
    - With the book's values, ظا هـ = √3 and هـ = 60°.
  - The two adjacent dihedral angles are ω and 180° − ω (the book's note ١).
- **Controls:**
  - **ω** «فتحة الزاوية الزوجية»: 0°–180°.
  - **c, c₁** «موضع جـ، جـ١ على الحرف»: −2 … 2.
  - **Toggle** «مثال (٥ – ١٠)».
  - **|ب جـ|** «طول ضلعي القائمة»: 2–12.
  - **|أ جـ|** «ارتفاع أ»: 1–20.
- **Readouts:**
  - ق(∢ ب جـ ء) and ق(∢ ب١ جـ١ ء١), which are always equal
  - the adjacent angle «١٨٠° − ω»
  - in the example mode: |جـ ن|, ظا هـ and هـ in degrees
  - a status line «المستويان متعامدان» when the linear angle is 90°
- **Guided tour:**
  1. «المستويان يتقاطعان في الحرف ل؛ الجزء المحدود بنصفي المستويين هو الزاوية الزوجية.»
  2. «من نقطة جـ على الحرف نرسم في كل وجه عموداً على الحرف: الزاوية بينهما هي الزاوية الخطية.»
  3. «حرّك جـ على الحرف: قياس الزاوية الخطية لا يتغير، فهو قياس الزاوية الزوجية.»
  4. «اجعل ω = ٩٠°: الزاوية الخطية قائمة، فالمستويان متعامدان (تعريف ٥ – ٤).»
  5. «مثال (٥ – ١٠): |ب جـ| = |ء جـ| = ١٠ ، |أ جـ| = ٥√٦ ⇐ |جـ ن| = ٥√٢ ، ظا هـ = √٣ ، هـ = ٦٠°.»
     Then change the height to √6 with legs 6 to get 30°. This is added question u5l3-g01.

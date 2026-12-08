# Unit 4 «القطوع المخروطية»: 3D scene proposals (QScene)

This unit has five interactive scenes. Each one has a `scene3d` placeholder block (`origin: "added"`)
in its lesson, at the place given below. Labels, readouts and tour texts are in Arabic and use the
book's notation:
- variables س، ص
- constants أ، ب، جـ
- foci و١، و٢
- moving point ن
- directrix ل
- eccentricity ى
- vertices هـ١، هـ٢
- rotated axes س′، ص′ and rotation angle هـ

Numbers use Arabic-Indic digits.

The UI accent is the unit colour `#7A4FA0`. One colour code applies in every scene:
- **Curve:** blue `#1E88E5`, which matches the book's blue curves.
- **Foci:** red points `#D9342B`.
- **Directrices:** dashed orange lines `#F28C28`.
- **Axes:** dark grey `#333333`.
- **Rotated or translated axes:** dashed purple `#7A4FA0`.
- **Asymptotes:** dashed green `#2FB35A`.
- **Moving point ن:** black sphere.

Except for the cone, the scenes are 2D figures drawn on the plane z = 0 (the
xy grid as a `surface` plane with light grid lines). The camera starts top-down and the student can
orbit it.

---

## 1. `scenes/u4-double-cone.json`: المخروط المزدوج والمستوى القاطع

- **Lesson and page:** u4l1, PDF page 106, after Fig (٤-١).
- **What it shows:**
  - **Double cone:** a semi-transparent (opacity 0.35, pale purple `#CDB8E6`) right circular double cone as a `surface`:
    - x = u·tan(α)·cos θ, y = u·tan(α)·sin θ, z = u
    - u ∈ [−3, 3], θ ∈ [0, 2π]
  - **Axis:** a dashed `rod` labelled «المحور».
  - **Generator:** one highlighted `rod` labelled «راسم», the line θ = 0.
  - **Cutting plane:** a translucent yellow square (`surface`, 7 × 7, opacity 0.4) centred on the
    point d·n = (−d sin τ, 0, d cos τ) (the foot of the perpendicular from the apex), spanned by
    e₁ = (0, 1, 0) and e₂ = (cos τ, 0, sin τ).
    - When τ = 0 the plane is perpendicular to the axis.
    - When τ = 90° the plane is parallel to the axis, at signed distance d from it.
    - Its normal is n = (−sin τ, 0, cos τ), so the plane is n·P = d.
  - **Section curve:** a thick blue `curve`, computed per θ along the generator direction
    g(θ) = (tan α cos θ, tan α sin θ, 1):
    - u(θ) = d / (n·g(θ)) = d / (cos τ − sin τ·tan α·cos θ), and the point is u·g(θ).
    - Points with |u| > 3 are dropped, which splits the curve into 1 or 2 pieces.
    - Hyperbola pieces lie on both nappes.
- **Rules:**
  - The angle between the plane and the axis is β = 90° − τ.
  - The section type:
    - β = 90°: دائرة
    - β > α: قطع ناقص
    - β = α (within 0.5°): قطع مكافئ
    - β < α: قطع زائد
  - Eccentricity readout: ى = sin τ / cos α.
  - If d = 0 the plane passes through the apex, and the readout says «نقطة / مستقيم / مستقيمان متقاطعان».
- **Sliders:**
  - `alpha`: زاوية الراسم مع المحور, 15°–60°, default 30°
  - `tau`: ميل المستوى, 0°–90°, step 1°, default 0°
  - `d`: بُعد المستوى عن الرأس, −2.5…2.5, default 1.5
- **Toggles:**
  - إظهار الراسم (on)
  - إظهار المنحنى في المستوى (projects the section into the plane's own 2D frame in a small `plot` panel)
- **Readouts:**
  - نوع القطع
  - β (degrees)
  - α (degrees)
  - ى (2 decimals)
- **Guided tour:**
  1. «الدائرة»: tau = 0. «المستوى عمودي على المحور فيقطع المخروط في دائرة [شكل (٤-١) أ].»
  2. «القطع الناقص»: tau = 25. «المستوى مائل على المحور ولا يوازي أي راسم فينتج قطع ناقص [شكل (٤-١) جـ].»
  3. «القطع المكافئ»: tau = 60, alpha = 30. «عندما يوازي المستوى الراسم (β = α = ٣٠°) ينتج قطع مكافئ، وتظهر القراءة ى = ١ [شكل (٤-١) ب].»
  4. «القطع الزائد (حالة الكتاب)»: tau = 90, d = 1. «المستوى موازٍ لمحور المخروط فيقطع الفرعين في قطع زائد كما في شكل (٤-١) د.»
  5. «تعميم»: tau = 75. «كل مستوى ميله على المحور أصغر من زاوية الراسم يقطع الفرعين فينتج قطع زائد، ولو لم يكن موازياً للمحور.»

## 2. `scenes/u4-parabola-focus-directrix.json`: البؤرة والدليل في القطع المكافئ

- **Lesson and page:** u4l2, PDF page 108, after Definition (٤-١).
- **What it shows:**
  - **Parabola:** a blue `curve` in one of the four standard positions (٤-١)…(٤-٤), parametrised by t ∈ [−3, 3]:
    - (٤-١): (أt², 2أt)
    - (٤-٢): (−أt², 2أt)
    - (٤-٣): (2أt, أt²)
    - (٤-٤): (2أt, −أt²)
  - **Focus:** red sphere و.
  - **Directrix:** orange dashed line ل.
  - **Vertex:** small purple sphere «الرأس».
  - **Moving point ن:** at parameter t.
  - **Two `rod` segments:** ن→و (red) and ن→هـ, the perpendicular to the directrix (orange). Each carries a `text` label with its length.
  - **Axis of symmetry:** a thin grey line.
- **Rules:**
  - For (٤-١) the focus is (أ، ٠) and the directrix س = −أ. The other forms follow from the book's list on PDF page 109: (٤-٢) focus (−أ، ٠), directrix س = أ; (٤-٣) focus (٠، أ), directrix ص = −أ; (٤-٤) focus (٠، −أ), directrix ص = أ.
  - The point is |ن و| = |ن هـ| = أ(t² + 1).
- **Sliders:**
  - `a` (أ): 0.25–4, step 0.125 (so the tour value ٩/٨ of Example (٤-٤) is reachable), default 3
  - `t`: −3…3, default 1
  - `form`: selector of four values, «ص² = ٤أس», «ص² = −٤أس», «س² = ٤أص», «س² = −٤أص»
- **Toggles:**
  - إظهار عدة نقاط: shows 5 fixed points ن١…ن٥ with their equal segments, like Fig (٤-٢ ب)
  - إظهار محور التماثل
- **Readouts:**
  - المعادلة with the numeric 4أ
  - البؤرة
  - معادلة الدليل
  - |ن و|
  - |ن هـ|
  - إحداثيات ن
- **Guided tour:**
  1. «التعريف»: form (٤-١), a = 1, animate t. «بُعد ن عن البؤرة يساوي دائماً بُعدها عن الدليل.»
  2. «مثال (٤-١)»: form (٤-٣), a = 3. «الرأس نقطة الأصل والبؤرة (٠، ٣) ⇒ س² = ١٢ص، والدليل ص = −٣.»
  3. «مثال (٤-٢)»: form (٤-٢), a = 1.5. «ص² = −٦س: البؤرة (−٣/٢، ٠) والدليل س = ٣/٢، والقطع مفتوح لليسار.»
  4. «الرأس منتصف المسافة»: t = 0. «الرأس يبعد أ عن البؤرة وأ عن الدليل، والمسافة بينهما ٢أ.»
  5. «مثال (٤-٤)»: form (٤-١), a = 9/8, with the point (٢، ٣) marked. «النقطة (٢، ٣) تحقق ص² = (٩/٢)س.»

## 3. `scenes/u4-ellipse-string.json`: رسم القطع الناقص بالخيط

- **Lesson and page:** u4l3, PDF page 113, after Definition (٤-٣).
- **What it shows:**
  - **Ellipse:** a blue `curve`, (أ cos θ, ب sin θ) when horizontal or (ب cos θ, أ sin θ) when vertical.
  - **Foci and pins:** foci و١، و٢ as red spheres, each with a small pin (`rod` sticking up in z).
  - **String:** a `tube` path و١ → ن → و٢ in brown. It stays taut, so moving ن traces the curve like a pencil.
  - **Labelled points:** vertices هـ١، هـ٢ and ends of the minor axis ع١، ع٢.
  - **Directrices:** orange dashed lines, س = ±أ/ى.
  - **Axes:** major axis in thick purple, minor axis in thin purple.
- **Rules:**
  - جـ = √(أ² − ب²) and ى = جـ/أ.
  - |ن و١| + |ن و٢| = ٢أ.
  - The ratio |ن و١| / (بُعد ن عن الدليل المرافق) = ى. This is shown when the directrix toggle is on.
- **Sliders:**
  - `a` (أ): 1–6, default 5
  - `b` (ب): 0.5–6, default 4. It is clamped to ≤ أ, and at ب = أ the readout says «دائرة».
  - `theta` (موضع ن): 0°–360°
  - `orient`: أفقي (٤-٥) / رأسي (٤-٦)
- **Toggles:**
  - الخيط
  - الدليلان
  - تتبّع المسار: draws the curve progressively as θ animates
- **Readouts:**
  - |ن و١|
  - |ن و٢|
  - المجموع
  - ٢أ
  - جـ
  - ى
  - البؤرتان
  - معادلتا الدليلين
- **Guided tour:**
  1. «طول الخيط ثابت»: animate θ. «مجموع البعدين يبقى ٢أ مهما تحركت ن.»
  2. «مثال (٤-٦)»: a = 5, b = 4, horizontal. «١٦س² + ٢٥ص² = ٤٠٠: جـ = ٣، ى = ٣/٥، البؤرتان (±٣، ٠)، الدليلان س = ±٢٥/٣.»
  3. «مثال (٤-٧)»: a = 4, b = 3, vertical. «البؤرتان (٠، ±√٧) والرأسان (٠، ±٤)، ى = √٧/٤.»
  4. «التخالف المركزي»: slide b from 0.5 to 5 with a = 5. «كلما اقترب ب من أ اقترب ى من الصفر واقترب القطع من الدائرة.»
  5. «مدار الأرض (مثال ٤-١٣)»: a = 5, b = 5·√(1 − 0.017²). «مدار الأرض قطع ناقص تخالفه ٠٫٠١٧ فيكاد يكون دائرة.»

## 4. `scenes/u4-hyperbola-asymptotes.json`: القطع الزائد ومستقيماه المقاربان

- **Lesson and page:** u4l4, PDF page 123, after the asymptote paragraph and its example.
- **What it shows:**
  - **Branches:** two blue `curve` branches, (±أ cosh t, ب sinh t) for t ∈ [−2.5, 2.5], or (ب sinh t, ±أ cosh t) when vertical (٤-٨).
  - **Asymptotes:** green dashed lines ص = ±(ب/أ)س, or ص = ±(أ/ب)س when vertical.
  - **Auxiliary rectangle:** the rectangle with corners (±أ، ±ب) as thin grey `rod` edges, whose diagonals are the asymptotes; corners (±ب، ±أ) in the vertical position.
  - **Labelled points:** foci و١، و٢ (red), vertices هـ١، هـ٢, and ع١، ع٢.
  - **Directrices:** orange, س = ±أ/ى (ص = ±أ/ى in the vertical position).
  - **Moving point ن:** on the right branch, with rods to both foci.
- **Rules:**
  - جـ = √(أ² + ب²) and ى = جـ/أ, which is greater than 1.
  - |ن و٢| − |ن و١| = ٢أ.
  - The asymptotes come from setting the right-hand side of the standard equation to 0.
- **Sliders:**
  - `a` (أ): 0.5–6, default 4
  - `b` (ب): 0.5–6, default 3
  - `t` (موضع ن): −2.5…2.5
  - `orient`: أفقي / رأسي
- **Toggles:**
  - المستطيل المساعد
  - المستقيمان المقاربان
  - الدليلان
  - تكبير البعيد: zooms out to ±40 to show the branches approaching the asymptotes
- **Readouts:**
  - المعادلة
  - جـ
  - ى
  - ميل المقاربين
  - |ن و٢| − |ن و١|
  - المسافة الرأسية بين ن والمقارب, which tends to 0
- **Guided tour:**
  1. «فرق البعدين ثابت»: animate t. «الفرق بين بُعدي ن عن البؤرتين يساوي ٢أ.»
  2. «مثال (٤-١٥)»: a = 4, b = 3. «٩س² − ١٦ص² = ١٤٤: الرأسان (±٤، ٠)، البؤرتان (±٥، ٠)، ى = ٥/٤، والمقاربان ص = ±(٣/٤)س.»
  3. «مثال الكتاب للمقاربين»: a = 3, b = 4. «١٦س² − ٩ص² = ١٤٤ ⇒ ص = ±(٤/٣)س.»
  4. «القطع الزائد القائم»: a = b = 3. «عندما أ = ب يكون المقاربان متعامدين (ص = ±س) و ى = √٢.»
  5. «الوضع الرأسي (مثال ٤-١٤)»: vertical, a = 6, b = 8. «ص²/٣٦ − س²/٦٤ = ١: البؤرتان (٠، ±١٠) والدليلان ص = ±١٨/٥.»

## 5. `scenes/u4-rotation-of-axes.json`: دوران المحاور الإحداثية

- **Lesson and page:** u4l6, PDF page 131, after the rotation equations (٤-١٠).
- **What it shows:**
  - **Axes:** the fixed axes س، ص in grey, and the rotated axes س′، ص′ as purple dashed arrows at angle هـ (counter-clockwise).
  - **Point ن:** a draggable black point with two pairs of perpendicular projections, grey to the old axes and purple to the new ones. Its coordinates in both systems are labelled next to it.
  - **Arc labels:** an arc for هـ and an arc for هـ′, the angle between و س′ and و ن, with length ر = |و ن|.
  - **Conic:** a blue conic chosen from presets and drawn as a `curve`, using its parametric form in its own principal frame and then rotated:
    - preset 1: س ص = ٥, a hyperbola with 2 branches
    - preset 2: س² + ٢س ص + ص² − ٨س + ٨ص = ٠, a parabola
    - preset 3: ٢س² − √٣ س ص + ص² = ٨, an ellipse
- **Rules:**
  - Equations (٤-١٠):
    - س = س′ جتا هـ − ص′ جا هـ
    - ص = س′ جا هـ + ص′ جتا هـ
  - Their inverse:
    - س′ = س جتا هـ + ص جا هـ
    - ص′ = −س جا هـ + ص جتا هـ
  - New coefficients of أس² + ب س ص + جـص² + هـس + ح ص + ط = ٠:
    - أ′ = أ جتا²هـ + ب جاهـ جتاهـ + جـ جا²هـ
    - ب′ = ب جتا٢هـ − (أ − جـ) جا٢هـ
    - جـ′ = أ جا²هـ − ب جاهـ جتاهـ + جـ جتا²هـ
    - and the linear terms rotate like the coordinates.
  - Δ = ب² − ٤أجـ is shown and stays constant.
  - The book angle satisfies ظا ٢هـ = ب/(أ − جـ), or هـ = ٤٥° when أ = جـ.
- **Sliders:**
  - `angle` (هـ): 0°–90°, step 1°, default 0
  - `preset`: 1/2/3
- **Toggles:**
  - إظهار الإسقاطات
  - إظهار المعادلة الجديدة
  - انطباق تلقائي: snaps هـ to the angle that removes the ب س ص term
- **Readouts:**
  - (س، ص)
  - (س′، ص′)
  - المعادلة في النظام الجديد with live coefficients, 2 decimals
  - معامل الحد المستطيل ب′
  - Δ
  - نوع القطع from Δ
- **Guided tour:**
  1. «معادلتا الدوران»: preset 1, move هـ from 0 to 30°. «لاحظ كيف تتغير إحداثيات ن بالنسبة للمحورين الجديدين وفق المعادلتين (٤-١٠).»
  2. «مثال (٤-٢١) ب»: preset 1, هـ = 45°. «س ص = ٥ تصبح س′² − ص′² = ١٠: قطع زائد، و Δ = ١ > ٠.»
  3. «مثال (٤-٢١) أ»: preset 2, هـ = 45°. «Δ = ٠ والمعادلة تصبح س′² = −٤√٢ ص′: قطع مكافئ.»
  4. «زاوية غير ٤٥°»: preset 3, هـ = 60°. «ظا ٢هـ = −√٣ ⇒ هـ = ٦٠°، فتصبح المعادلة س′²/١٦ + ص′²/(١٦/٥) = ١: قطع ناقص.»
  5. «المميز ثابت»: any preset, sweep هـ. «تتغير المعاملات أ′، ب′، جـ′ لكن Δ = ب² − ٤أجـ لا يتغير بالدوران.»

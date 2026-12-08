# Unit 1: 3D scene proposals («العناصر الانتقالية»)

Four interactive scenes. A `scene3d` placeholder block (`origin: "added"`) is already in the
lesson at the place given for each one. Labels, readouts and the tour are in Arabic. Chemical
formulas are Latin and left-to-right, as in the book. Use the unit colour `#2B5BA8` for UI accents.
The data comes from the book's tables (١–١), (١–٢) and (١–٣) and from the equations on PDF pages 19–22.

Block colours used in every scene: s-block `#4A90D9`, p-block `#5BB85B`, d-block `#E8C547`
(the book's yellow), f-block `#E8873A` (the book's orange). Electrons `#1E2A44`, iron `#8A8D91`,
rust `#A0522D`, zinc `#C9D3DC`.

---

## 1. `scenes/u1-transition-blocks.json`: العناصر الانتقالية في الجدول الدوري

* **Lesson / page:** u1l1, PDF 14. The placeholder follows the paragraph «تسمّى عناصر المجموعات (B) …»
  in «الخواص العامة». The scene restates the unit-opening periodic table (PDF 13).
* **What it shows:** a 3D periodic table. Each element is a tile: a `box` of size [0.9, h, 0.9]
  on the x–z plane, with x = column (1–18) and z = period (1–7, increasing towards the viewer).
  Two `repeat` blocks place the tiles: one over 18 columns × 7 periods, and a second for the two
  f-rows, which sit 1.5 units in front of period 7. Tiles that do not exist are hidden with
  `visible` (period 1 has only columns 1 and 18; periods 2–3 have columns 1–2 and 13–18).
  Each tile takes its block colour.
  * Selected tiles rise to h = 1.0 and the others stay at h = 0.15.
  * Unselected tiles drop to `opacity` 0.35.
  * Floating `text` labels show the group names above the columns (IA, IIA, IIIB … IIB, IIIA …
    VIIIA, as in the book's figure) and the period numbers 1–7 at the side.
  * Above the d-block, a `text` label reads «العناصر الانتقالية».
  * The f-rows are labelled «اللانثانيدات» and «الأكتنيدات».
* **Rules:**
  * Column g in period p is a d-block tile when 3 ≤ g ≤ 12 and p ≥ 4.
  * Series s (1, 2, 3) is period s + 3, and the subshell it fills is (s + 2)d.
  * The lanthanides fill 4f (14 tiles, Ce–Lu) and the actinides fill 5f (14 tiles, Th–Lr). The
    book's figure puts La and Ac in the d-block, which is why it says the third series starts at La.
  * Tile height expression: `0.15 + 0.85*sel`, where `sel` is 1 when the tile matches the
    `series`/`group` choice.
* **Controls:**
  * `series`, type choice, «السلسلة»:
    * 0 «كل العناصر الانتقالية»
    * 1 «الأولى (3d)»
    * 2 «الثانية (4d)»
    * 3 «الثالثة (5d)»
    * 4 «اللانثانيدات (4f)»
    * 5 «الأكتنيدات (5f)»
  * `grp`, type choice, «المجموعة»:
    * 0 «بدون»
    * 3 IIIB, 4 IVB, 5 VB, 6 VIB, 7 VIIB
    * 8 «VIIIB (8، 9، 10)»
    * 11 IB, 12 IIB

    When `grp` = 8, columns 8–10 are all selected.
  * `wide`, toggle, «إدخال الفئة f داخل الجدول»: the f-rows slide into the table after column 3.
    All the d and p columns move 14 places to the right (lerp over 1.5 s), which gives a
    32-column table.
* **Readouts and labels:**
  * «عدد العناصر المختارة»: an expression that counts the selected tiles (10 for a d-series,
    14 for an f-series, 3 for a single group, 9 for VIIIB).
  * A `text` panel, visible per `series` value, names the first and last element and the subshell:
    * «تبدأ بـ Sc $(3d)^{1}$ وتنتهي بـ Zn $(3d)^{10}$»
    * «Y $(4d)^{1}$ … Cd $(4d)^{10}$»
    * «La $(5d)^{1}$ … Hg $(5d)^{10}$»
    * «يُملأ 4f»
    * «يُملأ 5f»
  * For `grp`, a short text from the book appears, for example:
    * IB: «خاملة: فلزات العملات»
    * IIIB: «أكثرها نشاطاً، تتفاعل بشدة مع الماء»
    * VIB: «مقاومة فائقة للتآكل»
    * VIIIB: «عائلات الحديد والبلاديوم والبلاتين»
* **Guided tour:**
  1. «بين IIA و IIIA». Set `series` = 0 and highlight the columns 2 and 13 labels. Text: «تقع
     العناصر الانتقالية في وسط الجدول بين المجموعتين الرئيستين IIA و IIIA، في عشرة أعمدة.»
  2. «السلسلة الأولى». Set `series` = 1. Text: «أول فلز انتقالي هو السكانديوم ${}^{21}Sc$ وفيه
     إلكترون واحد في $(3d)^{1}$، وتنتهي السلسلة بالخارصين ${}^{30}Zn$ $(3d)^{10}$: عشرة عناصر.»
     (These are the book's numbers from PDF 14.)
  3. «السلسلتان الثانية والثالثة». Set `series` = 3. Text: «تبدأ الثالثة باللانثانوم ${}^{57}La$
     $(5d)^{1}$ وتنتهي بالزئبق ${}^{80}Hg$ $(5d)^{10}$.»
  4. «المجموعة VIIIB». Set `grp` = 8. Text: «تسعة عناصر في ثلاثة أعمدة (٨، ٩، ١٠): عائلة الحديد
     وعائلة البلاديوم وعائلة البلاتين.»
  5. «لماذا توضع الفئة f أسفل الجدول؟». Set `wide` = 1, then 0. Text: «لو أدخلنا اللانثانيدات
     والأكتنيدات لأصبح الجدول بعرض ٣٢ عموداً؛ ولأن خواصها متشابهة جداً توضع في صفين منفصلين.»

## 2. `scenes/u1-d-orbital-filling.json`: ملء المستوى الفرعي 3d

* **Lesson / page:** u1l2, PDF 17. The placeholder follows table (١–١).
* **What it shows:** orbital diagram boxes in 3D.
  * On the left, a grey sphere labelled «[Ar]» for the argon core (18 electrons).
  * Next to it, one box (outline `box`, wireframe, size [1, 1, 0.2]) labelled «4s».
  * To the right, five boxes in a row labelled «3d».
  * Each box can hold an up-electron and a down-electron. Each electron is a small `arrow`
    (length 0.6, colour `#1E2A44`) pointing up (+y) or down (−y), side by side.
  * A large `text` above the boxes shows the element symbol and atomic number. Use ten text
    objects with `visible: "Z==21"` … `"Z==30"`, and Arabic names from table (١–١): سكانديوم …
    خارصين.
  * Below the boxes, a `text` line shows the configuration, for example «$[Ar]\,3d^{6}\,4s^{2}$».
* **Rules** (vars, evaluated in order):
  * `anom = (Z==24 || Z==29) ? 1 : 0`
  * `act = 1 - expct`: the actual configuration unless the «المتوقع» toggle is on.
  * `nd = act*anom ? (Z==24 ? 5 : 10) : Z-20`
  * `ns = act*anom ? 1 : 2`
  * Hund's rule for the 3d boxes: in box k (0…4), the up arrow is visible when `nd > k` and the
    down arrow is visible when `nd > k+5`.
  * In the 4s box, the up arrow is visible when `ns ≥ 1` and the down arrow when `ns == 2`.
  * `unp = (nd <= 5 ? nd : 10-nd) + (ns==1 ? 1 : 0)`
  * `oxmax = Z==21?3 : Z==22?4 : Z==23?5 : Z==24?6 : Z==25?7 : Z==29?2 : Z==30?2 : 3`. This is the
    highest common oxidation state in table (١–١).
* **Controls:**
  * `Z`, «العدد الذري», slider 21–30, step 1, default 21.
  * `expct`, toggle «عرض التوزيع المتوقع (دون شذوذ)», default 0.
* **Readouts:**
  * «إلكترونات 3d» = nd
  * «إلكترونات 4s» = ns
  * «إلكترونات منفردة» = unp
  * «أعلى حالة تأكسد شائعة» = oxmax
  * A `text` row, visible per Z, lists all of that element's common oxidation states from the
    table, for example Mn: «+2 , +3 , +4 , +6 , +7».
* **Guided tour:**
  1. «السكانديوم». Set Z = 21. Text: «أول عنصر انتقالي: $[Ar]\,3d^{1}\,4s^{2}$، وحالة تأكسده
     الشائعة +3 فقط.»
  2. «الحديد (من الكتاب)». Set Z = 26. Text: «$[Ar]\,3d^{6}\,4s^{2}$ كما في الجدولين (١–١)
     و(١–٣): ست إلكترونات في 3d، وحالتا التأكسد +2 و +3.»
  3. «شذوذ الكروم». Set Z = 24, then expct = 1 and back to 0. Text: «المتوقع $3d^{4}\,4s^{2}$، لكن
     الكروم شاذ: $3d^{5}\,4s^{1}$ (نصف امتلاء 3d).»
  4. «شذوذ النحاس». Set Z = 29. Text: «النحاس $3d^{10}\,4s^{1}$ بدلاً من $3d^{9}\,4s^{2}$.»
  5. «الخارصين». Set Z = 30. Text: «امتلأ 3d تماماً $(3d)^{10}$ وانتهت السلسلة، وحالة تأكسده +2
     فقط؛ لذلك كيمياؤه بسيطة.»

## 3. `scenes/u1-blast-furnace.json`: الفرن العالي (اللافح)

* **Lesson / page:** u1l3, PDF 20. The placeholder follows the equation $FeO + CO \rightarrow Fe + CO_2$
  and fig. (١–١).
* **What it shows:** a cut-away blast furnace.
  * **Shell:** a `surface` of revolution (half shell, v from 0 to π, so the inside is visible),
    with x = r(u)·cos v, y = u, z = r(u)·sin v and u from 0 to 10. The radius profile is
    `r(u) = u<2 ? 1.6 : u<3.5 ? 1.6+0.27*(u-2) : u<9 ? 2.0-0.145*(u-3.5) : 1.2-0.2*(u-9)`.
    The colour is brick `#8B3A2B`, with a thin steel outer shell `#6B6E73`.
  * **Interior glow:** a second, slightly smaller half-surface whose colour mixes from `#F9D65C`
    (bottom) to `#C0392B` (top), to show the temperature gradient.
  * **Charge:** about 150 `particles` fall from the top, with y = `10 - mod(0.4*t + 10*rand(i), 9.2)`
    and x, z inside r(y). Colours: ore red `#B5383A`, coke black `#222`, limestone white `#EEE`.
  * **Gases:** 120 grey-blue `particles` rise, labelled CO / CO₂.
  * **Air blast:** two `arrow`s (tuyeres) point inward at y = 2.2, labelled «هواء مضغوط ساخن أو
    أكسجين نقي».
  * **Hearth:** a `cylinder` of molten iron (`#FF8C1A`, emissive) for y from 0 to 0.5. Above it
    sits a slag layer (`#C8B27A`) for y from 0.5 to 0.8.
  * **Outlets:** two short `tube`s at the bottom, labelled «الحديد المنصهر» and «الخبث».
  * **Probe:** a horizontal `ring` marker at height `h`.
* **Rules (zones of the book's text):** each zone has a `text` panel that is visible when the
  marker is inside it.
  * h 8–10, «قرب القمة»: $3Fe_{2}O_{3} + CO \rightarrow 2Fe_{3}O_{4} + CO_{2}$
  * h 5–8: $Fe_{3}O_{4} + CO \rightarrow 3FeO + CO_{2}$
  * h 3–5: $FeO + CO \rightarrow Fe + CO_{2}$. This zone also shows the limestone reactions,
    $CaCO_{3} \rightarrow CaO + CO_{2}$ and $CaO + SiO_{2} \rightarrow CaSiO_{3}$ (and the P₂O₅ and
    Al₂O₃ equations).
  * h 2.4–3: $CO_{2} + C \rightarrow 2CO$, ΔH = +173 Kj (ماص)
  * h 1.6–2.4: $C + O_{2} \rightarrow CO_{2}$, ΔH = −394 Kj/mole, «نحو ١٩٠٠°م» (the only
    temperature the book gives; show the other zones only qualitatively by colour)
  * h 0–0.8: «حديد منصهر (≈٩٥٪ Fe، ≈٤٪ C) يطفو فوقه الخبث»
* **Controls:**
  * `h`, «ارتفاع نقطة الفحص», 0–10, step 0.1.
  * `lime`, toggle «إضافة الحجر الجيري», default 1. With 0, the slag layer is hidden and grey
    SiO₂ particles collect in the iron pool. A text reads «بدون الحجر الجيري تبقى الشوائب الحمضية
    مع الحديد».
  * `mC`, «كتلة الكربون المحترق», 1–100 kg, step 1, default 12.
* **Readouts:**
  * «الحرارة الناتجة» = `mC*1000/12*394` kJ, using the book's ΔH = −394 kJ per mole of C
    (12 g per mole).
  * «كتلة الحديد من 1000 كجم Fe₂O₃» = 699.4 kg, a constant, using Fe = 55.85 from table (١–٣).
* **Guided tour:**
  1. «الشحنة». Set h = 9.5 and highlight the charge particles. Text: «تدخل من القمة الشحنة: خام
     الحديد $Fe_{2}O_{3}$ وفحم الكوك والحجر الجيري.»
  2. «الاحتراق ورفع الحرارة (من الكتاب)». Set h = 2, mC = 12. Text: «$C + O_{2} \rightarrow CO_{2}$
     ، ΔH = −394 Kj/mole: احتراق ١٢ كجم من الكربون (١٠٠٠ مول) يعطي نحو ٣٩٤٠٠٠ كيلوجول، فترتفع
     الحرارة إلى نحو ١٩٠٠°م.»
  3. «تكوين عامل الاختزال». Set h = 2.7. Text: «$CO_{2} + C \rightarrow 2CO$ تفاعل ماص للحرارة
     (+١٧٣ Kj)، و CO هو عامل الاختزال الفعال.»
  4. «ثلاث مراحل للاختزال». Animate h from 9.5 to 3.5. Text: «$Fe_{2}O_{3} \rightarrow Fe_{3}O_{4}
     \rightarrow FeO \rightarrow Fe$.»
  5. «وظيفة الحجر الجيري». Set lime = 0, then 1. Text: «الجير CaO قاعدي يتفاعل مع SiO₂ و P₂O₅ و
     Al₂O₃ مكوِّناً الخبث الذي يطفو فوق الحديد المنصهر.»

## 4. `scenes/u1-rusting.json`: صدأ الحديد والجلفنة

* **Lesson / page:** u1l3, PDF 22. The placeholder follows «ولحماية الحديد من التآكل نستخدم عملية
  الجلفنة».
* **What it shows:** a close-up of an iron plate.
  * The plate is a `box` [6, 0.4, 4], colour `#8A8D91`, metallic.
  * A water droplet sits on the plate: a half `sphere`, radius 1, colour `#6EC6FF`, opacity 0.5.
  * Above the plate, `particles` show O₂ molecules (pairs of red dots, `#D64545`) and H₂O vapour
    (blue dots). Their count is proportional to `hum`.
  * **Rust:** under and around the droplet edge grows a rough rust layer. It is a `ring`/`disc`
    of colour `#A0522D` whose thickness and radius grow with time: `thick = 0.02*hum/100*tt`,
    where `tt = min(t, 30)`.
  * **Flakes:** small brown `particles` break off and fall, to show that the layer is «هشة
    مسامية».
  * **Galvanizing:** when `galv` = 1, a thin zinc layer (`#C9D3DC`) covers the plate and the
    rust does not grow.
  * **Red heat:** when `heat` = 1, the plate glows (emissive `#FF4500`) and a thin black, even
    layer of Fe₃O₄ forms instead of rust.
* **Rules:**
  * Dry air (`hum` = 0) gives no reaction: book item (أ), «لا يتأثر الحديد بالهواء الجاف».
  * Red heat gives $3Fe + 2O_{2} \rightarrow Fe_{3}O_{4}$ and
    $3Fe + 4H_{2}O_{(g)} \rightarrow Fe_{3}O_{4} + 4H_{2}$: book item (ب).
  * Humid air gives $4Fe + 2H_{2}O + 3O_{2} \rightarrow 2(Fe_{2}O_{3} \cdot H_{2}O)$: book item (جـ).
  * Mass relations, using Fe = 55.85, O = 16, H = 1.008:
    * rust mass = 1.591 × m(Fe)
    * O₂ used = 0.4297 × m(Fe)
    * H₂O used = 0.1613 × m(Fe)
* **Controls:**
  * `hum`, «الرطوبة», 0–100 %, step 5, default 80.
  * `galv`, toggle «جلفنة (طبقة خارصين)».
  * `heat`, toggle «تسخين لدرجة الاحمرار».
  * `mFe`, «كتلة الحديد المتآكل», 0–500 g, step 1, default 223.4.
* **Readouts:**
  * «كتلة الصدأ الناتج» = 1.591*mFe g
  * «الأكسجين المستهلك» = 0.4297*mFe g
  * «الماء المستهلك» = 0.1613*mFe g
* **Guided tour:**
  1. «الهواء الجاف». Set hum = 0. Text: «لا يتأثر الحديد بالهواء الجاف عند درجة حرارة الغرفة.»
  2. «التسخين لدرجة الاحمرار». Set heat = 1. Text: «يتكوَّن أكسيد الحديد المغناطيسي:
     $3Fe + 2O_{2} \xrightarrow{\Delta} Fe_{3}O_{4}$.»
  3. «الهواء الرطب: الصدأ (أرقام المعادلة)». Set heat = 0, hum = 80, mFe = 223.4. Text: «٤ مول
     حديد (٤ × ٥٥٫٨٥ = ٢٢٣٫٤ جم) تعطي ٢ مول صدأ $Fe_{2}O_{3} \cdot H_{2}O$ ≈ ٣٥٥٫٤ جم، وطبقة الصدأ
     هشة مسامية لا تحمي الحديد.»
  4. «الجلفنة». Set galv = 1. Text: «تغطية الحديد بطبقة من الخارصين تمنع وصول الماء والأكسجين
     إليه، فيتوقف الصدأ.»

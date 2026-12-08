# Unit 8 (part B) — 3D scene proposals (QScene)

Three scenes for the second half of «تاريخ الأرض» (u8l4–u8l6). A `scene3d` placeholder block
(`origin: "added"`) is already in the lesson at the place given. Part A proposed
`u8-unconformities`, `u8-relative-dating` and `u8-half-life`; these three do not overlap with them.

Time is always given in **millions of years before present (م.س = مليون سنة)**, with the book's
own boundaries from table (2), PDF p. 204:

| unit | starts (Ma) | unit | starts (Ma) |
|---|---|---|---|
| الحديث + البليستوسين (الرباعي) | 2 | الكريتاسي | 144 |
| البليوسين | 7 | الجوارسي | 208 |
| الميوسين | 26 | الترياسي | 245 |
| الأوليجوسين | 37 | البرمي | 286 |
| الإيوسين | 57 | الكربوني | 360 |
| الباليوسين | 65 | الديفوني | 408 |
| — | — | السيلوري | 438 |
| — | — | الأردوفيشي | 505 |
| — | — | الكمبري | 570 |
| الحقبة البدائية | 2500 | الحقبة السحيقة | 4600 |

Suggested colours (close to the international chart): Archeozoic `#E0457B`, Proterozoic `#F4718F`,
Cambrian `#7FA056`, Ordovician `#009270`, Silurian `#B3E1B6`, Devonian `#CB8C37`, Carboniferous
`#67A599`, Permian `#F04028`, Triassic `#812B92`, Jurassic `#34B2C9`, Cretaceous `#7FC64E`,
Tertiary epochs shades of `#FD9A52`→`#FFE619`, Quaternary `#F9F97F`.

---

## 1. `scenes/u8-geologic-time-column.json` — عمود الزمن الجيولوجي

* **Lesson / page:** u8l4, PDF page 204 (table (2), right after the table and its reading tip).
* **What it shows:** a vertical column of stacked flat cylinders (radius 2, axis `y`) standing on a
  dark floor (`#1B1F2A`, grid off). One cylinder per unit of table (2), bottom = oldest
  (Archeozoic), top = present. Each cylinder's height = its duration (see mapping below) and its
  colour from the list above. To the left of the column three thin "bracket" boxes (width 0.15)
  span the eons (دهر الحياة الخفية / دهر الحياة المعروفة) and, nearer the column, the eras
  (السحيقة، البدائية، القديمة، المتوسطة، الحديثة), each with a `text` label. A yellow torus ring
  (`radius 2.3`, `tube 0.06`) is the **time marker** at height `y(T)`; a `text` next to it shows the
  name of the period/epoch at T (use one `text` object per unit with
  `visible: "T <= start && T > end"`), and a second `text` shows the book's «أهم أنواع الحياة» for
  that row (e.g. «عصر الأسماك» for the Devonian).
* **Height mapping (vars):**
  * linear (`zoom = 0`): `y(T) = (4600 - T) / 100` → column height 46.
  * expanded Phanerozoic (`zoom = 1`): `y(T) = T <= 570 ? 5 + (570 - T) / 10 : 5 * (4600 - T) / 4030`
    → the whole Cryptozoic squeezed into the bottom 5 units, Phanerozoic stretched to 57 units.
  * every cylinder: `position = [0, (y(start) + y(end))/2, 0]`, `height = y(end) - y(start)`
    (sizes may be expressions, so the column rebuilds when the toggle changes).
* **Sliders / toggles:** `T` «الزمن قبل الحاضر» 0–4600 م.س, step 1, default 400;
  `zoom` toggle «تكبير دهر الحياة المعروفة» (0/1, default 0).
* **Readouts:** «الزمن» `T` (مليون سنة, 0 d.p.); «نسبة ما مضى من عمر الأرض» `(4600 - T)/4600*100`
  (%, 1 d.p.); «أمد دهر الحياة الخفية» constant `4600 - 570` (= 4030 مليون سنة).
* **Guided tour (steps):**
  1. «دهران غير متساويين» — `zoom = 0`, `T = 570`, highlight the Cryptozoic bracket. Text: «في
     المقياس الخطي يحتل دهر الحياة الخفية (ما قبل الكمبري) نحو ٨٨٪ من العمود: ٤٦٠٠ − ٥٧٠ =
     ٤٠٣٠ مليون سنة، أي أكثر من ٤٠٠٠ مليون سنة كما يذكر الكتاب.»
  2. «العصر الكمبري مفتاح السلم» — `zoom = 1`, `T = 570`. Text: «كبّرنا دهر الحياة المعروفة. عند
     الكمبري تبدأ الكائنات ذات الهياكل الصلبة، ولذلك قُسم السجل إلى ما قبل الكمبري وما بعده.»
  3. «أمد الحقب الثلاث» (the book's question 1, p. 203) — `zoom = 1`, `T = 245`, highlight the three
     era brackets. Text: «القديمة: ٥٧٠ − ٢٤٥ = ٣٢٥ مليون سنة، المتوسطة: ٢٤٥ − ٦٥ = ١٨٠، الحديثة:
     نحو ٦٥ مليون سنة.»
  4. «أحيان العصر الثلاثي» — `zoom = 1`, `T = 30`. Text: «قسم العصر الثلاثي إلى خمسة أحيان:
     الباليوسين، الإيوسين، الأوليجوسين، الميوسين، البليوسين؛ والرباعي إلى البليستوسين والحديث.»
  5. «ابحث بنفسك» — `T = 380`. Text: «حرّك المؤشر حتى تجد «عصر الأسماك» و«عصر الديناصور الأول».
     في أي حقبة يقع كل منهما؟»

## 2. `scenes/u8-earth-history-clock.json` — تاريخ الأرض في يوم واحد

* **Lesson / page:** u8l5, PDF page 205 (placed right after the lesson heading, as an overview).
* **What it shows:** a large clock face lying in the x–y plane facing the camera: a white `disc`
  (radius 5) with 24 hour ticks (`repeat` 24 thin boxes, labels ٠ … ٢٣ every 3 h). Around it a
  coloured ring of five `torus` arcs (radius 5.4, tube 0.25) — one per era — whose `arc` =
  2π × duration/4600 and whose start angle is set by `rotation` (clockwise from 12 o'clock):
  Archeozoic 00:00 → 10:57:23, Proterozoic → 21:01:34, Paleozoic → 22:43:18, Mesozoic → 23:39:39,
  Cenozoic → 24:00. A red clock hand (`arrow` from the centre, length 4.6) points to
  `hour(T) = 24*(1 - T/4600)`, i.e. angle `-(hour/24)*tau` from 12 o'clock. Event markers: small
  spheres on the ring with `text` labels and `info`, at:
  3500 م.س (05:44) «بدء الحياة في البحار: بدائيات النوى»; 1500 (16:10) «حقيقيات النوى: طحالب
  خضراء تبني ضوئياً فتزداد نسبة الأكسجين»; 700 (20:21) «كائنات متعددة الخلايا بلا هيكل صلب»;
  570 (21:02) «الكمبري: هياكل صلبة وترايلوبيت»; 505 (21:22) «أسماك عديمة الفكوك»;
  ≈300 (22:26) «الزواحف الأولى»; 245 (22:43) «الديناصورات»; ≈150 (23:13) «أركيوبتركس»;
  65 (23:40) «سيادة الثدييات»; 2 (23:59:22) «عصر الإنسان». An inset "zoom" `ring` near the top
  shows the last hour (23:00–24:00) enlarged ×24 so the crowded end is readable.
* **Formula:** `hour = 24*(1 - T/4600)`; minutes and seconds of the equivalent clock time from
  `fract(hour)*60`; fraction of Earth history `(4600 - T)/4600`.
* **Sliders / toggles:** `T` «الزمن قبل الحاضر» 0–4600 م.س (step 1, default 4600);
  `play` toggle «تشغيل الساعة» — when on, `T = 4600*(1 - fract(t/40))` (one Earth "day" every 40 s).
* **Readouts:** «الساعة المكافئة» `floor(hour)` (h) and `floor(fract(hour)*60)` (min);
  «ما مضى من عمر الأرض» `(4600 - T)/4600*100` (%, 1 d.p.); «الزمن قبل الحاضر» `T` (مليون سنة).
* **Guided tour:**
  1. «منتصف الليل: نشأة الأرض» — `T = 4600`. Text: «لو ضغطنا ٤٦٠٠ مليون سنة في يوم واحد فكل ساعة
     تعادل نحو ١٩٢ مليون سنة.»
  2. «الحياة تبدأ في البحار» — `T = 3500`. Text: «قبل نحو ٣٥٠٠ مليون سنة (الساعة ٥:٤٤ صباحاً)
     ظهرت بدائيات النوى، ثم حقيقيات النوى قبل ١٥٠٠ مليون سنة (٤:١٠ عصراً).»
  3. «أطول الدهور» (book numbers, p. 205) — `T = 570`, highlight the two Cryptozoic arcs. Text:
     «ينتهي دهر ما قبل الكمبري عند ٩:٠١ مساءً: ٤٦٠٠ − ٥٧٠ = ٤٠٣٠ مليون سنة، أي ٨٧٫٦٪ من اليوم.»
  4. «ساعة الزواحف العملاقة» — `T = 245`. Text: «تمتد حقبة الحياة المتوسطة ١٨٠ مليون سنة: من ١٠:٤٣
     حتى ١١:٤٠ مساءً.»
  5. «الإنسان في الثواني الأخيرة» — `T = 2`, highlight the zoom inset. Text: «يبدأ العصر الرباعي قبل
     ٢ مليون سنة فقط، أي آخر ٣٨ ثانية من اليوم.»

## 3. `scenes/u8-red-sea-rift.json` — نشأة البحر الأحمر وخليج عدن

* **Lesson / page:** u8l6, PDF page 214 (after the paragraph on arching, grabens/horsts and the
  rift).
* **What it shows:** a block-diagram cross-section across the southern Red Sea, x = across the
  rift (SW ← → NE), y = up, z = along the rift (NW–SE). Scale 1 unit = 50 km horizontally;
  vertical exaggeration ×10. Two crustal blocks (`box`, depth 6 in z): the **Nubian plate** on
  −x and the **Arabian plate** on +x (labelled «اللوح النوبي» / «اللوح العربي (اليمن)»), each a
  stack of three slabs: pink basement «صخور القاعدة النارية والمتحولة (ما قبل الكمبري)»
  `#E79FC4`, a purple Mesozoic sedimentary slab `#B48ACB`, and a dark grey «مجموعة تراب
  البركانية» slab `#4A4A55` on the Arabian side. Between the plates: new oceanic crust
  (`box`, black-basalt `#2B2B30`) whose width = current gap, a translucent blue water `plane`
  (opacity 0.5) at sea level once the gap > 0, a white salt slab «رواسب الملح والجبس (الصليف)»
  on the floor of the early rift, and orange magma `particles` (count 150) rising along the axis
  (`position = [ (rand(i)-0.5)*gap*0.3, -3 + fract(t*0.3 + rand(i+7))*3, (rand(i+3)-0.5)*6 ]`).
  Two green arrows on the plate tops point away from the axis, labelled «شمال شرق» and «جنوب غرب».
  Three stages are driven by the time slider:
  * **Stage 1 — التقوس (Arching), Eocene–Oligocene:** before rifting (`Tm < 0`), the top of both
    blocks is lifted as one dome: block tops move up by `A*exp(-(x/3)^2)` (implemented by giving
    the two inner slabs a `position.y` of `A*smoothstep(-8, 0, Tm)` and a slight `rotation.z` of
    `±0.08*A*smoothstep(-8,0,Tm)`).
  * **Stage 2 — التصدع (Faulting):** at `Tm` between −4 and 0 the inner 1.5 units of each plate drop
    (`position.y` decreases by `1.2*smoothstep(-4, 0, Tm)`) forming the **graben** «غور»; the
    outer shoulders stay high as **horsts** «ظهور». Thin red `plane`s mark the normal faults
    (dip 60°), and when `faults = 1` dashed lines across the top show the strike-slip faults
    perpendicular to them «صدوع ذات زحزحة مضربية».
  * **Stage 3 — الانفلاق (Rifting), Early–Middle Miocene → now:** for `Tm ≥ 0` the plates separate:
    Arabian plate `position.x = +gap/2`, Nubian `−gap/2`, with `gap = v*Tm*10/50` scene units.
* **Formulas:** total opening (km) `W = v * Tm * 10` (v in سم/سنة, Tm in million years:
  1 سم/سنة × 10⁶ سنة = 10 km); each plate moves `W/2`. Uplift amplitude `A` only visual.
* **Sliders / toggles:** `Tm` «الزمن منذ بدء الانفلاق» −10 … 25 مليون سنة (step 0.5, default 20;
  negative values = the arching and faulting before the rift); `v` «معدل التباعد الكلي» 0.5–2.5
  سم/سنة (step 0.1, default 1.5); `A` «ارتفاع التقوس» 0–2 (default 1.2); `faults` toggle «إظهار
  الصدوع المضربية»; `labels` toggle «إظهار الأسماء».
* **Readouts:** «عرض البحر الأحمر» `max(0, v*Tm*10)` (كم, 0 d.p.); «حركة اللوح العربي نحو الشمال
  الشرقي» `max(0, v*Tm*5)` (كم); «المرحلة» shown with three `text` objects with
  `visible` conditions (`Tm < -4` تقوس، `-4 ≤ Tm < 0` تصدع، `Tm ≥ 0` انفلاق).
* **Guided tour:**
  1. «التقوس» — `Tm = -8`, `A = 1.5`. Text: «في حين الأيوسين تعرّض غرب شبه الجزيرة وشرق إفريقيا
     لحركة رافعة سببت تقوساً إقليمياً بلغ أقصاه في الأوليجوسين، وصاحبته ثورات بركانية كوّنت
     مجموعة تراب التي يزيد سمكها على ١٥٠٠ متر.»
  2. «أغوار وظهور» — `Tm = -1`, `faults = 1`, highlight the fault planes. Text: «تصدّع الدرع
     العربي النوبي بصدوع عادية موازية للبحر الأحمر وخليج عدن، فهبطت كتل (الأغوار Grabens)
     وبقيت أخرى مرتفعة (الظهور Horsts)، وقطعتها صدوع مضربية عمودية عليها.»
  3. «انفلاق الوادي الأخدودي وتكوّن الملح» — `Tm = 2`, highlight the salt slab. Text: «في الميوسين
     المبكر والأوسط انفلق وادي البحر الأحمر الأخدودي، وترسبت في بدايته أملاح وجبس كما في
     الصليف حيث يزيد سمك الملح على ١٠٠٠ متر.»
  4. «تباعد اللوحين» (numbers) — `Tm = 20`, `v = 1.5`. Text: «تصعد الحمم على محور الوادي وتكوّن
     قشرة محيطية جديدة؛ بمعدل ١٫٥ سم/سنة لمدة ٢٠ مليون سنة يتسع البحر نحو ٣٠٠ كم، يتحرك اللوح
     العربي نحو الشمال الشرقي واللوح النوبي نحو الجنوب الغربي.»

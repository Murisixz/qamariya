# Unit 6 «التقانة الحيوية» — 3D scene proposals (QScene)

Five interactive scenes. A `scene3d` placeholder block (`origin: "added"`) is already in the
lesson at the place given for each scene. This unit is descriptive and gives few numbers; every
number that comes from the book is marked *(book)*, every other coefficient is **illustrative** and
the scene description must say so («قيم تقريبية للتوضيح»). Labels and readouts are Arabic; chemical
formulas and Latin names are left-to-right (`C₁₂H₂₂O₁₁`, `CH₄`, `Dorset`, `Black face`).
Unit accent colour `#2E7D4F`. Conventions: y is up; `t` in seconds; a scene "hour" is a
derived variable from `t` where noted.

---

## 1. `scenes/u6-yogurt-fermentation.json` — من الحليب إلى الزبادي

* **Lesson / page:** u6l2, PDF page 145 (yogurt steps ٥–٩, lactose equation); block placed after
  the question «ما الذي يحدث إذا استمرت البكتيريا في عملية التخمير؟».
* **What it shows:** a cut-away stainless fermentation vat (`cylinder` r 2, h 3, colour `#B8C2CC`,
  opacity 0.25, `doubleSided`) standing on a base; inside, milk (`cylinder` r 1.95, h 2.4, colour
  `{mix:["#FFFFFF","#FFF3C4"], t:"conv"}`) — the milk thickens visually as it ferments.
  * `particles` **lactose** (count 120, `sphere`, size 0.07, blue `#4A7BD0`) drifting inside the
    milk: `x = 1.6*sqrt(rand(i))*cos(6.283*rand(i+300)) + 0.05*sin(t+i)`, similar `z`,
    `y = 0.2 + 2.2*rand(i+700)`; `visible` per particle via `size: "i/n < 1-conv ? 0.07 : 0"`.
  * `particles` **lactic acid** (count 120, yellow `#F2C230`, size `"i/n < conv ? 0.06 : 0"`),
    same positions jittered — four yellow dots appear for every blue one that disappears
    (show 4 × as many: count 480 with index `floor(i/4)` compared with `conv`).
  * `particles` **bacteria** (count 40, small green capsules: `sphere` scaled `[1,0.5,0.5]`, colour
    `#3E9B4F`), visible only when `starter = 1`; they wiggle (`0.1*sin(3t+i)`) and their opacity
    follows `act` (activity).
  * `particles` **casein micelles** (count 60, white `#FAFAFA`, size 0.12) whose positions move from
    a random spread to a compact clump in the lower middle as `agg` rises:
    `x = lerp(xr_i, 0.4*cos(i), agg)` etc. (`xr_i` the random position).
  * **Whey layer:** a thin `disc` at the milk surface, colour `#E9E37A`, opacity `0.6*agg`,
    thickness shown by a `cylinder` of height `0.25*agg`.
  * **Thermometer** on the vat wall: glass `cylinder` (r 0.08, h 2) with a red inner column of height
    `2*clamp(T/60,0,1)`, `text` label «$T$ °س».
  * A `plot` panel (size [4,2.5]) to the right: x = time in hours 0–12, y = pH 4–7,
    function `6.6 - 2.2*(1 - exp(-k*a*min(x, tc)))`, `marker` at `x: "th"`.
* **Rules (illustrative except where marked):**
  * scene hours `th = t*0.5` (1 s = 30 min), `time.loop = 26`.
  * temperature activity `a = starter * (T <= 8 ? 0 : exp(-((T-46)/9)^2))` — optimum **46 °C** *(book,
    step ٦)*; at **5 °C** activity is zero *(book, step ٩)*.
  * cooling: `tc = cool ? tcool : 99` (conversion freezes at the cooling hour).
  * `conv = 1 - exp(-k*a*min(th, tc))`, `k = 0.45` per hour.
  * `pH = 6.6 - 2.2*conv` (fresh milk ≈ 6.6, set yogurt ≈ 4.4–4.6).
  * `agg = smoothstep(5.3, 4.6, pH)` — casein gathers as the acid accumulates *(book, step ٨)*.
  * `act = a*(th < tc ? 1 : 0)`.
  * equation *(book)*: one lactose + one water → **4** lactic acid
    (`C₁₂H₂₂O₁₁ + H₂O → 4CH₃CHOHCOOH`): readout `lac4 = 4*round(100*conv)` per 100 lactose.
* **Sliders / toggles:** `T` «درجة حرارة الحليب» 5–60 °س (step 1, default 46); `starter` toggle
  «إضافة بكتيريا التخمر» (default 0); `cool` toggle «تبريد المنتج» (default 0); `tcool`
  «زمن التبريد» 1–12 ساعة (step 0.5, default 4).
* **Readouts:** «الزمن» `th` (ساعة, 1 d.p.); «الرقم الهيدروجيني» `pH` (2 d.p.); «اللاكتوز المتحول»
  `100*conv` (٪, 0 d.p.); «جزيئات حمض اللاكتيك الناتجة لكل ١٠٠ جزيء لاكتوز» `lac4`; «نشاط
  البكتيريا» `100*act` (٪).
* **Guided tour:**
  1. «حليب مبستر بلا بكتيريا» — `starter = 0`, `T = 46`, `time: 0`, playing. Text: «بعد البسترة خلا
     الحليب من الكائنات الدقيقة؛ لاحظ أن شيئاً لا يتغير: لا تخمّر بلا بكتيريا.»
  2. «إضافة البادئ» — `starter = 1`, highlight bacteria. Text: «يضاف مخلوط بكتيريا التخمر
     (الاستربتوكوكاس والاكتوباسيلوس)، كما تضيف ربة البيت قليلاً من زبادي سابق.»
  3. «مثال الكتاب: ٤٦ درجة مئوية والمعادلة» — `T = 46`, `time: 8`. Text: «عند ٤٦°س يتم التخمر في
     أفضل حالاته. كل جزيء لاكتوز يتحول مع جزيء ماء إلى ٤ جزيئات حمض لاكتيك:
     $C_{12}H_{22}O_{11} + H_{2}O \rightarrow 4CH_{3}CHOHCOOH$ — راقب العدّاد.»
  4. «تجمع الكازائين» — `time: 14`, highlight micelles and whey. Text: «بانخفاض الرقم الهيدروجيني
     يتجمع بروتين الكازائين في كتلة واحدة وينفصل الماء: هذا هو الزبادي، وطعمه لاذع بسبب حمض اللاكتيك.»
  5. «التبريد إلى ٥ درجات» — `cool = 1`, `tcool = 4`, `time: 20`. Text: «يبرد المنتج إلى ٥°س فيتوقف
     نشاط البكتيريا ويثبت الرقم الهيدروجيني. أطفئ التبريد: ماذا يحدث للحموضة إذا استمر التخمر؟»
  6. (optional) «جرّب درجات أخرى» — `T = 20`, then `T = 60`: «التخمر بطيء في البرودة ويتوقف في
     الحرارة العالية لأن البكتيريا تتأثر.»

---

## 2. `scenes/u6-penicillin.json` — البنسلين: من طبق المزرعة إلى وعاء الإنتاج

* **Lesson / page:** u6l3, PDF page 149 (fig. 8, antibiotics paragraph, production conditions);
  block placed after the penicillin-production paragraph.
* **What it shows:** two stations side by side.
  * **Left — Petri dish (fig. 8):** dish `cylinder` (r 3, h 0.25, colour `#1A1A1A`, rim `torus`
    r 3, tube 0.05, light grey). A fungus colony at `F = (-1.0, 0.15, 0.9)`: a fuzzy white cluster of
    `repeat` 12 small spheres (`#F4F1E8`) plus a beige `disc`. Penicillin diffusion halo: `disc`
    centred on F, radius `Rd`, colour `#FFE9A8`, opacity 0.25.
    Bacteria colonies: `particles` count 260, white dots (`#FFFFFF`, size 0.09) at
    `r = 2.8*sqrt(rand(i))`, `θ = 6.283*rand(i+900)` (x = r cosθ, z = r sinθ, y = 0.14); half of
    them (i odd) are a second species coloured pink `#F2A3C0`. A colony is hidden
    (`size → 0`) when its distance to F is less than `Rclear` **and** the chosen antibiotic kills its
    species: species A (white) is killed by both drugs; species B (pink) only by the broad-spectrum
    drug. Labels (`text`): «بكتيريا», «منطقة خالية من البكتيريا», «فطر البنسليوم» (as in fig. 8).
  * **Right — fermenter:** steel tank (`cylinder` r 1.3, h 3, opacity 0.3) with a rotating stirrer
    (`box` blades, `rotation: [0, "2*t", 0]`), air bubbles (`particles` count 60 rising,
    `y = mod(t*0.8 + rand(i)*3, 3)`, visible when `oxy = 1`), a thermometer showing 24 °C, a pH dial,
    and a liquid colour that turns from beige to golden as penicillin accumulates
    (`{mix:["#E8DCC0","#E3B23C"], t:"acc"}`). A `plot` panel above it: x = hours 0–160,
    y = 0–1.1, function `P(x)` below, marker at `x: "h"`.
* **Rules:**
  * dish: `Rd = 2.2*(1 - exp(-days/1.5))`, `Rclear = 0.75*Rd` (illustrative).
  * fermenter production rate (shape from the book's numbers *(book)*: starts ≈ **30 h**, maximum
    after ≈ **4 days = 96 h**, stops after ≈ **6 days = 144 h**):
    `P(h) = h < 30 ? 0 : (h < 96 ? sin(1.5708*(h-30)/66) : (h < 144 ? cos(1.5708*(h-96)/48) : 0))`,
    multiplied by `good = (oxy == 1 && T24 == 1) ? 1 : 0.2` (illustrative penalty).
  * accumulated amount `acc = clamp(integral approximation, 0, 1)`: use the closed form
    `acc = h<30 ? 0 : (h<96 ? 0.58*(1-cos(1.5708*(h-30)/66)) : (h<144 ? 0.58 + 0.42*sin(1.5708*(h-96)/48) : 1))`
    (normalised; illustrative).
* **Sliders / toggles:** `days` «الزمن في طبق المزرعة» 0–5 أيام (step 0.1, default 0);
  `drug` choice «المضاد الحيوي»: «البنسلين (مدى محدود)» = 0 / «الكلورامفنيكول (مدى واسع)» = 1;
  `h` «الزمن في وعاء الإنتاج» 0–160 ساعة (step 1, default 0); `oxy` toggle «إمداد الأكسجين»
  (default 1); `T24` toggle «درجة الحرارة ٢٤°س ووسط يميل قليلاً إلى القاعدية» (default 1).
* **Readouts:** «نصف قطر المنطقة الخالية» `Rclear` (سم, 1 d.p., illustrative scale);
  «الزمن» `h` (ساعة) and `h/24` (يوم, 1 d.p.); «معدل إنتاج البنسلين» `100*P*good` (٪ من الأقصى);
  «البنسلين المتجمع» `100*acc` (٪).
* **Guided tour:**
  1. «ملاحظة فلمنج» — `days` animates 0 → 3, highlight the halo. Text: «يفرز فطر البنسليوم البنسلين
     فينتشر حوله ويقتل البكتيريا: لهذا تظهر منطقة خالية من البكتيريا (الشكل ٨).»
  2. «مدى محدود ومدى واسع» — `drug = 0` then `drug = 1`. Text: «تأثير البنسلين محدود (لاحظ بقاء
     المستعمرات الوردية)، أما الكلورامفنيكول فمدى تأثيره واسع في أنواع متعددة من البكتيريا.»
  3. «ظروف الإنتاج» — switch to the fermenter, `h = 0`. Text: «مخلوط من بنسليوم ناتاتوم وبنسيوليوم
     كريسوجنيوم في وعاء خاص: ٢٤ درجة مئوية، وإمداد مناسب من الأكسجين، ووسط يميل قليلاً إلى القاعدية.»
  4. «أرقام الكتاب» — `h = 30`, then `h = 96`, then `h = 144`. Text: «يبدأ إنتاج البنسلين بعد نحو
     ٣٠ ساعة، ويبلغ أقصاه بعد نحو ٤ أيام (٩٦ ساعة)، ثم يتناقص حتى يتوقف بعد نحو ٦ أيام (١٤٤ ساعة).»
  5. «الترشيح والتنقية» — `h = 150`. Text: «يرشح المخلوط ويجمع السائل المحتوي على البنسلين، ثم ينقى
     بعمليات كيميائية ليصبح جاهزاً للاستخدام. جرّب قطع الأكسجين: ماذا يحدث للإنتاج؟»

---

## 3. `scenes/u6-recombinant-insulin.json` — إنتاج الأنسولين بالهندسة الوراثية

* **Lesson / page:** u6l3, PDF page 150 (fig. 9 and the insulin paragraph); block placed after the
  insulin paragraph.
* **What it shows:** the six numbered steps of fig. 9 as one animated bench.
  * **Human cell** (left, `sphere` r 1.4, pink `#F4B6C2`, opacity 0.35) with a nucleus (`sphere`
    r 0.5, purple `#7E57C2`) holding a DNA strand (`tube` helix: `x = 0.08*cos(8u)`, `y = u`,
    `z = 0.08*sin(8u)`, u ∈ [−0.4, 0.4], radius 0.02, blue) with a **red segment** = insulin gene.
  * **Bacterium** (right, capsule = `cylinder` r 0.45 h 1.6 axis x + two end `sphere`s, yellow
    `#F3D36B`, opacity 0.5) containing a tangled chromosome (`tube` with a few random sine terms) and
    a **plasmid** (`torus` r 0.3, tube 0.05, navy `#1F3C88`) labelled «حمض نووي ناقل».
  * **Restriction-enzyme "scissors"**: two small grey `cone`s that close on the DNA at step 2.
  * Step 2–3 opening of the plasmid: the ring is a `torus` with `arc: "6.283 - gap"`, `gap`
    growing 0 → 0.7 rad; the inserted gene is a second `torus` with the same radius,
    `arc: "gap"`, colour red `#D33A2C`, rotated to fill the gap and moving in from the human DNA
    (`position: lerp(geneStart, plasmidPos, u3)`).
  * Step 4: the recombinant plasmid moves back into the bacterium.
  * Step 5: division — a `repeat` grid of up to 64 bacteria (count `min(N, 64)`, positions on a
    8×8 grid), each with a small red ring inside.
  * Step 6: insulin molecules — `particles` (count `min(N*3, 300)`, red dots `#E53935`, size 0.05)
    drifting out of the bacteria; a beaker on the right fills (`cylinder` height ∝ `ins`).
  * Step captions shown as `text` above the bench, taken verbatim from fig. 9:
    «١ يتم فصل الحمض النووي من الخليتين», «٢ يقطع الـ DNA في خلية الإنسان لفصل الجين الخاص بإنتاج
    الهرمون», «٣ يتم لصق الجين الخاص بإنتاج الهرمون في المكان المخصص», «٤ ينقل الحمض النووي الجديد
    مرة أخرى إلى البكتيريا», «٥ تتاح الفرصة للخلية البكتيرية للانقسام», «٦ الخلايا البكتيرية الجديدة
    قادرة على إنتاج الهرمون المطلوب». Each `visible: "step == k"`.
* **Rules:** `step` (choice 1–6) selects the stage; within a stage local progress
  `u = clamp(fract(t/4)*1.25, 0, 1)` drives the motion (loop 4 s). Growth (illustrative):
  `td` = doubling time (min), `gen = floor(tmin/td)`, `N = 2^gen`; `ins = N*q` with `q = 1`
  (relative units).
* **Sliders / toggles:** `step` choice «الخطوة» 1…6 (default 1); `tmin` «زمن التكاثر» 0–180 دقيقة
  (step 10, default 0; used in steps 5–6); `td` «زمن الانقسام» 15–60 دقيقة (step 5, default 20 —
  illustrative typical value for intestinal bacteria); toggle `old` «الطريقة القديمة» showing a
  grey pancreas/animal-tissue icon (`box` + `text` «استخلاص من أنسجة الحيوانات») instead of
  bacteria.
* **Readouts:** «عدد الانقسامات» `gen`; «عدد البكتيريا الحاملة للجين» `N` (0 d.p.);
  «كمية الأنسولين (وحدة نسبية)» `ins`.
* **Guided tour:**
  1. «خليتان» — `step = 1`. Text: «خلية إنسان تنتج الأنسولين، وخلية بكتيرية فيها حمض نووي ناقل
     حلقي. أولاً يفصل الحمض النووي من الخليتين.»
  2. «القص» — `step = 2`, highlight scissors and red segment. Text: «يقطع DNA الإنسان لفصل الجين
     المسؤول عن بناء الأنسولين، ويفتح الحمض النووي الحلقي للبكتيريا في المكان المخصص.»
  3. «اللصق» — `step = 3`. Text: «يلصق جين الأنسولين في المكان المخصص فينتج حمض نووي جديد.»
  4. «مثال الكتاب: الشكل (٩)» — `step = 4`, then `step = 5` with `tmin = 180`, `td = 20`. Text:
     «ينقل الحمض النووي الجديد إلى البكتيريا، ثم تتاح لها فرصة الانقسام: بعد ٣ ساعات (٩ انقسامات كل
     منها ٢٠ دقيقة) تصبح الخلية الواحدة ٥١٢ خلية تحمل الجين.»
  5. «الإنتاج والتنقية» — `step = 6`. Text: «تنتج البكتيريا الجديدة الهرمون، ثم يمر بعمليات معقدة
     لتنقيته. شغّل «الطريقة القديمة» وقارن: كان الأنسولين يستخلص من أنسجة الحيوانات.»

---

## 4. `scenes/u6-biogas-digester.json` — هاضم الغاز الحيوي

* **Lesson / page:** u6l5, PDF page 152 (anaerobic treatment of sewage, three bacterial stages,
  ≈ 25 °C, Methanogenic, CH₄); also illustrates the Digester of u6l4 (PDF 151). Block placed after
  the note on biogas composition.
* **What it shows:** a cut-away cylindrical digester half buried in the ground (ground `plane`
  20×10, brown `#8D6E4F`; tank `cylinder` r 2, h 3, concrete grey, opacity 0.3) with a gas dome
  (`sphere` r 2 cut by showing only the top: use `scale [1,0.5,1]`, opacity 0.25, yellowish).
  * **Inlet:** a sloping `tube` on the left; brown waste `particles` (count 80) slide down it at a
    rate ∝ `load` — labels «مخلفات منزلية», «مخلفات الصرف الصحي», «مخلفات زراعية».
  * **Slurry:** brown `cylinder` filling the lower 2/3 of the tank.
  * **Three bacterial communities** as coloured `particles` in three horizontal bands inside the
    slurry: green `#43A047` (stage 1), orange `#FB8C00` (stage 2), purple `#8E24AA` (stage 3,
    methanogens, labelled «بكتيريا الميثان (Methanogenic)»). Small product `particles` drift from
    band to band: grey «حموض دهنية + حموض أمينية + سكريات أحادية» → yellow «حموض عضوية + مواد
    كحولية» → light-blue `CH₄` bubbles rising into the dome.
  * **Gas line** (`tube`) from the dome to a stove on the right with a blue flame (`cone`, emissive
    `#4FC3F7`, `scale` ∝ `gas`) and a lamp (`sphere` emissive, intensity ∝ `gas`).
  * **Outlet:** digested slurry flows to a pile labelled «سماد» on the far right.
  * When `oxy = 1`: the dome opens, the purple band fades, an aeration pipe with air bubbles appears
    and the label switches to «تحليل هوائي: النيتروباكتر والزوجليا والنتروسوموناس → مواد غير ضارة
    وأسمدة»; the flame goes out.
* **Rules (illustrative except where marked):**
  * temperature factor `fT = clamp((T-10)/15, 0, 1.4) * (T > 40 ? exp(-(T-40)/3) : 1)` — book value
    **≈ 25 °C** *(book)* gives `fT = 1`.
  * stage rates: `s1 = fT*load/100`, `s2 = s1`, `s3 = s1*(1 - oxy)` (methanogens are strict
    anaerobes).
  * `gas = s3` (relative); methane share readout fixed at «≈ ٦٠٪» (illustrative, with `CO₂` the rest —
    see the added note in the lesson).
  * `fert = 0.3*s1 + 0.7*oxy*s1` (relative amount of fertiliser leaving the outlet).
* **Sliders / toggles:** `load` «كمية المخلفات المضافة يومياً» 0–100 (وحدة نسبية, default 60);
  `T` «درجة الحرارة» 5–45 °س (step 1, default 25); `oxy` toggle «وجود الأكسجين» (default 0);
  `stage` choice «إبراز مرحلة» (كل المراحل / ١ / ٢ / ٣) for highlighting.
* **Readouts:** «معدل إنتاج الغاز الحيوي» `100*gas` (وحدة نسبية); «نسبة الميثان في الغاز» (≈ ٦٠٪);
  «ساعات تشغيل الموقد يومياً» `6*gas` (illustrative); «السماد الناتج» `100*fert` (وحدة نسبية).
* **Guided tour:**
  1. «وعاء بسيط» — default params, highlight tank and inlet. Text: «لا يحتاج إنتاج الميثان إلى
     أكثر من وعاء خاص (Digester) يملأ بالمخلفات المنزلية أو مخلفات الصرف الصحي أو الزراعية.»
  2. «المرحلة الأولى» — `stage = 1`. Text: «تحوّل بكتيريا التحليل المواد العضوية إلى حموض دهنية
     وحموض أمينية وسكريات أحادية (تنفس لاهوائي).»
  3. «المرحلة الثانية» — `stage = 2`. Text: «تنشط أنواع أخرى من البكتيريا فتحوّل هذه النواتج إلى
     حموض عضوية ومواد كحولية.»
  4. «مثال الكتاب: ٢٥ درجة مئوية والميثان» — `stage = 3`, `T = 25`. Text: «ترفع درجة الحرارة في
     الأحواض إلى حوالي ٢٥°س، فتنشط بكتيريا الميثان وتنتج غاز الميثان $CH_{4}$ الذي يجمع في القبة
     ويستخدم في الطبخ والإضاءة والتدفئة (كما في الهند والصين).» Then try `T = 10`.
  5. «في وجود الأكسجين» — `oxy = 1`. Text: «في التحليل الهوائي تنشط النيتروباكتر والزوجليا
     والنتروسوموناس فتؤكسد المخلفات إلى مواد غير ضارة، وقد تنتج أسمدة، لكن لا يتكون الميثان.»

---

## 5. `scenes/u6-dolly-cloning.json` — استنساخ النعجة دوللي خطوة بخطوة

* **Lesson / page:** u6l6, PDF pages 155–156 (fig. 12 and steps ١–٥); block (page 156) placed after
  step ٥ and the added «هل تعلم؟» note about Dolly.
* **What it shows:** the circular layout of fig. 12.
  * **Sheep** built from primitives (body ellipsoid `sphere` scale [1.4,0.9,0.8]; head `sphere`
    r 0.35 scaled [1.3,1,1]; four leg `cylinder`s; ears small `cone`s):
    – **Dorset ewe** (top right): white body `#F5F5F5`, white face; label «نعجة من فصيلة (Dorset)».
    – **Black face egg donor** (top left): woolly white body, black head `#212121`; label «نعجة من
      فصيلة (Black face)».
    – **Black face surrogate** (bottom centre), same look; its belly shows a small embryo at step 4.
    – **Dolly** (bottom right): small lamb, white face; label «نعجة وليدة من فصيلة (Dorset)».
  * **Petri dish** (`cylinder` r 0.8 h 0.12, translucent blue) holding the udder cell (`sphere`
    r 0.3, beige) whose nucleus is **blue** `#1E88E5` (Dorset DNA). Label «خلية جسدية».
  * **Egg cell** (`sphere` r 0.45, orange `#F0A35E`) with a **purple** nucleus `#8E24AA`
    (Black face DNA); a micropipette (`cylinder` r 0.04, long, grey) moves in and sucks the purple
    nucleus out at step 2 (nucleus `position` lerps into the pipette, then `visible: false`);
    label «انتزاع نواة البويضة».
  * **Fusion:** at step 3 the udder cell moves next to the egg; yellow emissive spark `particles`
    (count 30) flash around them (`visible: "step == 3 && fract(t) < 0.5"`); the cells merge
    (`scale` of the small cell → 0 while a blue nucleus appears inside the egg). Label
    «خليتان مندمجتان».
  * **Embryo:** at step 4 a cluster (`repeat` 8 spheres r 0.15 around a centre, each with a tiny
    blue nucleus) — label «الجنين» — travels along a pink `curve` arrow to the surrogate's uterus.
  * **Arrows:** magenta `#D81B60` curved `tube`s as in the book figure connecting the stages.
  * Numbered blue square badges `1`–`5` (`box` + `text`) as in fig. 12.
  * **DNA colour key** (`legend`): blue = «DNA من النعجة (Dorset)», purple = «DNA من النعجة (Black
    face)».
* **Rules:** `step` (choice 1–5) selects which objects are visible and where they are; local
  progress `u = clamp(fract(t/5)*1.25, 0, 1)` animates the motion within the step (loop 5 s).
  Toggle `dna` «إظهار مصدر DNA»: when off, both nuclei are dark grey. Toggle `compare`
  «قارن بالتكاثر الجنسي»: shows a side panel where a sperm + egg (two different colours) give an
  embryo with a striped (mixed) nucleus — to contrast one parent vs two parents.
* **Sliders / toggles:** `step` choice «الخطوة» ١…٥ (default 1); `dna` toggle (default 1);
  `compare` toggle (default 0).
* **Readouts:** numeric readouts are not natural here; instead `text` objects (visible per step):
  «مصدر النواة: النعجة (Dorset)», «البويضة: من النعجة (Black face) بلا نواة»,
  «الأم الحاملة: نعجة (Black face)», and at step 5 «الصفات الوراثية لدوللي = صفات النعجة (Dorset)».
* **Guided tour:**
  1. «الخلية الجسدية» — `step = 1`. Text: «تؤخذ خلية من ضرع نعجة (Dorset) وتوضع في وسط غذائي فقير
     جداً، فيتوقف انقسامها ونشاط جيناتها وتبقى نواتها سليمة.»
  2. «بويضة بلا نواة» — `step = 2`, highlight pipette. Text: «في الوقت نفسه تؤخذ بويضة غير مخصبة
     من نعجة (Black face) وتنتزع نواتها بما فيها DNA، فتبقى بويضة فارغة فيها كل المواد اللازمة لإنتاج
     جنين.»
  3. «النبض الكهربائي» — `step = 3`. Text: «يطلق نبض كهربائي يحاكي ما يحدث أثناء الإخصاب، فتندمج
     نواة الخلية الجسدية مكان نواة البويضة وتصبح كاللاقحة.»
  4. «مثال الكتاب: بعد حوالي ستة أيام» — `step = 4`. Text: «بعد حوالي ستة أيام يزرع الجنين الناتج في
     رحم نعجة أخرى من فصيلة (Black face).»
  5. «ولادة دوللي» — `step = 5`, `dna = 1`, then `compare = 1`. Text: «ولدت نعجة (Black face) نعجة
     بيضاء الوجه من فصيلة (Dorset) سميت دوللي، تماثل في صفاتها الوراثية صاحبة الخلية الجسدية. قارن:
     في التكاثر الجنسي تأتي الصفات من أبوين.»

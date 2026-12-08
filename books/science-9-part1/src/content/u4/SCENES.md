# Unit 4 «الإنسان والفضاء الكوني»: 3D scene proposals

Four scenes; each has a `scene3d` placeholder in the lesson JSON (`origin: added`). Background for
all: night sky `#05070F`, no grid. Colours: Sun `#FDB813` (emissive), Earth `#2E86DE` with green
`#27AE60` patches, Moon `#BDC3C7`, stars white dots, Milky Way particles `#F5F0E1`, Andromeda
`#D6C7F7`, satellites `#ECF0F1` with blue panels `#1F4E99`, rocket flame `#E67E22`.
Real proportions are impossible on one screen, so every scene uses a logarithmic zoom or separate
«stages» and states the true numbers in readouts.

---

## 1. `scenes/u4-cosmic-scale.json`: from the Earth to the galaxies (light units)

- **Lesson / page:** u4l1, PDF p72, after the definitions box and the light-year note.
- **What it shows:** one camera that zooms out through five stages, chosen with a slider `stage`
  (0–4, step 0.01, so the change is smooth); each object fades in/out with `opacity` expressions of
  `stage`:
  0. Earth and Moon (sphere r 1 and r 0.27, Moon orbit radius 6 drawn as a `ring`).
  1. Inner solar system: Sun (emissive sphere), Earth on its orbit, a light pulse (small yellow
     sphere) travelling Sun → Earth in 8 min 20 s of «scene time» (time scaled, see readouts).
  2. The whole solar system as a tiny disc of orbits around the Sun.
  3. The Milky Way: `particles` 4000 dots in a two-armed spiral
     (`r = 0.3 + 6·i/n`, `θ = 2·ln(r)·1.6 + π·(i mod 2) + 0.4·rand(i)`, thickness ±0.15) with a red
     marker «مجموعتنا الشمسية هنا» on an arm at 2/3 of the radius.
  4. The Local Group: the Milky Way disc on one side, Andromeda (larger tilted spiral of `particles`)
     at a scaled distance, plus two small blobs «سحابتا ماجلان» near the Milky Way.
- **Params:** `stage` «مستوى التكبير», 0–4, step 0.01, value 0; toggle `light` «أرسل نبضة ضوء»
  (a bright dot that travels from the current centre object to the next one).
- **Vars / readouts (true values, by stage, chosen with nested `?:` on `round(stage)`):**
  «المسافة المعروضة» : الأرض–القمر ٣٨٤ ألف كم = ١٫٢٨ ثانية ضوئية؛ الشمس–الأرض ١٥٠ مليون كم =
  ٨٫٣ دقيقة ضوئية؛ قطر مدار نبتون ≈ ٩ ساعات ضوئية؛ قطر مجرة درب التبانة ≈ ١٠٠ ألف سنة ضوئية؛
  المسافة إلى الأندروميدا ≈ ٢٫٥ مليون سنة ضوئية. A second readout converts to km with
  `c = 300000` km/s (e.g. light-year = `c·365.25·86400` ≈ 9.46 × 10¹² km).
- **Guided tour (Arabic):**
  1. «الأرض والقمر: يقطع الضوء المسافة بينهما في أكثر من ثانية بقليل، أي نحو ١٫٣ ثانية ضوئية.»
     (`stage` = 0, `light` = 1)
  2. «الشمس نجم، وضوؤها يصل إلى الأرض في نحو ٨ دقائق و٢٠ ثانية، أي أن الشمس تبعد عنا نحو ٨٫٣
     دقيقة ضوئية (١٥٠ مليون كم).» (`stage` = 1)
  3. «ابتعد أكثر: المجموعة الشمسية كلها نقطة صغيرة داخل مجرة درب التبانة، التي يبلغ قطرها نحو ١٠٠
     ألف سنة ضوئية. لذلك تقاس المسافات بين النجوم بالسنة الضوئية (اختبر نفسك س١ أ).» (`stage` = 3)
  4. «هذه مجرة المرأة المسلسلة (الأندروميدا)، أقرب مجرة حلزونية كبيرة إلينا، على بعد نحو ٢٫٥ مليون
     سنة ضوئية. والكون يضم عدداً هائلاً من المجرات: المجرة هي وحدة بنائه.» (`stage` = 4)
- **Camera:** perspective, position driven by `stage` (`[0, 3 + 2·stage, 10 + 4·stage]` scaled per
  stage), target origin, fov 45.

---

## 2. `scenes/u4-star-planet-moon.json`: star, planet and moon

- **Lesson / page:** u4l1, PDF p72 (activity questions «ما مركز المجموعة الشمسية؟ هل هو نجم أم كوكب أم
  قمر؟» and «ما الفرق بين الكوكب والنجم والقمر؟»).
- **What it shows:** the Sun at the origin (emissive sphere r 1.5, with a soft glow `sphere` r 1.9,
  opacity 0.2); the Earth (r 0.4) on a circular orbit of radius 6; the Moon (r 0.12) orbiting the Earth
  at radius 1.2. A point light at the Sun lights the Earth and Moon so that their night halves are
  dark (lit side always towards the Sun). Optional light rays: `arrow`s from the Sun to the Earth and
  reflected `arrow`s from the Earth to the Moon / to a distant observer.
- **Motion:** Earth angle `θE = 2π·t/TE`, Moon angle `θM = 2π·t/TM` with `TE = 36 s` («سنة») and
  `TM = TE/12.4` («شهر»).
- **Params:** `speed` «سرعة الزمن», 0–3, value 1; toggle `rays` «إظهار مسار الضوء»; toggle `names`
  «إظهار الأسماء والتعريفات» (text labels: «نجم: يشع الضوء بذاته»، «كوكب: يدور حول النجم ويعكس ضوءه»،
  «قمر: يدور حول الكوكب»).
- **Readouts:** «أيام السنة المعروضة» (`365.25·fract(t/TE)`), «طور القمر» (angle between Sun–Earth and
  Earth–Moon in degrees).
- **Guided tour (Arabic):**
  1. «في المركز الشمس: كتلة غازية ملتهبة يشع منها الضوء والحرارة من ذاتها، فهي نجم، والنجم الوحيد
     في مجموعتنا الشمسية.»
  2. «الأرض كوكب: جسم معتم يدور حول الشمس، نصفه المواجه للشمس مضيء ونصفه الآخر مظلم.» (`rays` = 1)
  3. «القمر تابع يدور حول الأرض ويعكس ضوء الشمس إلينا، لذلك تتغير أطواره.» (highlight Moon)
  4. «القمر الطبيعي من خلق الله، والقمر الصناعي من صنع الإنسان، وكلاهما يدور حول الأرض متأثراً
     بجاذبيتها (تقويم الوحدة س١ جـ).»
- **Camera:** perspective [0, 9, 12], target origin, fov 45.

---

## 3. `scenes/u4-rocket-to-orbit.json`: how a rocket puts a satellite in orbit

- **Lesson / page:** u4l2, PDF p76, after نشاط (١) (شكل ٣، ٤: «ما فائدة الصاروخ بالنسبة للقمر الصناعي؟»).
- **What it shows:** the Earth (sphere r 2, blue/green) with a thin atmosphere shell (r 2.15,
  opacity 0.15) and a tall «mountain» at the top (Newton's cannon idea). A satellite (small box with
  two blue panel planes) is released horizontally from the top at speed `v`. Its path is integrated
  in closed form for the circular/elliptic case and drawn with a `trail`; when it hits the Earth it
  stops. A second stage shows the rocket: a `cylinder` + `cone` rising vertically from the launch pad
  then turning horizontal, with flame `cone` (emissive orange) while `t < burn`.
- **Rules:** scaled units, `GM = 1`, release radius `r0 = 2.3`. Circular speed `vc = sqrt(GM/r0)`,
  escape speed `ve = sqrt(2)·vc`. Orbit from specific energy `ε = v²/2 − GM/r0`, semi-major axis
  `a = −GM/(2ε)`, eccentricity `e = |r0·v²/GM − 1|`; position by the polar equation
  `r(φ) = a(1 − e²)/(1 + e·cos(φ − φ0))` with `φ` advanced by Kepler's law (or a simple per-frame
  integration using `t`, accepted as an approximation). Above `ve` the path is drawn as a hyperbola
  leaving the scene.
- **Params:** `v` «سرعة القمر الصناعي عند إطلاقه» 0.3–1.6 (as a multiple of `vc`), step 0.01,
  value 0.7; toggle `rocket` «إظهار الصاروخ»; toggle `atm` «إظهار الغلاف الجوي».
- **Readouts:** «السرعة المدارية المطلوبة قرب الأرض ≈ ٧٫٩ كم/ث» (constant text), «سرعة الإطلاق
  الحالية» = `v·7.9` km/s, «النتيجة»: يسقط إلى الأرض / يدور في مدار / يفلت من جاذبية الأرض
  (`v < 1`, `1 ≤ v < 1.414`, `v ≥ 1.414`; for 0.97–1.0 say «يدور في مدار بيضاوي منخفض»).
- **Guided tour (Arabic):**
  1. «لو أُطلق القمر الصناعي بسرعة صغيرة لسقط على الأرض بفعل جاذبيتها.» (`v` = 0.6)
  2. «لذلك نحتاج إلى الصاروخ: يحمل القمر الصناعي خارج الغلاف الجوي ويكسبه سرعة كبيرة جداً.»
     (`rocket` = 1)
  3. «عند سرعة نحو ٧٫٩ كم/ث يسقط القمر الصناعي حول الأرض باستمرار دون أن يصل إليها: إنه يحوم في
     مداره متأثراً بجاذبيتها، كما في تعريف القمر الصناعي.» (`v` = 1)
  4. «إذا زادت السرعة كثيراً (نحو ١١٫٢ كم/ث) يفلت القمر من جاذبية الأرض ويتجه إلى أجرام أخرى، كما
     تفعل المجسات المرسلة إلى المريخ والمشتري.» (`v` = 1.45)
- **Camera:** perspective [0, 0, 12], target [0, 0, 0], fov 45; Earth in the lower-middle third.

---

## 4. `scenes/u4-space-vehicles.json`: the means of space exploration

- **Lesson / page:** u4l2, PDF p76, after نشاط (٢) (and before the summary, which defines them).
- **What it shows:** the Earth (r 2) with the Moon (r 0.55) at a scaled distance of 9, and four
  vehicles, each a simple model built from boxes, cylinders and planes:
  - a **satellite** (قمر صناعي) on a circular orbit r 3.2 round the Earth, white panels, label «غير مأهول»;
  - a **space station / laboratory** (مختبر فضائي) on a lower orbit r 2.7: a cross of cylinders with
    large panels, a blinking dot «رواد الفضاء على متنه»;
  - a **probe** (مجس فضائي) on an orbit round the Moon r 1.0;
  - the **space shuttle** (المكوك الفضائي): on a choice param it launches vertically with two side
    boosters (they separate and fall), reaches the station's orbit, then glides back and lands on a
    runway like an aeroplane (path made of `curve` segments, position chosen by phase `fract(t/30)`).
- **Params:** choice `focus` «ركّز على»: القمر الصناعي / المختبر الفضائي / المجس الفضائي / المكوك
  الفضائي (moves the camera target and highlights the object); toggle `manned` «لوّن حسب: مأهول /
  غير مأهول» (green = manned, grey = unmanned); slider `speed` 0–3.
- **Readouts:** «الوسيلة»، «مأهولة؟ نعم/لا»، «أين تدور؟ حول الأرض / حول القمر»، «تعود إلى الأرض؟»
  (text via `visible` expressions on `text` objects, one per focus value).
- **Guided tour (Arabic):**
  1. «القمر الصناعي تابع من صنع الإنسان يدور حول الأرض، لا يحمل بشراً، ويزودنا بمعلومات عن الفضاء
     والطقس وينقل الصوت والصورة.» (`focus` = 0)
  2. «المختبر الفضائي محطة تبقى في مدارها حول الأرض لإجراء التجارب، وينتقل إليها رواد الفضاء بمركبات
     خاصة.» (`focus` = 1)
  3. اختبر نفسك س٢ (أ): «مركبة تدور حول القمر ولا تحمل بشراً: إنها مجس فضائي، مركبة آلية غير مأهولة.»
     (`focus` = 2, `manned` = 1)
  4. اختبر نفسك س٢ (جـ): «المكوك الفضائي ينطلق من الأرض كالصاروخ ويعود إليها كالطائرة.» (`focus` = 3,
     `playing` true from the launch phase)
- **Camera:** perspective [0, 6, 14], target on the focused object, fov 45.

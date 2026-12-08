# Unit 1 — 3D scene proposals (QScene)

Five interactive scenes for «الجهاز العصبي». A `scene3d` placeholder block (`origin: "added"`)
is already inserted in the lesson at the place given below. Labels, readouts and tour texts are
in Arabic; numbers use the book's values (−٧٠ / +٣٠ ميللي فولت، ١٢٠ و ٢,٣ م/ث، ١٠٠ مليون عصوية و٥
ملايين مخروطية). UI accent colour: the unit colour `#2B5BA8`. Biology has no worked numeric
examples, so the "book numbers" step of each tour reproduces the values or the numbered steps the
book prints.

Colour code used in all scenes (matches the book figures): Na⁺ = magenta `#D63AA0`,
K⁺ = green `#2FB35A`, Ca²⁺ = dark green `#1E7B3C`, neurotransmitter (acetylcholine) = red `#D9342B`,
membrane = pale yellow `#F4E3A1` with blue phosphate heads `#3B6FB6`, nerve cell body = pink
`#E48BB4`, myelin = yellow `#F2C94C`.

---

## 1. `scenes/u1-action-potential.json` — جهد الراحة وجهد الفعل

* **Lesson / page:** u1l2, PDF page 13 (after table 3; figs 7 and 8 on pages 11–12).
* **What it shows:** a 3D slab of axon membrane (6 × 0.6 × 3 units) seen at an angle: a lipid
  bilayer built with `repeat` (two layers of small blue spheres with short yellow tails, 30 × 8 each).
  Embedded in it: 3 voltage-gated Na⁺ channels (purple `tube` pairs that open/close by moving the
  two halves apart), 3 K⁺ channels (green tubes), 1 Na⁺/K⁺ pump (pink box, rotates slightly when
  active). Above the membrane (outside, labelled «السطح الخارجي») many magenta Na⁺ `particles`
  and a row of «+» `text` signs; below (inside, «السطح الداخلي») green K⁺ particles, grey large
  spheres labelled «بروتينات سالبة», and a row of «−» signs. The «+»/«−» rows swap sign during
  depolarization. A `plot` panel on the right draws the membrane potential V(t) (y: −80…+40 mV,
  x: 0…6 ms) with dashed lines at −70 «جهد الراحة» and −55 «عتبة التنبيه», like fig 8. A lightning
  `arrow` «مؤثر» appears at t = 1 ms.
* **Rules (piecewise, time in ms; `S` = stimulus slider in mV):**
  * rest: `V = −70` for `t < 1`.
  * stimulus at t = 1: local depolarization `V = −70 + S` (0.2 ms).
  * if `−70 + S >= −55` (threshold): depolarization `V = −55 + 85*(t−1.2)/0.8` until V = +30 at
    t = 2.0 (Na⁺ channels open; Na⁺ particles flow downward through them); then repolarization
    `V = 30 − 100*(t−2)/1.5` back to −70 at t = 3.5 (Na⁺ channels close, K⁺ channels open; K⁺
    particles flow upward); then the pump runs: every 0.3 ms it moves 3 Na⁺ up and 2 K⁺ down
    (fig 8 label «3Na⁺ / 2K⁺»), V stays −70.
  * if below threshold: `V` decays back exponentially `V = −70 + S*exp(−(t−1.2)/0.3)`, no channel
    opens (no action potential).
  * the «+»/«−» signs are flipped while `V > 0`.
* **Sliders / toggles:** `S` شدة المؤثر 0–30 mV (step 1, default 25); `speed` سرعة العرض
  0.1–1 (default 0.25); toggle `charges` إظهار الشحنات (default on); toggle `pump` تشغيل مضخة
  الصوديوم – بوتاسيوم (default on; when off, after several stimuli the Na⁺ count inside grows and
  the resting line drifts upward a little, showing why the pump is needed).
* **Readouts:** فرق الجهد V (mV, integer); المرحلة (جهد الراحة / زوال الاستقطاب / إعادة
  الاستقطاب / عودة جهد الراحة); التغير في الجهد = V − (−70) (mV); قنوات الصوديوم (مفتوحة/مغلقة);
  قنوات البوتاسيوم (مفتوحة/مغلقة).
* **Guided tour:**
  1. «جهد الراحة» — t = 0. Text: «السطح الخارجي موجب والداخلي سالب (الاستقطاب)، وفرق الجهد –٧٠
     ميللي فولت بسبب البروتينات السالبة داخل الليفة وعمل مضخة الصوديوم – بوتاسيوم.»
  2. «زوال الاستقطاب (أرقام الكتاب)» — S = 25, play to t = 2. Text: «تنفتح قنوات الصوديوم فتدخل
     أيونات $Na^{+}$ ويرتفع الجهد من –٧٠ إلى +٣٠ ميللي فولت، أي يتغير بمقدار ١٠٠ ميللي فولت.»
  3. «إعادة الاستقطاب» — play to t = 3.5. Text: «تُغلق قنوات الصوديوم وتنفتح قنوات البوتاسيوم
     فتخرج أيونات $K^{+}$ وينخفض الجهد.»
  4. «عودة جهد الراحة» — play to t = 5. Text: «تُخرج المضخة ٣ أيونات صوديوم وتُدخل أيونين من
     البوتاسيوم فتعود الليفة إلى جهد الراحة.»
  5. «عتبة التنبيه» — S = 10. Text: «مؤثر ضعيف لا يصل بالجهد إلى العتبة (–٥٥) فلا يتكون جهد فعل.»

## 2. `scenes/u1-impulse-conduction.json` — النقل الموضعي والنقل القفزي

* **Lesson / page:** u1l2, PDF page 14 (figs 9 and 10).
* **What it shows:** two horizontal axons (pink `tube`, radius 0.15, length 10 units) side by side,
  each starting from a pink neuron cell body (sphere with short dendrite `rod`s) on the left.
  Top: «ليفة غير ميلينية» — bare tube. Bottom: «ليفة ميلينية» — the same tube covered by 9 yellow
  myelin cylinders (radius 0.25, length 0.95) with 0.1 gaps = nodes of Ranvier «عقد رانفية».
  The action-potential zone is a glowing magenta ring (`surface` torus) with «+» outside / «−»
  inside flipped; behind it a fading green ring = repolarization zone «إعادة الاستقطاب».
  Top ring moves continuously; bottom ring appears only at the nodes and jumps node to node
  (with a short arc `arrow` «قفز» between nodes). Small curved `arrow`s show local currents ahead
  of the zone in the top fiber («التأثير الدائري الموضعي»).
* **Rules:** real speeds from the book `v1 = 2.3 m/s` (non-myelinated), `v2 = 120 m/s`
  (myelinated). Real travel time over length `L`: `t1 = L / 2.3`, `t2 = L / 120`. On screen
  both fibers are 10 units long and the animation time is scaled so that the top ring takes
  `T = 8 s` for the whole length; the bottom ring then takes `8 * t2/t1 = 8 * 2.3/120 ≈ 0.15 s`
  (use the slow-motion slider to see the jumps). Energy readout (relative): number of membrane
  patches depolarized — top: 100 patches; bottom: only the 10 nodes («أقل استهلاكاً للطاقة»).
* **Sliders / toggles:** `L` طول الليفة 0.1–1.5 m (step 0.1, default 1); `slow` إبطاء الليفة
  الميلينية 1–50× (default 20); toggle `currents` إظهار التيارات الموضعية (default on); toggle
  `race` تشغيل السباق.
* **Readouts:** زمن الانتقال في الليفة غير الميلينية t1 = L/2.3 (s, 3 d.p.); زمن الانتقال في
  الليفة الميلينية t2 = L/120 (ms, 1 d.p.); النسبة t1/t2 = 120/2.3 ≈ 52.2; عدد المناطق التي يزول
  استقطابها في كل ليفة.
* **Guided tour:**
  1. «التأثير الدائري الموضعي» — top fiber only. Text: «زوال الاستقطاب في نقطة يُثير النقطة
     المجاورة فتنفتح قنوات الصوديوم فيها، وتعود النقطة السابقة إلى الاستقطاب.»
  2. «النقل القفزي» — bottom fiber only, slow = 50. Text: «في الليفة الميلينية ينتقل زوال
     الاستقطاب من عقدة رانفية إلى أخرى لأن غلاف الميلين يعزل المحور كهربائياً.»
  3. «سباق (أرقام الكتاب)» — L = 1, race on. Text: «في ليفة طولها متر واحد يحتاج السيال إلى
     نحو ٠,٤٣ ثانية بسرعة ٢,٣ م/ث، وإلى نحو ٨ ميللي ثوانٍ فقط بسرعة ١٢٠ م/ث: أسرع بنحو ٥٢ مرة.»
  4. «الطاقة» — show patch counters. Text: «يزول الاستقطاب في العقد فقط، لذلك النقل القفزي أقل
     استهلاكاً للطاقة.»

## 3. `scenes/u1-synapse.json` — التشابك العصبي

* **Lesson / page:** u1l2, PDF page 15 (fig 11, the four numbered changes on pages 14–15).
* **What it shows:** a large yellow presynaptic terminal button «زر طرفي» (half-sphere `surface`,
  radius 2) at the top, its membrane «الغشاء قبل التشابكي» facing down; a 0.4-unit gap «الشق
  التشابكي»; below it a flat pink postsynaptic membrane «الغشاء بعد التشابكي» (bilayer as in
  scene 1) carrying 6 red receptor cups «مستقبلات» each attached to a Na⁺ channel (pink tube that
  opens when a transmitter sits in its cup). Inside the button: 12 brown vesicles «حويصلات
  تشابكية» (spheres, radius 0.25) each holding ~10 red dots (acetylcholine, `particles`); 3 Ca²⁺
  channels on the presynaptic membrane with dark-green Ca²⁺ particles outside. Blue «Y»-shaped
  objects in the cleft = enzyme «أستيل كولين استريز». An impulse arrives as a magenta glow moving
  down the axon from the top (`arrow` «سيال عصبي»).
* **Rules (one cycle, t in s):**
  1. t = 0–1: impulse arrives; Ca²⁺ channels open; `nCa` Ca²⁺ particles enter (`nCa = 3*Ca`).
  2. t = 1–2: vesicles released = `round(2*Ca)` (Ca = Ca²⁺ slider); each moves to the membrane,
     fuses (sphere flattens into the membrane) and releases its dots into the cleft (diffusion
     with random velocity, bounded to the cleft).
  3. t = 2–3: each transmitter dot that reaches a free receptor binds; channel opens; Na⁺
     particles pass down; a gauge shows the postsynaptic potential rising; if ≥ 3 channels are open
     at once → «زوال الاستقطاب – سيال عصبي في الخلية بعد التشابكية» (magenta glow runs away).
  4. t = 3–5: enzymes split bound/free transmitters into two small pieces «حمض الخليك» and
     «كولين»; channels close; the choline pieces drift back up into the button (re-uptake) and
     reassemble into a new vesicle.
  * toggle `inhibitory`: transmitter colour becomes blue, binding opens no Na⁺ channel (shown as
     a small "lock" on the channel) → no impulse after the synapse.
  * toggle `blocker` (مثبط الإنزيم، مثل بعض المبيدات الحشرية): enzymes greyed out, step 4 does
     not happen → channels stay open, repeated impulses (links to «قضية للبحث» on drugs).
* **Sliders / toggles:** `Ca` تركيز الكالسيوم خارج الغشاء 0–5 (arbitrary units, default 3);
  `rate` عدد السيالات في الثانية 0.2–2 (default 0.5); toggles `inhibitory`, `blocker`.
* **Readouts:** عدد أيونات الكالسيوم الداخلة; عدد الحويصلات المتحررة; جزيئات الناقل في الشق;
  القنوات المفتوحة (من ٦); حالة الغشاء بعد التشابكي (مستقطب / زوال استقطاب).
* **Guided tour (the book's four numbered changes):**
  1. «(١) دخول الكالسيوم» — Text: «عند وصول السيال تنفتح قنوات الكالسيوم فتنتشر أيوناته إلى
     داخل الغشاء قبل التشابكي.»
  2. «(٢) تحرر النواقل» — Text: «تلتحم الحويصلات التشابكية بالغشاء بمساعدة الكالسيوم وتحرر
     النواقل العصبية في الشق التشابكي.»
  3. «(٣) زوال الاستقطاب» — Text: «يرتبط الناقل بالمستقبلات فتنفتح قنوات الصوديوم في الغشاء بعد
     التشابكي وتدخل أيونات $Na^{+}$ فيمر السيال.»
  4. «(٤) إبطال التأثير» — Text: «يحطم أنزيم أستيل كولين استريز الأستيل كولين إلى حمض الخليك
     والكولين، ويُعاد امتصاص الكولين لبناء ناقل جديد؛ لذلك مفعول الأستيل كولين مؤقت.»
  5. «ناقل مثبط» — inhibitory on. Text: «الناقل المثبط يمنع انتقال السيال إلى الخلية بعد التشابكية.»

## 4. `scenes/u1-eye-vision.json` — تكوّن الصورة في العين

* **Lesson / page:** u1l3, PDF page 24 (after the rods/cones list; figs 17 and 18).
* **What it shows:** a large eyeball (sphere radius 2.4 units = 2.4 cm) cut in half along the
  horizontal plane so the inside is visible: outer white sclera «الصلبة» with transparent bulging
  cornea «القرنية» in front, a dark brown choroid «المشيمية» layer, an inner yellow retina
  «الشبكية» layer, a darker yellow spot on the axis «البقعة الصفراء», the optic nerve «العصب
  البصري» (yellow `tube`) leaving slightly off-axis at the blind spot «البقعة العمياء». In front:
  the iris «القزحية» (coloured ring `surface` with a variable inner radius = pupil «الحدقة»), the
  lens «العدسة» (ellipsoid, transparent, held by thin `rod` ligaments to ciliary muscles «العضلات
  الهدبية»), clear vitreous body «المادة الزجاجية». Outside, on the axis, an upright candle /
  green arrow object at distance `d`. Three light rays (`curve`, yellow) leave the object's tip:
  through the lens centre, parallel-then-through-focus, and through the near focus; they meet
  on the retina where a small inverted copy of the object appears («صورة مقلوبة مصغرة»).
  Optional inset (`toggle cells`): a magnified patch of retina like fig 18 — 3 rods converging on one
  bipolar cell, 3 cones (blue, green, red) each with its own bipolar cell, then ganglion cells and
  optic-nerve fibres; flashes run along the active pathway.
* **Rules:** lens-to-retina distance fixed `di = 1.7 cm`. Thin-lens: `1/f = 1/d + 1/di`
  (d, di in cm) → lens power `P = 100/f` dioptres. Lens visual thickness `= 0.35 + 0.012*(P − 58.8)`
  (so it bulges more for near objects: «يزيد تحدبها لرؤية الأجسام القريبة»). Image height
  `hi = h * di / d` (inverted). Pupil diameter `p = 8 − 6*B` mm where `B` = brightness 0…1.
  Active receptors: `B < 0.2` → rods only (image drawn in grey shades, peripheral retina lights),
  `B ≥ 0.2` → cones (image in colour, central retina lights). Accommodation is capped at
  `P_max ≈ 68.8` dioptres (the value for `d = 10 cm`, the near point; `P = 58.8` for a very far
  object), which is why the `d` slider stops at 10 cm.
* **Sliders / toggles:** `d` بعد الجسم 10–600 cm (log slider, default 50); `h` طول الجسم 5–50 cm
  (default 20); `B` شدة الإضاءة 0–1 (default 0.7); toggle `cells` تكبير خلايا الشبكية; toggle
  `labels` أسماء الأجزاء.
* **Readouts:** بعد الجسم d (cm); البعد البؤري للعدسة f (cm, 2 d.p.); قوة العدسة P (ديوبتر);
  طول الصورة على الشبكية hi (mm, 2 d.p.) وهي مقلوبة; قطر الحدقة (mm); الخلايا العاملة
  (عصوية / مخروطية).
* **Guided tour:**
  1. «مسار الضوء» — d = 200. Text: «يمر الضوء بالقرنية ثم الحدقة ثم العدسة التي تجمعه وتسقطه على
     الشبكية، فتتكون صورة مقلوبة مصغرة.»
  2. «جسم قريب» — animate d from 600 to 25. Text: «كلما اقترب الجسم زادت العضلات الهدبية تحدب
     العدسة لتبقى الصورة واضحة على الشبكية.»
  3. «الحدقة والضوء» — animate B from 1 to 0.1. Text: «في الضوء الخافت تتسع الحدقة لتدخل كمية أكبر
     من الضوء، وفي الضوء الساطع تضيق.»
  4. «العصي والمخاريط (أرقام الكتاب)» — B = 0.1 then 0.8, cells on. Text: «في كل عين نحو ١٠٠ مليون
     خلية عصوية تعمل في الضوء الخافت ولا تميز الألوان، ونحو ٥ ملايين خلية مخروطية تعمل في الضوء
     الساطع وتميز الألوان؛ كل مخروطية تتصل بخلية ثنائية القطب واحدة فتكون الرؤية حادة.»

## 5. `scenes/u1-ear-hearing.json` — رحلة الصوت في الأذن

* **Lesson / page:** u1l5, PDF page 30 (after the hearing steps; figs 21 and 22).
* **What it shows:** a cut-away ear like fig 21: skin-coloured pinna «صوان الأذن» (`surface`),
  the external canal «القناة السمعية» (tube), the eardrum «غشاء الطبلة» (thin disc that bulges
  in/out), the three ossicles «المطرقة، السندان، الركاب» (three small linked bodies: club, anvil,
  stirrup shapes made of `rod`s and spheres) in the air-filled middle ear, the Eustachian tube
  «قناة استاكيوس» running down to the throat, the oval window «الكوة البيضية» (small membrane
  the stapes pushes), the cochlea «القوقعة» (snail `tube` 2.5 turns) with a toggle to **uncoil** it
  into a straight tapered channel showing fluid «السائل اللمفي» and a row of 40 hair cells
  «خلايا شعرية» (`rod`s with tufts); the auditory nerve «العصب السمعي» leaving the cochlea; the
  semicircular canals «القنوات الهلالية» (three loops, greyed out — balance is not part of this
  scene). Sound waves: `particles` in the canal bunching into compressions and rarefactions moving
  at visual speed toward the eardrum.
* **Rules:** displacement of the eardrum and ossicles `x = A*sin(2*pi*f_vis*t)` with
  `f_vis = 1 + 2*log10(f/20)` Hz on screen (slowed). Ossicle chain moves in phase; the stapes pushes
  the oval window; a pressure wave runs along the uncoiled cochlea and peaks at position
  `s = 1 − log10(f/20)/3` of its length from the base, clamped to 0…1 (high pitches near the
  base, low near the apex — place theory, a simplified extension beyond the book). For
  `f > 20000` Hz the human hair cells do not respond (readout «لا يسمعه الإنسان»). Hair cells within ±0.05 of `s`
  bend and fire: magenta pulses travel up the auditory nerve to a small brain icon «مركز السمع».
  Toggle `torn` (تمزق الطبلة): eardrum amplitude ×0.2, hair-cell response weak, readout «السمع
  ضعيف». Audible check: human hears `20 ≤ f ≤ 20000`; dog `67 ≤ f ≤ 45000`; cat `45 ≤ f ≤ 64000`
  (approximate values used in the «قضية للبحث» answer).
* **Sliders / toggles:** `f` تردد الصوت 20–60000 Hz (log, default 1000); `A` شدة الصوت 0–1
  (default 0.6); toggles `uncoil` فرد القوقعة, `torn` تمزق الطبلة, `labels`.
* **Readouts:** التردد (Hz); مكان أقصى اهتزاز في القوقعة (% من القاعدة); هل يسمعه الإنسان؟
  نعم/لا; هل يسمعه الكلب؟ نعم/لا; حالة الطبلة (سليمة/ممزقة).
* **Guided tour (the book's hearing steps):**
  1. «الأذن الخارجية» — Text: «يجمع صوان الأذن الأمواج الصوتية وتنقلها القناة السمعية إلى الطبلة
     فتهتز.»
  2. «العظيمات الثلاث» — highlight ossicles. Text: «يحرك اهتزاز الطبلة المطرقة ثم السندان ثم
     الركاب، وتعادل قناة استاكيوس الضغط على جانبي الطبلة.»
  3. «القوقعة والسيال العصبي» — uncoil on. Text: «تنتقل الاهتزازات عبر الكوة البيضية إلى سائل
     القوقعة فتتأثر الخلايا الشعرية وتتحول الاهتزازات إلى سيالات تنتقل في العصب السمعي إلى مركز
     السمع.»
  4. «تمزق الطبلة» — torn on. Text: «إذا تمزقت الطبلة لا تنتقل الاهتزازات جيداً فتقل القدرة على
     السمع.»
  5. «مدى السمع (قضية للبحث)» — f = 30000. Text: «يسمع الإنسان من نحو ٢٠ إلى ٢٠٠٠٠ هيرتز؛ هذا
     الصوت (٣٠٠٠٠ هيرتز) لا يسمعه الإنسان لكن يسمعه الكلب والقط.»

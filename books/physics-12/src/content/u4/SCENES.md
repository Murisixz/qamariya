# Unit 4 «الأجهزة الإلكترونية» — 3D scene proposals

Six scenes. Each has a `scene3d` placeholder block already inserted in the lesson file (listed
below). Constants used by the book in this unit: speed of radio waves / light
c = ٣ × ١٠^٨ m/s; TV picture = ٦٥٠ lines scanned in ١/٢٥ s (25 pictures per second); persistence
of vision threshold ≈ ١٦ Hz. Electron data (not in this unit, standard): e = 1.6×10⁻¹⁹ C,
m = 9.1×10⁻³¹ kg.

Colour conventions for all scenes: electrons `#4FC3F7` (small glowing dots), positive ions
`#EF5350`, deflection plates `#B0BEC5` metal, coils `#C77D1A` copper, phosphor glow `#7CFC7C`,
radio waves `#7A4FA0` (unit colour), background `#0E1626`.

---

## 1. `scenes/u4-crt.json` — أنبوبة أشعة الكاثود والانحراف

* **Lesson / page:** u4l2, placeholder on PDF p.92 (figure ٣ on p.91).
* **What it shows:** a horizontal glass tube (transparent `opacity 0.15`): narrow neck on the left
  widening into a cone and a flat round screen on the right (disc, radius 3, phosphor `#103010`).
  Inside the neck the electron gun: heating filament (small red torus), cathode (short cylinder),
  control grid (ring), anode (2 cylinders). After the gun, two pairs of deflection plates:
  vertical plates **س١، س٢** (planes normal to x … they push the beam left/right) and horizontal
  plates **ص١، ص٢** (push up/down), each labelled. A stream of electron particles flies from the
  cathode through the plates to the screen; where they hit, a bright green spot glows and leaves a
  fading `trail` (persistence of the phosphor). Thin black-ish carbon layer drawn on the cone's
  inner wall with label «مستحلب الكربون».
* **Physics driving the motion:**
  * speed after the anode: `v = sqrt(2 e Va / m)`
  * inside plates of length `l = 2 cm`, separation `d = 1 cm`: `a = e V / (m d)`, time
    `tp = l / v`
  * spot displacement on the screen at distance `L = 20 cm` from the plates:
    `Y = l L Vy / (2 d Va)`, `X = l L Vx / (2 d Va)` (scaled ×10 for display)
  * AC option on the X plates: `Vx(t) = V0 sin(2π f t)`; with the phosphor trail the spot is seen as
    a line when `f > 16 Hz` (slow-motion factor applied to time).
* **Sliders:** `Va` accelerating voltage 500–3000 V (default 1500); `Vx` −200…200 V (0);
  `Vy` −200…200 V (0); toggle `ac` «تيار متردد على س١، س٢» (0/1); `f` 1–40 Hz (5).
* **Readouts:** electron speed `v` (×10⁷ m/s); spot displacement X, Y on the screen (cm);
  «يرى المشاهد: نقطة / خطاً» = `f > 16 ? "خط" : "نقطة"` (as two readouts 0/1 if strings are not
  supported).
* **Guided tour:**
  1. «هذه أنبوبة أشعة الكاثود: البندقية الإلكترونية في الطرف الضيق تطلق حزمة من الإلكترونات نحو الشاشة المغطاة بمادة فلوريسية فتظهر نقطة مضيئة.» (all voltages 0)
  2. «زد جهد اللوحين ص١، ص٢: المجال الكهربائي بينهما رأسي فينحرف الشعاع إلى أعلى أو أسفل.» (`Vy` = 150)
  3. «الآن صل اللوحين س١، س٢ بتيار متردد بطيء: تتحرك النقطة يميناً ويساراً.» (`ac`=1, `f`=3, `Vy`=0)
  4. «ارفع التردد فوق ١٦ هرتز: بسبب مداومة الرؤية ترى العين خطاً أفقياً مضيئاً.» (`f`=30)

## 2. `scenes/u4-oscilloscope.json` — كاشف الذبذبات وجهد أسنان المنشار

* **Lesson / page:** u4l3, placeholder on PDF p.93 (figures ٤ and ٥).
* **What it shows:** the oscilloscope screen as a large rounded rectangle (8 × 6 units) with a grid
  (the CRT tube itself drawn small and faded behind it). Left of the screen a `plot` panel shows
  the sawtooth time-base voltage (Vx vs t) with a moving marker; below it a second `plot` shows the
  unknown voltage (Vy vs t). The glowing spot draws the trace on the screen with a `trail`
  (length ≈ 2 sweeps), so a stationary curve appears only when the ratio is an integer.
* **Physics:**
  * time base (دائرة المسح): `x(t) = -4 + 8 * fract(fs * t)` (rises linearly, drops suddenly to
    the left edge — «أسنان المنشار»)
  * signal on ص١، ص٢: `y(t) = A * sin(2π f t)`; choice «مركبة»:
    `y = A*(0.7 sin(2π f t) + 0.3 sin(2π 3f t))`
  * the trace is stationary when `f / fs` is a whole number → number of cycles on screen = f / fs.
  * a global slow-motion factor `k` (time scaled by 1/k) so that 50–200 Hz is watchable.
* **Sliders:** `fs` sweep frequency 10–200 Hz (50); `f` unknown frequency 10–400 Hz (100);
  `A` amplitude 0.5–2.8 units (2); choice `wave` «بسيطة / مركبة»; `k` slow-motion 20–200 (100).
* **Readouts:** `f / fs` (2 digits); cycles shown on screen; «ساكن؟» = `abs(f/fs - round(f/fs)) < 0.02`.
* **Guided tour:**
  1. «اللوحان س١، س٢ موصولان بدائرة المسح: تتحرك النقطة من اليسار إلى اليمين ثم تعود فجأة.» (`A`=0)
  2. «صل الجهد المجهول باللوحين ص١، ص٢: ترسم النقطة منحنى الجهد.» (`A`=2, `f`=73)
  3. «غيّر تردد دائرة المسح حتى يسكن المنحنى: عند التساوي أو التضاعف.» (`fs`=73 then try 36.5)
  4. «شكل المنحنى يدل على نوع الاهتزاز: بسيط أو مركب.» (`wave`=مركبة)

## 3. `scenes/u4-radar.json` — محطة الرادار: الصدى وبعد الهدف

* **Lesson / page:** u4l4, placeholder on PDF p.96 (figures ٦ and ٧, worked example p.96).
* **What it shows:** ground plane; a parabolic dish (paraboloid approximated by a `cone`/`ring`
  pair, grey) on a pedestal, slowly rotating (`rotation y = ω t`); a small aircraft (box + wings)
  at distance `d` and height `h`. A radio pulse is drawn as an expanding arc/ring segment
  (`torus` arc, unit colour) travelling from the dish to the plane; on arrival a second, fainter
  ring (echo) travels back. Beside the station a small kinescope screen (box, green phosphor)
  shows a horizontal sweep line with a peak at the left (transmitted pulse) and an echo peak at
  `x ∝ t_echo` (figure ٧). Labels: «المرسل», «المستقبل», «الكاشف (الكينوسكوب)», «موجة مرسلة»,
  «موجة منعكسة».
* **Physics:** `t_echo = 2 d / c` with `c = 3×10⁸ m/s`; `d = c × t / 2`
  («بعد الهدف = السرعة × نصف الزمن»). Display uses a time-scale factor so a 300 km trip takes a few
  seconds: pulse position `r(t) = c_vis * tau` going, `2D - c_vis*tau` returning, `tau = mod(t, T)`.
* **Sliders:** `d` target distance 10–300 km (150); `h` height 1–12 km (8); `rot` dish rotation
  0–30 °/s (10); `slow` slow-motion factor (fixed or 1e5–1e6).
* **Readouts:** round-trip time `2*d*1000/3e8` (ms, 3 digits); target distance from the measured
  time (km); radar wavelength for f = 10⁹ Hz: 0.3 m (static).
* **Guided tour:**
  1. «يرسل المرسل حزمة ضيقة من الموجات اللاسلكية القصيرة جداً من هوائي على شكل قطع مكافئ.»
  2. «تنعكس الموجة عن الطائرة وتعود إلى المستقبل: تظهر قمة الصدى على شاشة الكاشف.»
  3. «أبعد الطائرة: يزداد زمن الذهاب والإياب فتبتعد قمة الصدى على الشاشة.» (`d`=300)
  4. «بعد الهدف = السرعة × نصف الزمن. في مثال الكتاب الزمن ٤/٣٠ ث فالبعد ٢×١٠⁴ كم.»

## 4. `scenes/u4-am-modulation.json` — التعديل: تيار معبر + تيار حامل = تيار معدل

* **Lesson / page:** u4l5, placeholder on PDF p.98 (figure ٨).
* **What it shows:** three stacked `plot` panels in 3D, left to right as in figure ٨:
  «تيار معبر عن الصوت» (low frequency), «تيار حامل» (high frequency) and «تيار معدل» with its
  envelope drawn dashed; boxes «دائرة الميكروفون», «الدائرة المهتزة», «معدل التيار» connected by
  arrows; on the right a lattice antenna tower (`repeat` of thin cylinders) emitting expanding rings
  whose brightness follows the modulated amplitude.
* **Physics:** audio `s(t) = sin(2π fa t)`; carrier `c(t) = sin(2π fc t)`;
  modulated `m(t) = (1 + m·s(t)) · c(t)` (amplitude modulation: the carrier's amplitude follows the
  sound, «فتغير من سعتها»). Plots use `x` as time in ms.
* **Sliders:** `fa` sound frequency 1–10 (display units, e.g. ×100 Hz) (2); `fc` carrier
  frequency 10–60 (×100 kHz shown in label) (30); `m` modulation depth 0–1 (0.6); toggle
  `env` show envelope.
* **Readouts:** `fc / fa` (carrier cycles per audio cycle); max and min amplitude of the
  modulated current `1+m`, `1-m`.
* **Guided tour:**
  1. «الميكروفون يحول الصوت إلى تيار معبر عن الصوت ذي تردد صغير لا يصلح للبث.»
  2. «الدائرة المهتزة تولد تياراً حاملاً عالي التردد.»
  3. «في معدل التيار يدمج التياران: تتغير سعة التيار الحامل تبعاً للصوت فينتج التيار المعدل.» (`m`=0.8)
  4. «يبث هوائي الإرسال التيار المعدل موجات كهرومغناطيسية في جميع الاتجاهات.»

## 5. `scenes/u4-loudspeaker.json` — مكبر الصوت الديناميكي

* **Lesson / page:** u4l6, placeholder on PDF p.101 (figure ١٠).
* **What it shows:** cut-away loudspeaker: pot magnet (cylinder with an annular gap; central pole
  labelled «ج S», ring pole «ش N»), voice coil (copper `tube` helix) on a small paper cylinder in
  the gap, attached to a paper cone (cone, cream colour, `opacity 0.8`) with a green membrane rim
  («غشاء»). Radial arrows for the magnetic flux B in the gap; arrow for the current direction in
  the coil; a red arrow for the force on the coil (along the axis, perpendicular to both). In front
  of the cone a block of air particles (`particles`, 600 dots) showing a longitudinal sound wave.
  Choice to swap the permanent magnet for an electromagnet (extra coil on the pole, figure ١٠-ب).
* **Physics:** coil current `I(t) = I0 sin(2π f t)`; force `F = B I L` (L = wire length in the
  gap, 2 m), direction ⟂ B and ⟂ I → cone displacement `x(t) = X0 (I0/I0max) sin(2π f t)`;
  air particle i at rest position `x_i` displaced by `a sin(2π f (t - x_i / v_s))`
  (v_s shown slowed).
* **Sliders:** `I0` 0–1 A (0.5); `f` 1–8 Hz in slow motion (labelled as audio frequency ×100);
  `B` 0.2–1.2 T (0.8); choice `magnet` «مغناطيس عادي / مغناطيس كهربائي».
* **Readouts:** instantaneous force `B*I0*sin(2π f t)*2` (N); cone displacement (mm).
* **Guided tour:**
  1. «يقع الملف المتحرك في فجوة إسطوانية بين قطبي مغناطيس، وهو مثبت برأس المخروط الورقي.»
  2. «يمر التيار المعبر عن الصوت في الملف فتؤثر فيه قوة عمودية على الفيض المغناطيسي وعلى التيار.»
  3. «يتغير اتجاه التيار فيهتز الملف والمخروط ذهاباً وإياباً.» (`I0`=0.8)
  4. «المخروط الكبير يهز كمية كبيرة من الهواء فتنتشر موجات صوتية ذات شدة مناسبة.»

## 6. `scenes/u4-tv-scan.json` — المسح التلفازي

* **Lesson / page:** u4l8, placeholder on PDF p.104 (figure ١٣; also p.106 interlacing).
* **What it shows:** a rectangular picture plate (mosaic of small squares, 40 × N cells) seen
  front-on. A bright scanning spot («نقطة الاستكشاف») moves left → right along line 1, flies back
  (dashed retrace line, as in figure ١٣), line 2 …; after the last line a red diagonal retrace back
  to the top. Cells already scanned light up with the brightness of a hidden test picture (e.g. a
  tree: `brightness(x,y)` defined by a simple expression), so the picture is "built" line by line.
  A second plate on the right («شاشة جهاز الاستقبال») reproduces the same brightness in step,
  showing receiver synchronisation. Interlace toggle: odd lines (١، ٣، ٥، …) first then even
  lines (٢، ٤، ٦، …).
* **Physics:** frame time `T = 1/25 s`; line time `T / N`; with the book's N = 650:
  lines per second `650 × 25 = 16250`, one line ≈ 61.5 µs. Display uses N small (default 20) and a
  slow-motion factor; spot position: `line = floor(N * fract(t/Tvis))`,
  `x = -4 + 8 * fract(N * t / Tvis)`; interlaced order maps `line → 2*line+1` for the first half,
  `2*(line - N/2)+2` for the second half.
* **Sliders:** `N` number of lines 10–60 (20) (label notes the book's 650); `slow` speed 0.05–1;
  toggle `interlace` «مسح الصفوف الفردية ثم الزوجية».
* **Readouts:** «عدد الصفوف في الثانية (للكتاب)» = 16250; time per line `1e6/(650*25)` µs;
  pictures per second 25; current line number.
* **Guided tour:**
  1. «تولد الملفات الحارفة مجالات مغناطيسية تحرك الشعاع فتمسح نقطة الاستكشاف الصف الأول من اليسار إلى اليمين.»
  2. «ثم الصف الثاني فالثالث … حتى الصف ٦٥٠، ويتم مسح الصورة كلها في ١/٢٥ من الثانية.»
  3. «في جهاز الاستقبال يتحرك الشعاع بالكيفية نفسها فتتكون صورة مطابقة.»
  4. «فعّل مسح الصفوف الفردية ثم الزوجية: هكذا يُتخلص من اهتزاز الصورة.» (`interlace`=1)

---

### Possible extra (not inserted)
`scenes/u4-shadow-mask.json` (u4l9, p.108, figure ١٦): three electron guns converging at the holes
of a shadow mask, each beam hitting only its own red/green/blue phosphor dots; sliders for the
three beam intensities and a readout of the resulting mixed colour.

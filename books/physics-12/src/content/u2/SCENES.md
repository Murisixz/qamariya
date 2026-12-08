# Unit 2 — 3D scene proposals (QScene)

Five interactive scenes for «التيار المتردد (المتناوب)». A `scene3d` placeholder block
(`origin: "added"`) is already in each lesson at the place given below. Scenes use SI
units internally. Labels and readouts are in Arabic, and UI accents use the unit colour
`#B5383A`.

The scenes use the book's symbols:

| Symbol | Meaning |
|---|---|
| ق | emf (ق_ع is its maximum) |
| ن | number of turns |
| ب | magnetic flux density |
| س | coil area |
| ω | angular velocity (ω = 2πf) |
| ز | time |
| ت | current (ت_ل instantaneous, ت_ع maximum) |
| جـ | voltage |
| سـ | charge |
| سع | capacitance |
| حث | self-inductance |
| م | resistance |
| م_حث | inductive reactance |
| م_سع | capacitive reactance |
| م_ق | impedance |
| φ | phase angle |
| f_o | resonant frequency |

The book uses π = 22/7 in its worked examples. Scenes may use `Math.PI`; the difference is below 0.05 %.

Common conventions:

* **Graph panel:** a 2D strip at the bottom of the screen with a moving time cursor.
* **Colours:**
  * resistor or in-phase quantities: green `#3FA34D`
  * inductor: orange `#E08A1E`
  * capacitor: blue `#3D7DD8`
  * source voltage: white
  * current: red `#B5383A`

---

## 1. `scenes/u2-generator.json` — مولد التيار المتردد (الدينامو)

* **Lesson / page:** u2l2, PDF page 36. This is figure 4 (p35) brought to life, together with equations (١)–(٧) and example (١).
* **What it shows:**
  * **Magnet:** two large magnet pole blocks face each other along the x-axis. The left one is labelled S (blue `#4A90D9`) and the right one N (red `#D9534F`).
  * **Field lines:** 7 thin green straight lines run from N to S between the poles.
  * **Coil:** a rectangular copper coil (`#C8873A`, tube radius 0.04) of width 1.2 and height 2.0 sits between the poles. It rotates about the vertical (y) axis.
  * **Slip rings and brushes:** the coil ends go down to two brass slip rings (torus) on the axis. Two dark-grey carbon brushes touch the rings, and wires lead to an external load (a small resistor zig-zag and a lamp).
  * **Coil normal:** a yellow arrow shows the coil normal, and a small arc shows the angle ωز between the normal and the field.
  * **Coil sides:** while a side cuts the field lines it glows. The glow intensity is proportional to |جا ωز|.
  * **Lamp:** brightness is proportional to ق².
  * **Graph panel:** shows ق(ز) being drawn in real time, with the cursor at the current ز. A dashed horizontal line marks ±ق_ع.
* **Physics:**
  * Flux through the coil: `phi = A*B*cos(w*t)` (eq. ١)
  * emf: `emf = N*B*A*w*sin(w*t)` (eq. ٥)
  * Maximum emf: `emf_max = N*B*A*w` (eq. ٦)
  * Rotation and frequency: `w = 2*pi*f`; the coil angle is `theta = w*t`.
  * Visual slow-down: the on-screen rotation uses `w_vis = 2*pi*min(f, 2)` so it stays watchable. Readouts use the true f.
* **Sliders:**

  | Variable | Label | Range | Unit | Step | Default |
  |---|---|---|---|---|---|
  | `N` | ن | 1–500 | turns | 1 | 100 |
  | `B` | ب | 0.05–1.5 | T | 0.05 | 0.7 |
  | `A` | س | 0.01–0.2 | m² | 0.01 | 0.1 |
  | `rpm` | عدد الدورات في الدقيقة | 30–3000 | rev/min | 30 | 300 |

  The scene derives `f = rpm/60` and `w = 2*pi*f`.
* **Readouts:**
  * f (Hz)
  * ω (rad/s)
  * الزمن الدوري T = 1/f (s)
  * ق_ع (V)
  * ق اللحظية (V)
  * الفيض φ (Wb)
  * the angle ωز in degrees (mod 360)
* **Guided tour:**
  1. **«المثال (١)»**
     * Params: N = 100, B = 0.7, A = 0.1, rpm = 300.
     * Text: «ملف مساحته ٠٫١ م² من ١٠٠ لفة يدور ٣٠٠ دورة في الدقيقة في مجال كثافته ٠٫٧ تسلا: النهاية العظمى للقوة الدافعة ق_ع = ن ب س ω ≈ ٢٢٠ فولت.»
  2. **«الوضع العمودي»**
     * Action: pause at ωز = 0.
     * Text: «عندما يكون مستوى الملف عمودياً على خطوط المجال يكون الفيض أكبر ما يمكن، لكن معدل تغيره صفر، فتكون القوة الدافعة صفراً.»
  3. **«الوضع الموازي»**
     * Action: pause at ωز = 90°.
     * Text: «عندما يصبح مستوى الملف موازياً لخطوط المجال يقطعها ضلعاه بأكبر معدل، فتصل القوة الدافعة إلى نهايتها العظمى ق_ع.»
  4. **«ضاعف السرعة»**
     * Params: rpm = 600.
     * Text: «مضاعفة عدد الدورات تضاعف التردد وتضاعف النهاية العظمى للقوة الدافعة معاً.»

## 2. `scenes/u2-capacitor-ac.json` — مكثف متصل بمصدر تيار متردد

* **Lesson / page:** u2l4, PDF page 44. Relates to figures 8 and 9 and equations (١)–(٨).
* **What it shows:**
  * **Capacitor:** two square parallel plates (light grey, 1.6 × 1.6, gap adjustable visually with C).
  * **Source:** an AC source symbol (a circle with ~).
  * **Circuit:** wires form a rectangular circuit, with a small lamp in series.
  * **Charges:** small spheres sit on the plates, red `+` and blue `−`. Their number on each plate is proportional to سـ(ز). They swap sign every half period.
  * **Field:** inside the gap, faint white field arrows have length proportional to جـ(ز).
  * **Current:** red electron-flow dots move along the wires with speed proportional to ت(ز). They reverse direction every half cycle.
  * **Lamp:** brightness is proportional to ت².
  * **Graph panel:** three curves, as in figure 9:
    * جـ(ز): solid white
    * سـ(ز): dashed blue
    * ت(ز): solid red, visibly shifted π/2 ahead
* **Physics:**
  * Voltage: `V = Vm*sin(w*t)` (eq. ٢)
  * Charge: `q = C*Vm*sin(w*t)` (eq. ٣)
  * Current: `i = w*C*Vm*cos(w*t) = Im*sin(w*t + pi/2)` (eqs. ٥–٨), with `Im = w*C*Vm`
  * Capacitive reactance (next lesson): `Xc = 1/(w*C)`
  * Visual slow-down: the animation runs at `f_vis = 0.5 Hz`, while the numbers use the real f.
* **Sliders:**

  | Variable | Label | Range | Unit | Step | Default |
  |---|---|---|---|---|---|
  | `Vm` | جـ_ع | 10–311 | V | | 311 |
  | `f` | التردد | 10–1000 | Hz | | 50 |
  | `C` | سع | 1–1000 | μF | | 10 |

  A toggle «مصدر مستمر» (DC) sets `V = Vm` constant. In DC mode the current pulses only once while charging, then the lamp goes dark, as in activity 5.
* **Readouts:**
  * سـ_ع = C·Vm (μC)
  * ت_ع = ωC·Vm (A)
  * م_سع = 1/(2πfC) (Ω)
  * phase difference «التيار يسبق الجهد بـ ٩٠°»
  * instantaneous جـ, سـ, ت
* **Guided tour:**
  1. **«الشحن والتفريغ»**
     * Params: defaults.
     * Text: «في نصف الدورة الأول يشحن المصدر المكثف، ثم يفرغ شحنته ويعاد شحنه في الاتجاه المعاكس، فيمر تيار متردد في الدائرة ويضيء المصباح.»
  2. **«التيار يسبق الجهد»**
     * Action: pause at ωز = 0.
     * Text: «عندما يكون الجهد صفراً يكون معدل تغير الشحنة أكبر ما يمكن، فيكون التيار في نهايته العظمى: التيار يسبق الجهد بزاوية π/٢.»
  3. **«سعة أكبر»**
     * Params: C = 100.
     * Text: «كلما زادت سعة المكثف زادت الشحنة المنقولة في كل دورة، فتزداد شدة التيار وتقوى الإضاءة (نشاط ٦).»
  4. **«تيار مستمر»**
     * Action: DC toggle on.
     * Text: «مع البطارية يشحن المكثف لحظة واحدة ثم يتوقف التيار، فلا يضيء المصباح.»

## 3. `scenes/u2-rlc-phasors.json` — المتجهات الدوارة في دائرة التوالي

* **Lesson / page:** u2l8, PDF page 53. Relates to figures 12, 13 and 14 (أ–هـ), the impedance and phase-angle equations, and notes (١)(٢).
* **What it shows:**
  * **Left half:** a 3D circuit board with a series resistor (green zig-zag), an inductor (orange copper coil) and a capacitor (two blue plates), plus an AC source. Red current dots move through all three elements with the same speed at every instant.
  * **Right half:** a phasor diagram on a vertical disc (dark `#1B1F2A`) that rotates counter-clockwise at the visual angular speed. Each phasor is an arrow from the origin:
    * ت_ع: red, along the reference direction
    * جـ_ع م: green, parallel to ت_ع
    * جـ_ع حث: orange, +90° from ت_ع
    * جـ_ع سع: blue, −90° from ت_ع
    * resultant جـ_ع: thick white
  * **Phase angle:** an arc marks φ between ت_ع and جـ_ع.
  * **Projections:** dashed lines drop the projections onto the vertical axis. These projections are the instantaneous values.
  * **Toggle «المثلث»:** shows figure 14 هـ. The orange and blue arrows collapse into one (جـ_ع حث − جـ_ع سع) arrow placed at the tip of the green arrow, forming a right triangle with hypotenuse جـ_ع.
  * **Graph panel:** four sinusoids (green, orange, blue and white) as in figure 13, plus the current in red.
* **Physics:**
  * Reactances: `XL = 2*pi*f*L`, `XC = 1/(2*pi*f*C)`
  * Impedance: `Z = sqrt(R^2 + (XL - XC)^2)`
  * Maximum current: `Im = Vm/Z`
  * Element maximum voltages: `VR = Im*R`, `VL = Im*XL`, `VC = Im*XC`
  * Phase angle: `phi = atan((XL - XC)/R)`
  * Instantaneous values: `vR = VR*sin(wt)`, `vL = VL*cos(wt)`, `vC = -VC*cos(wt)`
  * Source and current: `v = vR + vL + vC = Vm*sin(wt + phi)`; current `i = Im*sin(wt)`
  * Display convention: the current is drawn as the reference phasor.
* **Sliders:**

  | Variable | Label | Range | Unit | Step | Default |
  |---|---|---|---|---|---|
  | `R` | م | 1–200 | Ω | | 30 |
  | `L` | حث | 0.01–1 | H | | 0.255 |
  | `C` | سع | 5–500 | μF | | 79.6 |
  | `f` | f | 10–500 | Hz | | 50 |
  | `Vm` | جـ_ع | 10–300 | V | | 100 |

  The defaults give X_L ≈ 80 Ω, X_C ≈ 40 Ω and Z ≈ 50 Ω.
* **Readouts:**
  * م_حث, م_سع, م_ق (Ω)
  * ت_ع (A)
  * جـ_ع م, جـ_ع حث, جـ_ع سع (V)
  * φ (degrees, signed)
  * a badge «تأثير حثي / تأثير سعوي / رنين» following note (٢)
  * check line: «جـ_ع م + جـ_ع حث + جـ_ع سع» (algebraic sum) next to جـ_ع, to show they differ
* **Guided tour:**
  1. **«تيار واحد وجهود مختلفة الطور»**
     * Params: defaults.
     * Text: «يمر التيار نفسه في العناصر الثلاثة، لكن جهد المقاومة يتفق معه في الطور، وجهد الملف يسبقه بـ ٩٠°، وجهد المكثف يتأخر عنه بـ ٩٠°.»
  2. **«المثلث»**
     * Action: triangle toggle on.
     * Text: «جهد المصدر الأعظم هو وتر المثلث: جـ_ع = √(جـ_ع م² + (جـ_ع حث − جـ_ع سع)²)، ومنه م_ق = √(م² + (م_حث − م_سع)²).»
  3. **«تأثير سعوي»**
     * Params: L = 0.05.
     * Text: «عندما تصبح م_سع أكبر من م_حث تصبح زاوية الطور سالبة ويسبق التيار الجهد: التأثير العام للدائرة سعوي.»
  4. **«شرط الرنين»**
     * Params: L = 0.1273, C = 79.6, f = 50.
     * Text: «عندما تتساوى المفاعلتان تكون φ = صفراً والمعاوقة تساوي المقاومة: هذا هو شرط الرنين.»

## 4. `scenes/u2-resonance.json` — منحنى الرنين ودائرة التوليف

* **Lesson / page:** u2l9, PDF page 54. Relates to figure 15, equation (٤) for f_o, and the radio-tuning paragraph.
* **What it shows:**
  * **Radio front panel:** a stylised radio with a large tuning knob attached to a variable capacitor. The capacitor has interleaved semicircular blue plates that rotate in and out as C changes. A copper coil sits beside it.
  * **Antenna and stations:** above the panel stands an antenna. Five coloured "station" wave rings arrive at the antenna, each at a different frequency (e.g. 600, 800, 1000, 1200 and 1400 kHz).
  * **Response curve:** a 2D/3D plot of I_rms versus f (log axis 300 kHz – 2 MHz) for the current L, C and R.
  * **Station markers:** a vertical bar for each station sits on the curve. The bar whose frequency is nearest f_o rises highest and glows, and its station label lights up. A speaker icon pulses with that station.
  * **Resonance cursor:** a moving vertical white line shows f_o.
* **Physics:**
  * Resonant frequency: `f0 = 1/(2*pi*sqrt(L*C))`
  * For each frequency f:
    * `XL = 2*pi*f*L`
    * `XC = 1/(2*pi*f*C)`
    * `Z = sqrt(R^2 + (XL - XC)^2)`
    * `I = V/Z`
  * At f = f0: `Z = R` and `I_max = V/R`.
  * Station amplitude for the speaker: `I(f_station)/I_max`.
* **Sliders:**

  | Variable | Label | Range | Unit | Step | Default |
  |---|---|---|---|---|---|
  | `C` | سع (tuning knob) | 50–800 | pF | | 250 |
  | `L` | حث | 50–500 | μH | | 100 |
  | `R` | م | 1–100 | Ω | | 10 |

  The input voltage V is fixed at 1 mV (antenna signal).

  A secondary "lab" mode uses a 50 Hz-range circuit instead:

  | Variable | Range | Unit |
  |---|---|---|
  | L | 0.05–1 | H |
  | C | 1–200 | μF |
  | f | 10–200 | Hz |
* **Readouts:**
  * f_o (kHz)
  * م_حث and م_سع at the selected station
  * م_ق (Ω)
  * ت (mA)
  * name of the station heard
* **Guided tour:**
  1. **«شرط الرنين»**
     * Params: lab mode, L = 0.1, C = 10 μF.
     * Text: «تردد الرنين f_o = ١/(٢π√(حث سع)) ≈ ١٥٩ هيرتز؛ عنده تتساوى المفاعلتان ويمر أكبر تيار.»
  2. **«التوليف»**
     * Action: radio mode; animate C from 800 to 100 pF.
     * Text: «عندما تدير مفتاح المذياع تتغير سعة المكثف فيتغير تردد الرنين، وتُلتقط المحطة التي يتفق ترددها مع تردد الرنين.»
  3. **«حدة الرنين»**
     * Params: R = 80.
     * Text: «كلما زادت المقاومة الأومية انخفضت قمة المنحنى واتسع، فيصعب فصل المحطات المتقاربة.»

## 5. `scenes/u2-lc-oscillation.json` — الدائرة المهتزة

* **Lesson / page:** u2l10, PDF page 55. Relates to figure 16 and equations (١)–(٣).
* **What it shows:**
  * **Circuit:** the circuit of figure 16:
    * a battery
    * switch (1), which charges the capacitor
    * a capacitor (blue plates)
    * switch (2), which connects the capacitor to a copper coil
    * Switches are drawn as hinged bars that animate open and closed.
  * **Electric field:** shown by white arrows between the plates and +/− charge spheres. Their number and size are proportional to سـ(ز).
  * **Magnetic field:** shown by orange closed loops threading the coil. Their density is proportional to ت(ز), and their circulation direction flips with the current.
  * **Current:** red dots move in the wire.
  * **Energy bar:** two stacked bars, «طاقة المجال الكهربي» (blue) and «طاقة المجال المغناطيسي» (orange), plus a grey «حرارة» bar that grows slowly.
  * **Graph panel:** shows سـ(ز) and ت(ز), as damped cosine and sine curves.
* **Physics:**
  * Damped LC oscillation:
    * Angular frequency: `w = 1/sqrt(L*C)`
    * Damping rate: `gamma = R/(2L)`
    * Charge: `q = Q0*exp(-gamma*t)*cos(w_d*t)`, with `w_d = sqrt(w^2 - gamma^2)`
    * Current: `i = dq/dt`
  * Energies: `UE = q^2/(2C)`, `UB = L*i^2/2`, `heat = U0 - UE - UB`, where `U0 = C*V0^2/2`.
  * Frequency: `f = 1/(2*pi*sqrt(L*C))` (eq. ١).
  * Coil inductance from its geometry: `L = mu*N^2*A/l` (eq. ٢), with `mu = 4*pi*1e-7`.
  * The animation time-scales so one period lasts about 2 s on screen.
* **Sliders:**

  | Variable | Label | Range | Unit | Default |
  |---|---|---|---|---|
  | `N` | ن | 100–2000 | turns | 500 |
  | `l` | ل | 0.05–0.5 | m | 0.2 |
  | `A` | س | 1–20 | cm² | 4 |
  | `C` | سع | 0.1–100 | nF | 1 |
  | `R` | م (مقاومة الملف والأسلاك) | 0–50 | Ω | 5 |
  | `V0` | جهد البطارية | 1–12 | V | 6 |

  Buttons «اشحن المكثف» (closes 1, opens 2) and «ابدأ الاهتزاز» (opens 1, closes 2).
* **Readouts:**
  * حث (mH) computed from eq. (٢)
  * f (kHz) from eq. (١)
  * الزمن الدوري (μs)
  * instantaneous سـ, ت
  * stored energies
  * percentage of energy lost as heat
* **Guided tour:**
  1. **«شحن المكثف»**
     * Action: press charge.
     * Text: «نغلق المفتاح (١) ونفتح المفتاح (٢) حتى يصبح جهد المكثف مساوياً لجهد البطارية؛ الطاقة كلها في المجال الكهربي.»
  2. **«تبادل الطاقة»**
     * Action: press start.
     * Text: «يفرغ المكثف شحنته في الملف فتنتقل الطاقة إلى المجال المغناطيسي، ثم يعيد التيار التأثيري الذاتي شحن المكثف بشحنات معاكسة، وتتكرر العملية.»
  3. **«التخامد»**
     * Params: R = 40.
     * Text: «تتوقف الذبذبات بعد فترة لأن الطاقة تتحول إلى حرارة في الأسلاك ومقاومة الملف.»
  4. **«عدد اللفات»**
     * Params: N = 1000.
     * Text: «مضاعفة عدد اللفات تجعل معامل الحث أربعة أمثاله، فيقل التردد إلى النصف (العلاقة ٣).»

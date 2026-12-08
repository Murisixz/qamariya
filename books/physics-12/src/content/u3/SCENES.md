# Unit 3 «الإلكترونيات» — 3D scene proposals

Six scenes. Each already has a `scene3d` placeholder block (with `origin: "added"`) at the
place shown below. Page numbers are PDF page indexes. Colour conventions used across all six
scenes so that students recognise them:

| Thing | Colour |
|---|---|
| N-type material / free electrons | blue `#2E6FD8` (electrons are small solid spheres) |
| P-type material / holes | red `#C0392B` tint; holes are hollow white/pink rings `#F5B7C5` |
| Ge / Si atom cores | red ring `#C0392B` with a "+" core, label «Ge» or «Si» |
| Donor impurity (As, P, Sb) | purple `#8E44AD` |
| Acceptor impurity (Ga, B, Al, In) | teal `#16A085` |
| Fixed ions in the depletion region | small grey cubes with «+» / «−» labels |
| Conventional current arrows | orange `#E67E22` |
| Background | dark navy `#0E1626` |

General physics constants used by the scenes: thermal voltage $V_T = kT/e ≈ 0.0259$ V at
300 K, $k = 8.617\times10^{-5}$ eV/K. Where the book is only qualitative, the formulas below
are standard textbook formulas used **only to drive the animation**; readouts that go beyond
the book are labelled «تقريبي».

---

## 1. `scenes/u3-crystal-lattice.json` — بلورة الجرمانيوم النقية وأثر درجة الحرارة

* **Lesson / page:** u3l1, page 66 (after the paragraph on raising the temperature; figure (٢)).
* **What it shows:** a flat 5 × 5 square lattice of Ge atoms (as in figure ٢-ب): each atom a
  sphere r = 0.35 with a red ring (`torus`) and label «Ge»; between every pair of neighbours a
  covalent bond drawn as two small blue electron spheres (r = 0.08) sitting on the bond line.
  When a bond "breaks", one of its electrons leaves (becomes a free electron, brighter blue,
  wandering with a `trail`) and a hollow ring (hole) remains on that bond.
  Optional toggle «عرض ثلاثي الأبعاد» swaps to a 3 × 3 × 3 diamond lattice (tetrahedral
  bonds) to show that "four neighbours" is really 3D.
* **Physics driving it:**
  * fraction of broken bonds (visual): `f = clamp(K * T^1.5 * exp(-Eg/(2*k*T)), 0, 0.35)`
    with `Eg = 0.67` eV (Ge) or `1.12` eV (Si), `K` chosen so that f ≈ 0.04 for Ge at 300 K.
  * number of broken bonds shown `nb = round(f * 40)` (40 bonds in the 5 × 5 grid);
    bond i is broken when `i < nb` (bonds indexed in a fixed shuffled order).
  * free-electron wander: `x = x_i + 0.6*sin(1.3*t + 7*i)`, `y = y_i + 0.6*cos(1.7*t + 3*i)`;
    with the field toggle on, add drift `-v_d * t` (electrons) and `+v_d * t` for hole hopping.
  * relative conductivity `σ/σ300 = (T/300)^1.5 * exp(-(Eg/(2k))*(1/T - 1/300))`; relative
    resistance = 1/that.
* **Sliders:** «درجة الحرارة» T: 0 – 500 K, step 10, start 300; «المادة» choice: جرمانيوم /
  سيليكون; «مجال كهربائي» toggle (0/1).
* **Readouts:** «عدد الروابط المكسورة» nb; «الإلكترونات الحرة» = nb; «الفجوات» = nb;
  «التوصيلية النسبية (تقريبي)» σ/σ300 (2 digits); «المقاومة النسبية (تقريبي)».
* **Guided tour:**
  1. «عند الصفر المطلق» — T = 0: «كل الروابط التساهمية مكتملة ولا توجد إلكترونات حرة، فالبلورة عازلة تماماً.»
  2. «درجة حرارة الغرفة» — T = 300: «اكتسبت البلورة طاقة حرارية كافية لكسر عدد قليل من الروابط، فتحررت بعض الإلكترونات.»
  3. «تسخين البلورة» — T = 450, field on: «كلما ارتفعت درجة الحرارة ازداد عدد الإلكترونات الحرة فقلت المقاومة وازدادت قدرة البلورة على التوصيل.»
  4. «السيليكون» — material = Si, T = 300: «روابط السيليكون أصعب كسراً، لذلك تتحرر إلكترونات أقل عند درجة الحرارة نفسها.»

---

## 2. `scenes/u3-doping.json` — التطعيم: البلورة السالبة والبلورة الموجبة

* **Lesson / page:** u3l2, page 68 (after figure (٤) and the P-type paragraph).
* **What it shows:** a 3 × 3 lattice of Ge atoms whose centre atom is replaced by the impurity
  (as in figures ٣ and ٤). Each Ge has 4 valence electrons (blue) shared in bonds.
  * **Donor mode (As):** centre sphere purple «As» with 5 valence electrons; four sit in the
    four bonds, the fifth (yellow `#F1C40F`) circles the As atom on a loose orbit
    (radius 0.9) and, when the slider «طاقة» exceeds the small binding energy, leaves and
    wanders through the lattice with a trail. A «+» appears on the As core (ionised donor).
  * **Acceptor mode (Ga):** centre sphere teal «Ga» with 3 valence electrons; the fourth bond
    shows one electron and one hollow ring (the hole, label «فجوة»). Animation loop: an
    electron from a neighbouring bond jumps into the hole (0.4 s tween), the hole appears in
    that bond; this repeats along a fixed path of 6 bonds so the hole visibly "travels".
  * Field toggle: arrow «المجال الكهربائي» (orange) along +x; free electrons drift to −x,
    the hole path is chosen toward +x.
* **Physics driving it:** valence of impurity `v = 5` (As) or `3` (Ga); number of bonded
  electrons = 4; extra electrons = v − 4 (= +1 → free electron, −1 → hole); hole hop index
  `k = floor(t / 0.8) mod 6`.
* **Sliders:** «الشائبة» choice: زرنيخ As (مانحة) / جاليوم Ga (مستقبلة); «طاقة حرارية» 0 – 1
  (dimensionless, step 0.05; electron frees above 0.1); «مجال كهربائي» toggle.
* **Readouts:** «تكافؤ الشائبة» (٥ أو ٣); «حاملات الشحنة السائدة» (الإلكترونات / الفجوات);
  «نوع البلورة» (N-Type / P-Type).
* **Guided tour:**
  1. «شائبة مانحة» — As: «ذرة الزرنيخ تسهم بأربعة إلكترونات في الروابط مع ذرات الجرمانيوم، ويبقى الإلكترون الخامس ضعيف الارتباط.»
  2. «الإلكترون الحر» — energy 0.3, field on: «قدر ضئيل من الطاقة يحرر الإلكترون الخامس فيتجول في البلورة؛ حاملات الشحنة السائدة إلكترونات، فالبلورة من النوع السالب N.»
  3. «شائبة مستقبلة» — Ga: «ذرة الجاليوم ثلاثية التكافؤ، فتبقى رابطتها الرابعة غير مكتملة: هذه هي الفجوة.»
  4. «الفجوة تتحرك» — Ga, field on: «إلكترون من رابطة مجاورة يملأ الفجوة فتظهر فجوة جديدة مكانه، فتبدو الفجوة وكأنها شحنة موجبة تتجول: البلورة من النوع الموجب P.»

---

## 3. `scenes/u3-pn-junction-bias.json` — الوصلة الثنائية: الانحياز الأمامي والعكسي

* **Lesson / page:** u3l3, page 72 (end of the reverse-bias paragraph; figures ٥–٨).
* **What it shows:** a long box (6 × 2 × 2) split in the middle: left half N-type (blue tint,
  ~40 free electrons as particles), right half P-type (red tint, ~40 holes as hollow rings).
  In the middle a translucent grey slab = depletion region («منطقة حاجز الجهد») containing
  fixed «+» ions on the N side and «−» ions on the P side. Wires (tubes) from both ends to a
  battery (cylinders with «+» and «−» labels) whose polarity flips with the sign of V.
  An orange current arrow on the wire, thickness ∝ log10 of the current. A small `plot` panel
  (I–V curve) above the crystal with a moving marker at the present V.
* **Physics driving it:**
  * barrier `Vb = 0.3` V (Ge) or `0.7` V (Si) (book values).
  * depletion width `w = 2 µm * sqrt(max(0.02, (Vb - V)/Vb))` (book: ≈ 2 µm with no battery);
    slab scale-x = `0.6 * w / 2`.
  * current (Shockley, for animation): `I = Is * (exp(V/(n*VT)) - 1)`, `n = 1.5`,
    `Is = 1e-9` A (Si) / `1e-6` A (Ge), clamped by a 100 Ω series resistor:
    `I = min(I, max(0,(V - Vb))/100 + 1e-9)`; in reverse `I ≈ -Is` (tiny, minority carriers).
  * carrier motion: forward (V > 0): electrons move +x and holes −x toward the junction and
    cross it at a rate ∝ I; reverse (V < 0): carriers are pulled away from the junction toward
    the terminals, the slab widens, almost nothing crosses (a few faint minority carriers).
* **Sliders:** «جهد البطارية» V: −5 – +1 V, step 0.05, start 0; «المادة» choice: جرمانيوم /
  سيليكون; «إظهار منحنى التيار» toggle.
* **Readouts:** «نوع التوصيل» (بدون / أمامي / عكسي); «الجهد الحاجز الفعّال» `max(0, Vb − V)` V;
  «عرض منطقة حاجز الجهد (تقريبي)» w in µm; «التيار (تقريبي)» in mA (3 digits, scientific for tiny values).
* **Guided tour:**
  1. «تكوّن الحاجز» — V = 0: «عند التحام البلورتين عبرت بعض الإلكترونات إلى البلورة الموجبة، فنشأت منطقة حاجز الجهد (نحو ٢ ميكرومتر) وجهد حاجز ٠٫٧ فولت للسيليكون.»
  2. «انحياز أمامي» — V = +0.8: «القطب السالب متصل بالبلورة السالبة والموجب بالموجبة: تتنافر حاملات الشحنة مع القطبين فتقترب من الوصلة، يقل الجهد الحاجز ويمر تيار كبير نسبياً.»
  3. «انحياز عكسي» — V = −3: «انعكست البطارية: تنجذب الفجوات والإلكترونات بعيداً عن الوصلة، فيزداد حاجز الجهد ولا يمر إلا تيار ضعيف جداً من حاملات الشحنة غير السائدة.»
  4. «جرمانيوم أم سيليكون؟» — material = Ge, V = +0.4: «الجهد الحاجز للجرمانيوم ٠٫٣ فولت فقط، لذلك يبدأ التيار الأمامي عنده بجهد أصغر.»

---

## 4. `scenes/u3-half-wave-rectifier.json` — تقويم التيار المتردد بالوصلة الثنائية

* **Lesson / page:** u3l4, page 72 (after figure (٩)).
* **What it shows:** the circuit of figure (٩) laid flat on a board: AC source (disc with «~»,
  label «مصدر تيار متردد»), a diode (black cylinder with silver band, label «وصلة ثنائية»),
  a load resistor (red zig-zag `tube`, label «مقاومة حمل»), and wires (grey tubes). Small
  orange particles move round the loop **only** while the diode conducts, speed ∝ current.
  Two `plot` panels above: «جهد المصدر» `Vm*sin(2*pi*f*x)` and «الجهد على مقاومة الحمل»
  `max(0, Vm*sin(2*pi*f*x) - Vk)`; a vertical marker moves with t on both. The diode glows
  (emissive) when forward biased.
* **Physics driving it:** `vin = Vm*sin(2*pi*f*t)`; diode forward when `vin > Vk`;
  `vout = max(0, vin - Vk)` (reversed diode: `vout = min(0, vin + Vk)`); `i = vout / R`;
  mean output (ideal) `Vavg = Vm/pi`.
* **Sliders:** «القيمة العظمى لجهد المصدر» Vm: 1 – 20 V, step 0.5, start 10; «التردد (عرض بطيء)»
  f: 0.2 – 2 Hz, step 0.1, start 0.5 (caption: the real mains is 50 Hz, slowed down);
  «مقاومة الحمل» R: 100 – 2000 Ω, start 1000; «نوع الوصلة» choice: مثالية (Vk = 0) / جرمانيوم
  (0.3) / سيليكون (0.7); «اقلب الوصلة» toggle.
* **Readouts:** «جهد المصدر» vin (V, 2 digits); «جهد الحمل» vout; «حالة الوصلة» (أمامي / عكسي);
  «التيار في الحمل» i (mA); «متوسط جهد الخرج (تقريبي)» Vm/π.
* **Guided tour:**
  1. «نصف الذبذبة الموجب» — time where vin > 0: «جهد البلورة الموجبة موجب وجهد السالبة سالب: الوصلة في انحياز أمامي ومقاومتها صغيرة، فيمر التيار في مقاومة الحمل.»
  2. «نصف الذبذبة السالب» — time where vin < 0: «انعكس الجهد فأصبحت الوصلة في انحياز عكسي ومقاومتها أكبر ما يمكن، فلا يمر تيار تقريباً.»
  3. «تقويم نصف موجي» — show both plots: «الخرج أنصاف موجات في اتجاه واحد فقط: تقويم نصف موجي غير مكتمل.»
  4. «اقلب الوصلة» — toggle on: «عند قلب الوصلة تمر أنصاف الذبذبات الأخرى فقط.»

---

## 5. `scenes/u3-transistor-currents.json` — تيارات الترانزستور

* **Lesson / page:** u3l5, page 75 (after the worked example on Kirchhoff's law; figures ١٠ و١٤).
* **What it shows:** an N-P-N block as in figure (١٤): emitter (box 2 × 1.2 × 1, saturated
  blue, label «الباعث E»), a thin base (0.35 wide, red, label «القاعدة B»), collector (box
  2.6 × 1.2 × 1, lighter blue, label «المجمع C»). Battery 1 between E and B (forward), battery
  2 between B and C (reverse). Three milliammeters drawn as discs with a needle (`arrow`)
  rotating by `angle = I/Imax * 90°`, one in each lead. A stream of electrons (particles)
  leaves the emitter at a rate ∝ I_E; a fraction α continues to the collector, the rest
  (1 − α) exits through the base lead. Choice P-N-P swaps the colours (P red ends, N blue
  base), uses hollow rings (holes) and flips battery polarities, as the book says.
* **Physics driving it:** `IC = alpha*IE`, `IB = IE - IC` (Kirchhoff, book), `beta = IC/IB`.
* **Sliders:** «تيار الباعث» I_E: 0 – 30 mA, step 0.5, start 20; «نسبة ما يصل إلى المجمع» α:
  0.90 – 0.995, step 0.005, start 0.95; «نوع الترانزستور» choice: N-P-N / P-N-P.
* **Readouts:** «ت_E» (mA), «ت_C» (mA), «ت_B» (mA), «ت_C + ت_B» (to show it equals ت_E),
  «ت_C ÷ ت_B».
* **Guided tour:**
  1. «مثال الكتاب» — I_E = 20, α = 0.95: «تيار الباعث ٢٠ مللي أمبير، يصل منه ١٩ إلى المجمع، ويمر ١ فقط في القاعدة: ت_B = ت_E − ت_C.»
  2. «لماذا يصل معظم التيار إلى المجمع؟» — highlight base: «القاعدة رقيقة جداً وقليلة الشوائب، والبطاريتان على التوالي تولدان مجالاً شديداً بين الباعث والمجمع.»
  3. «التيار الحاكم» — sweep I_E from 5 to 25: «كلما تغير تيار الباعث تغير تيار المجمع معه: تيار الباعث حاكم وتيار المجمع محكوم.»
  4. «ترانزستور P-N-P» — type = PNP: «في النوع P-N-P تنعكس أقطاب البطاريتين وتكون الفجوات هي الناقلة للتيار، وتبقى العلاقة نفسها.»

---

## 6. `scenes/u3-transistor-amplifier.json` — الترانزستور مكبراً

* **Lesson / page:** u3l6, page 80 (after the comparison table; figures ١٥ و١٧).
* **What it shows:** a P-N-P transistor symbol built in 3D (ring `torus`, base bar, emitter
  line with arrow, collector line) in the centre of a simple circuit board; on the left an
  input signal generator, on the right a load. Two `plot` panels: «الإشارة الداخلة» (small
  amplitude sine) and «الإشارة الخارجة» (same frequency, amplitude × voltage gain on a
  separate scale, phase 0° for CB and 180° for CE). A choice switches the wiring: in CB the
  base is the common (grounded) terminal, the input goes to the emitter and output from the
  collector (figure ١٥); in CE the emitter is common, input at the base (figure ١٧).
* **Physics driving it (book formulas):**
  * CB: current gain `Ai = IC/IE` (< 1), voltage gain `Av = (IC*RC)/(IE*RE)`,
    power gain `Ap = (IC^2*RC)/(IE^2*RE) = Ai*Av`, phase = 0.
  * CE: current gain `Ai = IC/IB`, `Av = (IC*Rout)/(IB*Rin)`, `Ap = Ai*Av`, phase = 180°.
  * output plot: `vout(x) = Av_scaled * vin_amp * sin(2*pi*x + phase)`.
* **Sliders:** «طريقة التكبير» choice: القاعدة المشتركة / الباعث المشترك; «تيار الدخول»
  (I_E for CB, I_B for CE): 1 – 100 µA; «تيار المجمع» I_C: 10 µA – 2 mA; «مقاومة الدخول»
  5 Ω – 2 kΩ; «مقاومة الخروج» 1 – 150 kΩ; «سعة الإشارة الداخلة» 1 – 10 mV.
* **Readouts:** «معامل تكبير التيار», «معامل تكبير الجهد», «معامل تكبير القدرة» (1 decimal),
  «فرق الطور» (°).
* **Guided tour:**
  1. «مثال الكتاب – القاعدة المشتركة» — CB, I_E = 55 µA, I_C = 50 µA, R_in = 10 Ω, R_out = 50 kΩ: «معامل تكبير الجهد ≈ ٤٥٤٥٫٤ ومعامل تكبير القدرة ≈ ٤١٣٢٫٢، أما تكبير التيار فأقل من الواحد.»
  2. «الطور نفسه» — CB: «تيار المجمع يتغير باتجاه تيار الباعث نفسه، فالإشارتان في طور واحد.»
  3. «الباعث المشترك» — CE, I_B = 10 µA, I_C = 1 mA, R_in = 1 kΩ, R_out = 25 kΩ: «تكبير التيار ١٠٠ والجهد ٢٥٠٠ والقدرة ٢٥٠٠٠٠، والإشارة الخارجة معكوسة الطور (١٨٠°).»
  4. «المقارنة» — no params: «قارن القراءات بجدول المقارنة: الباعث المشترك هو الأكثر شيوعاً لأنه يكبر التيار والجهد والقدرة معاً.»

# Unit 7 — 3D scene proposals (QScene) — «الذهب الأسود»

Four interactive scenes for the petroleum unit. A `scene3d` placeholder block (`origin: "added"`)
is already in the lesson at the place given below. Labels, readouts and tour texts are in Arabic;
UI accents use the unit colour `#A33F6B`. Units follow the book: temperatures in «°م», depths and
lengths in «م», times in «ث». No scene below needs a glTF model; everything is built from
`box`, `cylinder`, `sphere`, `cone`, `disc`, `surface`, `rod`, `line`, `particles`, `repeat`,
`plot` and `text`.

Shared colour code (so the student recognises the same thing in every scene):

| thing | look |
|---|---|
| crude oil / oil layer | `#5FD3B0` (teal-green, as in the book's fig. ٧-٢) in the seismic scene; dark brown `#3B2A1A` in the reservoir scene |
| natural gas | white `#F4F4F4`, opacity 0.55 |
| water layer | blue `#1E88E5` |
| impermeable cap rock «صخور غير مسامية» | brick red `#C8553D` |
| sedimentary layers | alternating `#F5D78E` / `#E8A33D` |
| hot → cold (distillation) | `{ "mix": ["#D9534F", "#4FA3E0"], "t": … }` |
| carbon atom | dark grey sphere `#333333`, radius 0.18 |
| hydrogen atom | white sphere `#F2F2F2`, radius 0.11 |

---

## 1. `scenes/u7-seismic-survey.json` — قياس الاهتزازات الأرضية

* **Lesson / page:** u7l2, PDF 131–132 (fig. ٧-٢ on PDF 131; text on PDF 131–132). Placeholder
  block after the paragraph «وبما أن النفط يوجد في مكامن من الصخور الرسوبية المسامية…» (PDF 132).
* **What it shows:** a vertical cross-section of the crust like fig. ٧-٢, drawn in the x–y plane
  (x horizontal, y up, surface at y = 0; 1 scene unit = 250 m of depth or distance, so a 1500 m
  reflector is at y = −6). The section is 4 units deep in z so it looks like a slab.
  * Layers: thin red top layer (`box` 14 × 0.3 × 4), then 3 sedimentary layers (`box`, alternating
    yellows). The reflector «صخور غير مسامية» is a `surface` dome:
    `x: "u", y: "-depth/250 + 0.8*exp(-(u/3)^2)", z: "v"`, `uRange [-7,7]`, `vRange [-2,2]`,
    colour `#C8553D`. Under the dome apex: a thin gas lens (white, opacity 0.55, label «غاز طبيعي»),
    the oil layer (`box` 6 × hres/250 × 4, `#5FD3B0`, label «نفط», `visible: "oil"`) and a blue
    water layer (label «ماء») at the bottom.
  * Shot hole at x = −5: thin `cylinder` (radius 0.06, height 0.6, deliberately exaggerated) with
    label «مكان التفجير — من ٢٠ متر إلى ٣٠ متر». Explosion: `sphere` radius
    `"0.15 + 0.25*exp(-8*mod(t,T))"`, emissive `#FF3B30`, at the bottom of the hole.
  * Three geophones «جيوفونات» on the surface at x = −5 + Xk/250 (k = 1, 2, 3; Xk = offset + 500·(k−1)):
    small derricks (`cone` radius 0.15 height 0.5 on a `cylinder` stem), linked by a `line` to a
    seismograph box at x = 5.5 labelled «راسم الهزات (السيزموجراف)».
  * Rays: for each geophone a dashed `line` from the shot to the reflection point
    (x = −5 + Xk/500, y = −depth/250) and up to the geophone; arrows show direction («الموجات الصوتية
    المنبعثة» down, «موجات صوتية منعكسة» up).
  * Wave pulses: `repeat` count 3 (var `k`), template = yellow emissive `sphere` radius 0.12
    moving along ray k: with `h = sqrt(depth^2 + (Xk/2)^2)` and distance travelled
    `s = v*mod(t,T)` (metres), the pulse is on the down-going leg while `s < h` and on the
    up-going leg while `h ≤ s < 2h` (`lerp` between the three points, coordinates divided by 250);
    hidden after arrival (`visible: "s < 2*h"`).
  * Seismograph trace: a `plot` panel above the seismograph box, `size [4, 1.6]`,
    `x [0, 1.5]` (time in s), `y [-0.2, 1.2]`, one function
    `exp(-((x - t1)/0.01)^2) + exp(-((x - t2)/0.01)^2) + exp(-((x - t3)/0.01)^2)`
    (three spikes at the arrival times), `marker { x: "mod(t,T)" }`, `xLabel` «الزمن (ث)».
* **Params:**
  | id | label | min | max | step | value | unit |
  |---|---|---|---|---|---|---|
  | `depth` | عمق الطبقة العاكسة | 500 | 3000 | 50 | 1500 | م |
  | `v` | سرعة الموجات في الصخور | 2000 | 6000 | 100 | 3000 | م/ث |
  | `offset` | بُعد أول جيوفون عن مكان التفجير | 0 | 1500 | 50 | 500 | م |
  | `oil` | الصخور المسامية تحتوي النفط (toggle) | 0 | 1 | 1 | 0 | – |
  | `hres` | سُمك الصخور المسامية الحاوية للنفط | 50 | 300 | 10 | 150 | م |
  | `slow` | نسبة سرعة الموجات في الصخور الحاوية للنفط إلى سرعتها في غيرها | 0.6 | 0.95 | 0.05 | 0.8 | – |
* **Vars (in order):** `X1 = offset`, `X2 = offset + 500`, `X3 = offset + 1000`;
  `extra = oil*2*hres*(1/(slow*v) - 1/v)` (extra two-way delay through the slower oil-bearing rock,
  vertical-path approximation); `t1 = 2*sqrt(depth^2 + (X1/2)^2)/v + extra`, `t2`, `t3` likewise;
  `T = t3*1.3 + 0.8` (loop length). Use `time.loop: "T"`, `speed` 1 (the real times are ~1 s, so
  real time is fine).
* **Readouts:** «زمن وصول الموجة إلى الجيوفون الأول» `t1` ث (3 digits); «… الثاني» `t2`; «… الثالث» `t3`;
  «الزيادة في الفرق الزمني بسبب النفط» `extra*1000` ملي ث (1 digit); «طول مسار الموجة إلى الجيوفون
  الأول» `2*sqrt(depth^2 + (X1/2)^2)` م (0 digits).
* **Guided tour (Arabic):**
  1. **مكان التفجير** — «تُحدَث هزّة أرضية ضعيفة باستخدام المتفجرات في حفرة على عمق من ٢٠ إلى ٣٠ متراً،
     كما في الشكل (٧-٢).» (`highlight` the shot hole; `time: 0`, `playing: true`).
  2. **الجيوفونات والسيزموجراف** — «تنعكس الموجات الصوتية عن الطبقات في باطن الأرض وتستقبلها
     الجيوفونات المثبتة على مسافات محددة من مركز التفجير، ثم تنقلها إلى السيزموجراف الذي يسجل فرق
     الزمن بين انفجار الشحنة ووصول الموجات المرتدة.» (highlight geophones, seismograph, plot).
  3. **العمق والزمن** — «ضع الجيوفون فوق مكان التفجير وطبقة عاكسة على عمق ١٥٠٠ م وسرعة ٣٠٠٠ م/ث:
     تقطع الموجة ٣٠٠٠ م ذهاباً وإياباً فيكون الفرق الزمني ١ ث (هذا هو السؤال u7l2-g10). ثم زِد العمق
     وراقب الزمن.» (`params: {offset: 0, depth: 1500, v: 3000, oil: 0}` → readout `t1 = 1.000` ث).
  4. **أثر النفط** — «الصخور الرسوبية المسامية الحاوية للنفط تُبطئ انعكاس الموجات، فيزداد الفرق الزمني
     الذي يسجله راسم الهزات.» (`params: {oil: 1, hres: 150, slow: 0.8}` → readout extra = 25.0 ملي ث;
     highlight the oil layer).
  5. **خريطة المكان** — «بتكرار القياس في أماكن مختلفة تُرسم خريطة لأماكن ازدياد الفرق الزمني، فتُختار
     لعمليات الحفر الاستكشافية.» (`params: {offset: 1000}`).

---

## 2. `scenes/u7-oil-reservoir.json` — مكمن النفط واندفاعه إلى سطح الأرض

* **Lesson / page:** u7l2, PDF 132 («استخراج النفط» and the three possibilities أ، ب، جـ). Placeholder
  after the paragraph «ولكن مع مرور الزمن يضعف اندفاع النفط…».
* **What it shows:** a cross-section of an oil trap (anticline) in the x–y plane, 1 unit ≈ 400 m.
  * Cap rock: `surface` dome `y: "-4 + 1.2*exp(-(u/3)^2)"` (thickness given by a second, parallel
    surface 0.4 above), `#C8553D`, label «صخور غير مسامية».
  * Under the dome, three fluid zones as `box`es clipped visually by the dome (draw them slightly
    narrower than the dome): gas cap (white, opacity 0.55, top 0.6 units, label «غاز طبيعي»),
    oil (`#3B2A1A`, label «نفط»), water (`#1E88E5`, label «ماء»). The gas/oil and oil/water contacts
    move with time (vars below): `gasTop`, `owc` (oil–water contact).
  * Small bubbles inside the oil (`particles` count 40, white, `visible: "mech == 1"`) for the gas
    dissolved in the oil; upward blue arrows under the oil (`visible: "mech == 2"`); downward white
    arrows from the gas cap (`visible: "mech == 3"`).
  * Derrick on the surface (`cone` + 4 `rod` legs) and a well pipe (`cylinder` radius 0.08) whose
    length is `drill*4.2` (it grows from the surface to the oil when `drill` goes 0 → 1; animate
    with `min(1, t/3)` after the toggle). Label «أكثر من ميلين (≈ ٣٢٠٠ م)» on the pipe.
  * Oil flow: `particles` count 60 moving up the pipe with speed `2*Q` and spraying out of the top
    as a small fountain (`visible: "Q > 0.02"`).
* **Params:**
  | id | label | min | max | step | value | unit |
  |---|---|---|---|---|---|---|
  | `drill` | وصول الحفر إلى المكمن (toggle) | 0 | 1 | 1 | 0 | – |
  | `mech` | طريقة الاندفاع (choice): 1 «تمدد الغازات المتحللة من النفط»، 2 «دفع الماء من أسفل»، 3 «تمدد الغاز الطبيعي فوق النفط» | 1 | 3 | 1 | 1 | – |
  | `P0` | ضغط المكمن الابتدائي (بالنسبة لضغط عمود النفط في البئر) | 1.2 | 3 | 0.1 | 2 | – |
  | `inject` | ضخ الهواء أو الغاز الطبيعي إلى داخل البئر (toggle) | 0 | 1 | 1 | 0 | – |
* **Vars:** `age = drill*t` (production time in s, 1 s ≈ 1 year); `P = inject ? 0.85*P0 + 0.15 : 1 + (P0 - 1)*exp(-age/12)`
  (reservoir pressure, relative); `Q = drill*max(0, P - 1)` (spontaneous flow rate, relative);
  `owc = -5.2 + (mech == 2 ? 0.6*(1 - exp(-age/12)) : 0)` (water rises in water drive);
  `gasTop = mech == 3 ? 0.4*(1 - exp(-age/12)) : 0` (gas cap expands). `time.loop` none, `max: 60`.
* **Readouts:** «ضغط المكمن (نسبي)» `P` (2 digits); «معدل اندفاع النفط (نسبي)» `Q` (2 digits);
  «عمر البئر» `age` «سنة» (0 digits).
* **Guided tour (Arabic):**
  1. **مصيدة النفط** — «يتجمع النفط تحت صخور غير مسامية: الغاز الطبيعي في الأعلى، ثم النفط، ثم الماء.»
     (`params: {drill: 0}`, highlight the three zones).
  2. **الحفر الاستكشافي** — «تستخدم الشركات معدات ثقيلة للحفر إلى مسافة قد تزيد عن الميلين. عند وصول
     الحفر إلى المكمن يقل الضغط فوق النفط.» (`params: {drill: 1, mech: 1}`, `time: 0`, `playing: true`).
  3. **الاحتمالات الثلاثة للاندفاع** — «(أ) الغازات المتحللة من النفط تتمدد فتدفعه، (ب) الماء تحته
     يدفعه، (جـ) الغاز الطبيعي فوقه يتمدد فيدفعه.» (switch `mech` 1 → 2 → 3; highlight bubbles /
     water arrows / gas cap).
  4. **ضعف الاندفاع** — «مع مرور الزمن ينخفض ضغط المكمن فيضعف اندفاع النفط.» (`time: 40` → P ≈ 1.04,
     Q ≈ 0.04).
  5. **ضخ الهواء أو الغاز** — «يُضغط الهواء أو الغاز الطبيعي بكميات كبيرة إلى داخل الآبار فيندفع ما
     تبقى من النفط.» (`params: {inject: 1}` → with P0 = 2: P = 1.85, Q = 0.85).

---

## 3. `scenes/u7-fractional-distillation.json` — برج التقطير التجزيئي

* **Lesson / page:** u7l3, PDF 133–134 (fig. ٧-٣ on PDF 133, table ٧-٢ on PDF 134). Placeholder after
  table ٧-٢.
* **What it shows:** the distillation column of fig. ٧-٣. Scale: 1 unit = 5 m, so the column is
  6 units tall (book: «يصل طولها إلى حوالي ٣٠ متراً») and 0.8 units in diameter (book: ٣ إلى ٥ أمتار).
  * Column shell: `cylinder` radius 0.4, height 6, centre y = 3, glass-like (opacity 0.25).
  * Trays «صواني بها صمامات»: `repeat` count 7 (var `k`, k = 0 bottom … 6 top), `disc` radius 0.4 at
    y = 0.6 + 0.8k, colour `{ "mix": ["#D9534F", "#4FA3E0"], "t": "k/6" }`, each with three tiny
    `cylinder` «bubble caps».
  * Furnace «فرن» (box, bottom left) with emissive orange `cone` flames and a pipe entering the column
    at y = 0.4 («بخار البترول الخام من الفرن»); a steam inlet «بخار» just below.
  * Side draw-off pipes (`cylinder`, axis x) at the condensation heights of the fractions below, each
    ending at a labelled `text` card with the table data.
  * Condenser at the top (blue `box` «مكثِّف») and «غاز البترول» outlet.
  * Vapour: `particles` count 160. Particle `i` belongs to fraction `f = mod(i, 8)` with representative
    boiling point `b_f` = 20, 120, 250, 300, 375, 420, 470, 520 °م (gas, gasoline, kerosene, light gas
    oil, heavy gas oil, greases, paraffin wax, residue — inside the table's ranges). Its condensation
    height is `yc_f = 6*(Tf - b_f)/(Tf - 30)` (the height where the column temperature equals its
    boiling point; see vars). Motion: `ph = mod(t/6 + i/160, 1)*6` seconds; rising part
    `y = min(0.4 + 1.2*ph, yc_f)`; after reaching `yc_f` the particle moves out along the side pipe
    (`x = max(0, 1.2*ph - yc_f + 0.4)*0.8`) and its colour turns from white vapour to the fraction's
    liquid colour. Fractions with `b_f ≥ Tf` stay in the bottom sump («المخلفات الصلبة»); fraction 0
    (gas, `yc > 6`) leaves through the top condenser.
  * Plot panel (right side): «درجة الغليان وعدد ذرات الكربون», `x [1, 30]` (carbon atoms), `y [-200, 500]`
    (°م), function `-185 + 116*ln(x) + 8.5*x` (fit to the boiling points of the straight-chain
    alkanes, within ±16 °م), `marker { x: "nmid" }`.
* **Params:**
  | id | label | min | max | step | value | unit |
  |---|---|---|---|---|---|---|
  | `Tf` | درجة حرارة الفرن | 300 | 600 | 10 | 500 | °م |
  | `sel` | اختر ناتجاً (choice 1–8): غاز البترول، الجازولين، الكيروسين، زيت الغاز الخفيف، زيت الغاز الثقيل، الشحوم، البارافين والشمع، المخلفات الصلبة | 1 | 8 | 1 | 2 | – |
  | `showT` | إظهار تدرّج درجة الحرارة (toggle) | 0 | 1 | 1 | 1 | – |
* **Vars:** `Ttop = 30`; `Tat(y)` is written inline as `Tf - (Tf - Ttop)*y/6`;
  `bsel = sel==1?20 : sel==2?120 : sel==3?250 : sel==4?300 : sel==5?375 : sel==6?420 : sel==7?470 : 520`;
  `ysel = clamp(6*(Tf - bsel)/(Tf - Ttop), 0, 6)`;
  `cmin = sel==1?1 : sel==2?6 : sel==3?12 : sel==4?15 : sel==5?16 : sel==6?18 : sel==7?20 : 26`;
  `cmax = sel==1?4 : sel==2?12 : sel==3?16 : sel==4?18 : sel==5?22 : sel==6?20 : sel==7?26 : 30`
  (the last three are «أكثر من C18 / C20 / C26» in the book; the upper value is only for the marker);
  `nmid = (cmin + cmax)/2`.
* **Readouts:** «درجة حرارة الغرفة التي يتكثف فيها الناتج المختار» `Tf - (Tf - Ttop)*ysel/6` °م;
  «ارتفاع غرفة التكثف من قاعدة البرج» `ysel*5` م; «أقل عدد لذرات الكربون» `cmin`; «أكبر عدد لذرات
  الكربون» `cmax`. The text card of the selected fraction shows the book's row of table ٧-٢ (boiling
  range, carbon range, main use).
* **Guided tour (Arabic):**
  1. **البرج والفرن** — «برج التقطير اسطوانة معدنية طولها حوالي ٣٠ متراً وقطرها من ٣ إلى ٥ أمتار، يُدفع
     النفط الخام إلى أنابيب متعرجة في فرن تصل حرارته إلى حوالي ٥٠٠°م.» (`params: {Tf: 500}`;
     highlight furnace and column).
  2. **المواد الثقيلة تتكثف أولاً** — «تبرد الأبخرة كلما صعدت، فتتكثف المواد ذات الوزن الجزيئي الكبير
     في الغرف السفلى، وتندفع باقي الأبخرة إلى أعلى عبر الصمامات.» (`params: {sel: 6}` greases;
     highlight trays 0–2).
  3. **الجازولين** — «يتكثف الجازولين ($C_{6} - C_{12}$) بين ٤٠°م و٢٠٠°م، ويستخدم وقوداً للسيارات
     والطائرات.» (`params: {sel: 2}` → condensation height ≈ 24.3 م, temperature 120 °م).
  4. **العلاقة بين درجة الغليان وعدد ذرات الكربون** — «كلما زاد عدد ذرات الكربون زادت درجة الغليان؛ قارن
     غاز البترول ($C_{1} - C_{4}$) أقل من ٤٠°م بالمخلفات الصلبة (أكثر من $C_{26}$) أكثر من ٥٠٠°م.»
     (highlight the plot; switch `sel` 1 → 8).
  5. **ماذا لو قلَّت حرارة الفرن؟** — «خفّض حرارة الفرن إلى ٣٠٠°م: الأجزاء التي درجة غليانها أعلى من
     ٣٠٠°م لا تتبخر وتبقى في قاع البرج.» (`params: {Tf: 300}`).

---

## 4. `scenes/u7-cracking-reforming.json` — التكسير الحراري والحفزي وإعادة التشكيل

* **Lesson / page:** u7l3, PDF 136 («زيادة إنتاج الجازولين»: three equations). Placeholder at the end of
  the lesson, after the added note on reforming.
* **What it shows:** ball-and-stick molecules of the book's three equations. Carbon chains are
  zig-zag: carbon `j` of a chain at `(x0 + 0.75*j, 0.25*(-1)^j, 0)`; C–C bonds `rod` radius 0.05
  grey; each carbon has two H (white spheres) at `±0.55` in z (and slightly up/down), C–H `rod`
  radius 0.035; chain ends carry one extra H along the chain axis. Build each chain with a `repeat`
  (var `j`) over a template {C sphere, 2 H spheres, 2 C–H rods, 1 C–C rod to the next carbon
  (`visible: "j < n-1"`)}.
  * `proc = 1` thermal cracking (`C_{17}H_{36} + H_{2} → C_{9}H_{20} + C_{8}H_{18}`): one 17-carbon
    chain; an `H2` molecule (2 H + rod) flies in from above. Animation phase
    `s = clamp((mod(t, 8) - 1)/3, 0, 1)`: the bond between carbons 9 and 10 fades
    (`opacity 1 - s`), the left 9-carbon part moves by `-1.2*s` in x, the right 8-carbon part by
    `+1.2*s`, and the two H of H₂ travel to the two new chain ends. A heater (red emissive `box`
    under the molecule) with label «٥٥٠–٦٠٠°م، ٢٠–٥٠ ضغط جوي، في معزل عن الهواء».
  * `proc = 2` catalytic cracking (`C_{12}H_{26} → C_{7}H_{16} + C_{5}H_{10}`): a 12-carbon chain lies
    on a grey catalyst slab (`box` 10 × 0.2 × 3, label «حفاز $Al_{2}O_{3}$ / $SiO_{2}$ — ٤٥٠°م»).
    The bond 7–8 breaks; one H atom moves from the 5-carbon fragment to the end of the 7-carbon
    fragment; the 5-carbon fragment then closes into a ring: carbon positions go from the chain
    to a regular pentagon (radius 0.65) with `lerp(chain, ring, s2)`,
    `s2 = clamp((mod(t,8) - 4)/2, 0, 1)` (cyclopentane, «هيدروكربون مشبع حلقي»).
  * `proc = 3` reforming (`C_{5}H_{12} + C_{5}H_{12} → C_{10}H_{22} + H_{2}`): two 5-carbon chains
    approach end to end; one H leaves each joining end and the two H form an `H2` molecule that
    flies away; a new C–C bond appears (`opacity s`). Label «عامل حفاز + حرارة».
* **Params:**
  | id | label | min | max | step | value | unit |
  |---|---|---|---|---|---|---|
  | `proc` | العملية (choice): 1 «التكسير الحراري»، 2 «التكسير الحفزي»، 3 «إعادة التشكيل» | 1 | 3 | 1 | 1 | – |
  | `slowmo` | سرعة العرض | 0.25 | 1 | 0.25 | 1 | – |
* **Vars:** `CL = proc==1?17 : proc==2?12 : 10` (carbon atoms on the reactant side);
  `HL = proc==1?38 : proc==2?26 : 24` (hydrogen atoms on the reactant side, H₂ included);
  `CR = CL`, `HR = HL` (product side: 9+8, 20+18; 7+5, 16+10; 10, 22+2).
* **Readouts:** «ذرات الكربون في المتفاعلات» `CL`; «ذرات الكربون في النواتج» `CR`; «ذرات الهيدروجين في
  المتفاعلات» `HL`; «ذرات الهيدروجين في النواتج» `HR` (all 0 digits) — the student sees that each
  equation is balanced. A `text` above the molecules shows the equation of the selected process.
* **Guided tour (Arabic):**
  1. **لماذا نكسِّر الجزيئات؟** — «التقطير التجزيئي المباشر لا يعطي سوى ٢٠٪ من النواتج كجازولين، لذلك
     تُكسَّر الجزيئات الكبيرة إلى جزيئات الجازولين.» (`params: {proc: 1}`, `time: 0`, `playing: false`).
  2. **التكسير الحراري (مثال الكتاب)** — «$C_{17}H_{36} + H_{2} \rightarrow C_{9}H_{20} + C_{8}H_{18}$ عند
     ٥٥٠–٦٠٠°م: الكربون ١٧ = ٩ + ٨، والهيدروجين ٣٦ + ٢ = ٢٠ + ١٨.» (`playing: true`).
  3. **التكسير الحفزي** — «في درجة حرارة معتدلة وضغط عادي على السليكا والألومينا:
     $C_{12}H_{26} \rightarrow C_{7}H_{16} + C_{5}H_{10}$، والناتج الحلقي المشبع يزيد من فاعلية
     الجازولين.» (`params: {proc: 2}`, `time: 0`).
  4. **إعادة التشكيل** — «عكس التكسير: جزيئا بنتان يكوِّنان ديكان باستخدام عامل حفاز وحرارة:
     $C_{5}H_{12} + C_{5}H_{12} \rightarrow C_{10}H_{22} + H_{2}$.» (`params: {proc: 3}`, `time: 0`).
  5. **حفظ الذرات** — «في كل عملية يبقى عدد ذرات الكربون والهيدروجين ثابتاً قبل التفاعل وبعده؛ لذلك
     المعادلات موزونة.» (highlight the readouts).

---

### Not proposed (and why)

* Carbide-theory reactions (PDF 128) could be a fifth ball-and-stick scene (acetylene → ethene →
  ethane, 3 C₂H₂ → C₆H₆), but scene 4 already teaches the same ball-and-stick idea; left out to keep
  the unit at four scenes.
* Gravity and magnetic surveys (PDF 130–131) are simple «lower reading over the target» maps; a 2D map
  would do, so no 3D scene.

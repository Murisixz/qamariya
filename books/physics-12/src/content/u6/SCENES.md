# Unit 6 — 3D scene proposals (QScene)

Six interactive scenes for «الإشعاع والمادة». A `scene3d` placeholder block
(`origin: "added"`) is already in the lesson at the place given below. Inside the scene
all numbers are in SI units. Labels and readouts are in Arabic. UI accents use the unit
colour `#2E7D4F`.

The constants are the book's: `h = 6.625e-34 J·s`, `c = ع_ض = 3e8 m/s`,
`e = سـ_e = 1.6e-19 C`, `m_e = ك_e = 9.1e-31 kg`, `1 eV = 1.6e-19 J`, `1 Å = 1e-10 m`.

The symbols match the book:

| Symbol | Meaning |
|---|---|
| جـ | potential difference |
| جـ_ه | stopping potential |
| ت | cell current |
| ش | light intensity |
| f, f_o | frequency, threshold frequency |
| w_o | work function |
| طا_ع | maximum kinetic energy |
| λ | wavelength |
| طا١, طا٢, طا٣ | energy levels |

Photon colour helper (used by several scenes): `rgb = wavelengthToRGB(λ in nm)` for
380–750 nm. Below 380 nm, draw violet `#8A2BE2` with a faint glow and the label
«فوق بنفسجية». Above 750 nm, draw dark red `#7A0000` and label it «تحت حمراء».

---

## 1. `scenes/u6-electroscope-uv.json` — الكشاف الكهربائي والأشعة فوق البنفسجية

* **Lesson / page:** u6l1, PDF page 148 (activity ١, fig. 1 أ/ب/جـ).
* **What it shows:** a gold-leaf electroscope on a wooden base (`#8B5A2B`).
  * A glass jar (transparent, opacity 0.15) contains a brass rod (`#C9A227`) with two
    thin gold leaves (`#E8C547`) hinged at the bottom.
  * On top sits a disc carrying a clean zinc plate (light grey `#B8BCC2`).
  * Above it hangs a box-shaped mercury-vapour lamp (lilac `#B39DDB`). When it is on, it
    sends a violet cone of wavy rays down onto the plate.
  * An optional glass sheet (pale cyan, opacity 0.3) can slide in between the lamp and
    the plate.
  * Charges are drawn as small «−» (blue `#2F6FD6`) or «+» (red `#D64545`) symbols on the
    plate and the leaves. Their number is proportional to |q|.
  * Emitted photoelectrons are small blue spheres (radius 0.03).
* **Physics** (q in relative units, from −1 to +1):
  * Leaf half-angle: `θ = 40° * sqrt(|q|)`.
  * Electron emission rate while the lamp is on and the glass is out:
    `R = k * I_uv`, with `k = 30 electrons/s` at full intensity (visual).
  * Negative plate: `dq/dt = + R / 300`, until q reaches 0. Then it stops; the book
    shows the leaves closing at neutral. The electrons fly upward and away.
  * Positive plate: electrons leave the plate, curve back and land on it again (return
    arcs, `y = v0*t − 2*t²`). q stays the same, or grows very slightly, capped at +1, so
    the leaves stay open.
  * Glass in: the rays stop at the glass. R = 0 and nothing changes.
* **Sliders and toggles:**

  | Control | Label | Range | Default |
  |---|---|---|---|
  | slider `q0` | الشحنة الابتدائية | 0–1 (relative) | 0.8 |
  | toggle `sign` | نوع الشحنة | سالبة / موجبة | سالبة |
  | slider `I_uv` | شدة الأشعة فوق البنفسجية | 0–100 % | 70 |
  | toggle `glass` | اللوح الزجاجي | — | off |
  | toggle `lamp` | المصباح | — | on |

* **Readouts:** شحنة الكشاف q (relative, 2 d.p., with its sign), زاوية انفراج الورقتين θ
  (degrees), عدد الإلكترونات المتحررة (running count), حالة الظاهرة («تحدث» / «لا تحدث»).
* **Guided tour:**
  1. «لوح سالب الشحنة». Params: sign = سالبة, glass off, lamp on. Text: «تتحرر
     الإلكترونات الضوئية من سطح الزنك فيقل انفراج الورقتين تدريجياً ثم تنطبقان: هذه هي
     الظاهرة الكهروضوئية.»
  2. «اللوح الزجاجي». Params: reset q0 = 0.8, glass on. Text: «الزجاج العادي يمتص
     الأشعة فوق البنفسجية فلا تصل إلى الزنك، فيبقى الانفراج ثابتاً.»
  3. «لوح موجب الشحنة». Params: sign = موجبة, glass off. Text: «الإلكترونات المتحررة
     تعود إلى اللوح الموجب، وشحنته لا تقل بل تزداد إيجابية، فتبقى الورقتان منفرجتين.»

## 2. `scenes/u6-photocell.json` — تجربة مليكان: التيار وجهد الإيقاف

* **Lesson / page:** u6l3, PDF page 152 (after figs. 5–7; also uses figs. 3 and 4).
* **What it shows:**
  * An evacuated tube with a quartz window, drawn as a transparent glass capsule with a
    small clear disc as the window.
  * Inside are a curved cathode C (concave metal sheet, colour depends on the metal) and
    a thin anode rod A (copper `#B87333`).
  * A light beam enters through the window. It is a cylinder of particles coloured by λ,
    and its density is proportional to the intensity ش.
  * Electrons are blue spheres leaving C with random speeds up to v_max. In a retarding
    field they slow down, turn back and fall onto C again.
  * Outside the tube are a galvanometer G (dial with a needle deflection proportional
    to ت), a voltmeter, and a battery block with a polarity switch drawn as a double
    switch, as in fig. 3.
  * A floating 2D panel on the right plots ت against جـ, from −5 to +10 V, for the
    current settings. A dot marks the present voltage. A ghost copy of the previous curve
    is kept for comparison, as in figs. 6 and 7.
* **Physics:**
  * Photon: `f = c/λ`, `E = h f` (shown in eV).
  * `KEmax = h f − w0`. If it is ≤ 0, there is no emission (`f < f0 = w0/h`).
  * Stopping potential: `V0 = KEmax / e`. Fastest speed: `v_max = sqrt(2 KEmax / m_e)`.
  * Saturation current: `Is = 10 µA * (ش / 100 %)` when f ≥ f0, otherwise 0.
  * Characteristic curve (book shape: not zero at جـ = 0, zero at −V0):
    `ت(V) = Is * clamp((V + V0) / (V0 + 1.0), 0, 1)`, where 1.0 V is the voltage at
    which saturation is reached.
  * Electron motion: anode–cathode gap d = 0.05 m, so `a = e V / (m_e d)` toward A
    (negative V gives deceleration). The visual speed is scaled.
* **Sliders and selector:**

  | Control | Label | Range | Default |
  |---|---|---|---|
  | `lambda` | الطول الموجي λ | 150–700 nm (step 5) | 400 |
  | `I` | الشدة الضوئية ش | 0–100 % (step 5) | 60 |
  | `V` | فرق الجهد جـ | −5…+10 V (step 0.05) | 3 |
  | `metal` (integer) | معدن المهبط, values from table 1 (w0 in eV) | 0–6 | 1 |

  `metal` values: 0 البوتاسيوم 2.0 · 1 الصوديوم 2.46 · 2 الألمنيوم 4.08 · 3 النحاس 4.7 ·
  4 الزنك 4.31 · 5 الرصاص 4.14 · 6 الحديد 4.5.
* **Readouts:** التردد f (Hz, scientific), طاقة الفوتون hf (eV), دالة الشغل w_o (eV),
  التردد الحرج f_o (Hz), الطاقة الحركية العظمى طا_ع (eV and J), جهد الإيقاف جـ_ه (V),
  السرعة العظمى (m/s), شدة التيار ت (µA), «تيار التشبع» (µA).
* **Guided tour:**
  1. «الشدة والتيار». Params: metal 1, λ 400, V 3. Animate ش from 30 to 90. Text: «زيادة
     الشدة الضوئية تزيد تيار التشبع، لكن جهد الإيقاف لا يتغير (شكل ٦).»
  2. «التردد وجهد الإيقاف». Animate λ from 450 to 250. Text: «كلما زاد تردد الضوء ازداد
     جهد الإيقاف، أي ازدادت الطاقة الحركية العظمى للإلكترونات (شكل ٧).»
  3. «التردد الحرج». Params: metal 3 (النحاس), λ 300. Text: «طاقة الفوتون أقل من دالة
     الشغل للنحاس: لا ينبعث أي إلكترون مهما زادت الشدة.»
  4. «قياس جهد الإيقاف». Params: metal 1, λ 300, then V slides to −1.68. Text: «اعكس
     الجهد وزده حتى ينعدم التيار: عندها جـ_ه سـ_e = طا_ع ≈ ١,٦٨ إلكترون فولت (سؤال ١٥
     في تقويم الوحدة).»

## 3. `scenes/u6-einstein-energy.json` — معادلة إينشتاين: من أين تأتي طاقة الإلكترون؟

* **Lesson / page:** u6l4, PDF page 156 (fig. 9 أ و ب; example ١).
* **What it shows:**
  * Left: a 3D version of fig. 9أ. A metal block (deep purple `#5B3FD6`) forms a
    rectangular potential well. Its top face is the dashed «السطح» line at E = 0 (طا_ع
    = صفر). The well floor is at −w0, scaled at 1 eV = 0.5 scene units.
  * An electron (blue sphere) rests on the floor.
  * A photon wave-packet, coloured by λ, comes in from the upper left and is absorbed
    (it vanishes).
  * The electron then rises along a vertical arrow of length hf. The arrow is split into
    two colour segments: «w_o» (grey, floor to surface) and «½ ك_e ع_e²» (green
    `#2E7D4F`, above the surface). The electron leaves the surface with a speed
    proportional to v.
  * If hf < w0, the electron rises only partway, then falls back, and a red label says
    «لا انبعاث».
  * Right: a floating 2D graph as in fig. 9ب, with the line `KE = h f − w0`. The
    x-intercept is labelled f_o, the dashed extension meets −w_o on the energy axis, and
    a dot marks the current f.
* **Physics:** `E = h c / λ`; `KE = E − w0`; `f0 = w0 / h`; `λ0 = h c / w0`;
  `v = sqrt(2 KE / m_e)`. Energies are shown in J and eV.
* **Sliders:**

  | Slider | Label | Range | Default |
  |---|---|---|---|
  | `lambda` | الطول الموجي | 1500–8000 Å (step 10) | 5893 |
  | `w0` | دالة الشغل | 1.5–5.0 eV (step 0.01) | 1.75 |

  Preset buttons set w0 from table 1: البوتاسيوم 2.0, الصوديوم 2.46, الألمنيوم 4.08,
  النحاس 4.7, الزنك 4.31, الرصاص 4.14, الحديد 4.5.
* **Readouts:** hf (J, eV), w_o (J, eV), طا_ع = hf − w_o (J, eV), f, f_o (Hz),
  λ_o (Å), سرعة الإلكترون (m/s).
* **Guided tour:**
  1. «المثال (١)». Params: λ = 5893, w0 = 1.75. Text: «طاقة الفوتون ≈ ٣,٣٧ × ١٠⁻¹⁹
     جول، يُستهلك منها w_o ≈ ٢,٨ × ١٠⁻¹⁹ جول لتحرير الإلكترون، ويبقى ٠,٥٧٦ × ١٠⁻¹⁹ جول
     طاقة حركية (٠,٣٦ إ.ف).»
  2. «الطول الموجي الحرج». Animate λ up to 7100 Å. Text: «عند λ_o ≈ ٧١٠٠ أنجستروم
     تكفي طاقة الفوتون فقط لتحرير الإلكترون دون طاقة حركية؛ وبعدها لا انبعاث.»
  3. «معدن آخر». Preset النحاس, λ = 2000. Text: «دالة شغل النحاس كبيرة (٤,٧ إ.ف)، فيلزمه
     ضوء فوق بنفسجي: الطاقة الحركية ≈ ١,٥١ إ.ف.»
  4. «ميل الخط». Show three lines for 2.0, 2.46 and 4.7 eV. Text: «الخطوط متوازية لأن
     ميلها جميعاً هو ثابت بلانك h، ويختلف فقط الجزء المقطوع (دالة الشغل).»

## 4. `scenes/u6-xray-tube.json` — أنبوب الأشعة السينية وطيفها

* **Lesson / page:** u6l6, PDF page 160 (figs. 12 and 14; example ٢).
* **What it shows:**
  * The tube of fig. 12: a horizontal glass bulb (pale yellow, opacity 0.25).
  * At the right is the cathode C: a filament coil that glows orange, labelled «ل»,
    connected to a small battery «ي».
  * At the left is the anode A: a heavy tungsten block (`#6E6E6E`) with an inclined face.
  * Electrons (blue points) stream from C to A and speed up visibly; their colour shifts
    to white as they get faster.
  * At the target, X-rays leave in all directions as thin violet-white rays. A lead shield
    (dark grey half-shells) surrounds the bulb. Only rays passing the small window on top
    continue as the beam «حزمة من الأشعة السينية».
  * A high-voltage source «جـ» (red/blue leads) is connected across the tube.
  * A floating panel plots the intensity against λ from 0 to 1.2 Å, like fig. 14.
* **Physics:**
  * Electron: `KE = e V`, `v = sqrt(2 e V / m_e)` (non-relativistic, as in the book).
  * Shortest wavelength: `λmin = h c / (e V)`. Highest frequency: `fmax = e V / h`.
  * Continuous spectrum (Kramers shape):
    `I(λ) = A * i * (λ/λmin − 1) / λ²` for λ > λmin, and 0 below. The amplitude A is
    chosen so that the 50 kV curve's peak fills the panel.
  * Characteristic lines: two narrow Gaussian peaks at fixed wavelengths
    `λ1 = 0.55 Å`, `λ2 = 0.75 Å` (schematic positions read off fig. 14أ, labelled «طيف
    خطي مميز للهدف»). They appear only when λmin is below the line. They never move
    when V changes.
* **Sliders and toggles:**

  | Control | Label | Range | Default |
  |---|---|---|---|
  | `V` | فرق الجهد جـ | 5–50 kV (step 0.1 kV) | 20 kV |
  | `i` | تيار الأنبوب (عدد الإلكترونات) | 10–100 % | 60 |
  | toggle `lines` | إظهار الطيف الخطي | — | on |

* **Readouts:** طاقة الإلكترون (J, keV), سرعة الإلكترون (m/s), أقصر طول موجي λ (Å),
  أكبر تردد f (Hz).
* **Guided tour:**
  1. «تسريع الإلكترونات». Params: V = 20 kV. Text: «يعجّل فرق الجهد العالي الإلكترونات
     المنبعثة من المهبط، فتصطدم بالهدف بسرعة عالية فتنبعث الأشعة السينية في كل
     الاتجاهات، ولا يخرج إلا ما يمر من نافذة الدرع الرصاصي.»
  2. «أقصر طول موجي». Animate V from 20 to 50 kV. Text: «كلما زاد فرق الجهد قصر أقصر
     طول موجي في الطيف المتصل (λ = hع_ض / جـ سـ_e): من ٠,٦٢ إلى ٠,٢٥ أنجستروم تقريباً
     (شكل ١٤ب).»
  3. «المثال (٢)». Params: V = 12.42 kV. Text: «عند فرق جهد ≈ ١٢٤٢٠ فولت يكون أقصر طول
     موجي واحد أنجستروم.»
  4. «الطيف المميز». Toggle lines on; vary V. Text: «لاحظ أن الخطين الحادين لا يتحركان
     عند تغيير الجهد: فهما يعتمدان على مستويات الطاقة في ذرات الهدف.»

## 5. `scenes/u6-laser-transitions.json` — الامتصاص والانبعاث التلقائي والانبعاث المستحث

* **Lesson / page:** u6l7, PDF page 167 (figs. 15 and 16).
* **What it shows:**
  * Two horizontal level bars: طا١ (lower, white) and طا٢ (upper, white), 2 units apart.
  * Atoms (or their electrons) are spheres sitting on a bar: blue `#2F6FD6` on طا١ and
    red `#D64545` on طا٢.
  * Photons are travelling sinusoidal ribbons with an arrowhead, coloured by λ and
    labelled hf.
* **Modes** (integer slider `mode`):
  * 0 «امتصاص مستحث»: a photon arrives and is absorbed; one atom jumps from طا١ to طا٢.
  * 1 «انبعاث تلقائي»: an excited atom waits a random time (exponential, mean 1 s
    visual), drops to طا١, and emits a photon in a random direction with random phase.
  * 2 «انبعاث مستحث»: an incoming photon passes an excited atom. The atom drops and a
    second photon leaves with the same direction and phase (the ribbons overlap
    exactly).
  * 3 «تضخيم (سلسلة)»: a row of 16 atoms. A fraction `p` of them is excited. Each
    stimulating photon doubles at every excited atom it meets: 1 → 2 → 4 → 8 → 16, all in
    phase. If it meets a ground-state atom, it is absorbed instead.
* **Physics:**
  * `hf = طا٢ − طا١`; `λ = h c / (طا٢ − طا١)`.
  * Photon count after n stimulated generations: `N = 2^n`.
  * Net gain per atom passed: `g = (N2 − N1) / N`. The beam grows if N2 > N1 (inversion)
    and is absorbed otherwise.
* **Sliders:**

  | Slider | Label | Range | Default |
  |---|---|---|---|
  | `mode` | — | 0–3 | 0 |
  | `dE` | فرق الطاقة طا٢ − طا١ | 1.5–3.2 eV (step 0.01) | 1.79 |
  | `p` | نسبة الذرات المثارة | 0–100 % (mode 3) | 75 |

* **Readouts:** طاقة الفوتون (eV, J), الطول الموجي (Å), التردد (Hz), عدد الفوتونات
  المترابطة, عدد الذرات في طا٢ / طا١, «استيطان عكسي: نعم / لا».
* **Guided tour:**
  1. «الامتصاص المستحث». mode 0. Text: «فوتون طاقته تساوي طا٢ − طا١ يُمتص فتنتقل الذرة
     إلى المستوى المثار.»
  2. «الانبعاث التلقائي». mode 1. Text: «تعود الذرة المثارة من تلقاء نفسها، والفوتون
     المنبعث له نفس التردد لكن طوره واتجاهه عشوائيان: ضوء غير مترابط كما في المصابيح.»
  3. «الانبعاث المستحث». mode 2. Text: «الفوتون الساقط يحث الذرة المثارة على العودة
     فيخرج فوتونان متطابقان في التردد والطور واتجاه الانتشار.»
  4. «الاستيطان العكسي». mode 3: first p = 75 %, then p = 30 %. Text: «عندما يكون عدد
     الذرات في طا٢ أكبر منه في طا١ يتضخم الضوء (١ ← ٢ ← ٤ ← ٨…)، وإلا فإن الذرات
     الأرضية تمتص الفوتونات.»

## 6. `scenes/u6-ruby-laser.json` — داخل جهاز ليزر الياقوت

* **Lesson / page:** u6l8, PDF page 171 (figs. 17, 18 and 19).
* **What it shows:**
  * The device of fig. 17, in a cut-away view:
    * a pink translucent ruby rod (`#E0457B`, opacity 0.6), 10 units long, radius 0.5;
    * a fully reflecting mirror «مرآة عاكسة ١٠٠٪» (silver disc) at the left end;
    * a partly reflecting mirror «مرآة عاكسة ٩٥٪» (silver disc, opacity 0.5) at the
      right end;
    * a helical xenon flash lamp (white glass tube, 6 turns) around the rod, which
      flashes white-green while pumping;
    * an outer polished-aluminium cylinder (opacity 0.15), a power supply box
      «مصدر كهربائي» and a switch «مفتاح».
  * Inside the rod, 3 rows × 14 chromium atoms, as in fig. 19:
    * blue dots are in the ground state طا١;
    * red dots are excited (طا٢, or briefly طا٣, drawn with a lighter red).
  * Red photon ribbons appear. Spontaneous photons go in random directions and leave
    through the sides. Photons along the axis bounce between the mirrors and multiply.
  * When the cavity photon number passes a threshold, a bright red beam `#FF1A1A` exits
    through the 95 % mirror, labelled «أشعة الليزر λ = ٦٩٤٣ Å».
  * A side panel shows the level diagram of fig. 18:
    * طا١ at the bottom;
    * two short bars طا'٢ and طا''٢ marked «مستويات شبه مستقرة»;
    * two wide magenta bands طا'٣ and طا''٣ marked «مستويات علوية غير مستقرة»;
    * a green and a blue up-arrow for pumping, dashed arrows down to طا٢, and red
      down-arrows for 6943 and 6428 Å.
    * The arrows light up as the matching events happen.
* **Physics** (three-level rate equations, visual time scale; N = 42 atoms):
  * `dN3/dt = W·N1 − N3/τ32`
  * `dN2/dt = N3/τ32 − N2/τ21 − B·n·(N2 − N1)`
  * `N1 = N − N2 − N3`
  * `dn/dt = B·n·(N2 − N1) − n·(1 − R)/τrt + s·N2/τ21` (s = small spontaneous seed
    fraction, 0.01).
  * Output power: `P_out ∝ n·(1 − R)/τrt`.
  * Visual constants: τ32 = 0.05 s (stands for the book's ~10⁻⁸ s), τ21 = 3 s (stands for
    the long metastable lifetime), τrt = 0.2 s, B = 0.02.
  * Laser photon energy: `E = h c / 6943 Å ≈ 2.86e-19 J ≈ 1.79 eV`.
* **Sliders:**

  | Slider | Label | Range | Default |
  |---|---|---|---|
  | `W` | قدرة مصباح الزينون | 0–100 % (maps to 0–2 s⁻¹) | 60 |
  | `R` | انعكاسية المرآة الجزئية | 80–100 % | 95 |
  | `play` | خطوة | 1–5 (jumps to the book's steps) | — |

* **Readouts:** عدد الذرات في طا١ / طا٢ / طا٣, «استيطان عكسي: نعم / لا» (N2 > N1), عدد
  الفوتونات بين المرآتين, شدة الشعاع الخارج (relative), الطول الموجي ٦٩٤٣ Å, طاقة
  الفوتون (eV).
* **Guided tour:**
  1. «الإثارة» (fig. 19أ–ب). Text: «يثير ضوء مصباح الزينون ذرات الكروم من المستوى الأرضي
     طا١ إلى المستويين العلويين غير المستقرين.»
  2. «التراكم والاستيطان العكسي» (fig. 19جـ). Text: «تنتقل الذرات تلقائياً وبسرعة إلى
     المستوى شبه المستقر طا٢ وتتراكم فيه حتى يصبح عددها أكبر منه في طا١.»
  3. «الفوتونات الموازية للمحور» (fig. 19د–هـ). Text: «الفوتونات التلقائية المائلة تخرج
     من الجوانب، ويبقى ما يتحرك بين المرآتين ذهاباً وإياباً فيحث ذرات أخرى فيتضخم
     العدد.»
  4. «خروج الشعاع» (fig. 19و). Then set R = 100 %. Text: «ينفذ جزء من الحزمة عبر المرآة
     الجزئية فيخرج شعاع أحمر متوازٍ طوله الموجي ٦٩٤٣ أنجستروم. ولو كانت المرآتان عاكستين
     تماماً لما خرج شيء.»

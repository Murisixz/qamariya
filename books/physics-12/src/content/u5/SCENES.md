# Unit 5 — Atomic Physics: 3D scene proposals

Six scenes. Each has a `scene3d` placeholder block (`origin: "added"`) already inserted in
the lesson at the place listed. Constants follow the book: h = 6.625×10⁻³⁴ J·s,
e = 1.6×10⁻¹⁹ C, mₑ = 9.1×10⁻³¹ kg, k (ى) = 9×10⁹ N·m²/C², E₁ = −13.6 eV,
r₁ = 0.528 Å, v₁ = 2.2×10⁸ cm/s, R_H ≈ 109 677.6 cm⁻¹ (1.0968×10⁷ m⁻¹), c = 3×10⁸ m/s.
Wavelength → colour: use a standard piecewise RGB map for 380–760 nm; outside that range
draw the photon white-grey and label it «فوق بنفسجي» or «تحت الحمراء».

---

## 1. `scenes/u5-spectra.json` — continuous, emission and absorption spectra

* **Lesson / page:** u5l2, p121 (after «خطوط الامتصاص لذرة الهيدروجين»; figures 3, 5, 6).
* **Shows:** a bench along the x-axis: light source (left) → slit (thin dark box with a gap)
  → optional gas cell (transparent cylinder, faint pink, `visible` when mode = 2) → glass
  prism (triangular prism, light blue, opacity 0.5) → a white screen (plane, 6 × 1.2) on the
  right. Behind the screen a horizontal spectrum strip made of 190 thin boxes (`repeat`,
  i = 0…189, λ = 380 + 2·i nm, colour from λ). Rays: a white beam from source to prism, then
  a fan of 7 coloured `line`s from prism to screen (continuous mode) or only the line
  colours (emission mode).
* **Modes** (`choice` param `mode`):
  0 «مصباح متوهج» — continuous: every strip box visible, full brightness.
  1 «هيدروجين مثار» — emission: strip box visible only within ±1 nm of the H lines
    656.3, 486.1, 434.0, 410.2 nm; background black.
  2 «ضوء أبيض خلال غاز الهيدروجين» — absorption: all boxes visible except the four H lines
    (drawn black).
  3 «زئبق مثار» — emission lines 404.7, 435.8, 546.1, 577.0, 579.1 nm.
  4 «نيون مثار» — emission lines 585.2, 588.2, 594.5, 597.6, 603.0, 607.4, 609.6, 614.3,
    616.4, 621.7, 626.6, 633.4, 638.3, 640.2, 650.6, 659.9, 692.9, 703.2 nm.
* **Driving formulas:** position on the screen x = x₀ + 0.012·(λ − 570) (linear
  dispersion, enough for teaching); photon energy E = hc/λ = 1240/λ(nm) eV.
* **Sliders:** `mode` (choice, above); `cursor` λ 380–760 nm, step 1, value 656 — moves a
  small white triangle marker under the strip.
* **Readouts:** «الطول الموجي» = cursor (nm, 0 digits); «بالأنجستروم» = 10·cursor (Å);
  «طاقة الفوتون» = 1240/cursor (eV, 2 digits).
* **Guided tour:**
  1. «طيف متصل» — mode 0: «ضوء المصباح المتوهج يتحلل بالمنشور إلى جميع ألوان الطيف دون انقطاع: هذا طيف متصل.»
  2. «طيف انبعاث خطي» — mode 1: «غاز الهيدروجين المثار لا يشع إلا أطوالاً موجية محددة: أربعة خطوط مرئية فقط.»
  3. «طيف امتصاص» — mode 2: «عندما يمر الضوء الأبيض خلال غاز الهيدروجين تختفي الأطوال الموجية نفسها فتظهر خطوط داكنة.»
  4. «لكل عنصر بصمته» — mode 4, cursor 640: «خطوط النيون تختلف عن خطوط الهيدروجين والزئبق؛ لذلك استُخدم المطياف للكشف عن العناصر.»

---

## 2. `scenes/u5-rutherford-scattering.json` — Rutherford’s gold-foil experiment

* **Lesson / page:** u5l4, p123 (after figure 9).
* **Shows:** grey lead block (box) with a radium source (small glowing sphere) inside; a
  beam of 40 alpha particles (`particles`, yellow dots) moving +x toward a thin gold foil
  (plane, gold colour, 0.02 thick); a semi-transparent ZnS cylinder (radius 4, open,
  light-green, opacity 0.25) around the foil; small white flashes (spheres, emissive,
  short-lived via `visible: fract(t…) < 0.1`) where particles hit the cylinder. A second
  inset group (top right, scaled ×1) shows one atom: in Thomson mode a large pink sphere
  (radius 1) with green electrons; in Rutherford mode a tiny red nucleus (radius 0.05)
  with electrons far away, plus the trajectory of one «test» alpha particle drawn as a
  `curve`.
* **Driving formulas:** distance of closest head-on approach
  d = k·(2e)(79e)/KE → d(fm) = 227.5 / KE(MeV).
  Rutherford deflection for impact parameter b: θ = 2·atan(d / (2b)).
  Hyperbolic path (polar, nucleus at focus): r(φ) = (b² · 2/d) / (1 + ε cos φ) with
  ε = sqrt(1 + (2b/d)²); asymptotes at φ = ±acos(−1/ε).
  Thomson mode: θ_max ≈ 0.025° (book value) — the test path is drawn almost straight.
  Beam particles: each particle i has b_i = (i/40)·B (B = 150 fm, scaled); particles with
  b_i < d/2 · cot(45°) = d/2 are reflected (θ > 90°).
* **Sliders:** `model` (choice: «تومسون» 0 / «رذرفورد» 1, value 1); `KE` 2–10 MeV, step 0.5,
  value 5; `b` 0–150 fm, step 1, value 40 (impact parameter of the test particle).
* **Readouts:** «زاوية الانحراف θ» = model ? 2·atan(d/(2b))/deg : 0.025 (°, 1 digit);
  «أقرب مسافة من النواة» = (d/2)·(1 + 1/sin(θ/2)) (fm, 0 digits); «d» (fm).
* **Guided tour:**
  1. «التجربة» — model 1, b 150: «جسيمات ألفا تنطلق من مصدر مشع داخل قالب رصاص نحو صفيحة رقيقة من الذهب.»
  2. «معظمها ينفذ» — b 120: «بعيداً عن النواة لا تكاد الجسيمات تنحرف؛ لأن معظم حجم الذرة فراغ.»
  3. «الارتداد» — b 5: «الجسيم المتجه نحو النواة مباشرة يرتد بزاوية قريبة من ١٨٠°، وهذا ما لا يفسره نموذج تومسون.»
  4. «مقارنة بنموذج تومسون» — model 0: «لو كانت الشحنة الموجبة موزعة بانتظام لما تجاوز الانحراف ٠٫٠٢٥ من الدرجة.»

---

## 3. `scenes/u5-blackbody.json` — blackbody radiation curves

* **Lesson / page:** u5l5, p126 (after figure 13).
* **Shows:** left: a cut-open hollow sphere (cavity, grey `sphere` with `opacity` 0.3 and a
  small hole) with a red ray (`line` with 6 bounces) entering the hole — figure 12. Its
  inner glow colour = blackbody colour of the current temperature (mix from
  #300000 at 1000 K → #FF3000 at 2000 K → #FFA040 at 3500 K → #FFF4E0 at 5500 K → #CAD8FF at
  8000 K). Right: a `plot` panel 8 × 5, x = 0–4 μm, y = 0–1 (relative), with three fixed
  curves (2000 K red, 3000 K green, 4000 K blue, as in figure 13), one live curve (white,
  thicker) for the slider temperature, and a translucent band 0.38–0.76 μm labelled
  «مدى الرؤية».
* **Driving formula (Planck):** I(λ,T) = (2hc²/λ⁵) / (exp(hc/(λ k_B T)) − 1);
  in μm with C₂ = hc/k_B = 14 388 μm·K: I ∝ λ⁻⁵/(exp(14388/(λT)) − 1); normalise all curves
  by the 4000 K peak so the 4000 K curve peaks at 1.0.
  Peak position (added, not in the book): λ_max = 2898/T μm (marker dot on the live curve).
* **Sliders:** `T` 1000–7000 K, step 100, value 3000.
* **Readouts:** «درجة الحرارة» (K); «الطول الموجي عند قمة المنحنى» = 2898/T (μm, 2 digits);
  «القدرة الكلية نسبةً إلى 3000 K» = (T/3000)^4 (×, 2 digits).
* **Guided tour:**
  1. «جسم بارد نسبياً» — T 1500: «معظم الإشعاع تحت الأحمر؛ لذلك يبدو الجسم معتماً في بداية التسخين.»
  2. «توهج أحمر» — T 3000: «يدخل طرف المنحنى منطقة الرؤية من جهة اللون الأحمر.»
  3. «توهج أبيض» — T 5500: «تقع قمة المنحنى داخل الطيف المرئي فيبدو الجسم أبيض.»
  4. «المعضلة» — T 4000: «فشلت الفيزياء التقليدية في وصف هذه المنحنيات، فافترض بلانك تكميم طاقة الإشعاع: طا = ن hf.»

---

## 4. `scenes/u5-bohr-atom.json` — Bohr orbits, speed and energy

* **Lesson / page:** u5l7, p132 (after figure 15).
* **Shows:** red nucleus (sphere r 0.15, «+» label) at the origin; circular orbits
  (`torus`, tube 0.01, axis y) for n = 1…5 with radii R_n = 0.25·n² scene units (blue),
  plus one dashed forbidden orbit between n = 1 and n = 2 (radius 0.6, grey, `line`
  dashed). A green electron sphere moves on orbit `n` with angular speed
  ω_n = ω₁/n³ (because v ∝ 1/n and r ∝ n²), ω₁ = 6 rad/s. A tangent `arrow` shows the
  velocity (length ∝ 1/n). On «transition» a wavy photon (`curve` sine along a ray,
  colour from λ) leaves the atom (emission) or arrives (absorption).
* **Driving formulas:** r_n = n²·r₁ (r₁ = 0.528 Å); v_n = v₁/n (v₁ = 2.2×10⁸ cm/s);
  E_n = −13.6/n² eV; L = n·ħ; photon: hf = E_i − E_f, λ(nm) = 1240/|E_i − E_f|.
* **Sliders:** `n` 1–5, step 1, value 1 (current orbit); `nf` 1–4, step 1, value 1
  (target orbit for the transition); `go` toggle «انتقال» (0/1) that animates the electron
  from n to nf over 1 s and emits/absorbs the photon.
* **Readouts:** «نصف قطر المدار» = 0.528·n² (Å, 3 digits); «السرعة» = 2.2e8/n (cm/s,
  sci); «الطاقة» = −13.6/n² (eV, 3 digits); «كمية التحرك الزاوي» = n (ħ);
  «طاقة الفوتون» = 13.6·abs(1/nf² − 1/n²) (eV, 2 digits); «الطول الموجي» = 1240/that (nm).
* **Guided tour:**
  1. «المستوى الأرضي» — n 1: «الإلكترون في المدار الأول: أقرب مدار وأكبر سرعة وأقل طاقة (−١٣٫٦ إ.ف). الذرة لا تشع.»
  2. «المدارات المكممة» — n 3: «نصف القطر يتناسب مع ن²: نق٣ = ٩ نق١، والسرعة تقل: ع٣ = ع١/٣.»
  3. «امتصاص» — n 1, nf 2: «تمتص الذرة فوتوناً طاقته ١٠٫٢ إ.ف فينتقل الإلكترون إلى المستوى الثاني.»
  4. «انبعاث» — n 3, nf 2: «عند عودة الإلكترون من ن = ٣ إلى ن = ٢ ينبعث فوتون أحمر طوله ٦٥٦ نانومتر (Hα).»

---

## 5. `scenes/u5-hydrogen-series.json` — energy-level diagram and spectral series

* **Lesson / page:** u5l8, p137 (after figures 17 and 18).
* **Shows:** a 3D energy-level diagram: thin horizontal boxes (width 8) at heights
  y = 0.5·E_n (eV) for n = 1…7, labelled «ن = n» and «−13.6/n² إ.ف»; a semi-transparent green
  slab above y = 0 labelled «مستويات طاقة متصلة»; a red downward `arrow` from level n_i to
  level n_f; a photon (`curve` sine wave, colour from λ) flying out to the right; on the
  right a `plot`/strip showing all lines of the chosen series as vertical ticks on a λ axis
  (log scale 80–8000 nm) with the current line highlighted. Optional toggle «كل السلسلة»
  draws all arrows of the series (as in figure 17).
* **Driving formulas:** 1/λ = R_H·(1/n_f² − 1/n_i²), R_H = 1.0968×10⁷ m⁻¹;
  ΔE = 13.6·(1/n_f² − 1/n_i²) eV; f = c/λ. Series name from n_f: 1 ليمان، 2 بالمر،
  3 باشن، 4 براكيت، 5 بفوند. Region: λ < 380 nm «فوق بنفسجي», 380–760 «مرئي», > 760 «تحت الحمراء».
  Use n_i_eff = max(n_i, n_f + 1).
* **Sliders:** `nf` 1–5, step 1, value 2; `ni` 2–8, step 1, value 3 (8 means «∞» → series
  limit, i.e. 1/n_i² = 0); `all` toggle (0/1).
* **Readouts:** «الطول الموجي» (nm, 1 digit) and (Å, 0 digits); «طاقة الفوتون» (eV, 2 digits);
  «التردد» (Hz, sci); «السلسلة»; «المنطقة».
* **Guided tour:**
  1. «سلسلة ليمان» — nf 1, ni 2: «الانتقال ٢ ← ١ أطول موجة في ليمان (١٢١٦ Å) وهي فوق بنفسجية.»
  2. «نهاية السلسلة» — nf 1, ni 8: «عندما ن_i = ∞ نحصل على أقصر موجة في ليمان (٩١١ Å).»
  3. «سلسلة بالمر المرئية» — nf 2, ni 3, all 1: «خطوط بالمر تنتهي عند ن = ٢ وتقع في الطيف المرئي: Hα الأحمر ٦٥٦٤ Å.»
  4. «سلاسل تحت الحمراء» — nf 3, ni 4: «باشن وبراكيت وبفوند تقع في منطقة تحت الحمراء، وقد اكتُشف أكثرها بعد أن تنبأت بها نظرية بوهر.»

---

## 6. `scenes/u5-bohr-sommerfeld.json` — Bohr–Sommerfeld elliptical orbits

* **Lesson / page:** u5l8, p142 (after figure 20).
* **Shows:** red nucleus at the origin; for the chosen principal number n, all n sub-orbits
  drawn as `curve` ellipses with the nucleus at one focus (colours: n_θ = n blue circle,
  n_θ = n−1 teal, … n_θ = 1 orange); the selected sub-orbit thicker with a green electron
  moving on it (faster near the nucleus). Axes of the selected ellipse drawn as dashed
  `line`s (semi-major a, semi-minor b) like the arrows in figure 20.
* **Driving formulas:** a = n²·s (s = 0.3 scene units); b = a·n_θ/n;
  c = sqrt(a² − b²); the ellipse is centred at (−c, 0) so that one focus is at the
  origin (the nucleus): x(u) = −c + a·cos u, z(u) = b·sin u, u = 0…2π. Electron: solve Kepler approximately with
  eccentric anomaly E ≈ M + e·sin M (two iterations), M = ω·t, ω = 2/n³, e = c/a.
* **Sliders:** `n` 1–4, step 1, value 3; `nth` 1–4, step 1, value 1 (clamped to n);
  `all` toggle «إظهار كل المدارات الفرعية» value 1.
* **Readouts:** «عدد المدارات الفرعية» = n; «الاختلاف المركزي» = sqrt(1 − (nth/n)²)
  (2 digits); «المحور الأكبر / الأصغر» = n/nth (2 digits).
* **Guided tour:**
  1. «ن = ١» — n 1: «المدار الأول لا ينقسم؛ مداره دائري (ن_θ = ١).»
  2. «ن = ٢» — n 2, nth 1: «المدار الثاني ينقسم إلى مدارين: دائري (ن_θ = ٢) وإهليلجي (ن_θ = ١).»
  3. «ن = ٣» — n 3, nth 1: «ثلاثة مدارات فرعية تناظر ثلاثة خطوط طيفية دقيقة بدلاً من خط واحد.»
  4. «تمرين» — n 4, all 1: «من أجل ن = ٤ توجد أربعة مدارات فرعية (سؤال ١٥ في تقويم الوحدة).»

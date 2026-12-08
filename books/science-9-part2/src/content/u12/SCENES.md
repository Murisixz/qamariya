# Unit 12 — 3D scene proposals (QScene) — «الضغط في المواد الصلبة والموائع»

Four scenes. Each has a `scene3d` placeholder (`origin: "added"`) at the place given. Arabic labels,
Arabic-Indic digits in readouts, unit colour `#1F7A7A`. The book uses g = 10 N/kg (ثقل كيلوجرام = ١٠ نيوتن);
the scenes use the same value.

---

## 1. `scenes/u12-pressure-area.json` — الضغط والمساحة والقوة

* **Lesson / page:** u12l1, PDF page 82 (activities 2 and 3, figs. 2–3, p.80–81; examples p.82).
* **What it shows:** a shallow tray of fine sand (sandy `surface`, 60 × 40 cm, deformable top
  grid) and a brick (box 20 × 10 × 5 cm, terracotta) that can rest on any face. Up to 3 bricks can be
  stacked. When placed, the brick sinks into the sand; a ruler (`rod` with tick `text`) beside it
  shows the depth. A downward `arrow` from the brick's centre of mass shows the pressing force
  (length ∝ weight), and a semi-transparent coloured patch under the brick shows the contact area.
  Optional second mode «السكين»: a knife blade pressing on a loaf with three edge choices (wide side,
  thick back, sharp edge; contact areas 20 cm², 2 cm², 0.05 cm²) — the loaf deforms/cuts when
  pressure exceeds a threshold.
* **Model:**
  * contact area `A` (cm²) = 200 (face 20×10), 100 (20×5), 50 (10×5);
  * weight `W = n × w` with `n` bricks (1–3) and brick weight `w` (ثقل جم);
  * pressure `P = W / A` (ثقل جم/سم²) and in SI `P = (W/1000 × 10) / (A × 10⁻⁴)` نيوتن/م²;
  * sinking depth `d = k × P` (k chosen so 40 ثقل جم/سم² → 2 cm), clamped to 4 cm.
* **Sliders / toggles:** `face` choice «٢٠×١٠» / «٢٠×٥» / «١٠×٥»; `n` عدد القوالب 1–3; `w` وزن القالب
  1000–3000 ثقل جم (step 100, default 2000); `mode` «قوالب الطوب» / «السكين»; `labels` toggle.
* **Readouts:** «القوة الضاغطة» W, «المساحة» A, «الضغط» P in both units, «عمق الأثر» d.
  A live `plot` panel: P against A for the current weight (hyperbola) with the current point marked.
* **Guided tour:**
  1. «النشاط (٢): قالب واحد» — face 20×10, n = 1. «لاحظ عمق غوص القالب في الرمل.»
  2. «زد القوة» — n = 2 then 3. «المساحة نفسها، والوزن يتضاعف: الضغط يزداد.»
  3. «النشاط (٣): غيّر الوجه» — n = 1, face 10×5. «الوزن نفسه على مساحة أصغر: الأثر أعمق.»
  4. «مثال (١) من الكتاب» — w = 3000, custom area 200 cm². «الضغط = ٣٠٠٠ ÷ ٢٠٠ = ١٥ ثقل جم/سم².»
  5. «السكين» — mode knife. «الجانب الحاد مساحته صغيرة جداً فيكون الضغط كبيراً فيقطع بسهولة.»

## 2. `scenes/u12-liquid-pressure.json` — ضغط السائل: العمق والكثافة والاتجاهات

* **Lesson / page:** u12l2, PDF page 86 (activities 1–3, figs. 1–3, p.84–86; examples p.86–87).
* **What it shows:** station A: a transparent vertical tube (`tube`, 4 cm wide, 30 cm tall) on a stand,
  its lower end closed by a rubber membrane (`surface` that bulges downward as a paraboloid). Liquid
  fills it to height `h` (blue for water, yellow for oil, light-cyan for salt water). Station B: two
  identical tubes side by side (water / oil) at the same height, membranes compared. Station C: a
  balloon filled with water from a tap; toggling «اثقب» makes 8 holes around it and `particles`
  jets spray out perpendicular to the surface in all directions, jet length ∝ local pressure.
  Pressure `arrow`s at a probe point (draggable depth) point in 6 directions with equal length.
* **Model:**
  * pressure at depth `y` below the surface: `P = ρ × g × y` with ρ = 1000 (ماء), 920 (زيت طبخ),
    1030 (ماء مالح) kg/m³, g = 10;
  * membrane bulge `b = c × P(h)` (c chosen so 30 cm of water → 1.5 cm bulge);
  * tank readout for example 1: `P = W / A`.
* **Sliders / toggles:** `h` ارتفاع السائل 0–30 cm; `liquid` «ماء» / «زيت طبخ» / «ماء مالح»;
  `probe` عمق النقطة 0–h; `compare` toggle (station B); `pierce` toggle (station C).
* **Readouts:** «ضغط السائل عند القاع» (نيوتن/م²), «تحدب الغشاء» (سم), «الضغط عند النقطة» and a `plot`
  of P against depth (straight line through the origin, one line per liquid when comparing).
* **Guided tour:**
  1. «النشاط (١)» — water, h from 0 to 30 cm. «كلما زاد ارتفاع الماء زاد تحدب الغشاء.»
  2. «النشاط (٢): الماء والزيت» — compare on, h = 20 cm. «الارتفاع واحد، والماء أكثف فضغطه أكبر.»
  3. «النشاط (٣): في جميع الاتجاهات» — pierce on. «يندفع الماء من كل الثقوب: الضغط في جميع الاتجاهات.»
  4. «مثال (٢) من الكتاب» — sea water column, probe at 3 m then 5 m (scaled view). «٣٠٠٠٠ نيوتن/م² على
     عمق ٣ م تصبح ٥٠٠٠٠ نيوتن/م² على عمق ٥ م (تناسب طردي).»

## 3. `scenes/u12-torricelli-barometer.json` — بارومتر تورشيللي والارتفاع عن سطح البحر

* **Lesson / page:** u12l3, PDF page 92 (figs. 3–4 p.90, table 1 p.91, summary p.92).
* **What it shows:** left: a column of air (dashed prism, as fig. 3) above 1 cm² of ground, coloured
  by density (denser = darker blue near the ground), on a curved Earth surface. Right: a Torricelli
  barometer — a glass tube (`tube`, 1 m) inverted in a dish of mercury (silver), mercury column of
  height `H`, empty «فراغ تورشيللي» at the top, a scale in cm. An `arrow` on the dish surface shows
  air pressure pushing down. A small mountain profile with a marker shows the current altitude
  (sea level, 100 m, 120 m, 200 m, 250 m from the book's table, up to Sana'a ≈ 2250 m).
* **Model:** `P(z) = 1013 × exp(−z / 8400)` mbar (gives 1001 mbar at 100 m; the book's table is shown
  as points next to the curve with the note that its values are the book's measurements);
  `H = 76 × P / 1013` cm Hg; `1 mbar = 100 Pa`.
* **Sliders / toggles:** `z` الارتفاع عن سطح البحر 0–3000 m; `table` toggle «قيم الجدول (١)» (snaps
  z to the 5 tabulated altitudes and shows the book's pressure); `units` choice «مللي بار» / «باسكال» /
  «سم زئبق».
* **Readouts:** «الضغط الجوي» in the chosen unit, «ارتفاع عمود الزئبق» H (cm), a `plot` of P against z
  with the table points.
* **Guided tour:**
  1. «عمود الهواء (الشكل ٣)» — z = 0. «الضغط الجوي هو وزن عمود الهواء على وحدة المساحات.»
  2. «تجربة تورشيللي» — z = 0. «يحمل ضغط الهواء عمود زئبق طوله ٧٦ سم = ١٠١٣ مللي بار.»
  3. «الجدول (١)» — table on, z = 250 m. «٩٨٨ مللي بار: يقل الضغط كلما ارتفعنا.»
  4. «صنعاء والحديدة» — z = 2250 m vs 0. «عمود الزئبق أقصر في صنعاء: الضغط الجوي أقل.»

## 4. `scenes/u12-bernoulli-wing.json` — مبدأ برنولي: شريط الورق وجناح الطائرة

* **Lesson / page:** u12l3, PDF page 91 (activity 3, fig. 8 p.91; wing fig. 10 p.94).
* **What it shows:** mode «شريط الورق»: a paper strip 15 × 3 cm (`surface`, bendable) held at one
  end; air `particles` stream over its upper surface from a "mouth" source; the strip rises as the
  air speed increases. Mode «جناح الطائرة»: a wing cross-section (curved top, flat bottom) in a wind
  stream; streamlines (`curve`s) crowd above the wing; particle speed shown by colour (fast = red).
  Pressure `arrow`s on the upper and lower surfaces (lower longer) and a net «قوة الرفع» arrow.
* **Model:** upper-surface speed `v_top = v (1 + s)`, lower `v_bottom = v`, with shape factor `s`
  (0.25 for the wing, 0.6 above the strip when blowing); pressure difference
  `ΔP = ½ ρ (v_top² − v_bottom²)`, ρ = 1.2 kg/m³; lift `F = ΔP × A`; strip lift angle grows with
  F until it balances the strip's weight (0.01 N).
* **Sliders / toggles:** `v` سرعة الهواء 0–60 m/s (strip: 0–15 m/s); `mode` «شريط الورق» / «جناح
  الطائرة»; `streamlines` toggle.
* **Readouts:** «سرعة الهواء فوق / تحت», «الضغط فوق أقل بـ» ΔP (باسكال), «قوة الرفع» F.
* **Guided tour:**
  1. «النشاط (٣)» — strip, v = 0. «الشريط متدلٍّ: الضغط فوقه وتحته متساويان.»
  2. «انفخ» — v = 10 m/s. «الهواء السريع فوق الشريط ضغطه أقل، فيرتفع الشريط.»
  3. «مبدأ برنولي» — show arrows. «ضغط المائع يقل بزيادة سرعته.»
  4. «جناح الطائرة (الشكل ١٠)» — wing mode, v = 50 m/s. «الجناح محدب من أعلى: سرعة الهواء فوقه أكبر،
     فتتولد قوة ترفعه إلى أعلى.»

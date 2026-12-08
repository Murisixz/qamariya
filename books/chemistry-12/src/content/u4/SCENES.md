# Unit 4: 3D scene proposals (QScene) for «الطاقة والتفاعلات النووية»

These are five interactive scenes for the nuclear chemistry unit. Each one already has a `scene3d` placeholder block (`origin: "added"`) in its lesson, at the place given below.

- Labels, readouts and tour texts are in Arabic.
- UI accents use the unit colour `#7A4FA0`.
- Units follow the book:
  - masses in «و.ك.ذ» (u) or «جم»
  - energies in «مليون إلكترون ڤولت» (written with ڤ, as in the book)
  - time in «سنة» / «يوم»
- Nuclide labels use the pre-script form `{}^{A}_{Z}X` (`$…$` in `text` objects), as in the lessons.

Every scene uses the same colour code, so the student recognises the same thing everywhere:

| thing | look |
|---|---|
| proton p | red sphere `#E0433B`, radius 0.18 |
| neutron n | blue sphere `#3B6FE0`, radius 0.18 (a free neutron also gets a short faint trail) |
| nucleus | a packed cluster of red and blue spheres (use `repeat` on a Fibonacci sphere), as in figs. ٤-٤ and ٤-٥ of the book |
| alpha α (${}^{4}_{2}He$) | a tight cluster of 2 red and 2 blue spheres, yellow halo |
| beta⁻ β | small yellow emissive sphere `#FFD23F` with the label «$β^-$» |
| positron β⁺ | small magenta emissive sphere `#FF4FD8` with the label «$β^+$» |
| gamma γ | wavy `curve` (sinusoid along the flight direction), violet `#9B59FF`, emissive |
| energy flash | short white–yellow `particles` burst |

Motion is driven by `t` (seconds). Physical times are scaled to screen time; the readouts always show the physical value.

---

## 1. `scenes/u4-mass-spectrometer.json`: مطياف الكتلة وفصل النظائر

* **Lesson / page:** u4l1, PDF page 74. The placeholder comes right after the neon example; fig. ٤-١ (mass spectrometer) is on PDF 73.
* **What it shows:** a simplified Bainbridge/Aston mass spectrometer, laid flat on the x–z plane, seen from above at an angle.
  * An **ion source** «مصدر الأيونات» (box, left) emits ions in pulses.
  * Two **accelerating plates** «ألواح التسريع» (thin boxes marked + and −) follow it.
  * A **velocity slit** «شق» comes next.
  * A semicircular **magnetic-field region** «المجال المغناطيسي» shows B as a translucent violet box with small × marks (`repeat` of `text` «×»), the field pointing into the screen.
  * A **detector plate** «الكاشف (لوح فوتوغرافي)» lies along the entry line.
  * The ions are neon isotopes, each a coloured sphere:
    * ${}^{20}Ne^{+}$ green `#3BB273`
    * ${}^{21}Ne^{+}$ orange `#F39C12`
    * ${}^{22}Ne^{+}$ cyan `#38C6D9`
  * Each ion flies along a semicircle of radius r (`curve`, drawn progressively as the ion moves) and lands on the detector, where a bright spot grows.
  * Spot brightness and spot height ∝ abundance.
  * A `plot` panel (top-right) shows the **mass spectrum**: bars at m = 20, 21, 22 with heights equal to the abundance percentages.
* **Model / rules:**
  * Radius in the field: `r = m·v/(q·B)`.
    * For singly charged ions of the same speed, r ∝ m.
    * Use `r = r0·(m/20)` with r0 = 3 units at the default B. Larger B makes every r smaller: `r = 3·(m/20)·(B0/B)`.
  * Ion emission: each pulse emits isotope i with probability = abundance_i / 100, so that ion counts follow the abundances.
  * Atomic mass (the book's relation, PDF 74):
    «الكتلة الذرية = (كتلة النظير الأول × نسبته + كتلة الثاني × نسبته + …) ÷ مجموع النسب».
* **Sliders / toggles:**
  * `B` «شدة المجال المغناطيسي»: 0.5–2 (relative), default 1.
  * `a20` «نسبة ${}^{20}Ne$ ٪»: 0–100, default 90.
  * `a21` «نسبة ${}^{21}Ne$ ٪»: 0–10, default 0.27, step 0.01.
  * `a22`: computed as 100 − a20 − a21 and clamped ≥ 0. Show it as a readout, not a slider.
  * Toggle «إظهار المسارات» (on).
  * Choice «العنصر»: النيون (default) / الكلور (${}^{35}Cl$, ${}^{37}Cl$ at 75 % / 25 %, used by review Q11).
* **Readouts:**
  * r for each isotope (in screen units, relative).
  * Counts on the detector.
  * «الكتلة الذرية للعنصر = …» to 4 decimals.
  * The formula with the current numbers substituted.
* **Tour (Arabic):**
  1. «في مصدر الأيونات تُفقد الذرات إلكتروناً فتصبح أيونات موجبة، ثم تُسرَّع بين اللوحين.»
  2. «داخل المجال المغناطيسي ينحني مسار كل أيون في نصف دائرة؛ النظير الأثقل ينحني أقل (نصف قطره أكبر).»
  3. «لاحظ البقع على الكاشف: كل بقعة نظير، وشدة البقعة تدل على نسبة وجوده.»
  4. «مثال الكتاب: النيون ٢٠ و٢١ و٢٢ بنسب ٩٠٪ و٠٫٢٧٪ و٩٫٧٣٪ ⟸ الكتلة الذرية = (٢٠ × ٩٠ + ٢١ × ٠٫٢٧ + ٢٢ × ٩٫٧٣) ÷ ١٠٠ = ٢٠١٩٫٧٣ ÷ ١٠٠ = ٢٠٫١٩٧٣.» (Set the sliders to 90 / 0.27 and show the readout 20.1973.)
  5. «اختر الكلور: ${}^{35}Cl$ و${}^{37}Cl$ بنسبة ٣ : ١ ⟸ الكتلة الذرية = ٣٥٫٥ (سؤال التقويم ١١).»

---

## 2. `scenes/u4-binding-energy-curve.json`: منحنى متوسط طاقة الترابط

* **Lesson / page:** u4l4, PDF page 78, right after fig. ٤-٢.
* **What it shows:**
  * A large `plot` (or a 3D `curve` on a back wall) of **average binding energy per nucleon** (y, «مليون إلكترون ڤولت لكل نيوكليون», 0–9) against **mass number A** (x, 0–240).
  * Labelled points as in fig. ٤-٢: ${}^{2}H$ (1.11), ${}^{4}He$ (7.07), ${}^{7}Li$ (5.61), ${}^{10}B$ (6.48), ${}^{16}O$ (7.98), ${}^{18}O$ (7.77), ${}^{56}Fe$ (8.79), ${}^{84}Kr$ (8.72), ${}^{238}U$ (7.57). Add the nuclei named in the text (PDF 79): ${}^{28}Si$ (8.45), ${}^{138}La$ (8.38) and ${}^{235}U$ (the book's 7.6).
  * A cursor (vertical line + sphere on the curve) follows the slider A.
  * In front of the plot, a 3D nucleus built from A nucleons (Z red, A − Z blue) rebuilds itself as A changes. Use Z from the stability line `Z ≈ A/(1.98 + 0.0155·A^{2/3})`, rounded.
  * Shaded bands:
    * green «أكثر العناصر استقراراً (A من ٢٨ إلى ١٣٨، ٨٫٤–٨٫٧ م.إ.ف)»
    * left side «عناصر خفيفة ← تميل إلى الاندماج» with an arrow pointing right
    * right side «أنوية ثقيلة ← تميل إلى الانشطار» with an arrow pointing left
* **Model / rules:**
  * Curve: semi-empirical mass formula per nucleon,
    `B/A = (15.8·A − 18.3·A^{2/3} − 0.714·Z(Z−1)/A^{1/3} − 23.2·(A−2Z)²/A)/A` for A ≥ 24 (it gives 8.73 at Fe-56 and 7.62 at U-235).
  * For A ≤ 20 the formula is too low (7.0 at C-12, 7.5 at O-16), so draw a smooth spline through the real values below, and blend linearly into the formula between A = 20 and A = 24:
    * ${}^{2}H$ 1.11
    * ${}^{3}He$ 2.57
    * ${}^{4}He$ 7.07
    * ${}^{6}Li$ 5.33
    * ${}^{12}C$ 7.68
    * ${}^{7}Li$ 5.61
    * ${}^{10}B$ 6.48
    * ${}^{16}O$ 7.98
    * ${}^{18}O$ 7.77
    * ${}^{20}Ne$ 8.03
  * Book anchor points:
    * the maximum near Fe-56, ≈ 8.79
    * ${}^{235}U$ = **7.6** (book PDF 79)
    * the band 8.4–8.7 for A from 28 to 138
  * Helium calculation (book PDF 76–78), shown in a side panel when A = 4:
    * mass defect = 4.032979 − 4.00260 = 0.030379 u
    * E = Δm·c² = 0.03038 × 1.6605×10⁻²⁷ kg × (3×10⁸)² = 4.54×10⁻¹² J
    * 4.54×10⁻¹² ÷ 1.602177×10⁻¹³ = 28.3 MeV
    * 28.3 ÷ 4 = **7.075 MeV** per nucleon
* **Sliders / toggles:**
  * `A` «العدد الكتلي»: 1–240, integer, default 4.
  * Toggle «إظهار مناطق الاندماج والانشطار» (on).
  * Toggle «حساب الهيليوم خطوة بخطوة» (on when A = 4).
* **Readouts:**
  * A, Z, N.
  * «متوسط طاقة الترابط = … مليون إلكترون ڤولت»
  * «طاقة الترابط الكلية ≈ (متوسط × A) = …»
  * A stability word: «مستقرة جداً / متوسطة / أقل استقراراً».
* **Tour (Arabic):**
  1. «كلما زاد متوسط طاقة الترابط للنيوكليون الواحد كانت النواة أكثر استقراراً.»
  2. «مثال الكتاب: نواة الهيليوم: الكتلة المفقودة ٠٫٠٣٠٣٨ و.ك.ذ ⟸ طاقة الترابط ٤٫٥٤ × ١٠⁻¹² جول = ٢٨٫٣ مليون إلكترون ڤولت ⟸ المتوسط = ٢٨٫٣ ÷ ٤ = ٧٫٠٧٥.» (A = 4, side panel open.)
  3. «حرِّك المؤشر إلى الحديد-٥٦: أعلى قمة في المنحنى، لذلك الحديد أكثر العناصر استقراراً.»
  4. «اليورانيوم-٢٣٥: ٧٫٦ فقط، فالأنوية الثقيلة تميل إلى الانشطار لتقترب من القمة.»
  5. «العناصر الخفيفة (A أقل من ٢٨) تميل إلى الاندماج لتزيد عددها الكتلي وتقترب من القمة.»

---

## 3. `scenes/u4-belt-of-stability.json`: حزام الاستقرار وأنواع التحلل

* **Lesson / page:** u4l4, PDF page 80, right after fig. ٤-٣.
* **What it shows:**
  * A 2D chart standing in 3D. The x-axis is «عدد البروتونات p (العدد الذري)», 0–100. The y-axis is «عدد النيوترونات n», 0–160.
  * A thin grey line `n = p`.
  * The **belt of stability**: a translucent green band built from the stable nuclides, as a `surface` strip between two curves. Draw it from the stable isotopes, so that the band and the position readout agree. For Z ≤ 30 use this table of the lowest and highest stable n for each Z: H 0–1, He 1–2, Li 3–4, Be 5, B 5–6, C 6–7, N 7–8, O 8–10, F 10, Ne 10–12, Na 12, Mg 12–14, Al 14, Si 14–16, P 16, S 16–20, Cl 18–20, Ar 18–22, K 20–22, Ca 20–28, Sc 24, Ti 24–28, V 27–28, Cr 26–30, Mn 30, Fe 28–32, Co 32, Ni 30–36, Cu 34–36, Zn 34–40. For 31 ≤ Z ≤ 83 use a smooth band: centre `n_c(Z) = Z + 0.0066·Z²` (n_c ≈ 66 at Z = 50, 120 at Z = 80, 124 at Z = 82, so n/p goes from 1 to about 1.5, as between the book's two lines) and half-width `w(Z) = 0.5 + 0.08·Z`. (Do not use n = p as the lower edge of the belt: Na-22, Al-26 and P-30, which have n = p, must fall **below** it.) The belt ends at Z = 83 («بعد حزام الاستقرار (Z > 83): غير مستقرة»).
  * Black dots for a sample of stable nuclides. Red dots for some radioactive ones (as in the book's legend: red = مشع, black = مستقر).
  * A selected nucleus is a highlighted sphere at (Z, N), with a small 3D cluster model beside the chart.
  * Buttons apply a decay. The nucleus jumps along an arrow on the chart, and the emitted particle flies off from the cluster model:
    * «فقدان بيتا $β^-$»: (Z, N) → (Z+1, N−1)
    * «فقدان بوزيترون $β^+$»: (Z, N) → (Z−1, N+1)
    * «أسر إلكترون»: (Z, N) → (Z−1, N+1); an electron flies in from an orbit
    * «فقدان ألفا»: (Z, N) → (Z−2, N−2)
    * «انطلاق جاما»: no move; violet wave only
* **Model / rules (from the book, PDF 79–80):**
  * Z < 20: stable when n = p.
  * 20 ≤ Z ≤ 83: stable when n > p.
  * Z > 83: unstable.
  * Above the belt (n/p too large) → emits **beta**.
  * Below the belt (n/p too small): heavy nuclei emit **alpha**; light ones emit a **positron** or capture an electron.
  * Magic numbers 2, 8, 20, 28, 50, 82 (and 126 for n) are drawn as faint dashed grid lines with the caption «الأرقام السحرية».
  * The scene states the position («أعلى الحزام / داخل الحزام / أسفل الحزام / بعد الحزام») and suggests the decay the book predicts. Rule: Z > 83 → «بعد الحزام»; n above the highest stable n (or above n_c + w) → «أعلى»; n below the lowest stable n (or below n_c − w) → «أسفل»; a stable nuclide → «داخل الحزام». For the presets use these fixed answers, which follow the book's examples: C-14 أعلى (بيتا)، Na-24 أعلى (بيتا)، Co-60 أعلى (بيتا + جاما)، Na-22 أسفل (بوزيترون)، Al-26 أسفل (أسر إلكتروني)، Cl-36 أسفل (أسر إلكتروني، كما في الكتاب PDF 83؛ n = 19 تقع بين النظيرين المستقرين، فهذه النتيجة تُثبَّت يدوياً)، U-238 بعد الحزام (ألفا). With the table, the decay products N-14، Ne-22، Mg-24، Mg-26، S-36 and Ni-60 show as «داخل الحزام»; Th-234 stays «بعد الحزام».
* **Sliders / toggles:**
  * Choice «النواة» with these presets:
    * ${}^{14}_{6}C$ (default)
    * ${}^{22}_{11}Na$
    * ${}^{26}_{13}Al$
    * ${}^{60}_{27}Co$
    * ${}^{238}_{92}U$
    * ${}^{36}_{17}Cl$
    * ${}^{24}_{11}Na$
  * Or free sliders `Z` 1–100 and `N` 0–160.
  * Decay buttons, as listed above.
  * Toggle «الأرقام السحرية».
* **Readouts:**
  * The nuclide symbol in pre-script form.
  * Z, N, A.
  * «n/p = …» to 3 decimals.
  * The position relative to the belt.
  * The suggested decay.
  * The last decay written as a balanced equation, e.g. «$ {}^{14}_{6}C \rightarrow {}^{14}_{7}N + {}^{0}_{-1}\beta $».
* **Tour (Arabic):**
  1. «كل نقطة سوداء نواة مستقرة؛ لاحظ أنها تتجمع في حزام يسمى حزام الاستقرار.»
  2. «للأنوية الخفيفة (Z أقل من ٢٠) يقع الحزام على الخط n = p، ثم ينحني للأعلى: الأنوية المتوسطة تحتاج نيوترونات أكثر من البروتونات.»
  3. «مثال الكتاب: الكربون-١٤ (٦ بروتونات، ٨ نيوترونات) أعلى الحزام ⟸ يفقد جسيم بيتا ويصبح نيتروجين-١٤ داخل الحزام: $ {}^{14}_{6}C \rightarrow {}^{14}_{7}N + {}^{0}_{-1}\beta $.»
  4. «الصوديوم-٢٢ أسفل الحزام ⟸ يفقد بوزيتروناً ويصبح نيون-٢٢.»
  5. «اليورانيوم-٢٣٨ بعد الحزام ⟸ يفقد جسيم ألفا: العدد الذري يقل ٢ والعدد الكتلي يقل ٤ فيصبح ثوريوم-٢٣٤.»

---

## 4. `scenes/u4-half-life.json`: عمر النصف والتأريخ بالكربون-14

* **Lesson / page:** u4l6, PDF page 84, right after the half-life applications list. The definition «عمر النصف» is on PDF 83, and «٥٧١٥ سنة» for C-14 is on PDF 84.
* **What it shows:**
  * A 10 × 10 × 2 grid of 200 small nuclei (`repeat`), sitting on a sample tray.
  * Undecayed nuclei are orange `#F39C12` and labelled «C-14».
  * Decayed nuclei turn grey-blue `#8FA3B8` («N-14»). Each emits a small yellow β particle that flies upward, then fades.
  * A `plot` panel draws the curve **N(t)/N₀ against t** live, with dashed guide lines at ½, ¼, ⅛ and at t = 1, 2, 3 half-lives.
  * A clock dial shows the elapsed time in half-lives.
  * A **fossil mode** replaces the tray with a stylised fossil (a fish skeleton made of `rod`s on a rock box). Its glow intensity ∝ remaining C-14.
* **Model / rules:**
  * `N = N₀·(1/2)^{t/T½}`.
  * Each nucleus has a decay time drawn deterministically, `t_i = −T½·log2(u_i)` with fixed pseudo-random u_i, so that replays are identical and the count follows the curve on average.
  * Remaining mass: `m = m₀·(1/2)^{t/T½}`.
  * Age from the remaining fraction f: `t = T½ · log2(1/f)`.
  * Time scaling: one half-life = 4 s of screen time.
* **Sliders / toggles:**
  * `T` «عمر النصف»: preset choice «الكربون-14: ٥٧١٥ سنة» (default), «نظير افتراضي: ٥ أيام» (used in added question u4l6-g03), or a free value of 1–10 000 (unit chosen with the preset).
  * `m0` «الكتلة الابتدائية (جم)»: 10–200, default 80.
  * `f` «النسبة المتبقية في الأحفورة ٪»: 1–100, default 25. Fossil mode only.
  * Toggles: «تشغيل/إيقاف», «وضع الأحفورة».
* **Readouts:**
  * The elapsed time in years/days and in «أعمار النصف».
  * «عدد الأنوية المتبقية = …».
  * «الكتلة المتبقية = … جم».
  * In fossil mode: «عمر الأحفورة ≈ … سنة».
* **Tour (Arabic):**
  1. «عمر النصف هو الزمن اللازم لتحلُّل نصف كمية العينة المشعة.»
  2. «شاهد: بعد عمر نصف واحد يبقى النصف، وبعد عمرين يبقى الربع، وبعد ثلاثة يبقى الثمن؛ لا يمكن معرفة متى تتحلل نواة بعينها.»
  3. «مثال: ٨٠ جم من نظير عمر النصف له ٥ أيام ⟸ بعد ١٥ يوماً (٣ أعمار نصف) يبقى ٨٠ ← ٤٠ ← ٢٠ ← ١٠ جم.»
  4. «مثال الكتاب: عمر النصف للكربون-14 يساوي ٥٧١٥ سنة؛ أحفورة بقي فيها ربع الكربون-14 ⟸ مرَّ عليها ٢ × ٥٧١٥ = ١١٤٣٠ سنة.» (Fossil mode, f = 25.)
  5. «بالطريقة نفسها يُقدَّر عمر الأرض من النشاط الإشعاعي لعينات اليورانيوم.»

---

## 5. `scenes/u4-chain-reaction.json`: التفاعل المتسلسل وقضبان التحكم

* **Lesson / page:** u4l6, PDF page 86, right after fig. ٤-٥. The reactor fig. ٤-٦ and its five components are on PDF 86–87.
* **What it shows:**
  * Left half: the **chain reaction** of fig. ٤-٥.
    * One slow neutron (blue sphere with a trail) hits a ${}^{235}_{92}U$ nucleus (cluster), which wobbles, elongates (scale y), splits into two smaller clusters (${}^{141}_{56}Ba$ and ${}^{92}_{36}Kr$) flying apart, and emits a flash and **3 fast neutrons**.
    * Each neutron can hit another U-235 in the next column.
    * Generations 1 → 3 → 9 → 27 are laid out left to right, as in the book's figure, with `repeat`.
  * Right half: a simplified **reactor core** in a translucent concrete dome («الدرع الواقي»).
    * Fuel rods «الوقود النووي (قضبان اليورانيوم)» are orange cylinders.
    * Control rods «قضبان التحكم (كادميوم/بورون)» are dark grey cylinders that slide in from the top.
    * The moderator/coolant «المهدِّئ والمبرِّد (ماء)» is a translucent blue fill.
    * Neutrons inside are `particles`. Their number per generation follows the multiplication factor.
* **Model / rules:**
  * Fission equation (book PDF 85):
    $ {}^{235}_{92}U + {}^{1}_{0}n \rightarrow {}^{141}_{56}Ba + {}^{92}_{36}Kr + 3\,{}^{1}_{0}n + \text{طاقة} $.
    It is checked in the panel:
    * A: 235 + 1 = 141 + 92 + 3 = 236
    * Z: 92 = 56 + 36 = 92
  * Each fission releases ν = 3 neutrons in the chain animation. For the balanced-equation readout, use the number that balances each pair: Ba-141 + Kr-92 → 3 n; Ba-140 + Kr-93 → 3 n; La-146 + Br-87 → 3 n; Cs-144 + Rb-90 → **2 n** (235 + 1 = 144 + 90 + 2).
  * Control rods absorb a fraction `a = insertion` (0–1) of them. Leakage is a fixed 0.2.
  * Multiplication factor: `k = 3·(1 − a)·(1 − 0.2)·p_slow`, where `p_slow` = 1 with the moderator on and 0.45 with it off (fast neutrons fission U-235 less often).
  * Neutron population per generation: `N_{g+1} = k·N_g`, capped for display at 300 particles.
  * State word:
    * k > 1.02: «متضاعف (غير متحكم فيه)»
    * 0.98 ≤ k ≤ 1.02: «مستقر (مفاعل يعمل)»
    * k < 0.98: «متناقص (يتوقف المفاعل)»
  * Power bar ∝ N_g.
  * At k > 1.5, show a warning «هذا ما يحدث في القنبلة الذرية: تفاعل متسلسل غير متحكم فيه».
* **Sliders / toggles:**
  * `insertion` «إدخال قضبان التحكم ٪»: 0–100, default 58 (k ≈ 1).
  * Toggle «المهدِّئ (الماء الثقيل/الجرافيت)» (on).
  * Toggle «عرض جيل بجيل» (step mode, with a «الجيل التالي» button).
  * Choice «نواتج الانشطار»: Ba-141 + Kr-92 (book equation, default) / Ba-140 + Kr-93 / La-146 + Br-87 / Cs-144 + Rb-90 (the pairs drawn in fig. ٤-٥).
* **Readouts:**
  * The generation number.
  * «عدد النيوترونات = …».
  * «عدد الانشطارات = …».
  * «k = …».
  * The state word.
  * The balanced equation for the chosen fission pair, with mass-number and atomic-number sums.
* **Tour (Arabic):**
  1. «نيوترون بطيء يصطدم بنواة يورانيوم-235 فتنشطر إلى نواتين أخف وأكثر استقراراً مع انطلاق طاقة هائلة.»
  2. «مثال الكتاب: $ {}^{235}_{92}U + {}^{1}_{0}n \rightarrow {}^{141}_{56}Ba + {}^{92}_{36}Kr + 3\,{}^{1}_{0}n $ + طاقة؛ تحقق: ٢٣٥ + ١ = ١٤١ + ٩٢ + ٣، و٩٢ = ٥٦ + ٣٦.»
  3. «النيوترونات الثلاثة تشطر أنوية جديدة: ١ ← ٣ ← ٩ ← ٢٧… هذا هو التفاعل المتسلسل.»
  4. «أدخل قضبان التحكم: تمتص النيوترونات فيصبح التفاعل مستقراً كما في المفاعل النووي، وإدخالها كاملة يوقف المفاعل.»
  5. «أطفئ المهدِّئ: النيوترونات السريعة أقل قدرة على شطر اليورانيوم-235، فيتباطأ التفاعل.»

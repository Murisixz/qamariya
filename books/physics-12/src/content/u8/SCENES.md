# Unit 8 — 3D scene proposals (QScene)

Six interactive scenes for «الطاقة الشمسية». Each one already has a `scene3d` placeholder block
(`origin: "added"`) in the lesson, at the place given below. Numbers are SI unless stated, and
labels and readouts are in Arabic. The UI accent colour is the unit colour `#D08A12`.

Colour code used in every scene:

| Item | Colour |
|---|---|
| sunlight / visible beam | `#FFD54A` (warm yellow) |
| infrared | `#C0392B` (deep red), drawn as dashed wavy lines |
| ultraviolet | `#8E44AD` (violet), drawn as dashed lines |
| heat / absorbed energy | `#FF7A1A` (orange glow) |
| water | `#3BA3E0` |
| electrons | `#3BB2E8` (cyan) |

Book values used:
- 1 سعر = 4.18 J
- 2 سعر per cm² per minute, so 0.14 J/(s·cm²)
- Sun–Earth distance 150 million km
- π = 22/7 in the book's calculation
- c = 3 × 10⁸ m/s
- Earth's energy budget: 47 % absorbed by the ground, 34 % reflected, 19 % absorbed by the atmosphere

A light ray is drawn as a thin cylinder (radius 0.02) with a moving dash texture, or as a
`repeat` of small spheres that move along the ray at `fract(t*0.8 + i/n)`. Both work as
"photon packets".

---

## 1. `scenes/u8-earth-energy-budget.json` — ميزانية الإشعاع الشمسي للأرض

* **Lesson / page:** u8l2, PDF page 190, placed after fig. 2. The scene also covers the calculation on pp.190–191 and the factors listed on p.191.
* **What it shows:**
  - A large curved Earth surface takes up the lower part of the view: a sphere of radius 30 centred at (0, −30, 0), green and brown land with blue sea patches.
  - A translucent cyan atmosphere shell of radius 31.2 (opacity 0.25) sits over it.
  - The Sun is a glowing sphere at the upper left.
  - 20 parallel incoming rays come in at `angle` from the vertical. Each ray's packets are colour-coded by fate:
    - 7 rays (34 %) bounce off the atmosphere and leave the scene (yellow arrows going up);
    - 4 rays (19 %) stop inside the atmosphere shell and make it glow orange;
    - 9 rays (47 %) reach the ground, where a warm orange glow appears.
  - At night (toggle `night`), slow dashed red infrared arrows rise from the ground.
  - A 1 cm² "tile" outlined on the ground carries a floating label «١ سم²».
* **Physics:**
  - Energy per cm² per second at normal incidence = 2 × 4.18 / 60 = 0.139 J (the book rounds to 0.14).
  - Energy on a horizontal tile = 0.14 × cos(angle) × clarity, where clarity runs from 1 (clear sky) to 0.5 (dusty sky). This adds the book's factors «درجة ميل الأشعة» and «صفاء السماء».
  - Total power of the Sun = 4π R² × 0.14, with R = 1.5 × 10¹³ cm, which gives 3.96 × 10²⁶ J/s.
* **Sliders:**
  - `angle` ميل الأشعة عن العمودي: 0–80°, step 5, default 0.
  - `clarity` صفاء السماء: 0.5–1, default 1.
  - toggle `night` ليل / نهار, default 0.
* **Readouts:**
  - Fractions: ينعكس إلى الفضاء ٣٤٪; يمتصه الغلاف الجوي ١٩٪; تمتصه الأرض ٤٧٪.
  - Energy on 1 cm² per second = 0.14·cos(angle)·clarity (J, 3 d.p.).
  - Energy on 1 m² per second = 1400·cos(angle)·clarity (J).
  - Energy emitted by the Sun = 3.96 × 10²⁶ J/s.
* **Guided tour:**
  1. «أين تذهب أشعة الشمس؟» — angle = 0. Text: «من كل ١٠٠ جزء من الإشعاع الشمسي الواصل إلى الأرض: ٣٤ تنعكس إلى الفضاء، و١٩ يمتصها الغلاف الجوي، و٤٧ تمتصها اليابسة والمسطحات المائية فتدفئ الأرض وتبخر المياه.»
  2. «سم² واحد» — Text: «كل ١ سم² من سطح الأرض يستقبل في المتوسط ٢ سعر في الدقيقة، أي ٢ × ٤,١٨ ÷ ٦٠ ≈ ٠,١٤ جول في الثانية.»
  3. «ميل الأشعة» — angle = 60. Text: «كلما مالت الأشعة توزعت الطاقة نفسها على مساحة أكبر فتقل الطاقة الساقطة على كل سم²؛ لذلك تختلف الطاقة حسب البعد عن خط الاستواء.»
  4. «صفاء السماء» — clarity = 0.5. Text: «الغبار والغيوم يمتصان ويشتتان جزءاً من الإشعاع فتقل الطاقة الواصلة إلى السطح.»
  5. «الليل» — night = 1. Text: «ليلاً يشع جزء من الطاقة المخزونة راجعاً إلى الفضاء في صورة أشعة تحت الحمراء فيبرد سطح الأرض.»

## 2. `scenes/u8-prism-spectrum.json` — تحليل ضوء الشمس بالمنشور

* **Lesson / page:** u8l3, PDF page 191. It is placed after fig. 3, inside the «تجربة»; figs. 4 and 5 and the wavelength regions of p.192 also belong to it.
* **What it shows:**
  - A triangular glass prism (extruded triangle, refractive look, opacity 0.35) stands on a table.
  - A white beam enters it from the left through a slit in a card.
  - Behind it is a white screen (box 0.05 × 3 × 4).
  - Seven coloured rays fan out from the far face to the screen, with bands from top to bottom: أحمر، برتقالي، أصفر، أخضر، أزرق، نيلي، بنفسجي.
  - Above the red band, a dashed dark-red beam lands on the screen in an invisible region, labelled «تحت الحمراء».
  - Below the violet band, a dashed violet beam does the same, labelled «فوق البنفسجية».
  - A small thermometer can be dragged along the screen (slider `probe`). Its liquid column rises most just beyond the red. This reproduces Herschel's observation, which is added context and is said so in the caption.
* **Physics:** each colour is a ray whose deviation is set by an index n(λ) = 1.50 + 0.0042/λ² (λ in µm), a Cauchy-type law. It gives the right ordering: violet bends most.

  | Band | λ (µm) |
  |---|---|
  | أحمر | 0.70 |
  | برتقالي | 0.62 |
  | أصفر | 0.58 |
  | أخضر | 0.53 |
  | أزرق | 0.47 |
  | نيلي | 0.44 |
  | بنفسجي | 0.40 |
  | UV | 0.35 |
  | IR | 0.9 |

* **Sliders:**
  - `probe` موضع المجس على الحائل: −2 … 2, default 0.
  - toggle `inv` إظهار الأشعة غير المرئية, default 1.
* **Readouts:**
  - The colour at the probe.
  - Wavelength at the probe (µm, 2 d.p.).
  - Region: «الطيف المرئي (٠,٤ – ٠,٧ ميكرو متر)» or «تحت الحمراء (٠,٧ – ١٠٠ ميكرو متر)» or «فوق البنفسجية (٠,٣ – ٠,٤ ميكرو متر تصل إلى الأرض)».
* **Guided tour:**
  1. «تحليل الضوء الأبيض» — Text: «عندما يسقط ضوء الشمس على المنشور ثم على الحائل يتكون شريط من الألوان: أحمر، برتقالي، أصفر، أخضر، أزرق، نيلي، بنفسجي.»
  2. «الطيف المرئي» — probe on green. Text: «الأشعة المرئية أطوالها الموجية من ٠,٤ إلى ٠,٧ ميكرو متر، وهي التي تبث النور وتهب الحياة للكائنات الحية.»
  3. «ما قبل الأحمر» — probe above red. Text: «الأشعة تحت الحمراء (الحرارية) من ٠,٧ إلى ١٠٠ ميكرو متر لا تراها العين لكنها تعطينا الدفء والحرارة.»
  4. «ما بعد البنفسجي» — probe below violet. Text: «يصل إلى الأرض جزء ضئيل من الأشعة فوق البنفسجية (٠,٣ – ٠,٤ ميكرو متر)، والتعرض لها مدة طويلة يسبب حروقاً جلدية.»

## 3. `scenes/u8-direct-diffuse.json` — الإشعاع المباشر والمنتشر

* **Lesson / page:** u8l3, PDF page 193, after the two definitions. It follows fig. 5 on p.192.
* **What it shows:**
  - A flat green ground holds a small person figure (capsule plus sphere) and a horizontal "sensor" plate (dark tile) next to them.
  - The Sun is at the upper left.
  - Direct rays are straight parallel yellow lines from the Sun to the plate.
  - A cloud layer is a `repeat` of 12 white translucent spheres. Its opacity and count grow with `cloud`.
  - Rays that hit the cloud break into 3–5 short scattered rays (thinner, paler) that reach the plate from many directions. These are the «أشعة منتشرة (غير مباشرة)».
  - Dust is a `repeat` of 60 tiny brown points in the air. It also scatters rays, and its amount grows with `dust`.
  - Two bars over the plate show direct (yellow) and diffuse (pale blue) power.
* **Physics:** a simple model, not from the book. The book only says that diffuse radiation grows with clouds and dust.
  - Transmission = exp(−(1.5·cloud + 0.8·dust)).
  - Direct = 1000·transmission (W/m²).
  - Diffuse = 1000·(1 − transmission)·0.35.
* **Sliders:**
  - `cloud` الغيوم: 0–1, default 0.
  - `dust` الغبار: 0–1, default 0.
* **Readouts:**
  - الإشعاع المباشر (W/m²).
  - الإشعاع المنتشر (W/m²).
  - نسبة المنتشر من الكلي (%).
* **Guided tour:**
  1. «سماء صافية» — cloud = 0, dust = 0. Text: «الإشعاع المباشر يصل من الشمس دون أن يتغير اتجاه مساره، إلا قليلاً بسبب الانكسار في الغلاف الجوي.»
  2. «غيوم وغبار» — cloud = 0.7, dust = 0.5. Text: «تنعكس الأشعة وتنكسر على الغيوم والغبار فتتشتت، ويصل جزء منها إلى السطح من جميع الاتجاهات: هذا هو الإشعاع المنتشر.»
  3. «المقارنة» — cloud = 1. Text: «كلما زادت الغيوم والغبار قل الإشعاع المباشر وزادت نسبة الإشعاع المنتشر.»

## 4. `scenes/u8-parabolic-concentrator.json` — المرآة المجمعة (القطع المكافئ)

* **Lesson / page:** u8l3, PDF page 193, at the end of «ب- المرايا المجمعة». The same scene serves the solar oven (u8l5, fig. 10, p.196) and the solar tower engine (u8l6, p.196).
* **What it shows:**
  - A paraboloid dish (surface of revolution y = r²/(4f), shiny aluminium material) on a pivot, with an «محور دوران».
  - A black holder (small dark box) sits at the focus with a pot on it.
  - 15 parallel incoming yellow rays reflect off the dish (law of reflection, computed per ray) and meet at the focus.
  - The holder's glow goes from dark to orange to white-hot as the temperature rises.
  - With `mode` = «برج», the dish is replaced by a ring of 16 small flat mirrors (heliostats) around a tower with a boiler at the top. Steam (white particles) leaves the boiler and turns a turbine wheel and a generator (rotating cylinder) that lights a bulb.
* **Physics:**
  - A ray parallel to the axis, hitting the dish at radius r, reflects through the focus (0, f).
  - Concentration ratio ≈ (dish diameter)² / (focal spot diameter)², with the spot taken as 0.05 m.
  - Collected power P = 1400·π·(D/2)² W, using the book's average 0.14 J/(s·cm²) = 1400 W/m².
  - Displayed equilibrium temperature: T = min(4000, 25 + 25·P^0.5) °C (D = 1.5 m gives about 1270 °C, D = 5 m reaches the 4000 °C cap). This is a rough illustrative curve whose upper limit is the book's figure «قد يصل إلى ٤٠٠٠ °م». The caption says it is illustrative.
* **Sliders:**
  - `D` قطر المرآة: 0.5–5 m, default 1.5.
  - `f` البعد البؤري: 0.3–2 m.
  - `mode` choice: فرن شمسي / برج شمسي.
* **Readouts:**
  - Collected power (W).
  - Temperature at the focus (°C, illustrative).
  - In tower mode, a bulb that is either «المولد يعمل» or «متوقف».
* **Guided tour:**
  1. «تجميع الأشعة» — Text: «المرآة على شكل قطع مكافئ تعكس الأشعة المتوازية فتتجمع في البؤرة.»
  2. «مرآة أكبر» — D = 4. Text: «كلما كبرت المرآة جمعت طاقة أكبر فترتفع درجة الحرارة عند نقطة التجميع، وقد تصل إلى ٤٠٠٠ °م في الأفران الكبيرة.»
  3. «الفرن الشمسي» — mode = فرن. Text: «يوضع الطعام على حامل أسود في البؤرة فيمتص الأشعة ويسخن.»
  4. «المحرك الشمسي» — mode = برج. Text: «مرايا كثيرة تركز الأشعة على غلاية فوق برج؛ يغلي الماء ويدير البخار تربيناً يدير مولداً كهربائياً: كهرباء من الشمس بطريقة غير مباشرة.»

## 5. `scenes/u8-solar-desalination.json` — التحلية بالطاقة الشمسية

* **Lesson / page:** u8l5, PDF page 195, after fig. 7.
* **What it shows:** a cut-away solar still, as in fig. 7.
  - A shallow basin with a black metal plate at the bottom holds blue sea water.
  - Over it is a glass gable roof (two tilted translucent panes).
  - A gutter (collecting channel) runs on each side and leads to a jar of fresh water.
  - Sun rays pass through the glass and are absorbed by the black plate, which glows orange.
  - Vapour particles rise from the water surface. Each condenses on a pane as a droplet, which slides down the pane to the gutter, drips into the jar, and raises its water level.
  - A salt crust (white speckles) slowly appears in the basin.
* **Physics:**
  - Absorbed power P = 0.14·cos(angle)·A_cm²·η, with η = 0.5 the still's efficiency (an added assumption).
  - Evaporation rate m = P/L, with L = 2.26 × 10⁶ J/kg, the latent heat of vaporisation, added.
  - Fresh water per day ≈ m × 8 h × 3600 s, using the book's 8–9.5 sunny hours in Yemen.
* **Sliders:**
  - `A` مساحة الحوض: 1–20 m², default 2.
  - `angle` ميل الأشعة: 0–60°.
* **Readouts:**
  - Absorbed power (W).
  - Fresh water per hour (L).
  - Fresh water per day (L).
* **Guided tour:**
  1. «امتصاص الأشعة» — Text: «تنفذ أشعة الشمس عبر الزجاج ويمتصها اللوح المعدني الأسود أسفل الحوض.»
  2. «التبخر والتكاثف» — Text: «يسخن ماء البحر فيتبخر، ويتكاثف البخار على الجدران الزجاجية ثم ينساب ماءً عذباً إلى القناتين.»
  3. «عيوب الطريقة» — A = 2 vs 20. Text: «الطريقة بطيئة، وكمية الماء العذب تعتمد على مساحة الأحواض: ضاعف المساحة تتضاعف الكمية.»

## 6. `scenes/u8-solar-cell.json` — الخلية الشمسية

* **Lesson / page:** u8l6, PDF page 198, after fig. 13. The scene also covers the copper-oxide and selenium cells of figs. 11–12 on p.197.
* **What it shows:** six stacked slabs (boxes 3 × h × 2) in the order of fig. 13, from the bottom up:

  | Layer | Look |
  |---|---|
  | قطب سالب | dark metal |
  | طبقة عاكسة | mirror-like |
  | سليكون موجب P | grey-blue |
  | سليكون سالب N | darker blue |
  | غشاء موصل شفاف | translucent |
  | قطب موجب | thin metal grid made of `repeat` strips |

  - Toggle `explode` separates the layers vertically (gap 0.6), and each layer gets a floating Arabic label.
  - Wires run from the top grid and the bottom plate to a galvanometer: a box with a needle whose rotation = 40°·I/I_max.
  - A lamp above sends photons (yellow packets) into the cell. Where photons reach the P–N junction, electron dots (cyan) are released and flow round the external circuit to the galvanometer.
  - A `cell` choice swaps the stack for the simpler cells of figs. 11–12: copper plate + copper oxide + thin gold, or iron plate + selenium + thin gold.
* **Physics:** current I ∝ light intensity (I = I_max·light), with zero current when the light is off (the book: «يستمر مرور التيار باستمرار سقوط الضوء»). Energy conversion is shown as a banner: طاقة ضوئية ← خلية شمسية ← طاقة كهربائية.
* **Sliders:**
  - `light` شدة الضوء: 0–1, default 0.8.
  - toggle `explode` تفكيك الطبقات.
  - `cell` choice نوع البطارية: سيليكونية / أكسيد النحاس / سيلينيوم.
* **Readouts:**
  - Galvanometer reading (relative %).
  - «الطاقة الضوئية ← الطاقة الكهربائية».
* **Guided tour:**
  1. «طبقات الخلية» — explode = 1. Text: «تتكون الخلية السيليكونية من ست طبقات: قطب سالب، طبقة عاكسة، طبقتا سيليكون مطعم بالشوائب، غشاء شفاف، وقطب موجب.»
  2. «سقوط الضوء» — light = 1. Text: «يزيح الضوء إلكترونات فينشأ فرق في الجهد ويمر تيار في الجلفانومتر.»
  3. «انقطاع الضوء» — light = 0. Text: «عند انقطاع الضوء يتوقف التيار؛ فالتيار يستمر باستمرار سقوط الضوء فقط.»
  4. «بطارية السيلينيوم» — cell = سيلينيوم. Text: «لوح حديد عليه طبقة سيلينيوم مغطاة بطبقة رقيقة من الذهب تسمح بنفاذ الضوء.»

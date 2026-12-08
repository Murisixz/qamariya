# Unit 2: 3D scene proposals (QScene), «الطاقة الحرارية المصاحبة لتغيرات المادة»

There are five interactive scenes for the thermochemistry unit. A `scene3d` placeholder block (`origin: "added"`)
already sits in each lesson at the place given below.
- Labels, readouts and tour texts are in Arabic, and UI accents use the unit colour `#B5383A`.
- Units follow the book: «جول», «كيلوجول», «كيلوجول/مول», «جم» and «°م».
- Every number below comes from the book: table ٢-١ (PDF 28), the equations on PDF 31–36, table ٢-٢ (PDF 38) and the Hess example on PDF 40–41.

## Shared colour code

Every scene uses the same colours, so a student recognises the same thing everywhere:

| Thing | Look |
|---|---|
| Heat leaving the system (exothermic) | Orange-red `#E8562A` emissive `particles` that stream outward, plus a red `arrow` pointing down on an H axis |
| Heat entering the system (endothermic) | Blue `#2D6CDF` particles that stream inward, plus a blue `arrow` pointing up |
| System boundary «حدود النظام» | Translucent dashed sphere or box (`opacity` 0.15) |
| Surroundings «الوسط المحيط» | Pale background volume with a small thermometer |
| H atom / O atom / C atom / N atom / I atom | White `#FFFFFF` r 0.25 / red `#E03C31` r 0.35 / dark grey `#333333` r 0.4 / blue `#3050F8` r 0.37 / violet `#940094` r 0.5 |
| Enthalpy level «مستوى المحتوى الحراري» | Thin wide slab (`box` 4 × 0.08 × 1.5) labelled with the species and its H value |

All motion is driven by `t` in seconds.

---

## 1. `scenes/u2-specific-heat.json`: «الحرارة النوعية: لماذا يسخن الرصاص أسرع من الماء؟»

- **Lesson / page:** u2l2, PDF 28 (table ٢-١, the note on water and iron, and the questions «قارن بين الحرارة النوعية للماء…» and «عند تسخين جرام واحد من الرصاص…»). The worked copper example is on PDF 29.

**What it shows**
- Five equal blocks stand side by side on five identical hot plates (`box` 1 × 0.2 × 1, glowing orange while heating):
  - water in a glass beaker (`cylinder`, translucent blue);
  - aluminium (light grey);
  - iron (dark grey);
  - copper (copper `#B87333`);
  - lead (blue-grey).
- Above each block stands a thermometer (`cylinder` r 0.06, height 3). Its red column height is proportional to T, from 0 to 100 °C.
- A `text` label shows «ت = … °م».
- Small orange `particles` flow from the plate into each block at the same rate for all five. The equal flow shows that every block gets the same q.
- The block's atoms (a `repeat` grid of small spheres inside a cut-away face) vibrate. Their amplitude is proportional to (T − 0 °C).

**Rule**
- Each material heats as ΔT = q / (m × c), and T = T₀ + ΔT.
- c values in J/(g·°C), from table ٢-١:
  - water 4.18, ice 2.06, ethanol 2.44, aluminium 0.897, iron 0.449, mercury 0.140, lead 0.129;
  - copper 0.387, from the book's example.
- Heat capacity is C = m × c, in J/°C.
- Heating stops at 100 °C for water (boiling is not modelled here).

**Controls**

| Control | Range | Default |
|---|---|---|
| Slider «كمية الحرارة q» | 0–2000 J, step 10 | animated from 0 to the set value while «تسخين» is pressed |
| Slider «الكتلة m» | 10–200 g | 50 g, same for all blocks |
| Slider «درجة الحرارة الابتدائية T₀» | 0–40 °C | 25 °C |
| Dropdown for the 5th block | lead / mercury / ethanol / ice | — |
| Toggle «وضع حساب الحرارة النوعية» | on / off | off |

With the calculation toggle on, the student enters a measured ΔT and the scene computes c = q / (m × ΔT) for the chosen block.

**Readouts** (for each block)
- c
- C = m × c
- ΔT
- final T

**Guided tour**
1. «أعطِ الكتل الخمس المتساوية (٥٠ جم) الكمية نفسها من الحرارة (٥٠٠ جول). أيها يسخن أكثر؟» The lead rises about 77.5 °C and the water about 2.4 °C.
2. «الماء أكبر المواد حرارةً نوعية (٤٫١٨)، لذلك يحتاج إلى أكبر كمية من الحرارة لكل درجة؛ وهذا سبب استخدامه في التبريد وفي المسعر.»
3. Book example, copper (PDF 29): m = ٩٥٫٤٩ جم, q = ٨٤٩ جول, from ٢٥ to ٤٨ °C.
   - In calculation mode, with ΔT = ٢٣ °C, the scene gives c = ٨٤٩ ÷ (٩٥٫٤٩ × ٢٣) ≈ ٠٫٣٨٧ جول / جم × °م, the book's answer.
   - «لاحظ أن الحرارة النوعية للنحاس (٠٫٣٨٧) قريبة من الحديد (٠٫٤٤٩) وأقل بكثير من الماء (٤٫١٨)».
4. «ضاعف الكتلة إلى ١٠٠ جم: يقل ارتفاع درجة الحرارة إلى النصف، لأن السعة الحرارية m × c تضاعفت.»

---

## 2. `scenes/u2-energy-diagram.json`: «مخطط المحتوى الحراري: تفاعل طارد وتفاعل ماص»

- **Lesson / page:** u2l3, PDF 31 (fig. ٢-٥ and the H₂/O₂ equations). The HI equation is on PDF 32 and review Q5 on PDF 42.

**What it shows**
- A vertical axis «المحتوى الحراري H (كيلوجول)» on the left.
- Two enthalpy levels (slabs) at the heights of the reactants and the products, labelled «المتفاعلات» and «النواتج».
- On each slab, ball-and-stick molecules of the species stand in their real counts:
  - 2 H₂ as white pairs;
  - O₂ as a red pair;
  - 2 H₂O as bent molecules.
- A thick `arrow` runs from the reactant level to the product level, labelled «ΔH = … كيلوجول». It is red and points down for exothermic, and blue and points up for endothermic.
- **Animation:** the reactant molecules break apart (bonds as `rod`s fade) and recombine as products while sliding to the other level.
  - In an exothermic reaction, orange heat particles burst outward through the system boundary into the surroundings, and the thermometer in the surroundings rises.
  - In an endothermic reaction, blue particles flow in from the surroundings, and the thermometer falls.

**Rules**
- ΔH = ΣH(products) − ΣH(reactants). Levels are drawn to scale: 1 scene unit = 100 kJ, with the reactant level at H = 0.
- Reversing the reaction swaps the levels and flips the sign of ΔH.
- Multiplying the equation by n multiplies ΔH by n.

Reactions offered:

| Reaction | ΔH (kJ) | Book page |
|---|---|---|
| H₂(g) + ½O₂(g) → H₂O(g) | −241.8 | PDF 31 |
| 2H₂(g) + O₂(g) → 2H₂O(g) | −483.6 | PDF 31 |
| ½H₂(g) + ½I₂ → HI(g) | +25.9 | PDF 32, as printed |
| NO(g) + ½O₂(g) → NO₂(g) | −56.5 | review Q5 |
| H⁺(aq) + OH⁻(aq) → H₂O(l) | −57.7 | PDF 35 |

**Controls**
- Dropdown «التفاعل».
- Toggle «اعكس التفاعل».
- Slider «معامل الضرب n»: 0.5–3, step 0.5.
- Button «شغّل التفاعل».

**Readouts**
- ΔH with its sign.
- «نوع التفاعل: طارد / ماص».
- ΣH of reactants and of products.
- The thermochemical equation written in full (LTR).

**Guided tour**
1. «احرق مولاً من الهيدروجين مع نصف مول من الأكسجين: مستوى النواتج أدنى من مستوى المتفاعلات، فتنطلق ٢٤١٫٨ كيلوجول إلى الوسط المحيط (ΔH سالبة).»
2. «اضغط "اعكس التفاعل": تفكُّك الماء يحتاج الكمية نفسها من الحرارة ولكن بإشارة موجبة (+٢٤١٫٨)، كما في الشكل (٢-٥).»
3. Book example (PDF 31): set n = 2 for 2H₂ + O₂ → 2H₂O(g). The arrow doubles to −٤٨٣٫٦ كيلوجول.
4. «اختر تفاعل يوديد الهيدروجين: النواتج أعلى من المتفاعلات، فالتفاعل ماص (+٢٥٫٩).»
5. «اختر احتراق NO (سؤال ٥ في تقويم الوحدة) وارسم مخططه بنفسك ثم قارنه بالمشهد.»

---

## 3. `scenes/u2-heating-curve.json`: «منحنى تسخين الماء: من الثلج إلى البخار»

- **Lesson / page:** u2l4, PDF 34 (fig. ٢-٦ and the equation H₂O(l) → H₂O(g), ΔH = +44 KJ/mole).

**What it shows**
- On the left, a closed glass cylinder holds 1 mol (18 g) of water molecules (`particles`, about 60 bent H₂O). It sits on a heater whose glow is proportional to power.
- The molecules change with the phase:
  - **Ice:** a hexagonal `repeat` lattice with small vibrations.
  - **Melting:** the lattice loosens from the top and molecules slide.
  - **Liquid:** molecules move closely packed with random walks.
  - **Boiling:** bubbles form and molecules escape to the upper part.
  - **Gas:** molecules fly fast and far apart.
- On the right, a live `plot` panel shows «درجة الحرارة (°م)» against «الحرارة الممتصة (كيلوجول)». It draws the curve of fig. ٢-٦ while it runs, with the five stages labelled أ–هـ.
- A moving dot marks the current state.

**Rules** (for mass m in g, with the heat added accumulating at the heater power)

| Stage | Range | Heat needed |
|---|---|---|
| Ice warming | −20 → 0 °C | q = m × 2.06 × ΔT |
| Melting at 0 °C | — | q = (m/18) × 6.01 kJ |
| Liquid warming | 0 → 100 °C | q = m × 4.18 × ΔT |
| Boiling at 100 °C | — | q = (m/18) × 44 kJ |
| Steam warming | 100 → 120 °C | q = m × 1.87 × ΔT |

- Ice, water and steam specific heats come from table ٢-١. The melting heat 6.01 kJ/mol is not in the book.
- The boiling value is the book's ΔH = +44 kJ/mol. Show the footnote: «القيمة +٤٤ من الكتاب؛ وعند ١٠٠°م تساوي نحو ٤٠٫٧ كيلوجول/مول».
- The temperature stays constant on the two plateaus.
- In cooling mode the same path runs backwards, and the heat released is shown as orange particles leaving: condensation gives ΔH = −44 kJ/mol.

**Controls**

| Control | Range | Default |
|---|---|---|
| Slider «قدرة المسخن» | 50–500 W | 200 W |
| Slider «كتلة الماء» | 9–90 g | 18 g = 1 mol |
| Toggle «تسخين / تبريد» | — | — |
| Button «إيقاف مؤقت» | — | — |
| Slider «سرعة المحاكاة» | ×1–×50 | — |

**Readouts**
- T
- «الحالة: صلب / انصهار / سائل / غليان / غاز»
- Total heat absorbed (kJ)
- Heat absorbed in the current stage

**Guided tour**
1. «سخّن الثلج: ترتفع درجة حرارته وتزداد اهتزازات الجزيئات في الشبكة.»
2. «عند ٠°م تثبت درجة الحرارة رغم استمرار التسخين: الحرارة الممتصة تُستهلك في كسر الروابط بين الجزيئات (الانصهار).»
3. «في الحالة السائلة ترتفع درجة الحرارة حتى ١٠٠°م؛ لاحظ أن الماء يحتاج ٤٫١٨ جول لكل جرام لكل درجة.»
4. Book equation (PDF 34): «عند ١٠٠°م يثبت المنحنى مرة أخرى: تبخير مول واحد (١٨ جم) من الماء يمتص +٤٤ كيلوجول.» The readout of the stage shows 44 kJ when the plateau ends.
5. «بدّل إلى التبريد: التكثيف يطلق الكمية نفسها (−٤٤ كيلوجول/مول)، ولذلك تكون حروق البخار أشد من حروق الماء المغلي.»

---

## 4. `scenes/u2-bomb-calorimeter.json`: «مسعر القنبلة: قياس حرارة الاحتراق»

- **Lesson / page:** u2l4, PDF 36–37 (fig. ٢-٧, the combustion equations on PDF 36, and the calorimeter text on PDF 36–37).

**What it shows**
- A cut-away calorimeter, opened by a toggle «مقطع»:
  - an outer insulated jacket (`cylinder`, white, opacity 0.3);
  - a water bath (translucent blue);
  - the thick steel bomb in the centre «وعاء التفاعل (القنبلة)», a dark grey `cylinder` with a screw lid;
  - a sample cup inside the bomb with the fuel;
  - the ignition wire «سلك الإشعال», a thin `tube` connected to two terminals on top;
  - a stirrer «المحرك», a `rod` with a propeller that rotates continuously;
  - a thermometer reaching into the water.
- When the student presses «إشعال», the wire glows and a short flame (orange `particles`) fills the bomb.
- Orange heat particles then spread from the bomb wall into the water, and the water colour shifts slightly towards warmer tones.
- The thermometer rises to the final temperature with an exponential approach (time constant 3 s).

**Rules**
- Moles burned: n = m_sample / M.
- Heat released: q = n × |ΔH_c|.
- Temperature change: ΔT = q / (m_water × 4.18 + C_cal), where C_cal is the calorimeter constant «ثابت المسعر», in J/°C.

Fuels (values from PDF 36):

| Fuel | ΔH_c (kJ/mol) | M (g/mol) |
|---|---|---|
| H₂ | −285.9 | 2.016 |
| C (graphite) | −393.5 | 12.01 |
| Propane C₃H₈ | −2219.2 | 44.10 |
| Methanol CH₃OH | −726.6 | 32.04 |

- In reverse mode, «احسب حرارة الاحتراق من القياس», the student reads ΔT and the scene computes ΔH_c = −(m_water × 4.18 + C_cal) × ΔT / n.

**Controls**

| Control | Range | Default |
|---|---|---|
| Dropdown «الوقود» | the 4 fuels above | — |
| Slider «كتلة العينة» | 0.10–2.00 g | — |
| Slider «كتلة الماء» | 1000–3000 g | 2000 g |
| Slider «ثابت المسعر C_cal» | 0–2000 J/°C | 0 |
| Button «إشعال» | — | — |
| Toggle «مقطع» | — | — |
| Toggle «وضع حساب ΔH_c» | — | — |

**Readouts**
- n (mol)
- q (kJ)
- ΔT
- Final T (initial 25 °C)
- «الحرارة لكل جرام وقود (كيلوجول/جم)»

**Guided tour**
1. «تعرّف على أجزاء المسعر: القنبلة، سلك الإشعال، الماء الموزون، المحرك، الترمومتر.» Each part highlights in turn.
2. Book equation (PDF 36): burn 1.00 g of carbon, C + O₂ → CO₂ with ΔH_c = −٣٩٣٫٥, in 2000 g of water with C_cal = 0.
   - n = 0.0833 mol.
   - q = 32.8 kJ.
   - ΔT ≈ 3.9 °C.
3. «بدّل الوقود إلى البروبان (−٢٢١٩٫٢) ثم الميثانول (−٧٢٦٫٦) والهيدروجين (−٢٨٥٫٩) بالكتلة نفسها: أي وقود يعطي أكبر حرارة لكل جرام؟» The hydrogen readout is about 141.8 kJ/g, propane about 50.3 and methanol about 22.7. «لهذا يهتم خبراء الوقود بحرارة الاحتراق».
4. «ارفع ثابت المسعر إلى ١٠٠٠ جول/°م: يقل ΔT لأن جزءاً من الحرارة يسخّن المسعر نفسه؛ لذلك يجب معرفة ثابت المسعر.»

---

## 5. `scenes/u2-hess-law.json`: «قانون هس: طريق مباشر أم عدة خطوات؟»

- **Lesson / page:** u2l6, PDF 40–41 (ethanol equations (١)–(٥)). Review Q11 (methane) is on PDF 43.

**What it shows**
- An enthalpy "staircase" in 3D, with a vertical H axis in kJ at 1 scene unit = 200 kJ. There are four levels (slabs), each carrying ball-and-stick molecules:

| Level | Species | H (kJ) |
|---|---|---|
| L0 | CH₃CH₂OH + 3O₂ | 0 |
| L1 | CH₃CHO + H₂O + 2½O₂ | −175 |
| L2 | CH₃COOH + H₂O + 2O₂ | −495 |
| L3 | 2CO₂ + 3H₂O | −1367 |

- Each step has a red downward `arrow` labelled with its ΔH (−175, −320, −872).
- One long arrow on the right side goes straight from L0 to L3, labelled «مباشرة: −١٣٦٧ (مسعر القنبلة)».
- A ball rolls down either path, depending on the toggle, and a counter adds up the ΔH values as it passes each arrow.
- Cancelled species (CH₃CHO, CH₃COOH) flash and fade when the student presses «اجمع المعادلات». This mirrors the strokes in the book on PDF 41.
- A `text` panel lists equations (٢), (٣), (٤) and their sum (٥).

**Rules**
- Each level is the running sum of the step ΔH values.
- The direct ΔH equals the sum of the steps, because ΔH depends only on the initial and final states. The scene shows the difference «الفرق = صفر».
- Reversing a step flips its sign. Multiplying a step by n multiplies its ΔH.

Example sets:

| Set | Steps | Total |
|---|---|---|
| Ethanol (PDF 40–41) | −175, −320, −872 | −1367 |
| Methane (review Q11) | CH₄ → C(s) + 2H₂: +74.3; C + O₂ → CO₂: −393.5; 2H₂ + O₂ → 2H₂O(l): −571.6 | −890.8 |
| Carbon monoxide (lesson question g04) | C + O₂ → CO₂: −393.5; reversed CO + ½O₂ → CO₂: +283.0 | C + ½O₂ → CO: −110.5 |

In the methane set the first step goes **up**, which shows an endothermic step inside an exothermic overall path.

**Controls**
- Dropdown «المثال».
- Toggle «الطريق: مباشر / عدة خطوات».
- Button «الخطوة التالية».
- Button «اجمع المعادلات».
- Toggle «اعكس الخطوة» (for the CO example).

**Readouts**
- ΔH of each step.
- Running sum.
- Direct ΔH.
- «الفرق بين الطريقين».

**Guided tour**
1. «احرق الإيثانول في خطوة واحدة في مسعر القنبلة: ΔH = −١٣٦٧ كيلوجول/مول (المعادلة ١).»
2. «الآن اسلك طريق الخطوات: أكسدة الإيثانول إلى أسيتالدهيد (−١٧٥).»
3. «ثم الأسيتالدهيد إلى حمض الأسيتيك (−٣٢٠): المجموع حتى الآن −٤٩٥.»
4. Book example (PDF 41): «ثم أكسدة حمض الأسيتيك إلى CO₂ والماء (−٨٧٢): المجموع −١٣٦٧ = الطريق المباشر. اضغط "اجمع المعادلات" لترى كيف يُحذف CH₃CHO وCH₃COOH وتنتج المعادلة (٥).»
5. «اختر مثال الميثان (سؤال ١١): الخطوة الأولى ماصة (+٧٤٫٣) ومع ذلك يبقى المجموع −٨٩٠٫٨ مساوياً لحرارة الاحتراق المباشر.»

# Unit 3 — 3D scene proposals (QScene) — «الطاقة الكهربائية وتفاعلات الأكسدة والاختزال»

Five interactive scenes for the electrochemistry unit. A `scene3d` placeholder block
(`origin: "added"`) is already in the lesson at the place given below. Labels, readouts and
tour texts are in Arabic; UI accents use the unit colour `#1F7A7A`. Units follow the book:
potentials in «فولت», charge in «كولوم», «فارادي», masses in «جم», standard reduction
potentials E° from the book's table (٣-٢) (PDF page 54).

Colour code used in every scene so the student recognises the same thing everywhere:

| thing | look |
|---|---|
| electron e⁻ in a wire | small yellow emissive sphere `#FFD23F` |
| cation (Zn²⁺, Cu²⁺, Ag⁺, Na⁺, K⁺, Fe²⁺, H⁺) | sphere with its symbol as `label`; Zn²⁺ grey-blue `#8FA3B8`, Cu²⁺ blue `#2F6FD6`, Ag⁺ light grey `#D9D9D9`, Na⁺ violet `#9B6AD6`, K⁺ purple `#7A4FB5`, Fe²⁺ orange-brown `#C2702E`, H⁺ white `#FFFFFF` |
| anion (SO₄²⁻, Cl⁻, NO₃⁻, OH⁻) | slightly larger sphere; SO₄²⁻ yellow-green `#B5C832`, Cl⁻ green `#3BB273`, NO₃⁻ pink `#E37BA8`, OH⁻ cyan `#38C6D9` |
| anode «المصعد (الأنود)» | label in red `#C0392B` |
| cathode «المهبط (الكاثود)» | label in blue `#2D6CDF` |
| solutions | translucent boxes/cylinders (`opacity` 0.35); CuSO₄ blue, ZnSO₄ colourless, AgNO₃ colourless, NaCl colourless |
| gas bubbles | white `particles` rising (`shape: sphere`) |

All motion loops are driven by `t` (seconds). Reaction rates are deliberately slowed so one
electron in the wire corresponds to one visible event at an electrode.

---

## 1. `scenes/u3-galvanic-cell.json` — الخلية الجلفانية (خلية دانيال)

* **Lesson / page:** u3l3, PDF page 53 (figs. ٣-٢, ٣-٣, ٣-٤; text pages 50–53; table ٣-٢ page 54).
* **What it shows:** two glass beakers (`cylinder`, radius 1.2, height 2.4, opacity 0.25) 4 units
  apart. Left beaker: a metal plate (`box` 0.3 × 2.6 × 1.0) of the **anode metal** in a
  solution of its ions; right beaker: plate of the **cathode metal** in a solution of its ions.
  A salt bridge (`tube`, U shape, radius 0.25, glass with white «صوف زجاجي» plugs at both ends)
  joins the solutions. A wire (`tube`, radius 0.05) runs from the tops of the plates over the
  beakers through a voltmeter (`box` with a `text` readout «E° = … فولت») and a lamp
  (`sphere` radius 0.25, `emissive` with intensity ∝ E).
  * Electrons: 20 yellow `particles` moving along the wire from anode to cathode with speed
    proportional to E (stopped when E ≤ 0 or the switch is open).
  * At the anode, metal atoms (grey spheres on the plate surface) detach as cations every
    1.2 s and drift into the solution; the anode plate's width shrinks slowly
    (`scale x = 1 − 0.15*frac(t/20)`).
  * At the cathode, cations from the solution move to the plate, pick up 2 electrons and
    stick as atoms; the cathode plate thickens with a dark deposit layer.
  * In the salt bridge, K⁺ (purple) drift toward the cathode beaker and SO₄²⁻ (yellow-green)
    toward the anode beaker (as in fig. ٣-٣).
  * Two `text` panels above the beakers show the half-reactions, e.g. «أكسدة: $Zn \rightarrow Zn^{2+} + 2e^{-}$»
    and «اختزال: $Cu^{2+} + 2e^{-} \rightarrow Cu$», and one panel below shows the cell notation
    «$Zn / Zn^{2+} // Cu^{2+} / Cu$».
* **Model / rules (from the book):**
  * Each half-cell metal M has E°(M) from table ٣-٢: Li −3.04, K −2.93, Mg −2.37, Al −1.66,
    Zn −0.76, Fe (Fe²⁺) −0.45, Ni −0.25, Sn −0.14, Pb −0.13, H₂ 0.000 (standard hydrogen
    electrode: gas tube bubbling H₂ over a black electrode in «1 M H⁺»), Cu +0.34, Ag +0.80.
  * The metal with the **lower** reduction potential is oxidised and becomes the anode (−);
    the other is the cathode (+). If the student puts the metals in the "wrong" sides the
    scene swaps the labels and reverses the electron flow.
  * Cell EMF: «جهد الخلية = جهد اختزال المهبط − جهد اختزال المصعد»,
    `E = E°(cathode) − E°(anode)` (always ≥ 0 after the swap).
  * Bridge toggle off → after 2 s the ion build-up stops the current: electrons stop, lamp off,
    readout «لا يمر تيار: تراكم الشحنات بدون قنطرة ملحية».
* **Sliders / toggles:** `left` choice of metal (Mg, Zn, Fe, Ni, Cu, Ag, H₂ القياسي), default Zn;
  `right` choice of metal (same list), default Cu; toggle `bridge` «القنطرة الملحية» (on);
  toggle `switch` «إغلاق الدائرة» (on); toggle `labels` الأسماء; slider `speed` سرعة العرض
  0.25–2 (default 1).
* **Readouts:** «المصعد (الأنود)» metal name; «المهبط (الكاثود)» metal name;
  «جهد اختزال المصعد» E°a (فولت); «جهد اختزال المهبط» E°c (فولت);
  «القوة الدافعة الكهربية للخلية» = E°c − E°a (فولت, 2 decimals); «اتجاه الإلكترونات» text.
* **Guided tour:**
  1. «مكونات الخلية» — Zn | Cu, camera wide. Text: «نصف خلية الخارصين: لوح خارصين في محلول
     كبريتات الخارصين، ونصف خلية النحاس: لوح نحاس في محلول كبريتات النحاس، تصل بينهما قنطرة
     ملحية وسلك عبر فولتميتر.»
  2. «الأكسدة عند المصعد» — zoom on Zn plate. Text: «يتأكسد الخارصين $Zn \rightarrow Zn^{2+} + 2e^{-}$
     فتنتقل الإلكترونات عبر السلك من قطب الخارصين إلى قطب النحاس.»
  3. «الاختزال عند المهبط» — zoom on Cu plate. Text: «تكتسب أيونات النحاس الإلكترونات وتترسب:
     $Cu^{2+} + 2e^{-} \rightarrow Cu$.»
  4. «لماذا القنطرة الملحية؟» — bridge toggled off then on. Text: «تتحرك الأيونات عبر القنطرة
     لتعادل الشحنات الزائدة فيستمر مرور التيار.»
  5. «مثال الكتاب: ١٫١ فولت» — Zn | Cu, readout highlighted. Text: «القوة الدافعة الكهربية =
     جهد اختزال النحاس − جهد اختزال الخارصين = ٠٫٣٤ − (−٠٫٧٦) = ١٫١ فولت.» Then
     a sixth optional step sets left = Fe, right = Ag: «مثال مزايا السلسلة: حديد وفضة،
     ΔE° = ٠٫٨٠ − (−٠٫٠٤) = +٠٫٨٤ فولت (بقيمة الكتاب لـ $Fe^{3+}$)» — for this step only the scene
     uses the book's example value −0.04 for Fe/Fe³⁺ and shows the Fe³⁺ half-reaction.

---

## 2. `scenes/u3-lead-accumulator.json` — المركم الرصاصي: التفريغ والشحن

* **Lesson / page:** u3l5, PDF page 58 (fig. ٣-٩).
* **What it shows:** a cut-away battery box (`box` 6 × 3 × 3, dark ebonite «الأبونيت»,
  front face transparent) with 3 grey sponge-lead plates «رصاص إسفنجي Pb (الأنود)» and
  3 brown `#6B3A1E` PbO₂ plates «ثاني أكسيد الرصاص (الكاثود)» alternating, separated by thin
  white insulating sheets «صفائح عازلة», all in a translucent sulfuric-acid solution whose
  colour mixes from clear (dense acid) to light blue (dilute) with `{ "mix": ["#E8F4FF", "#9CC7E6"], "t": "1-acid" }`.
  Two terminals on top; an external circuit with a lamp (discharge) or a charger box with
  a larger voltage (charge). White PbSO₄ crystals (`particles`, white, `shape: sphere`)
  grow on **both** plate types as the state of charge drops, and shrink when charging.
  H⁺ (white) and SO₄²⁻ (yellow-green) ions drift between the plates; electrons move in the
  external wire (direction reversed when charging).
* **Model / rules (from the book):**
  * state of charge `q` from 1 (full) to 0 (flat). Discharge: `q` decreases at rate
    `I/C`; charge: increases.
  * Anode: $Pb + SO_{4}^{2-} \rightarrow PbSO_{4} + 2e^{-}$; cathode:
    $PbO_{2} + 4H^{+} + SO_{4}^{2-} + 2e^{-} \rightarrow PbSO_{4} + 2H_{2}O$; overall
    $Pb + PbO_{2} + 2H_{2}SO_{4} \rightarrow 2PbSO_{4} + 2H_{2}O$.
  * relative acid concentration `acid = 0.3 + 0.7*q`; PbSO₄ amount on each plate ∝ `1 − q`;
    lamp brightness ∝ `acid` (the book: weaker acid → less current).
  * Charging works only if charger voltage `Vc` > cell voltage (2.0 V per cell shown);
    otherwise readout «جهد الشاحن أقل من جهد الخلية: لا تنعكس التفاعلات».
* **Sliders / toggles:** `mode` «تفريغ (تشغيل السيارة)» / «شحن»; `I` شدة التيار 1–10 (relative);
  `Vc` جهد الشاحن 0–3 فولت (step 0.1, default 2.4); toggle `labels`; button-like toggle
  `reset` «بطارية مشحونة».
* **Readouts:** «حالة الشحن» = 100·q %; «تركيز حمض الكبريتيك (نسبي)» = acid; «كمية
  $PbSO_{4}$ على الصفائح» (relative); the active half-reactions as text (forward arrows for
  discharge, reversed for charge, with «تفريغ / شحن» over/under the double arrow).
* **Guided tour:**
  1. «تركيب المركم» — Text: «وعاء من الأبونيت فيه مجموعتان من الألواح الرصاصية المثقبة: رصاص
     إسفنجي (الأنود) وعجينة ثاني أكسيد الرصاص (الكاثود)، تفصلهما صفائح عازلة في حمض
     الكبريتيك المخفف.»
  2. «التفريغ» — mode discharge. Text: «عند تشغيل السيارة يتأكسد الرصاص عند الأنود ويختزل
     ثاني أكسيد الرصاص عند الكاثود، وتتكون كبريتات الرصاص عند القطبين.»
  3. «لماذا يضعف التيار؟» — run until q ≈ 0.2. Text: «يستهلك حمض الكبريتيك وتزداد نسبة الماء
     فتقل كمية التيار.»
  4. «إعادة الشحن» — mode charge, Vc = 2.4. Text: «نوصل البطارية بمصدر جهده أكبر من جهد
     الخلية فتنعكس التفاعلات: $2PbSO_{4} + 2H_{2}O \rightarrow Pb + PbO_{2} + 2H_{2}SO_{4}$.»
  5. «تجربة» — Vc = 1.5. Text: «إذا كان جهد الشاحن أقل من جهد الخلية لا تُشحن البطارية»
     (answers تقويم الوحدة س٥ and added question u3l5-g04).

---

## 3. `scenes/u3-electrolysis.json` — خلية التحليل الكهربي

* **Lesson / page:** u3l6, PDF page 61 (fig. ٣-١١); also used for u3l7 pages 61–64.
* **What it shows:** one beaker (`cylinder` radius 1.8, height 2.6) with two graphite rods
  (`cylinder` radius 0.2, black) connected through a lamp to a battery (`box` with «+» and
  «−» `text`). The rod joined to «−» is labelled «المهبط (الكاثود) −», the other «المصعد
  (الأنود) +». About 30 cations and 30 anions (and in aqueous modes ~20 small water
  molecules drawn as bent V-shaped `rod` pairs) move randomly; when the switch closes they
  drift: cations to the cathode, anions to the anode (`position` expressions with a drift term
  ∝ t). At the electrodes the product appears:
  * mode «محلول كلوريد النحاس (II)»: a copper-coloured `#B87333` deposit grows on the cathode;
    pale-green Cl₂ bubbles rise from the anode.
  * mode «مصهور كلوريد الصوديوم»: beaker becomes a crucible glowing orange (molten, no water);
    silvery Na droplets rise and float on the surface at the cathode «يطفو على السطح»; Cl₂
    bubbles at the anode.
  * mode «محلول كلوريد الصوديوم المشبع»: H₂ bubbles (white) at the cathode, Cl₂ at the
    anode; OH⁻ ions (cyan) accumulate near the cathode and a readout says NaOH forms.
* **Model / rules (from the book):**
  * at the cathode the species with the **higher** reduction potential is reduced first;
    at the anode the species with the **lower** reduction potential is oxidised first
    (book page 62), using E°: Na⁺ −2.71, H₂O (reduction) −0.83, Cu²⁺ +0.34, Cl₂/Cl⁻ +1.36,
    O₂/H₂O +1.23.
  * the scene picks the products with these rules, **except** for Cl⁻ vs H₂O at carbon
    anodes, where it shows the book's explanation: toggle `polarization` «استقطاب الأكسجين على
    قطب الكربون» (default on) raises the effective water value above 1.36 so Cl⁻ is
    oxidised; turning it off shows O₂ instead, with a note «هذا ما نتوقعه نظرياً».
  * moles of electrons per product: Cu²⁺ 2, Na⁺ 1, Cl₂ 2, H₂ 2.
* **Sliders / toggles:** `mode` (three choices above); `switch` «إغلاق الدائرة»;
  `polarization` (only in the NaCl solution mode); `V` جهد البطارية 0–6 فولت (current flows
  only above a threshold of 1.5 V; lamp brightness ∝ V − 1.5).
* **Readouts:** «عند المهبط (اختزال)» equation text; «عند المصعد (أكسدة)» equation text;
  «التفاعل الكلي»; counters «عدد الإلكترونات المارة» and «ذرات النحاس المترسبة» (ratio 2 : 1).
* **Guided tour:**
  1. «المحلول يوصل التيار» — CuCl₂ mode, switch on. Text: «يتفكك $CuCl_{2}$ في الماء إلى
     أيونات $Cu^{2+}$ و$Cl^{-}$، فيضيء المصباح لأن الأيونات تتحرك نحو الأقطاب.»
  2. «إلى أين تتجه الأيونات؟» — highlight ions. Text: «تتجه الكاتيونات نحو المهبط المتصل
     بالقطب السالب، والأنيونات نحو المصعد المتصل بالقطب الموجب.»
  3. «تفاعلات الأقطاب» — Text: «عند المهبط: $Cu^{2+} + 2e^{-} \rightarrow Cu$، وعند المصعد:
     $2Cl^{-} \rightarrow Cl_{2} + 2e^{-}$.»
  4. «مثال الكتاب: مصهور كلوريد الصوديوم» — molten mode. Text: «يتكون الصوديوم عند الكاثود
     ويطفو على السطح، ويتصاعد الكلور عند الأنود: $2NaCl \rightarrow 2Na + Cl_{2}$.»
  5. «تحضير هيدروكسيد الصوديوم» — NaCl solution mode, polarization on. Text: «جهد اختزال الماء
     (−٠٫٨٣) أكبر من جهد اختزال الصوديوم (−٢٫٧١) فيتصاعد الهيدروجين، ويتأكسد الكلوريد بسبب
     استقطاب الأكسجين على قطب الكربون: $2H_{2}O + 2Cl^{-} \rightarrow Cl_{2} + H_{2} + 2OH^{-}$.»

---

## 4. `scenes/u3-faraday-electroplating.json` — الطلاء الكهربي وقانونا فارادي

* **Lesson / page:** u3l7, PDF pages 64–67 (fig. ٣-١٢; examples ١ and ٢ on pages 66–67).
* **What it shows:** two electrolytic cells **in series** side by side (the second can be hidden).
  * Cell A (fig. ٣-١٢): a fork (`group` of a `box` handle and 4 thin `cylinder` prongs,
    copper colour) as the cathode joined to the battery's «−», a silver plate (`box`,
    `#D9D9D9`) as the anode joined to «+», in an AgNO₃ solution. Ag⁺ ions leave the plate,
    cross the solution and deposit on the fork, whose colour mixes from copper to silver with
    `{ "mix": ["#B87333", "#E6E6E6"], "t": "min(1, mAg/0.5)" }`; the plate thins.
  * Cell B: copper electrodes in a CuSO₄ (blue) solution; copper grows on its cathode.
  * One ammeter + clock panel (`text`) and a `plot` panel «الكتلة المترسبة – كمية الكهرباء»
    with two straight lines through the origin (Ag and Cu), and a marker at the current Q.
* **Model / rules (from the book):**
  * `Q = I·time` (كولوم); `F = Q / 96500` (فارادي); 1 فارادي = 1 mol e⁻ =
    $1.60219 \times 10^{-19} \times 6.02205 \times 10^{23}$ ≈ 96500 C.
  * mass deposited = `F × (atomic mass / valency)` (equivalent mass): Ag 108/1 = 108,
    Cu 63.5/2 = 31.75 (63.54/2 = 31.77 for example ١). First law: m ∝ Q. Second law (cells in
    series): `m_Ag / m_Cu = 108 / 31.75`.
* **Sliders / toggles:** `I` شدة التيار 0.5–10 أمبير (step 0.5, default 5); `time` الزمن
  0–8000 ث (driven by play/pause, or dragged); `metalB` فلز الخلية الثانية (Cu²⁺, Ni²⁺ 58.7/2,
  Al³⁺ 27/3) default Cu; toggle `series` «خليتان على التوالي»; toggle `labels`.
* **Readouts:** «كمية الكهرباء» Q (كولوم); «عدد الفارادات» Q/96500; «كتلة الفضة المترسبة»
  (جم, 3 decimals); «كتلة الفلز في الخلية الثانية» (جم); «الكتلة المكافئة» of each metal.
* **Guided tour:**
  1. «طلاء شوكة بالفضة» — Text: «الشوكة كاثود متصل بالقطب السالب، وعمود الفضة أنود متصل
     بالقطب الموجب، في محلول نترات الفضة: عند الكاثود $Ag^{+} + e^{-} \rightarrow Ag$، وعند
     الأنود $Ag \rightarrow Ag^{+} + e^{-}$.»
  2. «قانون فارادي الأول» — move `time`. Text: «تتناسب كتلة المادة المترسبة طردياً مع كمية
     الكهرباء المارة: ضاعف الزمن فتتضاعف الكتلة.»
  3. «الفارادي» — set Q = 96500. Text: «١ فارادي = ٩٦٥٠٠ كولوم = مول من الإلكترونات، يرسب
     ١٠٨ جم من الفضة (مول واحد).»
  4. «مثال (١) من الكتاب» — hide cell A, cell B with CuSO₄, Q = 24125 C (I = 5 A, time =
     4825 s), atomic mass 63.54. Text: «كمية الكهرباء = ٢٤١٢٥ ÷ ٩٦٥٠٠ = ٠٫٢٥ فارادي، كتلة النحاس =
     ٠٫٢٥ × ٦٣٫٥٤ ÷ ٢ ≈ ٧٫٩ جم.»
  5. «مثال (٢) من الكتاب: خليتان على التوالي» — series on, run until m_Cu = 2.27 g (Q ≈ 6899 C).
     Text: «الكتلة المكافئة للفضة ١٠٨ وللنحاس ٣١٫٧٥، فكتلة الفضة = ٢٫٢٧ × ١٠٨ ÷ ٣١٫٧٥ = ٧٫٧٢ جم.»

---

## 5. `scenes/u3-iron-corrosion.json` — تآكل الحديد وحمايته

* **Lesson / page:** u3l8, PDF page 68 (text pages 67–68).
* **What it shows:** an iron plate (`box` 6 × 0.3 × 4, grey `#7D7D7D`) with a drop of salt
  water on it (`surface`: a flattened half-sphere, translucent blue). Inside the drop:
  * at the drop's centre (less oxygen) the iron is the **anode**: Fe atoms leave as Fe²⁺
    (orange-brown spheres), electrons (yellow) travel **through the metal** toward the drop's
    edge;
  * at the edge (more dissolved O₂, small red-and-white molecules entering from the air) the
    iron surface acts as the **cathode**: O₂ + H⁺ (or water) take up the electrons;
  * Fe²⁺ meets O₂ in the water and a reddish-brown rust ring (`torus`, colour `#8B3A1E`,
    growing `tube` radius) forms: «الصدأ $Fe_{2}O_{3} \cdot nH_{2}O$»; a pit deepens under the
    centre.
  * Optional coating layer on the plate (`box` 0.05 thick): zinc (blue-grey) or tin (silver),
    with a scratch (gap) under the drop.
* **Model / rules (from the book):**
  * oxidation: $Fe \rightarrow Fe^{2+} + 2e^{-}$; in acid $2H^{+} + 2e^{-} \rightarrow H_{2}$
    (bubbles when acidity is high, «إذا كان تركيز أيون الهيدروجين عالياً انطلقت فقاعات غاز
    الهيدروجين»); with dissolved oxygen, rust forms.
  * the scene shows the **balanced** oxygen half-reaction $O_{2} + 4H^{+} + 4e^{-} \rightarrow 2H_{2}O$
    (the book's printed form is unbalanced; see NOTES).
  * rate of corrosion ∝ (salt ? 3 : 1) × (acid ? 2 : 1) × (coating factor); coating factor: none 1,
    intact coating 0, scratched zinc 0 for iron (zinc dissolves instead: Zn²⁺ spheres leave the
    zinc, because E°(Zn) −0.76 < E°(Fe) −0.45 so zinc is the anode), scratched tin 1.5
    (iron becomes the anode next to the less active tin, E°(Sn) −0.14, and corrodes faster).
  * oxide-layer mode «ألمونيوم»: the plate turns aluminium-coloured, a thin oxide skin forms
    in the first seconds and the reaction stops.
* **Sliders / toggles:** `coating` choice: «بدون طلاء», «زنك (حديد مجلفن)», «قصدير»,
  «طبقة أكسيد (ألمونيوم)»; toggle `scratch` «خدش طبقة الطلاء»; toggle `salt` «ماء مالح»;
  toggle `acid` «وسط حمضي»; slider `speed` 0.5–3.
* **Readouts:** «المعدن الذي يتأكسد (الأنود)»; «معدل التآكل (نسبي)»; «كتلة الصدأ المتكونة
  (نسبية)»; «فرق جهد التفاعل» for Fe + 2H⁺ (= 0.000 − (−0.45) = +0.45 فولت) shown in acid mode.
* **Guided tour:**
  1. «خلية تآكل صغيرة» — no coating, salt on. Text: «قطرة الماء المالح إلكتروليت يصل بين
     جزء من الحديد يعمل أنوداً وجزء آخر يعمل كاثوداً.»
  2. «تأكسد الحديد» — zoom on the centre. Text: «يتأكسد الحديد: $Fe \rightarrow Fe^{2+} + 2e^{-}$،
     وتنتقل الإلكترونات عبر المعدن نفسه.»
  3. «تكون الصدأ» — Text: «الأكسجين المنحل في الماء يؤكسد $Fe^{2+}$ إلى أكسيد الحديد المائي
     (الصدأ) $Fe_{2}O_{3} \cdot nH_{2}O$.»
  4. «الحديد المجلفن» — coating zinc, scratch on. Text: «الزنك أكثر فاعلية من الحديد فيتأكسد هو
     بدلاً منه، ويبقى الحديد محمياً حتى لو خدشت الطبقة.»
  5. «طلاء بمعدن أقل فاعلية» — coating tin, scratch on. Text: «القصدير أقل فاعلية من الحديد، فإذا
     خدشت طبقته يتآكل الحديد بسرعة.» (Example with the book's numbers: in acid mode the
     readout shows ΔE° = +٠٫٤٥ فولت for $Fe + 2H^{+} \rightarrow Fe^{2+} + H_{2}$, from table ٣-٢.)

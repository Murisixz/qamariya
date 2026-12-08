# Unit 8 — 3D scene proposals (QScene)

Four interactive scenes for «صناعات كيميائية في خدمة الإنسان». A `scene3d` placeholder block
(`origin: "added"`) is already in the lesson at the place given below. Labels and readouts are in
Arabic; formulas are left-to-right Latin as in the book (`Ca(H_{2}PO_{4})_{2}`, `-COO^{-}Na^{+}`).
UI accents use the unit colour `#D08A12`. Atom colours (CPK): C dark grey `#404040`, H white
`#F2F2F2`, O red `#E04040`, N blue `#3050F8`, Cl green `#1FD01F`, Na violet `#AB5CF2`,
Ca `#3DFF00` (darker green `#2E9E2E` so it differs from Cl). Ball-and-stick: atom radius
0.30 (H 0.20), bonds as `rod` (radius 0.08, `order` 2 for C=O and C=C). Masses use the book's
integer atomic masses (H 1, C 12, N 14, O 16, Na 23, P 31, S 32, Cl 35.5, K 39, Ca 40).

---

## 1. `scenes/u8-soap-micelle.json` — كيف يزيل الصابون الدهون؟

* **Lesson / page:** u8l6, PDF page 161 (fig. ٨-٨; molecule drawings on pp. 160–161; hard-water
  note p. 161; detergent types pp. 161–163).
* **What it shows:** a light-blue translucent water box (8 × 5 × 5). At the bottom, a fabric
  surface (a flat `surface` with a woven beige texture). A yellow-brown oil droplet (sphere,
  radius 1.2) sits on the fabric with a few grey dust specks (`particles`, 30) stuck in it.
  Soap molecules float in the water: each is a zig-zag chain of 17 grey carbon balls (the
  hydrocarbon tail, drawn as a `tube` along a zig-zag `curve`, labelled «جزء كاره للماء») ending in a
  red/violet head `-COO^{-}Na^{+}` (red sphere for COO⁻ with a "−" `text`, a small violet Na⁺
  sphere nearby with "+", labelled «جزء محب للماء»). Water molecules are hinted by small
  blue V shapes (`repeat`, 40) that cluster around the heads.
  Animation (`time.loop` 12 s): molecules drift (random walk) → tails turn toward and dip into
  the droplet surface (tails inside, heads outward, as in fig. ٨-٨) → when coverage passes 70 %
  the droplet lifts off the fabric and splits into two smaller covered droplets (the emulsion
  «مستحلب») that move into the water; the fabric under it turns clean white.
* **Rules that drive it:** tail–oil attraction (like dissolves like), head–water attraction
  (ionic head ↔ polar water). Coverage % = attached molecules ÷ molecules needed to cover the
  droplet surface (N_full = 4π r² / 0.12, ≈ 150 for r = 1.2, scaled so 40 visible molecules = 100 %).
  Lift-off when coverage ≥ 70 %. Hard water: each Ca²⁺ (or Mg²⁺) ion pairs with **two**
  carboxylate heads, `2C_{17}H_{35}COO^{-} + Ca^{2+} \longrightarrow (C_{17}H_{35}COO)_{2}Ca \downarrow`;
  the pair turns into a white flake (scum) that sinks and stops working.
  For detergents the head never binds Ca²⁺, so hard water has no effect.
* **Sliders / toggles:**
  * `n` عدد جزيئات الصابون 0–60 (step 1, default 30);
  * `hard` ماء عسر (toggle, default 0), with `ca` عدد أيونات الكالسيوم 0–20 (default 10),
    shown only when `hard` = 1;
  * `kind` نوع المادة المنظفة: صابون (`-COO^{-}Na^{+}`) / منظف أنيوني (`-O-SO_{3}^{-}Na^{+}`) /
    منظف كاتيوني (`-N^{+}(CH_{3})_{3}`) / منظف غير أيوني (`-(O-CH_{2}-CH_{2})_{10}-OH`); the head
    shape and charge sign change, the tail stays;
  * `speed` سرعة الحركة 0.25–2 × (default 1).
* **Readouts:** الجزيئات الملتصقة بقطرة الدهن (count), نسبة تغطية القطرة (%), الجزيئات المترسّبة مع
  الكالسيوم (count, = 2 × bound Ca²⁺ ions), الحالة: «القطرة على القماش» / «تكوّن مستحلب» /
  «الصابون ترسَّب ولم ينظِّف».
* **Guided tour:**
  1. «جزيء الصابون» — zoom on one molecule, others hidden. Text: «جزيء ستيارات الصوديوم
     $CH_{3}(CH_{2})_{16}COO^{-}Na^{+}$ له ذيل هيدروكربوني من ١٧ ذرة كربون يكره الماء ويمتزج بالدهون،
     ورأس أيوني $-COO^{-}Na^{+}$ يحب الماء.»
  2. «من أين يأتي الصابون؟» — show three molecules emerging from a tristearin molecule
     (one ester splits into three soap molecules + glycerol). Text: «معادلة التصبُّن في الكتاب
     (ص ١٥٨): جزيء التريسترين + $3NaOH$ ← ٣ جزيئات ستيارات الصوديوم + جليسرول. بالكتل: ٨٩٠ جم من
     التريسترين (مول واحد) تتفاعل مع ٣ مول من $NaOH$ (١٢٠ جم) فتعطي ٣ مول من ستيارات الصوديوم
     (٩١٨ جم) و ٩٢ جم من الجليسرول.» (The book prints no numeric example for soap; these numbers
     are the added question u8l6-g02 and its continuation, with the book's integer atomic masses.)
  3. «تكوُّن المستحلب» — n = 40, play. Text: «تتجه الذيول نحو قطرة الدهن والرؤوس نحو الماء، فتنفصل
     القطرة عن القماش ولا تتماسك مع غيرها مرة أخرى (الشكل ٨-٨).»
  4. «الماء العسر» — hard = 1, ca = 20. Text: «أيونات $Ca^{2+}$ تربط رأسين معاً فيترسّب الصابون؛ لذلك
     يفقد الصابون قدرته على التنظيف في الماء العسر.»
  5. «المنظفات الصناعية» — kind = منظف أنيوني, hard = 1. Text: «الشق المحب للماء في المنظف الصناعي
     مختلف، فلا يترسّب مع أيونات الماء العسر ويستمر في التنظيف.»

## 2. `scenes/u8-nylon66.json` — تكوين النايلون ٦٦ بالتكاثف

* **Lesson / page:** u8l5, PDF page 156 (equation of nylon 66 and fig. ٨-٣; drawing of fibres p. 156).
* **What it shows:** ball-and-stick molecules on a dark background. On the left a molecule of
  adipic acid `HOOC-(CH_{2})_{4}-COOH` (6 C in a zig-zag, both ends -C(=O)-OH), on the right
  hexamethylenediamine `H_{2}N-(CH_{2})_{6}-NH_{2}` (6 C, both ends -NH₂). Small `text` labels
  «حمض الأديبيك» and «هكساميثيلين ثنائي الأمين» and a counter "6 C" over each.
  Condensation animation (per step, 2 s): the -OH of the acid end and one H of the amine end
  glow yellow, leave together as a water molecule (O red + 2 H white) that floats up and fades;
  a new C–N bond (`rod`) forms and the -CO-NH- group is framed by a cyan box, like the squares in
  the book's equation. Repeating the step adds the next monomer alternately to the growing
  chain, which bends gently so it stays in view (`repeat` along a helix-like `curve`).
  Second part ("الشد"): a bundle of 8 chains shown as coloured `tube`s, first tangled, then the
  stretch slider pulls them straight and parallel, with dashed N–H···O=C hydrogen bonds
  (thin `rod`s) appearing between neighbouring chains as they align.
* **Rules:** one amide bond and one H₂O per step. With `k` monomers joined (k = 2n for n repeat
  units): water released = k − 1; chain mass = 146·(acid count) + 116·(amine count) − 18·(k − 1).
  For n complete repeat units (n acid + n amine): M = 226 n + 18, water = 2n − 1. Repeat-unit
  formula `C_{12}H_{22}N_{2}O_{2}`, M = 226 g/mol. Alignment parameter
  a = (s − 1)/3 for stretch s ∈ [1, 4]; number of visible H-bonds ∝ a; relative strength
  readout = 1 + 3a (qualitative).
* **Sliders / toggles:** `k` عدد الجزيئات المتحدة 1–10 (step 1, default 2); `play` تشغيل التكاثف
  (toggle); `s` نسبة الشد 1–4 × (step 0.1, default 1); `boxes` إظهار رابطة الأميد (toggle, default 1).
* **Readouts:** عدد روابط الأميد = k − 1, عدد جزيئات الماء الناتجة = k − 1, الكتلة المولية للسلسلة
  (g/mol), عدد ذرات الكربون في كل مونومر (6 و 6 → «٦٦»), الطول بعد الشد ÷ الطول الأصلي = s.
* **Guided tour:**
  1. «لماذا ٦٦؟» — k = 1, both monomers visible. Text: «النايلون ٦٦ مكوَّن من مادتين تحتوي جزيئات
     كل منهما على ست ذرات كربون: حمض الأديبيك والهكساميثيلين ثنائي الأمين.»
  2. «رابطة الأميد» — k = 2, play once. Text: «تتحد مجموعة $-COOH$ مع مجموعة $-NH_{2}$ ويخرج جزيء ماء،
     فتتكون رابطة الأميد $-CO-NH-$ المحاطة بمربع كما في معادلة الكتاب.»
  3. «نمو البوليمر» — k = 6. Text: «يتكرر التكاثف على طرفي السلسلة؛ لكل وحدة متكررة كتلتها ٢٢٦ جم/مول
     يتكوّن جزيئا ماء (x في معادلة الكتاب).»
  4. «شد الخيوط» — s from 1 to 4. Text: «تشد الخيوط إلى ما يعادل أربعة أمثال طولها الأصلي، فتترتب
     السلاسل متوازية وتزداد متانتها حتى تعادل سلكاً مماثلاً من الصلب.»

## 3. `scenes/u8-bhc-isomers.json` — الهيئات الفراغية لمركب BHC

* **Lesson / page:** u8l3, PDF page 151 (equation `C_{6}H_{6} + 3Cl_{2} \xrightarrow{\text{ضوء}} C_{6}H_{6}Cl_{6}`
  and the chair drawing).
* **What it shows:** one molecule of 1,2,3,4,5,6-hexachlorocyclohexane in the **chair** form,
  large and centred, slowly rotating (toggle). Six C atoms (grey) in the chair; on each carbon one
  axial and one equatorial position. Each carbon carries one Cl (green, larger) and one H
  (white). Axial bonds are drawn vertical (parallel to the ring axis, a faint dashed vertical
  axis line through the ring centre); equatorial bonds point outward around the "equator".
  Each carbon has a small clickable label (١…٦); a toggle per carbon swaps its Cl between axial
  and equatorial. A side panel (`text`) shows the current pattern as a string of a/e and the
  isomer name if it is a known one. Optional intro step: a flat benzene ring (alternate
  double bonds, `order` 2) plus three Cl₂ molecules and a light-bulb `arrow` labelled «ضوء»,
  morphing into the puckered chair with six Cl added.
* **Rules:** formula always `C_{6}H_{6}Cl_{6}`, M = 6·12 + 6·1 + 6·35.5 = **291 g/mol**. Isomer table
  (positions 1→6, a = axial Cl, e = equatorial Cl), checked against all rotations/reflections of
  the ring:
  α = aaeeee (chiral, two mirror-image forms), β = eeeeee, γ = aaaeee (**اللندان**, the strong
  insecticide), δ = aeeeee, ε = aeeaee, and three more diastereomers with patterns aaeaee,
  aeaeee and aeaeae (computed: 2⁶ up/down arrangements reduced by ring rotation, reflection and
  turning the molecule over give exactly **8** diastereomers; α is chiral and counts twice, which
  gives the book's **تسع هيئات فراغية**). Each pattern is given in its more stable chair (fewest
  axial Cl); to identify a user pattern, convert a/e to up/down (axial is "up" on odd carbons and
  "down" on even ones), then compare with the table under the 12 ring symmetries and up↔down swap.
  Ring flip (toggle) turns every axial position equatorial and vice versa
  (animated by interpolating the ring pucker through a flat half-chair); the pattern string is
  recomputed and mapped to the same isomer (a ring flip does not change the isomer).
* **Sliders / toggles:** six toggles `c1`…`c6` «ذرة الكلور محورية؟» (0/1); `flip` قلب الحلقة (toggle);
  `rotate` دوران تلقائي (toggle, default 1); `preset` أيزومر جاهز: α / β / γ / δ / ε.
* **Readouts:** الصيغة الجزيئية `C_{6}H_{6}Cl_{6}`; الكتلة المولية 291 جم/مول; عدد ذرات الكلور المحورية /
  الاستوائية; اسم الأيزومر (or «ترتيب آخر»); «فعّال جداً ضد الحشرات» shown only for γ.
* **Guided tour:**
  1. «من البنزين إلى BHC» — intro morph. Text: «يتفاعل البنزين مع ٣ جزيئات من الكلور بوجود الضوء،
     فتُضاف ست ذرات كلور إلى الحلقة ويتكوّن سداسي كلوروهكسان حلقي $C_{6}H_{6}Cl_{6}$ (291 جم/مول).»
  2. «هيئة الكرسي» — rotate on. Text: «الحلقة ليست مستوية: لكل ذرة كربون موضع محوري وموضع استوائي.»
  3. «أيزومر جاما» — preset γ. Text: «ثلاث ذرات كلور متجاورة محورية وثلاث استوائية: هذا هو أيزومر جاما
     (اللندان) الذي له قدرة عالية على قتل الحشرات.»
  4. «جرّب بنفسك» — presets off. Text: «بدّل مواضع ذرات الكلور وعدّ الترتيبات المختلفة؛ للمركب تسع
     هيئات فراغية واحدة منها فقط فعّالة جداً.»

## 4. `scenes/u8-npk-code.json` — شفرة السماد المخلوط N-P-K

* **Lesson / page:** u8l2, PDF page 148 (fig. ٨-٢, the 6-12-12 vegetable fertilizer bag; check question
  u8l2-q01).
* **What it shows:** a 3D fertilizer sack (rounded box, beige) with the code printed on it in large
  digits; the front face becomes transparent to show what is inside as stacked coloured layers
  (a 100-cell `repeat` grid of small cubes, each cube = 1 % of the mass): blue cubes = N, orange =
  P₂O₅, purple = K₂O, grey = the rest (the other parts of the compounds + filler). Three
  arrows from the three digits point to their layers with labels «نيتروجين (N)»,
  «فوسفور على هيئة (P₂O₅)», «بوتاسيوم على هيئة (K₂O)», exactly as in the book's drawing.
  Optional "mixing" view: three smaller open sacks (يوريا، سوبر فوسفات ثلاثي التركيز، كلوريد
  البوتاسيوم) pour cubes into the big sack (`particles` stream) in the amounts needed.
* **Rules:** code N-P-K = mass % of N, of P₂O₅ and of K₂O. For a bag of mass m:
  m_N = m·N/100, m_P2O5 = m·P/100, m_K2O = m·K/100; elemental P = m_P2O5 × 62/142 (0.437),
  elemental K = m_K2O × 78/94 (0.830). Mixing view: urea 46.7 % N (28/60), triple superphosphate
  taken as 46 % P₂O₅ (book: 40–50 %), KCl = 63.1 % K₂O (94/149); kg needed per 100 kg =
  N/0.467, P/0.46, K/0.631, filler = the rest (warn in red if the sum exceeds 100 kg).
* **Sliders:** `N` 0–46 % (step 1, default 6); `P` 0–46 % (default 12); `K` 0–60 % (default 12);
  `m` كتلة الكيس 10–100 kg (step 5, default 100); toggle `mix` طريقة الخلط (default 0).
* **Readouts:** الشفرة (e.g. «6-12-12»); كتلة N، P₂O₅، K₂O (kg); كتلة الفسفور P والبوتاسيوم K كعناصر
  (kg); مجموع العناصر الغذائية (%); in mixing view: كتلة اليوريا، السوبر فوسفات، كلوريد البوتاسيوم،
  المادة المالئة (kg).
* **Guided tour:**
  1. «قراءة الشفرة» — N 6, P 12, K 12, m 100. Text: «مثال الكتاب (الشكل ٨-٢): الشفرة 6-12-12 تعني أن كل
     ١٠٠ كجم من السماد فيها ٦ كجم نيتروجين و١٢ كجم $P_{2}O_{5}$ و١٢ كجم $K_{2}O$.»
  2. «ترتيب الأرقام» — highlight digits left to right. Text: «الرقم الأول من اليسار للنيتروجين، والثاني
     للفسفور على هيئة $P_{2}O_{5}$، والثالث للبوتاسيوم على هيئة $K_{2}O$.»
  3. «كيس أصغر» — m = 50. Text: «في كيس ٥٠ كجم من السماد نفسه: ٣ كجم N و٦ كجم $P_{2}O_{5}$ و٦ كجم $K_{2}O$.»
  4. «الخلط الميكانيكي» — mix = 1, m = 100. Text: «لتحضير ١٠٠ كجم من 6-12-12 نخلط نحو ١٢٫٩ كجم يوريا
     و٢٦٫١ كجم سوبر فوسفات ثلاثي و١٩٫٠ كجم كلوريد بوتاسيوم، والباقي (نحو ٤٢ كجم) مادة مالئة.»

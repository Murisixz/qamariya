# Unit 6 — 3D scene proposals (QScene)

Four interactive scenes for «الكيمياء الحيوية». A `scene3d` placeholder block (`origin: "added"`)
is already inserted in the lesson at the place given below. Common conventions for all four:

* Ball-and-stick style: `sphere` atoms, `rod` bonds (`order` 2 for C=O and C=C). Colours: C `#4A4A4A`,
  O `#D63B3B`, H `#F2F2F2` (radius 0.18, others 0.3), N `#3B6FD6`, I (iodine) `#7B3FA0`, R groups as a
  translucent teal blob `#2E7D4F` (the unit colour). The book's carbon numbering 1–6 is shown as
  small pink (`#E0157A`) `text` labels, exactly as in the book's figures.
* Background `#0F1A14`, `light: "studio"`, grid off. Labels and readouts in Arabic; chemical formulas in
  Latin as printed (`$C_{6}H_{12}O_{6}$`).
* Interpolation between two geometries uses `lerp(a, b, s)` with a smoothed progress
  `s = smoothstep(0, 1, p)` where `p` is a slider or `wave(t/T)` when animating.

---

## 1. `scenes/u6-glucose-ring.json` — من السلسلة المفتوحة إلى الحلقة

* **Lesson / page:** u6l2, PDF page 110 (open and ring formulas of glucose and fructose, the example
  «الصيغة الجزيئية للجلوكوز والفركتوز»; questions u6l2-q02…q04).
* **What it shows:** a sugar molecule that closes from its open chain into its ring and back.
  * Open chain: C1…C6 on a gentle zigzag along x (spacing 1.5), each carbon with its H and OH
    spheres; glucose has C1 as CHO (O on a double `rod` `order: 2`), fructose has C2 as C=O and
    CH₂OH at C1. The O of the C5–OH is drawn larger and highlighted.
  * Ring: glucose → six-membered ring (C1, C2, C3, C4, C5 and O5) in a Haworth-like flat hexagon of
    radius 1.4; fructose → five-membered ring (C2, C3, C4, C5, O5), C1 and C6 (both CH₂OH) left
    outside. During closing, the C=O double rod fades (`visible: "s < 0.5"`) and a single C–O rod
    plus a new O–H appear (`visible: "s >= 0.5"`): the carbonyl O becomes the ring-carbon OH.
  * Every atom position is `lerp(open_i, ring_i, s)` with both coordinate sets written in `vars`
    (two tables per sugar; the `sugar` choice selects with `sugar == 0 ? … : …`).
* **Rules shown:** monosaccharides $(CH_{2}O)_{n}$, n = 3…6; glucose and fructose both
  $C_{6}H_{12}O_{6}$; glucose = aldehyde at C1 (ring via C1–O–C5, 6 atoms), fructose = ketone at C2
  (ring via C2–O–C5, 5 atoms); in water both rings are in dynamic equilibrium with the open chain.
* **Params:** `sugar` choice (الجلوكوز = 0, الفركتوز = 1); `p` «انغلاق الحلقة» 0–1 step 0.01
  (default 0); `eq` toggle «اتزان ديناميكي في الماء» (when 1, `p` is replaced by `wave(t/6)` so
  the molecule keeps opening and closing).
* **Readouts:** «عدد ذرات الحلقة» = `sugar == 0 ? 6 : 5`; «ذرات الكربون داخل الحلقة» =
  `sugar == 0 ? 5 : 4`; «مجموعات CH₂OH خارج الحلقة» = `sugar == 0 ? 1 : 2`; «عدد ذرات C / H / O»
  = 6 / 12 / 6 (constant, digits 0).
* **Guided tour:**
  1. «الجلوكوز: سلسلة مفتوحة» — sugar 0, p 0, highlight C1 and its O. «في الجلوكوز تحمل ذرة الكربون ١ مجموعة ألدهيد CHO، فهو سكر ألدهيدي.»
  2. «انغلاق الحلقة السداسية» — p 1. «ترتبط ذرة أكسجين الكربون ٥ بالكربون ١ فتتكوَّن حلقة من خمس ذرات كربون وذرة أكسجين، وتبقى CH₂OH (الكربون ٦) خارجها.»
  3. «الفركتوز: مجموعة كيتون» — sugar 1, p 0, highlight C2. «في الفركتوز تقع مجموعة الكيتون C=O على الكربون ٢.»
  4. «الحلقة الخماسية» — sugar 1, p 1. «يرتبط أكسجين الكربون ٥ بالكربون ٢ فتتكوَّن حلقة خماسية، وتبقى مجموعتا CH₂OH خارجها: هذا هو الفرق بين الحلقتين.»
  5. «مثال الكتاب: الصيغة نفسها» — eq 1, highlight the readouts. «لكلا السكرين ست ذرات كربون، فالصيغة الجزيئية واحدة $C_{6}H_{12}O_{6}$ = $(CH_{2}O)_{6}$؛ ولا يظهر الفرق إلا في الصيغة التركيبية. وفي الماء يتحول كل منهما باستمرار بين الصيغتين.»

## 2. `scenes/u6-peptide-bond.json` — تكوين الرابطة الببتيدية

* **Lesson / page:** u6l3, PDF page 116 (peptide-bond scheme and the worked example glycine + alanine
  → glycylalanine; question u6l3-q02 on three glycines; review u6-r02c, u6-r05).
* **What it shows:** a row of `n` amino acids along x (spacing 4). Each residue: N (blue) with two
  H, Cα with H and R (glycine R = H, alanine R = CH₃ shown as C + 3 H), carbonyl C with =O (`order: 2`)
  and –OH. Between neighbours, a «condensation» animation driven by `p` (0–1): the OH of residue k
  and one H of the NH₂ of residue k+1 move together, form a water molecule (O + 2 H) that drifts up
  and fades (`opacity: 1 - s`), and a C–N `rod` appears (`visible: "s > 0.6"`). The new
  –CO–NH– group is framed by a translucent pink box (as the book frames it). The first residue's NH₂
  is labelled «مجموعة أمين (قاعدية)», the last COOH «مجموعة كربوكسيل (حمضية)».
  Built with `repeat` over k = 0…n−1 (residues) and k = 0…n−2 (bonds and waters).
* **Rules shown:** –COOH + H₂N– → –CO–NH– + H₂O; n amino acids → n − 1 peptide bonds and n − 1 water
  molecules; dipeptide, tripeptide, polypeptide (protein = 50–5000 amino acids).
* **Params:** `n` «عدد الحموض الأمينية» 2–6 step 1 (default 2); `second` choice for the residues
  after the first: جلايسين (0) / ألآنين (1) (default 1); `p` «التكاثف» 0–1 (default 0);
  `play` toggle (when 1, `p = clamp(t/4, 0, 1)` with `time.loop` 6).
* **Readouts:** «عدد الروابط الببتيدية» = `n - 1`; «عدد جزيئات الماء المفقودة» = `n - 1`;
  «الكتلة المولية (جم/مول)» = `75 + (n-1)*(second == 0 ? 75 : 89) - 18*(n-1)` (digits 0).
* **Guided tour:**
  1. «حمض أميني: مجموعتان وظيفيتان» — n 2, p 0, highlight NH₂ and COOH. «مجموعة الأمين تعطي الخاصية القاعدية ومجموعة الكربوكسيل تعطي الخاصية الحمضية؛ فالحمض الأميني ذو طبيعة مترددة.»
  2. «مثال الكتاب: جلايسيل ألآنين» — n 2, second 1, play 1. «يتحد OH من كربوكسيل الجلايسين مع H من أمين الألآنين ويخرج جزيء ماء، فتتكوَّن الرابطة الببتيدية –CO–NH–. الكتلة المولية = ٧٥ + ٨٩ − ١٨ = ١٤٦ جم/مول.»
  3. «ثلاثة جزيئات جلايسين» — n 3, second 0, p 1. «تتكوَّن رابطتان ببتيديتان ويُفقد جزيئا ماء: ثلاثي الببتيد، الكتلة المولية = ٣ × ٧٥ − ٢ × ١٨ = ١٨٩ جم/مول.»
  4. «نحو البروتين» — n 6, p 1. «بتكرار التكاثف نحصل على عديد الببتيد؛ والبروتين بوليمر من ٥٠ إلى ٥٠٠٠ حمض أميني.»

## 3. `scenes/u6-triglyceride.json` — ثلاثي الجليسريد: التكوين والهدرجة والهلجنة

* **Lesson / page:** u6l4, PDF page 118 (fig. 6-5 and the triglyceride equation), also p.119
  (hydrolysis) and p.120 (hydrogenation, iodination); questions u6l4-g04, g06, g07; review u6-r02b,
  u6-r02d, u6-r04c.
* **What it shows:** a vertical glycerol backbone (3 C with their H; three O on the right). Three
  fatty-acid chains to the right, each a zigzag of carbon spheres (16 C for palmitic, 18 C for
  linolenic) with `rod` bonds; the three C=C of linolenic acid are `order: 2` rods coloured yellow,
  and the chain bends by 30° at each double bond (cis kink). A beaker-like translucent box behind
  the molecule holds «محلول اليود» whose colour is `{mix: ["#7B3FA0", "#F4F1E8"], t: "iod"}`.
  * Esterification: `e` 0–1 moves the chains in from x = +6 to bonded positions; three H₂O groups
    leave upward. Reverse (`e` → 0) = hydrolysis.
  * Hydrogenation: `h` 0–1 — two small H spheres (from H₂ above a grey «Ni» disc) attach to each
    C=C; the yellow double rods fade to single rods and the kink angle goes `lerp(30, 0, h)`
    degrees, so the chain straightens.
  * Iodination: `iod` 0–1 — purple I₂ pairs attach to each C=C and the iodine solution loses its
    colour.
* **Rules shown:** glycerol + 3 RCOOH → triglyceride + 3 H₂O; saturated chains are straight and pack
  (solid fats), unsaturated chains are kinked (liquid oils, table 6-1); –CH=CH– + H₂ (Ni, Δ) →
  –CH₂–CH₂–; –CH=CH– + I₂ → –CHI–CHI– (iodine colour disappears; one I₂ per C=C).
* **Params:** `chain` choice: مشبع (بالمتيك) = 0 / غير مشبع (لينولينيك) = 1 (default 1, applied to
  all three chains); `e` «تكوين الإستر» 0–1 (default 1); `h` «الهدرجة» 0–1 (default 0);
  `iod` «إضافة اليود» 0–1 (default 0). `h` and `iod` act only when `chain == 1` and are mutually
  exclusive (`iod` effective value `iod*(1-h)`).
* **Readouts:** «جزيئات الماء الناتجة» = `3*e` (digits 0); «الروابط المزدوجة المتبقية في الجزيء» =
  `chain == 1 ? round(9*(1 - max(h, iod))) : 0`; «مولات I₂ اللازمة لكل مول من الحمض الدهني» =
  `chain == 1 ? 3 : 0`; «الحالة المتوقعة» shown as a `text` object: «زيت (سائل)» when chain 1 and
  h < 0.5, otherwise «دهن (صلب)».
* **Guided tour:**
  1. «معادلة الكتاب» — chain 0, e 0 → e 1 (`playing: true`). «يتفاعل الجليسرول مع ثلاثة جزيئات من الحمض الدهني فيتكوَّن ثلاثي الجليسريد وثلاثة جزيئات ماء.»
  2. «مشبع أم غير مشبع؟» — chain 0 then chain 1, highlight the yellow C=C. «حمض البالمتيك سلسلة مستقيمة كل روابطها أحادية، وحمض اللينولينيك فيه ثلاث روابط مزدوجة تجعل السلسلة منحنية؛ لذلك تكون الزيوت سائلة والدهون صلبة.»
  3. «الهدرجة» — chain 1, h 1. «يضاف الهيدروجين إلى الروابط المزدوجة بوجود النيكل المجزأ فتستقيم السلاسل ويتحول الزيت إلى دهن.»
  4. «الهلجنة» — h 0, iod 1. «يضاف اليود إلى كل رابطة مزدوجة فيختفي لون اليود؛ ويلزم ٣ مول من I₂ لكل مول من حمض اللينولينيك.»
  5. «التحلل المائي» — e 0. «عكس التكوين: بالإنزيمات الهاضمة أو الحموض القوية يتحلل الليبيد إلى جليسرول وحموض دهنية.»

## 4. `scenes/u6-enzyme-lock-key.json` — نموذج القفل والمفتاح لعمل الأنزيم

* **Lesson / page:** u6l6, PDF page 122 (fig. 6-6, the 600 000 H₂CO₃ per second example and the
  effect of temperature and pH); questions u6l6-g01…g08; review u6-r01d, u6-r03e.
* **What it shows:**
  * The enzyme: a large green body (`sphere` radius 2, scaled [1.4, 1, 1]) with an active site made of
    a dark notch (two `box` jaws) on its right side — the «الجزء الفعال». (The book's fig. 6-6 draws
    the enzyme as the *key* and the molecule as the *lock*; the scene uses the textbook-standard
    shape of an enzyme with a notch, and tour step 1 states the book's analogy explicitly so the two
    do not confuse the student.)
  * The substrate (`الجزيء`): an orange two-part shape (two joined `box`es) whose left end fits the
    notch. One reaction cycle of length `T = 1/rate` (phase `ph = fract(t*rate)`): approach
    (ph 0–0.3), bound complex «معقد / متراكب» (0.3–0.6, the shape glows), split into two products
    (two halves) that drift away (0.6–1). The enzyme returns unchanged and a counter increases.
  * Denaturation: when T > 50 °C the notch jaws rotate apart (`rotation` grows with
    `clamp((T-50)/20, 0, 1)`) so the substrate no longer fits.
  * A `plot` panel at the upper left: «طاقة التفاعل» against reaction progress x ∈ [0, 10], two
    humps `8*exp(-(x-5)^2/2)` (بدون أنزيم, grey) and `3*exp(-(x-5)^2/2)` (بوجود الأنزيم, green):
    the enzyme makes the reaction proceed «بطاقة أقل».
* **Rules shown (simple model):** activity `A = exp(-((T-37)/12)^2) * exp(-((pH-opt)/1.5)^2)` with
  `opt` from the enzyme choice; `rate = 0.05 + 0.6*A` cycles per second on screen; real turnover
  for the book example = 600 000 × A molecules per second.
* **Params:** `enz` choice: «أنزيم الدم (H₂CO₃)» opt 7.4 / «أنزيم يعمل في وسط حامضي» opt 2 /
  «أنزيم يعمل في وسط قاعدي» opt 8.5 (default 0); `T` «درجة الحرارة» 0–80 °C step 1 (default 37);
  `pH` «الرقم الهيدروجيني» 1–13 step 0.1 (default 7.4).
* **Readouts:** «النشاط النسبي للأنزيم» = `100*A` (%), «جزيئات H₂CO₃ المحوَّلة في الثانية» =
  `600000*A` (digits 0, only meaningful for enzyme 0), «في الدقيقة» = `36000000*A`.
* **Guided tour:**
  1. «المفتاح والقفل» — defaults, highlight enzyme and substrate. «في الشكل (٦–٦) مثَّل الكتاب الأنزيم بالمفتاح والجزيء بالقفل: لا يفتح القفلَ إلا مفتاحُه المناسب. وفي هذا النموذج يظهر الأنزيم جسماً كبيراً فيه الجزء الفعال، ولا يرتبط به إلا الجزيء الذي يناسب شكله.»
  2. «المعقد ثم النواتج» — `time` 0.45/rate, `playing: true`. «يتكوَّن معقد (متراكب) أنزيم–جزيء، ثم تتكوَّن النواتج ويتحرر الأنزيم دون أن يتغير ليعمل من جديد.»
  3. «مثال الكتاب» — enz 0, T 37, pH 7.4. «جزيء واحد من أنزيم في الدم يحفز تكسير ٦٠٠٬٠٠٠ جزيء من حمض الكربونيك في الثانية: $H_{2}CO_{3} \rightarrow H_{2}O + CO_{2}$؛ أي ٣٦ مليون جزيء في الدقيقة.»
  4. «أثر درجة الحرارة» — T 75. «في الحرارة المرتفعة يتشوه الجزء الفعال فلا يدخل الجزيء، ويكاد نشاط الأنزيم ينعدم.»
  5. «أثر الرقم الهيدروجيني» — T 37, enz 1, pH 7 then pH 2. «بعض الأنزيمات لا تعمل إلا في وسط حامضي، وبعضها في وسط قاعدي، وبعضها يتطلب وسطاً متعادلاً.»

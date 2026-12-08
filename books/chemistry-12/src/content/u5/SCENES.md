# Unit 5: 3D scene proposals (QScene) for «مركبات النيتروجين العضوية»

Five interactive ball-and-stick scenes for the organic nitrogen unit. Each already has a `scene3d`
placeholder block (`origin: "added"`) in its lesson at the place given below. Page numbers are PDF
indexes (printed = PDF − 2).

Common conventions for all five scenes (so the student recognises the same atom everywhere):

| thing | look |
|---|---|
| carbon C | dark grey sphere `#3A3A3A`, radius 0.30 |
| hydrogen H | white sphere `#F2F2F2`, radius 0.18 |
| nitrogen N | blue sphere `#3B6FE0`, radius 0.30 |
| oxygen O | red sphere `#E0433B`, radius 0.28 |
| sulfur S | yellow sphere `#E8C930`, radius 0.34 |
| chlorine Cl | green sphere `#3BB273`, radius 0.32 |
| bonds | `rod` radius 0.06, colour `#BBBBBB`; `order` 2 for C=O / C=N, `order` 3 for C≡N |
| lone pair on N | two small translucent yellow spheres (`#FFD23F`, opacity 0.45, radius 0.12) 0.45 above N along the free direction, label «زوج إلكترونات حر» |
| atoms that leave as H₂O / HCl | highlighted magenta `#FF4FD8` (the book frames them in magenta boxes) |
| charges | `text` «+» / «−» in a small circle next to the charged atom (+ red, − blue) |

* Bond lengths in scene units: C–H, N–H, O–H 1.0; C–C, C–N, C–O 1.45; C=O 1.25; C=N 1.30; C≡N 1.15
  (proportional to real 109/101/96, 154/147/143, 123, 128, 116 pm).
* Labels, readouts and tour text are in Arabic; formulas in `$…$` with left-to-right Latin symbols
  exactly as in the lessons (`$CH_{3}NH_{2}$`). UI accent colour = unit colour `#C77D1A`.
* Camera default: `position [0, 2.5, 9]`, `target [0, 0, 0]`, `fov 40`; `environment.light: "studio"`,
  background `#14161C`, no grid.

---

## 1. `scenes/u5-amine-classes.json`: من الأمونيا إلى الأمينات

* **Lesson / page:** u5l1, PDF 94 (placeholder right after the figure «أمونيا – أمين أولي – ثانوي – ثالثي»). Uses
  also the physical properties list (PDF 96) and the reaction with acids (PDF 96).
* **What it shows:** one trigonal-pyramidal molecule built on a nitrogen atom at the origin.
  * Three substituent directions (pyramid, H–N–H ≈ 107°): `d_k = (0.94·cos(θk), −0.33, 0.94·sin(θk))`,
    θk = 90°, 210°, 330°. The lone pair sits on +y.
  * Each of the three positions holds either an H atom (at 1.0·d_k) or a methyl group (C at 1.45·d_k with its
    three H atoms in a small tetrahedron, `repeat` count 3). Position k is a methyl when `k < nR`.
  * A second, faded copy of the same molecule 3.2 units to the right (toggle «إظهار جزيء مجاور») so that
    hydrogen bonds can be drawn: a dashed `line` (`#7FD3FF`, `dashed: true`) from each N–H hydrogen of the
    left molecule to the lone pair of the right one; `visible: "showHB && (3-nR) > 0"`.
  * Proton attack (toggle «إضافة HCl»): a white sphere labelled «$H^{+}$» flies in from +y along the lone-pair
    axis (`position: [0, "3 - 2.0*clamp(t-1,0,1)", 0]` after the toggle), the lone-pair spheres fade out
    (`opacity: "0.45*(1-clamp(t-1,0,1))"`), a 4th N–H rod appears, a «+» sign appears on N, and a green Cl
    sphere with «−» stays 2.5 units away: the ammonium salt.
* **Rules:**
  * Class: `nR = 0` أمونيا، `1` أمين أولي، `2` أمين ثانوي، `3` أمين ثالثي.
  * Number of N–H bonds = `3 − nR` (needed for hydrogen bonding and, later, for amide formation).
  * Molar mass = `17 + 14·nR` جم/مول (17, 31, 45, 59: replacing H (1) by CH₃ (15) adds 14).
  * Real boiling points (°C) as a readout to support list item ٤ of the physical properties:
    `nR==0 ? -33.3 : (nR==1 ? -6.3 : (nR==2 ? 6.9 : 2.9))`. The tertiary amine boils **lower** than the
    secondary one although it is heavier: no N–H, so no hydrogen bonds.
* **Params:**
  * `nR` «عدد مجموعات الميثيل على النيتروجين»: `type: "choice"`, options أمونيا (0) / أمين أولي (1) / أمين
    ثانوي (2) / أمين ثالثي (3); default 1.
  * `showHB` «إظهار الروابط الهيدروجينية» toggle, default 0.
  * `addHCl` «إضافة حمض HCl» toggle, default 0.
* **Readouts:** «عدد مجموعات R» = nR; «عدد روابط N–H» = 3 − nR; «الكتلة المولية (جم/مول)» = 17 + 14·nR;
  «درجة الغليان (°م)» (expression above, 1 decimal).
* **Tour (Arabic):**
  1. «هذا جزيء الأمونيا $NH_{3}$: ذرة نيتروجين تحمل ثلاث ذرات هيدروجين وزوجاً من الإلكترونات الحرة.» (nR = 0)
  2. «استبدل ذرة هيدروجين واحدة بمجموعة ميثيل: حصلنا على أمين أولي $CH_{3}NH_{2}$ (ميثيل أمين). ثم ذرتين: أمين ثانوي، ثم ثلاثاً: أمين ثالثي.» (nR = 1, then 2, 3)
  3. «فعِّل الجزيء المجاور: الأمينات الأولية والثانوية تكوِّن روابط هيدروجينية لوجود روابط N–H، أما الثالثي فلا؛ ولهذا يغلي ثلاثي ميثيل أمين (٢٫٩°م) أدنى من ثنائي ميثيل أمين (٦٫٩°م) رغم أنه أثقل.» (showHB = 1, nR = 2 then 3)
  4. «مثال الكتاب: $CH_{3}NH_{2} + HCl \rightarrow CH_{3}NH_{3}^{+}Cl^{-}$. يرتبط البروتون بزوج الإلكترونات الحر فيتكوَّن كلوريد ميثيل الأمونيوم؛ هذا هو سبب الخاصية القاعدية للأمينات.» (nR = 1, addHCl = 1, highlight the lone pair and the new N–H rod)

---

## 2. `scenes/u5-amide-formation.json`: تكوين رابطة الأميد

* **Lesson / page:** u5l2, PDF 97 (right after the equation «حمض عضوي + أمين أولي ← أميد + H₂O» with the
  magenta box). Also illustrates «ثانياً: مع مشتقات الحموض» (PDF 97) and the in-text question «لماذا الأمينات
  الثالثية لا يحضر منها الأميدات؟» (PDF 98).
* **What it shows:** two molecules on the x axis that approach, react and separate, driven by the slider
  `p` (0 → 1) or by time (`time.loop: 8`, `p = clamp((t-1)/5, 0, 1)` when `auto = 1`).
  * Left: the acyl donor, an acetyl group CH₃–C(=O)– whose leaving part X depends on `reagent`:
    `–OH` (حمض الأسيتيك) or `–Cl` (كلوريد الأسيتيل). The leaving atoms (O and H of OH, or Cl) are magenta.
  * Right: the amine N with its substituents chosen by `amine` (0 = $CH_{3}NH_{2}$, 1 = $(CH_{3})_{2}NH$,
    2 = $(CH_{3})_{3}N$). The H atom on N that will leave is magenta.
  * Motion: for p < 0.4 the two molecules slide together (x from ±3.5 to ±1.2). For 0.4 ≤ p < 0.7 the magenta
    atoms leave upward and join into a small $H_{2}O$ (or $HCl$) molecule that drifts to y = +2.5; at the same
    time a new C–N rod grows (`visible: "p > 0.55 && amine < 2"`). For p ≥ 0.7 the amide (planar C(=O)–N)
    moves to the centre and rotates slowly.
  * When `amine = 2` (tertiary): the molecules stop at contact, nothing leaves, a red `text` appears:
    «لا توجد ذرة H على النيتروجين ⟸ لا يتكوَّن أميد» (`visible: "amine == 2 && p > 0.4"`).
* **Rules:** acid + amine → amide + H₂O; acid chloride + amine → amide + HCl. Primary amine → mono-substituted
  amide, secondary → di-substituted amide, tertiary → no amide (`nH = 2 − amine`, reaction only if nH ≥ 1).
* **Params:**
  * `reagent` «المادة المتفاعلة مع الأمين»: choice حمض الأسيتيك (0) / كلوريد الأسيتيل (1); default 1.
  * `amine` «نوع الأمين»: choice أولي $CH_{3}NH_{2}$ (0) / ثانوي $(CH_{3})_{2}NH$ (1) / ثالثي $(CH_{3})_{3}N$ (2); default 0.
  * `p` «تقدم التفاعل» 0–1, step 0.01, default 0; `auto` «تشغيل تلقائي» toggle, default 1.
* **Readouts:** «عدد ذرات H على نيتروجين الأمين» = 2 − amine; «الكتلة المولية للأميد الناتج» =
  `amine==2 ? 0 : (amine==0 ? 73 : 87)` جم/مول ($CH_{3}NHCOCH_{3}$ = 73, $CH_{3}CON(CH_{3})_{2}$ = 87);
  «الجزيء الخارج»: show `text` «$H_{2}O$» or «$HCl$» by `reagent`; «مجموع الكتل قبل/بعد» for the book example:
  31 + 78.5 = 109.5 = 73 + 36.5.
* **Tour (Arabic):**
  1. «ينتج الأميد من تفاعل حمض عضوي أو أحد مشتقاته مع أمين: تخرج مجموعة OH من الحمض مع ذرة H من النيتروجين على هيئة جزيء ماء.» (reagent = 0, amine = 0, play)
  2. «مثال الكتاب: $CH_{3}-NH_{2} + CH_{3}-CO-Cl \rightarrow CH_{3}-NH-CO-CH_{3} + HCl$ (ميثيل أسيتيل أميد). الكتل: ٣١ + ٧٨٫٥ = ٧٣ + ٣٦٫٥ = ١٠٩٫٥ جم.» (reagent = 1, amine = 0, highlight the new C–N rod)
  3. «مع الأمين الثانوي يتكوَّن أميد ثنائي الاستبدال: على النيتروجين في الناتج مجموعتا ميثيل.» (amine = 1)
  4. «جرِّب الأمين الثالثي: لا توجد ذرة هيدروجين على النيتروجين تخرج مع الكلور أو مع OH، فيفشل التفاعل. هذه إجابة سؤال الكتاب.» (amine = 2, p = 0.6)

---

## 3. `scenes/u5-nitrile-dehydration.json`: من الأميد إلى النيتريل

* **Lesson / page:** u5l3, PDF 99 (after the two nitrile equations). It also explains reaction ٣ «بنزع الماء»
  and the tautomer drawing at the end of u5l2 (same page).
* **What it shows:** one molecule that morphs through three stages with the slider `s` (0 → 2):
  * s = 0: acetamide $CH_{3}-CO-NH_{2}$ (planar; C=O `order` 2; N with two H).
  * s = 1: the tautomer $CH_{3}-C(OH)=NH$: one H moves from N to O along a curved path
    (`position` = lerp along a `curve` arc), the C=O rod becomes single and the C–N rod becomes `order` 2.
    The O–H and the remaining N–H are magenta (the book's magenta loop).
  * s = 2: the magenta O, H and H atoms leave together as an $H_{2}O$ molecule towards +y, the C–N rod becomes
    `order` 3 and the C–C≡N chain straightens to 180° (acetonitrile $CH_{3}-C \equiv N$).
  * A small grey box at the bottom labelled «$P_{2}O_{5}$ + حرارة» glows (`emissive`) while 1 < s < 2.
  * Use `order: "s < 1 ? 1 : (s < 1.5 ? 2 : 3)"` for C–N and `"s < 0.5 ? 2 : 1"` for C–O.
* **Params:** `s` «مرحلة التفاعل» 0–2, step 0.01, default 0; `auto` toggle (`s = 2*wave(t/8)`), default 0.
* **Readouts:**
  * «رتبة الرابطة C–N» = `s < 1 ? 1 : (s < 1.5 ? 2 : 3)`;
  * «طول الرابطة C–N (بيكومتر)» = `s < 1 ? 134 : (s < 1.5 ? 128 : 116)`;
  * «الزاوية C–C–N (°)» = `lerp(120, 180, clamp(s-1, 0, 1))`;
  * «الكتلة المولية» = 59 (أسيتاميد) → 41 (أسيتونيتريل) + 18 (ماء).
* **Tour (Arabic):**
  1. «هذا الأسيتاميد $CH_{3}-CO-NH_{2}$، أميد غير مستبدل: على النيتروجين ذرتا هيدروجين.» (s = 0)
  2. «في المزيج التوتومري تنتقل ذرة هيدروجين من النيتروجين إلى الأكسجين فتتكوَّن الصورة $CH_{3}-C(OH)=NH$ الأقل ثباتاً؛ ومنها يتم الحذف.» (s = 1, highlight O–H and N–H)
  3. «بالتسخين مع خماسي أكسيد الفوسفور يخرج جزيء ماء، وتصبح الرابطة بين الكربون والنيتروجين ثلاثية.» (s = 2)
  4. «مثال الكتاب: أسيتا أميد ← أسيتو نيتريل + ماء؛ $CH_{3}CONH_{2} \rightarrow CH_{3}C \equiv N + H_{2}O$: ٥٩ = ٤١ + ١٨ جم/مول.» (s = 2, show the readout of the masses)

---

## 4. `scenes/u5-amino-acid-families.json`: عائلات الحموض الأمينية

* **Lesson / page:** u5l4, PDF 102 (after the aromatic amino acids, before the essential amino acids). It covers
  the definition and general formula (PDF 100) and the five classes (PDF 101–102).
* **What it shows:** the common α-amino-acid skeleton at the centre, tetrahedral around the α-carbon (label
  «α»): $-NH_{2}$ (blue halo), $-COOH$ (red halo), $-H$, and a side chain R that changes with `R`:
  * 0 جلايسين: R = H
  * 1 ألآنين: R = CH₃
  * 2 حمض الأسبارتيك: R = CH₂–COOH (second carboxyl, red halo)
  * 3 حمض الجلوتاميك: R = CH₂–CH₂–COOH
  * 4 لايسين: R = (CH₂)₄–NH₂ (second amino group, blue halo)
  * 5 سستين: R = CH₂–SH (yellow S)
  * 6 ميثونين: R = (CH₂)₂–S–CH₃
  * 7 فينيل الآنين: R = CH₂–C₆H₅ (benzene ring as a hexagon of C spheres, `repeat` 6, with alternating
    `order` 2 rods)
  Each side chain is a `group` with `visible: "R == k"`. The functional groups glow on hover.
* A litmus strip (thin `box` 0.3×2×0.05) at the right whose colour is
  `{ "mix": ["#D63A3A", "#3A5FD6"], "t": "clamp((nN - nC + 1)/2, 0, 1)" }`, i.e. red for acidic, blue for basic,
  purple (mid) for neutral; label «ورقة دوار الشمس».
* **Vars:** `nN` (amino groups) = `R == 4 ? 2 : 1`; `nC` (carboxyl groups) = `(R == 2 || R == 3) ? 2 : 1`;
  `M` (molar mass) = 75, 89, 133, 147, 146, 121, 149, 165 for R = 0…7.
* **Params:** `R` «الحمض الأميني»: choice with the eight names above; default 0. Toggle `showGroups`
  «تلوين المجموعات الوظيفية», default 1.
* **Readouts:** «عدد مجموعات الأمينو» = nN; «عدد مجموعات الكربوكسيل» = nC; «الصنف»: shown with `text` objects
  per case (متعادل تقريباً / حمضي / قاعدي / يحتوي على الكبريت / أروماتي); «الكتلة المولية (جم/مول)» = M.
* **Tour (Arabic):**
  1. «الصيغة العامة للحمض الأميني $H_{2}N-CH(R)-COOH$: مجموعة أمينو ومجموعة كربوكسيل على ذرة الكربون α نفسها.» (R = 0, highlight NH₂, COOH and the α label)
  2. «مثال الكتاب: باستبدال ذرة هيدروجين على ذرة الكربون α في حمض الأسيتيك بمجموعة أمينو نحصل على الجلايسين (ألفا أمينو إيثانويك)، وكتلته المولية ٧٥ جم/مول. وفي الألآنين R = $CH_{3}$ (٨٩ جم/مول).» (R = 0, then R = 1)
  3. «حمض الأسبارتيك والجلوتاميك: مجموعة أمينو واحدة ومجموعتا كربوكسيل ⟸ حمضيان، يحمرُّ دوار الشمس.» (R = 2, then 3)
  4. «اللايسين: مجموعتا أمينو ومجموعة كربوكسيل واحدة ⟸ قاعدي، يزرقُّ دوار الشمس.» (R = 4)
  5. «السستين والميثونين يحتويان على الكبريت، وفينيل الآنين يحتوي على حلقة أروماتية.» (R = 5, 6, 7)

---

## 5. `scenes/u5-zwitterion.json`: الأيون ثنائي القطبية في المجال الكهربائي

* **Lesson / page:** u5l4, PDF 103 (after the two equations of glycine in acidic and basic media, before the
  litmus question box).
* **What it shows:** a horizontal electrophoresis trough (translucent `box` 8×1×2, colour `#7FB2D9`,
  opacity 0.25) with a cathode plate at x = −4 (blue, label «الكاثود (−)») and an anode plate at x = +4 (red,
  label «الأنود (+)»).
  * Above the trough, a large ball-and-stick glycine in the form selected by `medium`:
    * حمضي: $H_{3}N^{+}-CH_{2}-COOH$ (net +1)
    * متعادل: $H_{3}N^{+}-CH_{2}-COO^{-}$ (net 0; «+» on N and «−» on O)
    * قاعدي: $H_{2}N-CH_{2}-COO^{-}$ (net −1)
    The proton that is gained or lost is drawn as a magenta H sphere flying in (H⁺ from HCl) or out (to OH⁻,
    forming water) during the first 1.5 s after a change.
  * Inside the trough, 40 `particles` (small spheres, colour by charge: red +, grey 0, blue −) at random
    positions `rand(i)`; their x drifts with `x = x0 + q·E·0.15·t` (wrapped with `mod` inside the trough
    when `q ≠ 0`; random jiggle only when q = 0), so they move to the cathode in acid, stay in place when
    neutral and move to the anode in base.
  * Field arrows (`arrow` × 5) from anode to cathode, length ∝ E.
* **Vars:** `q = medium == 0 ? 1 : (medium == 1 ? 0 : -1)`.
* **Params:** `medium` «وسط المحلول»: choice حمضي (0) / متعادل (1) / قاعدي (2); default 1. `E` «شدة المجال
  الكهربائي» 0–2, step 0.1, default 1 (relative).
* **Readouts:** «الشحنة الكلية للجزيء» = q; «اتجاه الحركة»: `text` objects «نحو الكاثود» / «لا يتحرك» /
  «نحو الأنود» with `visible` by q.
* **Tour (Arabic):**
  1. «في المحلول المتعادل يوجد الجلايسين أيوناً ثنائي القطبية $H_{3}N^{+}-CH_{2}-COO^{-}$: شحنة موجبة في طرف وسالبة في الآخر، والمحصلة صفر، فلا ينجذب لأي قطب.» (medium = 1)
  2. «مثال الكتاب في الوسط الحمضي: $H_{3}N^{+}-CH_{2}-COO^{-} + H^{+} \rightarrow H_{3}N^{+}-CH_{2}-COOH$؛ يكتسب الجزيء بروتوناً فتصبح شحنته +١ ويتجه نحو الكاثود.» (medium = 0, highlight the incoming H)
  3. «وفي الوسط القاعدي: $H_{3}N^{+}-CH_{2}-COO^{-} + HO^{-} \rightarrow H_{2}N-CH_{2}-COO^{-} + H_{2}O$؛ يفقد بروتوناً فتصبح شحنته −١ ويتجه نحو الأنود.» (medium = 2)
  4. «زِد شدة المجال: تتحرك الجزيئات المشحونة أسرع، أما الأيون ثنائي القطبية فيبقى في مكانه مهما زادت الشدة.» (E = 2, medium = 1)

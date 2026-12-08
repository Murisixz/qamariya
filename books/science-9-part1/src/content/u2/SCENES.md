# الوحدة الثانية «الحموض والقواعد» — مقترحات المشاهد ثلاثية الأبعاد

All scenes: light lab background (`#F4F1EA`) or dark (`#0E1626`), portrait framing, glassware as semi-transparent cylinders (`opacity` 0.35), liquids as inner cylinders whose `color` uses `{ "mix": [...], "t": expr }`.

## 1. `scenes/u2-indicators.json` — ألوان الكواشف في الحموض والقواعد
* Lesson **u2l1**, page **31** (نشاط ٥، جدول ١، شكل ٧).
* **Shows:** a wooden test-tube rack with 4 tubes labelled (١) دوار الشمس الأزرق، (٢) دوار الشمس الأحمر، (٣) الميثيل البرتقالي، (٤) الفينولفثالين. A dropper above the rack drips drops (small spheres falling, `particles`) of the chosen solution into all four tubes.
* **Rule:** a single variable `pH` drives each tube's colour:
  * litmus (both): `pH < 7` → red `#C62828`; `pH > 7` → blue `#1E5BB8` (smooth mix with `smoothstep(5,8,pH)`; the blue-litmus tube starts blue at pH 7, the red-litmus tube starts red at pH 7).
  * methyl orange: red `#D32F2F` below 3.1, orange `#F57C00` between, yellow `#FBC02D` above 4.4.
  * phenolphthalein: colourless (opacity 0.15, white) below 8.2, pink `#E91E63` above 10.
* **Controls:** `type: "choice"` param `sol` «المحلول المضاف»: ماء مقطر (pH 7)، حمض الهيدروكلوريك (pH 1)، حمض الخليك (pH 3)، هيدروكسيد الأمونيوم (pH 11)، هيدروكسيد الصوديوم (pH 13). A slider `drops` «عدد القطرات» 0–10 (step 1): the tube colour moves from the neutral colour toward the solution's colour as drops increase (`pHeff = 7 + (pHsol-7)*min(drops,3)/3`).
* **Readouts:** «نوع المحلول» (حمضي / متعادل / قاعدي as 0/1/2 with text labels on tubes), «pH التقريبي».
* **Tour:**
  1. «أربعة كواشف»: show the four tubes in distilled water (sol = water): litmus keeps its colour, methyl orange orange-yellow, phenolphthalein colourless.
  2. «نشاط (٥) — الحمض»: sol = HCl, drops = 5 → blue litmus turns red, red stays red, methyl orange red, phenolphthalein colourless (the right rack of شكل ٧).
  3. «نشاط (٥) — القاعدة»: sol = NaOH, drops = 5 → blue stays blue, red litmus turns blue, methyl orange yellow, phenolphthalein pink (left rack of شكل ٧).
  4. «جدول (١)»: highlight each tube in turn while the text fills in the table row by row.

## 2. `scenes/u2-zinc-hydrogen.json` — الخارصين في حمض الهيدروكلوريك
* Lesson **u2l1**, page **32** (نشاط ٦).
* **Shows:** a test tube with dilute HCl (pale liquid), grey zinc granules (small irregular spheres) at the bottom; bubbles (`particles`, white spheres) rise from the granules (`y = mod(t*speed + rand(i), height)`); a burning matchstick (cylinder + emissive cone flame) that moves to the mouth of the tube.
* **Rule:** `Zn + 2HCl → ZnCl₂ + H₂`. Bubble count ∝ acid concentration; granule radius shrinks slowly with `t`. When `match` toggle is on and the flame reaches the mouth, a short flash (emissive sphere scaling up then down) and a text label «فرقعة خفيفة!» appear.
* **Controls:** slider `conc` «تركيز الحمض» 0–1 (none → dilute → stronger); toggle `match` «قرّب عود الثقاب»; choice `acid` «الحمض»: HCl / حمض الخليك (fewer bubbles: weak acid).
* **Readouts:** «عدد الفقاعات في الثانية» (`round(20*conc*(acid==0?1:0.3))`), equation text.
* **Tour:** 1) the tube and zinc before adding acid (conc = 0, no bubbles); 2) نشاط (٦) step 2: conc = 0.5 → bubbles; 3) step 3: match on → pop; caption: الغاز هو الهيدروجين؛ 4) «ما مصدر الهيدروجين؟»: a text panel shows HCl, H₂SO₄, HNO₃ with the H highlighted in each formula.

## 3. `scenes/u2-conductivity.json` — لماذا توصل محاليل الحموض والقواعد الكهرباء؟
* Lesson **u2l1**, page **33** (نشاط ٧ و٨، شكل ٨ و٩).
* **Shows:** a beaker, two graphite electrodes (dark grey boxes) labelled «المصعد +» and «المهبط –», wires (`tube` objects) to a battery (4.5 V) and a bulb (sphere, `emissive` with intensity = brightness). Ions as small spheres: red H⁺ (or purple Na⁺/K⁺) and blue Cl⁻ / NO₃⁻ / OH⁻, each drifting toward the electrode of opposite sign (positive ions → المهبط, negative → المصعد) and recycling.
* **Rule:** brightness ∝ number of ions = `ions = conc * alpha * N` where `alpha` is the ionisation fraction (strong acid/base 1, weak 0.05, distilled water ≈ 0). Bulb `emissiveIntensity = min(1.2, ions/40)`.
* **Controls:** choice `liq` «السائل في الكأس»: ماء مقطر، حمض الهيدروكلوريك، حمض النتريك، هيدروكسيد الصوديوم، حمض الخليك؛ slider `conc` «التركيز» 0.1–1; toggle `sw` «المفتاح».
* **Readouts:** «عدد الأيونات في المحلول»، «إضاءة المصباح %», equation text for the chosen liquid (`HCl → H⁺ + Cl⁻`, `HNO₃ → H⁺ + NO₃⁻`, `NaOH → Na⁺ + OH⁻`).
* **Tour:** 1) distilled water, switch on → bulb stays dark; 2) نشاط (٧): HCl → bulb lights, ions move (H⁺ to المهبط, Cl⁻ to المصعد); 3) نشاط (٨): NaOH → bulb lights, Na⁺ and OH⁻ move; 4) acetic acid at the same concentration → bulb dim: few ions (link to lesson 2).

## 4. `scenes/u2-acid-strength.json` — الحمض القوي والحمض الضعيف
* Lesson **u2l2**, page **42**.
* **Shows:** two side-by-side beakers labelled «حمض الهيدروكلوريك HCl» and «حمض الخليك CH₃COOH». Each contains `N = 20` acid molecules drawn as linked pairs (a small red H sphere joined by a `rod` to a larger green Cl or grey CH₃COO group). Ionised molecules separate: H⁺ drifts away from its partner, labelled ions.
* **Rule:** number of ionised molecules = `round(alpha*N)`, with `alpha_HCl = 1` (fixed) and `alpha_weak` from the slider; «قوة التأين = عدد الجزيئات المتأينة ÷ العدد الكلي» ; approximate `pH = -log10(c*alpha)` with `c = 0.1` mol/L for a readout.
* **Controls:** slider `aw` «نسبة تأين الحمض الضعيف» 0.01–0.5 (default 0.04), slider `N` «عدد الجزيئات» 10–40.
* **Readouts:** «قوة التأين HCl» = 100 %، «قوة التأين CH₃COOH» = `aw*100` %، «pH تقريبي» for each beaker.
* **Tour:** 1) the two beakers before dissolving; 2) HCl: almost all molecules ionise «سرعان ما تتأين معظم جزيئاته»; 3) acetic acid: only 1 of 20 ionises «قسماً بسيطاً … بينما يبقى الجزء الأكبر دون تأين»; 4) نشاط (١): the universal-indicator strips dipped in both show red (pH≈1) vs orange (pH≈3): which is stronger?

## 5. `scenes/u2-ph-scale.json` — مقياس الرقم الهيدروجيني
* Lesson **u2l2**, page **43** (الشكل ٢ والنص).
* **Shows:** a horizontal bar of 15 coloured boxes (`repeat`, i = 0…14) coloured like the universal indicator (red → orange → yellow → green at 7 → blue → violet), numbered with `text`. A pointer (cone) above the bar moves with the slider. Above it, a beaker whose liquid colour equals the indicator colour at that pH, and two stacks of small spheres showing relative amounts of H⁺ (red) and OH⁻ (blue) (equal at 7). Everyday items appear as labels at their positions: عصير الليمون 2، الخل 3، الزبادي 4، الحليب 6.5، الماء المقطر 7، صودا الغسيل 11، منظف الأفران 13.
* **Rule:** `nH = round(8*10^((7-pH)/3))`-style schematic count (more H⁺ for lower pH), `nOH` mirror; type text = حمضي (pH<7) / متعادل (=7) / قاعدي (>7); «كلما ابتعد الرقم عن ٧ زادت القوة».
* **Controls:** slider `ph` «الرقم الهيدروجيني pH» 0–14 step 0.5; choice `item` to jump to an everyday substance.
* **Readouts:** «نوع المحلول»، «القوة» (قوي / ضعيف / متعادل).
* **Tour:** 1) pH 7: distilled water, H⁺ = OH⁻, green; 2) pH 1: strong acid (HCl), red, many H⁺; 3) pH 13: strong base (NaOH), violet, many OH⁻; 4) «اختبر نفسك (٢)»: set pH 3, 7, 11 and ask: حمض؟ متعادل؟ قاعدة؟

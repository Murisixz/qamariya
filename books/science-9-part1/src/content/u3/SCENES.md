# الوحدة الثالثة «دور التفاعلات الكيميائية للحموض والقواعد في حياتنا» — مقترحات المشاهد ثلاثية الأبعاد

## 1. `scenes/u3-neutralization.json` — تفاعل التعادل خطوة بخطوة
* Lesson **u3l1**, page **53** (نشاط ٢، شكل ٣: سحاحة، ماسك، حامل، دورق).
* **Shows:** a stand (`rod` + base `box`) holding a burette (thin transparent cylinder, liquid level falls as acid is added) above a conical flask (`cone` + `cylinder`) with 10 mL NaOH solution coloured pink by phenolphthalein. Drops (small spheres) fall from the tap while `V` increases. A magnified "molecular view" panel to the side shows ions as spheres: Na⁺ (purple), OH⁻ (blue), H⁺ (red), Cl⁻ (green); each added H⁺ meets an OH⁻ and the pair turns into a small H₂O molecule (red + two white spheres).
* **Rule:** NaOH 0.1 mol/L, 10 mL; HCl 0.1 mol/L added `V` mL. `nOH = max(0, 10 - V)`, `nH = max(0, V - 10)` (schematic counts ×2 for display). `pH = V<10 ? 14 + log10(0.1*(10-V)/(10+V)) : (V==10 ? 7 : -log10(0.1*(V-10)/(10+V)))`. Flask colour `mix("#FFFFFF","#E91E63", t = smoothstep(8.2, 10, pH))`.
* **Controls:** slider `V` «حجم الحمض المضاف» 0–15 mL step 0.5; toggle `mol` «المنظر الجزيئي».
* **Readouts:** «pH»، «أيونات OH⁻ المتبقية»، «جزيئات الماء المتكونة» = `min(V,10)` (scaled), «نوع الوسط».
* **Tour:** 1) the flask with NaOH + phenolphthalein: pink, pH ≈ 13 («ما لون محلول الفينولفثالين في الوسط القاعدي؟»); 2) V = 5: H⁺ + OH⁻ → H₂O in the molecular view, still pink; 3) V = 10 (نشاط ٢ step 2): the colour disappears — نقطة التعادل, pH = 7, products NaCl + H₂O, equation `HCl + NaOH → NaCl + H₂O`; 4) V = 13: excess acid, pH falls below 7, solution stays colourless.

## 2. `scenes/u3-antacids.json` — مضادات الحموضة في المعدة
* Lesson **u3l2**, page **59** (نشاط ٢ والإطار عن أقراص LIMEY، ومقارنة حليب الماغنسيا).
* **Shows:** a simplified, schematic stomach (semi-transparent rounded vessel, light pink) containing acidic liquid (colour from universal-indicator scale by pH). A choice adds either a spoon of milk of magnesia (white liquid stream) or a tablet (white disc that shrinks while bubbles rise). CO₂ bubbles (`particles`) rise only for the tablet and collect at the top as a gas pocket; a text «تجشؤ!» appears when the pocket exceeds a threshold.
* **Rule:** start `pH0 = 1.5`. Dose `d` (0–2) neutralises: `pH = 1.5 + 5.5*min(d,1)` (to 7 at full dose, slightly above with excess for Mg(OH)₂ ≈ 8). Equations shown: `Mg(OH)₂ + 2HCl → MgCl₂ + 2H₂O` (no gas) and `CaCO₃ + 2HCl → CaCl₂ + CO₂ + H₂O` (gas volume ∝ dose).
* **Controls:** choice `med` «الدواء»: حليب الماغنسيا / أقراص كربونات الكالسيوم؛ slider `d` «الجرعة» 0–2.
* **Readouts:** «pH المعدة»، «حجم غاز CO₂ المتكون» (0 for milk of magnesia), «الملح الناتج» (MgCl₂ or CaCl₂).
* **Tour:** 1) the acidic stomach (HCl), pH ≈ 1.5, red/orange colour; 2) نشاط (٢): a LIMEY tablet → fizzing, pH rises to ≈ 7, CO₂ collects; 3) milk of magnesia at the same dose → pH ≈ 7, no gas; 4) «لماذا تتجشأ عند استخدام LIMEY ولا يحدث ذلك مع حليب الماغنسيا؟» — toggle between the two and compare the gas readout.

## 3. `scenes/u3-acid-rain.json` — كيف يتكون المطر الحمضي؟
* Lesson **u3l3**, page **65**.
* **Shows:** a landscape on a ground `plane`: a factory (boxes + tall chimney cylinders) on the left, a cloud (group of white spheres) above the middle, a tree (cylinder trunk + green sphere crown), a small lake (blue disc), and a limestone statue (light grey box/cylinder) on the right. Smoke particles (`particles`, grey) rise from the chimneys; yellow SO₂ particles drift to the cloud; rain drops (`particles`, falling) from the cloud. Crown colour mixes from green to brown, statue `scale` y erodes slightly, lake colour shifts, as the rain pH falls.
* **Rule:** `S` = sulfur content of fuel (%). Rain pH = `5.6 - 1.4*S/2` clamped to 3.5–5.6 (CO₂ alone gives ≈ 5.6, the book says «حوالي ٦»). Damage index `D = clamp((5.6 - pH)/2, 0, 1)` drives the colour mixes. Equation labels appear in sequence over the path: `S + O₂ → SO₂` at the chimney, `2SO₂ + O₂ → 2SO₃` in the air, `SO₃ + H₂O → H₂SO₄` in the cloud; and `CO₂ + H₂O ⇌ H₂CO₃` always.
* **Controls:** slider `S` «نسبة الكبريت في الوقود» 0–4 %; toggle `filter` «تنقية غازات المداخن» (cuts SO₂ by 90 %); slider `years` «عدد السنوات» 0–20 (cumulative damage).
* **Readouts:** «pH ماء المطر»، «نوع المطر» (طبيعي ضعيف الحموضة / حمضي خطر)، «الحمض الغالب» (H₂CO₃ or H₂SO₄).
* **Tour:** 1) S = 0: only CO₂, rain pH ≈ 5.6, mildly acidic and harmless («قد يكون مفيداً»); 2) S = 3: SO₂ rises, the three equations appear, rain pH ≈ 3.5 — «الأمطار الحمضية»; 3) years = 15: tree browns, fish symbol disappears from the lake, statue erodes — «أثر سلبي في الزراعة… خطر على الإنسان والحيوان»; 4) filter on: pH returns toward 5.6 — «كيف يمكن تفادي الأمطار الحمضية؟».

## 4. `scenes/u3-hard-water.json` — من الحجر الجيري إلى الماء العسر
* Lesson **u3l3**, page **66** (الشكل ٣ والنص عن الماء العسر واليسر؛ مرتبط بالدرس الثاني: الإبريق والرواسب الجيرية).
* **Shows:** a cross-section of ground: limestone layer (beige boxes) with a growing cavity; rain drops containing small CO₂ dots seep down; the cavity widens with `t`. Below, a pipe carries water to a kettle on a burner; when `heat` is on, a white crust (`ring`/thin cylinder) grows on the kettle's inner wall and bubbles of CO₂ leave. A soap test tube beside: foam height high for soft water, low for hard water.
* **Rule:** dissolving `CaCO₃ + H₂O + CO₂ → Ca(HCO₃)₂` (hardness `h` grows with contact time `t`), heating `Ca(HCO₃)₂ → CaCO₃ + H₂O + CO₂` (crust thickness ∝ h × heating time, hardness drops to ~0 → «ماء يسر»). Foam height = `1 - 0.8*h`.
* **Controls:** slider `co2` «ثاني أكسيد الكربون في المطر» 0–1; toggle `heat` «تسخين الماء»; button-like choice `vinegar` «إضافة الخل إلى الإبريق» (crust dissolves with fizzing: `2CH₃COOH + CaCO₃ → (CH₃COO)₂Ca + CO₂ + H₂O`).
* **Readouts:** «عسر الماء» (0–100 %)، «سُمك الرواسب» (mm)، «ارتفاع الرغوة».
* **Tour:** 1) rain dissolves a little CO₂, pH ≈ 6; 2) the acidic water dissolves limestone → cave like شكل (٣); water becomes hard (low foam); 3) heat the hard water → crust in the kettle, water becomes soft (more foam); 4) add vinegar → crust fizzes away (نشاط ١ في الدرس الثاني / اختبر نفسك ١).

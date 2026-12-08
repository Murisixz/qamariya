# Unit 7 — 3D scene proposals (QScene) — «التكاثر في الكائنات الحية»

Three scenes. Each has a `scene3d` placeholder (`origin: "added"`) at the place given. Arabic
labels and tours; unit colour as in `unit.json`. This is a **sensitive unit**: the human part is
covered only by a schematic, clinical comparison of where fertilisation happens and where the
embryo develops (no anatomical human model). The book has no numeric examples; tours reproduce
the book's figures and activities.

---

## 1. `scenes/u7-flower-pollination.json` — الزهرة: من التلقيح إلى الثمرة

* **Lesson / page:** u7l1, PDF page 131 (figs. 1 and 3 on p.128 and p.130; text p.131).
* **What it shows:** a large flower cut lengthwise (as in fig. 3): green receptacle (التخت) and
  sepals (الكأس), 5 pink petals (التويج, `surface` petals, half removed by the cut), 6 stamens
  (thin yellow `rod` filaments «خيط» topped by orange capsules «متك»), and the pistil in the
  centre: ovary (green ellipsoid «مبيض» containing 4 white ovules «بويضات»), style (thin tube
  «قلم»), sticky stigma (flattened sphere «ميسم»). Pollen = 80 small yellow `particles`. A bee
  (simple group: two spheres + wings) flies on a loop between this flower and a second, smaller
  flower at the side (cross-pollination); a wind mode blows pollen as drifting particles instead.
* **Model / animation (time-driven, loop 20 s):**
  * phase 1 (0–6 s) pollination: pollen particles move from the anther to the stigma along the
    bee path (`mode = 0`) or along a wind drift `x = x0 + 2*t, y = y0 + 0.3*sin(3t)` (`mode = 1`);
    number reaching the stigma `N = round(20*eff)`, `eff` = 0.8 for insects, 0.3 for wind.
  * phase 2 (6–10 s) a pollen tube (`tube`, orange) grows from the stigma down the style to an
    ovule: length `L(t) = clamp((t − 6)/4, 0, 1)*Lstyle`.
  * phase 3 (10–12 s) fertilisation flash on the ovule (emissive pulse).
  * phase 4 (12–20 s) petals and stamens shrink and fall (`opacity → 0`), the ovary swells into a
    fruit (scale 1 → 3, colour mix green → red), ovules become seeds (scale 1 → 2, brown).
* **Sliders / toggles:** `mode` choice «الحشرات» / «الهواء» / «الإنسان (يدوياً)»; `self` toggle
  «تلقيح ذاتي / خلطي» (self: pollen from the same flower's anthers; cross: from the second
  flower); `labels` toggle; time scrubber via `steps`.
* **Readouts:** «المرحلة» (تلقيح / نمو أنبوب اللقاح / إخصاب / تكوّن الثمرة), «عدد حبوب اللقاح على
  الميسم» N.
* **Guided tour:**
  1. «أجزاء الزهرة (الشكل ٣)» — highlight sepals, petals, stamens, pistil. «الطلع عضو التذكير،
     والمتاع عضو التأنيث.»
  2. «السداة» — highlight one stamen. «خيط رفيع يحمل في قمته المتك الذي يكوّن حبوب اللقاح.»
  3. «التلقيح بالحشرات» — mode 0, time 0. «تنتقل حبوب اللقاح من المتك إلى الميسم.»
  4. «الإخصاب» — time 8. «ينمو أنبوب اللقاح في القلم حتى يصل إلى البويضة فيُخصبها.»
  5. «الشكل (٢): الثمار والبذور» — time 18. «تتطور البويضات المخصبة إلى بذور، ويخزن النبات الغذاء
     حولها فتتكون الثمرة (مثل قرون الفاصوليا).»

## 2. `scenes/u7-vegetative-propagation.json` — طرق التكاثر الخضري

* **Lesson / page:** u7l1, PDF page 135 (fig. 4 p.132, activities 2–4, text p.131–135).
* **What it shows:** a cut-away soil block (brown, transparent front face so the underground
  parts are visible) with five stations chosen by a `method` parameter:
  0 **الدرنات (البطاطس)**: a potato (ellipsoid, beige) cut into 4 pieces, each with an "eye"
  (small dark pit with a green bud); over time each bud sends a green shoot up and white roots
  down (fig. 4, activity 2).
  1 **الريزومات (النعناع)**: a horizontal brown `tube` under the surface that extends with time;
  every 1.5 units a bud sends up a green shoot with leaves and down thin roots.
  2 **السوق الجارية (الفراولة)**: a mother plant whose runner (`curve` on the surface) grows
  outward; where it touches the soil a new plantlet forms.
  3 **التعقيل**: a stem cutting with 3 buds planted vertically; roots appear at the base, the top
  bud is cut (toggle), side buds grow.
  4 **الترقيد**: a branch of a mother plant bent down, buried at 20 cm (scale bar), tip upright;
  roots form at the buried part; a "cut" step separates the new plant.
* **Model:** days `d` 0–40 (slider, also animated with `t`); shoot length `h = hmax*smoothstep(dstart, dstart + 20, d)`
  with `dstart` = 7 (potato), 5 (mint), 4 (strawberry runner plantlet), 10 (cutting), 12 (layering);
  root length grows similarly; for the cutting `h` is 30 % faster than a seed-grown seedling shown
  side by side (book: «يكون النمو في هذه الحالة أكثر سرعة من التكاثر بالبذور»).
* **Sliders / toggles:** `method` choice (5 options above); `d` الأيام 0–40; `cutTip` toggle
  «قطع البرعم الطرفي»; `seedCompare` toggle «مقارنة بنبات من بذرة».
* **Readouts:** «عدد النباتات الجديدة» (potato: number of pieces with eyes = 4), «طبيعي /
  اصطناعي» (from method: 1, 2 → طبيعي; 0, 3, 4 → اصطناعي as the book classifies them).
* **Guided tour:**
  1. «النشاط (٢): قطع البطاطس» — method 0, d 0. «كل قطعة تحمل عيناً فيها برعم أو أكثر.»
  2. «بعد أسابيع» — d 30. «تظهر أربعة نباتات جديدة: هذا هو التكاثر بالدرنات.»
  3. «النعناع والريزوم» — method 1. «ساق أرضية تمتد تحت التربة، ومن كل برعم ينمو نبات جديد.»
  4. «التعقيل» — method 3, seedCompare 1. «العقلة تنمو أسرع من النبات الناتج من البذرة.»
  5. «الترقيد» — method 4. «يُثنى الفرع ويدفن على بعد ٢٠ سم من النبتة الأم، ثم يُفصل بعد تكوّن
     الجذور.»

## 3. `scenes/u7-fertilisation-types.json` — أين يحدث الإخصاب؟ وأين ينمو الجنين؟

* **Lesson / page:** u7l2, PDF page 139 (figs. 1–2 p.137–138; text p.137–139).
* **What it shows:** a schematic, non-anatomical comparison in three lanes (choice `group`):
  * **البرمائيات (الضفدع):** a pond (blue plane); a cluster of 200 small dark eggs in jelly
    (particles in translucent spheres); small white "sperm" particles drift onto them in the
    water (external fertilisation, flash on each egg); eggs → tadpoles (small `curve` tails)
    swimming.
  * **الطيور والزواحف (الدجاجة):** a stylised hen (simple shapes) and a nest; one egg is shown
    in cross-section: a dot (embryo) on the yolk grows day by day into a chick shape (scaled
    group) over 21 days, then the shell cracks (hatching).
  * **الثدييات:** a simple translucent oval labelled «الرحم» inside a body outline (no anatomy);
    a single cell (sphere) divides 1 → 2 → 4 → 8 (`repeat` with count `2^k`), then a growing
    embryo shape (scale with time) attached by a cord; a final step «الولادة» moves it outside.
* **Model:** `day` slider; frog: hatching ≈ 7 days (tadpoles visible after); bird: 21 days
  (chicken); mammal: shown as a relative timeline 0–100 % «مدة الحمل» (no specific numbers).
* **Sliders / toggles:** `group` choice «الضفدع» / «الدجاجة» / «الثدييات»; `day` 0–21 (or %);
  toggle `labels`.
* **Readouts:** «مكان الإخصاب: خارجي في الماء / داخلي»; «مكان نمو الجنين: داخل البيضة خارج جسم
  الأم / داخل الرحم»; «عدد البيض: كبير جداً / قليل».
* **Guided tour:**
  1. «الشكل (١): الضفدع» — group 0. «تضع الأنثى عدداً كبيراً من البيض في الماء، ويلقي الذكر
     حيواناته المنوية عليه: إخصاب خارجي.»
  2. «النشاط (١): الدجاجة» — group 1, day 0 → 21. «الإخصاب داخلي، لكن الجنين ينمو داخل البيضة
     خارج جسم الأم، والأم ترقد على البيض حتى يفقس.»
  3. «الثدييات والإنسان» — group 2. «الإخصاب داخلي، والجنين ينمو في الرحم حتى يكتمل نموه.»
  4. «الولادة» — final step. «خروج الجنين من جسم أمه يسمى الولادة.»

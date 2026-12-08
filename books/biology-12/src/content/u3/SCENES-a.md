# Unit 3 (part A) — 3D scene proposals (QScene) — «التكاثر في الكائنات الحية»

Part A covers lessons u3l1–u3l3 (PDF pages 57–75, printed ٦١–٧٩). Three scenes are proposed; a
`scene3d` placeholder block (`origin: "added"`) is already in the lesson at the place given below.
Labels, readouts and tour texts are in Arabic; UI accents use the unit colour `#1F7A7A`.

Colour code used in all three scenes, so the student recognises ploidy everywhere:
**haploid (n) = green `#3FA34D`**, **diploid (2n) = orange `#E08A2B`**, **triploid (3n) = purple
`#8B5FBF`**; water = translucent blue `#4FA3E0`; blood/red blood cells = `#C0392B`; nuclei are
small dark spheres; labels white on a dark background `#10202A`.

The book has no numeric worked examples in this unit. Each tour therefore reproduces a numbered
book figure step by step (fig. 10, fig. 11, figs. 14–15) with the book's own numbers (5 steps of the
malaria cycle; 2n/n of the moss; 8 nuclei in 7 cells, 2n zygote and 3n endosperm).

---

## 1. `scenes/u3-plasmodium-cycle.json` — دورة حياة بلازموديوم الملاريا

* **Lesson / page:** u3l2, PDF page 67 (fig. 10 and the five numbered steps; «تبادل الأجيال» on p.68).
* **Why 3D/interactive:** the cycle jumps between two hosts and four places (mosquito gut, salivary
  glands, human liver, red blood cells); on paper the student cannot see the *timing* that makes the
  fever periodic. The scene links each place to the step number and shows the fever spikes.
* **Objects:**
  * Left: a stylised female *Anopheles* mosquito (group at x = −5): body = 3 scaled spheres
    (head, thorax, abdomen, grey-brown `#6B5B4B`), two translucent wings (`plane`, opacity 0.35),
    six legs (`rod`), proboscis (`rod`). Inside the abdomen a translucent **stomach** (sphere r 0.5,
    opacity 0.4) and near the head two small **salivary glands** (spheres r 0.18, pink `#E58FA8`).
  * Right: a simplified human torso (group at x = +4): body = cylinder (r 1.2, h 3, skin
    `#D9B38C`, opacity 0.3), head = sphere; inside, a **liver** (flattened sphere, brown `#8E3B2E`,
    scale [1.2, 0.6, 0.8]) and a **blood vessel** (`tube` along a loop, r 0.25, red, opacity 0.35)
    with 12 **red blood cells** (`repeat` of red `disc` r 0.18 moving along the loop with `t`).
  * Parasite stages as particles, coloured by stage (this scene does not use the ploidy colours):
    gametocytes yellow `#F2C230`, zygote orange `#E08A2B`, sporozoites green `#3FA34D`
    (`particles`, shape dot), merozoites small purple dots `#7A4FB5`.
  * Curved arrows (`curve`, dashed) between the hosts: mosquito → human (bite 2) and human →
    mosquito (bite 1), with the step numbers ١–٥ as `text` objects next to the places, as in fig. 10.
  * A `plot` panel above the human: «درجة حرارة المريض» against time in hours.
* **Driving rules (from the book's five steps, with a simple timing model):**
  * `stage` = which of the 5 book steps is shown (choice 1–5) or automatic: `autoStage = 1 + floor(mod(t, 25)/5)`.
  * RBC cycle length `P` = 48 h (choice; option 72 h). Model time in hours `th = t * hoursPerSec`
    (`hoursPerSec` = 12). Burst moments at `th = k*P`; infected fraction of RBCs grows by ×8 per
    cycle until all are infected: `f = min(1, 0.01 * 8^floor(th/P))`; the number of red discs drawn
    infected = `round(12*f)`, and at each burst those discs flash and shrink to 0 for 1 s while
    purple merozoites scatter.
  * Temperature: `T = 37 + 3.5*exp(-(mod(th,P))^2/18)` (°C) — a spike at every burst, i.e. «أعراض
    حمى الملاريا بشكل دوري».
* **Sliders / toggles:** `stage` (choice: «١ امتصاص الدم»، «٢ داخل البعوضة»، «٣ اللدغ ونقل
  الأبواغ»، «٤ في الكبد»، «٥ خلايا الدم الحمراء»، «تلقائي»); `P` (choice 48 h / 72 h) «طول دورة
  خلايا الدم»; `hoursPerSec` 4–24 «سرعة الزمن» (h/s); toggle `labels` «الأسماء».
* **Readouts:** «الزمن منذ أول انفجار» = `th` (ساعة, 0 digits); «نسبة خلايا الدم المصابة» =
  `100*f` (%); «درجة حرارة المريض» = `T` (°C, 1 digit); «عدد الانفجارات» = `floor(th/P)`.
* **Guided tour (5 steps = the book's fig. 10):**
  1. «١– امتصاص البعوضة دم إنسان مصاب» — stage 1, highlight proboscis and the yellow gametocytes
     moving into the stomach. Text: «تمتص البعوضة دماً تحتوي خلاياه الحمراء على الخلايا المكونة
     للأمشاج Gametocytes.»
  2. «٢– تكاثر جنسي ولاجنسي داخل البعوضة» — stage 2, highlight the stomach: yellow dots pair and
     fuse (orange zygote), the zygote crosses the stomach wall and releases green sporozoites that
     travel to the salivary glands. Text: «تتحد الأمشاج مكونة اللاقحة، ثم تتطور بالتكاثر اللاجنسي إلى
     أبواغ تنتقل إلى الغدد اللعابية.»
  3. «٣– لدغ إنسان سليم» — stage 3, camera between the hosts. Text: «تنتقل الأبواغ إلى دم الإنسان
     ثم تتحرك إلى الكبد.»
  4. «٤– في الكبد» — stage 4, highlight the liver filling with purple merozoites. Text: «تتكاثر
     الأبواغ لاجنسياً في الكبد وتنتج الميروزويتات.»
  5. «٥– انفجار خلايا الدم الحمراء والحمى الدورية» — stage auto, P = 48, highlight the vessel and
     the plot. Text: «كلما انفجرت خلايا الدم الحمراء وانطلقت الميروزويتات والمواد السامة ارتفعت
     الحرارة؛ لذلك تظهر الحمى على شكل نوبات دورية. غيّر طول الدورة إلى ٧٢ ساعة ولاحظ تباعد
     النوبات.» Final note on screen: «تعاقب التكاثر الجنسي في البعوضة واللاجنسي في البعوضة والإنسان =
     تبادل الأجيال.»
* **Legend:** gametocytes, zygote, sporozoites, merozoites, red blood cell.

---

## 2. `scenes/u3-funaria-life-cycle.json` — تبادل الأجيال في الفيوناريا

* **Lesson / page:** u3l3, PDF pages 68–69 (text p.68, fig. 11 p.69).
* **Why 3D/interactive:** the student must see that the green plant (gametophyte, n) carries the
  brown sporophyte (2n) on its tip, that fertilisation needs a film of water, and where meiosis
  happens. Colouring every structure by ploidy makes «تبادل الأجيال» visible.
* **Objects:**
  * Soil patch (box 6 × 0.3 × 4, dark brown) with a water film (plane, blue, opacity 0.3, visible
    when `water` = 1).
  * Two gametophyte shoots: male (x = −1.5) and female (x = +1.5). Each = vertical `tube` (h 2,
    r 0.06, green) with a `repeat` of 14 small leaf `plane`s spiralling up (angle `i*137.5*deg`),
    rhizoids at the base (`curve`s, light brown).
  * At the male tip a cut-away **antheridium** cluster (3 elongated spheres, green) releasing
    **sperm** (`particles`, 30 white dots with a wiggle `0.05*sin(8*t+i)`), swimming along the water
    film toward the female tip only when `water` = 1.
  * At the female tip a flask-shaped **archegonium** (`surface` of revolution r(u) = 0.15 + 0.1*sin(πu)
    neck narrowing upward, green, opacity 0.5) with an **egg** (sphere r 0.07, green) at its base.
  * After fertilisation the egg turns into an orange **zygote** (2n), then a **sporophyte** grows
    out of the female tip: seta = orange `tube` (length `Ls` growing to 1.8), capsule = orange
    ellipsoid (sphere scaled [0.6, 1, 0.6], r 0.25) with a small lid.
  * Capsule opening: lid lifts, 60 green **spores** (`particles`) burst out and fall to the soil.
  * A spore germinates into a branched green **protonema** (3–4 `curve`s growing along the soil),
    from which 2 small green buds rise into new gametophytes.
  * A ploidy ring floating at the top (torus r 1.5, tube 0.08) split in two arcs: green arc «n —
    الطور المشيجي», orange arc «2n — الطور البوغي», with two markers: «إخصاب» (n → 2n) and «انقسام
    منصف» (2n → n); a small sphere runs round the ring in step with the stage.
* **Driving rules:** `stage` 1–7 exactly as numbered in fig. 11 (1 gametophytes with sex organs;
  2 fertilisation; 3 mitosis → embryo; 4 young sporophyte; 5 mature sporophytes, meiosis in the
  capsule; 6 spores germinate; 7 protonema → new gametophytes). Fertilisation (stage 2 → 3) happens
  only if `water` = 1; otherwise the sperm stop at the edge of the dry soil and a message
  «لا تصل السابحات الذكرية إلى البويضة دون ماء أو رطوبة» appears (text object visible when
  `water == 0 && stage >= 2`). Ploidy readout `ploidy = (stage >= 2 && stage <= 5) ? 2 : 1`.
* **Sliders / toggles:** `stage` 1–7 (step 1) «المرحلة في الشكل (١١)»; toggle `water` «وجود الماء
  أو الرطوبة» (default 1); toggle `colorPloidy` «التلوين حسب العدد الكروموسومي» (when 0 use natural
  colours: green plant, brown sporophyte); `zoom` choice «النبات كاملاً» / «الأعضاء الجنسية مكبرة»
  (camera preset).
* **Readouts:** «عدد المجموعات الكروموسومية للتركيب الظاهر» = `ploidy` (n = 1, 2n = 2); «طول
  النبات المشيجي» = 2 (سم, fixed, from the book: «يصل طوله إلى ٢سم»).
* **Guided tour:**
  1. «النبات المشيجي (n)» — stage 1, highlight both shoots. Text: «ينمو نبات الفيوناريا رأسياً في
     الأماكن الرطبة الظليلة ويصل طوله إلى ٢سم، وتتكون الأعضاء الجنسية في نهاية الساق: الأنثريدة
     تنتج السابحات الذكرية، والأرشيجونة تنتج البويضة.»
  2. «الإخصاب يحتاج إلى الماء» — stage 2, toggle water off then on. Text: «تتحرك السابحات الذكرية في
     الماء أو الرطوبة لتصل إلى البويضة فتخصبها؛ فتتكون لاقحة (2N).»
  3. «النبات البوغي (2n) على النبات المشيجي» — stage 4→5, highlight seta and capsule. Text:
     «تنقسم اللاقحة انقساماً متساوياً فيتكون النبات البوغي: القدم والعنق والعلبة.»
  4. «الانقسام المنصف في العلبة» — stage 5→6, highlight the ring's «انقسام منصف» marker and the
     spores. Text: «تنقسم الخلايا المولدة للأبواغ انقساماً منصفاً فتعطي أبواغاً (n) تتحرر عند النضج.»
  5. «البروتونيما وتبادل الأجيال» — stage 7, highlight the protonema and the whole ring. Text:
     «ينبت البوغ إلى خيط أولي أخضر متفرع (بروتونيما) تنمو منه براعم الطور المشيجي الجديد. تعاقب
     الطورين المشيجي والبوغي يسمى تبادل الأجيال.»

---

## 3. `scenes/u3-double-fertilization.json` — تكوين الكيس الجنيني والإخصاب المضاعف

* **Lesson / page:** u3l3, PDF pages 71–73 (figs. 13–15; text on embryo sac p.72 and double
  fertilisation p.73). Placeholder after fig. 15 on p.73.
* **Why 3D/interactive:** counting nuclei through three mitoses, seeing which three megaspores
  degenerate, and following the two sperm nuclei to two different partners is hard on paper; a
  scrubbable timeline with live chromosome counts makes «٨ أنوية في ٧ خلايا» and 2n/3n obvious.
* **Objects:**
  * A pistil (left part of the scene): stigma (flattened sphere, yellow), style (`tube`, length 3,
    r 0.15, pale green, opacity 0.35), ovary (sphere r 1.1, opacity 0.25) containing one **ovule**
    (sphere r 0.6) with two integuments (`surface` shells, opacity 0.3) leaving a gap = the
    **micropyle** (label «فتحة النقير») pointing toward the style.
  * Inside the ovule the **embryo sac** (ellipsoid, opacity 0.2) whose content depends on `phase`:
    * phase 0–1: one orange megaspore mother cell (2n) with a nucleus;
    * phase 1–2: meiosis → 4 green cells in a row (n); the 3 nearest the micropyle shrink
      (`scale` → 0) — «تضمحل الثلاث الخلايا القريبة من النقير»;
    * phase 2–3: 1 nucleus → 2 nuclei moving to the poles;
    * phase 3–4: 2 → 4 → 8 nuclei (4 at each pole), drawn as green spheres;
    * phase 4–5: one nucleus from each pole moves to the centre (the **polar nuclei**), the other
      three at each pole get cell outlines: at the micropylar end the **egg cell** (larger) and two
      **synergids**; at the far end three **antipodal cells**.
  * A **pollen grain** (sphere r 0.12, yellow) landing on the stigma (phase 5), swelling
    (phase 5–6), and a **pollen tube** (`tube`, yellow, radius 0.04) whose path is a `curve` down the
    style into the ovary and through the micropyle; its drawn length = `clamp((phase-6)/2,0,1)` of the
    full path. The **tube nucleus** (grey dot) rides at the tip; the **generative nucleus** behind it
    splits into two **sperm nuclei** (green dots) at phase ≈ 6.5.
  * Fertilisation (phase 8–9): sperm 1 moves into the egg → the egg turns orange (zygote, 2n);
    sperm 2 moves to the centre → it merges with the two polar nuclei → one purple nucleus
    (primary endosperm nucleus, 3n). Phase 9–10: the zygote divides into a small embryo and the
    purple nucleus divides into many purple endosperm cells around it (seed formation, p.73–74).
  * Small chromosome icons (short `rod`s) next to selected nuclei, count = live readouts below.
* **Driving rules:** haploid number `nh` (slider); egg, synergids, antipodals, sperm, tube nucleus
  = `nh`; zygote = `2*nh`; central cell before fertilisation = 2 nuclei of `nh` each; primary
  endosperm nucleus = `3*nh`. Nuclei count in the sac: `phase<2: 1; 2–3: 2; 3–3.5: 4; ≥3.5: 8`.
  Cells in the mature sac = 7 (1 egg + 2 synergids + 3 antipodals + 1 central cell).
* **Sliders / toggles:** `phase` 0–10 (step 0.05) «مرحلة العملية» with autoplay (`time.loop` 20 s,
  phase = t/2); `nh` 2–20 (step 1, default 7) «عدد الكروموسومات في المشيج (n)»; toggle
  `nucleiOnly` «إظهار الأنوية فقط»; toggle `labels` «الأسماء».
* **Readouts:** «عدد الأنوية في الكيس الجنيني» (0 digits); «عدد الخلايا في الكيس الجنيني الناضج» = 7
  (shown from phase 5); «كروموسومات خلية البيضة» = `nh`; «كروموسومات اللاقحة» = `2*nh`;
  «كروموسومات نواة الأندوسبيرم الأولية» = `3*nh`.
* **Guided tour:**
  1. «الخلية البوغية الأنثوية الأم (2n)» — phase 0.5, highlight the ovule, micropyle, integuments
     (fig. 13). Text: «تتميز إحدى خلايا النيوسيلة لتكون الخلية البوغية الأنثوية الأم (2n).»
  2. «انقسام منصف ثم اضمحلال ثلاث خلايا» — phase 1.8. Text: «تنتج أربع خلايا بوغية (n)، وتضمحل
     الثلاث القريبة من النقير.»
  3. «ثمان أنوية في سبع خلايا» — phase 5, highlight egg, synergids, antipodals, polar nuclei
     (reproduces the book's fig. 14 numbers). Text: «ثلاثة انقسامات متساوية تعطي ثماني أنوية؛ تكون
     ضمن سبع خلايا: البيضة وخليتان مساعدتان وثلاث خلايا سمتية وخلية مركزية فيها النواتان القطبيتان.»
  4. «أنبوبة اللقاح» — phase 7, highlight the tube and its nuclei (fig. 15). Text: «تنمو أنبوبة اللقاح
     مخترقة الميسم والقلم والمبيض وتدخل عبر فتحة النقير، وتنقسم النواة المولدة إلى نواتين ذكريتين.»
  5. «الإخصاب المضاعف بالأرقام» — phase 9, nh = 7. Text: «إذا كان n = 7: تتحد نواة ذكرية (7) مع
     البيضة (7) فتتكون اللاقحة (14 = 2n)، وتتحد الأخرى (7) مع النواتين القطبيتين (7 + 7) فتتكون
     نواة الأندوسبيرم الأولية (21 = 3n). هذا هو الإخصاب المضاعف، من خواص النباتات مغطاة البذور.»

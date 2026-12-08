# Unit 7 — 3D scene proposals (QScene)

Four interactive scenes for «الإحصاء», one per lesson. Each has a `scene3d` placeholder block
(`origin: "added"`) at the end of the lesson text. Labels, readouts and the tour are in Arabic with
Arabic-Indic digits and the decimal comma «٫»; the symbols are the book's: `\bar{س}` for the mean, مجـ
for the sum, ك for frequencies, ن for the number of observations. Accent colour: the unit colour
`#A33F6B`. The scenes are flat charts standing on a table-top (camera in front, slight tilt allowed);
depth is used only for the bars (thin boxes) and the balance beam in scene 1.

---

## 1. `scenes/u7-mean-balance.json` — المتوسط الحسابي نقطة اتزان

* **Lesson / page:** u7l1, PDF page 119 (after example (٥) and the added note on grouped means).
* **What it shows:** a horizontal number line (beam, `rod`) from 18 to 44 with tick labels. Above each
  value of the factory data of example (٥) (٢٠ ، ٢٥ ، ٢٧ ، ٣٢ ، ٣٣ ، ٣٥ ، ٣٧ ، ٣٩ ، ٤٠) stands a stack of
  small cubes (one cube per worker, so the stacks are the frequencies ١ ، ١ ، ١ ، ٢ ، ٢ ، ٣ ، ٥ ، ٢ ، ٣). A
  triangular fulcrum (`cone`) under the beam sits at the mean `\bar{س}`; the beam stays level when the
  fulcrum is at the mean and tilts (rotation proportional to Σ(س − \bar{س})ك) when it is dragged away.
* **Rules:** `\bar{س} = مجـ(س × ك) ÷ مجـ ك`; tilt angle = k × مجـ(س − x_f)ك, clamped to ±15°.
  Grouped mode: the cubes slide to the class centres ٢٢٫٥ ، ٢٨٫٥ ، ٣٤٫٥ ، ٤٠٫٥ (classes of length ٦) and
  a second, ghost fulcrum shows the grouped mean.
* **Controls:** tap a stack to add / remove a cube (frequency ٠–٨); drag the fulcrum; toggle «بدون فئات /
  بفئات طولها ٦»; button «إعادة بيانات المثال ( ٥ )».
* **Readouts:** «مجـ ك = …»، «مجـ س ك = …»، «\bar{س} = …» (2 decimals), and in grouped mode «المتوسط من
  الفئات = …» beside the exact one.
* **Guided tour:**
  1. «البيانات»: the 20 workers of example (٥) as cubes.
  2. «المجموع ÷ العدد»: the readouts fill in: ٦٩٠ ÷ ٢٠ = ٣٤٫٥; the fulcrum moves to ٣٤٫٥ and the beam levels.
  3. «نقطة الاتزان»: drag the fulcrum to 30 — the beam tilts; back to ٣٤٫٥ — level again.
  4. «قيمة متطرفة»: add a cube at 44 and watch the mean move.
  5. «جدول الفئات»: cubes slide to the class centres; here both means are ٣٤٫٥, then the tour changes one
     value to show that the grouped mean is only an approximation.

## 2. `scenes/u7-mode-bars.json` — المنوال : العمود الأعلى

* **Lesson / page:** u7l2, PDF page 124 (after example (٥)).
* **What it shows:** a bar chart of a grouped table (six bars, `box`), the default data are example (٥):
  ٠ – ٥ ، ٦ – ١١ ، ١٢ – ١٧ ، ١٨ – ٢٣ ، ٢٤ – ٢٩ ، ٣٠ – ٣٥ with frequencies ٤ ، ٥ ، ٨ ، ٧ ، ٨ ، ٣. The highest
  bar(s) glow in the accent colour; a marker (`sphere` with a label) stands at the centre of each modal
  class.
* **Rules:** modal classes = classes whose frequency equals the maximum; if all frequencies are equal, no
  mode; mode = (lower + upper) ÷ ٢.
* **Controls:** drag the top of each bar (frequency ٠–١٢, step ١); preset buttons «مثال ( ٤ )»، «مثال ( ٥ )»،
  «التمرين [ ٢ – جـ ]» (all frequencies ٦).
* **Readouts:** «أكبر تكرار = …»، «الفئة المنوالية : …»، «المنوال = …» or «منوالان : … و …» or «عديم المنوال».
* **Guided tour:**
  1. «القيمة الأكثر تكراراً»: example (٤) — one modal class ٢٨ – ٣٦, mode ٣٢.
  2. «مركز الفئة»: the marker moves to the class centre.
  3. «منوالان»: example (٥) — two bars of height ٨, modes ١٤٫٥ and ٢٦٫٥.
  4. «عديم المنوال»: all bars equal.

## 3. `scenes/u7-cumulative-curves.json` — منحنيا التكرار المتجمع

* **Lesson / page:** u7l3, PDF page 128 (after the figures (٧ – ١) and (٧ – ٢) and the notes).
* **What it shows:** a grid board (horizontal axis «الدرجة» ٢٢ … ٣٠, vertical axis «التكرار المتجمع» ٠ … ٧٠)
  and, below it, the frequency table of example (١) (frequencies ١ ، ١ ، ٢ ، ٨ ، ٩ ، ١٥ ، ١٢ ، ١٠ ، ٤). Each
  frequency is a small column of cubes that "falls" onto the running total, building the ascending
  curve point by point (`plot` of the polyline); a second pass removes cubes from the total ٦٢ and draws
  the descending curve.
* **Rules:** ascending ص(س) = مجـ ك for values ≤ س; descending = مجـ ك for values ≥ س; the two
  polylines are drawn at the values themselves, as in the book's figures.
* **Controls:** buttons «الصاعد خطوة بخطوة»، «النازل خطوة بخطوة»، «الاثنان معاً»; a slider over the
  degrees that highlights one value and shows how many students scored «هذه الدرجة أو أقل» and «هذه الدرجة
  أو أكثر».
* **Readouts:** the running totals as a growing table row; at the selected degree: «التكرار المتجمع
  الصاعد = …»، «التكرار المتجمع النازل = …»، and their sum minus the frequency = ٦٢.
* **Guided tour:**
  1. «جدول التكرار»: the data of example (١).
  2. «التكرار المتجمع الصاعد»: 1, 2, 4, 12, … 62 — the curve of figure (٧ – ١).
  3. «التكرار المتجمع النازل»: 62, 61, 60, 58, … 4 — the curve of figure (٧ – ٢).
  4. «على رسم واحد»: both curves together; they cross near the middle of the data (link to lesson 4).

## 4. `scenes/u7-median-grouped.json` — الوسيط في جدول تكراري

* **Lesson / page:** u7l4, PDF page 138 (after example (٤) and figure (٧ – ٣)).
* **What it shows:** the classes of example (٣) (٣ – ٧ ، ٨ – ١٢ ، ١٣ – ١٧ ، ١٨ – ٢٢ ، ٢٣ – ٢٧; frequencies
  ٢ ، ٣ ، ١٠ ، ٥ ، ٤) as a row of adjacent blocks on a number line with the real limits ٢٫٥ ، ٧٫٥ ، ١٢٫٥ …
  ٢٧٫٥; each block is split into its observations (thin slices, evenly spread inside the class). A pointer
  walks along the slices to the order of the median ن ÷ ٢ = ١٢. Above, the two cumulative curves drawn at
  the real limits cross exactly over the median, with the perpendicular to the axis.
* **Rules:** الوسيط = أ + ((ن ÷ ٢ − ك١) ÷ ك٢) × ل, and الوسيط = ب − ((ن ÷ ٢ − ك٣) ÷ ك٢) × ل; the scene shows
  that both give the same point. Ungrouped data (example (١)): the sorted values in a row, odd n → the
  middle value, even n → the mean of the two middle values.
* **Controls:** frequency sliders for each class; toggle «صاعد / نازل»; toggle «بيانات غير مبوبة» with
  the data of example (١ – أ) and (١ – ب); a button «أضف قيمة متطرفة» that adds 100 to ungrouped data and
  shows the median barely move while the mean jumps.
* **Readouts:** «ن = …»، «ترتيب الوسيط = …»، «الفئة الوسيطية : …»، «أ = …، ك١ = …، ك٢ = …، ل = …»، the
  substituted formula and «الوسيط = …» (2 decimals).
* **Guided tour:**
  1. «القيمة الوسطى»: example (١ – أ) sorted — ٧٨ in the middle; (١ – ب) — the mean of ٣٠ and ٣٢.
  2. «ترتيب الوسيط»: example (٣) — ن ÷ ٢ = ١٢ falls in the class ١٣ – ١٧.
  3. «داخل الفئة الوسيطية»: 12 − 5 = 7 of the 10 observations → 7 ÷ 10 of the length 5 → ١٢٫٥ + ٣٫٥ = ١٦.
  4. «من الطرف الأعلى»: ١٧٫٥ − (١٢ − ٩) ÷ ١٠ × ٥ = ١٦ — the same point.
  5. «بيانياً»: the two curves cross above ١٦; the perpendicular meets the axis at the median.

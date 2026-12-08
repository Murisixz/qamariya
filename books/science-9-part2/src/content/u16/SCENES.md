# الوحدة السادسة عشرة «الوراثة في الكائنات الحية» — مقترحات المشاهد ثلاثية الأبعاد

## 1. `scenes/u16-mendel-cross.json` — تجربة مندل: لون أزهار البازلاء
* Lesson **u16l1**, page **140** (الأشكال ٣ و٤).
* **Shows:** a greenhouse bench with pea plants (`cylinder` stems, `sphere` leaves, flowers as small `cone`/petal groups coloured purple or white). Each plant has a "genotype badge" (`text`: PP, Pp, pp) and a zoom bubble showing one pair of homologous chromosomes (`capsule`s) with the flower-colour locus marked (red band = P, pale band = p), as in شكل (٣). Gametes (pollen grains, ovules) appear as small `sphere`s carrying one chromosome each. A Punnett square board (`box` grid with `text`).
* **Rule:** parental cross PP × pp → all F1 Pp (purple; P dominant). F1 × F1: each parent gives P or p with probability ½; offspring genotype by random draw; phenotype purple if at least one P. Counter over N offspring converges to 3 : 1 (and 1 : 2 : 1 genotypes). Optional test cross with pp.
* **Controls:** buttons «زاوج الأبوين», «زاوج أفراد الجيل الأول», «تلقيح اختباري مع pp»; slider «عدد النباتات الناتجة» 4–400; toggle «أظهر الكروموسومات».
* **Readouts:** «عدد البنفسجية», «عدد البيضاء», «النسبة», «التراكيب الوراثية PP / Pp / pp».
* **Tour:** 1) the two parents and their chromosome pairs; 2) cross them: every F1 flower is purple — the dominant trait; 3) zoom into an F1 plant: one P and one p; 4) cross F1 × F1 with 4 offspring, then 400 — the ratio approaches 3 purple : 1 white; 5) fill the Punnett square; 6) test-cross a purple plant to find whether it is PP or Pp.

## 2. `scenes/u16-meiosis.json` — الانقسام الاختزالي خطوة بخطوة
* Lesson **u16l1**, page **142** (الشكلان ٥ أ و٥ ب).
* **Shows:** an animal cell (`sphere`, translucent) with nucleus, two centrosome pairs, and **two pairs of homologous chromosomes** (4 chromosomes; maternal copies red, paternal copies blue, each as two sister chromatids joined at a centromere — two `capsule`s + `sphere`). Spindle fibres as thin `tube`s. Stage title bar matching the book's labels.
* **Rule:** state machine: الطور البيني (DNA replicated, chromatin) → التمهيدي ١ (condensation, homologs pair into tetrads, **crossing over**: swap a terminal segment between non-sister chromatids, colours mix) → الاستوائي ١ (tetrads on the equator) → الانفصالي ١ (homologs to opposite poles) → النهائي ١ (2 cells, 2 chromosomes each, still double) → التمهيدي ٢ → الاستوائي ٢ → الانفصالي ٢ (sister chromatids separate) → النهائي ٢ (4 haploid cells, 2 chromosomes each). Option: nondisjunction toggle (links to scene 4).
* **Controls:** «التالي / السابق», «تشغيل»; toggle «التصالب»; toggle «أظهر ألوان الأب والأم»; speed slider.
* **Readouts:** «الطور», «عدد الخلايا», «عدد الكروموسومات في كل خلية», «عدد الكروماتيدات في كل كروموسوم».
* **Tour:** 1) interphase; 2) prophase I: count 4 chromosomes, see tetrads and crossing over (the book's question); 3) metaphase I and anaphase I: whole homologs separate; 4) telophase I: 2 cells; 5) meiosis II: sister chromatids separate; 6) telophase II: 4 cells, 2 chromosomes each — the number is halved; 7) compare the 4 cells: crossing over made them all different.

## 3. `scenes/u16-dna-double-helix.json` — جزيء DNA: الحلزون المزدوج
* Lesson **u16l1**, page **142** (الشكل ٦).
* **Shows:** a 3D double helix of ~20 base pairs: sugar (pentagon `cylinder` labelled S) and phosphate (`sphere` labelled P) alternating along two antiparallel backbones (light and dark blue as in شكل ٦); bases as coloured slabs (`box`) — A green, T red, C yellow, G blue — joined by dotted hydrogen-bond lines (2 for A–T, 3 for C–G). Zoom-out path: DNA → coiled around proteins → chromosome (`capsule`) → nucleus → cell.
* **Rule:** B-DNA geometry: 10 base pairs per turn, rise 0.34 nm, radius 1 nm; complementary pairing A–T, C–G enforced. "Unzip" animation separates the strands from one end; a "gene" segment is highlighted as a stretch of base pairs.
* **Controls:** drag to rotate; button «افتح الحلزون»; slider «التكبير» (molecule → chromosome → cell); click a base to see its partner; toggle «أظهر الجين».
* **Readouts:** «عدد أزواج القواعد», «الزوج المحدد: A–T / C–G», «طول الجزء (نانومتر)».
* **Tour:** 1) the twisted ladder; 2) the sides: S–P–S–P backbone; 3) the rungs: A always with T, C always with G; 4) unzip and see the complementary strands; 5) highlight a gene — a segment of DNA; 6) zoom out to the chromosome and the nucleus — «التركيب الدقيق للكروموسومات».

## 4. `scenes/u16-nondisjunction.json` — عدم الانفصال وظاهرة باتو
* Lesson **u16l3**, page **148** (الشكل ٢ وشرح الدرس؛ ويرتبط بظاهرة داون في الدرس الرابع).
* **Shows:** left: a karyotype board (23 pairs of `capsule` chromosomes sorted by size as in شكل ٢, with X/Y). Right: a germ cell undergoing meiosis where only chromosome 13 (highlighted) is tracked; then fertilisation of the resulting gamete with a normal gamete; the zygote's karyotype updates.
* **Rule:** normal meiosis: each gamete gets one 13 → zygote 46, two 13s. With nondisjunction at anaphase I (or II): gametes get 2 or 0 copies → 24 or 22 chromosomes; fertilisation with a normal 23 → 47 (trisomy 13, Patau) or 45 (monosomy, usually not viable). Same mechanism selectable for chromosome 21 (Down syndrome). Probability slider for maternal age (illustrative).
* **Controls:** choice «الكروموسوم المتتبع: ١٣ / ٢١»; toggle «عدم الانفصال في الطور الانفصالي ١ / ٢ / لا»; choice «المشيج غير الطبيعي من الأب / الأم»; button «أخصب».
* **Readouts:** «عدد الكروموسومات في المشيج», «عدد الكروموسومات في البويضة المخصبة», «عدد نسخ الكروموسوم المتتبع», «الحالة: طبيعي / باتو / داون».
* **Tour:** 1) the normal male karyotype: 22 pairs + XY = 46; 2) normal meiosis: each gamete 23; 3) switch on nondisjunction of 13: gametes with 24 and 22; 4) fertilise the 24-gamete: 23 + 24 = 47 → Patau; 5) switch to chromosome 21 → Down syndrome; 6) note: this happens without any relation between the parents — it is a sudden mutation.

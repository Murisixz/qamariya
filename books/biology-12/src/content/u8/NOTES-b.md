# Unit 8 «تاريخ الأرض» — part B extraction notes (PDF pages 203–221)

Part B covers lessons u8l4–u8l6 (PDF 203–215, printed 207–219), the unit review «تقويم الوحدة»
(PDF 216–218, printed 220–222) and the book glossary «المصطلحات» (PDF 219–220, printed 223–224).
PDF 221 is the back cover (no content). `unit.json` and u8l1–u8l3 belong to part A and were not
touched.

## Lessons

| Lesson | Title | PDF pages | Blocks | Figures | Book Qs | Added Qs |
|---|---|---|---|---|---|---|
| u8l4 | التقسيم الحديث للسجل الجيولوجي | 203–205 | 13 | 0 (+ table 2) | 6 | 10 |
| u8l5 | نبذة عن تاريخ الأرض | 205–209 | 43 | 9 (figs 28–36) | 0 | 10 |
| u8l6 | جيولوجيا الجمهورية اليمنية | 210–215 | 35 | 2 (figs 37–38) | 1 | 10 |
| review.json | تقويم الوحدة | 216–218 | — | 1 (section خامساً) | 39 | — |
| glossary.json | المصطلحات | 219–220 | — | — | — | 71 terms |

Totals: 91 top-level blocks, 11 lesson figures + 1 review figure, 1 table, 3 `scene3d`
placeholders, 46 book questions (7 in lessons + 39 in the review), 30 added questions.

* **Lesson boundary u8l4 / u8l5.** The stub gave u8l4 = 203–204 and u8l5 = 205–209. The top of
  PDF 205 carries the section «السلم الزمني للسجل الجيولوجي» (one paragraph on how the time scale
  was built), and only then the pink lesson box «نبذة عن تاريخ الأرض». That section concludes the
  «التقسيم الحديث» topic, so it is the last part of **u8l4**, whose `pages` are now `[203, 205]`;
  u8l5 keeps `[205, 209]`. The lesson list and ids are unchanged.
* Each lesson starts with a level-2 heading repeating the printed lesson title (the book prints
  «جيولوجية الجمهورية اليمنية»; the stub title «جيولوجيا …» was kept as the lesson `title`).
* `titleEn` and `keyTerms` of the three lessons are mine (the book prints no English lesson titles).
* The six in-text questions under table (2) (PDF 203) are kept in the text as a bullet list and are
  also the book questions u8l4-q01…q06. The prompt under fig. 38 («…فماذا ترى؟», PDF 210) is kept in
  the text and is u8l6-q01. u8l5 has no printed questions.

## Table (2) (PDF 204)

Converted to a `table` with columns دهر / حقبة / عصر / حين / أهم أنواع الحياة / السلم الزمني.
The printed table has merged cells (eon, era, period, and the Quaternary «٢ / عصر الإنسان» spanning
Recent + Pleistocene); in the `table` the merged value is written in the first row of its group and
the following rows are left empty. An added `tip` callout explains this and that each number is the
**start** of the unit in millions of years. «(Carboni Ferous)» is printed split; written
«(Carboniferous)». The epoch names keep the table's spellings (بليستوسين، اليجوسين، ايوسين، باليوسين).

## Typos corrected silently (obvious)

* PDF 205 heading «حقبة الحياة القديمة (Paleozoic **Eon**)» → «(Paleozoic Era)» (the book uses Era
  everywhere else).
* PDF 206 caption «أحفورة **ترابلوبيت**» → «ترايلوبيت»; text «الراسقدميات» → «الرأسقدميات» (as on PDF 208).
* PDF 212 «ترسبت فيها **راوسب**» → «رواسب».
* Review: أولاً-٣ (جـ) «مليون **نسمة**» → «سنة»; رابعاً-٤ «طبقات **سمكية**» → «سميكة» (also said in the
  explanation).

Kept as printed (not obviously typos): fig. 28 caption «…اللافقاريات **والقدميات** ذات الصدفة
المستقيمة…» (probably «الرأسقدميات»); «والجابروليت» (PDF 211); «الجوارسي» in the lessons and table
vs «الجوراسي» in PDF 212 and the review; heading «٤– حقبة الحياة الحديثة (Cenozoic):» without "Era";
«وانتهى بداية عصر الكمبري» (missing «في»).

## Book errors → added `note` callouts (origin: added)

1. PDF 206: brachiopods «المسرجيات» are listed as the first molluscs, appearing at the end of the
   Ordovician. Brachiopods are a separate phylum (not molluscs) and appear in the Cambrian.
2. PDF 208: the ichthyosaur «أكتيوصور» (marine) and pterodactyl «تيروداكتيل» (flying) are listed
   among the dinosaurs; they are Mesozoic reptiles but not dinosaurs.
3. PDF 209: the extinction of the giant reptiles is attributed only to «كثرة الزلازل والبراكين»;
   a note gives the current view (asteroid impact plus large-scale volcanism at the end of the
   Cretaceous).
4. PDF 209: Archaeopteryx is dated to the «الجوارسي الأسفل»; it is Late (Upper) Jurassic (~150 Ma).
5. PDF 212: «والرخويات (الفورا منيفرا)» — foraminifera are single-celled protists, not molluscs.
6. PDF 213: the Tertiary is dated «(٦٥ – ٧ مليون سنة)», which contradicts table (2) and the book's
   own «عصر الرباعي (منذ ٢ مليون سنة إلى اليوم)»; the note says it should be 65–2 (7 Ma is the start
   of the Pliocene).

Minor points not annotated: placoderms are described as small freshwater fish (some were large and
marine); "fungi" as late-Precambrian multicellular fossils.

## Figures

All figures use the auto-detected boxes except **fig. 28** (PDF 206): the box `p206-1` plus the
3-pt build padding reaches into the caption line, so it is a manual crop
`crop:206:0.187,0.323,0.610,0.482` (checked by rendering). Fig. 29 (`p206-2`) includes the
unlabelled spindle (range) diagram beside the trilobite photo, described in `alt`. Fig. 38
(`p210-3`) includes the printed source line, also given as `credit`. The review figure
(`p218-1`, section خامساً) is attached as `image` to u8-r22a…d. The false-positive boxes on the pink
lesson-title panels (`p205-1`, `p210-1`) are not used.

## Review (review.json, 39 questions)

أولاً → u8-r01…r10 (`mcq`; `shuffle: false` where a choice refers to other letters, e.g. «(ب، جـ)
معاً», and for the ordered numeric choices of r03/r05). ثانياً → r11–r15 (`open`). ثالثاً → r16a–g
(definitions), r17, r18a–d, r19a (`open`) + r19b (`order`), r20 (`numeric`). رابعاً → r21a–e.
خامساً → r22a (`open`), r22b/r22c (two-choice `mcq`), r22d (`order`). Every question has a
`lesson` tag (u8l1–u8l5; the r22 figure questions are tied to u8l2, where part A placed the
superposition and cross-cutting principles). Answers are based on part A's pages (PDF 184–202),
read for this purpose.

Answers with an assumption or a judgment:

* **r02** — The book's answer is (أ) «قبل اكتشاف ظاهرة النشاط الإشعاعي». Choice (جـ) «في القرن السابع
  عشر» is also historically defensible (Steno, 1669) but the book never mentions it; (د) is wrong
  because it includes (ب).
* **r04** — «تحفر الخشب» answered (أ) الإحلال, as the book names wood petrification under
  replacement (silica replacing cellulose, PDF 189). In reality petrified wood often forms by
  permineralization and replacement together, so (د) could be argued.
* **r19a/r19b** — The book does not state when mammals first appeared (only that they increased at the
  end of the Mesozoic) and puts both graptolites (index for Ordovician–Silurian) and the first fish
  (Ordovician) in the same span. The `order` answer uses the earliest known fossils: prokaryotes →
  trilobites → graptolites → fish → dinosaurs → mammals → Archaeopteryx → flowering plants; this is
  explained in the question.
* **r20** — 1 kg C-14 giving 750 g N-14 leaves 250 g = ¼ → 2 half-lives → 2 × 5730 = 11 460 years
  (checked in Python). Note that part A's PDF 202 states a C-14 half-life of «حوالي (٦٠) ألف سنة»,
  which contradicts this question (5730 years); part A should handle that.
* **r22** — Reading of the figure (zoomed at 300 dpi): fault س cuts layers ١، ٢، ٤ and stops at the
  wavy surface ص (top of ٤); the intrusion ٣ cuts layers ١–٧ and the fault. Hence order
  ١ → ٢ → ٤ → fault س → unconformity ص → ٥ → ٦ → ٧ → intrusion ٣; ص is younger than س; س is older
  than ٥; oldest = ١, youngest = ٣.

## Glossary (glossary.json, 71 entries)

One entry per term of «المصطلحات», in the book's reading order (PDF 219 right column, then left
column, then PDF 220). No definitions are printed, so entries have `term`, `en`, `page` and, where the
term is clearly taught in one lesson of the unit, `lesson` (64 of 71). English read from
`figures.json`, with these corrections of printed misspellings:
Archeopteryx → Archaeopteryx; Archeozoic **Ena** → Archeozoic Era; Foramirufera → Foraminifera;
Molluses → Molluscs; Palecypods → Pelecypods; Petrifiedwood → Petrified Wood; Tyranosaur →
Tyrannosaur; Radioactivity Decay → Radioactive Decay; «Half- Life», «Rock- Time Units» spacing fixed.
Two pairing errors:
* «تفحم (Carboniferous)» — تفحم is carbonization (the book's own lesson text, PDF 190, prints
  «التفحم (Carbonization)»), so `en` is "Carbonization". (The Carboniferous period has no separate
  entry.)
* «حين **البليوسين** (Paleocene)» on PDF 220 — the Arabic is the Pliocene, which has its own entry
  further down; the term was written «حين الباليوسين» as in table (2).

## Validation

`python3 tools/qbook.py validate books/biology-12/src --source --partial` → 0 errors; the only
warnings from these files are the three "scene not written yet" placeholders
(`u8-geologic-time-column`, `u8-earth-history-clock`, `u8-red-sea-rift`).

## Verification

Independent check of part B (PDF 203–221): `l4.json`, `l5.json`, `l6.json`, `review.json`,
`glossary.json`, `SCENES-b.md`.

**What was checked**

* Every page image 203–221 read next to the files; a word-level diff of each page's OCR against the
  file text (normalised Arabic) to catch dropped or changed words; 300 dpi crops where unclear
  (PDF 211 «الجابروليت», PDF 212 Jurassic spellings, PDF 213 «الإجنمبريت», the legend of fig. 38,
  the review figure on PDF 218). Nothing missing: all paragraphs, headings, lists, table (2) (every
  cell and number), 11 lesson figures with captions, and all 46 printed questions (6 + 1 in the
  lessons, 39 in the review) are present in book order with `page` and `source.ref`.
* Table (2) cell by cell against PDF 204, including all 18 start ages.
* All 12 figure references rendered with the build padding and inspected: every crop shows the whole
  figure with its labels and no caption or body text (the manual crop for fig. 28 is correct; the
  auto box `p206-1` would include the two-line caption).
* All 76 answers recomputed or re-derived (46 book + 30 added): era lengths 325/180/65, 4600 − 570 =
  4030 (87.6 %), 144 − 65 = 79, 325 ÷ 65 = 5, C-14: log₂(1000/250) = 2 half-lives → 11 460 years;
  mcq keys, true/false values and corrections, fill accept lists, match/order keys; the r22 figure
  re-read at 250–300 dpi (fault س cuts ١، ٢، ٤ and is truncated by ص; intrusion ٣ cuts ١–٧ and the
  fault) — r22a–d confirmed. The definitions and explanations in the review were checked against
  part A's lesson text (u8l1–u8l3).
* Scene proposals: all clock times, percentages and the rift width (1.5 cm/yr × 20 Ma = 300 km)
  recomputed; placeholders sit next to the content they explain.
* No QMath relation/arrow notation occurs in these files except `$O_{2}$` and a `\frac` in r20.

**Corrections**

1. Transcription, PDF 212 (u8l6): «(الجوراسي المبكر)» → «(الجوارسي المبكر)» as printed (the book
   spells it «الجوارسي» in this one place on the page and «الجوراسي» in the next sentences).
2. Answers, review r19b (PDF 217): was an auto-graded `order` question whose key fixed an order the
   book does not determine (the book puts graptolites and the first fish both in the Ordovician and
   never says when mammals appeared; scientifically the oldest fish fossils, Early Cambrian, even
   predate the oldest graptolites, so the previous explanation's "earliest known fossils" claim was
   wrong). Converted to `open` (same id) with the book-based order and an explanation of which
   variations are acceptable.
3. Answers, review r20 (PDF 217): `tolerance: 0.01` (accepted 11 346–11 574) → `absTolerance: 0.5`,
   as SPEC §7 asks for exact years.
4. Answers, review r18d: explanation now adds the scientific note (consistent with part A's note on
   PDF 191) that a cast filling an external mould copies the outer shape; the model answer still
   follows the book's wording.
5. Added questions, u8l4-g06: `tolerance: 0.01` → `absTolerance: 0.5` (integer result 79).
6. Added questions, u8l4-g10: second-blank accept list extended with «إشعاعية/الاشعاعية» spellings.
7. Added questions, u8l5-g08: the correction said gymnosperms "appeared in the Mesozoic"; rewritten so
   it is true both by the book and scientifically (they formed dense forests in the Mesozoic, the book
   placing their appearance in the early Triassic; they did not first appear in the Cenozoic).
8. Added questions, u8l6-g04 (order): two items had overlapping date ranges (white sandstone
   «الأردوفيشي – البرمي» vs late-Permian shale; Trap volcanics «الأوليجوسين – الميوسين» vs Early–Middle
   Miocene rifting). Items reworded to the book's own sequencing cues («أقدم الرواسب» resting directly
   on the basement; arching with the Trap eruptions, «تلا حركة التقوس» the faulting and rifting) and the
   explanation rewritten, so the order has one defensible answer.

No changes were needed to the glossary (71 entries match PDF 219–220 in order; the English fixes and
the two pairing fixes listed above are correct), to the figures, or to `SCENES-b.md`.

**Still uncertain / for others**

* Part A's PDF 202 «نصف العمر للكربون … (٦٠) ألف سنة»: part A has already added a note in u8l3 giving
  5730 years, so the contradiction with r20 is handled.
* r02 (book answer أ) and r04 (الإحلال for wood) remain judgment calls as described above; both follow
  the book's own text.
* The u8l4/u8l5 boundary on PDF 205 (section «السلم الزمني للسجل الجيولوجي» in u8l4) was kept; it is
  a reasonable reading of the page layout (the pink lesson box comes after that section).

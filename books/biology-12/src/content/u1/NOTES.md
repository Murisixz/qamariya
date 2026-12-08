# Unit 1 «الجهاز العصبي» — extraction notes

Book: biology-12 (Grade 12 biology, Yemen). Unit PDF pages 4–35 (printed 8–39; printed = PDF + 4).
Page numbers below are **PDF** page indices unless "printed" is written.

## Files written

| File | Content |
|---|---|
| `unit.json` | titleEn, 8 objectives (verbatim, p4), opener image, `image` field; lesson includes / questions path kept |
| `l1.json` … `l5.json` | the five lessons |
| `review.json` | «تقويم الوحدة» (p33–35), 36 questions |
| `SCENES.md` | 5 scene proposals (placeholders inserted in l2 ×3, l3, l5) |

## Lessons

| id | title | PDF pages | blocks | figures | tables | book Q | added Q |
|---|---|---|---|---|---|---|---|
| u1l1 | الجهاز العصبي في الكائن الحي | 5–10 | 51 | 5 (figs 1–5) | 2 | 12 | 10 |
| u1l2 | أنواع الألياف العصبية | 10–21 | 98 | 11 (figs 6–16) | 1 | 22 | 10 |
| u1l3 | أعضاء الحس: المستقبلات الضوئية | 22–25 | 34 | 3 (figs 17–19) | 0 | 7 | 8 |
| u1l4 | المستقبلات الكيميائية | 26–28 | 21 | 1 (fig 20) | 0 | 8 | 8 |
| u1l5 | المستقبلات الآلية | 28–32 | 39 | 4 (figs 21–24) | 0 | 12 | 8 |
| review | تقويم الوحدة | 33–35 | – | 2 question figures | – | 36 | – |

Totals: 243 lesson blocks (after verification) + 1 unit opener block; 24 numbered book figures + the unit opener picture
+ 2 review figures (Q6, Q8) = 27 distinct figure crops; 61 in-lesson book questions + 36 review
questions = 97 book questions; 44 added (generated) questions.

**Page ranges differ slightly from the task list (content-driven, no merge/split):**
* u1l1 ends on p10 (not p9): table 2 «أنواع خلايا الغراء العصبي» at the top of p10 belongs to the
  neuroglia section of l1. u1l2 starts on p10 with the heading «أنواع الألياف العصبية».
* u1l4 ends on p28 (not p27): the section «العلاقة بين حاسة الشم، وحاسة التذوق» (top of p28) belongs to
  the chemoreceptors. u1l5 starts on p28 with «ثالثاً: المستقبلات الآلية».
* So pages 10 and 28 are shared by two lessons; every block carries its own `page`.
* The lesson titles of l1 and l2 are task-defined divisions; in the book «أنواع الألياف العصبية» is a
  sub-heading, not a lesson banner. titleEn values of l1 ("The Nervous System in Living Organisms")
  and l2 ("Types of Nerve Fibers") are my translations (not printed); l3–l5 and the unit use the
  printed English ("Photoreceptors", "Chemoreceptors", "Mechanoreceptors", "Nervous System"; l3 adds
  "Sense Organs:").

## Transcription decisions

* Lists that run across a page break (the synapse changes ١–٤ p14–15, meninges أ/ب/جـ p16–17, the
  cranial/spinal nerve items p20, sympathetic/parasympathetic p20–21, ear parts p29, balance organs
  p31) are written as paragraphs that keep the printed numbers, so each block has one page. Lists on one
  page are `list` blocks.
* Paragraphs that continue onto the next page are kept whole on the page where they start.
* In-text guiding questions («– … ؟») are kept in the text as paragraphs / bullet lists **and** turned
  into book questions with model answers. «قضية للبحث» boxes → `callout` (think) + open question.
  «النشاط (n)» boxes → `activity` blocks.
* Ion symbols are written as inline math (`$Na^{+}$`, `$K^{+}$`, `$Ca^{+2}$`); image `alt` texts use
  plain Unicode (Na⁺, K⁺, Ca²⁺).
* Table header order follows RTL (header[0] = rightmost printed column).
* Obvious typos corrected silently in the transcription: «تمتلأن»→«تمتلئان», «وتتمير»→«وتتميز»,
  «التغييرات»→«التغيرات» (table 3 header), «تسألت»→«تساءلت», «يندمجا الجذران»→«يندمج الجذران»,
  «كالبراميسوم»→«كالبراميسيوم», «الدبقيه»→«الدبقية», «اولا»→«أولاً», «الأهتزازات»→«الاهتزازات»,
  «توثر»→«تؤثر», «عندالسير»→«عند السير», «إنتفاخات»→«انتفاخات», «مملؤين»→«مملوءين»,
  «الأحساس»→«الإحساس», «انواع»→«أنواع», «ليفه»→«ليفة», «Ruffinis»→«Ruffini's». Other spellings
  (e.g. «إستجابة», «إرتباط», «ثلاثة طبقات», «جلاتينية») are kept as printed.
* The OCR of this book is poor; all text was transcribed from / checked against the 150-dpi page
  images. No passage was illegible.

## Figures

* Unit opener: `crop:4:0.234,0.257,0.764,0.562` (the auto-detected `fig:p004-1` is the title banner).
  It has no printed caption, so the opener image block has only `alt`.
* Crops used instead of auto boxes: fig 3 `crop:7:0.190,0.225,0.543,0.367`, fig 5
  `crop:9:0.188,0.338,0.534,0.661`, fig 6 `crop:11:0.188,0.147,0.487,0.424`, fig 7
  `crop:11:0.188,0.5641,0.536,0.737`, fig 9 `crop:13:0.186,0.436,0.548,0.7855`, fig 21
  `crop:28:0.185,0.573,0.600,0.810` (the auto box cut off the label «اوستاكيوس»), fig 23
  `crop:30:0.185,0.4275,0.8065,0.8035` (figs 3, 5, 6, 7 and 23 were changed during verification, see
  below).
* Captions printed **inside** the figure frame, therefore unavoidably visible in the crop too:
  fig 8 (`fig:p012-1`), fig 17 (`fig:p022-2`), fig 20 (`fig:p026-2`, caption box in the top-left
  corner).
* False-positive detections in figures.json that are not figures: p004-1 (banner), p005-1, p016-1,
  p022-1, p026-1, p028-1 (lesson heading banners).
* All other figures use the auto boxes (`fig:pPPP-K`). Every crop was rendered and checked.

## Errors in the book and how they were handled

Added `callout` (variant note, title «توضيح علمي», `origin: "added"`) right after the passage; the
book text itself is unchanged:
1. p13, table 3: «يؤدي إلى توقف مضخة صوديوم – بوتاسيوم» — the pump does not stop; Na⁺ influx through
   voltage-gated channels simply outruns it. (Answer u1l2-q06 says "حسب الكتاب".)
2. p18: «النخاع المستطيل، أو ساق الدماغ (Brain Stem)» — the brainstem is midbrain + pons + medulla
   (as the book's own fig 13 shows); the medulla is only part of it.
3. p23: «وتمتد المشيمية أمام القرنية مكونة القزحية» — the iris lies behind the cornea.
4. p25: rods «مما يسبب نشوء جهد فعل» — photoreceptors give graded (hyperpolarizing) potentials;
   action potentials start in the ganglion cells. (Answer u1l3-q05 says "حسب الكتاب".)
5. p27: «أربع مناطق متخصصة» (tongue map) — all regions sense all tastes; umami is a fifth taste. The
   book question asking for the regions is answered from the book's figure, with the caveat.
6. p32: heat and pain receptors listed as mechanoreceptors, Ruffini endings as heat receptors — modern
   physiology: thermoreceptors / nociceptors (mostly free nerve endings); Ruffini endings are stretch
   mechanoreceptors.
7. p10, table 2 (added during verification): myelin «…وتفرعاتها الشجرية» covers axons only, and
   astrocytes do not «make» neurotransmitters (they regulate and take them up). Review answer u1-r04a
   still follows the book, with a scientific remark.
8. p20 (added during verification): sympathetic «ارتخاء الحويصلات الهوائية» — alveoli have no
   muscle; it is the bronchioles (الشعيبات الهوائية) that relax and widen.

Noted here only (no callout):
* p11: «لحيوان الحبار (Sepia)» — Sepia is the cuttlefish; the classic giant-axon experiments used the
  squid (Loligo). Kept as printed.
* p20: the autonomic system is presented as a third system beside the peripheral one; most references
  treat it as part of the peripheral system. Kept (u1l2-q11 answers "حسب الكتاب").
* p24: «حوالى مائة مليون» rods and «خمسة ملايين» cones per eye — usual modern values are ≈120 million
  and ≈6 million. The book values are used everywhere (u1l3-g04, scene 4).
* p30: «…إدراكها وتمييزها. شكل (٢٣).» after the hearing steps refers to fig 23 (balance); fig 22
  (cochlea) is meant. Kept as printed.

## Answers that rest on an assumption

* Review Q6 (figure p34, labels by arrow): 1 = غشاء الطبلة (the arrow from the lower right runs along
  the Eustachian tube but its head ends at the end of the ear canal; «قناة استاكيوس» is mentioned as an
  acceptable alternative in the explanation), 2 = القناة السمعية الخارجية, 3 = القنوات الهلالية,
  4 = طرف اللسان (الحلو), 5 = جانب اللسان الأمامي (المالح) — following the book's tongue map,
  6 = الشبكية (inner yellow layer continuous with the optic nerve), 7 = العصب البصري, 8 = البشرة,
  9 = مستقبل حسي في الأدمة (alternative: الأدمة); أ = العدسة, ب = القوقعة.
* Review Q8 (three neurons, p35): أ = حركية (myelinated, many dendrites), ب = حسية (looks like a cone
  photoreceptor), جـ = بينية (non-myelinated); direction ب → جـ → أ. Part 3 = عقدة رانفييه (arrow at the
  gap between myelin segments; «الغمد الميليني» accepted), 5 = المحور (its branching end).
* Review Q9 («ارسم») is an open question whose model answer lists the labels and shows the book figure.
* Research questions («قضية للبحث»: drugs, arthropod nervous system, colour blindness, hearing range of
  pets, a sense-organ disease) have model answers from general biology; hearing-range figures are
  approximate and vary between sources (stated in the explanation).
* Questions that the book text answers only partly were completed from general knowledge and the
  explanation says so: u1l2-q12, q15, q20 (extra examples), q21, q22; u1l4-q03, q06, q08; u1l5-q01
  (sound in air — physics), q09, q10; review r01a, r01f, r02a, r02c.

## Added questions (44)

6–10 per lesson, mixed types: mcq 13, truefalse 10, fill 6, match 7, order 3, numeric 4, open 1.
Numeric ones use book values: resting potential −70 mV; change −70 → +30 = 100 mV; 120 ÷ 2.3 ≈ 52.2;
rods ÷ cones = 100 M ÷ 5 M = 20.

## Scenes

5 proposals in `SCENES.md`: `u1-action-potential` (l2 p13), `u1-impulse-conduction` (l2 p14),
`u1-synapse` (l2 p15), `u1-eye-vision` (l3 p24), `u1-ear-hearing` (l5 p30). The scene files themselves
are not written (validator warns "scene not written yet", expected in partial mode).

## Not done / limitations

* No scene JSON files (by design: a separate team builds them).
* Figure labels are described in `alt` texts but not transcribed as separate text blocks.
* Validation: `python3 tools/qbook.py validate books/biology-12/src --source --partial` → 0 errors;
  the only warnings from this unit are the 5 "scene not written yet" placeholders.

## Verification

Independent check of the whole unit (PDF 4–35) by a second agent, following `books/VERIFY_BRIEF.md`.

**What was checked**

* Every page image (PDF 4–35, 150 dpi) was compared with the blocks of `unit.json`, `l1`–`l5` and
  `review.json`, paragraph by paragraph, list item by list item and table cell by table cell, with
  300/600-dpi crops where a detail was unclear (p31 wording, review Q6 arrows 1, 6 and 9, review Q8
  arrow 3). A word-sequence alignment against the OCR of each page was used to look for dropped
  sentences: none were found (every OCR-only run was a caption, a figure label or OCR noise).
* All 97 book questions (61 in lessons, 36 in the review) are present with `source.kind: "book"`,
  `page` and `source.ref`. Every printed question was matched to its id.
* All 141 answers (97 book and 44 added) were reread: mcq keys, true/false values and corrections,
  fill accept lists, match/order keys, model answers and explanations. The numeric answers and the
  scene numbers were recomputed in Python: −70 mV; +30 − (−70) = 100 mV; 120 ÷ 2.3 = 52.17 ≈ 52.2
  (±2 % accepts 51.1–53.2); 100 M ÷ 5 M = 20; 1 m at 2.3 m/s = 0.435 s and at 120 m/s = 8.3 ms;
  scene 1 V(t) reaches +30 mV at t = 2.0 and returns to −70 mV at t = 3.5; eye P = 58.8 D for a far
  object and 68.8 D at 10 cm; image 1.7 mm for h = 20 cm at d = 200 cm.
* Every figure reference was rendered exactly as `build_book.py` does (`fig:` = bbox + 3 pt pad,
  `crop:` = page fractions) and its four edges were inspected. Note: the `frac` values in
  `figures.json` do not match the `bbox` values (they seem to use another page box). Only `bbox` is
  used by the build, so this does no harm, but `frac` should not be trusted for checking.
* Notation: the only inline math is `$Na^{+}$` and `$K^{+}$`; there are no relations or arrows in
  QMath. Arrows in plain text (ب ← جـ ← أ) read correctly right to left.
* Scene placeholders sit right after the passages they illustrate; the proposals in `SCENES.md`
  were checked for buildability and their formulas recomputed.

**Corrections made (page + what)**

* Figures (6):
  * fig 3 (p7) `fig:p007-1` → `crop:7:0.190,0.225,0.543,0.367`. The padded auto box picked up the top
    of the caption «الشكل (٣)».
  * fig 5 (p9) `fig:p009-1` → `crop:9:0.188,0.338,0.534,0.661`, for the same reason (caption sliver).
  * fig 6 (p11) `crop:11:0.186,0.147,0.488,0.4295` → `crop:11:0.188,0.147,0.487,0.424`. The top of
    the caption «الشكل (٦) تركيب العصب» was visible.
  * fig 7 (p11) `crop:11:0.186,0.5635,0.537,0.737` → `crop:11:0.188,0.5641,0.536,0.737`. One body-text
    glyph from the line above was visible.
  * fig 23 (p30) `fig:p030-1` → `crop:30:0.185,0.4275,0.8065,0.8035`. The top of the caption was
    visible.
  * unit opener (p4) `crop:4:0.234,0.255,…` → `crop:4:0.234,0.257,0.764,0.562`. A sliver of the
    banner decoration showed at the top.
  * These crops are also used in question images (u1l1-q06, q10, q11; u1l2-q04; u1-r07c), which were
    updated to match.
* Missing content (2): two book errors had no «توضيح علمي» callout, although the brief asks for one.
  * p10, after table 2 (l1): myelin covers only axons, not dendrites, and astrocytes regulate
    transmitters rather than make them.
  * p20, after the sympathetic item (l2): the alveoli have no muscle; it is the bronchioles that relax.
* Transcription (1): p31, the semicircular-canals item read «تُغطّى شعيراتها». The page prints
  «تُغطّي شعيراتها».
* Answers (3):
  * u1l2-q10 (drugs research): morphine acts on opioid (endorphin) receptors, not on «مستقبلات الألم».
    Caffeine was removed from the "increases transmitter release" bullet (it is an adenosine-receptor
    blocker). That bullet was split into "increased release (amphetamines)" and "enhanced inhibitory
    transmission (sedatives / hypnotics)".
  * u1l5-q05 (the three ossicles, a fill with three blanks): the blanks are graded in order, so the
    stem now asks for them in order from the eardrum inwards.
  * u1l1-q05: `source.ref` said «سؤال النشاط (٢)», but the question is printed before activity 2 and
    is not part of it. The ref now quotes the question.
* Added questions (1): u1l2-g07 accept list extended with the common spellings «أسيتيل كولين
  استيراز» and «أستيل كولين استيراز».
* Other edits:
  * The added p32 callout ended with «ويبقى ما في الكتاب هو المطلوب في الامتحان», an unverifiable
    claim about exams. The sentence was removed.
  * `SCENES.md` scene 4: the rule "below d = 10 cm the image is blurred" could never apply, because
    the slider starts at 10 cm. It was replaced with an explicit accommodation cap, P_max ≈ 68.8 D.
  * `SCENES.md` scene 5: the cochlear position `s` becomes negative for f > 20 kHz (the slider goes
    to 60 kHz). `s` is now clamped to 0…1, and the human ear gives no response above 20 kHz.
* Counts after verification: 243 lesson blocks + 1 opener block. The figure and question counts are
  unchanged (27 figure crops, 97 book questions, 44 added). The validator gives 0 errors; the only
  warnings from this unit are the 5 expected «scene not written yet» placeholders.

**Checked and confirmed (no change needed)**

* The lesson page ranges u1l1 5–10 and u1l4 26–28, the shared pages 10 and 28, and the l1/l2 split.
* Review Q6: arrow 1 ends at the inner end of the ear canal, on the eardrum; it runs along the
  Eustachian tube, so that alternative stays in the explanation. Arrow 6 points to the yellow layer
  that continues into the optic nerve (the retina). Arrow 9 points to a small corpuscle in the
  dermis. Review Q8: arrow 3 points to the gap between two myelin segments (node of Ranvier).
* The six original «توضيح علمي» callouts are scientifically correct.

**Still uncertain**

* Review Q6 (1) and (9) and Q8 (ب) are read from small drawings. The answers given are the most
  likely readings, and the alternatives are named in the explanations.
* Figures 8, 17 and 20 print their captions inside the frame, so the caption still shows in the image
  as well as in the caption field. This cannot be avoided with a rectangular crop.
* The hearing ranges for pets in u1l5-q08 and scene 5 are approximate published values, and the
  sources differ.

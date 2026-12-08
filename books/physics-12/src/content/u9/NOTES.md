# Unit 9 — extraction notes (الفيزياء الكونية / Physics of The Universe, PDF pages 200–212)

## Files and lessons

| Lesson | Title | PDF pages | Top-level blocks | Figures | Book Qs | Generated Qs |
|---|---|---|---|---|---|---|
| u9l1 | الكون | 201–202 | 11 | 1 (fig 1) | 4 | 9 |
| u9l2 | الكون الممتد | 203–203 | 9 | 0 | 0 | 9 |
| u9l3 | المجرات | 204–206 | 27 | 3 (figs 2–4) | 8 | 9 |
| u9l4 | النجوم — نشوء وتطور النجوم | 206–209 | 23 | 1 (fig 5) (+ added table) | 1 | 10 |
| u9l5 | المسافات بين النجوم | 210–211 | 18 | 1 (fig 6) | 1 | 10 |
| review.json | تقويم الوحدة | 212 | — | — | 13 | — |

Totals: 88 lesson blocks (no nested blocks in this unit) + 1 unit block (the opening photo).
6 book figures + the unit opening photo, 3 activities (أنشطة ١–٣), 6 definitions, 3 equations,
1 added table, 1 added note callout, 6 `scene3d` placeholders. 27 book questions (14 in
lessons + 13 in the review), 47 generated questions. There are no worked examples and no
numeric exercises in this unit; the numeric generated questions (light year, AU, light
travel time, Milky Way size/period, black-hole density) were all computed in Python with
the book's constants (c = ٣٠٠,٠٠٠ كم/ث, AU = ١٥٠ مليون كم, ly = ٩,٤٦٠٨ × ١٠¹² كم,
Sun diameter ١٣٩٢٠٠٠ كم, Milky Way ١٠٠,٠٠٠ × ٥٠٠٠ ly, Sun's orbital speed ٢٥٠ كم/ث).
Values the book does not give are stated in the question stem: the Sun's mass (٢ × ١٠³⁰ كجم,
u9l4-g06) and the Earth–Moon distance (٣٨٤٠٠٠ كم, u9l5-g04).

* **Merge:** the TOC entry «النجوم» (p.206) is only a heading and a three-line definition, so
  it was merged with the next entry «نشوء وتطور النجوم» (p.207) into one lesson u9l4
  «النجوم — نشوء وتطور النجوم». Both printed headings are kept as level-2 headings inside the
  lesson. All other TOC entries (201, 203, 204, 207 via the merge, 210, 212) are one lesson each.
* `unit.json`: the unit title is printed «الفيزياء الكونية» with «Physics of The Universe».
  `intro` is the first paragraph of p.201 («في هذه الوحدة سنحاول التعرف…»), so u9l1 starts at
  «يمكن أن نبدأ حديثنا عن الكون بالنشاط العقلي الآتي». `objectives` are the 8 printed objectives
  verbatim (without the lead-in sentence).
* Validation: `qbook.py validate … --source --partial` → 0 errors; the only u9 warnings are
  the 6 "scene not written yet" placeholders.

## Notation decisions

* Numbers are written with Arabic-Indic digits and the book's thousands separators
  (٩,٤٦٠,٨٠٠,٠٠٠,٠٠٠ كم; ١٠٠,٠٠٠ سنة ضوئية). Decimal mark «,» as in the other units (٨,٣ دقائق).
* Temperatures «٣٢٥٠ °م» are written `$٣٢٥٠^\circ$م`.
* Quran verses are kept as printed paragraphs, verse text inside ﴿ ﴾ followed by the printed
  reference on its own line.
* The light-year calculation on p.211 is three `equation` blocks, as printed.

## Figures

All 6 figures are included and every auto box was usable as-is: p202-2 (fig 1, the Big Bang
sequence), p204-1 (fig 2, the three galaxy types), p205-2 (fig 3, the Milky Way),
p206-1 (fig 4, Earth's orbit and the seasonal constellations), p207-1 (fig 5, star colour
vs temperature), p210-1 (fig 6, Cassiopeia).

* Unit photo: manual crop `crop:200:0.125,0.188,0.880,0.496` (auto box p200-1 is the
  objectives frame, not the photo). The photo has no printed caption; the caption
  «صورة الوحدة التاسعة: الفيزياء الكونية» is ours.
* Auto boxes not used (not figures): p201-1, p201-2, p202-1, p203-1, p203-2, p204-2, p205-1,
  p209-1, p210-2 (heading banners, activity banners, Quran-verse frames, definition frames).
* The book prints only «شكل (n)» captions; every image has an added `alt` description.

## Illegible / uncertain

Nothing was illegible.

* Fig 4 (p.206): the book asks «سمّ مجموعة الكوكبات الأخرى التي تظهر في الشكل» but names only
  الجبار (الصياد). The model answer of u9l3-q08 proposes الأسد (spring), الجاثي with
  الإكليل الشمالي (summer) and الفرس الأعظم (autumn), inferred from the drawn shapes and the
  usual seasonal sky; the explanation says this is an inference.

## Corrections of obvious typos (silently fixed)

* Review س١(٤) «يعود الاختلاف لمعان النجوم» → «يعود اختلاف لمعان النجوم».
* Missing spaces / joined words restored where the print ran words together.

## Book content issues kept as printed (not corrected)

* p.202: Lemaître is called «العالم الفلكي البلغاري جيورجي لي مهتر» (he was Belgian, بلجيكي);
  the age of the universe is given as ١٥–٢٥ billion years (current value ≈ 13.8).
* p.202: the Big Bang is described as the explosion of a ball «قطرها قدر عشر مرات قطر الشمس»;
  review س١(١) relies on this, so u9-r01a is answered True per the book.
* p.203: «تتباعد عن بعضها بسرعة تتراوح بين (٥٠ وَ ١٠٠) كم/ث» — these are Hubble-constant values
  (km/s per Mpc), printed as plain speeds. The steady-state theory is dated ١٩٣٨م (it was 1948).
* p.206: «أقرب مجرة لمجرتنا هي مجرة المرأة المقيدة بالسلاسل التي تبعد … بحوالي ٦٥٠ سنة ضوئية»
  — Andromeda is about 2.5 million light years away (and it is the nearest large spiral, not the
  nearest galaxy). No generated question uses the 650; u9l3-g07 asks for the name as the book states it.
* p.208: Sun-like stars radiate for «١٥–٢٠ مليار سنة» and the Sun becomes a red giant
  «بعد ٨ مليارات سنة» (current estimates ≈ 10 and ≈ 5 billion years). Kept.
* p.209: the black hole's size is given as a volume «٥ كم³» with mass = 4 × the Sun's. Kept.
* p.210: the stars of Cassiopeia are said to be «ملايين الكيلومترات» apart (they are light years
  apart). Kept.
* p.211: the light-year calculation multiplies by ٣٦٥,٢٥ days but prints ٩,٤٦٠,٨٠٠,٠٠٠,٠٠٠ كم,
  which is the result for 365 days (365.25 gives ≈ ٩,٤٦٧٣ × ١٠¹² كم). Kept as printed, with an
  added `note` callout explaining the difference. Generated questions use the printed value.
* p.211: «أقرب النجوم إلينا وهو الظمآن يبعد عنا حوالي ٤,٢ سنة» — "سنة" without "ضوئية"; kept.
  «فتكون الأرض قد قطعت مسافة ٣٠٠,٠٠٠,٠٠٠ كم» is the straight-line distance between the two
  positions (2 AU), not the path length; the model answer of u9l5-q01 says «على بُعد».

## Book questions — where they went and assumptions

In-lesson (source.kind "book"): u9l1-q01…q04 (activity ١, p.201: what you see in the sky;
the shapes you imagine; الدب الأكبر/التوأم/سهيل; the chained woman and the star in the north); u9l3-q01…q03
(activity ٢ on fig 2), u9l3-q04…q06 (activity ٣ on fig 3), u9l3-q07 (why the constellations
change with the seasons), u9l3-q08 (name the other constellations in fig 4); u9l4-q01
(«عرّف الثقب الأسود», p.209); u9l5-q01 («كيف يقيس الفلكيون المسافات…», p.211). Rhetorical
questions answered immediately by the text (e.g. «كيف بدأ الكون؟») were not made questions.

Review (p.212), 13 questions: س١ (١–٤) → u9-r01a…d (true/false; only (٢) is false, with a
correction); س٢ (١–٥) → u9-r02a…e (mcq, `shuffle: false` because choices refer to each
other: «كل ما ذكر»، «(أ + ب)»); س٣…س٦ → u9-r03…r06 (open). Every review question has a
`lesson` link.

Assumptions:

* س٢(٥) «يبدأ تكوّن النجوم عند»: both (أ) «بدء حدوث الاندماج النووي» and (جـ) «اندماج ذرات
  الهيدروجين» describe the same event; the book's text ties the birth of a star to the start
  of nuclear fusion («تبدأ عملية الاندماج النووي، وهكذا يكون مولد النجم»), so (أ) is the key; the
  explanation mentions (جـ).
* س٥ asks for the student's opinion; the model answer gives the book's statement that the Big
  Bang is the most accepted theory.
* س٦ («ارسم أشكال المجرات الثلاثة ثم قارن بينها») is an open question; the drawing part refers
  to fig 2.
* All book answers and explanations are written by the converter (the book prints no answers).

## Additions (origin "added")

* u9l4: a table of the values drawn in fig 5 (colour → surface temperature).
* u9l5: a `note` callout on the 365 / 365.25 discrepancy (see above).
* 6 `scene3d` placeholders (see SCENES.md): u9l2 p.203 (expanding universe), u9l3 p.205
  (galaxies), u9l3 p.206 (seasonal constellations), u9l4 p.207 (star colour), u9l4 p.208
  (star life cycle), u9l5 p.211 (parallax).
* Definitions: the book's definitional sentences were put in `definition` blocks without
  changing wording (نظرية الانفجار العظيم، المجرة، السديم، النجوم، الوحدة الفلكية، السنة الضوئية).

---

# Glossary (content/glossary.json) — PDF pages 213–218

* PDF 213–217 are the glossary «قوائم المصطلحات» (Arabic ⟷ English, no definitions printed);
  PDF 218 is the back page («تم بحمد الله»), not glossary.
* 142 printed lines → **144 entries** in the book's order. Two printed lines contain two
  terms each and were split:
  «المفاعلة السعوية لسلسلة براكيت — Brachett series Capacitive reactance» →
  «سلسلة براكيت / Brackett series» + «المفاعلة السعوية / Capacitive reactance»;
  «مرشح الكون الممتد — Extended Universe Filter» → «الكون الممتد / Extended Universe» +
  «مرشح / Filter».
* English misspellings corrected in `en` (printed → used): Agimutbal → Azimuthal, Bolmer →
  Balmer, Brachett → Brackett, Continous → Continuous (×2), Deflection → Deflection coils,
  Electrons gun → Electron gun, Elephical → Elliptical, Flourescent pionts → Fluorescent points,
  Forward bias conductions → conduction, Half - life → Half-life, Hotwire Ameter → Hot-wire
  Ammeter, Enduced → Induced, Enduction → Induction, Irrigular → Irregular, Metastabte →
  Metastable, Matalic surfuce → Metallic surface, Modifed → Modified, Pbund → Pfund,
  quant zation → quantization, Photo electron/electric → Photoelectron/Photoelectric,
  electrons emitten → electron emitter, Jumction → Junction, Quntum → Quantum, Postive →
  Positive, semiconductrors/Semicanductors → semiconductors, Radioactivity decay →
  Radioactive decay, Rockets prpulsion → Rocket propulsion, Secondary electronic emission →
  Secondary electron emission, Spectal → Spectral, Glaxies → Galaxies, Super nova → Supernova,
  Tunning → Tuning, Wave lenghth → Wavelength, White dworf → White dwarf. Kept as printed:
  «Polyatomic structure» for التركيب البلوري (should be Crystal structure) and
  «Modified current» for التيار المعدل (the lesson calls it modulated current).
* Arabic spelling fixes: اشعاع → إشعاع، اشعة → أشعة، الأهلليجية → الإهليلجية، الهيروجين →
  الهيدروجين، اشباه → أشباه، الذبابات → الذبذبات، «بلورة مستقلة» → «بلورة مستقبلة» (P-type =
  acceptor).
* Links: the build script `agent-u9/link_glossary.py` (scratch) searches the lesson files that
  exist (definition terms, headings, lesson titles, keyTerms, plus a small manual table) and
  links **125 of 144** entries; 10 entries take their `definition` from the lesson's
  definition block. `page` is the page where the term is taught for linked entries and the
  glossary page (213–217) for unlinked ones. Unit 8 (الطاقة الشمسية) had no lesson files yet,
  so its terms (طاقة الكتلة الحيوية، الإشعاع المباشر/المنتشر، الطاقة الشمسية، طاقة متجددة/غير
  متجددة …) are unlinked; re-run the script once u8 exists. Generic words (انبعاث، إشعاع،
  الطول الموجي، جزيء، مواد موصلة، رديء التوصيل …) and unit titles (الفيزياء الكونية/النووية،
  الأجهزة الإلكترونية) are deliberately unlinked.

# Front matter (content/front.json) — PDF pages 2–10

* PDF 2 blank; 3 title page with the authoring/review teams and «١٤٣٨هـ - ٢٠١٧م»; 4 national
  anthem + «أعضاء اللجنة العليا للمناهج»; 5 «تقديم» (Minister's foreword); 6–7 «مقدمة»
  (authors' preface, signed «المؤلفون»); 8–10 table of contents.
* `description` is our 3-sentence summary of the preface; `preface` is the full p.6–7 text
  (17 blocks, each with its page; the paragraph on units 3–4 runs from p.6 onto p.7 and has
  page 6); `credits` lists every name on pp.3–4 as printed. Extra keys `foreword` (p.5 text),
  `edition` and `sourcePages` were added for the merger to use or drop.
* The preface's grammar is kept («أما الوحدتين الثالثة والرابعة والخاصتين»); only joined words
  were separated («ومامعنى» → «وما معنى»، «علىمراحل» → «على مراحل»، «آخرتلك» → «آخر تلك»).
* The title page says «١٤٣٨هـ - ٢٠١٧م» while book.json has `"edition": "١٤٣٦هـ / ٢٠١٥م"`; book.json was
  not touched.

## Found while making the 3D scenes

- **Light year:** the printed 9.4608×10¹² km is the true value (c = 299 792 km/s, 365.25 days). 300 000 km/s gives
  9.4673×10¹² km. The parallax scene uses 9.4608×10¹² and explains both.
- **Sun's galactic orbit:** 33 333 ly at 250 km/s gives an orbit of about 251 million years, not the printed 200.
  The book values are kept; the galaxies scene notes the modern ones.
- **Other values corrected in scene descriptions (text kept as printed):** Andromeda is ~2.5 million ly away
  (printed 650); the universe is ~13.8 billion years old (printed 15–25); the Sun shines ~10 billion years (printed
  15–20) and becomes a red giant in ~5 billion years (printed 8); a 4-solar-mass black hole is ~12 km in radius,
  ~7000 km³ (printed 5 km³); the 50–100 km/s figures are Hubble-constant values, not speeds.

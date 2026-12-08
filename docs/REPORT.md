# Qamariya: completion report

Date: 2026-12-08 · App version 1.3.0 (first public release) · Packages `physics-12`, `mathematics-12`, `chemistry-12`, `biology-12`, `mathematics-9-part1`, `mathematics-9-part2`, `science-9-part1`, `science-9-part2` 1.0.0

This report covers what was built, how it was tested, and what is incomplete or imperfect.
Items that are not finished are listed as not finished.

## 1. Deliverables

| Deliverable | Location |
|---|---|
| Android app (release, signed, minified) | `qamariya.apk`, release v1.3.0 |
| Source project | this repository (`android/`, `scene-runtime/`, `tools/`, `format/`, `prompt/`, `books/`) |
| Grade 12 Physics (Yemen) | `dist/physics-12.qbook` (20.5 MB) |
| Grade 12 Mathematics, scientific section (Yemen) | `dist/mathematics-12.qbook` (13.5 MB) |
| Grade 12 Chemistry (Yemen) | `dist/chemistry-12.qbook` (15.3 MB) |
| Grade 12 Biology (Yemen) | `dist/biology-12.qbook` (41.4 MB; most of it is the original PDF, kept unmodified) |
| Grade 9 Mathematics, part 1 (Yemen) | `dist/mathematics-9-part1.qbook` (8.8 MB) |
| Grade 9 Mathematics, part 2 (Yemen) | `dist/mathematics-9-part2.qbook` (4.4 MB) |
| Grade 9 Science, part 1 (Yemen) | `dist/science-9-part1.qbook` (17.2 MB) |
| Grade 9 Science, part 2 (Yemen) | `dist/science-9-part2.qbook` (18.2 MB) |
| Small example package (every format feature, ~0.2 MB) | `format/examples/minimal.qbook` |
| Format documentation | `format/SPEC.md` (complete specification), `format/GUIDE.ar.md` (Arabic guide), `format/schema/*.schema.json` |
| Reusable prompt for students | `prompt/PROMPT.md` and `prompt/README.ar.md` |
| Student kit (prompt + spec + validator + example) | `dist/qamariya-student-kit.zip` |
| Architecture notes | `docs/ARCHITECTURE.md` |
| Licences | `LICENSE` (GPL-3.0-or-later: app and runtime); MIT in `format/`, `tools/`, `prompt/`; book additions CC BY-SA 4.0 (`books/<id>/LICENSE-ADDITIONS-CC-BY-SA-4.0.txt`); `THIRD_PARTY_NOTICES.md` |

The release signing key is kept **outside the repository** and is never published.
Android only installs an update over an existing install if it is signed with the same
key; if the key were lost, users would have to uninstall (and lose their progress)
before installing a version signed with a new key.

## 2. The app: what is done

* **No barriers:** no login, accounts, activation, payments or adverts. The manifest
  has no INTERNET permission (checked with `aapt2 dump permissions`), so everything
  works offline by construction.
* **Arabic-first, right-to-left interface** with its own visual identity («قمرية»
  stained-glass windows: lapis, saffron, pomegranate, teal, gypsum; Reem Kufi / IBM Plex
  Sans Arabic / Noto Naskh Arabic). Light, dark and system themes; adjustable reading
  text size; Eastern Arabic digits throughout.
* **Import:** from the file picker, from "Open with" / share, or by tapping a `.qbook`.
  ZIP extraction is hardened against zip-slip, absolute paths, symlinks and oversized or
  over-numerous entries. A re-import updates the book and keeps the student's progress.
* **Library:** imported books with progress, a "continue where you left off" card, and
  deletion.
* **Book screen:** units, then lessons with printed page ranges, scene and question
  counts, a glossary, an about tab (with the package's own completeness notes), and tests.
* **Original textbook:** every page of the original PDF, in order, with pinch and
  double-tap zoom, thumbnails, and "go to printed page". A related bar links from each
  page to its explanation block, 3D scenes and questions. From the other direction, every
  lesson block carries its page, and the reader's book button opens the original page of
  the block being read.
* **Lessons:** paragraphs, headings, native RTL equations (QMath), figures, definitions,
  callouts, worked examples (solution hidden until asked), activities, tables, lists,
  in-lesson self-checks and embedded 3D scenes. Scroll progress and completion are saved.
* **3D scenes:** an offline three.js runtime. Students can orbit, zoom and pan, use
  sliders, toggles and choices, watch live readouts, tap objects for explanations, follow
  guided tours with highlights, change playback speed, pause, restart and reset the view.
* **Quizzes:** choose the whole book, some units or some lessons; choose the number of
  questions and the question types; practice mode (instant feedback) or exam mode
  (timed, checked at the end); predefined tests from the package. There are 8 question
  types: MCQ, multi-select, true/false with correction, fill-in, numeric with unit and
  tolerance (accepts Eastern and Western digits and ×10ⁿ), ordering, matching, and open
  questions with a model answer and self-assessment.
* **Results:** score, per-unit mastery, a full review with the correct answers and
  explanations, attempt history, and "review my mistakes" (the questions whose latest
  answer was wrong). All of this is stored locally in Room.

## 3. The physics package: what is in it

`physics-12.qbook` holds the Yemeni Grade 12 Physics textbook (الفيزياء — للصف الثالث
الثانوي، ط ١٤٣٨هـ / ٢٠١٧م):

| Item | Count |
|---|---|
| Original PDF pages (complete, original order, printed page labels) | 219 |
| Units | 9, plus the book's preface as an unnumbered «تمهيد» section |
| Lessons | 66, plus the preface |
| Content blocks | 1,519 (679 paragraphs, 295 equations, 178 headings, 130 figures, …) |
| Questions | 992: **425 from the book** (in-text, lesson and unit-review questions), **567 added** practice questions |
| Question types | 200 MCQ, 194 numeric, 175 true/false, 107 fill-in, 248 open, 41 matching, 25 ordering, 2 multi-select |
| Predefined tests | per unit: «تقويم الوحدة كما في الكتاب» (exactly the book's review) and a short timed test; plus a final test on the whole book |
| Glossary | 144 terms from the book's glossary pages, 131 linked to their lesson |
| Interactive 3D scenes | 53 (see §4) |

**How it was made.**
1. Every page was rendered and OCR'd (Tesseract, Arabic).
2. The text was transcribed lesson by lesson against the page images and checked by eye.
3. Equations were rewritten in QMath.
4. Figures were cropped from the original PDF, not redrawn.
5. Questions were taken from the book, with answers written by us because the book has
   none.
6. Added questions and scenes are marked as additions in the data (`origin: added`,
   `source.kind: generated`), and the app labels them «سؤال تدريبي إضافي».

The package validates with 0 errors with both `tools/qbook.py` and the JSON Schemas.

## 3a. The mathematics, chemistry and biology packages

These three were made with the same approach as physics. Each package holds the complete
original PDF (unmodified, every page in order), units and lessons linked page by page,
explanations, questions, tests and 3D scenes.

| | Mathematics | Chemistry | Biology |
|---|---|---|---|
| Original PDF pages | 259 | 195 | 221 |
| Units · lessons | 7 · 39 (+ front matter) | 9 · 49 (+ front matter) | 8 · 42 |
| Content blocks · figures | 3,191 · 107 | 1,552 · 110 | 1,629 · 166 |
| Questions from the book | 933 | 271 | 581 |
| Added practice questions («سؤال تدريبي إضافي») | 361 | 444 | 384 |
| Open (self-assessed) questions | 623 of 1,294 | 251 of 715 | 533 of 965 |
| Predefined tests | 7 short unit tests + final (the book has no end-of-unit reviews) | 9 «كما في الكتاب» reviews + 9 short + final | 8 reviews + 8 short + final |
| Glossary | none in the book | 108 terms | 71 terms |
| Interactive 3D scenes | 39 | 40 | 42 |

**How they were made.** The 30 unit parts were converted by parallel agents, each
working from rendered page images and the PDF text layer. Each part was then checked
page by page by a **second, independent agent** that compared the text, equations,
figures and questions with the original pages and recomputed every answer. The
verifiers rechecked 2,987 answers and made **318 corrections**:

| Kind | Corrections |
|---|---|
| answers or missing explanations | 195 |
| transcription | 36 |
| figure crops | 30 |
| added questions | 28 |
| notation | 21 |
| missing content | 8 |

The lead editor then made a book-wide check. It found one systematic misreading: in
mathematics unit 4 the moving point «ن» had been read as «د» (172 places), and this was
corrected.

The 3D scenes were built by agents three units at a time, each checked numerically
against the book's worked examples. A **second, independent reviewer** then went through
every scene: 120 scenes, 238 fixes. Of those, 26 were science, 12 numbers, 130
readability, 65 tour or text, and 5 performance. All 121 new scenes were
then re-rendered with the final runtime, with no load or script errors.

**Book errors** are kept as printed, followed by a «تصحيح علمي» / «تنبيه» note. Examples:
* chemistry prints the hydroxyl radical as an ion, so the equations don't balance, and
  attributes SO₂ to burnt hydrocarbons;
* biology calls the gallbladder a gland and the hypothalamus «الحُصين»;
* in mathematics, where an exercise is probably misprinted (for example cos printed for
  sin), the explanation answers both readings.

Each unit's `NOTES*.md` lists every uncertain reading, corrected typo and assumption.

## 3b. The Grade 9 packages (mathematics and science, two parts each)

Same standard as the Grade 12 books: each package holds the complete original PDF
(unmodified, every page in order), units and lessons linked page by page, explanations,
questions, ready-made tests and 3D scenes. Each book also has its **own cover** (see below).

| | Math part 1 | Math part 2 | Science part 1 | Science part 2 |
|---|---|---|---|---|
| Original PDF pages | 195 | 147 | 170 | 156 |
| Units · lessons | 4 · 22 (+ front matter) | 3 · 19 (+ front) | 8 · 22 (+ front) | 8 · 31 (+ front); numbered ٩–١٦ as in the book |
| Content blocks · figures | 1,557 · 69 | 968 · 100 | 655 · 79 | 798 · 101 |
| Questions from the book | 761 | 355 | 342 | 425 |
| Added practice questions («سؤال تدريبي إضافي») | 179 | 152 | 179 | 231 |
| Open (self-assessed) questions | 532 of 940 | 137 of 507 | 243 of 521 | 277 of 656 |
| Ready-made tests | per unit: the book's «اختبار الوحدة» + «تمارين ومسائل عامة» + a 15-question short test; one 30-question final | same (3 units) | per unit: «تقويم الوحدة … كما في الكتاب» + short test; final | same (8 units) |
| Interactive 3D scenes | 16 | 14 | 33 | 32 |
| Package size | 8.8 MB | 4.4 MB | 17.2 MB | 18.2 MB |

**How they were made.** The 23 units were handled by 16 agents (at most 10 at a time),
each given **five or six units**: 4 converters, 4 independent verifiers, 4 scene builders
and 4 independent scene reviewers.
* **Verifiers** compared every unit with the original pages and recomputed every
  answer (2,624 rechecked). They made **95 corrections**:

  | Kind | Corrections |
  |---|---|
  | figure crops | 24 |
  | answers | 23 |
  | added questions and notes | 22 |
  | notation | 10 |
  | transcription | 8 |
  | missing content (in-text questions the converter left out) | 8 |
* **Scene reviewers** opened all 95 scenes, rendered them in portrait and landscape,
  stepped through every tour and rechecked the numbers. They made **161 fixes**:
  readability 85, tour text 30, science 24, numbers 11, scene placement 9,
  performance 2. No scene has load or script errors.
* Verifiers also found three **app grading bugs**, now fixed for every book (see §6).

**Covers.** Each Grade 9 book has a custom cover in the app's own style, «نوافذ القمرية»:
a gypsum arch window on a wall in the book's colour, with stained glass drawn from the
subject.
* **Math part 1:** the special angles 30°, 45° and 60°, a right triangle and overlapping sets.
* **Math part 2:** a circle with a centre angle and an angle at the edge on the same arc,
  plus a tangent line.
* **Science part 1:** a pH indicator fan with a flask.
* **Science part 2:** a sun over a hexagonal carbon pattern.

The third-secondary books got covers in the same series (2026-12-08), replacing their
cropped printed covers as library thumbnails:
* **Physics:** Bohr orbits at the hub, an alternating-current wave, and the solar
  spectrum with its dark hydrogen lines.
* **Mathematics:** Riemann-sum bars under a curve with its tangent line, in front of a
  half-ellipse; the pill reads «القسم العلمي», as printed on the original cover.
* **Chemistry:** a fan of test tubes holding transition-metal ion colours, with a
  benzene ring at the hub.
* **Biology:** a DNA double helix with two-colour base pairs, and a chromosome pair at
  the hub.

The covers are generated by `tools/make_covers.py` with the app's own fonts. The
original covers remain page 1 of each book.

**Book errors** are kept as printed, with a «تصحيح علمي» note after them. Examples:
* fusion placed «على ظهر الشمس» (on the Sun's surface);
* rusting called non-exothermic;
* the chlorine preparation equation printed unbalanced;
* outdated astronomy: Andromeda as the nearest galaxy, a galaxy of one star, the space
  shuttle as a current vehicle;
* a statistics median printed as 2.1 where the data give 1.9.

Clear typos were corrected, and each unit's `NOTES.md` lists them. Examples: «الإستالين»
→ «الإستاتين», and the verse reference البقرة ١٣٣ → ٢٣٣.

## 4. 3D scenes

| Unit | Scenes |
|---|---|
| 1. كمية التحرك والمقذوفات (6) | حفظ كمية التحرك الزاوي · التصادم في بُعدين · سرعة الإفلات · حركة المقذوف · دفع الصاروخ · من قذف الحجر إلى المدار |
| 2. التيار المتردد (المتناوب) (5) | مكثف متصل بمصدر تيار متردد · مولد التيار المتردد (الدينامو) · الدائرة المهتزة · منحنى الرنين في دائرة التوالي · المتجهات الدوارة في دائرة التوالي (م، حث، سع) |
| 3. الإلكترونيات (6) | بلورة الجرمانيوم النقية وأثر درجة الحرارة · التطعيم: البلورة السالبة والبلورة الموجبة · تقويم التيار المتردد بالوصلة الثنائية · الوصلة الثنائية: الانحياز الأمامي والعكسي · الترانزستور مكبراً · تيارات الترانزستور |
| 4. الأجهزة الإلكترونية (6) | التعديل: تيار معبر + تيار حامل = تيار معدل · أنبوبة أشعة الكاثود والانحراف · مكبر الصوت الديناميكي · كاشف الذبذبات وجهد أسنان المنشار · محطة الرادار: الصدى وبعد الهدف · المسح التلفازي |
| 5. الفيزياء الذرية (6) | منحنيات إشعاع الجسم الأسود · ذرة بوهر: المدارات المسموحة وسرعة الإلكترون وطاقته · مدارات بوهر – سمرفيلد · مخطط مستويات الطاقة وسلاسل طيف الهيدروجين · تجربة رذرفورد: تشتت جسيمات ألفا · الطيف المتصل وطيف الانبعاث الخطي وطيف الامتصاص |
| 6. الإشعاع والمادة (6) | معادلة إينشتاين: من أين تأتي طاقة الإلكترون؟ · الكشاف الكهربائي والأشعة فوق البنفسجية · الامتصاص والانبعاث التلقائي والانبعاث المستحث · تجربة مليكان: التيار وجهد الإيقاف · داخل جهاز ليزر الياقوت · أنبوب الأشعة السينية وطيفها |
| 7. الفيزياء النووية (6) | التفاعل المتسلسل · عداد جيجر · عمر النصف · النقص في الكتلة وطاقة الربط النووية · بناء النواة ونظائر الكربون · انحراف ألفا وبيتا وجاما في المجال المغناطيسي |
| 8. الطاقة الشمسية (6) | الإشعاع المباشر والمنتشر · ميزانية الإشعاع الشمسي للأرض · المرآة المجمعة (القطع المكافئ) · تحليل ضوء الشمس بالمنشور · الخلية الشمسية · التحلية بالطاقة الشمسية |
| 9. الفيزياء الكونية (6) | تمدد الكون وتباعد المجرات · أشكال المجرات ومجرة درب التبانة · اختلاف المناظر (Parallax) · لماذا تختلف الكوكبات من فصل إلى آخر؟ · لون النجم ودرجة حرارة سطحه · دورة حياة النجم |

There are 53 scenes. Each has a poster image, sliders or switches, live readouts and a guided tour, usually built on the book's own worked example or questions. Where the book prints a value that is physically wrong, the scene uses the correct value and its description names the difference. Examples are the hydrogen Rydberg constant, the age of the universe, solar-cell electrode signs and the ruby-laser lifetime.

Each scene was:
* rendered headlessly in portrait and landscape;
* tried at slider extremes;
* stepped through its whole guided tour;
* checked numerically against the book's worked examples, using the runtime's own
  expression engine.

## 5. Testing performed

**The Grade 9 books (version 1.2.0).** All four packages validate with 0 errors and 0
warnings, both from source and as built `.qbook` files. The format unit tests pass
(16/16). Emulator tests (Pixel 8 profile, Android 16), all in **airplane mode**; the
app has no INTERNET permission:

| Area | Math part 1 | Math part 2 | Science part 1 | Science part 2 |
|---|---|---|---|---|
| Import (system file picker) | ✅ | ✅ | ✅ replaced the earlier draft, progress kept | ✅ |
| Library | grouped under «الصف التاسع»; custom covers; «الجزء الأول/الثاني» on each card | ✅ | ✅ | ✅ |
| Original pages → related bar | printed ١٥٢ → two lessons + 13 page questions | printed ١٢٤ → lesson + 4 page questions | – | printed ٨٩ → lesson «الضغط الجوي» |
| Lesson reading | ✅; reading progress marked at the end of a lesson | 11-column statistics table scrolls sideways, columns aligned | – | text, figures, activity, «ماذا يُتوقَّع أن تلاحظ؟» note; **table bug found and fixed** |
| 3D in the app | discriminant scene: جـ = −8 gives Δ = 48 and roots 5.46 and −1.46 | chord scene: 6 and 10 give 8 and 16; orbit drag | dynamo: animation, orbit, negative current readout | Torricelli: slider 0 → 1,960 m gives 800 mbar, 79,997 Pa and 60 cm Hg |
| Quiz | page quiz: «0.00» / «-3.0» and «0.69» accepted by value; negative input shown as «-12.5» | ready-made «اختبار الوحدة السادسة كما في الكتاب» (11 questions) | unit 2 + one lesson of unit 4: all 10 questions from the selection; exam mode, end confirmation, 24 % result, per-unit scores, review with answers and explanations, retry mistakes | – |
| Saved progress | – | – | after a forced restart: attempt history and the mistakes card | «تابع من حيث توقفت» still on «الضغط الجوي» |

**What was not tested in the app:**
* every one of the 2,624 questions individually; their correctness was checked by the
  verification agents;
* typing Arabic words into fill-in blanks (adb cannot type Arabic; the normaliser is
  covered by unit tests);
* most of the 95 scenes, which were checked by headless renders and the reviewers, not
  opened one by one on the emulator.

**Emulator problems (not app problems).** The emulator crashed three times in its
graphics layer (gfxstream, then Mesa), and once was killed by the out-of-memory killer
while the app was building, because swap was turned off. After each crash it came back
from an older snapshot, so the books were imported again and the tests repeated. The
final APK differs from the last emulator-tested build only in screen-reader text for
equations (`\quad`, `\measuredangle`, `\forall`, `\mapsto`, a radical dot and similar). The
emulator then crashed twice while booting, inside the host's graphics driver, so this
last build was checked by the unit tests and by inspecting its code, not on the emulator.

**The new books (version 1.1.1).** All four packages validate with 0 errors and 0
warnings. All 174 scenes (121 new, 53 physics) were re-rendered with the final runtime with
no load or script errors. Emulator tests (Pixel 8 profile, Android 16), all in **airplane
mode**:

| Area | Mathematics | Chemistry | Biology |
|---|---|---|---|
| Import | file picker and "Open with"; re-import kept progress | file picker (16 MB) | file picker (43 MB, ~4 s) |
| Original pages: cover and front matter | ✅ after the cover fix | ✅ | ✅ |
| Go to printed page → related bar | ✅ printed ٧ → lesson «العدد المركب» at the right position, 4 page questions | ✅ printed ٢٠ → lesson «الحديد» | ✅ printed ١١٧ and ٢٠٢ (two lessons, a 3D scene and 6 questions) |
| Lesson reading | equations with bars, subsets, sets | chemical equations: Δ over arrow, states, gas arrow, hydrate dot | – |
| 3D | (headless renders only) | rust scene: orbit drag, tour, readouts checked by hand (223.4 g Fe → 308.7 g Fe₃O₄, 85.3 g O₂) | relative dating: scenario switch, readouts hidden in the Fig 24 mode |
| Quiz | page quiz: 75 %, essays counted as self-assessed | unit + single lesson (100 + 11 = «الكل (١١١)»); book-only source; practice mode; review with correct answer and explanation; retry mistakes; numeric answer accepted | whole book (965), exam mode with timer and end confirmation; results |
| Saved progress | – | – | after a forced app restart, «راجع أخطاءك» lists the 2 missed questions |

Also re-checked: the 1.1.1 APK installs over the previous version and keeps every book and
its progress (physics kept «أنجزت ٣»), and it still has no INTERNET permission.

**Not tested in the emulator:** math scenes (headless renders only), biology lesson reading
in detail, ordering and matching questions in the new books (same code as physics), and
every one of the 3,000+ questions individually. Correctness of questions was checked by
the verification agents, not by answering each in the app.

The physics tests below were done on version 1.0.0.

Testing used an Android emulator (Pixel 8 profile, Android 16 / API 36):

| Area | What was tested | Result |
|---|---|---|
| Import | Real file picker → `physics-12.qbook` (21 MB); re-import of the same book as an update | ✅ imported; progress kept on re-import |
| Library | Book card, continue card, theme switch (light/dark/system) | ✅ |
| Book screen | Unit/lesson lists, page ranges, counts, glossary, about, tests | ✅ |
| Original pages | Paging in RTL order, zoom, thumbnails, go to printed page, related bar → explanation / questions | ✅ |
| Lesson reading | Equations (fractions, sub/superscripts, roots, vectors), figures, examples, activities, page markers, "open original page" | ✅ after fixes (see §6) |
| 3D | Scene opening from a lesson and from the lesson header; orbit; sliders; readouts; tour steps; info on tap | ✅ after fixes |
| Quiz | Setup tree (book / unit / lesson), practice mode with instant feedback (true/false, numeric, fill, open with self-assessment), wrong-answer explanation, exam mode with timer and exit confirmation, results, review | ✅ |
| Saved progress | Attempts, answers, lesson progress and last position after app restart and after reinstall (`install -r`) | ✅ |
| Offline | Airplane mode: cold start, lesson, scene, original pages, quiz | ✅ |
| Release build | R8-minified, signed APK: import, original pages, a 3D scene, quiz, results and attempt history (Room) | ✅ |
| Unit tests | `:format:test` (parser, includes, grading, Arabic numbers, quiz builder) | ✅ 10/10 |
| Package validation | `qbook.py validate` + JSON Schema validation of every source file; negative tests | ✅ 0 errors |

**Testing tool.** The emulator tests were driven with `adb` and `uiautomator` scripts,
and every screen was reviewed from screenshots. Nothing was tested on a physical phone,
on Android versions older than 16, or on tablets.

## 6. Problems found during testing and fixed

* Subscripts too low and brackets over-stretched in equations (inflated Naskh line
  metrics), and inline fractions overlapping the next line.
* 3D panels empty inside the WebView (zero viewport height); scene step formulas
  reordered by the bidi algorithm.
* Mixed-direction text («1.6×10^-19», ×10^) garbled in the numeric-answer hints; Western
  digits and «.» in correct answers.
* Wrong Arabic number agreement («مشهد ثلاثي الأبعاد» / «مشهدان» / «سؤالان مقاليان»).
* Lesson question counts missing unit-review questions that belong to the lesson.
* «أنجزت ٠ من درس» ("I've finished 0 of lesson") is now «… من درس واحد» ("… of one
  lesson"), with genitive duals after prepositions.
* The results screen claimed that skipped essay questions had been self-assessed.
* Equations were invisible to screen readers (display formulas) or read as raw markup
  (inline formulas). They are now spoken in Arabic, for example «ع يساوي ١٠٠ على ٢٠».
* Sphere particles with per-particle colours rendered black (runtime).
* Status-bar icons invisible in the light theme; content drawn under the status bar.
* Runtime:
  * `repeat` with a constant count crashed;
  * lines never reappeared;
  * transparent objects hid particles inside them;
  * highlight did nothing on groups, lines, plots and labels;
  * the orthographic camera and zoom were not implemented;
  * `^\circ` broke;
  * scene vars named like built-in constants were silently ignored. This **broke the
    `u4-oscilloscope` scene, which was fixed**, and the runtime and validator now
    report it;
  * large readouts with `digits: 0` lost their precision («٣ × ١٠⁵» for 340 000).
* **Covers drawn as PDF annotations were blank** (mathematics, chemistry, physics):
  Android's PDF renderer skips annotations. Packages can now carry pre-rendered images of
  such pages (`original.pageImages`). `build_book.py` adds them automatically and the PDF
  stays unchanged.
* **Numeric answers with an absolute tolerance** also accepted the default 2 % relative
  tolerance, so a year 2018 ± 0.5 accepted 1978–2059. An absolute tolerance is now used
  on its own.
* **Notation for mathematics and chemistry** (version 1.1.0): piecewise functions,
  matrices, limits, binomials, the book's permutation signs, accents (z̄, AB with a bar,
  ↔, →), chemical equations with conditions over the arrow, ions, nuclides and states.
  Two display bugs were found and fixed on the way: stretched brackets, and chemical
  equations flipping to right-to-left.
* **Speech:** accents were dropped, so «ن̄» sounded like «ن». They are now read as
  «ن بار», «القطعة أ ب», «المستقيم ل», «المتجه و أ».
* **3D runtime:**
  * negative readouts showed the minus on the right («١٠٨٠-»);
  * «→», «⇌», √ and fractions were broken in scene text;
  * glow set by an expression turned objects black;
  * landscape scenes were drawn at half size; wide screens now zoom up to 1.33×;
  * readouts can now be hidden in modes where they don't apply (`visible`).
* Thumbnails of unnumbered pages were labelled «·١», which looks like «١٠» because Arabic
  zero is a dot. They now show «(١)».
* «سؤالان أخطأت فيها» is now «… فيهما» (and «فيه» for one).
* Ion charges were read as exponents («Cr2O7 أس 2-»). In chemical formulas they are now
  read as charges («بشحنة سالبة 2»); exponents such as 10⁻⁵ are unchanged.
* The preface took the number 1, so the real first unit showed as «الوحدة الثانية». Units
  now have a `kind` (`front`/`back`), and only real units are numbered. The quiz picker
  no longer lists sections that have no questions.

* **Grade 9 work (version 1.2.0):**
  * **Answer checking** (found by the verifiers):
    * the prime was stripped, so «ن'» (a complement) matched «ن»;
    * the Unicode minus «−» was stripped, so «−1/6» matched «1/6»;
    * set symbols were stripped, so «∪» matched «∩»;
    * fill-in blanks compared numbers as text, so «3.70» did not match «3.7».

    Symbols are now kept, minus signs and primes have one spelling, and numbers in blanks
    are compared by value. Unit tests cover each case.
  * **3D runtime:** set braces «{ }» could not be shown in scene text; per-colour
    particles ignored opacity; exponents in right-to-left text landed on inconsistent
    sides.
  * **Tables** (found in emulator testing): each row sized its own cells, so columns
    did not line up (science part 2, pressure-altitude table). Columns now share one
    width, and narrow tables fill the reading width.
  * **Typed answers** «-3.0» displayed as «3.0-» in fill-in blanks. Number answers now
    display left to right, Arabic words right to left. The shown correct answer is
    isolated the same way.
  * **Speech:** «|أ ب|» was read as «lvert أ ب rvert». It is now «طول أ ب», and «|−٣|»
    is read as «القيمة المطلقة لـ −٣».
  * **Library:** books are grouped by grade; cards show «الجزء الأول/الثاني»; unit
    ordinals now go up to the 20th («السادسة عشرة»). A book's own «اختبار الوحدة» is a
    separate ready-made test.
  * **Wording:** the mistakes card says «سؤال واحد أخطأت فيه آخر مرة».
  * **Speech:** spacing and other commands were read aloud literally («quad»). Now:
    `\quad` is silent, `\measuredangle` is «زاوية», `\forall` is «لكل», `\mapsto` is
    «يقابل», and OH• is «جذر حر».

* **Book sources and independence notice (version 1.2.0, 2026-12-08):**
  * Every book now ends with a «مصدر الكتاب» card, which is also in its About tab. It
    has a new `source` field in book.json (SPEC §2).
  * The source was read from each original PDF, not assumed. All eight covers print
    «الجمهورية اليمنية – وزارة التربية والتعليم – قطاع المناهج والتوجيه» and «حقوق الطبع
    محفوظة لوزارة التربية والتعليم».
  * The PDF source shown:
    * `e-learning-moe.edu.ye` for the six books that print that address on their pages;
    * `yemenbooks.com` for Grade 9 math part 2, whose original file name carries that tag;
    * «المصدر غير معروف» for Grade 12 biology, which shows no source at all.

    The PDF metadata names no source, only design software. The card states the evidence
    for each line, and says the download site itself was not verified.
  * The build tool used to stamp `http://www.e-learning-moe.edu.ye/` into every package
    as «المصدر», and to claim the book is published free on the ministry portal. This was
    wrong for biology and unverified for the rest. Both defaults are removed from all
    eight packages and from `build_book.py`.
  * Settings now opens with the notice «تطبيق قمرية تطبيق مستقل، ولا يتبع وزارة التربية
    والتعليم أو أي جهة أخرى، ولا يرتبط بها أو يحظى بتأييدها.» The same text closes the
    library screen.

## 7. What is incomplete or imperfect

* **Transcription.** The lesson text was transcribed from page images, so a few typing
  errors may remain undetected. The complete original book is inside the package and is
  the reference. Each unit's detailed notes (uncertain readings, typos we corrected,
  book errors kept as printed, assumptions behind answers) are in
  `books/physics-12/src/content/u*/NOTES.md`.
* **Answers to book questions** are ours: the textbook prints no answers. Where a
  question needed an assumption (for example a missing value), the assumption is stated
  in the explanation.
* **Book errors** are kept as printed, with a clarifying note where they could mislead
  (for example the ruby-laser lifetime «٣٠×١٠⁻³ ث», which is probably ٣٫٠).
* **Figures** are crops of the original pages, not redrawn. A few crops contain a few
  words of neighbouring text that could not be separated (for example unit 5, figures 11
  and 13).
* **3D scenes** are simplified illustrations. Atomic, nuclear and astronomical scenes
  are not to scale, and each scene's description says so. Not every lesson has a scene:
  scenes were made where a 3D or interactive view helps understanding (53 across
  9 units).
* **Open (essay) questions** are self-assessed against a model answer; the app cannot
  grade free text.
* **Fill-in questions** accept answers per blank. For a question with two valid
  readings (unit 8 review Q1 (د)), a mix of the two readings is also accepted.
* **3D in landscape** is usable but tight on phones. The scenes were framed for portrait
  first.
* **Scene readouts** show numbers only. Text states such as "forward bias" appear as
  labels inside the scene.
* **Scene runtime limits** that scene authors work around:
  * colour mixes take two colours only;
  * there is no additive (glow) blending;
  * a tour step sets the clock but the animation keeps running, so a readout tied to
    that moment drifts unless the step pauses;
  * a plot's moving marker follows its first function (documented in the SPEC).
* **Where the book and a scene disagree:** a scene uses the correct physics and its
  description names the difference, while the lesson text and the book's own questions
  keep the printed version. The clearest case is the solar cell (unit 8 lesson 6): the
  book marks the top grid positive, the scene shows it negative, and the book's layer
  exercise uses the book's labels.
* **Mathematics, chemistry and biology** (in addition to the points above):
  * Answers to book questions are ours; none of these books prints answers. Mathematics
    answers were checked symbolically.
  * About half of the mathematics questions (623) are open proofs or derivations, which
    students self-assess against a worked model answer.
  * Some figure crops include caption or neighbouring text, or lose small axis labels.
  * A few scene values are constructed, not from the book, and are labelled in the
    scene: the Red Sea spreading rate («قيم للتوضيح»), the time gap at an unconformity
    («تقريبية»), and the two middle codons of the translation example.
  * Readouts that cannot be hidden per mode were fixed where a reviewer flagged them; a
    few scenes may still show a value that does not apply in one mode. Sliders cannot be
    hidden per mode yet (for example the fault-throw slider in the Fig 24 mode of the
    relative-dating scene).
  * Biology's package is 41 MB because its original PDF is 32 MB; it was deliberately
    not recompressed.
* **Grade 9 books** (in addition to the general points above):
  * Answers to book questions are ours; these books print none. Math answers were
    checked by computer (sympy).
  * Many questions are self-assessed: proofs, drawings and explanations. Drawing
    questions describe the expected drawing in words.
  * Some math stems have a rounding instruction («قرّب الناتج لأقرب جزء من مئة») that
    the book does not print; it was added so numeric answers can be checked.
  * Where the book's question is ambiguous or its key unknown, the answer follows the
    lesson and the explanation says so. Examples:
    * the 47 % radiation-budget item;
    * the thread-strength order;
    * a cattle breed with «غزارة الصوف» (a sheep trait);
    * a grouped-table median that depends on the chosen first class.
  * The anthem and contents pages are not transcribed; they are in the original pages.
    Photo questions inside activities are kept in the lesson text, not made into quiz
    items.
  * Several scene values are illustrative and labelled as such. Examples: a kidney's
    180 L/day of filtrate, potato shoots at day 9, the electric bell's model scales,
    and numbers in the HIV, dialysis and acid-rain scenes.
  * Nine proposed scene features were not built, and the scenes work without them.
    Examples: a maternal-age slider in the nondisjunction scene, a honey extractor not
    in the book, and preset buttons in the transformation scenes (sliders instead).
  * One figure crop (math part 1, figure 1-21) may clip part of an axis label.

* **Not done:** text-to-speech, search across all books, sync between devices, a desktop
  or web reader. The format library (`android/format`) is pure Kotlin and could be reused
  for a desktop or web reader.

## 8. Making more books

* `format/SPEC.md` is the normative specification: package layout, every block,
  question and test type, the QMath equation language, QScene, page linking, includes,
  validation and versioning. `format/GUIDE.ar.md` is the Arabic introduction.
* `tools/qbook.py validate|pack|info|pages` needs only Python 3 with no extra packages.
  `tools/scene_shot.sh` previews a scene headlessly.
* `prompt/PROMPT.md` is the reusable prompt: a student attaches a textbook PDF and,
  optionally, `SPEC.md` and `qbook.py`, and Claude produces an importable `.qbook` in
  phases. It requires faithful transcription, labelled additions and honest
  completeness notes.
* `books/physics-12/`, `books/mathematics-12/`, `books/chemistry-12/` and `books/biology-12/` show complete real
  conversions: sources, notes, and the briefs used for the conversion and verification agents.

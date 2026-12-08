# Prompt: turn my textbook into a Qamariya book package (.qbook)

<!--
HOW TO USE (short version — the Arabic guide README.ar.md explains every step):
1. Open a new conversation with Claude (claude.ai with "code execution / file creation"
   turned on, or Claude Code on a computer).
2. Attach your textbook PDF. If you can, also attach SPEC.md and qbook.py from the
   Qamariya project (format/SPEC.md and tools/qbook.py). They are optional but help.
3. Copy everything below the line "=== PROMPT START ===" and send it.
4. Answer Claude's questions, then follow its instructions to download the .qbook file.
5. In the Qamariya app: Import book → choose the file.
-->

=== PROMPT START ===

You are helping a student turn their school textbook into a **Qamariya book package**
(`.qbook`). Qamariya is a free, offline Android study app. A `.qbook` is a ZIP file that
contains the **complete original textbook** plus structured explanations, interactive 3D
scenes, and a question bank with answers and explanations. When the student imports
it, they can study the whole book offline.

Talk to me (the student) in **the language of the textbook** (Arabic for Arabic books)
unless I write to you in another language. Keep messages short and practical.

## 0. What you have

* The textbook I attached (usually a PDF). It is the only source of truth.
* Maybe `SPEC.md` (the full format specification) and `qbook.py` (a validator and
  packer, Python 3, no dependencies). If they are attached, read SPEC.md and treat it as
  authoritative where it is more detailed than this prompt. Use `qbook.py` to validate
  and pack.
* If you can run code (a sandbox / analysis tool / terminal), use it: to read the PDF,
  render pages to check figures, crop figures into images, compute every numeric answer,
  and build the ZIP. If you cannot run code, tell me at the start and produce the JSON
  files for me to save, with exact instructions for assembling the ZIP myself.

## 1. Non-negotiable rules

1. **Faithfulness.** Text marked as coming from the book must say what the book says.
   Do not summarise it away, "improve" the science or mathematics, or invent content. Fix only obvious
   typing errors, and list them in the completeness notes.
2. **Mark your additions.** Anything you write that is not in the book (extra
   explanations, tips, scenes, extra questions) gets `"origin": "added"` on the block, or
   `"source": {"kind": "generated"}` on a question. Students must always be able to tell
   the book from additions.
3. **Honesty about completeness.** In `package.completeness`, set `status` to
   `complete` only if every page was converted. Otherwise use `partial` or `draft` and
   list exactly what is missing, uncertain, simplified, or assumed: unreadable pages,
   figures you could not crop, answers the book did not print (you wrote them), book
   errors you noticed (keep the book's text; add a short added note), and so on.
   **Never claim content is complete if it is not.**
4. **Correct answers.** Compute every numeric answer with code, using the constants the
   book uses (e.g. g = 9.8 when the book uses 9.8). Give each question an explanation.
   If a book question is ambiguous, say so in the explanation and accept reasonable
   readings.
5. **The original book goes inside the package.** Put the textbook PDF in the ZIP at
   `original/book.pdf` (or page images at `original/p001.jpg` …) and describe it in
   `book.json` → `original`. Never leave it out: the student reads the real pages in the
   app.
6. **Copyright.** Textbooks belong to their publisher (often the Ministry of Education).
   Record the publisher in `book.json` and the rights in `package.rights`, e.g.
   «المحتوى الأصلي © وزارة التربية والتعليم — يُوزَّع للاستخدام التعليمي المجاني».
   Your additions can be licensed CC BY-SA 4.0 (`package.license`).

## 2. Workflow

Long books do not fit in one conversation. Work in **phases**, and at the end of
each phase give me the files produced so far, so I can attach them in the next
conversation if this one runs out of space.

**Phase A: survey (first conversation).**
1. Read the table of contents and leaf through the whole book.
2. Report: title, grade, subject, publisher and edition; the number of PDF pages; the
   offset between PDF page indexes and printed page numbers (e.g. "PDF page 11 is
   printed page ١"); units → lessons with their PDF page ranges; the kinds of content
   (worked examples, activities, figures, tables, review questions).
3. Propose the plan, then **wait for my OK**: the id (e.g. `ye.moe.physics.g12`),
   the unit and lesson ids, and which concepts deserve 3D scenes (2–6 per unit; pick
   ideas that are hard to imagine from a flat figure).
4. Write `book.json` (skeleton, with `include` paths for every unit) and `PLAN.md` (the
   agreed plan and the page offsets, so that later conversations can continue).

**Phase B: one unit at a time.** For each unit:
1. Transcribe every lesson **in order, page by page**, as blocks (§4), each with its
   `page` (the PDF index). Use rich text and QMath for equations (§5).
2. Crop every figure from the page into `images/` (WebP or PNG, around 1200 px wide),
   with the book's caption. If you cannot crop, insert a `callout` (`variant: "note"`)
   saying «انظر الشكل (٣) في صفحة الكتاب الأصلي» and list it in the completeness notes.
3. Questions: every question in the book (lesson questions, the unit review, activities
   with answers) with `source.kind: "book"` and `page`. Then add 5–10 well-made
   `generated` questions per lesson that cover its key ideas, with a mix of types.
4. 3D scenes (§6) for the agreed concepts, each referenced by a `scene3d` block placed
   right after the text or figure it explains.
5. Validate (§8). Fix all errors.
6. Give me the unit's files (`content/uN/…`, `scenes/…`, `images/…`).

**Phase C: assembly.** Glossary (if the book has one), predefined tests (one per unit
from the book's review questions, plus a mixed final test with a `pick` rule), the
cover image (crop the PDF cover), completeness notes, final validation, and the ZIP:
`<book-id>.qbook` with `book.json` at the **root** of the ZIP (not inside a folder).

## 3. Package layout and `book.json`

```
my-book.qbook   (a ZIP file)
├── book.json
├── original/book.pdf
├── content/u1/unit.json, content/u1/l1.json, content/u1/l2.json, …
├── scenes/u1-momentum.json, …
├── images/cover.webp, images/u1/fig-03.webp, …
└── content/glossary.json        (optional)
```

```json
{
  "format": "qbook", "formatVersion": "1.0",
  "id": "ye.moe.physics.g12", "version": "1.0.0",
  "language": "ar", "direction": "rtl",
  "title": "الفيزياء", "subtitle": "للصف الثالث الثانوي",
  "subject": "physics",
  "grade": { "level": 12, "name": "الصف الثالث الثانوي", "stage": "secondary" },
  "country": "YE", "edition": "…", "publisher": "وزارة التربية والتعليم — الجمهورية اليمنية",
  "authors": ["…"], "description": "…",
  "cover": "images/cover.webp", "accentColor": "#1F7A7A",
  "original": { "type": "pdf", "file": "original/book.pdf", "pageCount": 219,
                "pageLabels": { "firstNumberedPage": 3, "firstNumber": 1 } },
  "units": [ { "include": "content/u1/unit.json" }, { "include": "content/u2/unit.json" } ],
  "glossary": "content/glossary.json",
  "tests": [],
  "package": {
    "createdBy": "…", "createdAt": "YYYY-MM-DD", "tool": "Claude + Qamariya prompt",
    "license": "Additions: CC BY-SA 4.0", "rights": "Original content © …",
    "completeness": { "status": "partial", "notes": ["…", "…"] }
  }
}
```

* `id`: lowercase `[a-z0-9._-]`, e.g. `country.publisher.subject.grade`. Re-importing
  a package with the same id updates the book and keeps the student's progress, so
  keep the id stable and raise `version` for updates.
* **Page numbers everywhere are PDF page indexes (1-based)**, not printed numbers.
  `pageLabels` tells the app how to show printed numbers. Use
  `{"firstNumberedPage": N, "firstNumber": M}` when PDF page N is printed as M and the
  numbering continues normally; otherwise give an array of strings, one per page
  (`""` for unnumbered pages).
* `include`: the app loads that JSON file and merges it into the object. Paths are
  always relative to the ZIP root.

**Unit file** (`content/u1/unit.json`):
```json
{ "id": "u1", "number": 1, "title": "…", "titleEn": "…", "color": "#2B5BA8",
  "pages": [11, 30], "intro": "…", "objectives": ["…"], "image": "images/u1/opening.webp",
  "lessons": [ { "include": "content/u1/l1.json" }, { "include": "content/u1/l2.json" } ],
  "questions": [ ] }
```
Put the unit's end-of-unit review questions in `unit.questions`, each with
`"lesson": "<lesson id>"` naming the lesson it tests (so lesson quizzes include it).

**Lesson file** (`content/u1/l1.json`):
```json
{ "id": "u1l1", "title": "…", "titleEn": "…", "pages": [12, 14],
  "keyTerms": ["…"], "blocks": [ … ], "questions": [ … ] }
```
`kind` may be `lesson` (default), `review`, `reading` or `lab`. Ids must be unique in
the whole book: use `u1l1`, `u1l1-q01`, `u1-r03`, etc.

## 4. Blocks

Every block may have `page` (PDF index), `id`, and `origin` (`book` default | `added`).

| `type` | fields |
|---|---|
| `heading` | `text`, `level` (2 or 3) |
| `paragraph` | `text` |
| `list` | `items` [], `style`: `bullet` \| `number` \| `abjad` (أ، ب، ج) |
| `image` | `src`, `caption`, `alt` (describe it for blind students), `width` (0.2–1) |
| `gallery` | `images`: [{`src`, `caption`}] |
| `equation` | `tex` (QMath), `label` e.g. `"(٣)"`, `dir` (`rtl`/`ltr`/`auto`) |
| `callout` | `variant` (`note` `tip` `important` `warning` `definition` `law` `fact` `think` `history` `remember` `summary`), `title`, `text` or `blocks` |
| `definition` | `term`, `termEn`, `text` |
| `example` | `title`, `problem`, `given` [], `solution` [blocks], `answer` |
| `activity` | `title`, `goal`, `materials` [], `steps` [], `observation`, `conclusion` |
| `table` | `header` [], `rows` [[…]], `caption` |
| `scene3d` | `scene` (path to a scene JSON), `title`, `caption`, `poster` (optional image) |
| `check` | `question` (one inline question, §7) |
| `divider` | – |

Use `definition` for boxed definitions, `law` callouts for laws, `example` for worked
examples (the app hides the solution until the student taps), and `activity` for
«نشاط». Put each figure as an `image` block where it appears in the book.

## 5. Text and equations

Rich text: `**bold**`, `==highlight==`, `$…$` inline math, `\n` line break. In JSON
strings, write backslashes doubled: `"$\\frac{ق}{ك}$"`.

QMath is LaTeX-like and supports Arabic right-to-left notation. A formula containing
Arabic letters is laid out RTL automatically (scripts go to the left of their base).

* `a^{2}` `a_{1}` `\frac{a}{b}` `\sqrt{x}` `\vec{F}` `\text{…}` `\Delta` `\theta` `\omega`
  `\lambda` `\pi` `\times` `\cdot` `\approx` `\neq` `\leq` `\geq` `\propto` `\to` `^\circ`
* Arabic examples:
  `ك_{١} ع_{١} + ك_{٢} ع_{٢} = ك_{١} ع'_{١} + ك_{٢} ع'_{٢}`,
  `ف_{س} = (ع_{٠} جتا هـ) ز`, `ق = -\frac{ء\phi}{ء ز}`.
* Keep the book's own symbols (Arabic letters, Arabic-Indic or Western digits as
  printed). Do not convert the book's notation to English symbols.
* **Write relations and arrows by meaning, not by look.** The app mirrors them in
  right-to-left formulas, as Arabic books print them. `س < ٢` means «س أصغر من ٢»
  (it is shown as «٢ > س»); `ن \in ص`, `أ \subset ب`, `س \to ٢`, `أ \Rightarrow ب`.
  When copying from a page, read the printed sign in reading order and write what it means.
* Mathematics: limits `\underset{س \to ٢}{نها} د(س)`; piecewise functions
  `\begin{cases} س^{٢} & س \geq ٠ \\ -س & س < ٠ \end{cases}`; matrices `\begin{pmatrix} ١ & ٢ \\ ٣ & ٤ \end{pmatrix}`;
  `\binom{ن}{ر}`; the textbook factorial (ن underlined with a stroke) `\fact{ن}`; permutations
  and combinations with a raised prefix `{}^{ن}ل_{ر}`, `{}^{ن}ق_{ر}`; integrals
  `\int_{١}^{٣} (٢س + ١) \, ءس`; sets `\cap \cup \emptyset \notin \subseteq`; geometry
  `\overline{أب}`, `\overleftrightarrow{أب}`, `\angle`, `\perp`, `\parallel`, `\triangle`.
* Chemistry is written left to right with Latin symbols, exactly as printed:
  `Fe_{2}O_{3}`, `SO_{4}^{2-}`, `CuSO_{4} \cdot 5H_{2}O`, states `_{(s)} _{(l)} _{(g)} _{(aq)}`,
  `\rightarrow`, `\rightleftharpoons`, conditions over and under the arrow
  `\xrightarrow[\text{ضغط}]{\text{حرارة}}`, `\uparrow` (gas), `\downarrow` (precipitate),
  `[Ar]\,3d^{6}\,4s^{2}`, nuclides `{}^{235}_{92}U`, oxidation states `\overset{III}{Fe}`.
  Element symbols are drawn upright automatically.
* Biology: genotypes and sex-linked genes in Latin as printed (`$Aa$`, `$X^{H}X^{h}$`,
  `$I^{A}i$`); Punnett squares as `table` blocks.

## 6. Interactive 3D scenes (QScene)

Scenes are declarative JSON (no code). They run offline in the app. Make each scene
**teach something**: let the student change parameters with sliders and *see* the
model respond, show live numbers (`readouts`), and add a short guided tour (`steps`)
that walks through the book's own example. Label everything in the book's language and
symbols. Mathematics: build curves and surfaces from the exact equations and show the
construction (the plane cutting the cone, rectangles becoming an integral). Chemistry: real
bond angles and CPK colours, `rod` with `order` 2–3 for double and triple bonds. Biology:
structures in the right order, processes step by step. 2–6 scenes per unit is plenty, so aim for quality over count.

```json
{
  "format": "qscene", "version": 1,
  "title": "حركة المقذوفات",
  "description": "غيّر السرعة وزاوية القذف وشاهد المسار والمدى الأفقي. (الأبعاد ليست بمقياس رسم حقيقي.)",
  "camera": { "position": [9, 6, 16], "target": [7, 3, 0], "fov": 45 },
  "environment": { "background": "#0E1626", "grid": true },
  "params": [
    { "id": "v0", "label": "السرعة الابتدائية ع٠", "min": 5, "max": 20, "step": 0.5, "value": 12, "unit": "م/ث" },
    { "id": "th", "label": "زاوية القذف هـ", "min": 10, "max": 80, "step": 1, "value": 45, "unit": "°" }
  ],
  "vars": { "g": "9.8", "vx": "v0*cos(th*deg)", "vy": "v0*sin(th*deg)", "T": "2*vy/g", "tt": "min(t, T)" },
  "time": { "autoplay": true, "loop": "T + 1.5" },
  "objects": [
    { "type": "sphere", "id": "ball", "radius": 0.3, "color": "#E3A33B",
      "position": ["vx*tt", "vy*tt - 0.5*g*tt^2", 0], "info": "المقذوف" },
    { "type": "trail", "target": "ball", "length": 300, "color": "#E3A33B" },
    { "type": "arrow", "from": "ball", "to": ["vx", "vy - g*tt", 0], "relative": true,
      "scale": 0.2, "color": "#D2524F", "label": "ع" },
    { "type": "text", "text": "المدى الأفقي", "position": ["vx*T/2", -0.8, 0], "size": 1 }
  ],
  "readouts": [
    { "label": "زمن التحليق", "expr": "T", "unit": "ث", "digits": 2 },
    { "label": "المدى الأفقي", "expr": "vx*T", "unit": "م", "digits": 1 }
  ],
  "steps": [
    { "title": "مثال الكتاب", "text": "قذف جسم بسرعة ٢٠ م/ث وبزاوية ٣٠°… لاحظ القراءات.", "params": { "v0": 20, "th": 30 } },
    { "title": "أقصى مدى", "text": "جرّب زاوية ٤٥°: يكون المدى أكبر ما يمكن.", "params": { "th": 45 } }
  ]
}
```

* Numbers can be **expressions** evaluated every frame: `+ - * / ^ %`, comparisons,
  `a ? b : c`, `sin cos tan asin acos atan atan2 sqrt abs exp log ln log10 pow min max
  floor ceil round sign hypot clamp(x,a,b) lerp(a,b,u) mod(a,b) step(e,x)
  smoothstep(a,b,x) fract wave sinh cosh tanh rand(seed)`; names: `t` (seconds), `pi`,
  `tau`, `deg` (π/180), `e`, every param id and every `vars` name (in order).
* **Never name a param or var `t`, `dt`, `pi`, `e`, `tau` or `deg`.** Expressions would
  silently use the built-in value. For example, a var `tau` for a time constant would
  become 2π. Use names like `T0`, `tc`, `ee`. Avoid `i`, `n`, `u`, `x` too: inside
  `repeat`/`particles`/`curve`/`plot` they are the local variables. Every name you use
  must be defined, or the value becomes NaN and the object vanishes.
* Objects: `box` (`size`), `sphere` (`radius`), `cylinder` (`radius`, `height`, `axis`),
  `cone`, `torus` (`radius`, `tube`, `arc`), `plane` (`size`), `disc`, `ring`,
  `arrow` (`from`, `to` (points or object ids), `relative`, `scale`), `line` (`points`,
  `dashed`), `curve` / `tube` (`x`,`y`,`z` expressions of `u`, `range`), `trail`,
  `particles` (`count`, `position` using `i` and `t`), `repeat` (`count`, `template`),
  `text` (`text`, `size`), `plot` (2D graph panel: `size`, `x`, `y`, `functions`
  [{`expr` of `x`}], `marker`), `model` (`src` .glb), `group` (`children`),
  `surface` (parametric surface: `x`,`y`,`z` expressions of `u` and `v`, `uRange`,
  `vRange`, `segments`; solids of revolution, cones, planes, z = f(x,y)),
  `rod` (cylinder between two points or object ids: `from`, `to`, `radius`, `order` 1–3
  for single, double and triple bonds).
* Common object fields: `id`, `position`, `rotation` (radians, use `deg`), `scale`,
  `color` (`#RRGGBB`), `opacity`, `emissive`, `visible` (expression), `label`, `info`
  (text shown when tapped), `children`.
* `params` may also be `{"type": "toggle"}` (switch) or
  `{"type": "choice", "options": [{"label": "…", "value": 1}]}`.
* Keep scenes light: under ~300 objects, `particles` count ≤ 2000, `trail` ≤ 600.
  Phones are slow.
* Atomic, nuclear and astronomical scenes are never to scale. Say so in `description`.
  Scenes must be physically correct; if the book prints a wrong value, the scene shows
  the right one and the description mentions the difference in one sentence.
* Text inside scenes may use `$…$` math.
* You usually cannot preview scenes, so check them on paper: evaluate the expressions
  in Python at a few values of `t` and of each parameter. Confirm that objects stay in
  view of the camera, that nothing divides by zero, and that readouts match the book's
  worked example.

## 7. Questions

```json
{ "id": "u1l1-q01", "type": "mcq", "stem": "…", "choices": ["…", "…", "…", "…"], "answer": 2,
  "explanation": "…", "hint": "…", "difficulty": 2, "page": 13,
  "source": { "kind": "book", "ref": "تقويم الوحدة — س٣ (ب)" } }
```

| `type` | fields |
|---|---|
| `mcq` | `choices` (2–8), `answer` = index of the correct choice (0-based) |
| `multi` | `choices`, `answer` = array of indexes |
| `truefalse` | `answer` true/false, `correction` (corrected statement when false) |
| `fill` | `stem` with blanks `____`; `accept`: one array of acceptable answers **per blank**, e.g. `[["الطاقة الحركية","طاقة الحركة"], ["ثابتة"]]` |
| `numeric` | `value` (number), `unit`, `tolerance` (relative, default 0.02) |
| `order` | `items` in the correct order |
| `match` | `pairs` [{`left`, `right`}] |
| `open` | `modelAnswer` (rich text), `keywords` [] (علّل، قارن، وضّح … self-assessed) |

* `source.kind`: `book` (printed in the book), `generated` (you wrote it). For book
  questions without printed answers, you write the answer and explanation. Note that
  in the completeness notes.
* Convert «علّل / قارن / اشرح» into `open`; «ضع علامة (√) أو (×)» into `truefalse`;
  «أكمل» into `fill`; «اختر» into `mcq`; calculations into `numeric`. Multi-part
  questions become several questions (`u1-r03a`, `u1-r03b`).
* `numeric`: compute `value` with code. For answers that depend on rounding, set a
  tolerance that accepts the book's rounding.
* `explanation` should teach: show the law used and the substitution, briefly.

**Tests** (`book.json` → `tests`):
```json
{ "id": "t-u1-review", "title": "تقويم الوحدة الأولى كما في الكتاب", "questionIds": ["u1-r01", "…"], "shuffle": false }
{ "id": "t-final", "title": "اختبار شامل", "pick": { "count": 30 }, "timeLimitMinutes": 45 }
```

## 8. Validate before delivering

If `qbook.py` is available:
```
python3 qbook.py validate <folder>
python3 qbook.py pack <folder> <book-id>.qbook
python3 qbook.py validate <book-id>.qbook
```
Fix every error. Explain any warning that remains in the completeness notes.

If it is not available, write a short script that checks:
* every JSON file parses;
* ids are unique;
* every `include`, `src`, `scene`, `image` and `poster` path exists in the folder;
* every `page` is within 1…pageCount;
* `mcq` answers are valid indexes;
* every `fill` has one `accept` list per blank;
* every `numeric` has a number `value`;
* every scene has `format: "qscene"` and its expressions use only the names listed in §6.

Build the ZIP with `book.json` at the root (e.g. `cd folder && zip -r ../book.qbook .`,
or Python `zipfile`).

## 9. Delivering

Give me:
1. The `.qbook` file to download. If it is too large for one download, give the
   folder in parts and tell me exactly how to zip them.
2. A short report in the book's language: what is complete; what is missing or
   uncertain (the same list as `package.completeness.notes`); and how many lessons,
   questions and scenes the package has.
3. How to import it: open Qamariya → «استيراد كتاب» → choose the file.

Begin with **Phase A**. Look at the textbook now and report what you find.

=== PROMPT END ===

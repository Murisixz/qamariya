# QBook — the Qamariya Book Package Format

**Version 1.0** · Status: stable draft · License of this document and the schemas: MIT

QBook is an open, offline-first file format for interactive school textbooks.
One `.qbook` file carries **everything** a student needs to study a book with no
internet connection:

* the **complete original textbook** (PDF or page images), page for page;
* book metadata, units and lessons;
* explanations written as structured, re-flowable content (text, equations, figures,
  worked examples, activities, tables …);
* images and **interactive 3D scenes** (declarative scenes and glTF models);
* a **question bank** with answers and explanations, plus predefined tests;
* a glossary, and links between every piece of content and the original page it explains.

The format is designed so that a teacher, a ministry, or a student with an AI
assistant can produce a package with nothing more than a text editor and a ZIP tool,
and so that any app (not only Qamariya) can read it.

> Arabic summary: انظر `GUIDE.ar.md` للحصول على دليل عربي مبسّط لهذا التنسيق.

---

## 1. Container

| Item | Rule |
|---|---|
| File extension | `.qbook` |
| Container | ZIP archive (Deflate or Store). ZIP64 allowed. |
| Media type (unofficial) | `application/vnd.qamariya.book+zip` |
| Entry point | `book.json` at the **root** of the archive (required) |
| Paths | Relative, `/`-separated, case-sensitive, UTF-8. No leading `/`, no `..`, no `\`. |
| Text encoding | UTF-8 (BOM tolerated). JSON must be valid RFC 8259 JSON. |
| Size | No hard limit. Apps should support at least 1 GB packages. |

A text-only package may also be distributed as a bare `book.json` file; apps should
accept it and treat every asset reference as missing.

### Recommended layout

```
my-book.qbook
├── book.json                  ← manifest (required)
├── original/
│   └── book.pdf               ← the complete original textbook (or page images)
├── content/
│   ├── u1/unit.json           ← a unit (may be inline in book.json instead)
│   ├── u1/l1.json             ← a lesson with its blocks and questions
│   └── …
├── questions/…                ← optional extra question files
├── scenes/*.json              ← 3D scenes (QScene format, §8)
├── models/*.glb               ← optional glTF 2.0 binary models
├── images/*.webp|png|jpg|svg  ← figures, covers
└── glossary.json              ← optional
```

The layout is a recommendation; only `book.json` has a fixed location. Every other
file is found through paths written in JSON.

### 1.1 Includes (splitting JSON across files)

Any **unit** or **lesson** object may contain `"include": "<path>"`. The app loads that
JSON file (which must contain an object) and merges it into the referencing object;
keys written in the referencing object take precedence. Includes may nest (a unit file
may include lesson files). Paths inside an included file are always relative to the
**archive root**, never to the including file.

Fields that hold arrays of things (`questions`, `glossary`, `tests`) may be given either
inline as an array, or as a path string to a JSON file containing that array (or an
object with that same key holding the array).

```json
"questions": "questions/unit1-review.json"
```

---

## 2. `book.json`

```json
{
  "format": "qbook",
  "formatVersion": "1.0",
  "id": "ye.moe.physics.g12",
  "version": "1.0.0",
  "language": "ar",
  "direction": "rtl",
  "title": "الفيزياء",
  "subtitle": "للصف الثالث الثانوي",
  "subject": "physics",
  "grade": { "level": 12, "name": "الصف الثالث الثانوي", "stage": "secondary" },
  "country": "YE",
  "edition": "١٤٣٨هـ / ٢٠١٧م",
  "authors": ["…"],
  "publisher": "وزارة التربية والتعليم — الجمهورية اليمنية",
  "description": "…",
  "cover": "images/cover.jpg",
  "accentColor": "#1F7A7A",
  "original": { "type": "pdf", "file": "original/book.pdf", "pageCount": 219,
                "pageLabels": { "firstNumberedPage": 3, "firstNumber": 1 } },
  "units": [ { "include": "content/u1/unit.json" } ],
  "glossary": "glossary.json",
  "tests": [],
  "questions": [],
  "package": {
    "createdBy": "…", "createdAt": "2026-12-07", "tool": "…",
    "license": "…", "rights": "…",
    "completeness": { "status": "partial", "notes": ["…"] }
  }
}
```

| Field | Type | Req. | Meaning |
|---|---|---|---|
| `format` | `"qbook"` | ✔ | Magic value. |
| `formatVersion` | string | ✔ | `"1.0"`. Apps accept any `1.x` and ignore unknown fields. |
| `id` | string | ✔ | Globally unique book id, `[a-z0-9._-]`, 3–100 chars. Reverse-DNS style recommended: `country.publisher.subject.grade`. Importing a package with an existing id **updates** that book and keeps the student's progress. |
| `version` | string | ✔ | Package content version, e.g. `1.0.0`. |
| `language` | BCP-47 | ✔ | Main content language (`ar`, `en`, …). |
| `direction` | `rtl`\|`ltr` | – | Default text direction; default from `language`. |
| `title` | string | ✔ | Book title. |
| `subtitle`, `subject`, `edition`, `publisher`, `description`, `country` | string | – | Descriptive metadata. `country` is ISO-3166 alpha-2. |
| `grade` | object | – | `level` (integer, 1–12 for school grades), `name`, `stage` (`primary`\|`basic`\|`secondary`\|`university`\|`other`). Used to group books in the library. |
| `authors` | string[] | – | |
| `cover` | path | – | Cover image (portrait, ~2:3 recommended). |
| `accentColor` | `#RRGGBB` | – | Accent colour used by the app for this book. |
| `original` | object | – | The original textbook (§3). Strongly recommended. |
| `units` | Unit[] | ✔ | At least one unit (§4). |
| `glossary` | Term[] \| path | – | §9. |
| `questions` | Question[] \| path | – | Book-level questions not tied to a unit (e.g. final review). |
| `tests` | Test[] \| path | – | Predefined tests (§7.4). |
| `source` | object | – | Where the book comes from, shown by apps at the end of the book: `name` (the issuing body or author, as printed in the book), `evidence` (where that was read, e.g. the cover), `pdf` (where the original PDF file comes from), `pdfUrl`, `pdfEvidence`. **Only state what the PDF or its file shows; never guess.** A missing `name` or `pdf` is displayed as «المصدر غير معروف». |
| `package` | object | – | Provenance: `createdBy`, `createdAt`, `tool`, `license`, `rights`, `sourceUrl`, and `completeness` (`status`: `complete`\|`partial`\|`draft`, `notes`: string[]). Producers **must** be honest here: list anything that could not be extracted or created. |

---

## 3. The original textbook (`original`)

The original pages are the backbone of the package: everything else links to them.

```json
"original": {
  "type": "pdf",
  "file": "original/book.pdf",
  "pageCount": 219,
  "pageLabels": { "firstNumberedPage": 3, "firstNumber": 1 }
}
```

```json
"original": {
  "type": "images",
  "pages": ["original/p001.jpg", "original/p002.jpg", "…"],
  "pageLabels": ["الغلاف", "", "١", "٢", "…"]
}
```

| Field | Meaning |
|---|---|
| `type` | `pdf` (one PDF file) or `images` (one image per page, in reading order). |
| `file` | PDF path (when `type` = `pdf`). Must not be encrypted or password-protected. |
| `pages` | Ordered image paths (when `type` = `images`). |
| `pageCount` | Number of pages (informative; apps trust the file). |
| `pageLabels` | Printed page numbers. Either an array of strings (one per page, `""` = unnumbered), or `{ "firstNumberedPage": N, "firstNumber": M }` meaning *original page N is printed as M* (labels before N are empty). |
| `pageImages` | Optional (`type` = `pdf`): `{ "1": "images/original/p001.webp", … }`, pre-rendered images of pages whose appearance depends on PDF **annotations** (for example covers stored as stamp annotations). Many platform renderers, including Android's, draw page content but not annotations, so apps show these images for the listed pages. The PDF itself stays unchanged. `tools/build_book.py` adds them automatically. |

**Page numbers everywhere in the format are original page *indexes*: 1-based positions
in the PDF / image list**, not the printed numbers. Apps display the printed label when
available. (Example: in the sample physics book, index 11 is printed page ٩.)

### 3.1 Linking content to original pages

* `unit.pages`, `lesson.pages`: `[first, last]` range of original pages it covers.
* Every block (§5) may have `"page": n` — the original page the block comes from.
* Questions may have `"page": n` (or `source.page`).
* Scenes referenced by a `scene3d` block inherit the block’s page.

From these, apps build a **page map**: for any original page they can list the lessons,
3D scenes, figures and questions related to it, and from any lesson block they can jump
to the original page.

---

## 4. Units and lessons

```json
{
  "id": "u1",
  "number": 1,
  "title": "كمية التحرك والمقذوفات",
  "titleEn": "Momentum and Projectiles",
  "color": "#2B5BA8",
  "pages": [11, 30],
  "intro": "rich text",
  "objectives": ["rich text", "…"],
  "image": "images/u1-cover.webp",
  "lessons": [
    { "id": "u1l1", "title": "كمية التحرك", "include": "content/u1/l1.json" }
  ],
  "questions": [ ],
  "blocks": [ ]
}
```

**Unit** fields: `id` ✔ (unique in the book, `[A-Za-z0-9_-]`), `title` ✔, `number`,
`kind` (`unit`, the default; `front` for unnumbered front matter such as a preface; `back` for an
appendix: readers label these «تمهيد» / «ملحق» and do not count them when numbering units
that have no `number`), `titleEn`, `color`, `pages`, `intro`, `objectives`, `image`, `lessons` ✔ (array, may be
empty), `questions` (unit-level questions, e.g. the end-of-unit review), `blocks`
(optional unit introduction content).

**Lesson** fields:

| Field | Req. | Meaning |
|---|---|---|
| `id` | ✔ | Unique in the whole book. |
| `title` | ✔ | |
| `titleEn`, `summary`, `pages`, `objectives`, `keyTerms` | – | `keyTerms` is a string array. |
| `kind` | – | `lesson` (default), `review` (unit review/assessment), `reading` (enrichment), `lab`. |
| `blocks` | ✔ | Ordered content blocks (§5). |
| `questions` | – | Questions belonging to this lesson (§7). |

---

## 5. Content blocks

A lesson is an ordered array of blocks. Every block is a JSON object with a `type`.

Common optional fields on **every** block:

| Field | Meaning |
|---|---|
| `id` | Block id (unique in the lesson), for deep links. |
| `page` | Original page index the block comes from (§3.1). |
| `origin` | `book` (default: faithful to the original) or `added` (written by the package author — apps show it with an “added explanation” marker so students can tell the difference). |

| `type` | Fields | Notes |
|---|---|---|
| `heading` | `text`, `level` (2 or 3) | Section headings inside a lesson. |
| `paragraph` | `text` | Rich text (§6). |
| `list` | `items` (rich text[]), `style`: `bullet`\|`number`\|`abjad` | `abjad` numbers with أ، ب، ج، د … |
| `image` | `src` ✔, `caption`, `alt`, `credit`, `width` (0.2–1.0 of column) | PNG, JPEG, WebP, GIF (first frame) or SVG. |
| `gallery` | `images`: [{`src`, `caption`}] | |
| `equation` | `tex` ✔, `label`, `caption`, `dir` (`rtl`\|`ltr`\|`auto`) | Display equation in QMath (§6.2). `label` is shown as the equation number, e.g. `"(٣)"`. |
| `callout` | `variant`, `title`, `text` or `blocks` | `variant`: `note`, `tip`, `important`, `warning`, `definition`, `law`, `fact`, `think`, `history`, `remember`, `summary`. |
| `definition` | `term` ✔, `termEn`, `text` ✔ | A defined term. Apps may add it to the glossary. |
| `example` | `title`, `problem` ✔ (rich text), `given` (rich text[]), `solution` (Block[]) ✔, `answer` (rich text) | Worked example. Apps hide the solution until the student asks for it. |
| `activity` | `title`, `goal`, `materials` (rich text[]), `steps` (rich text[]), `observation`, `conclusion` | Experiments / classroom activities (نشاط). |
| `table` | `header` (rich text[]), `rows` (rich text[][]), `caption` | |
| `scene3d` | `scene` ✔ (path to a QScene file **or** an inline QScene object), `title`, `caption`, `poster` (image path), `height` (dp hint) | Interactive 3D (§8). |
| `model3d` | `src` ✔ (`.glb`/`.gltf`), `title`, `caption`, `autoRotate` | Shorthand for a scene showing one glTF model. |
| `check` | `question` (Question) or `questionId` | An inline “check your understanding” question. |
| `divider` | – | |

**Forward compatibility.** Apps must skip block types they do not know. A producer may
add `"fallback": "rich text"` to any block; apps that skip the block show the fallback.

---

## 6. Text

### 6.1 Rich text

Strings marked *rich text* support a deliberately tiny markup:

| Markup | Meaning |
|---|---|
| `**bold**` | Bold. |
| `==highlight==` | Highlighted key phrase. |
| `$ … $` | Inline math in QMath (§6.2). A literal dollar sign is written `\$`. |
| `\n` | Line break. |

Everything else is plain text. Mixed Arabic/English text is laid out with the Unicode
bidirectional algorithm; no markup is needed for it.

### 6.2 QMath — equations

QMath is a small, LaTeX-like language rendered natively (no web view), designed for
**Arabic right-to-left physics and mathematics notation** as used in Arab school books.

* Expressions that contain Arabic letters are laid out **right-to-left** (the first
  token is on the right, scripts sit on the left of their base, brackets are mirrored).
  Expressions without Arabic letters are left-to-right. Override with the block’s `dir`.
* Whitespace between tokens produces a thin space (Arabic notation like `ك ع` relies on it).

| Syntax | Result |
|---|---|
| `a^{2}`, `a_{1}`, `a_{1}^{2}` | Superscript / subscript (single characters need no braces). |
| `\frac{a}{b}` | Fraction. |
| `\sqrt{x}`, `\sqrt[3]{x}` | Roots. |
| `\vec{F}` | Vector arrow over the argument. `\bar{x}`, `\hat{x}`, `\dot{x}` also exist. |
| `\text{…}` | Upright text inside math. |
| `( ) [ ] \{ \} \lvert \rvert` | Brackets (auto-sized around fractions). |
| `\alpha … \omega`, `\Delta`, `\Omega`, `\Phi`, `\Sigma`, `\Lambda`, `\Pi`, `\Gamma`, `\Theta`, `\Psi` | Greek letters (also `\varphi`, `\epsilon`, `\varepsilon`). |
| `\times \cdot \div \pm \mp \approx \neq \leq \geq \ll \gg \propto \infty \to \rightarrow \leftarrow \Rightarrow \leftrightarrow \degree \circ \partial \nabla \sum \int \prime` | Operators and symbols. `^\circ` gives a degree sign. |
| `\,` `\;` `\quad` `\qquad` | Spacing. |
| `\sin \cos \tan \log \ln` (also `\cot \sec \csc \arcsin \arccos \arctan \det \gcd`, `\operatorname{…}`) | Upright function names. (Arabic `جا`, `جتا`, `ظا`, `لو`, `لط`, `نها` are just Arabic words.) |
| `\binom{n}{r}` | Binomial coefficient: stacked in parentheses, no rule (e.g. `\binom{ن}{ر}`). |
| `\fact{n}` | Factorial as printed in Arabic textbooks: the argument underlined, with an upright stroke on the start side (`\fact{ن}`, `\fact{ن - ر}`). The modern `ن!` also works. |
| `{}^{a}X_{b}` | A left superscript on an empty group: permutations and combinations as printed (`{}^{ن}ل_{ر}`, `{}^{ن}ق_{ر}`) and nuclides (`{}^{235}_{92}U`). |
| `\overset{a}{b}`, `\underset{a}{b}` | Put `a` centred above / below `b`. Limits: `\underset{س \to ٢}{نها} د(س)`. |
| `\xrightarrow{a}`, `\xrightarrow[b]{a}`, `\xleftarrow{a}`, `\xrightleftharpoons{a}` | Long arrow with `a` above (and `b` below), e.g. a catalyst or condition over a reaction arrow. |
| `\begin{cases} a & b \\ c & d \end{cases}` | Piecewise definition with one brace: rows separated by `\\`, the value and its condition by `&`. |
| `\begin{matrix}`, `pmatrix` ( ), `bmatrix` [ ], `vmatrix` (determinant), `Bmatrix` { }, `array`, `aligned` | Grids, same `&` / `\\` syntax. |
| `\overleftrightarrow{أب}` | Double arrow over the argument (the line AB). `\overline{أب}` is a segment, `\vec{أب}` / `\overrightarrow{أب}` a vector or ray. |
| `\overarc{أب}` | An arc of a circle: a curved line over the argument («⌒أب»; also `\overparen`, `\wideparen`). |
| `\rightleftharpoons \longrightarrow \Longrightarrow \Leftarrow \implies \iff \mapsto` | Reaction and logic arrows. |
| `\emptyset \subseteq \supset \supseteq \ni \setminus \mid \cong \prod \bigcup \bigcap \odot` | Set, divisibility and geometry symbols. |
| `\left( … \right)` | Accepted and ignored (brackets size themselves); `\left.` means no bracket. |

Digits may be Western (`0-9`) or Arabic-Indic (`٠-٩`); they are shown as written (apps
may offer a display preference).

**Relations and arrows are written in their logical meaning, never as they look.** In a
right-to-left expression the reader mirrors them, exactly as Unicode bidi mirroring and Arabic
books do: `س < ٢` means «س أصغر من ٢» and is drawn «٢ > س»; `ن \in ص` is drawn «ص ∋ ن»;
`س \to ٢` («س تقترب من ٢») and `أ \Rightarrow ب` («أ يؤدي إلى ب») are drawn with ← and ⇐.
Mirrored: `< > \leq \geq \ll \gg \in \notin \subset \supset \subseteq \supseteq` and every horizontal
arrow. When copying from an Arabic book, read the printed glyph in reading direction and write
its meaning. Left-to-right expressions (chemical formulas in Latin letters such as
`2H_2 + O_2 \rightarrow 2H_2O`) are shown as written. Example (Arabic RTL):

```
ق = -\frac{ء\phi}{ء ز}            →  emf = −dΦ/dt in Arabic notation
ك_{١} ع_{١} + ك_{٢} ع_{٢} = ك_{١} ع'_{١} + ك_{٢} ع'_{٢}
```

---

## 7. Questions

### 7.1 Where questions live

| Location | Belongs to |
|---|---|
| `lesson.questions` | that lesson |
| `unit.questions` | that unit; add `"lesson": "<lessonId>"` to tie one to a lesson as well |
| `book.questions` | the whole book only |

A quiz built from a **lesson** selection uses the lesson’s questions plus unit-level
questions whose `lesson` matches. A **unit** selection uses all questions in the unit.
**Whole book** uses everything.

### 7.2 Question object

```json
{
  "id": "u1l1-q03",
  "type": "mcq",
  "stem": "rich text",
  "image": "images/…",
  "choices": ["…", "…", "…", "…"],
  "answer": 2,
  "explanation": "rich text, or an array of blocks",
  "hint": "rich text",
  "difficulty": 2,
  "points": 1,
  "page": 27,
  "source": { "kind": "book", "ref": "تقويم الوحدة، السؤال الثالث" },
  "tags": ["momentum"]
}
```

Common fields: `id` ✔ (unique in the book), `type` ✔, `stem` ✔, `image`, `scene`
(a scene path for a 3D-based question), `explanation` (strongly recommended: shown after
answering), `hint`, `difficulty` (1 easy – 3 hard), `points` (default 1), `page`,
`lesson` (only for unit-level questions), `tags`, and `source`:

* `source.kind`: `book` (question appears in the original book), `author` (written by
  the package author), `generated` (produced with AI assistance and reviewed by the
  producer). Apps display the origin.
* `source.ref`: human-readable reference (e.g. “تقويم الوحدة — س٣ (ب)”).
* Answers to `book` questions are written by the package producer unless the book
  printed them; say so in `package.completeness.notes`.

### 7.3 Question types

| `type` | Extra fields | `answer` | Auto-graded |
|---|---|---|---|
| `mcq` | `choices` (rich text[], 2–8), `shuffle` (default `true`) | index of the correct choice (0-based) | ✔ |
| `multi` | `choices`, `shuffle` | array of correct indexes | ✔ (all-or-nothing) |
| `truefalse` | `correction` (rich text: the corrected statement when false) | `true`/`false` | ✔ |
| `fill` | `stem` contains one or more `____` (4+ underscores) blanks; `accept`: string[][] — acceptable answers **per blank** | — | ✔ (normalised text match) |
| `numeric` | `value` ✔ (number), `tolerance` (relative; default `0.02`, or `0` when `absTolerance` is given), `absTolerance`, `unit` (shown next to the input). An answer is accepted when it is within the larger of the two. Give `absTolerance` alone for exact counts, years and integers (`"absTolerance": 0.5`). | — | ✔ |
| `order` | `items` (rich text[] in the **correct** order) | — | ✔ (app shuffles) |
| `match` | `pairs`: [{`left`, `right`}] (correct pairs) | — | ✔ (app shuffles right column) |
| `open` | `modelAnswer` ✔ (rich text or blocks), `keywords` (string[], optional) | — | self-assessed |

*Normalised text match* (for `fill`): case-insensitive; Arabic diacritics and tatweel
removed; `أ إ آ` → `ا`, `ى` → `ي`, `ة` → `ه`; Arabic-Indic digits → Western;
punctuation ignored, but mathematical symbols (`= < > ∪ ∩ ∈ ⊂ × ÷ √` …), the minus sign (`−` = `-`), the
prime (`ن′` = `ن'`, the complement), `%`, `°` and `/` are kept, and spacing around them does not matter
(`س=٣` = `س = ٣`, but `س ∪ ص` ≠ `س ∩ ص` and `−١/٦` ≠ `١/٦`); a leading «ال» is ignored on every word;
inner whitespace collapsed. When both the student's
answer and an accepted answer are plain numbers they are also compared **by value**, so `0.2`, `0.20`,
`٠٫٢` and `٠٫٢٠` are the same answer and an accept list needs only one spelling of a number.

*Open* questions (explain, compare, justify — “علّل، قارن، وضّح”) are shown with the
model answer after the student writes or thinks through an answer; the student marks
themselves right or wrong. Apps count them separately from auto-graded questions.

### 7.4 Tests

```json
"tests": [
  { "id": "t-u1", "title": "اختبار الوحدة الأولى", "description": "…",
    "questionIds": ["u1l1-q01", "u1-r05"], "timeLimitMinutes": 30, "shuffle": true }
]
```

A test is a fixed list of questions (by id). Alternatively `"pick": {"units": ["u1"],
"lessons": [], "count": 20, "types": ["mcq","truefalse"]}` describes a random draw.

---

## 8. Interactive 3D — QScene

3D content is **declarative JSON**, not code, so packages are safe to open and easy to
write. A QScene file:

```json
{
  "format": "qscene",
  "version": 1,
  "title": "مقذوف بزاوية",
  "description": "rich text shown under the scene",
  "camera": { "position": [8, 5, 12], "target": [4, 2, 0], "fov": 45 },
  "environment": { "background": "#0E1626", "grid": true, "axes": false },
  "params": [
    { "id": "v0", "label": "السرعة الابتدائية", "min": 5, "max": 20, "step": 0.5, "value": 12, "unit": "م/ث" },
    { "id": "th", "label": "زاوية القذف", "min": 10, "max": 80, "step": 1, "value": 45, "unit": "°" }
  ],
  "vars": { "g": "9.8", "vx": "v0*cos(th*deg)", "vy": "v0*sin(th*deg)", "T": "2*vy/g" },
  "time": { "autoplay": true, "loop": "T + 1", "speed": 1 },
  "objects": [
    { "type": "sphere", "id": "ball", "radius": 0.25, "color": "#E3A33B",
      "position": ["vx*min(t,T)", "max(0, vy*min(t,T) - 0.5*g*min(t,T)^2)", 0],
      "info": "المقذوف" },
    { "type": "trail", "target": "ball", "length": 400, "color": "#E3A33B" },
    { "type": "arrow", "from": "ball", "to": ["vx", "vy - g*min(t,T)", 0], "relative": true,
      "scale": 0.15, "color": "#B5383A", "label": "ع" }
  ],
  "readouts": [ { "label": "المدى الأفقي", "expr": "vx*T", "unit": "م", "digits": 1 } ],
  "steps": [ { "title": "…", "text": "…", "params": { "th": 30 } } ]
}
```

### 8.1 Values and expressions

Any numeric property may be a number **or an expression string**, evaluated every frame.
Expressions support numbers, `+ - * / % ^`, comparisons, `&& || !`, `a ? b : c`,
parentheses, and the functions `sin cos tan asin acos atan atan2 sqrt cbrt abs exp log
log10 log2 pow min max floor ceil round sign hypot clamp(x,a,b) lerp(a,b,u) mod(a,b)
step(edge,x) smoothstep(a,b,x) fract(x) wave(x) sinh cosh tanh ln rand(seed)` (`wave` = triangle
wave 0→1→0; `ln` = natural log; `rand(seed)` = repeatable pseudo-random number in [0,1) for a seed).
Names available: `t` (seconds since start, after `loop` wrapping), `pi`, `e`, `tau` (= 2π), `deg`
(= π/180), every `params` id, every `vars` name (evaluated in order, may refer to earlier
ones), inside `repeat` / `particles` the index variables (`i`, `j`, …, and `n`), `u` inside
`curve` / `tube` coordinates, and `x` inside `plot` functions. Axis defaults: `cylinder`, `cone`,
`torus`, `disc` and `ring` are built around `y`; `plane` faces `z`.

**Reserved names.** `t`, `dt`, `pi`, `e`, `tau` and `deg` must not be used as `params` ids or
`vars` names: expressions would read the built-in value, not yours. Do not use `i`, `n`, `u` or `x`
for a param or var that you also read inside `repeat`/`particles`/`curve`/`plot`, because
the local variable hides it there. A name that nothing defines evaluates to `NaN` (the object
disappears). The runtime reports both problems as warnings, and `tools/qbook.py validate`
reports reserved names as errors.

Size properties (`size`, `radius`, `radiusTop`, `radiusBottom`, `height`, `tube`, `arc`,
`innerRadius`, `outerRadius`) may also be expressions; the shape is rebuilt when they
change. `scale` is cheaper for sizes that change every frame.

### 8.2 Scene fields

| Field | Meaning |
|---|---|
| `camera` | `position`, `target`, `fov` (degrees), `zoom` (orthographic only), `type` (`perspective`\|`orthographic`), `autoRotate` (bool). **Frame the scene for a portrait phone** (about 420×860 with the tour panel open): the `fov` is the vertical angle there. On wider screens (landscape, tablets) the viewer moves its panels to the side and zooms in by up to 1.33× so the same content still fills the view; keep the important content inside the central ~60 % of the portrait height so nothing is cut off. |
| `environment` | `background` (colour), `grid` (bool or size), `axes` (bool or length), `light` (`studio`\|`soft`\|`night`), `fog`. |
| `params` | Sliders: `id`, `label`, `min`, `max`, `step`, `value`, `unit`. `type: "toggle"` makes a switch (value 0/1); `type: "choice"` with `options: [{label, value}]` makes buttons. |
| `vars` | Ordered derived quantities `name → expression`. |
| `time` | `autoplay` (default `true`), `speed`, `loop` (seconds or expression: `t` wraps), `max` (stop). |
| `objects` | Scene objects (§8.3). |
| `readouts` | Live values: `label`, `expr`, `unit`, `digits`, and optional `visible` (bool or expression, like an object's `visible`) to show a value only in the modes where it applies. |
| `steps` | Guided tour: each step has `title`, `text`, and optional `params` (values to set), `camera` (the first step's camera is used when the scene opens), `highlight` (object ids; highlighting a `group` or `repeat` highlights everything inside it; lines, curves, plots and labels are highlighted too), `time` (jump to t), `playing` (`true`/`false`: start or pause the animation). |
| `legend` | [{`color`, `label`}] key shown on screen. |

### 8.3 Objects

Common properties: `id`, `position` [x,y,z], `rotation` [x,y,z] (radians; use `deg`),
`scale` (number or [x,y,z]), `color` (`#RRGGBB`, or `{ "mix": ["#from", "#to"], "t": expr }`),
`opacity` (0–1), `emissive` (bool or colour: glows), `emissiveIntensity` (glow strength, number or
expression, default 0.9), `wireframe`, `visible` (bool or
expression), `label` (string or {`text`, `offset`: [x,y,z], `color`}), `info` (rich text
shown when the student taps the object), `children` (objects in the local frame).

| `type` | Specific properties |
|---|---|
| `box` | `size` [w,h,d] |
| `sphere` | `radius` |
| `cylinder` | `radius` (or `radiusTop`, `radiusBottom`), `height`, `axis` (`x`\|`y`\|`z`, default `y`) |
| `cone` | `radius`, `height`, `axis` |
| `torus` | `radius`, `tube`, `arc` (radians), `axis` |
| `plane` | `size` [w,h], `axis` (normal axis, default `z`), `doubleSided` |
| `disc` / `ring` | `radius` / `innerRadius`, `outerRadius`, `axis` |
| `arrow` | `from` (point or object id), `to` (point or object id), or `dir` + `length`; `relative` (`to` is a vector added to `from`), `scale` (multiplies the vector), `thickness`, `headSize`. Arrows of length ≈0 hide. |
| `line` | `points` [[x,y,z]…], `dashed`, `width`, `closed` |
| `curve` | `x`, `y`, `z` expressions of `u`; `range` [u0,u1]; `samples` (default 100); `width`; `dashed`. Re-evaluated each frame if it uses `t` or params. |
| `tube` | as `curve`, plus `radius` — solid wire (coils, field lines). |
| `surface` | Parametric surface: `x`, `y`, `z` expressions of `u` and `v`; `uRange`, `vRange` [min,max] (default [0,1]); `segments` (number or [nu,nv], ≤ 160, default [48,24]); `doubleSided` (default true). Re-evaluated when it uses `t`, params or vars. Solids of revolution (`x: "u", y: "f(u)*cos(v)", z: "f(u)*sin(v)"`), cones, planes, graphs of z = f(x,y). |
| `rod` | Solid cylinder between two points: `from`, `to` (point or object id), `radius` (default 0.05), `order` 1–3 (single, double or triple chemical bond drawn as parallel rods). For bonds, edges and axles. |
| `trail` | `target` (object id), `length` (points), `width`. Draws the path an object has travelled. |
| `particles` | `count`, `position` [x,y,z] expressions of `i` (0…count-1), `n` (=count) and `t`; `size`, `color`, `shape` (`dot`\|`sphere`). For electrons, photons, gas, stars … |
| `repeat` | `count`, `var` (default `i`), `template` (object or object[]): instantiates the template `count` times; expressions in it may use the variable. Nest for grids. |
| `text` | `text` (rich text, may contain `$math$`), `size` (screen font scale: `1` = 14 px; labels keep their on-screen size when zooming), `color`, `background`; always faces the camera. |
| `plot` | 2D graph panel in 3D space: `size` [w,h], `x` [min,max], `y` [min,max], `functions` [{`expr` (of `x`), `color`, `label`}], `xLabel`, `yLabel`, `marker` {`x`: expr} (moving dot on the **first** function: list the curve it should follow first), `grid`. |
| `model` | `src` (`.glb`/`.gltf` inside the package), `animation` (clip name or `true` for the first), `scale`. |
| `group` | `children` |

### 8.4 Safety

QScene contains no executable code; expressions are parsed by the app’s own evaluator,
cannot access anything outside the scene, and cannot load network resources. Model and
image paths must point inside the package.

---

## 9. Glossary

```json
[ { "term": "كمية التحرك", "en": "Momentum", "definition": "rich text", "lesson": "u1l1", "page": 12 } ]
```

---

## 10. Validation and app behaviour

A package is **valid** if `book.json` parses, has `format: "qbook"`, a supported major
`formatVersion`, `id`, `title`, at least one unit, and every lesson has `id`, `title`
and `blocks`. Apps should then *load what they can*: a missing image becomes a
placeholder, an invalid question is skipped, an unknown block is skipped. Apps report
warnings to the user and never execute content.

Tool support: `tools/qbook.py validate|pack|info|pages` (Python 3, no dependencies)
validates a package or a source folder and builds the `.qbook` ZIP.

JSON Schemas (draft 2020-12) for editor autocompletion live in `format/schema/`:
`qbook.schema.json` for `book.json` (with `#/$defs/unitFile`, `#/$defs/lessonFile`,
`#/$defs/question`, `#/$defs/glossaryEntry` for included files) and `qscene.schema.json`
for scenes. They check shapes; `qbook.py` additionally checks cross-references (paths,
unique ids, page ranges, answer indexes).

## 11. Versioning

* Minor versions (1.x) only **add** optional fields or block/question/object types.
  Readers for 1.0 must ignore what they do not understand.
* A major version change (2.0) may change meaning; apps refuse packages with an
  unsupported major version and say so.

# Qamariya architecture

## Overview

```
.qbook (ZIP) ──import──▶ files/books/<id>/   (extracted package)
                                   │
              :format (pure Kotlin)│ QBookParser → Book model, PageIndex, QuizBuilder, Grader, QMath
                                   ▼
        :app  repositories ── Room (progress, attempts, answers) + DataStore (settings)
                                   │
              Compose UI ── Library · Book · Lesson · Original pages · 3D scene (WebView) · Quiz · Results
```

## Modules

### `android/format`: the QBook library (pure Kotlin/JVM, no Android dependencies)

| File | Responsibility |
|---|---|
| `Model.kt` | Immutable model: `Book`, `BookUnit`, `Lesson`, `Block` (sealed), `Question`, `TestDef`, `OriginalBook`, `PageLabels` |
| `QBookParser.kt` | Reads `book.json` from a `PackageSource`. It resolves `include`s and path-valued arrays, and collects errors and warnings. Invalid items are skipped, never fatal (SPEC §10). |
| `PageIndex.kt` | The page map: original page ↔ lessons, first block, scenes, questions |
| `Quiz.kt` | `QuizBuilder` (selection → question pool → seeded shuffle; tests with `questionIds` or `pick`), `QuizItem` |
| `Grading.kt` | `Grader` for all 8 question types; Arabic text normalisation; `ArabicText.parseNumber` (Eastern/Western digits, ×10^n) |
| `QMath.kt` | Parser for the LaTeX-like equation language (RTL-aware) |
| `MathSpeech.kt` | Formula → spoken Arabic for screen readers («ع يساوي ١٠٠ على ٢٠») |
| `RichText.kt` | `**bold**`, `==highlight==`, `$math$`, line breaks |

It has unit tests (`./gradlew :format:test`) and can be reused by a desktop or web
reader.

### `android/app`: the Android app

| Package | Contents |
|---|---|
| `data/` | `BookImporter` (copy, ZIP extraction with zip-slip/size/entry limits, parse, staging), `BookFiles`, Room `AppDatabase` (books, lesson progress, attempts, answers), repositories, `SettingsRepository` (DataStore), `ImportController` |
| `ui/theme` | Palette («قمرية» stained glass: lapis, saffron, pomegranate, teal, gypsum), typography (Reem Kufi, IBM Plex Sans Arabic, Noto Naskh Arabic), motifs (window arch, frieze, lattice, score fan), icons |
| `ui/content` | `RichText` with inline math; `MathView` (native RTL equation layout); `Blocks` (one composable per block type); images and `PdfPages` |
| `ui/library`, `ui/book`, `ui/lesson`, `ui/pages`, `ui/scene`, `ui/quiz`, `ui/misc` | Screens |
| `ui/Navigation.kt` | Type-safe `@Serializable` routes and the `NavHost` |

Dependency injection is a hand-written `AppContainer` in `QamariyaApp`, exposed through
`LocalContainer`. The app is small enough that a framework would add more than it
saves.

### `scene-runtime`: QScene → three.js

`src/runtime.js` builds a three.js scene from QScene JSON, `src/expr.js` is a safe
expression compiler (a hand-written parser that never calls `eval`), and `src/ui.js`
is the RTL overlay (sliders, readouts, tour, info panel). `node build.mjs` bundles
everything, with the fonts, into `android/app/src/main/assets/qscene/`.
`tools/scene_shot.sh` renders a scene headlessly in Chromium for checking.

## Key flows

**Import.** `MainActivity` (VIEW/SEND intent) or the library's picker calls
`ImportController.start(uri)`. Then:
1. `BookImporter` copies the file to cache and detects ZIP or bare JSON.
2. It extracts into `files/books/.staging-*`, rejecting `..`, absolute paths and
   symlink escapes, with a 50,000-entry and 4 GB cap. It also strips a wrapping folder
   if `book.json` is not at the root.
3. It parses the package; errors abort, warnings are kept.
4. `BookRepository.commit` atomically swaps the staging folder into `files/books/<id>`
   and upserts the `BookEntity`. Progress, attempts, the last lesson and the last page
   survive re-imports of the same id.

**Reading.** `LessonScreen` renders `Block`s in a `LazyColumn`. Page markers appear
wherever `block.page` changes. Scroll progress is saved to `lesson_progress`; reaching
the end marks the lesson complete. The top bar's book icon opens the original page of
the block being read.

**Original pages.** `PagesScreen` uses `PdfRenderer` (behind a mutex, with an LRU
bitmap cache) or page images. It is a `HorizontalPager`, RTL so it pages like a book,
with pinch and double-tap zoom. The bottom "related" bar comes from `PageIndex`: it
links to the explanation block, the scenes and that page's questions.

**3D.** `SceneView` is a locked-down `WebView`:
* no file or content access, no network (the app has no INTERNET permission);
* `WebViewAssetLoader` serves `/assets/` (runtime) and `/book/` (the book's own
  folder) only; every other request gets a 403;
* JS ↔ app traffic goes only through `QamariyaHost.onEvent` (ready / error / warning
  events);
* inline scenes are passed with `QScene.load`.

**Quizzes.** `QuizSetupScreen` → `QuizRoute` (selection + options + seed) →
`QuizSessionModel` builds items deterministically from the seed. Checking uses
`Grader`. At the end, an `AttemptEntity` and one `AnswerEntity` per question are saved.
`ResultsScreen` shows the score, per-unit mastery and a review. "Review my mistakes"
uses each question's most recent result.

## Extending

* **New block type:** add it to `Block` in `Model.kt`, parse it in `QBookParser`,
  render it in `Blocks.kt`, and document it in `SPEC.md` (minor version: optional,
  ignorable). Old apps skip unknown blocks and show `fallback`.
* **New question type:** model, parser, `Grader`, `AnswerArea` in `QuestionViews.kt`,
  `QuizCodec` (response encoding), SPEC, and `tools/qbook.py`.
* **New scene object:** `runtime.js` (a builder), `SPEC.md` §8.3, `gen_schemas.py`.
* **Schema changes:** run `python3 tools/gen_schemas.py` after editing it.
* **After any runtime change:** run `node build.mjs`. Then render
  `scene-runtime/test/features.json`, which exercises an orthographic camera, inherited
  highlight, a constant-count repeat, live sizes, particles inside a transparent object,
  per-particle colours, symbols and an RTL label. Also render every book scene with
  `tools/scene_shot.sh`. Each `[qscene] ready` line must show `"errors":0,"warnings":0`.

## Data and privacy

Everything lives in the app's private storage: books in `files/books`, the database
`qamariya.db`, and settings in DataStore. Nothing is sent anywhere; the manifest has no
INTERNET permission. Deleting a book removes its files and all of its progress.

## Release signing

`android/app/build.gradle.kts` reads `android/keystore.properties` (`storeFile`,
`storePassword`, `keyAlias`, `keyPassword`) when it exists. This file and the keystore
are **not** in the repository. Without them, `assembleRelease` signs with the local debug
key, which is only good for testing. Keep a backup of the release keystore: Android only
accepts updates signed with the same key.

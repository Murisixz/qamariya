# Third-party notices

Qamariya bundles or links the following open-source components. Their licence texts
ship inside the app (Settings → «عن قمرية والتراخيص»), from
`android/app/src/main/assets/licenses/`.

| Component | Used for | Licence |
|---|---|---|
| [three.js](https://threejs.org) r187 | 3D rendering in the QScene runtime (bundled into `qscene.js`) | MIT |
| IBM Plex Sans Arabic | Interface font | SIL Open Font License 1.1 |
| Noto Naskh Arabic | Reading font, equations | SIL Open Font License 1.1 |
| Reem Kufi | Display headings | SIL Open Font License 1.1 |
| AndroidX (Core, Activity, Lifecycle, Navigation, Room, DataStore, WebKit, and their AndroidX dependencies such as SQLite, SavedState, Emoji2 and Startup) and Jetpack Compose | App framework | Apache License 2.0 |
| Protocol Buffers (protobuf-javalite), repackaged by AndroidX DataStore as `datastore-preferences-external-protobuf` 1.1.7 | Storing settings (DataStore Preferences) | BSD 3-Clause |
| Kotlin standard library, kotlinx.coroutines, kotlinx.serialization | Language runtime | Apache License 2.0 |
| [AndroidSVG](https://bigbadaboom.github.io/androidsvg/) 1.4 | Rendering SVG figures | Apache License 2.0 |

Noto Naskh Arabic (Regular, Bold) and Reem Kufi (Medium, Bold) are static weight instances generated
with fontTools from the upstream variable fonts, which makes them Modified Versions under OFL 1.1.
Neither uses a Reserved Font Name (Noto Naskh Arabic declares none; Reem Kufi reserves only
"Josefin Sans"). IBM Plex Sans Arabic is unmodified.

Build-time only (not shipped in the app): Gradle and its wrapper (`android/gradlew*` and
`android/gradle/wrapper/`, committed here), the Android Gradle Plugin, KSP and the Room compiler
(all Apache License 2.0), and esbuild (MIT).
The book packages were built with PyMuPDF, Pillow and Tesseract OCR, and their covers
rendered with Chromium. None of these ships with the app or the packages.

## Textbook content

The eight original textbooks inside the `.qbook` release packages, and transcribed in
`books/<id>/`, are the Republic of Yemen's school textbooks. Every cover prints
«الجمهورية اليمنية – وزارة التربية والتعليم – قطاع المناهج والتوجيه» and «حقوق الطبع
محفوظة لوزارة التربية والتعليم» (copyright reserved by the Ministry of Education).
Qamariya redistributes them unchanged and free of charge for educational use. Qamariya
is independent: it does not belong to, is not affiliated with, and is not endorsed by the
Ministry or any other body.

| Book | Package | Where the original PDF came from |
|---|---|---|
| الفيزياء — للصف الثالث الثانوي | `physics-12` | `e-learning-moe.edu.ye`, printed on the PDF's pages |
| الرياضيات — للصف الثالث الثانوي (القسم العلمي) | `mathematics-12` | `e-learning-moe.edu.ye`, printed on the PDF's pages |
| الكيمياء — للصف الثالث الثانوي | `chemistry-12` | `e-learning-moe.edu.ye`, printed on the PDF's pages |
| الأحياء — للصف الثالث الثانوي | `biology-12` | Unknown: neither the file nor its name shows a source |
| الرياضيات — للصف التاسع، الجزء الأول | `mathematics-9-part1` | `e-learning-moe.edu.ye`, printed on the PDF's pages |
| الرياضيات — للصف التاسع، الجزء الثاني | `mathematics-9-part2` | `yemenbooks.com`, from the original file name; `e-learning-moe.edu.ye` is printed on its pages |
| العلوم — للصف التاسع، الجزء الأول | `science-9-part1` | `E-learning-moe.edu.ye`, printed on the PDF's pages |
| العلوم — للصف التاسع، الجزء الثاني | `science-9-part2` | `e-learning-moe.edu.ye`, printed on the PDF's pages |

The explanations, answers and solutions, additional practice questions, 3D scenes, covers
and other material added for Qamariya are © The Qamariya contributors and licensed under
CC BY-SA 4.0 (`books/<id>/LICENSE-ADDITIONS-CC-BY-SA-4.0.txt`;
https://creativecommons.org/licenses/by-sa/4.0/). Each `.qbook` states the same in its
`book.json` (`package.license`).

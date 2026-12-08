#!/usr/bin/env python3
# SPDX-License-Identifier: MIT
"""Build dist/qamariya-student-kit.zip: everything a student needs to make a QBook with Claude.

The kit holds the prompt, the format spec and guide, the JSON Schemas, the validator,
and a complete small example (source folder and packaged .qbook).

    python3 tools/make_kit.py
"""
import os
import sys
import zipfile

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
OUT = os.path.join(ROOT, "dist", "qamariya-student-kit.zip")
PREFIX = "qamariya-student-kit/"

FILES = [  # (source relative to ROOT, path inside the kit)
    ("prompt/README.ar.md", "README.ar.md"),
    ("prompt/PROMPT.md", "PROMPT.md"),
    ("format/GUIDE.ar.md", "GUIDE.ar.md"),
    ("format/SPEC.md", "SPEC.md"),
    ("format/LICENSE", "LICENSE"),
    ("tools/qbook.py", "qbook.py"),
    ("format/schema/qbook.schema.json", "schema/qbook.schema.json"),
    ("format/schema/qscene.schema.json", "schema/qscene.schema.json"),
    ("format/examples/minimal.qbook", "examples/minimal.qbook"),
    ("format/examples/scenes/projectile.json", "examples/projectile.json"),
]
DIRS = [("format/examples/minimal", "examples/minimal")]


def main() -> int:
    entries = list(FILES)
    for src_dir, dst_dir in DIRS:
        base = os.path.join(ROOT, src_dir)
        for dirpath, _, names in os.walk(base):
            for n in sorted(names):
                full = os.path.join(dirpath, n)
                rel = os.path.relpath(full, base).replace(os.sep, "/")
                entries.append((os.path.relpath(full, ROOT), f"{dst_dir}/{rel}"))
    missing = [s for s, _ in entries if not os.path.isfile(os.path.join(ROOT, s))]
    if missing:
        print("missing:", *missing, sep="\n  ", file=sys.stderr)
        return 1
    os.makedirs(os.path.dirname(OUT), exist_ok=True)
    with zipfile.ZipFile(OUT, "w", zipfile.ZIP_DEFLATED) as z:
        for src, dst in sorted(entries, key=lambda e: e[1]):
            z.write(os.path.join(ROOT, src), PREFIX + dst)
    print(f"wrote {os.path.relpath(OUT, ROOT)} ({len(entries)} files, {os.path.getsize(OUT) // 1024} KB)")
    return 0


if __name__ == "__main__":
    sys.exit(main())

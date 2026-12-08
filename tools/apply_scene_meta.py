#!/usr/bin/env python3
# SPDX-License-Identifier: MIT
"""Applies a scene builder's placeholder updates to a unit's lesson files.

  python3 tools/apply_scene_meta.py books/<book> <unit-id>        e.g.  books/science-9-part1 u5

Scene builders that work while another agent is still editing the lessons do not touch the
lesson files. Instead they write  src/content/<unit>/SCENES-BUILT.json :

  {"scenes": [
    {"scene": "scenes/u5-induction.json", "title": "…", "caption": "…", "poster": "images/posters/u5-induction.webp"},
    {"scene": "scenes/u5-old-idea.json", "drop": true, "reason": "…"},
    {"scene": "scenes/u5-new.json", "add": {"lesson": "u5l3", "page": 93}, "title": "…", "caption": "…", "poster": "…"}
  ]}

This script finds each `scene3d` placeholder block by its `scene` path and sets its title, caption
and poster; removes dropped ones; and inserts placeholders for added scenes after the last block of
the lesson whose page is not after `add.page`. Running it twice changes nothing more.
"""
import glob
import json
import os
import sys


def load(p):
    with open(p, encoding="utf-8") as f:
        return json.load(f)


def save(p, d):
    with open(p, "w", encoding="utf-8") as f:
        json.dump(d, f, ensure_ascii=False, indent=1)
        f.write("\n")


def main():
    if len(sys.argv) != 3:
        sys.exit(__doc__)
    book, unit = sys.argv[1].rstrip("/"), sys.argv[2]
    udir = os.path.join(book, "src", "content", unit)
    meta_path = os.path.join(udir, "SCENES-BUILT.json")
    if not os.path.isfile(meta_path):
        sys.exit(f"no {meta_path}")
    entries = load(meta_path).get("scenes", [])
    files = sorted(glob.glob(os.path.join(udir, "l*.json"))) + [os.path.join(udir, "unit.json")]
    docs = {f: load(f) for f in files if os.path.isfile(f)}
    found = {}
    for f, d in docs.items():
        for i, b in enumerate(d.get("blocks", []) or []):
            if isinstance(b, dict) and b.get("type") == "scene3d":
                found.setdefault(b.get("scene"), []).append((f, i))
    changed, report = set(), []
    drops = []
    for e in entries:
        sc = e.get("scene")
        if e.get("drop"):
            for f, i in found.get(sc, []):
                drops.append((f, i))
            report.append(f"drop {sc}: {len(found.get(sc, []))} placeholder(s)")
            continue
        fields = {k: e[k] for k in ("title", "caption", "poster") if e.get(k)}
        if sc in found:
            for f, i in found[sc]:
                b = docs[f]["blocks"][i]
                if any(b.get(k) != v for k, v in fields.items()) or b.get("origin") != "added":
                    b.update(fields)
                    b["origin"] = "added"
                    changed.add(f)
            report.append(f"update {sc}: {len(found[sc])} placeholder(s)")
        elif e.get("add"):
            lesson = e["add"].get("lesson")
            page = e["add"].get("page")
            target = next((f for f, d in docs.items() if d.get("id") == lesson), None)
            if target is None:
                report.append(f"ADD FAILED {sc}: lesson {lesson} not found")
                continue
            blocks = docs[target].setdefault("blocks", [])
            pos = len(blocks)
            if page is not None:
                pos = 0
                for i, b in enumerate(blocks):
                    if isinstance(b, dict) and isinstance(b.get("page"), int) and b["page"] <= page:
                        pos = i + 1
            block = {"type": "scene3d", "scene": sc, **fields, "origin": "added"}
            if page is not None:
                block["page"] = page
            blocks.insert(pos, block)
            changed.add(target)
            report.append(f"add {sc} to {lesson} at block {pos}")
        else:
            report.append(f"MISSING placeholder for {sc} (no 'add' given)")
    for f, i in sorted(drops, key=lambda x: -x[1]):
        del docs[f]["blocks"][i]
        changed.add(f)
    for f in changed:
        save(f, docs[f])
    print("\n".join(report) or "nothing to do")
    print(f"{len(changed)} file(s) changed")


if __name__ == "__main__":
    main()

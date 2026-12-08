#!/usr/bin/env python3
# SPDX-License-Identifier: MIT
"""Builds a .qbook package from a book's authoring sources.

  python3 tools/build_book.py books/<id> [--allow-missing-scenes] [--draft] [--out DIR]

A book directory holds:
  src/            the package source (book.json, content/, scenes/, images/, original/<id>.pdf)
  figures.json    automatically detected figure boxes per PDF page (optional)
  build.json      per-book settings (optional): {"notes": [...], "frontTitle": "...", "frontColor": "#…",
                  "license": "...", "rights": "...", "sourceUrl": "..."}

Steps
1. Copy src/ to <book>/build/pkg/ (authoring notes *.md are left out).
2. Render every figure reference from the original PDF into a webp image:
     "fig:pPPP-K"            → an automatically detected figure box (figures.json)
     "crop:P:x0,y0,x1,y1"    → a manual crop given as page fractions
3. Turn content/front.json (foreword, preface, credits, description) into an opening unit.
4. Generate the tests: each unit's own review as printed, a short random test per unit, and a
   comprehensive test.
5. Write the completeness notes (common notes + build.json notes + anything left out).
6. Validate with tools/qbook.py and pack into dist/<id>.qbook.

Needs PyMuPDF and Pillow (pip install pymupdf pillow).
"""
import hashlib
import io
import json
import os
import shutil
import subprocess
import sys
from datetime import date

import pymupdf
from PIL import Image

REPO = os.path.abspath(os.path.join(os.path.dirname(os.path.abspath(__file__)), ".."))
DPI = 200
MAX_W = 1400
IMAGE_KEYS = ("src", "image", "poster")
ORDINALS = ["", "الأولى", "الثانية", "الثالثة", "الرابعة", "الخامسة", "السادسة", "السابعة", "الثامنة", "التاسعة", "العاشرة",
            "الحادية عشرة", "الثانية عشرة", "الثالثة عشرة", "الرابعة عشرة", "الخامسة عشرة", "السادسة عشرة",
            "السابعة عشرة", "الثامنة عشرة", "التاسعة عشرة", "العشرون"]
EASTERN = str.maketrans("0123456789", "٠١٢٣٤٥٦٧٨٩")


def load(p):
    with open(p, encoding="utf-8") as f:
        return json.load(f)


def save(p, data):
    with open(p, "w", encoding="utf-8") as f:
        json.dump(data, f, ensure_ascii=False, indent=1)


class Figures:
    def __init__(self, pdf_path, boxes, out):
        self.doc = pymupdf.open(pdf_path)
        self.boxes = boxes
        self.out = out
        self.done = {}
        os.makedirs(os.path.join(out, "images", "figs"), exist_ok=True)

    def rect_for(self, ref):
        if ref.startswith("fig:"):
            fid = ref[4:]
            page = int(fid[1:4])
            for f in self.boxes.get(str(page), {}).get("figures", []):
                if f["id"] == fid:
                    x0, y0, x1, y1 = f["bbox"]
                    pad = 3
                    return page, pymupdf.Rect(x0 - pad, y0 - pad, x1 + pad, y1 + pad), fid
            raise KeyError(f"unknown figure id {fid}")
        _, page, coords = ref.split(":", 2)
        page = int(page)
        fx0, fy0, fx1, fy1 = (float(v) for v in coords.split(","))
        pr = self.doc[page - 1].rect
        name = f"p{page:03d}-c{hashlib.md5(ref.encode()).hexdigest()[:8]}"
        return page, pymupdf.Rect(pr.x0 + fx0 * pr.width, pr.y0 + fy0 * pr.height, pr.x0 + fx1 * pr.width, pr.y0 + fy1 * pr.height), name

    def render(self, ref):
        if ref in self.done:
            return self.done[ref]
        page, rect, name = self.rect_for(ref)
        pg = self.doc[page - 1]
        rect = rect & pg.rect
        pix = pg.get_pixmap(dpi=DPI, clip=rect, alpha=False)
        im = Image.open(io.BytesIO(pix.tobytes("png"))).convert("RGB")
        if im.width > MAX_W:
            im = im.resize((MAX_W, round(im.height * MAX_W / im.width)), Image.LANCZOS)
        rel = f"images/figs/{name}.webp"
        im.save(os.path.join(self.out, rel), "WEBP", quality=82, method=6)
        self.done[ref] = rel
        return rel


# Annotation types that only decorate or link; every other type (Stamp, FreeText, Ink, Square, …) can carry
# visible artwork that platform PDF renderers such as Android's PdfRenderer leave out.
INVISIBLE_ANNOTS = {"Link", "Popup", "Widget", "Highlight", "Underline", "StrikeOut", "Squiggly", "Text"}
PAGE_W = 1600


def render_annotated_pages(doc, out):
    """Pre-render pages whose look depends on annotations (covers are often stamp annotations), so apps
    whose PDF renderer skips annotations can show them faithfully (book.json original.pageImages)."""
    result = {}
    for i, page in enumerate(doc):
        kinds = {a.type[1] for a in page.annots()}
        if not kinds - INVISIBLE_ANNOTS:
            continue
        pix = page.get_pixmap(matrix=pymupdf.Matrix(PAGE_W / page.rect.width, PAGE_W / page.rect.width), annots=True, alpha=False)
        im = Image.open(io.BytesIO(pix.tobytes("png"))).convert("RGB")
        os.makedirs(os.path.join(out, "images", "original"), exist_ok=True)
        rel = f"images/original/p{i + 1:03d}.webp"
        im.save(os.path.join(out, rel), "WEBP", quality=84, method=6)
        result[str(i + 1)] = rel
    return result


def walk(node, fn):
    if isinstance(node, dict):
        fn(node)
        for v in node.values():
            walk(v, fn)
    elif isinstance(node, list):
        for v in node:
            walk(v, fn)


def page_span(blocks):
    pages = [b.get("page") for b in blocks if isinstance(b, dict) and isinstance(b.get("page"), int)]
    return [min(pages), max(pages)] if pages else None


def main(argv):
    args = [a for a in argv if not a.startswith("--")]
    if not args:
        print(__doc__)
        return 2
    book_dir = os.path.abspath(args[0])
    draft = "--draft" in argv  # build whatever exists (units still being written are left out)
    allow_missing = draft or "--allow-missing-scenes" in argv
    src = os.path.join(book_dir, "src")
    out = os.path.join(book_dir, "build", "pkg")
    dist = os.path.join(REPO, "dist")
    if "--out" in argv:
        dist = os.path.abspath(argv[argv.index("--out") + 1])
    cfg_path = os.path.join(book_dir, "build.json")
    cfg = load(cfg_path) if os.path.isfile(cfg_path) else {}
    boxes_path = os.path.join(book_dir, "figures.json")
    boxes = load(boxes_path) if os.path.isfile(boxes_path) else {}

    if os.path.exists(out):
        shutil.rmtree(out)
    shutil.copytree(src, out, ignore=shutil.ignore_patterns("*.md", ".*"))
    book = load(os.path.join(out, "book.json"))
    pkg_name = os.path.basename(book_dir.rstrip("/"))
    figs = Figures(os.path.join(out, book["original"]["file"]), boxes, out)
    page_count = figs.doc.page_count
    page_images = render_annotated_pages(figs.doc, out)
    if page_images:
        book["original"]["pageImages"] = page_images

    missing_units = [u["include"] for u in book["units"] if "include" in u and not os.path.isfile(os.path.join(out, u["include"]))]
    if missing_units and not draft:
        print("missing unit files:", missing_units)
        return 1
    book["units"] = [u for u in book["units"] if u.get("include") not in missing_units]
    if book.get("glossary") and not os.path.isfile(os.path.join(out, book["glossary"])):
        book.pop("glossary", None)
    elif book.get("glossary") and load(os.path.join(out, book["glossary"])) == []:
        os.remove(os.path.join(out, book["glossary"]))
        book.pop("glossary", None)

    # Lessons that are still empty stubs (no blocks) mean the conversion is unfinished.
    empty_lessons = []
    missing_scenes, dropped = [], []
    content_files = []
    for root, _, files in os.walk(os.path.join(out, "content")):
        for f in files:
            if f.endswith(".json"):
                content_files.append(os.path.join(root, f))

    def fix_assets(d):
        for k in IMAGE_KEYS:
            v = d.get(k)
            if isinstance(v, str) and (v.startswith("fig:") or v.startswith("crop:")):
                d[k] = figs.render(v)

    def drop_missing(blocks):
        res = []
        for b in blocks:
            if isinstance(b, dict) and b.get("type") == "scene3d" and b.get("scene") and not os.path.isfile(os.path.join(out, b["scene"])):
                missing_scenes.append(b["scene"])
                if allow_missing:
                    dropped.append(b["scene"])
                    continue
            if isinstance(b, dict):
                for key in ("blocks", "solution"):
                    if isinstance(b.get(key), list):
                        b[key] = drop_missing(b[key])
            res.append(b)
        return res

    for p in sorted(content_files):
        data = load(p)
        walk(data, fix_assets)
        if isinstance(data, dict) and isinstance(data.get("blocks"), list):
            data["blocks"] = drop_missing(data["blocks"])
            if not data["blocks"] and os.path.basename(p).startswith("l") and "title" in data:
                empty_lessons.append(os.path.relpath(p, out))
        save(p, data)
    walk(book, fix_assets)
    if empty_lessons and not draft:
        print("lessons without content:", empty_lessons)
        return 1

    # Front matter: description and credits for the library; foreword and preface as an opening unit.
    front_path = os.path.join(out, "content", "front.json")
    if os.path.isfile(front_path):
        front = load(front_path)
        if front.get("description"):
            book["description"] = front["description"]
        if front.get("credits"):
            book["authors"] = [front["credits"]] if isinstance(front["credits"], str) else front["credits"]
        lessons = []
        if front.get("foreword"):
            lessons.append({"id": "u0l0", "title": "تقديم", "kind": "reading", "pages": page_span(front["foreword"]), "blocks": front["foreword"]})
        if front.get("preface"):
            lessons.append({"id": "u0l1", "title": "مقدمة الكتاب", "kind": "reading", "pages": page_span(front["preface"]), "blocks": front["preface"]})
        for l in lessons:
            if l["pages"] is None:
                del l["pages"]
        if lessons:
            spans = [l["pages"] for l in lessons if "pages" in l]
            unit = {"id": "u0", "kind": "front", "title": cfg.get("frontTitle", "تقديم الكتاب"), "color": cfg.get("frontColor", "#8C4A2F"), "lessons": lessons}
            if spans:
                unit["pages"] = [min(s[0] for s in spans), max(s[1] for s in spans)]
            book["units"].insert(0, unit)
        os.remove(front_path)

    # Tests: each unit's own review as printed, a random short test per unit, and a comprehensive test.
    tests = []
    for entry in book["units"]:
        if "include" not in entry:
            continue
        unit = load(os.path.join(out, entry["include"]))
        uid = unit["id"]
        n = unit.get("number") or int(uid[1:]) if uid[1:].isdigit() else None
        ordinal = ORDINALS[n] if isinstance(n, int) and n < len(ORDINALS) else str(n)
        review = []
        if isinstance(unit.get("questions"), str):
            rp = os.path.join(out, os.path.dirname(entry["include"]), os.path.basename(unit["questions"])) \
                if not os.path.isfile(os.path.join(out, unit["questions"])) else os.path.join(out, unit["questions"])
            if os.path.isfile(rp):
                r = load(rp)
                review = r.get("questions", []) if isinstance(r, dict) else r
        elif isinstance(unit.get("questions"), list):
            review = unit["questions"]
        # The book's own unit test («اختبار الوحدة») becomes a test of its own; the rest of the printed
        # end-of-unit material («تقويم الوحدة», «تمارين ومسائل عامة») another.
        is_test = lambda q: str((q.get("source") or {}).get("ref", "")).startswith("اختبار الوحدة")
        book_review = [q for q in review if (q.get("source") or {}).get("kind", "book") == "book"]
        unit_test = [q["id"] for q in book_review if is_test(q)]
        others = [q["id"] for q in review if not (q in book_review and is_test(q))]
        if unit_test:
            tests.append({"id": f"t-{uid}-book-test", "title": f"اختبار الوحدة {ordinal} كما في الكتاب",
                          "description": unit.get("title", ""), "questionIds": unit_test, "shuffle": False})
        if others:
            refs = {str((q.get("source") or {}).get("ref", "")).split(" — ")[0] for q in review if q["id"] in others}
            label = "تمارين ومسائل عامة" if any(r.startswith("تمارين") for r in refs) and not any(r.startswith("تقويم") for r in refs) else "تقويم الوحدة"
            title = f"تقويم الوحدة {ordinal} كما في الكتاب" if label == "تقويم الوحدة" else f"تمارين ومسائل عامة — الوحدة {ordinal}"
            tests.append({"id": f"t-{uid}-review", "title": title,
                          "description": unit.get("title", ""), "questionIds": others, "shuffle": False})
        tests.append({"id": f"t-{uid}", "title": f"اختبار قصير في الوحدة {ordinal}", "description": unit.get("title", ""),
                      "pick": {"units": [uid], "count": 15}, "timeLimitMinutes": 20})
    tests.append({"id": "t-final", "title": "اختبار شامل في الكتاب كله", "description": "أسئلة مختارة من جميع الوحدات",
                  "pick": {"count": 30}, "timeLimitMinutes": 45})
    book["tests"] = tests

    pages_ar = str(page_count).translate(EASTERN)
    notes = [
        f"صفحات الكتاب الأصلي كاملة ({pages_ar} صفحة) مضمّنة في الحزمة بترتيبها الأصلي، ومرتبطة بالشروح والأسئلة والمشاهد.",
        "نُقلت نصوص الدروس من صور الصفحات بمساعدة التعرف الضوئي على الحروف ثم رُوجعت صفحةً صفحة؛ قد تبقى أخطاء طباعية قليلة لم تُكتشف، والكتاب الأصلي المرفق هو المرجع.",
        "الأشكال مقصوصة من صفحات الكتاب الأصلي كما هي، ولم يُعَد رسمها.",
        "الأسئلة المصنّفة «من الكتاب» منقولة من الكتاب، وإجاباتها النموذجية وشروحها من إعداد مُعدّ الحزمة لأن الكتاب لا يتضمن إجابات.",
        "الأسئلة «التدريبية الإضافية» والمشاهد ثلاثية الأبعاد إضافات توضيحية ليست من الكتاب، ومعلَّمة بذلك داخل التطبيق.",
        "حيث احتوى الكتاب على خطأ مطبعي واضح صُحّح، وحيث احتوى على معلومة علمية غير دقيقة أُبقيت كما هي مع ملاحظة توضيحية.",
    ] + list(cfg.get("notes", []))
    if missing_units:
        notes.append(f"نسخة تجريبية: لم تُضمَّن {len(missing_units)} من الوحدات بعد.")
    if empty_lessons:
        notes.append(f"نسخة تجريبية: {len(empty_lessons)} من الدروس لم يُنقل محتواها بعد.")
    if dropped:
        notes.append(f"لم تُنجز {len(dropped)} من المشاهد ثلاثية الأبعاد المقترحة في هذا الإصدار.")
    status = "draft" if (missing_units or empty_lessons) else ("partial" if dropped else "complete")
    book["package"] = {
        "createdBy": "مساهمو قمرية (The Qamariya contributors)", "createdAt": date.today().isoformat(), "tool": "qamariya/tools/build_book.py",
        "license": cfg.get("license", "محتوى الكتاب الأصلي (صفحاته ونصوصه وأشكاله وأسئلته): حقوق الطبع لوزارة التربية والتعليم في الجمهورية اليمنية. إضافات قمرية (الشروح، وإجابات الأسئلة وحلولها، والأسئلة الإضافية، والمشاهد ثلاثية الأبعاد، وصورة الغلاف): © مساهمو قمرية (The Qamariya contributors)، بترخيص CC BY-SA 4.0 ‎https://creativecommons.org/licenses/by-sa/4.0/deed.ar‎"),
        "rights": cfg.get("rights", "حقوق الطبع محفوظة لوزارة التربية والتعليم (كما هو مطبوع على غلاف الكتاب الأصلي)."),
        "completeness": {"status": status, "notes": notes},
    }
    # Provenance is never assumed: a source URL is written only when build.json states one
    # (the verified source itself lives in book.json "source").
    if cfg.get("sourceUrl"):
        book["package"]["sourceUrl"] = cfg["sourceUrl"]
    save(os.path.join(out, "book.json"), book)

    print(f"{pkg_name}: figures rendered {len(figs.done)}, status {status}")
    if missing_scenes:
        print(f"scene files missing: {len(missing_scenes)}" + (" (dropped)" if allow_missing else ""))
        if not allow_missing:
            for s in sorted(set(missing_scenes)):
                print("  ", s)
            return 1
    os.makedirs(dist, exist_ok=True)
    qb = os.path.join(REPO, "tools", "qbook.py")
    if subprocess.call([sys.executable, qb, "validate", out]) != 0:
        print("validation failed")
        return 1
    return subprocess.call([sys.executable, qb, "pack", out, os.path.join(dist, f"{pkg_name}.qbook")])


if __name__ == "__main__":
    sys.exit(main(sys.argv[1:]))

#!/usr/bin/env python3
# SPDX-License-Identifier: MIT
"""qbook.py — validate, inspect and pack QBook (.qbook) packages.

Pure Python 3.8+, no dependencies, so it also runs inside AI-assistant sandboxes.

    python3 qbook.py validate <folder|file.qbook|book.json> [--source] [--partial]
    python3 qbook.py pack <folder> <out.qbook>
    python3 qbook.py info <folder|file.qbook>
    python3 qbook.py pages <folder|file.qbook>      # page → content map

`--source` relaxes asset checks for authoring folders whose image `src` values still
use build-time references (`fig:` / `crop:`). `--partial` turns missing include files
into warnings (useful while a book is being written unit by unit).
"""
import json
import os
import re
import sys
import zipfile

FORMAT_MAJOR = 1
BLOCK_TYPES = {
    "heading", "paragraph", "list", "image", "gallery", "equation", "callout",
    "definition", "example", "activity", "table", "scene3d", "model3d", "check", "divider",
}
CALLOUT_VARIANTS = {"note", "tip", "important", "warning", "definition", "law", "fact",
                    "think", "history", "remember", "summary"}
SCENE_RESERVED = {"t", "dt", "pi", "e", "tau", "deg"}
QUESTION_TYPES = {"mcq", "multi", "truefalse", "fill", "numeric", "order", "match", "open"}
ID_RE = re.compile(r"^[A-Za-z0-9_.-]{1,80}$")
BOOK_ID_RE = re.compile(r"^[a-z0-9._-]{3,100}$")
BLANK_RE = re.compile(r"_{4,}")
MATH_COMMANDS = set("""frac sqrt vec bar hat dot text times cdot div pm mp approx neq ne leq le geq ge ll gg
propto infty to rightarrow leftarrow Rightarrow leftrightarrow Leftrightarrow degree circ partial nabla sum int
prime sin cos tan log ln exp lim max min lvert rvert left right quad qquad mathrm overline underline
alpha beta gamma delta epsilon varepsilon zeta eta theta vartheta iota kappa lambda mu nu xi pi rho sigma tau
upsilon phi varphi chi psi omega Gamma Delta Theta Lambda Xi Pi Sigma Upsilon Phi Psi Omega hbar ell
uparrow downarrow cdots ldots dots angle perp parallel triangle square therefore because equiv sim simeq
in notin subset cup cap forall exists neg land lor oplus otimes star ast bullet mathbf boldsymbol
dfrac tfrac cfrac binom dbinom tbinom overset underset stackrel xrightarrow xleftarrow xrightleftharpoons xRightarrow
overrightarrow overleftrightarrow widehat overarc overparen wideparen fact begin end operatorname textrm mbox displaystyle textstyle big Big bigg Bigg
bigl bigr Bigl Bigr limits nolimits cot sec csc sinh cosh tanh arcsin arccos arctan det deg gcd sgn
emptyset varnothing prod bigcup bigcap aleph Box blacksquare checkmark dagger measuredangle
rightleftharpoons leftrightharpoons longrightarrow longleftarrow Longrightarrow Longleftarrow Leftarrow gets implies iff
longleftrightarrow Longleftrightarrow mapsto nearrow searrow supset subseteq supseteq nsubseteq ni setminus cong mid
nmid nparallel asymp doteq lessgtr leqslant geqslant nless ngtr odot wedge vee""".split())
MATH_ENVS = {"cases", "matrix", "pmatrix", "bmatrix", "Bmatrix", "vmatrix", "array", "aligned"}


class Report:
    def __init__(self):
        self.errors, self.warnings = [], []

    def err(self, where, msg):
        self.errors.append(f"{where}: {msg}")

    def warn(self, where, msg):
        self.warnings.append(f"{where}: {msg}")


class Source:
    """Uniform access to a folder, a .qbook zip, or a bare book.json."""

    def __init__(self, path):
        self.path = path
        self.zip = None
        self.root = None
        if os.path.isdir(path):
            self.root = path
        elif zipfile.is_zipfile(path):
            self.zip = zipfile.ZipFile(path)
            self.names = set(self.zip.namelist())
        elif path.endswith(".json"):
            self.root = os.path.dirname(os.path.abspath(path))
        else:
            raise SystemExit(f"Not a folder, .qbook or .json: {path}")

    def exists(self, rel):
        if self.zip:
            return rel in self.names
        return os.path.isfile(os.path.join(self.root, rel))

    def read_json(self, rel):
        if self.zip:
            data = self.zip.read(rel)
        else:
            with open(os.path.join(self.root, rel), "rb") as f:
                data = f.read()
        if data.startswith(b"\xef\xbb\xbf"):
            data = data[3:]
        return json.loads(data.decode("utf-8"))


def safe_path(p):
    return isinstance(p, str) and p and not p.startswith("/") and "\\" not in p and ".." not in p.split("/")


def check_math(where, tex, rep):
    depth = 0
    for ch in tex:
        if ch == "{":
            depth += 1
        elif ch == "}":
            depth -= 1
            if depth < 0:
                rep.err(where, f"unbalanced '}}' in math: {tex[:60]}")
                return
    if depth:
        rep.err(where, f"unbalanced '{{' in math: {tex[:60]}")
    for cmd in re.findall(r"\\([A-Za-z]+)", tex):
        if cmd not in MATH_COMMANDS:
            rep.warn(where, f"unknown math command \\{cmd}")
    begins = re.findall(r"\\begin\{([A-Za-z]+)\}", tex)
    ends = re.findall(r"\\end\{([A-Za-z]+)\}", tex)
    for env in begins:
        if env not in MATH_ENVS:
            rep.err(where, f"unknown math environment {env} (use one of {', '.join(sorted(MATH_ENVS))})")
    if sorted(begins) != sorted(ends):
        rep.err(where, f"\\begin/\\end do not match in math: {tex[:60]}")


def check_rich(where, text, rep):
    if text is None:
        return
    if not isinstance(text, str):
        rep.err(where, "rich text must be a string")
        return
    unescaped = re.sub(r"\\\$", "", text)
    if unescaped.count("$") % 2:
        rep.err(where, f"odd number of '$' (unclosed inline math): {text[:70]}")
        return
    for m in re.findall(r"\$([^$]*)\$", unescaped):
        check_math(where, m, rep)


class Validator:
    def __init__(self, src, source_mode=False, partial=False):
        self.src = src
        self.source_mode = source_mode
        self.partial = partial
        self.rep = Report()
        self.qids, self.lesson_ids, self.unit_ids = {}, set(), set()
        self.page_count = None
        self.stats = {"units": 0, "lessons": 0, "blocks": 0, "questions": 0, "scenes": 0, "images": 0}
        self.qtypes = {}

    # ---- helpers -----------------------------------------------------------
    def asset(self, where, path, kinds=None):
        if not isinstance(path, str) or not path:
            self.rep.err(where, "missing asset path")
            return
        if self.source_mode and (path.startswith("fig:") or path.startswith("crop:")):
            if path.startswith("crop:") and not re.match(r"^crop:\d+:[0-9.]+,[0-9.]+,[0-9.]+,[0-9.]+$", path):
                self.rep.err(where, f"bad crop reference {path!r} (crop:PAGE:x0,y0,x1,y1)")
            return
        if not safe_path(path):
            self.rep.err(where, f"unsafe path {path!r}")
        elif not self.src.exists(path) and self.partial and path.startswith("scenes/"):
            self.rep.warn(where, f"scene not written yet (partial mode): {path}")
        elif not self.src.exists(path):
            self.rep.err(where, f"file not found in package: {path}")

    def load_list(self, where, value, key):
        if value is None:
            return []
        if isinstance(value, str):
            if not self.src.exists(value):
                self.rep.err(where, f"{key} file not found: {value}")
                return []
            try:
                data = self.src.read_json(value)
            except Exception as e:  # noqa: BLE001
                self.rep.err(value, f"invalid JSON: {e}")
                return []
            if isinstance(data, dict):
                data = data.get(key, [])
            value = data
        if not isinstance(value, list):
            self.rep.err(where, f"{key} must be an array or a path")
            return []
        return value

    def resolve(self, obj, where, depth=0):
        if not isinstance(obj, dict):
            self.rep.err(where, "expected an object")
            return {}
        inc = obj.get("include")
        if inc is None:
            return obj
        if depth > 5:
            self.rep.err(where, "include nesting too deep")
            return obj
        if not safe_path(inc) or not self.src.exists(inc):
            if self.partial:
                self.rep.warn(where, f"include not found (partial mode): {inc}")
                return {"_missing": True}
            self.rep.err(where, f"include not found: {inc}")
            return obj
        try:
            data = self.src.read_json(inc)
        except Exception as e:  # noqa: BLE001
            self.rep.err(inc, f"invalid JSON: {e}")
            return obj
        merged = dict(self.resolve(data, inc, depth + 1))
        merged.update({k: v for k, v in obj.items() if k != "include"})
        merged["_file"] = inc
        return merged

    def page(self, where, p):
        if p is None:
            return
        if not isinstance(p, int) or p < 1:
            self.rep.err(where, f"page must be a positive integer, got {p!r}")
        elif self.page_count and p > self.page_count:
            self.rep.err(where, f"page {p} > original pageCount {self.page_count}")

    # ---- blocks ------------------------------------------------------------
    def blocks(self, where, blocks):
        if not isinstance(blocks, list):
            self.rep.err(where, "blocks must be an array")
            return
        for i, b in enumerate(blocks):
            self.block(f"{where}/blocks[{i}]", b)

    def block(self, w, b):
        if not isinstance(b, dict) or "type" not in b:
            self.rep.err(w, "block must be an object with a type")
            return
        self.stats["blocks"] += 1
        t = b["type"]
        self.page(w, b.get("page"))
        if b.get("origin") not in (None, "book", "added"):
            self.rep.err(w, "origin must be 'book' or 'added'")
        if t not in BLOCK_TYPES:
            self.rep.warn(w, f"unknown block type {t!r} (will be skipped by apps)")
            return
        req = {"heading": ["text"], "paragraph": ["text"], "list": ["items"], "image": ["src"],
               "equation": ["tex"], "definition": ["term", "text"], "example": ["problem", "solution"],
               "table": ["rows"], "scene3d": ["scene"], "model3d": ["src"], "gallery": ["images"]}
        for k in req.get(t, []):
            if k not in b:
                self.rep.err(w, f"{t} block needs '{k}'")
        for k in ("text", "caption", "problem", "answer", "goal", "observation", "conclusion", "title"):
            if isinstance(b.get(k), str) and t not in ("heading",):
                check_rich(w, b[k], self.rep)
        if t == "list" or t == "activity":
            for k in ("items", "steps", "materials"):
                for it in b.get(k, []) or []:
                    check_rich(w, it, self.rep)
        if t == "equation":
            check_math(w, b.get("tex", ""), self.rep)
        if t == "image":
            self.stats["images"] += 1
            self.asset(w, b.get("src"))
        if t == "gallery":
            for im in b.get("images", []):
                self.stats["images"] += 1
                self.asset(w, im.get("src") if isinstance(im, dict) else None)
        if t == "callout":
            if b.get("variant", "note") not in CALLOUT_VARIANTS:
                self.rep.warn(w, f"unknown callout variant {b.get('variant')!r}")
            if "blocks" in b:
                self.blocks(w, b["blocks"])
        if t == "example":
            self.blocks(w + "/solution", b.get("solution", []))
            for g in b.get("given", []) or []:
                check_rich(w, g, self.rep)
        if t == "table":
            for row in [b.get("header", [])] + list(b.get("rows", [])):
                if not isinstance(row, list):
                    self.rep.err(w, "table rows must be arrays")
                    break
                for c in row:
                    check_rich(w, c, self.rep)
        if t == "scene3d":
            self.stats["scenes"] += 1
            sc = b.get("scene")
            if isinstance(sc, str):
                self.asset(w, sc)
                if self.src.exists(sc):
                    try:
                        self.scene(sc, self.src.read_json(sc))
                    except Exception as e:  # noqa: BLE001
                        self.rep.err(sc, f"invalid JSON: {e}")
            elif isinstance(sc, dict):
                self.scene(w, sc)
            if b.get("poster"):
                self.asset(w, b["poster"])
        if t == "model3d":
            self.asset(w, b.get("src"))
        if t == "check":
            if "question" in b:
                self.question(w, b["question"], inline=True)
            elif "questionId" not in b:
                self.rep.err(w, "check block needs 'question' or 'questionId'")

    # ---- scenes ------------------------------------------------------------
    def scene(self, w, s):
        if not isinstance(s, dict):
            self.rep.err(w, "scene must be an object")
            return
        if s.get("format") != "qscene":
            self.rep.err(w, "scene needs format: 'qscene'")
        if not isinstance(s.get("objects"), list) or not s["objects"]:
            self.rep.err(w, "scene needs a non-empty objects array")
        ids = set()
        for p in s.get("params", []) or []:
            if "id" not in p:
                self.rep.err(w, "param without id")
            ids.add(p.get("id"))
        # Expressions resolve these names to built-ins, so a param/var with such a name is silently ignored.
        vars_ = s.get("vars") or {}
        for name in list(ids) + (list(vars_) if isinstance(vars_, dict) else []):
            if name in SCENE_RESERVED:
                self.rep.err(w, f"param/var name {name!r} is reserved (t, dt, pi, e, tau, deg); rename it")

        def walk(objs, path):
            for i, o in enumerate(objs or []):
                if not isinstance(o, dict) or "type" not in o:
                    self.rep.err(f"{path}[{i}]", "object needs a type")
                    continue
                if o["type"] == "model":
                    self.asset(f"{path}[{i}]", o.get("src"))
                walk(o.get("children"), f"{path}[{i}].children")
                tpl = o.get("template")
                if tpl is not None:
                    walk(tpl if isinstance(tpl, list) else [tpl], f"{path}[{i}].template")
        walk(s.get("objects"), w + "/objects")

    # ---- questions ---------------------------------------------------------
    def question(self, w, q, inline=False, unit=None):
        if not isinstance(q, dict):
            self.rep.err(w, "question must be an object")
            return
        qid = q.get("id")
        where = f"{w}[{qid}]"
        if not inline:
            if not isinstance(qid, str) or not ID_RE.match(qid):
                self.rep.err(where, "question id missing or invalid")
            elif qid in self.qids:
                self.rep.err(where, f"duplicate question id (also in {self.qids[qid]})")
            else:
                self.qids[qid] = w
            self.stats["questions"] += 1
        t = q.get("type")
        self.qtypes[t] = self.qtypes.get(t, 0) + 1
        if t not in QUESTION_TYPES:
            self.rep.err(where, f"unknown question type {t!r}")
            return
        if not q.get("stem"):
            self.rep.err(where, "missing stem")
        check_rich(where, q.get("stem"), self.rep)
        expl = q.get("explanation")
        if isinstance(expl, str):
            check_rich(where, expl, self.rep)
        elif isinstance(expl, list):
            self.blocks(where + "/explanation", expl)
        elif t != "open":
            self.rep.warn(where, "no explanation")
        self.page(where, q.get("page"))
        if q.get("image"):
            self.asset(where, q["image"])
        src = q.get("source", {})
        if src and src.get("kind") not in ("book", "author", "generated"):
            self.rep.err(where, "source.kind must be book|author|generated")
        if q.get("lesson") and unit is not None and q["lesson"] not in unit:
            self.rep.err(where, f"lesson {q['lesson']!r} is not a lesson of this unit")
        ch = q.get("choices")
        if t in ("mcq", "multi"):
            if not isinstance(ch, list) or not (2 <= len(ch) <= 8):
                self.rep.err(where, "needs 2–8 choices")
                return
            for c in ch:
                check_rich(where, c, self.rep)
            a = q.get("answer")
            if t == "mcq" and not (isinstance(a, int) and 0 <= a < len(ch)):
                self.rep.err(where, "mcq answer must be a valid choice index")
            if t == "multi" and not (isinstance(a, list) and a and all(isinstance(x, int) and 0 <= x < len(ch) for x in a)):
                self.rep.err(where, "multi answer must be a non-empty array of choice indexes")
        elif t == "truefalse":
            if not isinstance(q.get("answer"), bool):
                self.rep.err(where, "truefalse answer must be true/false")
        elif t == "fill":
            blanks = len(BLANK_RE.findall(q.get("stem", "")))
            acc = q.get("accept")
            if blanks == 0:
                self.rep.err(where, "fill stem needs at least one ____ blank")
            if not isinstance(acc, list) or len(acc) != blanks or not all(isinstance(a, list) and a for a in acc):
                self.rep.err(where, f"accept must be an array of {blanks} non-empty arrays (one per blank)")
        elif t == "numeric":
            if not isinstance(q.get("value"), (int, float)) or isinstance(q.get("value"), bool):
                self.rep.err(where, "numeric needs a number 'value'")
        elif t == "order":
            if not isinstance(q.get("items"), list) or len(q["items"]) < 2:
                self.rep.err(where, "order needs ≥2 items")
        elif t == "match":
            pairs = q.get("pairs")
            if not isinstance(pairs, list) or len(pairs) < 2 or not all(isinstance(p, dict) and "left" in p and "right" in p for p in pairs):
                self.rep.err(where, "match needs ≥2 pairs with left/right")
        elif t == "open":
            if not q.get("modelAnswer"):
                self.rep.err(where, "open question needs modelAnswer")

    # ---- book --------------------------------------------------------------
    def run(self):
        rep = self.rep
        try:
            book = self.src.read_json("book.json") if self.src.zip or os.path.isdir(self.src.path) else json.load(open(self.src.path, encoding="utf-8-sig"))
        except FileNotFoundError:
            rep.err("book.json", "not found at package root")
            return rep, None
        except Exception as e:  # noqa: BLE001
            rep.err("book.json", f"invalid JSON: {e}")
            return rep, None
        if book.get("format") != "qbook":
            rep.err("book.json", "format must be 'qbook'")
        fv = str(book.get("formatVersion", ""))
        if not fv.split(".")[0].isdigit() or int(fv.split(".")[0]) != FORMAT_MAJOR:
            rep.err("book.json", f"unsupported formatVersion {fv!r}")
        if not isinstance(book.get("id"), str) or not BOOK_ID_RE.match(book["id"]):
            rep.err("book.json", "id missing or invalid ([a-z0-9._-]{3,100})")
        for k in ("title", "version", "language"):
            if not book.get(k):
                rep.err("book.json", f"missing {k}")
        if book.get("cover"):
            self.asset("book.json/cover", book["cover"])
        orig = book.get("original")
        if orig:
            if orig.get("type") == "pdf":
                self.asset("original", orig.get("file"))
                self.page_count = orig.get("pageCount")
                pimg = orig.get("pageImages") or {}
                if not isinstance(pimg, dict):
                    rep.err("original.pageImages", "must be an object: page index → image path")
                else:
                    for k, p in pimg.items():
                        if not str(k).isdigit() or int(k) < 1 or (self.page_count and int(k) > self.page_count):
                            rep.err("original.pageImages", f"invalid page index {k!r}")
                        self.asset(f"original.pageImages[{k}]", p)
            elif orig.get("type") == "images":
                pages = orig.get("pages") or []
                for i, p in enumerate(pages):
                    self.asset(f"original/pages[{i}]", p)
                self.page_count = len(pages)
            else:
                rep.err("original", "type must be 'pdf' or 'images'")
        else:
            rep.warn("book.json", "no original textbook included")
        units = book.get("units")
        if not isinstance(units, list) or not units:
            rep.err("book.json", "units must be a non-empty array")
            units = []
        resolved_units = []
        for ui, u in enumerate(units):
            u = self.resolve(u, f"units[{ui}]")
            if u.get("_missing"):
                continue
            resolved_units.append(u)
            uw = u.get("_file", f"units[{ui}]")
            uid = u.get("id")
            if not isinstance(uid, str) or not ID_RE.match(uid):
                rep.err(uw, "unit id missing or invalid")
            elif uid in self.unit_ids:
                rep.err(uw, f"duplicate unit id {uid}")
            self.unit_ids.add(uid)
            if not u.get("title"):
                rep.err(uw, "unit title missing")
            if u.get("kind", "unit") not in ("unit", "front", "back"):
                rep.err(uw, f"unknown unit kind {u.get('kind')!r} (unit, front or back)")
            self.stats["units"] += 1
            unit_lessons = set()
            lessons_resolved = []
            for li, l in enumerate(u.get("lessons", []) or []):
                l = self.resolve(l, f"{uw}/lessons[{li}]")
                if l.get("_missing"):
                    continue
                lessons_resolved.append(l)
                lw = l.get("_file", f"{uw}/lessons[{li}]")
                lid = l.get("id")
                if not isinstance(lid, str) or not ID_RE.match(lid):
                    rep.err(lw, "lesson id missing or invalid")
                elif lid in self.lesson_ids:
                    rep.err(lw, f"duplicate lesson id {lid}")
                self.lesson_ids.add(lid)
                unit_lessons.add(lid)
                if not l.get("title"):
                    rep.err(lw, "lesson title missing")
                if "blocks" not in l:
                    rep.err(lw, "lesson has no blocks")
                pg = l.get("pages")
                if pg is not None:
                    if not (isinstance(pg, list) and len(pg) == 2 and all(isinstance(x, int) for x in pg) and pg[0] <= pg[1]):
                        rep.err(lw, "pages must be [first, last]")
                    else:
                        self.page(lw, pg[0]); self.page(lw, pg[1])
                self.blocks(lw, l.get("blocks", []))
                for qi, q in enumerate(self.load_list(lw, l.get("questions"), "questions")):
                    self.question(f"{lw}/questions", q)
                self.stats["lessons"] += 1
            u["lessons"] = lessons_resolved
            if u.get("blocks"):
                self.blocks(uw, u["blocks"])
            for q in self.load_list(uw, u.get("questions"), "questions"):
                self.question(f"{uw}/questions", q, unit=unit_lessons)
        book["units"] = resolved_units
        for q in self.load_list("book.json", book.get("questions"), "questions"):
            self.question("book.json/questions", q)
        for g in self.load_list("book.json", book.get("glossary"), "glossary"):
            if not isinstance(g, dict) or not g.get("term"):
                rep.err("glossary", "entry needs a term")
        for t in self.load_list("book.json", book.get("tests"), "tests"):
            for qid in t.get("questionIds", []) or []:
                if qid not in self.qids:
                    rep.err(f"tests[{t.get('id')}]", f"unknown question id {qid}")
        return rep, book


def cmd_validate(path, source_mode, partial=False):
    v = Validator(Source(path), source_mode, partial)
    rep, book = v.run()
    for w in rep.warnings[:200]:
        print("warning:", w)
    if len(rep.warnings) > 200:
        print(f"... {len(rep.warnings) - 200} more warnings")
    for e in rep.errors:
        print("ERROR:", e)
    print(json.dumps(v.stats, ensure_ascii=False), json.dumps(v.qtypes, ensure_ascii=False))
    print(f"{len(rep.errors)} error(s), {len(rep.warnings)} warning(s)")
    return 1 if rep.errors else 0


def cmd_pack(folder, out):
    v = Validator(Source(folder))
    rep, _ = v.run()
    if rep.errors:
        for e in rep.errors[:50]:
            print("ERROR:", e)
        print("Refusing to pack: fix the errors above.")
        return 1
    store_ext = {".pdf", ".jpg", ".jpeg", ".png", ".webp", ".glb", ".gif", ".mp3", ".ogg", ".mp4"}
    with zipfile.ZipFile(out, "w", zipfile.ZIP_DEFLATED, compresslevel=9) as z:
        z.write(os.path.join(folder, "book.json"), "book.json")
        for root, _, files in os.walk(folder):
            for f in sorted(files):
                full = os.path.join(root, f)
                rel = os.path.relpath(full, folder).replace(os.sep, "/")
                if rel == "book.json" or f.startswith(".") or f.endswith(".md"):
                    continue
                comp = zipfile.ZIP_STORED if os.path.splitext(f)[1].lower() in store_ext else zipfile.ZIP_DEFLATED
                z.write(full, rel, compress_type=comp)
    print(f"wrote {out} ({os.path.getsize(out) / 1e6:.1f} MB)")
    return 0


def cmd_info(path):
    v = Validator(Source(path))
    rep, book = v.run()
    if not book:
        return cmd_validate(path, False)
    print(f"{book.get('title')} — {book.get('subtitle', '')}  [{book.get('id')} v{book.get('version')}]")
    o = book.get("original") or {}
    print(f"original: {o.get('type', 'none')} {o.get('file', '')} pages={v.page_count}")
    for u in book["units"]:
        print(f"  unit {u.get('number', '')} {u.get('id')}: {u.get('title')}  pages={u.get('pages')}")
        for l in u.get("lessons", []):
            nq = len(v.load_list("", l.get("questions"), "questions"))
            print(f"      {l.get('id'):8} {l.get('title')}  pages={l.get('pages')} blocks={len(l.get('blocks', []))} q={nq}")
    print(json.dumps(v.stats, ensure_ascii=False), f"errors={len(rep.errors)} warnings={len(rep.warnings)}")
    return 0


def cmd_pages(path):
    v = Validator(Source(path))
    rep, book = v.run()
    pages = {}
    for u in (book or {}).get("units", []):
        for l in u.get("lessons", []):
            pg = l.get("pages")
            if isinstance(pg, list) and len(pg) == 2:
                for p in range(pg[0], pg[1] + 1):
                    pages.setdefault(p, []).append(l.get("id"))
    for p in sorted(pages):
        print(p, ", ".join(pages[p]))
    return 0


def main(argv):
    args = [a for a in argv[2:] if not a.startswith("-")]
    if len(argv) < 3 or argv[1] not in ("validate", "pack", "info", "pages") or "-h" in argv or "--help" in argv \
            or not args or (argv[1] == "pack" and len(args) < 2):
        print(__doc__)
        return 2
    if argv[1] == "validate":
        return cmd_validate(argv[2], "--source" in argv, "--partial" in argv)
    if argv[1] == "pack":
        return cmd_pack(args[0], args[1])
    if argv[1] == "info":
        return cmd_info(argv[2])
    return cmd_pages(argv[2])


if __name__ == "__main__":
    sys.exit(main(sys.argv))

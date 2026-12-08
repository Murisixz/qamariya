#!/usr/bin/env python3
# SPDX-License-Identifier: MIT
"""Generates the JSON Schemas in format/schema/ (draft 2020-12).

    python3 tools/gen_schemas.py

The schemas mirror format/SPEC.md. They are permissive about unknown fields
(forward compatibility, SPEC §11) and strict about the shape of known ones. Use them
for editor autocompletion and validation; tools/qbook.py remains the reference
validator (it also checks cross-references such as file paths and unique ids).
"""
import json
import os

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
OUT = os.path.join(ROOT, "format", "schema")
BASE = "https://qamariya.github.io/format/schema/"

S = {"type": "string"}
RICH = {"type": "string", "description": "Rich text: **bold**, ==highlight==, $QMath$, \\n."}
PAGE = {"type": "integer", "minimum": 1, "description": "Original page INDEX (1-based position in the PDF / image list)."}
COLOR = {"type": "string", "pattern": "^#[0-9A-Fa-f]{6}$"}
ID = {"type": "string", "pattern": "^[A-Za-z0-9_.-]{1,80}$"}
PATH = {"type": "string", "pattern": "^(?!/)(?!.*\\.\\.)(?!.*\\\\).+$", "description": "Path inside the package, relative to its root."}
RANGE = {"type": "array", "items": PAGE, "minItems": 2, "maxItems": 2, "description": "[first, last] original page indexes."}
NUM_OR_EXPR = {"type": ["number", "string"], "description": "Number or QScene expression."}
VEC3 = {"type": "array", "items": NUM_OR_EXPR, "minItems": 3, "maxItems": 3}


def ref(name):
    return {"$ref": f"#/$defs/{name}"}


def arr(item, **kw):
    d = {"type": "array", "items": item}
    d.update(kw)
    return d


# Names expressions resolve to built-ins (SPEC §8.1): not allowed as param ids or var names.
RESERVED = ["t", "dt", "pi", "e", "tau", "deg"]


def obj(props, required=(), **kw):
    d = {"type": "object", "properties": props}
    if required:
        d["required"] = list(required)
    d.update(kw)
    return d


def typed(type_name, props, required=()):
    """Branch of a discriminated union on `type`."""
    p = {"type": {"const": type_name}}
    p.update(props)
    return {"if": {"properties": {"type": {"const": type_name}}, "required": ["type"]},
            "then": obj(p, required)}


# ---------------------------------------------------------------- QBook
block_common = {
    "type": S, "id": S, "page": PAGE,
    "origin": {"enum": ["book", "added"]},
    "fallback": RICH,
}
image_props = {"src": PATH, "caption": RICH, "alt": S, "credit": S, "width": {"type": "number", "minimum": 0.2, "maximum": 1}}

block_branches = [
    typed("heading", {"text": RICH, "level": {"enum": [2, 3]}}, ["text"]),
    typed("paragraph", {"text": RICH}, ["text"]),
    typed("list", {"items": arr(RICH), "style": {"enum": ["bullet", "number", "abjad"]}}, ["items"]),
    typed("image", image_props, ["src"]),
    typed("gallery", {"images": arr(obj(image_props, ["src"]), minItems=1)}, ["images"]),
    typed("equation", {"tex": S, "label": S, "caption": RICH, "dir": {"enum": ["rtl", "ltr", "auto"]}}, ["tex"]),
    typed("callout", {"variant": {"enum": ["note", "tip", "important", "warning", "definition", "law", "fact",
                                           "think", "history", "remember", "summary"]},
                      "title": RICH, "text": RICH, "blocks": arr(ref("block"))}, []),
    typed("definition", {"term": S, "termEn": S, "text": RICH}, ["term", "text"]),
    typed("example", {"title": RICH, "problem": RICH, "given": arr(RICH), "solution": arr(ref("block")), "answer": RICH},
          ["problem", "solution"]),
    typed("activity", {"title": RICH, "goal": RICH, "materials": arr(RICH), "steps": arr(RICH),
                       "observation": RICH, "conclusion": RICH}, []),
    typed("table", {"header": arr(RICH), "rows": arr(arr(RICH)), "caption": RICH}, ["rows"]),
    typed("scene3d", {"scene": {"oneOf": [PATH, {"$ref": "qscene.schema.json"}]}, "title": RICH, "caption": RICH,
                      "poster": PATH, "height": {"type": "number"}}, ["scene"]),
    typed("model3d", {"src": PATH, "title": RICH, "caption": RICH, "autoRotate": {"type": "boolean"}}, ["src"]),
    typed("check", {"question": ref("question"), "questionId": S}, []),
    typed("divider", {}, []),
]

question_common = {
    "id": ID, "type": {"enum": ["mcq", "multi", "truefalse", "fill", "numeric", "order", "match", "open"]},
    "stem": RICH, "image": PATH, "scene": PATH,
    "explanation": {"oneOf": [RICH, arr(ref("block"))]},
    "hint": RICH, "difficulty": {"enum": [1, 2, 3]}, "points": {"type": "number", "minimum": 0},
    "page": PAGE, "lesson": S, "tags": arr(S),
    "source": obj({"kind": {"enum": ["book", "author", "generated"]}, "ref": S, "page": PAGE}),
}
question_branches = [
    typed("mcq", {"choices": arr(RICH, minItems=2, maxItems=8), "answer": {"type": "integer", "minimum": 0},
                  "shuffle": {"type": "boolean"}}, ["choices", "answer"]),
    typed("multi", {"choices": arr(RICH, minItems=2, maxItems=8), "answer": arr({"type": "integer", "minimum": 0}, minItems=1),
                    "shuffle": {"type": "boolean"}}, ["choices", "answer"]),
    typed("truefalse", {"answer": {"type": "boolean"}, "correction": RICH}, ["answer"]),
    typed("fill", {"stem": {"type": "string", "pattern": "_{4,}"}, "accept": arr(arr(S, minItems=1), minItems=1)}, ["accept"]),
    typed("numeric", {"value": {"type": "number"}, "tolerance": {"type": "number", "minimum": 0},
                      "absTolerance": {"type": "number", "minimum": 0}, "unit": S}, ["value"]),
    typed("order", {"items": arr(RICH, minItems=2)}, ["items"]),
    typed("match", {"pairs": arr(obj({"left": RICH, "right": RICH}, ["left", "right"]), minItems=2)}, ["pairs"]),
    typed("open", {"modelAnswer": {"oneOf": [RICH, arr(ref("block"))]}, "keywords": arr(S)}, ["modelAnswer"]),
]


def includable(props, required):
    """Units and lessons may be written inline or loaded with `include`."""
    return {
        "type": "object",
        "properties": dict(props, include=PATH),
        "if": {"required": ["include"]},
        "then": {},
        "else": {"required": list(required)},
    }


lesson_props = {
    "id": ID, "title": RICH, "titleEn": S, "summary": RICH, "pages": RANGE,
    "objectives": arr(RICH), "keyTerms": arr(S),
    "kind": {"enum": ["lesson", "review", "reading", "lab"]},
    "blocks": arr(ref("block")),
    "questions": {"oneOf": [arr(ref("question")), PATH]},
}
unit_props = {
    "id": ID, "number": {"type": "integer"},
    "kind": {"enum": ["unit", "front", "back"], "description": "front/back = unnumbered matter (preface, appendix)."},
    "title": RICH, "titleEn": S, "color": COLOR, "pages": RANGE,
    "intro": RICH, "objectives": arr(RICH), "image": PATH,
    "lessons": arr(ref("lesson")),
    "questions": {"oneOf": [arr(ref("question")), PATH]},
    "blocks": arr(ref("block")),
}
test_def = obj({
    "id": ID, "title": S, "description": S,
    "questionIds": arr(S), "shuffle": {"type": "boolean"},
    "timeLimitMinutes": {"type": "number", "exclusiveMinimum": 0},
    "pick": obj({"units": arr(S), "lessons": arr(S), "count": {"type": "integer", "minimum": 1},
                 "types": arr(question_common["type"]), "sources": arr({"enum": ["book", "author", "generated"]})}),
}, ["id", "title"])
glossary_entry = obj({"term": S, "en": S, "definition": RICH, "lesson": S, "page": PAGE}, ["term"])

qbook = {
    "$schema": "https://json-schema.org/draft/2020-12/schema",
    "$id": BASE + "qbook.schema.json",
    "title": "QBook book.json (Qamariya book package manifest)",
    "description": "See format/SPEC.md. Lesson and unit files can be validated with #/$defs/lessonFile and #/$defs/unitFile.",
    "type": "object",
    "required": ["format", "formatVersion", "id", "version", "language", "title", "units"],
    "properties": {
        "format": {"const": "qbook"},
        "formatVersion": {"type": "string", "pattern": "^1\\.[0-9]+$"},
        "id": {"type": "string", "pattern": "^[a-z0-9._-]{3,100}$"},
        "version": S, "language": S, "direction": {"enum": ["rtl", "ltr"]},
        "title": S, "subtitle": S, "subject": S, "edition": S, "publisher": S, "description": RICH, "country": S,
        "grade": obj({"level": {"type": "integer"}, "name": S,
                      "stage": {"enum": ["primary", "basic", "secondary", "university", "other"]}}),
        "authors": arr(S), "cover": PATH, "accentColor": COLOR,
        "original": ref("original"),
        "units": arr(ref("unit"), minItems=1),
        "glossary": {"oneOf": [arr(glossary_entry), PATH]},
        "questions": {"oneOf": [arr(ref("question")), PATH]},
        "tests": {"oneOf": [arr(test_def), PATH]},
        "source": obj({"name": S, "evidence": S, "pdf": S, "pdfUrl": S, "pdfEvidence": S}),
        "package": obj({
            "createdBy": S, "createdAt": S, "tool": S, "license": S, "rights": S, "sourceUrl": S,
            "completeness": obj({"status": {"enum": ["complete", "partial", "draft"]}, "notes": arr(S)}, ["status"]),
        }),
    },
    "$defs": {
        "original": {
            "type": "object",
            "required": ["type"],
            "properties": {
                "type": {"enum": ["pdf", "images"]}, "file": PATH, "pages": arr(PATH, minItems=1),
                "pageCount": {"type": "integer", "minimum": 1},
                "pageImages": {"type": "object", "propertyNames": {"pattern": "^[1-9][0-9]*$"},
                               "additionalProperties": PATH},
                "pageLabels": {"oneOf": [arr(S), obj({"firstNumberedPage": PAGE, "firstNumber": {"type": "integer"}},
                                                       ["firstNumberedPage", "firstNumber"])]},
            },
            "allOf": [
                {"if": {"properties": {"type": {"const": "pdf"}}}, "then": {"required": ["file"]}},
                {"if": {"properties": {"type": {"const": "images"}}}, "then": {"required": ["pages"]}},
            ],
        },
        "unit": includable(unit_props, ["id", "title", "lessons"]),
        "lesson": includable(lesson_props, ["id", "title", "blocks"]),
        "unitFile": obj(unit_props, [], description="A unit file loaded through `include` (fields may also come from the including object)."),
        "lessonFile": obj(lesson_props, [], description="A lesson file loaded through `include`."),
        "block": {"type": "object", "required": ["type"], "properties": block_common, "allOf": block_branches},
        "question": {"type": "object", "required": ["id", "type", "stem"], "properties": question_common,
                     "allOf": question_branches},
        "test": test_def,
        "glossaryEntry": glossary_entry,
    },
}

# ---------------------------------------------------------------- QScene
obj_common = {
    "type": S, "id": S, "position": VEC3, "rotation": VEC3,
    "scale": {"oneOf": [NUM_OR_EXPR, VEC3]},
    "color": {"oneOf": [S, obj({"mix": arr(S, minItems=2, maxItems=2), "t": NUM_OR_EXPR}, ["mix", "t"])]},
    "opacity": NUM_OR_EXPR, "emissive": {"type": ["boolean", "string"]}, "wireframe": {"type": "boolean"},
    "visible": {"type": ["boolean", "string", "number"]},
    "label": {"oneOf": [S, obj({"text": S, "offset": VEC3, "color": S}, ["text"])]},
    "info": RICH, "children": arr({"$ref": "#/$defs/object"}),
}
AXIS = {"enum": ["x", "y", "z"]}
POINT_OR_ID = {"oneOf": [VEC3, S]}
obj_branches = [
    typed("box", {"size": VEC3}, []),
    typed("sphere", {"radius": NUM_OR_EXPR}, []),
    typed("cylinder", {"radius": NUM_OR_EXPR, "radiusTop": NUM_OR_EXPR, "radiusBottom": NUM_OR_EXPR, "height": NUM_OR_EXPR, "axis": AXIS}, []),
    typed("cone", {"radius": NUM_OR_EXPR, "height": NUM_OR_EXPR, "axis": AXIS}, []),
    typed("torus", {"radius": NUM_OR_EXPR, "tube": NUM_OR_EXPR, "arc": NUM_OR_EXPR, "axis": AXIS}, []),
    typed("plane", {"size": arr(NUM_OR_EXPR, minItems=2, maxItems=2), "axis": AXIS, "doubleSided": {"type": "boolean"}}, []),
    typed("disc", {"radius": NUM_OR_EXPR, "axis": AXIS}, []),
    typed("ring", {"innerRadius": NUM_OR_EXPR, "outerRadius": NUM_OR_EXPR, "axis": AXIS}, []),
    typed("arrow", {"from": POINT_OR_ID, "to": POINT_OR_ID, "dir": VEC3, "length": NUM_OR_EXPR, "relative": {"type": "boolean"},
                    "scale": NUM_OR_EXPR, "thickness": NUM_OR_EXPR, "headSize": NUM_OR_EXPR}, []),
    typed("line", {"points": arr(VEC3, minItems=2), "dashed": {"type": "boolean"}, "width": {"type": "number"}, "closed": {"type": "boolean"}}, ["points"]),
    typed("curve", {"x": NUM_OR_EXPR, "y": NUM_OR_EXPR, "z": NUM_OR_EXPR, "range": arr(NUM_OR_EXPR, minItems=2, maxItems=2),
                    "samples": {"type": "integer", "minimum": 2}, "width": {"type": "number"}, "dashed": {"type": "boolean"}}, []),
    typed("tube", {"x": NUM_OR_EXPR, "y": NUM_OR_EXPR, "z": NUM_OR_EXPR, "range": arr(NUM_OR_EXPR, minItems=2, maxItems=2),
                   "samples": {"type": "integer", "minimum": 2}, "radius": NUM_OR_EXPR}, []),
    typed("surface", {"x": NUM_OR_EXPR, "y": NUM_OR_EXPR, "z": NUM_OR_EXPR,
                      "uRange": arr(NUM_OR_EXPR, minItems=2, maxItems=2), "vRange": arr(NUM_OR_EXPR, minItems=2, maxItems=2),
                      "segments": {"oneOf": [{"type": "integer", "minimum": 2, "maximum": 160},
                                             arr({"type": "integer", "minimum": 2, "maximum": 160}, minItems=2, maxItems=2)]},
                      "doubleSided": {"type": "boolean"}}, []),
    typed("rod", {"from": POINT_OR_ID, "to": POINT_OR_ID, "radius": NUM_OR_EXPR, "order": {"enum": [1, 2, 3]}}, ["from", "to"]),
    typed("trail", {"target": S, "length": {"type": "integer", "minimum": 2}, "width": {"type": "number"}}, ["target"]),
    typed("particles", {"count": {"type": "integer", "minimum": 1}, "size": NUM_OR_EXPR, "shape": {"enum": ["dot", "sphere"]}}, ["count"]),
    typed("repeat", {"count": {"type": ["integer", "string"]}, "var": S,
                     "template": {"oneOf": [{"$ref": "#/$defs/object"}, arr({"$ref": "#/$defs/object"})]}}, ["count", "template"]),
    typed("text", {"text": RICH, "size": {"type": "number"}, "background": S}, ["text"]),
    typed("plot", {"size": arr(NUM_OR_EXPR, minItems=2, maxItems=2), "x": arr(NUM_OR_EXPR, minItems=2, maxItems=2),
                   "y": arr(NUM_OR_EXPR, minItems=2, maxItems=2),
                   "functions": arr(obj({"expr": S, "color": S, "label": S, "dashed": {"type": "boolean"}}, ["expr"])),
                   "xLabel": S, "yLabel": S, "marker": obj({"x": NUM_OR_EXPR}), "grid": {"type": "boolean"}}, []),
    typed("model", {"src": PATH, "animation": {"type": ["string", "boolean"]}}, ["src"]),
    typed("group", {}, []),
]
param = obj({
    "id": {"allOf": [ID, {"not": {"enum": RESERVED}}]}, "label": S, "type": {"enum": ["slider", "toggle", "choice"]},
    "min": {"type": "number"}, "max": {"type": "number"}, "step": {"type": "number", "exclusiveMinimum": 0},
    "value": {"type": "number"}, "unit": S,
    "options": arr(obj({"label": S, "value": {"type": "number"}}, ["label", "value"])),
}, ["id"])
camera = obj({"position": arr({"type": "number"}, minItems=3, maxItems=3), "target": arr({"type": "number"}, minItems=3, maxItems=3),
              "fov": {"type": "number"}, "zoom": {"type": "number"}, "type": {"enum": ["perspective", "orthographic"]},
              "autoRotate": {"type": "boolean"}})
qscene = {
    "$schema": "https://json-schema.org/draft/2020-12/schema",
    "$id": BASE + "qscene.schema.json",
    "title": "QScene — declarative interactive 3D scene",
    "description": "See format/SPEC.md §8. Numeric properties accept numbers or expression strings.",
    "type": "object",
    "required": ["format", "objects"],
    "properties": {
        "format": {"const": "qscene"}, "version": {"type": "integer"},
        "title": RICH, "description": RICH,
        "camera": camera,
        "environment": obj({"background": S, "grid": {"type": ["boolean", "number"]}, "axes": {"type": ["boolean", "number"]},
                            "light": {"enum": ["studio", "soft", "night"]}, "fog": {"type": ["boolean", "number"]}}),
        "params": arr(param),
        "vars": {"type": "object", "additionalProperties": NUM_OR_EXPR, "propertyNames": {"not": {"enum": RESERVED}}},
        "time": obj({"autoplay": {"type": "boolean"}, "speed": {"type": "number"}, "loop": NUM_OR_EXPR, "max": NUM_OR_EXPR}),
        "objects": arr({"$ref": "#/$defs/object"}),
        "readouts": arr(obj({"label": S, "expr": NUM_OR_EXPR, "unit": S, "digits": {"type": "integer", "minimum": 0},
                             "visible": {"type": ["boolean", "string", "number"]}}, ["label", "expr"])),
        "steps": arr(obj({"title": S, "text": RICH, "params": {"type": "object", "additionalProperties": {"type": "number"}},
                          "camera": camera, "highlight": arr(S), "time": {"type": "number"}, "playing": {"type": "boolean"}}, ["title"])),
        "legend": arr(obj({"color": S, "label": S}, ["color", "label"])),
    },
    "$defs": {"object": {"type": "object", "required": ["type"], "properties": obj_common, "allOf": obj_branches}},
}


def main():
    os.makedirs(OUT, exist_ok=True)
    for name, doc in (("qbook.schema.json", qbook), ("qscene.schema.json", qscene)):
        with open(os.path.join(OUT, name), "w", encoding="utf-8") as f:
            json.dump(doc, f, ensure_ascii=False, indent=2)
            f.write("\n")
        print("wrote", os.path.join("format", "schema", name))


if __name__ == "__main__":
    main()

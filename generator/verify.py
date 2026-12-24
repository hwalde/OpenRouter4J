#!/usr/bin/env python3
"""Check the generated code against the specification, independently of the generator.

Every operation, every parameter, every field and every union variant of generator/spec/openapi.json must be reachable
in the Java sources. Reads the raw specification and the sources as text on purpose: a mistake in the generator must
not hide itself here.
"""
import json
import pathlib
import re
import sys

GENERATOR = pathlib.Path(__file__).resolve().parent
API = GENERATOR.parent / "openrouter4j/src/main/java/de/entwicklertraining/openrouter4j/api"
SPEC = json.loads((GENERATOR / "spec/openapi.json").read_text(encoding="utf-8"))
# documented corrections count as specification; chosen class names ("x-class") are no concern of this check
for change in json.loads((GENERATOR / "overlay.json").read_text(encoding="utf-8")):
    *way, last = [k.replace("~1", "/").replace("~0", "~") for k in change["at"].split("/")[1:]]
    target = SPEC
    for key in way:
        target = target[key]
    if change["op"] == "remove":
        del target[last]
    elif change["op"] == "append":
        target[last].append(change["value"])
    elif last != "x-class":
        target[last] = change["value"]
SCHEMAS = SPEC["components"]["schemas"]
CLIENT_HEADERS = {"http-referer", "x-openrouter-title", "x-openrouter-categories", "authorization"}
HANDWRITTEN = json.loads((GENERATOR / "handwritten.json").read_text(encoding="utf-8"))
JAVA = {"string": {"String"}, "boolean": {"Boolean"}, "integer": {"Long", "Double"}, "number": {"Double"}}

ops = {f.stem: f.read_text(encoding="utf-8") for f in API.glob("*.java")}
models = {f.stem: f.read_text(encoding="utf-8") for f in (API / "model").glob("*.java")}
problems: list[str] = []
counts = dict(operations=0, parameters=0, fields=0, variants=0, types=0)


def pascal(text: str) -> str:
    return "".join(w[0].upper() + w[1:] for w in re.split(r"[^A-Za-z0-9]+", text) if w)


def follow(schema: dict) -> dict:
    while "$ref" in schema:
        schema = SCHEMAS[schema["$ref"].split("/")[-1]]
    return schema


def fields(schema: dict, seen: tuple = ()) -> dict:
    """Fields of the type itself, including merged parts, excluding union variants."""
    if "$ref" in schema:
        name = schema["$ref"]
        return {} if name in seen else fields(follow(schema), seen + (name,))
    result = {}
    for part in schema.get("allOf", []):
        result.update(fields(part, seen))
    result.update(schema.get("properties", {}))
    return result


def variants(schema: dict) -> list[dict]:
    found = []
    for v in schema.get("oneOf", []) + schema.get("anyOf", []):
        if v.get("type") != "null":
            found.append(v)
    return found


def kinds(schema: dict, seen: tuple = ()) -> set[str]:
    if "$ref" in schema:
        name = schema["$ref"]
        return set() if name in seen else kinds(follow(schema), seen + (name,))
    result: set[str] = set()
    for part in schema.get("oneOf", []) + schema.get("anyOf", []) + schema.get("allOf", []):
        result |= kinds(part, seen)
    declared = schema.get("type")
    if isinstance(declared, list):
        result |= set(declared)
    elif declared and not result:
        result.add(declared)
    if not result and "properties" in schema:
        result.add("object")
    return result - {"null"}


def check_type(where: str, java: str, schema: dict) -> None:
    """A getter whose type cannot hold a documented JSON type would silently read null."""
    counts["types"] += 1
    java = java.split(".")[-1] if "<" not in java else java
    allowed = kinds(schema)
    if java in models or java == "Object" or not allowed:
        return
    if java.startswith("List<"):
        ok = {"array"}
    elif java.startswith("Map<"):
        ok = {"object"}
    else:
        ok = {k for k, names in JAVA.items() if java in names}
    if not allowed <= ok:
        problems.append(f"{where}: {java} cannot hold {sorted(allowed - ok)}")


def check_fields(where: str, schema: dict, source: str, reads: bool) -> None:
    for name, value in fields(schema).items():
        counts["fields"] += 1
        if f'"{name}"' not in source:
            problems.append(f"{where}: field {name} is missing")
        elif reads:
            getter = re.search(r"public ([^(\n]+?) \w+\(\) \{\s*return (?:Json\.)?get(?:List|Map)?\((?:json, )?" + re.escape(f'"{name}"'), source)
            if not getter:
                problems.append(f"{where}: no getter for {name}")
            else:
                check_type(f"{where}.{name}", getter.group(1), value)


def class_name(op_id: str) -> str:
    name = pascal(op_id)
    return name.removesuffix("Request")


for path, item in SPEC["paths"].items():
    for method, op in item.items():
        if method not in ("get", "post", "put", "patch", "delete"):
            continue
        counts["operations"] += 1
        where = f"{method.upper()} {path}"
        hand = HANDWRITTEN.get(op["operationId"])
        name = class_name(op["operationId"])
        request = ops.get(hand["class"] if hand else name + "Request")
        if request is None:
            problems.append(f"{where}: no request class")
            continue
        if not hand and f'return "{method.upper()}"' not in request:
            problems.append(f"{where}: wrong method")
        for p in op.get("parameters", []):
            if "$ref" in p:
                p = SPEC["components"]["parameters"][p["$ref"].split("/")[-1]]
            if hand or p["in"] == "path" or p["name"].lower() in CLIENT_HEADERS:
                continue
            counts["parameters"] += 1
            if f'"{p["name"]}"' not in request:
                problems.append(f"{where}: parameter {p['name']} is missing")
        contents = op.get("requestBody", {}).get("content", {})
        if hand:
            # the handwritten builder adds its own setters: look at both sources
            request += (API.parent / hand["builder"]).read_text(encoding="utf-8")
        for kind, content in contents.items():
            if kind == "application/json" or len(contents) == 1:
                check_fields(where, content["schema"], request, reads=False)
                if not hand and variants(follow(content["schema"])) and "Builder body(" not in request:
                    problems.append(f"{where}: union body without body()")
        if hand:
            continue
        for status, answer in op["responses"].items():
            content = answer.get("content", {}).get("application/json")
            if status.startswith("2") and content:
                check_fields(f"{where} {status}", content["schema"], ops[name + "Response"], reads=True)

# bodies sent as a form have no value class, their fields are setters of the request
FORMS = {content["schema"]["$ref"].split("/")[-1] for item in SPEC["paths"].values() for op in item.values()
         if isinstance(op, dict) for kind, content in op.get("requestBody", {}).get("content", {}).items()
         if kind == "application/x-www-form-urlencoded" and "$ref" in content["schema"]}
by_name = {k.lower(): k for k in models}


def check_union(where: str, schema: dict, source: str) -> None:
    returns = re.findall(r"public (\S.*?) as\w+\(\)", source)
    for v in variants(schema):
        counts["variants"] += 1
        if "$ref" in v:
            target = pascal(v["$ref"].split("/")[-1]).lower()
            found = any(r.lower() == target for r in returns)
            wanted = kinds(v)
        else:
            found, wanted = False, kinds(v)
        for r in returns:
            if r.startswith("List<"):
                found |= wanted == {"array"}
            elif r.startswith("Map<") or r in models or r == "Object":
                found |= "$ref" not in v and (wanted == {"object"} or r in models and "of(Object" in models[r])
            else:
                found |= any(r in JAVA.get(w, ()) for w in wanted)
        if not found:
            problems.append(f"{where}: no access to variant {v.get('$ref', sorted(wanted))}")


for name, schema in SCHEMAS.items():
    key = by_name.get(pascal(name).lower())
    if key is None:
        if fields(schema) and name not in FORMS:
            problems.append(f"schema {name}: no class")
        continue
    source = models[key]
    check_fields(f"schema {name}", schema, source, reads=True)
    if len(variants(schema)) > 1 and " as" in source:
        check_union(f"schema {name}", schema, source)
    elif len(variants(schema)) > 1 and "enum" not in json.dumps(schema):
        problems.append(f"schema {name}: union without variants")

print(", ".join(f"{v} {k}" for k, v in counts.items()) + f": {len(problems)} problems")
print("\n".join(problems[:60]))
sys.exit(1 if problems else 0)

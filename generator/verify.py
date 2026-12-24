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
counts = dict(operations=0, parameters=0, fields=0, setters=0, required=0, variants=0, types=0, nested=0)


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
                check_nested(f"{where}.{name}", value, [getter.group(1)])


def is_enum(schema: dict) -> bool:
    """An open enumeration (known values or any text) is one text type, not a union."""
    schema = follow(schema)
    return "enum" in schema or "const" in schema or kinds(schema) == {"string"} or bool(
        variants(schema)) and all(is_enum(v) for v in variants(schema))


def accessors(source: str) -> list[str]:
    return re.findall(r"public (\S.*?) as\w+\(\)", source)


def uncovered(schema: dict, returns: list[str]) -> list[str]:
    missing = []
    for v in variants(schema):
        found, wanted = False, kinds(v)
        if "$ref" in v:
            target = pascal(v["$ref"].split("/")[-1]).lower()
            found = any(r.lower() == target for r in returns)
        for r in returns:
            if r.startswith("List<"):
                found |= wanted == {"array"} and ("$ref" in v or shape(r) in wanted_shapes(v))
            elif r.startswith("Map<") or r in models or r == "Object":
                found |= "$ref" not in v and (wanted == {"object"} or r in models and "of(Object" in models[r])
            else:
                found |= any(r in JAVA.get(w, ()) for w in wanted)
        if not found:
            missing.append(str(v.get("$ref", sorted(wanted))))
    return missing


def check_union(where: str, schema: dict, returns: list[str]) -> None:
    counts["variants"] += len(variants(schema))
    problems.extend(f"{where}: no access to variant {v}" for v in uncovered(schema, returns))
    for v in variants(schema):
        if "$ref" not in v and fields(v):
            holders = [r for r in returns if r in models and all(f'"{f}"' in models[r] for f in fields(v))]
            if not holders and "Map<String, Object>" not in returns:
                problems.append(f"{where}: no variant holds {sorted(fields(v))}")
            check_nested(where, v, holders[:1])


visited: set[str] = set()
SHARED = {pascal(name).lower() for name in SCHEMAS}


def check_nested(where: str, schema: dict, types: list[str]) -> None:
    """Types declared in place have no name in the specification: they are found through the method that uses them."""
    while "$ref" not in schema and not variants(schema):
        if kinds(schema) == {"array"} and "items" in schema:
            schema = schema["items"]
        elif not fields(schema) and isinstance(schema.get("additionalProperties"), dict):
            schema = schema["additionalProperties"]
        else:
            break
    if "$ref" in schema:
        return
    found = {w for t in types for w in re.findall(r"\w+", t) if w in models and w.lower() not in SHARED}
    if len(variants(schema)) > 1:
        # overloads may offer single variants next to the union type
        unions = {w for w in found if accessors(models[w])}
        silent = {w for w in found - unions if "extends JsonValue" in models[w] and "return get" not in models[w]}
        if silent and not unions and not all(is_enum(v) for v in variants(schema)):
            problems.append(f"{where}: {sorted(silent)} offers no variant for reading")
        if not unions and not all(is_enum(v) for v in variants(schema)):
            check_union(where, schema, [t.split(".")[-1] if "<" not in t else t for t in types])
        # the union type is the one that covers most: other overloads take the type of an item or of one variant
        found = {min(sorted(unions), key=lambda w: len(uncovered(schema, accessors(models[w]))))} if unions else set()
    for key in sorted(found - visited):
        visited.add(key)
        counts["nested"] += 1
        check_class(f"{where} ({key})", schema, models[key])


def check_class(where: str, schema: dict, source: str) -> None:
    check_fields(where, schema, source, reads=True)
    check_setters(where, schema, source)
    if len(variants(schema)) > 1 and " as" in source:
        check_union(where, schema, accessors(source))
    elif len(variants(schema)) > 1 and not all(is_enum(v) for v in variants(schema)):
        problems.append(f"{where}: union without variants")


def check_setters(where: str, schema: dict, source: str, by_hand: str = "", aliases: dict = {}) -> None:
    """Every field can be set, by at least one overload that takes a documented type."""
    if "class Builder" not in source and "public B " not in source:
        return
    source = source[source.index("class Builder"):] if "class Builder" in source else source
    for name, value in fields(schema).items():
        counts["setters"] += 1
        setter = r"public (?:Builder|B) \w+\(([^)]*)\) \{\s*Json\.(?:put|add|entry)\(\w+, " + re.escape(f'"{name}"')
        types = [m.group(1).rsplit(" ", 1)[0] for m in re.finditer(setter, source)]
        if not types:
            if f'"{name}"' not in by_hand and name not in aliases:
                problems.append(f"{where}: no setter for {name}")
            continue
        check_nested(f"{where}.{name}", value, types)
        allowed, ok = kinds(value), False
        for java in types:
            java = java.split(".")[-1] if "<" not in java else java
            simple = {"long": "Long", "double": "Double", "boolean": "Boolean"}.get(java, java)
            ok |= (simple in models or simple in ("Object", "Upload", "JSONObject") or not allowed
                   or simple.startswith("UnaryOperator") or simple.endswith("...")
                   or simple.startswith("List<") and "array" in allowed or simple.startswith("Map<") and "object" in allowed
                   or any(simple in JAVA.get(k, ()) for k in allowed))
        if not ok and not by_hand:
            problems.append(f"{where}: no setter of {name} takes {sorted(allowed)}, only {types}")


def check_required(where: str, schema: dict, before: dict | None, source: str) -> None:
    """Mandatory fields are checked, except those that became mandatory after the last release."""
    if "Json.require(" not in source and "class Builder" not in source:
        return
    now, was = required(schema), None if before is None else required(before)
    for name in now if was is None else now & was:
        counts["required"] += 1
        if f'Json.require(json, "{name}")' not in source and f'form.require("{name}")' not in source:
            problems.append(f"{where}: mandatory {name} is not checked")


def required(schema: dict, seen: tuple = ()) -> set[str]:
    if "$ref" in schema:
        name = schema["$ref"]
        return set() if name in seen else required(follow(schema), seen + (name,))
    result = set(schema.get("required", []))
    for part in schema.get("allOf", []):
        result |= required(part, seen)
    return result & set(fields(schema))


def shape(java: str) -> str:
    """List<List<Double>> -> [[number]]"""
    if java.startswith("List<"):
        return "[" + shape(java[5:-1]) + "]"
    if java.startswith("Map<") or java == "Object":
        return "object"
    return {"String": "string", "Boolean": "boolean", "Long": "number", "Double": "number"}.get(java, "model")


def wanted_shapes(schema: dict) -> set[str]:
    if "$ref" in schema:
        return {"model"}
    if kinds(schema) == {"array"}:
        return {"[" + s + "]" for s in wanted_shapes(schema.get("items", {}))}
    if schema.get("oneOf") or schema.get("anyOf") or schema.get("enum"):
        return {"model", "string", "number", "boolean"}
    return {{"integer": "number", "object": "model"}.get(k, k) for k in kinds(schema)} or {"object"}


def class_name(op_id: str) -> str:
    name = pascal(op_id)
    return name.removesuffix("Request")


RELEASED_FILE = GENERATOR / "spec/released.json"
RELEASED = json.loads(RELEASED_FILE.read_text(encoding="utf-8")) if RELEASED_FILE.exists() else None


def released_body(op_id: str, kind: str) -> dict | None:
    for item in RELEASED["paths"].values() if RELEASED else ():
        for op in item.values():
            if isinstance(op, dict) and op.get("operationId") == op_id:
                return op.get("requestBody", {}).get("content", {}).get(kind, {}).get("schema")
    return None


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
        if not hand:
            if f'return "{method.upper()}"' not in request:
                problems.append(f"{where}: wrong method")
            url = re.search(r"this\.url = (.*) \+ b\.query;", request)
            route = re.sub(r'" \+ Json\.segment\(b\.\w+\)(?: \+ ")?', "{}", url.group(1) if url else "").strip('"')
            if route != re.sub(r"\{[^}]*\}", "{}", path.removeprefix("/api/alpha")):
                problems.append(f"{where}: wrong route {route}")
            if f"return {name}Request.builder(" not in ops["OpenRouterEndpoints"]:
                problems.append(f"{where}: no entry point on the client")
        for p in item.get("parameters", []) + op.get("parameters", []):
            if "$ref" in p:
                p = SPEC["components"]["parameters"][p["$ref"].split("/")[-1]]
            if hand or p["in"] == "path" or p["name"].lower() in CLIENT_HEADERS:
                continue
            counts["parameters"] += 1
            if f'"{p["name"]}"' not in request:
                problems.append(f"{where}: parameter {p['name']} is missing")
        contents = op.get("requestBody", {}).get("content", {})
        by_hand = (API.parent / hand["builder"]).read_text(encoding="utf-8") if hand else ""
        for kind, content in contents.items():
            if kind == "application/json":
                check_setters(where, content["schema"], request, by_hand, (hand or {}).get("aliases", {}))
                if not hand:
                    before = released_body(op["operationId"], kind)
                    check_required(where, content["schema"], before, request)
        if hand:
            # the handwritten builder adds its own setters: look at both sources
            request += by_hand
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


for name, schema in SCHEMAS.items():
    key = by_name.get(pascal(name).lower())
    if key is None:
        if fields(schema) and name not in FORMS:
            problems.append(f"schema {name}: no class")
        continue
    source = models[key]
    check_class(f"schema {name}", schema, source)
    check_required(f"schema {name}", schema, (RELEASED or {}).get("components", {}).get("schemas", {}).get(name), source)

print(", ".join(f"{v} {k}" for k, v in counts.items()) + f": {len(problems)} problems")
print("\n".join(problems[:60]))
sys.exit(1 if problems else 0)

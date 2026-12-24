#!/usr/bin/env python3
"""Decide whether the working copy can be released without a human, and prepare the release.

    release_gate.py update     regenerate from generator/spec/openapi.json, naming new operations
    release_gate.py check      compare the built library with the last release on Maven Central
    release_gate.py pending    print the tag that never reached Maven Central, if any
    release_gate.py version    print the current version
    release_gate.py prepare    after a successful check: bump the version, write the CHANGELOG entry

`check` answers with one word on the last line and an exit code:
    additive (0)   only additions since the last release: may be released automatically
    unchanged (0)  the public API is identical: nothing to release
    breaking (3)   something was removed or changed: a human decides
"""
import json
import pathlib
import re
import subprocess
import sys
import tempfile
import datetime as dt
import urllib.request

GENERATOR = pathlib.Path(__file__).resolve().parent
ROOT = GENERATOR.parent
CENTRAL = "https://repo1.maven.org/maven2/"
ARTIFACT = CENTRAL + "de/entwicklertraining/openrouter4j/"
JAPICMP = CENTRAL + "com/github/siom79/japicmp/japicmp/0.23.1/japicmp-0.23.1-jar-with-dependencies.jar"
VERSION = re.compile(r"\d+\.\d+\.\d+")
METHODS = ("get", "post", "put", "patch", "delete")
NEW = GENERATOR / "target" / "generated-from.json"
RELEASED = GENERATOR / "spec" / "released.json"


def download(url: str) -> bytes:
    request = urllib.request.Request(url, headers={"User-Agent": "openrouter4j-generator"})
    with urllib.request.urlopen(request, timeout=60) as response:
        return response.read()


def run(*cmd: str, cwd: pathlib.Path = ROOT) -> subprocess.CompletedProcess:
    return subprocess.run(cmd, cwd=cwd, capture_output=True, text=True)


def version() -> str:
    # the first <version> of the parent pom
    found = re.search(r"<version>([^<]+)</version>", (ROOT / "pom.xml").read_text(encoding="utf-8"))
    if not found or not VERSION.fullmatch(found.group(1)):
        sys.exit("cannot read a release version from pom.xml")
    return found.group(1)


def as_tuple(v: str) -> tuple[int, ...]:
    return tuple(int(p) for p in v.split("."))


def last_release() -> str:
    metadata = download(ARTIFACT + "maven-metadata.xml").decode("utf-8")
    return max((v for v in re.findall(r"<version>([^<]+)</version>", metadata) if VERSION.fullmatch(v)), key=as_tuple)


def operations(spec: dict) -> dict[str, tuple[str, dict]]:
    return {op["operationId"]: (f"{method.upper()} {path}", op)
            for path, item in spec["paths"].items() for method, op in item.items()
            if method in METHODS and "operationId" in op}


def camel(text: str) -> str:
    words = [w for w in re.split(r"[^A-Za-z0-9]+", text) if w]
    first = words[0].lower() if words[0].isupper() else words[0][0].lower() + words[0][1:]
    return first + "".join(w[0].upper() + w[1:] for w in words[1:])


def update() -> int:
    """New operations get a permanent call name: <tag>.<operationId>. Existing names never change."""
    names_file = GENERATOR / "endpoints.json"
    names = json.loads(names_file.read_text(encoding="utf-8"))
    spec = json.loads((GENERATOR / "spec" / "openapi.json").read_text(encoding="utf-8"))
    for change in json.loads((GENERATOR / "overlay.json").read_text(encoding="utf-8")):
        parts = [p.replace("~1", "/").replace("~0", "~") for p in change["at"].split("/")[1:]]
        if len(parts) == 4 and parts[0] == "paths" and parts[3] == "operationId":
            spec["paths"][parts[1]][parts[2]]["operationId"] = change["value"]
    for op_id, (where, op) in operations(spec).items():
        if op_id not in names:
            names[op_id] = f"{camel((op.get('tags') or ['misc'])[0])}.{camel(op_id)}"
            print(f"new operation {where}: client.{names[op_id].replace('.', '().')}()")
    names_file.write_text(json.dumps(dict(sorted(names.items())), indent=2) + "\n", encoding="utf-8")
    result = run("mvn", "-B", "-q", "compile", "exec:java", cwd=GENERATOR)
    if result.returncode:
        print((result.stdout + result.stderr)[-3000:])
        print("generation failed")
        return 1
    return 0


def newly_required() -> list[str]:
    """Checks a builder makes now and did not make in the last release. The API comparison cannot see these."""
    if not RELEASED.exists():
        return ["generator/spec/released.json is missing, nothing to compare with"]
    old, new = (json.loads(f.read_text(encoding="utf-8")) for f in (RELEASED, NEW))
    found = []

    def compare(where: str, a: object, b: object) -> None:
        if not isinstance(a, dict) or not isinstance(b, dict):
            return
        for name in set(b.get("required") or []) - set(a.get("required") or []) if isinstance(b.get("required"), list) else ():
            found.append(f"{where}: {name} became mandatory")
        for name, schema in (b.get("properties") or {}).items():
            compare(f"{where}.{name}", (a.get("properties") or {}).get(name), schema)
        for part in ("items", "additionalProperties"):
            compare(where, a.get(part), b.get(part))
        for part in ("allOf", "oneOf", "anyOf"):
            for x, y in zip(a.get(part) or [], b.get(part) or []):
                if x.get("title") == y.get("title") and x.get("$ref") == y.get("$ref"):
                    compare(where, x, y)

    for name, schema in new["components"]["schemas"].items():
        compare(name, old["components"]["schemas"].get(name), schema)
    before = operations(old)
    for op_id, (where, op) in operations(new).items():
        if op_id not in before:
            continue
        was = before[op_id][1]

        def mandatory(spec: dict, o: dict) -> set[str]:
            return {p["name"] for p in inputs(spec, o) if p.get("required")}

        for name in mandatory(new, op) - mandatory(old, was):
            found.append(f"{where}: parameter {name} became mandatory")
        for kind, content in op.get("requestBody", {}).get("content", {}).items():
            compare(where, was.get("requestBody", {}).get("content", {}).get(kind, {}).get("schema"), content.get("schema"))
    return found


def check() -> int:
    current, last = version(), last_release()
    if as_tuple(current)[0] != as_tuple(last)[0]:
        print(f"{current} starts a new major version after {last}")
        print("breaking")
        return 3
    classes = ROOT / "openrouter4j" / "target" / "classes"
    if not classes.is_dir():
        sys.exit("build the library first: mvn verify")
    with tempfile.TemporaryDirectory() as tmp:
        work = pathlib.Path(tmp)
        (work / "japicmp.jar").write_bytes(download(JAPICMP))
        (work / "old.jar").write_bytes(download(f"{ARTIFACT}{last}/openrouter4j-{last}.jar"))
        if run("jar", "cf", str(work / "new.jar"), "-C", str(classes), ".").returncode:
            sys.exit("cannot pack the built classes")
        base = ("java", "-jar", str(work / "japicmp.jar"), "-o", str(work / "old.jar"), "-n", str(work / "new.jar"),
                "--ignore-missing-classes", "--only-modified")
        report = run(*base)
        if report.returncode:
            sys.exit("comparison failed: " + report.stderr[-1000:])
        incompatible = run(*base, "--only-incompatible", "--error-on-binary-incompatibility",
                           "--error-on-source-incompatibility")
    if incompatible.returncode:
        lines = [l.strip() for l in report.stdout.splitlines() if re.match(r"\s*(---|\*\*\*|\+\+\+)!", l)]
        if not lines:
            sys.exit("comparison failed: " + incompatible.stderr[-1000:])
        print(f"{len(lines)} incompatible changes since {last}:")
        print("\n".join(lines[:40]))
        print("breaking")
        return 3
    stricter = newly_required()
    if stricter:
        print("calls that worked with the last release would fail:")
        print("\n".join(stricter[:40]))
        print("breaking")
        return 3
    changed = re.search(r"^\s*(\*\*\*|\+\+\+)", report.stdout, re.M)
    print(f"compared with {last}")
    print("additive" if changed else "unchanged")
    return 0


def pending() -> int:
    """Prints the newest tag of the current major version that never reached Maven Central, if there is one.

    Only this workflow tags minor versions. A new major version is uploaded by a human, never by this repetition.
    """
    last = as_tuple(last_release())
    tags = [t[1:] for t in run("git", "tag", "--list", "v*").stdout.split() if VERSION.fullmatch(t[1:])]
    waiting = [t for t in tags if as_tuple(t) > last and as_tuple(t)[0] == last[0]]
    if not waiting:
        return 1
    print("v" + max(waiting, key=as_tuple))
    return 0


def show_version() -> int:
    print(version())
    return 0


def properties(schema: dict, at: str, found: set[str]) -> None:
    if isinstance(schema, dict):
        for name, value in (schema.get("properties") or {}).items():
            if isinstance(value, dict):
                found.add(f"{at}.{name}" + (" (removed by OpenRouter)" if value.get("deprecated") else ""))
                properties(value, f"{at}.{name}", found)
        for part in ("allOf", "oneOf", "anyOf"):
            for value in schema.get(part) or []:
                properties(value, at, found)
        for part in ("items", "additionalProperties"):
            properties(schema.get(part), at, found)


def inputs(spec: dict, op: dict) -> list[dict]:
    return [spec["components"]["parameters"][p["$ref"].split("/")[-1]] if "$ref" in p else p
            for p in op.get("parameters", [])]


def changelog(new_version: str) -> str:
    new = json.loads(NEW.read_text(encoding="utf-8"))
    old = json.loads(RELEASED.read_text(encoding="utf-8")) if RELEASED.exists() else {"paths": {}, "components": {"schemas": {}}}
    names = json.loads((GENERATOR / "endpoints.json").read_text(encoding="utf-8"))
    before, now = operations(old), operations(new)
    dead = [f"- `client.{names[i].replace('.', '().')}()`: `{now[i][0]}`" for i in sorted(now)
            if now[i][1].get("deprecated") and i in before and not before[i][1].get("deprecated")]
    parameters = []
    for i in sorted(now):
        known = {p["name"]: p for p in inputs(old, before[i][1])} if i in before else None
        for p in inputs(new, now[i][1]) if known is not None else ():
            if p["name"] not in known:
                parameters.append(f"- `{now[i][0]}`: `{p['name']}`")
            elif p.get("deprecated") and not known[p["name"]].get("deprecated"):
                dead.append(f"- `{now[i][0]}`: parameter `{p['name']}`")
    added = [f"- `client.{names[i].replace('.', '().')}()`: `{now[i][0]}`" for i in sorted(now) if i not in before]
    a, b = set(), set()
    for spec, into in ((old, a), (new, b)):
        for name, schema in spec["components"]["schemas"].items():
            properties(schema, name, into)
        for where, op in operations(spec).values():
            for content in op.get("requestBody", {}).get("content", {}).values():
                properties(content.get("schema"), where, into)
            for answer in op.get("responses", {}).values():
                for content in answer.get("content", {}).values():
                    properties(content.get("schema"), f"{where} response", into)
    mark = " (removed by OpenRouter)"
    fields = sorted(f for f in b - a if f.removesuffix(mark) not in a)
    gone = sorted(f.removesuffix(mark) for f in b - a if f.endswith(mark) and f.removesuffix(mark) in a)
    text = f"## [{new_version}] - {dt.date.today().isoformat()}\n\nFollows the OpenRouter specification of this date.\n"
    if added:
        text += "\n### Added operations\n\n" + "\n".join(added) + "\n"
    if parameters:
        text += "\n### Added parameters\n\n" + "\n".join(parameters) + "\n"
    if fields:
        text += "\n### Added fields\n\n" + "\n".join(f"- `{f}`" for f in fields[:60]) + "\n"
        if len(fields) > 60:
            text += f"- and {len(fields) - 60} more\n"
    if dead or gone:
        text += "\n### Deprecated\n\n" + "\n".join(dead + [f"- `{f}`" for f in gone[:60]]) + "\n"
    return text


def prepare() -> int:
    current, last = version(), last_release()
    if as_tuple(current)[0] != as_tuple(last)[0]:
        sys.exit("a new major version is not prepared automatically")
    tagged = run("git", "tag", "--list", f"v{current}").stdout.strip()
    if as_tuple(current) > as_tuple(last) and not tagged:
        new_version = current  # bumped by hand, never released
    else:
        major, minor, _ = max(as_tuple(current), as_tuple(last))
        new_version = f"{major}.{minor + 1}.0"
        for pom in (ROOT / "pom.xml", ROOT / "openrouter4j" / "pom.xml", ROOT / "openrouter4j-examples" / "pom.xml"):
            text = pom.read_text(encoding="utf-8")
            pom.write_text(text.replace(f"<version>{current}</version>", f"<version>{new_version}</version>", 1),
                           encoding="utf-8")
    log = ROOT / "CHANGELOG.md"
    text = log.read_text(encoding="utf-8")
    if f"## [{new_version}]" not in text:
        at = text.index("\n## [") + 1
        log.write_text(text[:at] + changelog(new_version) + "\n" + text[at:], encoding="utf-8")
    RELEASED.write_text(NEW.read_text(encoding="utf-8"), encoding="utf-8")
    print(new_version)
    return 0


if __name__ == "__main__":
    stages = {"update": update, "check": check, "prepare": prepare, "pending": pending, "version": show_version}
    if len(sys.argv) != 2 or sys.argv[1] not in stages:
        print(__doc__)
        sys.exit(2)
    sys.exit(stages[sys.argv[1]]())

#!/usr/bin/env python3
"""Fetch the published OpenRouter specification into generator/spec/openapi.json.

Prints "changed" or "unchanged". The snapshot is reformatted, and everything that looks like an API key is
replaced: the published examples contain key-shaped strings, and a repository that needs exceptions from secret
scanning is no longer protected by it.
"""
import json
import pathlib
import re
import sys
import urllib.request

URL = "https://openrouter.ai/openapi.json"
TARGET = pathlib.Path(__file__).resolve().parent / "spec" / "openapi.json"
KEY = re.compile(r"sk-or-v1-[A-Za-z0-9]{16,}")


def main() -> int:
    source = sys.argv[1] if len(sys.argv) > 1 else URL
    if source.startswith("https://"):
        with urllib.request.urlopen(
                urllib.request.Request(source, headers={"User-Agent": "openrouter4j-generator"}), timeout=60) as response:
            raw = response.read().decode("utf-8")
    else:
        raw = pathlib.Path(source).read_text(encoding="utf-8")
    spec = json.loads(raw)
    if len(spec.get("paths", {})) < 50 or "components" not in spec:
        print("this does not look like the OpenRouter specification, nothing was written", file=sys.stderr)
        return 1
    text = KEY.sub("sk-or-v1-example", json.dumps(spec, indent=1, ensure_ascii=False)) + "\n"
    if TARGET.exists() and TARGET.read_text(encoding="utf-8") == text:
        print("unchanged")
        return 0
    TARGET.parent.mkdir(parents=True, exist_ok=True)
    TARGET.write_text(text, encoding="utf-8")
    print("changed")
    return 0


if __name__ == "__main__":
    sys.exit(main())

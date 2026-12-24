# Generator

Builds `openrouter4j/src/main/java/.../openrouter4j/api` from the OpenRouter specification. Never edit that folder:
the build fails when it differs from what the generator produces.

```bash
python3 generator/fetch_spec.py            # fetch the current specification
python3 generator/release_gate.py update   # name new operations, regenerate
python3 generator/verify.py                # is everything the specification has reachable in the code?
mvn verify && python3 generator/release_gate.py check   # additive, unchanged or breaking?
```

| File | Purpose |
|---|---|
| `spec/openapi.json` | the specification the code was generated from |
| `spec/released.json` | what the last release was generated from. What OpenRouter removes since then stays, deprecated; what it makes mandatory is not enforced by the builders. `release_gate.py prepare` updates it. For a release by hand: `cp target/generated-from.json spec/released.json` |
| `endpoints.json` | operationId to call name, `keys.create` is `client.keys().create()`. Names are public API: append only |
| `overlay.json` | corrections where the specification is wrong or names are unreadable, each with a reason. An entry that is no longer needed stops the generation |
| `handwritten.json` | operations with a handwritten builder; the generator adds the fields it lacks as a base class |
| `src/main/runtime` | support classes copied next to the generated code |
| `src/main/resources/fluent` | the templates |

`.github/workflows/release.yml` runs this every day and publishes pure additions. A removed or retyped member stops
it: decide whether to repair it with an overlay entry or to release a new major version (delete `spec/released.json`
for that, regenerate, and copy the result back). An upload that failed is repeated on the next day from its tag; major
versions are never uploaded by the workflow.

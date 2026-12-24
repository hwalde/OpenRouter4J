# Migrating from 1.x to 2.0

Since 2.0 every endpoint except Chat Completions, Messages and Responses is generated from the OpenRouter
specification. Nothing the specification documents is missing any more, and new API features arrive without anyone
having to write them by hand.

**Chat, Messages and Responses keep their builders, tool loop and streaming.** Most applications only use these and
need no change at all.

## What changes for the other endpoints

| 1.x | 2.0 |
|---|---|
| classes in one package per endpoint, `OpenRouterRerankRequest` | `de.entwicklertraining.openrouter4j.api`, `CreateRerankRequest`; value types in `api.model` |
| `client.keys().create()`, `client.rerank()` and nearly all other entry points | the same names |
| `client.externalUsers().register(user)`, `.update(user, active)` | `.register().user(user)`, `.update(user).isActive(active)` |
| `client.organization().settings().update(enabled)` | `.update().isFilteredModelCatalogEnabled(enabled)` |
| `client.privateEndpoints().validate(id, workspaceId)` | `.validate(id).workspaceId(workspaceId)` |
| `client.creditPurchases().buy(amount)` | `.buy()` with the amount set on the builder |
| `.providerOrder("Cohere").allowFallbacks(false)` | `.provider(p -> p.order("Cohere").allowFallbacks(false))` |
| `.addDocument("text")` | the same, or all at once: `.documents("a", "b")` |
| `.fileByPath(path)` | `.file(Upload.of(path))` |
| `.audioByPath(path)` for transcriptions | `.inputAudio(STTInlineInputAudio.builder().data(Upload.of(path).base64()).format("wav").build())` |
| `Integer` in getters | `Long` |
| `null` for a missing list | an empty list |
| `awaitCompletion(client)` for videos | `OpenRouterPolling.await(...)`, for every kind of job |
| response helpers such as `isTerminal()` | compare `status()` |
| argument checks beyond required fields | left to the API, which knows the current limits |

Every generated value reads fields it does not know with `field("name")` (on an answer: `body().field("name")`), every builder sends them with
`set("name", value)`.

## Behaviour to check

* `client.decisions()` now calls `POST /decisions`. The alpha route of 1.x is `client.alphaDecisions()`.
* `client.interns()` is gone: OpenRouter withdrew these endpoints. Vault secrets and connections of interns are under
  `client.vault()`.
* The typed setters on the chat, messages and responses builders are new. A value that is set both ways, for example
  `.temperatureNull().temperature(0.5)`, is reported by `build()` instead of one of them silently winning.
* `null` passed to an overloaded setter needs a cast, for example `.stop((String) null)`. To send an explicit JSON
  `null` use the `...Null()` method.

## Fixed on the way

* Updates (`PATCH`, `PUT`) reach the API. They failed with "Unsupported HTTP method" in every 1.x version on Maven Central.
* `messages()` and `responses()` with a streaming handler deliver events from `execute()`, and `onComplete` is called
  exactly once. Errors arrive as the same exceptions as without streaming. Only when
  all retries are used up do they differ: a stream reports the last error itself, not an `ApiTimeoutException`.
* `client.appAttribution(...)` applies to every request, not only to chat.

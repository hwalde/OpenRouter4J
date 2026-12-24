# OpenRouter4J

OpenRouter4J is a fluent Java wrapper for the [OpenRouter API](https://openrouter.ai/docs).
It builds on top of the lightweight [`api-base`](https://github.com/hwalde/api-base) library which
handles HTTP communication, authentication and exponential backoff. The goal is to provide a type safe
and convenient way to access hundreds of AI models through OpenRouter from Java, being as close to the raw API as possible.

> **A word from the author**
>
> I created this library because I was looking for a Java library that interacts with the OpenRouter API while staying as close to the raw API as possible. OpenRouter provides a unified API that gives you access to hundreds of AI models (OpenAI, Anthropic, Google, Meta, Mistral, and many more) through a single endpoint. I maintain similar libraries for Gemini, DeepSeek and OpenAI, each in its own repository so usage remains explicit.

Since version 2.0 every documented endpoint is covered: the library is generated from the OpenRouter specification, with
handwritten builders on top where a conversation, a tool loop or streaming needs more than the raw API offers.


## Features

* **The whole API**: every operation of the OpenRouter specification as a fluent builder, from `client.models()` and `client.embeddings()` to `client.images().generate()`, `client.batches().submit()`, `client.keys().create()` and `client.guardrails().list()`. The code is generated and checked against the specification, so no field is missing
* **Never stuck on an old version**: `set("field", value)` sends and `field("name")` (on an answer: `body().field("name")`) reads anything newer than the library

### Chat Completions, Messages and Responses

* Chat Completions including tool calling (including forcing a specific tool), structured outputs, vision inputs and reasoning configuration (effort / max_tokens / exclude / enabled / summary)
* **Multimodal inputs**: images (URL or base64, with optional `detail` resolution tier), documents (`addFileByUrl` / `addFileById`, PDF understanding), audio (`addAudioByBase64`, `input_audio`) and video (`addVideoByUrl`, optional `processing` mode via `OpenRouterVideoProcessing`) - plus a verbatim `addContentPart` escape hatch; multi-part tool results (`OpenRouterToolResult.ofParts`) hand screenshots or documents back to the model
* Message extras: author names (`addNamedMessage`), the `developer` role (`addDeveloperMessage`) and mid-conversation reasoning-effort changes that keep the prompt cache valid (`addConfigurationUpdate`)
* **Streaming support** for real-time token generation using Server-Sent Events (SSE) - the synthetic response of the streaming loop carries reasoning, reasoning details, refusal, logprobs and the chunk-level `service_tier` / `openrouter_metadata` / `system_fingerprint` / `alignment` / `safeguard_results` fields, so both execution paths behave identically
* Server-side plugins - typed implementations for all fourteen plugin ids (`web` search, `auto-router`, `auto-beta-router`, `moderation`, `web-fetch`, `file-parser`, `response-healing`, `context-compression`, `pareto-router`, `fusion`, `switchyard-router`, `jev-router`, `alignment` (Beta; `alignment()` / `alignmentCalls()` response accessors) and `armor` (Beta; `safeguardResults()` / `OpenRouterSafeguardResult` response accessors)) plus a generic escape hatch; built-in server tools typed as well (`openrouter:web_search` with `userLocation(...)` for location-aware results and `xSearch(...)` for X/Twitter search alongside native web search - native-search providers only, billed separately, `openrouter:web_fetch`, `openrouter:datetime`, `openrouter:advisor`, `openrouter:bash`, `openrouter:shell`, `openrouter:apply_patch`, `openrouter:files`, `openrouter:fusion`, `openrouter:image_generation`, `openrouter:experimental__search_models`, `openrouter:subagent`, `openrouter:tool_search`), the OpenAI Responses-syntax web search shorthand (`web_search_preview` via `OpenRouterWebSearchShorthandTool` / `OpenRouterServerTool.webSearchShorthand()` - emitted verbatim, the API converts it to `openrouter:web_search`; prefer the typed `openrouter:web_search` form for new code) and multimodal output (`modalities` / `image_config`, with `images`/`audio` response accessors; note that the audio output path currently has no runnable example because only OpenAI models serve it)
* Preset-based inference: `model("@preset/slug")` lets a stored OpenRouter preset supply everything including the model; `preset("slug")` emits the `preset` body field, where request fields shallow-merge server-side and win over the preset - setting a preset does not remove the request's model (the explicit one or the builder default), so in that form the preset's model does not apply, and an unknown slug is silently ignored
* Predicted outputs (`prediction`), prompt-caching controls (`cache_control`, `prompt_cache_key`, `prompt_cache_options`, per-content-part cache markers via `addMessage(role, text, marker)`, per-tool `cache_control`) and capacity tiers (`service_tier`, echoed back on the response)
* **Response caching** (OpenRouter-level, provider-independent): `responseCache(Boolean)` / `responseCacheClear(Boolean)` / `responseCacheTtl(Integer)` on the chat, Responses, Messages and Embeddings builders emit the `X-OpenRouter-Cache` header family - identical requests are answered from cache with zeroed usage and no billing. Traps: the cache key includes the JSON property order (not whitespace) and omitted fields differ from explicit defaults; cached responses are returned verbatim regardless of `temperature` (use `responseCacheClear(true)` or a short TTL for freshness); a preset with `cache_enabled: false` cannot be overridden. Plus a generic `header(name, value)` escape hatch for headers the library does not type (CR/LF rejected loudly; on chat it rides the tool-call loop). Example: `OpenRouterResponseCachingExample`
* Response formats: structured outputs (`json_schema` with a configurable envelope), `json_object`, `text`, custom grammars (`response_format: {"type":"grammar"}`) and Python-code output (`response_format: {"type":"python"}`)
* Deferred tool loading: `deferLoading(true)` on a tool definition keeps large tool catalogs out of the prompt until tool search reveals them - on Chat Completions via the provider-managed path (Anthropic models and Anthropic-compatible endpoints only, no `openrouter:tool_search` server tool needed; that server tool is only served by the Responses and Anthropic Messages APIs), or on **any** model on Chat Completions, Responses and Anthropic Messages via the `deferredTools(OpenRouterDeferredToolsControl)` deferred-tool protocol (wire key `deferred_tools`; the router serves the tool discovery itself, `usage.deferred_tools_details` totals the run across every upstream call; example `OpenRouterDeferredToolsExample`)
* OpenRouter-specific response details: reasoning output, provider, native finish reason, typed routing-metadata accessors (`metadataRequestedModel()`, `metadataRoutingStrategy()`, `metadataSelectedProvider()`, `metadataGenerationTimeMs()`, attempts/pipeline and more - opt-in via `metadataInResponse(true)`), cost, logprobs, system fingerprint and a loud error path for mid-request failures
* **Anthropic Messages API**: `client.messages()` issues `POST /messages` - the `system` prompt travels as a top-level field, `maxTokens` is required by Anthropic semantics (rejected loudly when missing), the effort setting travels in `output_config` (`effort`, `outputFormat`, `taskBudget`), and the response carries typed views over the content blocks (`textBlocks()`, `toolUseBlocks()`, `thinkingBlocks()`, ...). Streaming via `stream(handler)`: every Anthropic event (`message_start`, `content_block_delta`, `message_stop`, ...) arrives as its raw JSON string. The server-tool agent loop can be bounded with `stopServerToolsWhen(...)` (same `OpenRouterStopCondition` factories as chat: OR logic, overrides `max_tool_calls`, ends with one final turn with tools disabled), and long agentic conversations shed old tool results, thinking blocks or compact server-side via `contextManagement(...)` (the three Anthropic strategy types `clear_tool_uses_20250919`, `clear_thinking_20251015`, `compact_20260112` plus a verbatim escape hatch). Plus Anthropic server-side safeguards via `safeguards(...)` / `addSafeguard(...)` (`OpenRouterSafeguard.of(type[, classifierContext])`, typed `safeguardResults()` on the response) thinking presentation/binding via `thinkingDisplay(...)` / `thinkingBlockBinding(...)` (require an enabled thinking mode; the deprecated `mismatch_behavior` alias via `thinkingBlockBindingRaw(...)`), mid-conversation tool lifecycle via `addToolAdditionMessage(OpenRouterToolReference)` / `addToolRemovalMessage(...)` (system-role `tool_addition`/`tool_removal` blocks; `tool_addition` requires `deferLoading(true)` on the referenced tool; not supported on Claude Sonnet 5 or pre-Opus-4.8 models), and full provider preferences (`dataCollection`, `quantizations`, `sort`/`sortBy`, `maxPrice`, `preferredMaxLatency`/`preferredMinThroughput`, `enforceDistillableText`, `zdr`) alongside the routing subset. Example: `OpenRouterMessagesExample`
* **OpenAI Responses API**: `client.responses()` issues `POST /responses` - the successor surface for features that only exist there (full `openrouter:tool_search` support, `openrouter:apply_patch`, subagent function inheritance). Input as a plain string or item array (`addMessage(role, text)`, typed `OpenRouterInputItem` items via `addInput(...)` - `functionCall`/`functionCallOutput`/`outputMessage`/`reasoning`/`itemReference` for replaying a tool-call turn, since the API is stateless - plus a verbatim `addInputItem` escape hatch), typed sampling/reasoning/tool options reusing the chat plugin and server-tool types, full provider preferences (`dataCollection`, `quantizations`, `sort`/`sortBy`, `maxPrice`, `preferredMaxLatency`/`preferredMinThroughput`, `enforceDistillableText`, `zdr`) alongside the routing subset, `tool_choice` object forms via `toolChoiceFunction(name)` (flat `{"type":"function","name":...}`) / `toolChoiceAllowedTools(mode, refs)` / `toolChoiceType(type)` (precedence: named function > allowed_tools > tool-type > plain keyword), stored prompt templates via `prompt(id)` + `promptVariable(key, value)`, image generation via `imageConfig(OpenRouterImageConfig)`, `debug(echoUpstreamBody)`, the typed `text` output options (`textFormat` / `textVerbosity`), `stop(String)` / `stopSequences(List)` / `addStopSequence(...)` covering the whole `stop` union (single-string form, array form of at most 4 - the API enforces the bound - and `stop((String) null)` emitting an explicit JSON `null`, a state distinct from leaving the key unset) and `accessPrograms(OpenRouterAccessPrograms)` for the OpenAI access programs (BYOK-only beyond `standard`), typed citations on the message output's `output_text` parts (`OpenRouterTextAnnotation` via `outputTextParts()` / `annotations()` - `urlCitation`/`fileCitation`/`filePath`, with `start_index`/`end_index` as character offsets into the part's `text`), `topLogprobs(n)` and `promptCacheOptions(mode[, ttl])` for the explicit-cache setup, typed OpenAI-native tools declared on the Responses `tools` array (`OpenRouterCustomTool` for client-executed freeform tools with `text`/`grammar` format and the `async` flag - the result comes back as `function_call_output` with the original `call_id`; `OpenRouterMcpServerTool` for third-party MCP tool servers with both `allowed_tools` wire forms; `OpenRouterCodeInterpreterServerTool` with both `container` wire forms and a validated `memory_limit` (the two-argument `containerAuto` emits an explicit JSON `null` for "no explicit limit", the shorter forms omit the field); `OpenRouterComputerUseServerTool`; `OpenRouterFileSearchServerTool` with comparison and compound filters plus `ranking_options`, and `OpenRouterNamespaceTool` for grouping flat `OpenRouterNamespaceTool.FunctionTool` and `OpenRouterCustomTool` children under a shared namespace, plus the four OpenAI-native bare/flat tool forms `OpenRouterLocalShellTool` (`local_shell` - legacy Codex hosted shell), `OpenRouterNativeShellTool` (`shell` - hosted shell / sandbox), `OpenRouterNativeApplyPatchTool` (`apply_patch` - client-executed: apply the V4A diff and echo `apply_patch_call_output` via `OpenRouterInputItem.raw(...)`) and `OpenRouterNativeImageGenerationTool` (`image_generation` with its ten flat fields) - flat top-level fields, no `parameters` wrapper; the chat-completions `tools` union lists none of these ten - the four `OpenRouterServerTool` implementations (`mcp`, `code_interpreter`, `computer_use_preview`, `file_search`) can still be sent through `serverTools(...)` only as an escape-hatch use at the caller, while `OpenRouterCustomTool`, `OpenRouterNamespaceTool`, `OpenRouterLocalShellTool`, `OpenRouterNativeShellTool`, `OpenRouterNativeApplyPatchTool` and `OpenRouterNativeImageGenerationTool` deliberately do not implement `OpenRouterServerTool` and cannot reach the chat builder at all), and `stream(handler)` delivering every Responses event as raw JSON. The API is stateless - `previous_response_id` is rejected, send the full history in `input`. Example: `OpenRouterResponsesExample`
* **Typed error metadata**: every thrown error carries the parsed error body and the error response's headers - the registered status codes arrive as enriched exceptions (e.g. `OpenRouterRateLimitOrQuotaException`, still catchable as the api-base `HTTP_429_...` type) exposing `errorMetadata()` (the raw `error.metadata` object), `errorReason()`, `isRetryable()`, `errorType()`, `providerCode()`, `limitSource()` (the 402 in-flight-budget signal) and `retryAfter()` / `retryAfterSeconds()`; unregistered statuses are readable through `OpenRouterErrorMetadata.of(exception)`. All accessors swallow malformed data to `null`. Example: `OpenRouterErrorHandlingExample`
* **Response headers**: every response exposes the headers of its HTTP exchange - `header(name)` (case-insensitive escape hatch), `generationIdHeader()` (the `X-Generation-Id` for `client.generation(id)` / `client.generationFeedback()`) and `retryAfter()` / `retryAfterSeconds()`, all swallow-and-return-null. The synthesized response of the streaming tool-call loop carries the headers of its last turn. Example: `OpenRouterErrorHandlingExample`
* Access to 200+ AI models through a single unified API
* Provider selection for routing requests to specific providers
* Vision capabilities for image understanding and analysis (optional per-image resolution tier `detail`: auto/low/high/original)
* Every other body field as a typed setter, for example `.provider(p -> p.zdr(true))`
* [Examples](openrouter4j-examples/src/main/java/de/entwicklertraining/openrouter4j/examples) for each feature

## Installation

Add the dependency from Maven Central:

```xml
<dependency>
    <groupId>de.entwicklertraining</groupId>
    <artifactId>openrouter4j</artifactId>
    <version>2.0.0</version>
</dependency>
```

Coming from 1.x? See the [migration guide](MIGRATION.md).

## Basic Usage

Instantiate an `OpenRouterClient` and use the builders exposed by its fluent API. The
[function calling example](openrouter4j-examples/src/main/java/de/entwicklertraining/openrouter4j/examples/OpenRouterChatCompletionWithFunctionCallingExample.java)
shows how tools can be defined and executed:

```java
OpenRouterToolDefinition weatherFunction = OpenRouterToolDefinition.builder("get_local_weather")
        .description("Get weather information for a location.")
        .parameter("location", OpenRouterJsonSchema.stringSchema("Name of the city"), true)
        .callback(ctx -> {
            String loc = ctx.arguments().getString("location");
            return OpenRouterToolResult.of(new JSONObject().put("weather", "Sunny in " + loc + " with a high of 25°C."));
        })
        .build();

OpenRouterClient client = new OpenRouterClient(); // reads the API key from OPENROUTER_API_KEY

OpenRouterChatCompletionResponse resp = client.chat().completion()
        .model("deepseek/deepseek-v4-flash-0731")
        .systemInstruction("You are a helpful assistant.")
        .addMessage("user", "What's the weather in Berlin?")
        .addTool(weatherFunction)
        .execute();
System.out.println(resp.assistantMessage());
```

### Any Other Endpoint

```java
CreateRerankResponse ranking = client.rerank()
        .model("cohere/rerank-v3.5")
        .query("What is the capital of France?")
        .documents("Paris is the capital of France.", "Berlin is the capital of Germany.")
        .topN(1)
        .provider(p -> p.order("Cohere").allowFallbacks(false))
        .execute();

client.files().upload().file(Upload.of(Path.of("report.pdf"))).execute();
```

### Vision Example

The [vision example](openrouter4j-examples/src/main/java/de/entwicklertraining/openrouter4j/examples/OpenRouterChatCompletionWithVisionUrlExample.java)
demonstrates image analysis capabilities:

```java
OpenRouterClient client = new OpenRouterClient();
OpenRouterChatCompletionResponse response = client.chat().completion()
        .model("z-ai/glm-5.3-flash")
        .addMessage("user", "What's in this image?")
        .addImageByUrl("https://example.com/image.jpg")
        .execute();
System.out.println(response.assistantMessage());
```

See the `openrouter4j-examples` module for more demonstrations including base64 images, per-image resolution tiers (`detail`: auto/low/high/original via `OpenRouterChatCompletionWithVisionDetailExample`), documents, audio and video inputs (`OpenRouterChatCompletionWithFileAudioVideoExample`), multi-part tool results (`OpenRouterChatCompletionWithMultimodalToolResultExample`), message names / developer role / mid-conversation effort changes (`OpenRouterChatCompletionWithConfigurationUpdateExample`), structured outputs (with a configurable `json_schema` envelope: name, `strict` and description), reasoning configuration, named tool choice, sampling options, model fallbacks, app attribution, observability parameters (metadata/user/session), trace metadata for broadcast destinations (`OpenRouterChatCompletionWithTraceExample`), extended provider preferences (data collection, ignore/only providers, price caps, quantizations, sort with partition, performance thresholds, Zero Data Retention via `zdr(true)`), streaming-only debug echo of the transformed upstream request body (`OpenRouterChatCompletionWithDebugEchoExample`), server-side plugins (web search), built-in server tools (with `strict` schema adherence on function tools) and stop conditions (`stop_server_tools_when`), multimodal output (`modalities` / `image_config` with the `images` response accessor), token log probabilities (`OpenRouterChatCompletionWithLogprobsExample`), predicted outputs (`prediction`), prompt-caching controls (`cache_control`, `prompt_cache_key`, `prompt_cache_options`), explicit per-block cache breakpoints (`OpenRouterChatCompletionWithExplicitCacheBreakpointsExample`), OpenRouter-level response caching and the `header()` escape hatch (`OpenRouterResponseCachingExample`), deferred tool loading (provider-managed path on Anthropic models, `OpenRouterChatCompletionWithToolSearchExample`; the `deferredTools(...)` deferred-tool protocol for any model with the `usage.deferred_tools_details` run totals, `OpenRouterDeferredToolsExample`), grammar/python response formats (`OpenRouterChatCompletionWithResponseFormatGrammarExample`), capacity tiers (`service_tier`), and OpenRouter-specific response details (reasoning, provider, cost, full usage token details, server-tool cost and server-tool use details, message model/name, loud error handling), typed router-metadata accessors (`OpenRouterChatCompletionWithRouterMetadataExample`), typed plugins beyond web search (auto-router, web-fetch, file-parser, moderation, ... via `OpenRouterChatCompletionWithTypedPluginsExample`), typed server tools (advisor/subagent/search-models/image-generation via `OpenRouterChatCompletionWithAdvisorSubagentExample`), preset-based inference (`OpenRouterChatCompletionWithPresetExample`), the credit balance (`OpenRouterCreditsExample`), the model catalog (`OpenRouterModelsCatalogExample`), generation metadata (`OpenRouterGenerationMetadataExample`), usage analytics (`OpenRouterActivityAnalyticsExample`), embeddings (`OpenRouterEmbeddingsExample`), rerank (`OpenRouterRerankExample`), the Batch API (`OpenRouterBatchExample`), the Decisions API (alpha, `OpenRouterDecisionsExample`), the Extractions API (alpha, `OpenRouterExtractionsExample`), the System One API (`OpenRouterSystemOneExample`), the OAuth authorization-code flow (`OpenRouterOAuthExample`), the workload identity exchange (`OpenRouterWorkloadIdentityExample`), the Anthropic Messages API with streaming (`OpenRouterMessagesExample`), image generation on the dedicated Image API (`OpenRouterImageGenerationExample`), async video generation with polling (`OpenRouterVideoGenerationExample`) and speech-to-text / text-to-speech (`OpenRouterAudioExample`).

### Provider Selection

OpenRouter allows you to route requests to specific providers. This is useful when you want to use a specific provider's infrastructure:

```java
client.chat().completion()
        .model("deepseek/deepseek-v4-flash-0731")
        .provider("deepseek")  // Use DeepSeek's official endpoint
        .addMessage("user", "Hello!")
        .execute();

// Or route to another provider serving the same model
client.chat().completion()
        .model("z-ai/glm-5.3-flash")
        .provider("z-ai")
        .addMessage("user", "Hello!")
        .execute();
```

Two additional routing options control how strictly OpenRouter follows your request:

```java
// require_parameters: only route to endpoints that support ALL request parameters.
// Without this, endpoints lacking structured_outputs support silently IGNORE a
// responseSchema and answer with free-form text. If no endpoint qualifies,
// OpenRouter responds with HTTP 404 ("No endpoints found that can handle the
// requested parameters").
client.chat().completion()
        .model("deepseek/deepseek-v4-flash-0731")
        .requireParameters(true)
        .responseSchema(mySchema)
        .addMessage("user", "Hello!")
        .execute();

// allow_fallbacks=false: pin the request strictly to the providers in the order
// list - no silent fallback to other providers if they are unavailable.
client.chat().completion()
        .model("deepseek/deepseek-v4-flash-0731")
        .provider("alibaba")
        .allowFallbacks(false)
        .addMessage("user", "Hello!")
        .execute();
```

See `OpenRouterChatCompletionWithRequireParametersExample` and
`OpenRouterChatCompletionWithAllowFallbacksExample` in the examples module.

Further routing controls are available on the same builder and all emitted inside the
same `provider` object: `dataCollection` (`"allow"`/`"deny"`), `ignoreProviders`/`onlyProviders`,
`maxPrice` (per-million-token price caps), `quantizations`, `sort` (`"price"`, `"throughput"`,
`"latency"`) and `enforceDistillableText`. The performance thresholds
`preferredMaxLatency`/`preferredMinThroughput` (plain number or percentile cutoffs p50/p75/p90/p99)
deprioritize endpoints beyond the threshold instead of excluding them, and
`sortBy(criterion, partition)` is the sort-object form whose `partition: "none"` sorts all
endpoints together regardless of model - the documented way to let a `models(...)` fallback
list pick whichever model is fastest right now. See
`OpenRouterChatCompletionWithProviderPreferencesExample`.

### Streaming Example

The [streaming example](openrouter4j-examples/src/main/java/de/entwicklertraining/openrouter4j/examples/OpenRouterChatCompletionStreamingExample.java)
demonstrates real-time token streaming:

```java
OpenRouterClient client = new OpenRouterClient();

StreamingResponseHandler<String> handler = new StreamingResponseHandler<>() {
    @Override
    public void onStreamStart() {
        System.out.println("=== Streaming started ===");
    }

    @Override
    public void onData(String chunk) {
        System.out.print(chunk);  // Print each token as it arrives
    }

    @Override
    public void onComplete() {
        System.out.println("\n=== Streaming completed ===");
    }

    @Override
    public void onError(Throwable throwable) {
        System.err.println("Error: " + throwable.getMessage());
    }
};

client.chat().completion()
        .model("deepseek/deepseek-v4-flash-0731")
        .addMessage("user", "Explain streaming APIs in 3-4 sentences.")
        .stream(handler)  // Enable streaming with handler
        .executeAsync()
        .get();
```

### Streaming with Function Calling

The [streaming + function calling example](openrouter4j-examples/src/main/java/de/entwicklertraining/openrouter4j/examples/OpenRouterChatCompletionStreamingWithFunctionCallingExample.java)
demonstrates both features combined. The library automatically handles the tool-call loop while streaming the final answer:

```java
StreamingToolCallHandler handler = new StreamingToolCallHandler() {
    @Override
    public void onData(String chunk) {
        System.out.print(chunk);  // Streamed token by token
    }

    @Override
    public void onToolCallDetected(String name, String id, JSONObject args) {
        System.out.println("Tool called: " + name);
    }

    @Override
    public void onFinalComplete() {
        System.out.println("\nDone!");
    }

    @Override public void onComplete() {}
    @Override public void onError(Throwable t) { t.printStackTrace(); }
};

client.chat().completion()
        .model("deepseek/deepseek-v4-flash-0731")
        .addTool(weatherTool)
        .stream(handler)
        .addMessage("user", "What's the weather in Berlin?")
        .execute();
```

### Configuring the Client

`OpenRouterClient` accepts an `ApiClientSettings` object for fine-grained control over retries and timeouts.
The API key is automatically read from the `OPENROUTER_API_KEY` environment variable, or can be configured
via `ApiHttpConfiguration`:

App attribution (app URL, display name, marketplace categories) can be configured once on the client via
`client.appAttribution(...)` - the headers (`HTTP-Referer`, `X-OpenRouter-Title`, `X-OpenRouter-Categories`)
are then sent with every request. Per-request builder methods (`httpReferer`, `appTitle`, `appCategories`)
win for that single request; see `OpenRouterChatCompletionWithAppAttributionExample`.

```java
// Option 1: Use environment variable (recommended)
OpenRouterClient client = new OpenRouterClient();

// Option 2: Explicit API key via HTTP configuration
ApiHttpConfiguration httpConfig = ApiHttpConfiguration.builder()
        .header("Authorization", "Bearer your-openrouter-api-key")
        .build();
OpenRouterClient client = new OpenRouterClient(ApiClientSettings.builder().build(), httpConfig);
```

## Project Structure

* **`OpenRouterClient`**: entry point for all calls
* **`api`** and **`api.model`**: requests, responses and value types, generated by [`generator`](generator/README.md). Do not edit them
* **`chat.completion`**, **`messages`**, **`responses`**: handwritten builders on a generated base class, including the tool-call loop
* **`openrouter4j-examples`**: runnable examples and a quick start

[api-base](https://github.com/hwalde/api-base) handles HTTP, retries, timeouts and capture hooks.

## Building

This project uses Maven. Compile the library and run examples with:

```bash
mvn package
```

## License

OpenRouter4J is distributed under the MIT License as defined in the project `pom.xml`.

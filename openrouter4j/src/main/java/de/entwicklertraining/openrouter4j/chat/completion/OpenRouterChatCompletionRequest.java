package de.entwicklertraining.openrouter4j.chat.completion;

import de.entwicklertraining.openrouter4j.OpenRouterRequest;
import de.entwicklertraining.openrouter4j.api.ChatCompletionFields;
import de.entwicklertraining.openrouter4j.api.OnceCompleteHandler;
import de.entwicklertraining.openrouter4j.api.model.ChatMessages;
import de.entwicklertraining.openrouter4j.api.model.Json;
import de.entwicklertraining.api.base.ApiRequestBuilderBase;
import de.entwicklertraining.api.base.streaming.SSEStreamProcessor;
import de.entwicklertraining.api.base.streaming.StreamingFormat;
import de.entwicklertraining.api.base.streaming.StreamingInfo;
import de.entwicklertraining.api.base.streaming.StreamingResponseHandler;
import de.entwicklertraining.openrouter4j.*;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

/**
 * A request to call the OpenRouter chat completions endpoint:
 * POST https://openrouter.ai/api/v1/chat/completions
 *
 * OpenRouter follows OpenAI-compatible API format but adds provider selection and other features.
 */
public final class OpenRouterChatCompletionRequest extends OpenRouterRequest<OpenRouterChatCompletionResponse> {

    private final OpenRouterClient client;
    private final String model;
    private final String presetSlug; // preset: @preset/<slug> - stored preset whose config merges with this request
    private final Double temperature;
    private final Integer topK;
    private final Double topP;
    private final Integer maxTokens; // OpenRouter uses max_tokens (not maxOutputTokens)
    private final Integer maxCompletionTokens; // max_completion_tokens - successor of the deprecated max_tokens
    private final List<String> stopSequences;
    private final List<JSONObject> messages;
    private final List<OpenRouterToolDefinition> tools;
    private final String toolChoice; // "auto", "required", "none"
    private final String toolChoiceFunction; // named form: forces this specific tool via {"type":"function","function":{"name":...}}
    private final String toolChoiceServerTool; // server-tool form: forces this server tool via {"type":"<server-tool-type>"}
    private final Boolean parallelToolCalls;
    private final OpenRouterJsonSchema responseSchema;
    private final String responseMimeType;
    private final String responseGrammar; // response_format {"type":"grammar","grammar":...} - custom (llama.cpp-style) grammar
    private final boolean responsePython; // response_format {"type":"python"} - request Python-code output
    private final String responseSchemaName; // response_format.json_schema.name (default "response_schema")
    private final Boolean responseSchemaStrict; // response_format.json_schema.strict (default true)
    private final String responseSchemaDescription; // response_format.json_schema.description (omitted when unset)
    private final List<OpenRouterServerTool> serverTools; // built-in OpenRouter server tools, mixed into the same tools array
    private final List<OpenRouterStopCondition> stopServerToolsWhen; // stop conditions for the server-tool agent loop
    private final List<String> providers; // OpenRouter-specific: provider selection
    private final Boolean requireParameters; // OpenRouter-specific: provider.require_parameters
    private final Boolean allowFallbacks; // OpenRouter-specific: provider.allow_fallbacks
    private final String reasoningEffort; // reasoning.effort ("max", "xhigh", "high", "medium", "low", "minimal", "none")
    private final Integer reasoningMaxTokens; // reasoning.max_tokens (Anthropic-style reasoning budget)
    private final Boolean reasoningExclude; // reasoning.exclude - keep reasoning out of the response
    private final Boolean reasoningEnabled; // reasoning.enabled - explicit switch for reasoning
    private final Double frequencyPenalty; // -2.0 to 2.0
    private final Double presencePenalty; // -2.0 to 2.0
    private final Double repetitionPenalty; // default 1.0
    private final Integer seed;
    private final Double minP;
    private final Double topA;
    private final Map<Integer, Double> logitBias; // token id -> bias (-100 to 100)
    private final Boolean logprobs;
    private final Integer topLogprobs; // 0-20
    private final List<String> models; // fallback candidates, tried in order when the primary model fails
    private final String httpReferer; // app-attribution header HTTP-Referer
    private final String appTitle; // app-attribution header X-OpenRouter-Title (legacy alias X-Title)
    private final List<String> appCategories; // app-attribution header X-OpenRouter-Categories (max 2)
    private final Map<String, String> metadata; // up to 16 string key/value pairs attached to the generation
    private final String user; // stable per-end-user identifier for abuse isolation
    private final String sessionId; // groups related requests; sticky-routing key for prompt-cache hits
    private final Boolean metadataInResponse; // opt-in: X-OpenRouter-Metadata header
    private final Map<String, String> customHeaders; // verbatim header() escape hatch
    private final String dataCollection; // provider.data_collection ("allow" / "deny")
    private final List<String> ignoreProviders; // provider.ignore
    private final List<String> onlyProviders; // provider.only
    private final String maxPricePrompt; // provider.max_price.prompt
    private final String maxPriceCompletion; // provider.max_price.completion
    private final String maxPriceImage; // provider.max_price.image
    private final String maxPriceAudio; // provider.max_price.audio
    private final List<String> quantizations; // provider.quantizations
    private final String sort; // provider.sort
    private final Boolean enforceDistillableText; // provider.enforce_distillable_text
    private final List<OpenRouterPlugin> plugins; // OpenRouter server-side plugins
    private final List<String> modalities; // output modalities ("text", "image", "audio")
    private final OpenRouterImageConfig imageConfig; // provider-specific image generation options
    private final String serviceTier; // service_tier ("auto", "default", "fast", "flex", "priority", "scale"; "fast" aliases "priority")
    private final String predictionContent; // prediction.content (string form) - static predicted output to reduce latency
    private final List<String> predictionParts; // prediction.content (text-parts form) - alternative to predictionContent
    private final String cacheControlType; // cache_control.type ("ephemeral" = automatic prompt caching)
    private final String cacheControlTtl; // cache_control.ttl ("5m" default, "1h")
    private final String promptCacheKey; // prompt_cache_key - sticky-routing key for prompt-cache hits
    private final String promptCacheOptionsMode; // prompt_cache_options.mode ("explicit" = only marked blocks are cached)
    private final String promptCacheOptionsTtl; // prompt_cache_options.ttl (e.g. "30m")
    private final String reasoningSummary; // reasoning.summary ("auto", "concise", "detailed")
    private final JSONObject specFields; // fields set through the generated typed setters
    private final Boolean debugEchoUpstreamBody; // debug.echo_upstream_body (streaming-only)
    private final OpenRouterTraceConfig trace; // trace - observability metadata for broadcast destinations
    private final String sortBy; // provider.sort object form: {"by": ..., "partition": ...}
    private final String sortPartition; // provider.sort.partition ("model" default, "none")
    private final Double preferredMaxLatency; // provider.preferred_max_latency (seconds, p50)
    private final OpenRouterPercentileCutoffs preferredMaxLatencyCutoffs; // provider.preferred_max_latency object form
    private final Double preferredMinThroughput; // provider.preferred_min_throughput (tokens/s, p50)
    private final OpenRouterPercentileCutoffs preferredMinThroughputCutoffs; // provider.preferred_min_throughput object form
    private final Boolean zdr; // provider.zdr (Zero Data Retention routing)
    private final OpenRouterDeferredToolsControl deferredTools; // deferred_tools - deferred-tool protocol control object
    private final boolean stream; // Enable streaming responses

    private static final Set<String> ALLOWED_EXTENSIONS =
            Set.of("jpg", "jpeg", "png", "webp", "heic", "heif");

    /** Audio formats accepted by the {@code input_audio} content part (API schema enum). */
    private static final Set<String> AUDIO_FORMATS =
            Set.of("wav", "mp3", "flac", "m4a", "ogg", "aiff", "aac", "pcm16", "pcm24");

    private static final int METADATA_MAX_ENTRIES = 16;
    private static final int METADATA_MAX_KEY_LENGTH = 64;
    private static final int METADATA_MAX_VALUE_LENGTH = 512;

    /** Header carrying the app URL for attribution. */
    public static final String HEADER_HTTP_REFERER = "HTTP-Referer";
    /** Header carrying the app display name for attribution (legacy alias: {@code X-Title}). */
    public static final String HEADER_APP_TITLE = "X-OpenRouter-Title";
    /** Header carrying the comma-separated marketplace categories (max 2). */
    public static final String HEADER_APP_CATEGORIES = "X-OpenRouter-Categories";
    /** Header carrying the session identifier (the body field {@code session_id} wins). */
    public static final String HEADER_SESSION_ID = "x-session-id";
    /** Opt-in header to receive routing metadata under {@code openrouter_metadata}. */
    public static final String HEADER_METADATA = "X-OpenRouter-Metadata";

    OpenRouterChatCompletionRequest(
            Builder builder,
            OpenRouterClient client,
            String model,
            String presetSlug,
            Double temperature,
            Integer topK,
            Double topP,
            Integer maxTokens,
            Integer maxCompletionTokens,
            List<String> stopSequences,
            List<JSONObject> messages,
            List<OpenRouterToolDefinition> tools,
            String toolChoice,
            String toolChoiceFunction,
            String toolChoiceServerTool,
            Boolean parallelToolCalls,
            OpenRouterJsonSchema responseSchema,
            String responseMimeType,
            String responseGrammar,
            boolean responsePython,
            String responseSchemaName,
            Boolean responseSchemaStrict,
            String responseSchemaDescription,
            List<OpenRouterServerTool> serverTools,
            List<OpenRouterStopCondition> stopServerToolsWhen,
            List<String> providers,
            Boolean requireParameters,
            Boolean allowFallbacks,
            String reasoningEffort,
            Integer reasoningMaxTokens,
            Boolean reasoningExclude,
            Boolean reasoningEnabled,
            Double frequencyPenalty,
            Double presencePenalty,
            Double repetitionPenalty,
            Integer seed,
            Double minP,
            Double topA,
            Map<Integer, Double> logitBias,
            Boolean logprobs,
            Integer topLogprobs,
            List<String> models,
            String httpReferer,
            String appTitle,
            List<String> appCategories,
            Map<String, String> metadata,
            String user,
            String sessionId,
            Boolean metadataInResponse,
            String dataCollection,
            List<String> ignoreProviders,
            List<String> onlyProviders,
            String maxPricePrompt,
            String maxPriceCompletion,
            String maxPriceImage,
            String maxPriceAudio,
            List<String> quantizations,
            String sort,
            Boolean enforceDistillableText,
            List<OpenRouterPlugin> plugins,
            List<String> modalities,
            OpenRouterImageConfig imageConfig,
            String serviceTier,
            String predictionContent,
            List<String> predictionParts,
            String cacheControlType,
            String cacheControlTtl,
            String promptCacheKey,
            String promptCacheOptionsMode,
            String promptCacheOptionsTtl,
            String reasoningSummary,
            Boolean debugEchoUpstreamBody,
            OpenRouterTraceConfig trace,
            String sortBy,
            String sortPartition,
            Double preferredMaxLatency,
            OpenRouterPercentileCutoffs preferredMaxLatencyCutoffs,
            Double preferredMinThroughput,
            OpenRouterPercentileCutoffs preferredMinThroughputCutoffs,
            Boolean zdr,
            boolean stream,
            OpenRouterDeferredToolsControl deferredTools
    ) {
        super(builder);
        this.specFields = new JSONObject(builder.typedFields().toString());
        this.client = client;
        this.model = model;
        this.presetSlug = presetSlug;
        this.temperature = temperature;
        this.topK = topK;
        this.topP = topP;
        this.maxTokens = maxTokens;
        this.maxCompletionTokens = maxCompletionTokens;
        this.stopSequences = stopSequences;
        this.messages = messages;
        this.tools = tools;
        this.toolChoice = toolChoice;
        this.toolChoiceFunction = toolChoiceFunction;
        this.toolChoiceServerTool = toolChoiceServerTool;
        this.parallelToolCalls = parallelToolCalls;
        this.responseSchema = responseSchema;
        this.responseMimeType = responseMimeType;
        this.responseGrammar = responseGrammar;
        this.responsePython = responsePython;
        this.responseSchemaName = responseSchemaName;
        this.responseSchemaStrict = responseSchemaStrict;
        this.responseSchemaDescription = responseSchemaDescription;
        this.serverTools = serverTools == null ? null : List.copyOf(serverTools);
        this.stopServerToolsWhen = stopServerToolsWhen == null ? null : List.copyOf(stopServerToolsWhen);
        this.providers = providers;
        this.requireParameters = requireParameters;
        this.allowFallbacks = allowFallbacks;
        this.reasoningEffort = reasoningEffort;
        this.reasoningMaxTokens = reasoningMaxTokens;
        this.reasoningExclude = reasoningExclude;
        this.reasoningEnabled = reasoningEnabled;
        this.frequencyPenalty = frequencyPenalty;
        this.presencePenalty = presencePenalty;
        this.repetitionPenalty = repetitionPenalty;
        this.seed = seed;
        this.minP = minP;
        this.topA = topA;
        this.logitBias = logitBias == null ? null : Map.copyOf(logitBias);
        this.logprobs = logprobs;
        this.topLogprobs = topLogprobs;
        this.models = models == null ? null : List.copyOf(models);
        this.httpReferer = httpReferer;
        this.appTitle = appTitle;
        this.appCategories = appCategories == null ? null : List.copyOf(appCategories);
        this.metadata = metadata == null ? null : Map.copyOf(metadata);
        this.user = user;
        this.sessionId = sessionId;
        this.metadataInResponse = metadataInResponse;
        this.customHeaders = builder.customHeaders.isEmpty()
                ? Map.of() : Map.copyOf(builder.customHeaders);
        this.dataCollection = dataCollection;
        this.ignoreProviders = ignoreProviders == null ? null : List.copyOf(ignoreProviders);
        this.onlyProviders = onlyProviders == null ? null : List.copyOf(onlyProviders);
        this.maxPricePrompt = maxPricePrompt;
        this.maxPriceCompletion = maxPriceCompletion;
        this.maxPriceImage = maxPriceImage;
        this.maxPriceAudio = maxPriceAudio;
        this.quantizations = quantizations == null ? null : List.copyOf(quantizations);
        this.sort = sort;
        this.enforceDistillableText = enforceDistillableText;
        this.plugins = plugins == null ? null : List.copyOf(plugins);
        this.modalities = modalities == null ? null : List.copyOf(modalities);
        this.imageConfig = imageConfig;
        this.serviceTier = serviceTier;
        this.predictionContent = predictionContent;
        this.predictionParts = predictionParts == null ? null : List.copyOf(predictionParts);
        this.cacheControlType = cacheControlType;
        this.cacheControlTtl = cacheControlTtl;
        this.promptCacheKey = promptCacheKey;
        this.promptCacheOptionsMode = promptCacheOptionsMode;
        this.promptCacheOptionsTtl = promptCacheOptionsTtl;
        this.reasoningSummary = reasoningSummary;
        this.debugEchoUpstreamBody = debugEchoUpstreamBody;
        this.trace = trace;
        this.sortBy = sortBy;
        this.sortPartition = sortPartition;
        this.preferredMaxLatency = preferredMaxLatency;
        this.preferredMaxLatencyCutoffs = preferredMaxLatencyCutoffs;
        this.preferredMinThroughput = preferredMinThroughput;
        this.preferredMinThroughputCutoffs = preferredMinThroughputCutoffs;
        this.zdr = zdr;
        this.stream = stream;
        this.deferredTools = deferredTools;
    }

    public String model() {
        return model;
    }

    /**
     * The preset slug this request runs against, or {@code null} when no preset
     * is referenced. Set via {@link Builder#preset(String)}; emitted as the
     * {@code preset} body field.
     */
    public String presetSlug() {
        return presetSlug;
    }

    public Double temperature() {
        return temperature;
    }

    public Integer topK() {
        return topK;
    }

    public Double topP() {
        return topP;
    }

    public Integer maxTokens() {
        return maxTokens;
    }

    /**
     * The completion token limit sent as {@code max_completion_tokens}, or {@code null} when unset.
     */
    public Integer maxCompletionTokens() {
        return maxCompletionTokens;
    }

    public List<String> stopSequences() {
        return stopSequences;
    }

    public List<JSONObject> messages() {
        return messages;
    }

    public List<OpenRouterToolDefinition> tools() {
        return tools;
    }

    public String toolChoice() {
        return toolChoice;
    }

    /**
     * The name of the forced tool for the named {@code tool_choice} form, or {@code null} when unset.
     */
    public String toolChoiceFunction() {
        return toolChoiceFunction;
    }

    /**
     * The server-tool type forced via the server-tool {@code tool_choice} form
     * ({@code {"type":"<server-tool-type>"}}), or {@code null} when unset.
     */
    public String toolChoiceServerTool() {
        return toolChoiceServerTool;
    }

    /**
     * The built-in OpenRouter server tools mixed into the {@code tools} request array
     * alongside the function tools, empty when unset (never {@code null}).
     */
    public List<OpenRouterServerTool> serverTools() {
        return serverTools == null ? List.of() : serverTools;
    }

    /**
     * The stop conditions for the server-tool agent loop ({@code stop_server_tools_when}),
     * empty when unset (never {@code null}).
     */
    public List<OpenRouterStopCondition> stopServerToolsWhen() {
        return stopServerToolsWhen == null ? List.of() : stopServerToolsWhen;
    }

    public Boolean parallelToolCalls() {
        return parallelToolCalls;
    }

    public OpenRouterJsonSchema responseSchema() {
        return responseSchema;
    }

    public String responseMimeType() {
        return responseMimeType;
    }

    /**
     * The custom grammar sent as {@code response_format: {"type":"grammar","grammar":...}},
     * or {@code null} when unset.
     */
    public String responseGrammar() {
        return responseGrammar;
    }

    /**
     * Whether {@code response_format: {"type":"python"}} was requested.
     */
    public boolean responsePython() {
        return responsePython;
    }

    /**
     * The {@code response_format.json_schema.name} sent with the structured output,
     * or {@code null} when the default {@code "response_schema"} is used.
     */
    public String responseSchemaName() {
        return responseSchemaName;
    }

    /**
     * The {@code response_format.json_schema.strict} flag sent with the structured
     * output, or {@code null} when the default {@code true} is used.
     */
    public Boolean responseSchemaStrict() {
        return responseSchemaStrict;
    }

    /**
     * The {@code response_format.json_schema.description} sent with the structured
     * output, or {@code null} when unset (the key is omitted from the request).
     */
    public String responseSchemaDescription() {
        return responseSchemaDescription;
    }

    /**
     * The {@code provider.zdr} flag (Zero Data Retention routing), or {@code null} when unset.
     */
    public Boolean zdr() {
        return zdr;
    }

    public List<String> providers() {
        return providers;
    }

    public Boolean requireParameters() {
        return requireParameters;
    }

    public Boolean allowFallbacks() {
        return allowFallbacks;
    }

    /**
     * The reasoning effort hint for reasoning models, or {@code null} when unset.
     * One of "max", "xhigh", "high", "medium", "low", "minimal", "none".
     */
    public String reasoningEffort() {
        return reasoningEffort;
    }

    /**
     * The reasoning token budget (Anthropic-style {@code reasoning.max_tokens}), or {@code null} when unset.
     */
    public Integer reasoningMaxTokens() {
        return reasoningMaxTokens;
    }

    /**
     * Whether reasoning should be excluded from the response, or {@code null} when unset.
     */
    public Boolean reasoningExclude() {
        return reasoningExclude;
    }

    /**
     * The explicit reasoning switch ({@code reasoning.enabled}), or {@code null} when unset.
     */
    public Boolean reasoningEnabled() {
        return reasoningEnabled;
    }

    /**
     * The frequency penalty ({@code frequency_penalty}, -2.0 to 2.0), or {@code null} when unset.
     */
    public Double frequencyPenalty() {
        return frequencyPenalty;
    }

    /**
     * The presence penalty ({@code presence_penalty}, -2.0 to 2.0), or {@code null} when unset.
     */
    public Double presencePenalty() {
        return presencePenalty;
    }

    /**
     * The repetition penalty ({@code repetition_penalty}, default 1.0), or {@code null} when unset.
     */
    public Double repetitionPenalty() {
        return repetitionPenalty;
    }

    /**
     * The deterministic sampling seed ({@code seed}), or {@code null} when unset.
     */
    public Integer seed() {
        return seed;
    }

    /**
     * The {@code min_p} sampling threshold, or {@code null} when unset.
     */
    public Double minP() {
        return minP;
    }

    /**
     * The {@code top_a} sampling threshold, or {@code null} when unset.
     */
    public Double topA() {
        return topA;
    }

    /**
     * The logit bias map ({@code logit_bias}: token id to bias, -100 to 100), or {@code null} when unset.
     */
    public Map<Integer, Double> logitBias() {
        return logitBias;
    }

    /**
     * Whether token log probabilities are returned ({@code logprobs}), or {@code null} when unset.
     */
    public Boolean logprobs() {
        return logprobs;
    }

    /**
     * The number of top token log probabilities to return ({@code top_logprobs}, 0-20),
     * or {@code null} when unset.
     */
    public Integer topLogprobs() {
        return topLogprobs;
    }

    /**
     * The fallback model candidates ({@code models}, tried in order when the primary
     * model is unavailable), empty when unset (never {@code null}).
     */
    public List<String> models() {
        return models == null ? List.of() : models;
    }

    /**
     * The app URL sent as the {@code HTTP-Referer} attribution header, or {@code null} when unset.
     */
    public String httpReferer() {
        return httpReferer;
    }

    /**
     * The display name sent as the {@code X-OpenRouter-Title} attribution header
     * (the API still accepts the legacy {@code X-Title} alias), or {@code null} when unset.
     */
    public String appTitle() {
        return appTitle;
    }

    /**
     * The marketplace categories sent as the {@code X-OpenRouter-Categories}
     * attribution header (at most 2), empty when unset (never {@code null}).
     */
    public List<String> appCategories() {
        return appCategories == null ? List.of() : appCategories;
    }

    /**
     * The metadata key/value pairs ({@code metadata}, up to 16 entries) attached to the
     * generation, empty when unset (never {@code null}).
     */
    public Map<String, String> metadata() {
        return metadata == null ? Map.of() : metadata;
    }

    /**
     * The stable per-end-user identifier ({@code user}) for abuse isolation, or {@code null} when unset.
     */
    public String user() {
        return user;
    }

    /**
     * The session identifier ({@code session_id}) that groups related requests and serves
     * as sticky-routing key to maximise prompt-cache hits, or {@code null} when unset.
     */
    public String sessionId() {
        return sessionId;
    }

    /**
     * Whether the response should include routing metadata under {@code openrouter_metadata}
     * (sent as the {@code X-OpenRouter-Metadata: enabled} header), or {@code null} when unset.
     */
    public Boolean metadataInResponse() {
        return metadataInResponse;
    }

    /**
     * The {@code provider.data_collection} setting ({@code "allow"} or {@code "deny"}),
     * or {@code null} when unset.
     */
    public String dataCollection() {
        return dataCollection;
    }

    /**
     * The provider slugs to skip ({@code provider.ignore}), empty when unset (never {@code null}).
     */
    public List<String> ignoreProviders() {
        return ignoreProviders == null ? List.of() : ignoreProviders;
    }

    /**
     * The only provider slugs allowed ({@code provider.only}), empty when unset (never {@code null}).
     */
    public List<String> onlyProviders() {
        return onlyProviders == null ? List.of() : onlyProviders;
    }

    /**
     * The prompt price cap ({@code provider.max_price.prompt}), or {@code null} when unset.
     */
    public String maxPricePrompt() {
        return maxPricePrompt;
    }

    /**
     * The completion price cap ({@code provider.max_price.completion}), or {@code null} when unset.
     */
    public String maxPriceCompletion() {
        return maxPriceCompletion;
    }

    /**
     * The image price cap ({@code provider.max_price.image}), or {@code null} when unset.
     */
    public String maxPriceImage() {
        return maxPriceImage;
    }

    /**
     * The audio price cap ({@code provider.max_price.audio}), or {@code null} when unset.
     */
    public String maxPriceAudio() {
        return maxPriceAudio;
    }

    /**
     * The accepted quantizations ({@code provider.quantizations}, e.g. {@code int4}, {@code fp8}),
     * empty when unset (never {@code null}).
     */
    public List<String> quantizations() {
        return quantizations == null ? List.of() : quantizations;
    }

    /**
     * The provider sort criterion ({@code provider.sort}: {@code "price"}, {@code "throughput"}
     * or {@code "latency"}), or {@code null} when unset.
     */
    public String sort() {
        return sort;
    }

    /**
     * The {@code provider.enforce_distillable_text} flag, or {@code null} when unset.
     */
    public Boolean enforceDistillableText() {
        return enforceDistillableText;
    }

    /**
     * The server-side plugins attached to this request ({@code plugins}),
     * empty when unset (never {@code null}).
     */
    public List<OpenRouterPlugin> plugins() {
        return plugins == null ? List.of() : plugins;
    }

    /**
     * The requested output modalities ({@code modalities}: {@code "text"},
     * {@code "image"}, {@code "audio"}), empty when unset (never {@code null}).
     */
    public List<String> modalities() {
        return modalities == null ? List.of() : modalities;
    }

    /**
     * The provider-specific image generation configuration ({@code image_config}),
     * or {@code null} when unset.
     */
    public OpenRouterImageConfig imageConfig() {
        return imageConfig;
    }

    /**
     * The deferred-tool protocol control object ({@code deferred_tools}), or
     * {@code null} when unset (the model sees the full tool list).
     *
     * @see OpenRouterDeferredToolsControl
     */
    public OpenRouterDeferredToolsControl deferredTools() {
        return deferredTools;
    }

    /**
     * The requested capacity tier ({@code service_tier}: {@code "auto"}, {@code "default"},
     * {@code "fast"}, {@code "flex"}, {@code "priority"} or {@code "scale"} - {@code "fast"}
     * is an alias for {@code "priority"}), or {@code null} when unset.
     */
    public String serviceTier() {
        return serviceTier;
    }

    /**
     * The static predicted output ({@code prediction.content}) in its string form,
     * or {@code null} when unset or when the parts form is used instead.
     */
    public String predictionContent() {
        return predictionContent;
    }

    /**
     * The static predicted output ({@code prediction.content}) in its text-parts form,
     * empty when unset (never {@code null}).
     */
    public List<String> predictionParts() {
        return predictionParts == null ? List.of() : predictionParts;
    }

    /**
     * The {@code cache_control.type} value ({@code "ephemeral"} enables automatic
     * prompt caching), or {@code null} when unset.
     */
    public String cacheControlType() {
        return cacheControlType;
    }

    /**
     * The {@code cache_control.ttl} value ({@code "5m"} default, {@code "1h"}),
     * or {@code null} when unset.
     */
    public String cacheControlTtl() {
        return cacheControlTtl;
    }

    /**
     * The {@code prompt_cache_key} sticky-routing key, or {@code null} when unset.
     */
    public String promptCacheKey() {
        return promptCacheKey;
    }

    /**
     * The {@code prompt_cache_options.mode} value ({@code "explicit"} disables
     * OpenAI-managed breakpoints), or {@code null} when unset.
     */
    public String promptCacheOptionsMode() {
        return promptCacheOptionsMode;
    }

    /**
     * The {@code prompt_cache_options.ttl} value (e.g. {@code "30m"}),
     * or {@code null} when unset.
     */
    public String promptCacheOptionsTtl() {
        return promptCacheOptionsTtl;
    }

    /**
     * The reasoning summary verbosity ({@code reasoning.summary}: {@code "auto"},
     * {@code "concise"} or {@code "detailed"}), or {@code null} when unset.
     */
    public String reasoningSummary() {
        return reasoningSummary;
    }

    /**
     * Whether the streaming-only {@code debug.echo_upstream_body} option is set,
     * or {@code null} when unset (the key is not sent).
     */
    public Boolean debugEchoUpstreamBody() {
        return debugEchoUpstreamBody;
    }

    /**
     * The {@code trace} observability configuration, or {@code null} when unset
     * (the key is not sent).
     */
    public OpenRouterTraceConfig trace() {
        return trace;
    }

    /**
     * The {@code by} criterion of the {@code provider.sort} object form, or
     * {@code null} when the object form is unset (the plain string form from
     * {@code sort(String)} or nothing applies then).
     */
    public String sortBy() {
        return sortBy;
    }

    /**
     * The {@code partition} grouping of the {@code provider.sort} object form
     * ({@code "model"} or {@code "none"}), or {@code null} when unset.
     */
    public String sortPartition() {
        return sortPartition;
    }

    /**
     * The plain-number form of {@code provider.preferred_max_latency} (seconds,
     * applies to p50), or {@code null} when unset or set in the percentile
     * cutoffs form.
     */
    public Double preferredMaxLatency() {
        return preferredMaxLatency;
    }

    /**
     * The percentile cutoffs form of {@code provider.preferred_max_latency}, or
     * {@code null} when unset or set in the plain-number form.
     */
    public OpenRouterPercentileCutoffs preferredMaxLatencyCutoffs() {
        return preferredMaxLatencyCutoffs;
    }

    /**
     * The plain-number form of {@code provider.preferred_min_throughput}
     * (tokens/s, applies to p50), or {@code null} when unset or set in the
     * percentile cutoffs form.
     */
    public Double preferredMinThroughput() {
        return preferredMinThroughput;
    }

    /**
     * The percentile cutoffs form of {@code provider.preferred_min_throughput},
     * or {@code null} when unset or set in the plain-number form.
     */
    public OpenRouterPercentileCutoffs preferredMinThroughputCutoffs() {
        return preferredMinThroughputCutoffs;
    }

    /**
     * @deprecated Legacy alias for {@link #reasoningMaxTokens()}. The old
     * {@code "reasoning": {"type": "enabled", "budget": N}} wire format no longer
     * exists in the OpenRouter API; the budget is now sent as {@code reasoning.max_tokens}.
     */
    @Deprecated
    public Integer thinkingBudget() {
        return reasoningMaxTokens;
    }

    /**
     * Whether streaming is enabled for this request.
     */
    public boolean stream() {
        return stream;
    }

    /**
     * Creates the follow-up request for the next turn of the tool-call loop by copying
     * every option of this request and replacing only the messages (and the streaming
     * flag / accumulator where needed).
     * <p>
     * This is the single place where options are carried into the next turn - it reads
     * the private fields of this class directly. Nothing checks this mechanically (javac
     * does not flag a field that is left out of the copy), so a newly added option must
     * be added here by hand and covered by a tool-loop propagation test.
     *
     * @param updatedMessages the accumulated conversation messages for the next turn
     * @param stream whether the follow-up request should stream
     * @param accumulator the streaming tool-call accumulator for the streaming path,
     *        or {@code null} for the non-streaming path
     * @return the follow-up request
     */
    OpenRouterChatCompletionRequest copyForNextTurn(
            List<JSONObject> updatedMessages,
            boolean stream,
            StreamingToolCallAccumulator accumulator
    ) {
        Builder b = new Builder(client);
        b.model = model;
        b.presetSlug = presetSlug;
        b.temperature = temperature;
        b.topK = topK;
        b.topP = topP;
        b.maxTokens = maxTokens;
        b.maxCompletionTokens = maxCompletionTokens;
        b.stopSequences.addAll(stopSequences);
        b.messages.addAll(updatedMessages);
        b.tools.addAll(tools);
        b.toolChoice = toolChoice;
        b.toolChoiceFunction = toolChoiceFunction;
        b.toolChoiceServerTool = toolChoiceServerTool;
        b.parallelToolCalls = parallelToolCalls;
        b.responseSchema = responseSchema;
        b.responseMimeType = responseMimeType;
        b.responseGrammar = responseGrammar;
        b.responsePython = responsePython;
        b.responseSchemaName = responseSchemaName;
        b.responseSchemaStrict = responseSchemaStrict;
        b.responseSchemaDescription = responseSchemaDescription;
        if (serverTools != null) {
            b.serverTools.addAll(serverTools);
        }
        if (stopServerToolsWhen != null) {
            b.stopServerToolsWhen.addAll(stopServerToolsWhen);
        }
        b.providers.addAll(providers);
        b.requireParameters = requireParameters;
        b.allowFallbacks = allowFallbacks;
        b.reasoningEffort = reasoningEffort;
        b.reasoningMaxTokens = reasoningMaxTokens;
        b.reasoningExclude = reasoningExclude;
        b.reasoningEnabled = reasoningEnabled;
        b.frequencyPenalty = frequencyPenalty;
        b.presencePenalty = presencePenalty;
        b.repetitionPenalty = repetitionPenalty;
        b.seed = seed;
        b.minP = minP;
        b.topA = topA;
        if (logitBias != null) {
            b.logitBias.putAll(logitBias);
        }
        b.logprobs = logprobs;
        b.topLogprobs = topLogprobs;
        if (models != null) {
            b.models.addAll(models);
        }
        b.httpReferer = httpReferer;
        b.appTitle = appTitle;
        if (appCategories != null) {
            b.appCategories.addAll(appCategories);
        }
        if (metadata != null) {
            b.metadata.putAll(metadata);
        }
        b.user = user;
        b.sessionId = sessionId;
        b.metadataInResponse = metadataInResponse;
        b.customHeaders.putAll(customHeaders);
        b.dataCollection = dataCollection;
        if (ignoreProviders != null) {
            b.ignoreProviders.addAll(ignoreProviders);
        }
        if (onlyProviders != null) {
            b.onlyProviders.addAll(onlyProviders);
        }
        b.maxPricePrompt = maxPricePrompt;
        b.maxPriceCompletion = maxPriceCompletion;
        b.maxPriceImage = maxPriceImage;
        b.maxPriceAudio = maxPriceAudio;
        if (quantizations != null) {
            b.quantizations.addAll(quantizations);
        }
        b.sort = sort;
        b.enforceDistillableText = enforceDistillableText;
        if (plugins != null) {
            b.plugins.addAll(plugins);
        }
        if (modalities != null) {
            b.modalities.addAll(modalities);
        }
        b.imageConfig = imageConfig;
        b.deferredTools = deferredTools;
        b.serviceTier = serviceTier;
        b.predictionContent = predictionContent;
        if (predictionParts != null) {
            b.predictionParts.addAll(predictionParts);
        }
        b.cacheControlType = cacheControlType;
        b.cacheControlTtl = cacheControlTtl;
        b.promptCacheKey = promptCacheKey;
        b.promptCacheOptionsMode = promptCacheOptionsMode;
        b.promptCacheOptionsTtl = promptCacheOptionsTtl;
        b.reasoningSummary = reasoningSummary;
        b.debugEchoUpstreamBody = debugEchoUpstreamBody;
        b.trace = trace;
        b.sortBy = sortBy;
        b.sortPartition = sortPartition;
        b.preferredMaxLatency = preferredMaxLatency;
        b.preferredMaxLatencyCutoffs = preferredMaxLatencyCutoffs;
        b.preferredMinThroughput = preferredMinThroughput;
        b.preferredMinThroughputCutoffs = preferredMinThroughputCutoffs;
        b.zdr = zdr;
        b.streamEnabled = stream;
        specFields.keySet().forEach(key -> b.set(key, specFields.get(key)));

        // Execution settings of the original request
        b.maxExecutionTimeInSeconds(getMaxExecutionTimeInSeconds());
        b.setCancelSupplier(getIsCanceledSupplier());
        if (hasCaptureOnSuccess()) {
            b.captureOnSuccess(getCaptureOnSuccess());
        }
        if (hasCaptureOnError()) {
            b.captureOnError(getCaptureOnError());
        }

        if (accumulator != null) {
            b.setRawJsonStreaming(accumulator);
        }
        return b.build();
    }

    @Override
    public String getRelativeUrl() {
        return "/chat/completions";
    }

    @Override
    public String getHttpMethod() {
        return "POST";
    }

    @Override
    public String getBody() {
        JSONObject root = new JSONObject();

        // Required: model
        root.put("model", model);

        // Required: messages
        JSONArray messagesArr = new JSONArray();
        for (JSONObject msg : messages) {
            messagesArr.put(msg);
        }
        root.put("messages", messagesArr);

        // Optional parameters
        if (temperature != null) {
            root.put("temperature", temperature);
        }
        if (topK != null) {
            root.put("top_k", topK);
        }
        if (topP != null) {
            root.put("top_p", topP);
        }
        if (maxTokens != null) {
            root.put("max_tokens", maxTokens);
        }
        if (maxCompletionTokens != null) {
            root.put("max_completion_tokens", maxCompletionTokens);
        }
        if (stopSequences != null && !stopSequences.isEmpty()) {
            JSONArray stopArr = new JSONArray();
            for (String s : stopSequences) {
                stopArr.put(s);
            }
            root.put("stop", stopArr);
        }

        // Sampling parameters - each emitted only when explicitly set
        if (frequencyPenalty != null) {
            root.put("frequency_penalty", frequencyPenalty);
        }
        if (presencePenalty != null) {
            root.put("presence_penalty", presencePenalty);
        }
        if (repetitionPenalty != null) {
            root.put("repetition_penalty", repetitionPenalty);
        }
        if (seed != null) {
            root.put("seed", seed);
        }
        if (minP != null) {
            root.put("min_p", minP);
        }
        if (topA != null) {
            root.put("top_a", topA);
        }
        if (logitBias != null && !logitBias.isEmpty()) {
            JSONObject logitBiasObj = new JSONObject();
            for (Map.Entry<Integer, Double> e : logitBias.entrySet()) {
                logitBiasObj.put(String.valueOf(e.getKey()), e.getValue());
            }
            root.put("logit_bias", logitBiasObj);
        }
        if (logprobs != null) {
            root.put("logprobs", logprobs);
        }
        if (topLogprobs != null) {
            root.put("top_logprobs", topLogprobs);
        }

        // Fallback model list (OpenRouter-specific): candidates tried in order when
        // the primary model cannot serve the request. The single "model" field is
        // always emitted; per API semantics the models list acts as fallback
        // candidates for it.
        if (models != null && !models.isEmpty()) {
            JSONArray modelsArr = new JSONArray();
            for (String m : models) {
                modelsArr.put(m);
            }
            root.put("models", modelsArr);
        }

        // Observability (OpenRouter-specific) - each emitted only when explicitly set
        if (metadata != null && !metadata.isEmpty()) {
            JSONObject metadataObj = new JSONObject();
            for (Map.Entry<String, String> e : metadata.entrySet()) {
                metadataObj.put(e.getKey(), e.getValue());
            }
            root.put("metadata", metadataObj);
        }
        if (user != null) {
            root.put("user", user);
        }
        if (sessionId != null) {
            root.put("session_id", sessionId);
        }
        if (presetSlug != null) {
            root.put("preset", "@preset/" + presetSlug);
        }

        // Tools: client-side function tools and built-in OpenRouter server tools
        // share the same tools array. tool_choice / parallel_tool_calls are emitted
        // only when the array is non-empty.
        boolean hasAnyTools = !tools.isEmpty() || (serverTools != null && !serverTools.isEmpty());
        if (hasAnyTools) {
            JSONArray toolsArr = new JSONArray();
            for (OpenRouterToolDefinition def : tools) {
                toolsArr.put(def.toJson());
            }
            if (serverTools != null) {
                for (OpenRouterServerTool serverTool : serverTools) {
                    toolsArr.put(serverTool.toJson());
                }
            }
            root.put("tools", toolsArr);

            // tool_choice - precedence: named function form > server-tool form > plain string
            if (toolChoiceFunction != null) {
                JSONObject functionChoice = new JSONObject();
                functionChoice.put("type", "function");
                JSONObject function = new JSONObject();
                function.put("name", toolChoiceFunction);
                functionChoice.put("function", function);
                root.put("tool_choice", functionChoice);
            } else if (toolChoiceServerTool != null) {
                JSONObject serverToolChoice = new JSONObject();
                serverToolChoice.put("type", toolChoiceServerTool);
                root.put("tool_choice", serverToolChoice);
            } else if (toolChoice != null) {
                root.put("tool_choice", toolChoice);
            }

            // parallel_tool_calls
            if (parallelToolCalls != null) {
                root.put("parallel_tool_calls", parallelToolCalls);
            }
        }

        // Stop conditions for the server-tool agent loop (OpenRouter-specific).
        // Emitted only when at least one condition is set. Per the API, any
        // condition firing halts the loop (OR logic); when set it overrides
        // max_tool_calls.
        if (stopServerToolsWhen != null && !stopServerToolsWhen.isEmpty()) {
            JSONArray stopArr = new JSONArray();
            for (OpenRouterStopCondition condition : stopServerToolsWhen) {
                stopArr.put(condition.toJson());
            }
            root.put("stop_server_tools_when", stopArr);
        }

        // Response format
        if (responseSchema != null) {
            JSONObject responseFormat = new JSONObject();
            responseFormat.put("type", "json_schema");
            JSONObject jsonSchema = new JSONObject();
            // Name and strict keep their historical defaults ("response_schema" /
            // true) when not explicitly configured via the builder methods.
            jsonSchema.put("name", responseSchemaName != null ? responseSchemaName : "response_schema");
            jsonSchema.put("strict", responseSchemaStrict != null ? responseSchemaStrict : Boolean.TRUE);
            if (responseSchemaDescription != null && !responseSchemaDescription.isBlank()) {
                jsonSchema.put("description", responseSchemaDescription);
            }
            jsonSchema.put("schema", responseSchema.toJson());
            responseFormat.put("json_schema", jsonSchema);
            root.put("response_format", responseFormat);
        } else if (responseGrammar != null) {
            JSONObject responseFormat = new JSONObject();
            responseFormat.put("type", "grammar");
            responseFormat.put("grammar", responseGrammar);
            root.put("response_format", responseFormat);
        } else if (responsePython) {
            JSONObject responseFormat = new JSONObject();
            responseFormat.put("type", "python");
            root.put("response_format", responseFormat);
        } else if (responseMimeType != null) {
            JSONObject responseFormat = new JSONObject();
            if (responseMimeType.contains("json")) {
                responseFormat.put("type", "json_object");
            } else {
                responseFormat.put("type", "text");
            }
            root.put("response_format", responseFormat);
        }

        // Provider selection (OpenRouter-specific)
        // The provider object is emitted whenever any provider routing option is set,
        // not only when an order list is present.
        boolean hasProviderOrder = providers != null && !providers.isEmpty();
        if (hasProviderOrder || requireParameters != null || allowFallbacks != null
                || dataCollection != null
                || (ignoreProviders != null && !ignoreProviders.isEmpty())
                || (onlyProviders != null && !onlyProviders.isEmpty())
                || maxPricePrompt != null || maxPriceCompletion != null
                || maxPriceImage != null || maxPriceAudio != null
                || (quantizations != null && !quantizations.isEmpty())
                || sort != null || sortBy != null || enforceDistillableText != null
                || zdr != null
                || preferredMaxLatency != null || preferredMaxLatencyCutoffs != null
                || preferredMinThroughput != null || preferredMinThroughputCutoffs != null) {
            JSONObject providerObj = new JSONObject();
            if (hasProviderOrder) {
                JSONArray orderArr = new JSONArray();
                for (String p : providers) {
                    orderArr.put(p);
                }
                providerObj.put("order", orderArr);
            }
            if (requireParameters != null) {
                providerObj.put("require_parameters", requireParameters);
            }
            if (allowFallbacks != null) {
                providerObj.put("allow_fallbacks", allowFallbacks);
            }
            if (dataCollection != null) {
                providerObj.put("data_collection", dataCollection);
            }
            if (ignoreProviders != null && !ignoreProviders.isEmpty()) {
                JSONArray ignoreArr = new JSONArray();
                for (String p : ignoreProviders) {
                    ignoreArr.put(p);
                }
                providerObj.put("ignore", ignoreArr);
            }
            if (onlyProviders != null && !onlyProviders.isEmpty()) {
                JSONArray onlyArr = new JSONArray();
                for (String p : onlyProviders) {
                    onlyArr.put(p);
                }
                providerObj.put("only", onlyArr);
            }
            if (maxPricePrompt != null || maxPriceCompletion != null
                    || maxPriceImage != null || maxPriceAudio != null) {
                JSONObject maxPriceObj = new JSONObject();
                if (maxPricePrompt != null) {
                    maxPriceObj.put("prompt", maxPricePrompt);
                }
                if (maxPriceCompletion != null) {
                    maxPriceObj.put("completion", maxPriceCompletion);
                }
                if (maxPriceImage != null) {
                    maxPriceObj.put("image", maxPriceImage);
                }
                if (maxPriceAudio != null) {
                    maxPriceObj.put("audio", maxPriceAudio);
                }
                providerObj.put("max_price", maxPriceObj);
            }
            if (quantizations != null && !quantizations.isEmpty()) {
                JSONArray quantArr = new JSONArray();
                for (String q : quantizations) {
                    quantArr.put(q);
                }
                providerObj.put("quantizations", quantArr);
            }
            // sort - the object form (with partition) wins over the plain string
            // form when both are set.
            if (sortBy != null) {
                JSONObject sortObj = new JSONObject();
                sortObj.put("by", sortBy);
                sortObj.put("partition", sortPartition);
                providerObj.put("sort", sortObj);
            } else if (sort != null) {
                providerObj.put("sort", sort);
            }
            if (enforceDistillableText != null) {
                providerObj.put("enforce_distillable_text", enforceDistillableText);
            }
            if (zdr != null) {
                providerObj.put("zdr", zdr);
            }
            // Performance thresholds - endpoints beyond them stay usable but are
            // deprioritized. The plain number form wins over the percentile
            // cutoffs form when both are set.
            if (preferredMaxLatency != null) {
                providerObj.put("preferred_max_latency", preferredMaxLatency);
            } else if (preferredMaxLatencyCutoffs != null) {
                providerObj.put("preferred_max_latency", preferredMaxLatencyCutoffs.toJson());
            }
            if (preferredMinThroughput != null) {
                providerObj.put("preferred_min_throughput", preferredMinThroughput);
            } else if (preferredMinThroughputCutoffs != null) {
                providerObj.put("preferred_min_throughput", preferredMinThroughputCutoffs.toJson());
            }
            root.put("provider", providerObj);
        }

        // Reasoning configuration (OpenRouter-specific, current API format).
        // Emitted only when at least one reasoning option is set - an unset
        // reasoning configuration must not appear in the JSON at all.
        if (reasoningEffort != null || reasoningMaxTokens != null
                || reasoningExclude != null || reasoningEnabled != null
                || reasoningSummary != null) {
            JSONObject reasoning = new JSONObject();
            if (reasoningEffort != null) {
                reasoning.put("effort", reasoningEffort);
            }
            if (reasoningMaxTokens != null) {
                reasoning.put("max_tokens", reasoningMaxTokens);
            }
            if (reasoningExclude != null) {
                reasoning.put("exclude", reasoningExclude);
            }
            if (reasoningEnabled != null) {
                reasoning.put("enabled", reasoningEnabled);
            }
            if (reasoningSummary != null) {
                reasoning.put("summary", reasoningSummary);
            }
            root.put("reasoning", reasoning);
        }

        // Plugins (OpenRouter-specific): server-side plugins such as web search.
        // Emitted only when at least one plugin is set.
        if (plugins != null && !plugins.isEmpty()) {
            JSONArray pluginsArr = new JSONArray();
            for (OpenRouterPlugin plugin : plugins) {
                pluginsArr.put(plugin.toJson());
            }
            root.put("plugins", pluginsArr);
        }

        // Output modalities (OpenRouter-specific): "text", "image", "audio".
        // Emitted only when explicitly set - a multimodal-output model needs
        // e.g. modalities("text", "image") to actually produce images.
        if (modalities != null && !modalities.isEmpty()) {
            JSONArray modalitiesArr = new JSONArray();
            for (String modality : modalities) {
                modalitiesArr.put(modality);
            }
            root.put("modalities", modalitiesArr);
        }

        // Image generation configuration (OpenRouter-specific, provider-specific keys).
        if (imageConfig != null) {
            root.put("image_config", imageConfig.toJson());
        }

        // Deferred-tool protocol control object. Emitted only when set; the
        // tool-call conversation loop carries it into every follow-up turn.
        if (deferredTools != null) {
            root.put("deferred_tools", deferredTools.toJson());
        }

        // Predicted outputs: static content the supported model can largely reuse,
        // reducing latency when much of the response is known in advance.
        // Emitted only when set; the string form wins when both forms are given.
        if (predictionContent != null) {
            JSONObject prediction = new JSONObject();
            prediction.put("type", "content");
            prediction.put("content", predictionContent);
            root.put("prediction", prediction);
        } else if (predictionParts != null && !predictionParts.isEmpty()) {
            JSONObject prediction = new JSONObject();
            prediction.put("type", "content");
            JSONArray contentArr = new JSONArray();
            for (String part : predictionParts) {
                JSONObject textPart = new JSONObject();
                textPart.put("type", "text");
                textPart.put("text", part);
                contentArr.put(textPart);
            }
            prediction.put("content", contentArr);
            root.put("prediction", prediction);
        }

        // Prompt caching (OpenRouter-specific) - each emitted only when explicitly set.
        if (cacheControlType != null) {
            JSONObject cacheControl = new JSONObject();
            cacheControl.put("type", cacheControlType);
            if (cacheControlTtl != null) {
                cacheControl.put("ttl", cacheControlTtl);
            }
            root.put("cache_control", cacheControl);
        }
        if (promptCacheKey != null) {
            root.put("prompt_cache_key", promptCacheKey);
        }
        if (promptCacheOptionsMode != null) {
            JSONObject promptCacheOptions = new JSONObject();
            promptCacheOptions.put("mode", promptCacheOptionsMode);
            if (promptCacheOptionsTtl != null) {
                promptCacheOptions.put("ttl", promptCacheOptionsTtl);
            }
            root.put("prompt_cache_options", promptCacheOptions);
        }

        // Capacity tier (OpenRouter-specific): the explicit way to pin a capacity
        // tier, in contrast to the :nitro/:floor model variants.
        if (serviceTier != null) {
            root.put("service_tier", serviceTier);
        }

        // Debug options (OpenRouter-specific, streaming-only): the first chunk of
        // the stream then contains the transformed upstream request body, i.e.
        // exactly what OpenRouter sent to the provider after its own request
        // transformations. Emitted only when explicitly set.
        if (debugEchoUpstreamBody != null) {
            JSONObject debug = new JSONObject();
            debug.put("echo_upstream_body", debugEchoUpstreamBody);
            root.put("debug", debug);
        }

        // Trace metadata (OpenRouter-specific) for observability and broadcast
        // destinations. Emitted only when a trace configuration is present.
        if (trace != null) {
            root.put("trace", trace.toJson());
        }

        // Streaming
        if (stream) {
            root.put("stream", true);
        }

        return Json.merged(root, specFields);
    }

    @Override
    public OpenRouterChatCompletionResponse createResponse(String responseBody) {
        return new OpenRouterChatCompletionResponse(new JSONObject(responseBody), this);
    }

    public static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    public static final class Builder extends ChatCompletionFields<Builder, OpenRouterChatCompletionRequest> {
        private final OpenRouterClient client;
        private String model = "deepseek/deepseek-v4-flash-0731";
        private String presetSlug;
        private Double temperature;
        private Integer topK;
        private Double topP;
        private Integer maxTokens;
        private Integer maxCompletionTokens;
        private final List<String> stopSequences = new ArrayList<>();
        private final List<JSONObject> messages = new ArrayList<>();
        private final List<OpenRouterToolDefinition> tools = new ArrayList<>();
        private final List<OpenRouterServerTool> serverTools = new ArrayList<>();
        private final List<OpenRouterStopCondition> stopServerToolsWhen = new ArrayList<>();
        private String toolChoice;
        private String toolChoiceFunction;
        private String toolChoiceServerTool;
        private Boolean parallelToolCalls;
        private OpenRouterJsonSchema responseSchema;
        private String responseMimeType;
        private String responseGrammar;
        private boolean responsePython;
        private String responseSchemaName;
        private Boolean responseSchemaStrict;
        private String responseSchemaDescription;
        private final List<String> providers = new ArrayList<>();
        private Boolean requireParameters;
        private Boolean allowFallbacks;
        private String reasoningEffort;
        private Integer reasoningMaxTokens;
        private Boolean reasoningExclude;
        private Boolean reasoningEnabled;
        private Double frequencyPenalty;
        private Double presencePenalty;
        private Double repetitionPenalty;
        private Integer seed;
        private Double minP;
        private Double topA;
        private final Map<Integer, Double> logitBias = new LinkedHashMap<>();
        private Boolean logprobs;
        private Integer topLogprobs;
        private final List<String> models = new ArrayList<>();
        private String httpReferer;
        private String appTitle;
        private final List<String> appCategories = new ArrayList<>();
        private final Map<String, String> metadata = new LinkedHashMap<>();
        private String user;
        private String sessionId;
        private Boolean metadataInResponse;
        private final Map<String, String> customHeaders = new LinkedHashMap<>();
        private String dataCollection;
        private final List<String> ignoreProviders = new ArrayList<>();
        private final List<String> onlyProviders = new ArrayList<>();
        private String maxPricePrompt;
        private String maxPriceCompletion;
        private String maxPriceImage;
        private String maxPriceAudio;
        private final List<String> quantizations = new ArrayList<>();
        private String sort;
        private Boolean enforceDistillableText;
        private final List<OpenRouterPlugin> plugins = new ArrayList<>();
        private final List<String> modalities = new ArrayList<>();
        private OpenRouterImageConfig imageConfig;
        private OpenRouterDeferredToolsControl deferredTools;
        private String serviceTier;
        private String predictionContent;
        private final List<String> predictionParts = new ArrayList<>();
        private String cacheControlType;
        private String cacheControlTtl;
        private String promptCacheKey;
        private String promptCacheOptionsMode;
        private String promptCacheOptionsTtl;
        private String reasoningSummary;
        private Boolean debugEchoUpstreamBody;
        private OpenRouterTraceConfig trace;
        private String sortBy;
        private String sortPartition;
        private Double preferredMaxLatency;
        private OpenRouterPercentileCutoffs preferredMaxLatencyCutoffs;
        private Double preferredMinThroughput;
        private OpenRouterPercentileCutoffs preferredMinThroughputCutoffs;
        private Boolean zdr;
        private boolean streamEnabled;

        private JSONObject typedFields() {
            return specFields;
        }

        public Builder(OpenRouterClient client) {
            super(client); // Pass client to parent for execute() methods
            this.client = client;
        }

        /**
         * Sets the model that serves the request. JSON field: {@code model},
         * sent whenever it is non-null - i.e. always, unless {@code model(null)}
         * is called explicitly, which leaves the key out of the body.
         * <p>
         * Default when never called: {@code deepseek/deepseek-v4-flash-0731},
         * a <b>text-only</b> model - requests that add images, files, audio or
         * video must set a model that accepts that input (e.g.
         * {@code z-ai/glm-5.3-flash} for images and video).
         * <p>
         * The preset reference forms {@code "@preset/<slug>"} (the preset
         * chooses the model) and {@code "<model>@preset/<slug>"} (this model,
         * with the preset applied) are passed through verbatim. Together with
         * the {@code preset} body field ({@link #preset(String)}) this value
         * overrides the preset's stored model.
         *
         * @param m the model slug, e.g. {@code "deepseek/deepseek-v4-flash-0731"}
         * @return This builder instance
         */
        public Builder model(String m) {
            this.model = m;
            return this;
        }

        /**
         * Runs the completion against a stored, versioned OpenRouter preset:
         * emits the {@code preset} body field as {@code @preset/<slug>} (a
         * leading {@code @preset/} you pass yourself is not doubled). The API
         * ignores a bare slug in this field, which is what versions before
         * 2.3.0 sent. The preset supplies
         * request defaults centrally (provider routing, system prompt,
         * generation parameters, tools, ...); per the API the two are
         * <b>shallow-merged</b> - every field present in this request overrides
         * the preset's stored value, and preset fields not sent here are
         * preserved. An explicit {@code reasoningEffort(...)} on this builder
         * therefore wins over the preset, options left unset fall back to it.
         * <p>
         * <b>Trap - the model comes from this request.</b> Setting a preset
         * does not remove {@code model} from the body: it carries the value of
         * {@link #model(String)}, or the builder default
         * ({@code deepseek/deepseek-v4-flash-0731}) when that is never called.
         * Because request fields win, the preset's stored model is overridden
         * in either case. To let the preset choose the model, use the direct
         * model reference {@code model("@preset/" + slug)} instead of this
         * method; the combined form
         * {@code model("deepseek/deepseek-v4-flash-0731@preset/" + slug)} pins
         * the model and applies the preset. Both work verbatim through
         * {@link #model(String)}. An explicit {@code model(null)} leaves the
         * key out; whether the preset then supplies the model is not verified,
         * so use {@code model("@preset/" + slug)} instead.
         * <p>
         * An unknown slug fails with 404 ({@code preset_not_found}), like the
         * {@code model("@preset/" + slug)} form.
         * <p>
         * Further traps: streaming and the tool-call loop carry {@code preset}
         * into every follow-up request, so the whole loop stays on the preset.
         * The {@code POST /presets/{slug}/chat/completions} endpoint is
         * <b>not</b> an inference route - it creates/updates a preset from a
         * request body and needs a management key, see
         * {@code client.presets().upsertFromChat(slug)}.
         * <p>
         * JSON field: {@code preset}. Default: unset (the key is not sent).
         *
         * @param slug the preset slug (must not be blank)
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/features/presets">Presets</a>
         */
        public Builder preset(String slug) {
            String bare = slug != null && slug.startsWith("@preset/") ? slug.substring("@preset/".length()) : slug;
            if (bare == null || bare.isBlank()) {
                throw new IllegalArgumentException("Preset slug must not be blank");
            }
            this.presetSlug = bare;
            return this;
        }

        public Builder temperature(Double t) {
            this.temperature = t;
            return this;
        }

        public Builder topK(Integer k) {
            this.topK = k;
            return this;
        }

        public Builder topP(Double p) {
            this.topP = p;
            return this;
        }

        /**
         * Sets the {@code max_tokens} parameter (limit on generated tokens).
         *
         * @deprecated OpenRouter has deprecated {@code max_tokens} in favour of
         * {@code max_completion_tokens}; use {@link #maxCompletionTokens(Integer)}
         * instead. This method keeps working and still emits {@code max_tokens}.
         */
        @Deprecated
        public Builder maxOutputTokens(Integer m) {
            this.maxTokens = m;
            return this;
        }

        /**
         * Sets the {@code max_completion_tokens} parameter (maximum tokens in the completion),
         * the non-deprecated successor of {@code max_tokens}.
         * <p>
         * JSON field: {@code max_completion_tokens}. Default: unset (the key is not sent).
         * Trap: if both {@link #maxCompletionTokens(Integer)} and the deprecated
         * {@link #maxOutputTokens(Integer)} are set, both keys are emitted verbatim and the
         * OpenRouter API decides which one takes precedence - do not rely on that combination.
         *
         * @param m maximum number of tokens in the completion
         * @return This builder instance
         */
        public Builder maxCompletionTokens(Integer m) {
            this.maxCompletionTokens = m;
            return this;
        }

        public Builder stopSequences(List<String> stops) {
            this.stopSequences.addAll(stops);
            return this;
        }

        public Builder addStopSequence(String stop) {
            this.stopSequences.add(stop);
            return this;
        }

        /**
         * Adds a message to the conversation.
         * For OpenRouter, roles are: system, user, assistant, tool
         */
        public Builder addMessage(String role, String text) {
            JSONObject msg = new JSONObject();
            msg.put("role", role);
            msg.put("content", text);
            messages.add(msg);
            return this;
        }

        /**
         * Adds a message whose content is a single <b>text content part</b>
         * carrying a per-part prompt-cache marker
         * ({@code cache_control} or {@code prompt_cache_breakpoint}, see
         * {@link OpenRouterCacheMarker}). The message is emitted as
         * {@code {"role":..., "content":[{"type":"text","text":...,<marker>}]}} -
         * a content-parts array, which the API accepts on every message role.
         * <p>
         * Everything through the marked part becomes the candidate cached prefix.
         * Docs traps: explicit breakpoints are limited to four per request and
         * should be reserved for large stable blocks (the OpenAPI schema defines
         * the markers on text parts only); the markers are interchangeable -
         * OpenRouter converts Anthropic-style {@code cache_control} to
         * OpenAI-style {@code prompt_cache_breakpoint} and vice versa based on
         * the provider serving the request (TTLs are not translated). With
         * {@code promptCacheOptions("explicit")} (request root), only parts
         * carrying a {@code prompt_cache_breakpoint} marker participate in
         * caching.
         * <p>
         * Messages are carried verbatim into the tool-call loop's follow-up
         * requests, so markers survive multi-turn conversations.
         *
         * @param role the message role ("system", "user", "assistant", "tool", "developer")
         * @param text the message text
         * @param marker the per-part cache marker ({@code null} for none - the
         *               message is then emitted in the plain string form, exactly
         *               like {@link #addMessage(String, String)})
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/best-practices/prompt-caching">Prompt caching</a>
         */
        public Builder addMessage(String role, String text, OpenRouterCacheMarker marker) {
            JSONObject msg = new JSONObject();
            msg.put("role", role);
            if (marker == null) {
                msg.put("content", text);
            } else {
                JSONObject contentPart = new JSONObject();
                contentPart.put("type", "text");
                contentPart.put("text", text);
                JSONObject markerJson = marker.toJson();
                for (String markerKey : markerJson.keySet()) {
                    contentPart.put(markerKey, markerJson.get(markerKey));
                }
                JSONArray contentArr = new JSONArray();
                contentArr.put(contentPart);
                msg.put("content", contentArr);
            }
            messages.add(msg);
            return this;
        }

        /**
         * Adds a message with an explicit author {@code name} - the optional
         * {@code name} key the API schema defines on the {@code system}, {@code user},
         * {@code developer} and {@code assistant} message types.
         * <p>
         * JSON field: {@code messages[].name}. Default: unset (the key is not sent -
         * use {@link #addMessage(String, String)} for that). The name helps the model
         * distinguish between participants of the same role (for example two different
         * users in a multi-user conversation). Deliberately <b>not</b> an
         * {@code addMessage(String, String, String)} overload: that signature is taken
         * by {@link #addMessage(String, String, OpenRouterCacheMarker)}, and a third
         * String overload would make every existing {@code addMessage(role, text, null)}
         * call ambiguous.
         * <p>
         * Messages are carried verbatim into the tool-call loop's follow-up requests,
         * so the name survives multi-turn conversations.
         *
         * @param role the message role ("system", "user", "assistant", "tool", "developer")
         * @param name the name of the message author, or {@code null} to omit the key
         * @param text the message text
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/api/api-reference/chat/create-a-chat-completion">Chat API reference</a>
         */
        public Builder addNamedMessage(String role, String name, String text) {
            JSONObject msg = new JSONObject();
            msg.put("role", role);
            if (name != null) {
                msg.put("name", name);
            }
            msg.put("content", text);
            messages.add(msg);
            return this;
        }

        /**
         * Adds a message with {@code role: "developer"} - the OpenAI-style
         * developer instruction role, a distinct role alongside {@code system}.
         * <p>
         * Difference to {@code system}: per the OpenAI message spec (which
         * OpenRouter follows), {@code developer} instructions take precedence over
         * conflicting {@code system} messages and are the documented place for
         * behaviour-defining guidance on newer OpenAI-style models; other providers
         * may treat the role as a system-level message or reject it. A raw
         * {@link #addMessage(String, String) addMessage("developer", ...)} keeps
         * working - this typed helper exists for discoverability and javadoc.
         *
         * @param text the developer instruction text
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/api/api-reference/chat/create-a-chat-completion">Chat API reference</a>
         */
        public Builder addDeveloperMessage(String text) {
            return addNamedMessage("developer", null, text);
        }

        /**
         * Adds a content-less {@code configuration_update} system message that
         * changes the reasoning effort from this point in the conversation onward
         * <em>without invalidating the prompt cache for the preceding turns</em>.
         * <p>
         * Emitted exactly as {@code {"role":"system","content":"",
         * "configuration_update":{"reasoning":{"effort":...}}}} (OpenRouter
         * extension on {@code ChatSystemMessage} / {@code ChatDeveloperMessage}).
         * <p>
         * Docs traps: the message must sit directly before the user turn the new
         * effort applies to; it must be kept at the same position in later requests
         * of the conversation; and two updates must not be adjacent (a later update
         * replaces the previous one only when positioned correctly). Because the
         * message is content-less it does not grow the prompt cache prefix - that is
         * the entire point of using it instead of a fresh {@code reasoningEffort}
         * request, which would change the cached prefix.
         * <p>
         * Messages are carried verbatim into the tool-call loop's follow-up requests
         * (positions preserved), so the update survives multi-turn conversations.
         *
         * @param effort the reasoning effort from this point onward
         *               (e.g. {@code "low"}, {@code "medium"}, {@code "high"})
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/best-practices/reasoning-tokens">Reasoning tokens - Changing Effort Mid-Conversation</a>
         */
        public Builder addConfigurationUpdate(String effort) {
            if (effort == null || effort.isBlank()) {
                throw new IllegalArgumentException("effort must not be null or blank");
            }
            JSONObject msg = new JSONObject();
            msg.put("role", "system");
            msg.put("content", "");
            JSONObject update = new JSONObject();
            JSONObject reasoning = new JSONObject();
            reasoning.put("effort", effort);
            update.put("reasoning", reasoning);
            msg.put("configuration_update", update);
            messages.add(msg);
            return this;
        }

        public Builder addAllMessages(List<JSONObject> msgList) {
            this.messages.addAll(msgList);
            return this;
        }

        public Builder tools(List<OpenRouterToolDefinition> t) {
            this.tools.addAll(t);
            return this;
        }

        public Builder addTool(OpenRouterToolDefinition t) {
            this.tools.add(t);
            return this;
        }

        /**
         * Adds built-in OpenRouter <em>server tools</em> to the {@code tools}
         * request array, alongside (and freely mixed with) the function tools
         * registered via {@link #addTool(OpenRouterToolDefinition)}.
         * <p>
         * JSON field: {@code tools} (shared array; a server tool is emitted as
         * {@code {"type":"<server-tool-type>"[, "parameters":{...}]}}). Default:
         * unset (no server tool is sent).
         * <p>
         * Server tools are executed by OpenRouter itself; their results reach the
         * model as {@code server_tool_calls} and no client-side callback is
         * needed. {@link OpenRouterWebSearchServerTool}, {@link OpenRouterWebFetchServerTool}
         * and {@link OpenRouterDatetimeServerTool} are the typed implementations,
         * {@link OpenRouterServerTool#of(String)} the verbatim escape hatch for
         * every other (or future) server-tool type.
         * <p>
         * Trap: while server tools are present, OpenRouter may run a server-side
         * agent loop that calls them repeatedly. Cap the loop with
         * {@link #stopServerToolsWhen(OpenRouterStopCondition...)} where cost
         * matters.
         *
         * @param serverTools the server tools to enable for this request
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/features/server-tools">OpenRouter server tools</a>
         */
        public Builder serverTools(OpenRouterServerTool... serverTools) {
            this.serverTools.addAll(Arrays.asList(serverTools));
            return this;
        }

        /**
         * List-based variant of {@link #serverTools(OpenRouterServerTool...)}.
         *
         * @param serverTools the server tools to enable for this request
         * @return This builder instance
         */
        public Builder serverTools(List<OpenRouterServerTool> serverTools) {
            this.serverTools.addAll(serverTools);
            return this;
        }

        /**
         * Adds a single server tool to the {@code tools} array
         * (see {@link #serverTools(OpenRouterServerTool...)}).
         *
         * @param serverTool the server tool to enable for this request
         * @return This builder instance
         */
        public Builder addServerTool(OpenRouterServerTool serverTool) {
            this.serverTools.add(serverTool);
            return this;
        }

        /**
         * Sets the stop conditions for the server-tool agent loop
         * ({@code stop_server_tools_when}). Any condition firing halts the loop
         * (OR logic); when set it overrides {@code max_tool_calls}. When a
         * condition fires while the model is still emitting tool calls, the
         * pending tool calls are executed and one final turn is made with tool
         * calls disabled, so the answer ends in natural language.
         * <p>
         * JSON field: {@code stop_server_tools_when} (array). Default: unset (the
         * key is not sent). Build conditions via {@link OpenRouterStopCondition#stepCountIs(int)},
         * {@link OpenRouterStopCondition#hasToolCall(String)}, {@link OpenRouterStopCondition#maxTokensUsed(long)},
         * {@link OpenRouterStopCondition#maxCost(double)}, {@link OpenRouterStopCondition#finishReasonIs(String)}
         * or {@link OpenRouterStopCondition#raw(JSONObject)}.
         *
         * @param conditions the stop conditions (at least one for the key to be emitted)
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/features/server-tools">OpenRouter server tools</a>
         */
        public Builder stopServerToolsWhen(OpenRouterStopCondition... conditions) {
            this.stopServerToolsWhen.addAll(Arrays.asList(conditions));
            return this;
        }

        /**
         * List-based variant of {@link #stopServerToolsWhen(OpenRouterStopCondition...)}.
         *
         * @param conditions the stop conditions
         * @return This builder instance
         */
        public Builder stopServerToolsWhen(List<OpenRouterStopCondition> conditions) {
            this.stopServerToolsWhen.addAll(conditions);
            return this;
        }

        /**
         * Adds a single stop condition to {@code stop_server_tools_when}
         * (see {@link #stopServerToolsWhen(OpenRouterStopCondition...)}).
         *
         * @param condition the stop condition to add
         * @return This builder instance
         */
        public Builder addStopServerToolsWhen(OpenRouterStopCondition condition) {
            this.stopServerToolsWhen.add(condition);
            return this;
        }

        /**
         * Controls how the model uses tools: "auto", "required", "none"
         */
        public Builder toolChoice(String choice) {
            this.toolChoice = choice;
            return this;
        }

        /**
         * Forces the model to call one specific tool - the named {@code tool_choice}
         * object form {@code {"type":"function","function":{"name":...}}}.
         * <p>
         * JSON field: {@code tool_choice} (object form). Default: unset (the key is not sent).
         * The string keywords ("auto", "required", "none") via {@link #toolChoice(String)}
         * remain available; if both are set, the named form wins. The key is emitted only
         * when tools are present, and the named tool must be among them.
         *
         * @param functionName name of the tool definition to force (must match a registered tool)
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/features/tool-calling">Tool calling</a>
         */
        public Builder toolChoiceFunction(String functionName) {
            this.toolChoiceFunction = functionName;
            return this;
        }

        /**
         * Forces a built-in OpenRouter <em>server tool</em> directly via the
         * server-tool {@code tool_choice} form {@code {"type":"<server-tool-type>"}} -
         * e.g. {@code "openrouter:web_search"}, {@code "web_search"} or
         * {@code "web_search_preview"} - instead of wrapping it in the function
         * form. The type string is accepted verbatim: the API schema is
         * free-form here on purpose, so future server-tool types work without a
         * library update.
         * <p>
         * JSON field: {@code tool_choice} (server-tool object form). Default:
         * unset (the key is not sent). The key is emitted only when tools are
         * present. Precedence when several forms are set: the named function
         * form ({@link #toolChoiceFunction(String)}) wins, then this
         * server-tool form, then the plain string keywords
         * ({@link #toolChoice(String)}).
         *
         * @param serverToolType the server-tool type to force (e.g. {@code "openrouter:web_search"})
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/features/server-tools">OpenRouter server tools</a>
         */
        public Builder toolChoiceServerTool(String serverToolType) {
            this.toolChoiceServerTool = serverToolType;
            return this;
        }

        public Builder parallelToolCalls(Boolean allow) {
            this.parallelToolCalls = allow;
            return this;
        }

        public Builder responseSchema(OpenRouterJsonSchema schema) {
            this.responseSchema = schema;
            return this;
        }

        /**
         * Sets {@code response_format.json_schema.name}: the schema name OpenRouter
         * and the provider see for this structured output (some providers surface the
         * name to the model and use it for logging/validation). Constraints per the
         * API: {@code a-z}, {@code A-Z}, {@code 0-9}, underscore and dash, max 64 chars.
         * <p>
         * Default when unset: {@code "response_schema"} (the historical library
         * default, kept for wire-format compatibility).
         *
         * @param name the schema name to send
         * @return This builder instance
         */
        public Builder responseSchemaName(String name) {
            this.responseSchemaName = name;
            return this;
        }

        /**
         * Sets {@code response_format.json_schema.strict}: whether the model's output
         * must adhere exactly to the declared schema (API default {@code false}).
         * <p>
         * Default when unset: {@code true} - the historical library default, kept for
         * wire-format compatibility. Pass {@code false} to request non-strict
         * behaviour (relevant on providers that behave differently under strict mode,
         * e.g. rejecting schemas with unsupported keywords).
         * <p>
         * Trap: a structured output can still be silently dropped on endpoints
         * without {@code structured_outputs} support - combine with
         * {@link #requireParameters(boolean)} to route only to supporting endpoints.
         *
         * @param strict {@code Boolean.TRUE} to force strict adherence, {@code Boolean.FALSE} to disable it
         * @return This builder instance
         */
        public Builder responseSchemaStrict(Boolean strict) {
            this.responseSchemaStrict = strict;
            return this;
        }

        /**
         * Sets {@code response_format.json_schema.description}: a description of the
         * expected output handed to the model alongside the schema. The key is
         * omitted from the request when unset or blank (there is no default);
         * {@link #responseSchemaDescription()} still reports the configured value.
         *
         * @param description the schema description to send
         * @return This builder instance
         */
        public Builder responseSchemaDescription(String description) {
            this.responseSchemaDescription = description;
            return this;
        }

        public Builder responseMimeType(String mime) {
            this.responseMimeType = mime;
            return this;
        }

        /**
         * Sets a custom grammar response format -
         * {@code response_format: {"type":"grammar","grammar":...}} (a
         * llama.cpp/Grammar-style grammar string constraining generation, e.g.
         * {@code root ::= "yes" | "no"}).
         * <p>
         * JSON field: {@code response_format.grammar}. Default: unset (the key is
         * not sent).
         * <p>
         * Precedence chain when several forms are set:
         * {@code responseSchema} (structured output) &gt; {@code responseGrammar}
         * &gt; {@code responsePython()} &gt; {@code responseMimeType} - exactly
         * one {@code response_format} object is emitted, the highest-priority form
         * configured wins.
         * <p>
         * Trap: like every constrained output, a grammar can still be silently
         * dropped on endpoints without grammar support - combine with
         * {@link #requireParameters(boolean)} to route only to supporting endpoints.
         *
         * @param grammar the grammar string (e.g. {@code root ::= "yes" | "no"})
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/features/structured-outputs">Structured outputs</a>
         */
        public Builder responseGrammar(String grammar) {
            this.responseGrammar = grammar;
            return this;
        }

        /**
         * Requests Python-code output - {@code response_format: {"type":"python"}}.
         * The type carries no payload.
         * <p>
         * JSON field: {@code response_format.type = "python"}. Default: unset.
         * <p>
         * Precedence chain when several forms are set:
         * {@code responseSchema} (structured output) &gt; {@code responseGrammar}
         * &gt; {@code responsePython()} &gt; {@code responseMimeType} - exactly
         * one {@code response_format} object is emitted, the highest-priority form
         * configured wins. Calling this method again does not toggle it off; build
         * a fresh builder instead.
         *
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/features/structured-outputs">Structured outputs</a>
         */
        public Builder responsePython() {
            this.responsePython = true;
            return this;
        }

        /**
         * Sets system instruction by adding it as the first message with role "system".
         * If a system message already exists, it will be replaced.
         */
        public Builder systemInstruction(String instruction) {
            // Remove existing system messages
            messages.removeIf(msg -> "system".equals(msg.optString("role")));

            // Add new system message at the beginning
            JSONObject systemMsg = new JSONObject();
            systemMsg.put("role", "system");
            systemMsg.put("content", instruction);
            messages.add(0, systemMsg);
            return this;
        }

        /**
         * Sets the thinking budget for reasoning models.
         *
         * @deprecated Use {@link #reasoningMaxTokens(Integer)} instead. The legacy
         * {@code "reasoning": {"type": "enabled", "budget": N}} wire format is no longer
         * accepted by the OpenRouter API; this method now produces the current
         * {@code reasoning.max_tokens} form.
         */
        @Deprecated
        public Builder thinking(Integer budget) {
            this.reasoningMaxTokens = budget;
            return this;
        }

        /**
         * Sets the reasoning token budget ({@code reasoning.max_tokens}) for reasoning models.
         * <p>
         * JSON field: {@code reasoning.max_tokens}. Default: unset (the key is not sent).
         * Trap: not every model supports explicit reasoning budgets; when in doubt use
         * {@link #reasoningEffort(String)} instead, or combine the two - the API decides
         * precedence when both are present.
         *
         * @param maxTokens maximum number of tokens the model may spend on reasoning
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/best-practices/reasoning-tokens">Reasoning tokens</a>
         */
        public Builder reasoningMaxTokens(Integer maxTokens) {
            this.reasoningMaxTokens = maxTokens;
            return this;
        }

        /**
         * Sets the reasoning effort hint ({@code reasoning.effort}) for reasoning models.
         * <p>
         * JSON field: {@code reasoning.effort}. Default: unset (the key is not sent).
         * Documented values: {@code "max"}, {@code "xhigh"}, {@code "high"},
         * {@code "medium"}, {@code "low"}, {@code "minimal"}, {@code "none"}.
         *
         * @param effort one of the documented effort levels
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/best-practices/reasoning-tokens">Reasoning tokens</a>
         */
        public Builder reasoningEffort(String effort) {
            this.reasoningEffort = effort;
            return this;
        }

        /**
         * Sets {@code reasoning.exclude}: when {@code true}, the model still reasons but the
         * reasoning output is kept out of the response.
         * <p>
         * JSON field: {@code reasoning.exclude}. Default: unset (the key is not sent).
         *
         * @param exclude true to suppress reasoning output in the response
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/best-practices/reasoning-tokens">Reasoning tokens</a>
         */
        public Builder reasoningExclude(Boolean exclude) {
            this.reasoningExclude = exclude;
            return this;
        }

        /**
         * Sets {@code reasoning.enabled} as an explicit on/off switch for reasoning.
         * <p>
         * JSON field: {@code reasoning.enabled}. Default: unset (the key is not sent and
         * the provider default applies).
         *
         * @param enabled true to explicitly enable, false to explicitly disable reasoning
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/best-practices/reasoning-tokens">Reasoning tokens</a>
         */
        public Builder reasoningEnabled(Boolean enabled) {
            this.reasoningEnabled = enabled;
            return this;
        }

        /**
         * Sets {@code reasoning.summary}: the verbosity of the reasoning summaries
         * returned in {@code reasoning_details}.
         * <p>
         * JSON field: {@code reasoning.summary}. Default: unset (the key is not sent and
         * the provider default applies). Accepted values: {@code "auto"}, {@code "concise"},
         * {@code "detailed"}. Coexists with the other reasoning options in one
         * {@code reasoning} object - each key is emitted only when set.
         * <p>
         * Trap: summaries are generated by the provider and are not guaranteed for every
         * model; check the returned {@code reasoning_details} rather than assuming them.
         *
         * @param summary one of {@code "auto"}, {@code "concise"}, {@code "detailed"}
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/best-practices/reasoning-tokens">Reasoning tokens</a>
         */
        public Builder reasoningSummary(String summary) {
            this.reasoningSummary = summary;
            return this;
        }

        /**
         * Sets {@code frequency_penalty} (-2.0 to 2.0): positive values reduce the
         * likelihood of repeating tokens the model has already used.
         * <p>
         * JSON field: {@code frequency_penalty}. Default: unset (the key is not sent).
         *
         * @param penalty penalty value between -2.0 and 2.0
         * @return This builder instance
         */
        public Builder frequencyPenalty(Double penalty) {
            this.frequencyPenalty = penalty;
            return this;
        }

        /**
         * Sets {@code presence_penalty} (-2.0 to 2.0): positive values encourage the
         * model to introduce new topics.
         * <p>
         * JSON field: {@code presence_penalty}. Default: unset (the key is not sent).
         *
         * @param penalty penalty value between -2.0 and 2.0
         * @return This builder instance
         */
        public Builder presencePenalty(Double penalty) {
            this.presencePenalty = penalty;
            return this;
        }

        /**
         * Sets {@code repetition_penalty} (default 1.0): values above 1.0 penalise
         * repeated tokens.
         * <p>
         * JSON field: {@code repetition_penalty}. Default: unset (the key is not sent).
         * Trap: not every provider supports this OpenRouter extension; pair it with
         * {@link #requireParameters(boolean)} where it matters.
         *
         * @param penalty penalty value, typically around 1.0
         * @return This builder instance
         */
        public Builder repetitionPenalty(Double penalty) {
            this.repetitionPenalty = penalty;
            return this;
        }

        /**
         * Sets {@code seed} for (best-effort) deterministic sampling.
         * <p>
         * JSON field: {@code seed}. Default: unset (the key is not sent).
         *
         * @param seed the sampling seed
         * @return This builder instance
         */
        public Builder seed(Integer seed) {
            this.seed = seed;
            return this;
        }

        /**
         * Sets {@code min_p}: minimum probability for a token to be considered,
         * relative to the most likely token.
         * <p>
         * JSON field: {@code min_p}. Default: unset (the key is not sent).
         * Trap: not every provider supports this OpenRouter extension; pair it with
         * {@link #requireParameters(boolean)} where it matters.
         *
         * @param minP threshold between 0.0 and 1.0
         * @return This builder instance
         */
        public Builder minP(Double minP) {
            this.minP = minP;
            return this;
        }

        /**
         * Sets {@code top_a}: an alternative sampling threshold that scales with the
         * probability of the most likely token.
         * <p>
         * JSON field: {@code top_a}. Default: unset (the key is not sent).
         * Trap: not every provider supports this OpenRouter extension; pair it with
         * {@link #requireParameters(boolean)} where it matters.
         *
         * @param topA threshold value
         * @return This builder instance
         */
        public Builder topA(Double topA) {
            this.topA = topA;
            return this;
        }

        /**
         * Sets {@code logit_bias}: biases the likelihood of specific tokens
         * (token id to bias, -100 to 100; -100 bans the token).
         * <p>
         * JSON field: {@code logit_bias}. Default: unset (the key is not sent).
         * Calling this replaces any previously registered biases.
         *
         * @param bias map of token id to bias value
         * @return This builder instance
         */
        public Builder logitBias(Map<Integer, Double> bias) {
            this.logitBias.clear();
            if (bias != null) {
                this.logitBias.putAll(bias);
            }
            return this;
        }

        /**
         * Adds a single {@code logit_bias} entry (token id to bias, -100 to 100).
         *
         * @param tokenId the token id to bias
         * @param bias the bias value between -100 and 100
         * @return This builder instance
         * @see #logitBias(Map)
         */
        public Builder addLogitBias(Integer tokenId, Double bias) {
            this.logitBias.put(tokenId, bias);
            return this;
        }

        /**
         * Sets {@code logprobs}: when {@code true}, the response includes the log
         * probabilities of the output tokens.
         * <p>
         * JSON field: {@code logprobs}. Default: unset (the key is not sent).
         *
         * @param logprobs true to request token log probabilities
         * @return This builder instance
         */
        public Builder logprobs(Boolean logprobs) {
            this.logprobs = logprobs;
            return this;
        }

        /**
         * Sets {@code top_logprobs} (0-20): the number of most likely tokens for which
         * log probabilities are returned. Requires {@link #logprobs(Boolean)} to be true.
         * <p>
         * JSON field: {@code top_logprobs}. Default: unset (the key is not sent).
         *
         * @param topLogprobs number of top tokens (0-20)
         * @return This builder instance
         */
        public Builder topLogprobs(Integer topLogprobs) {
            this.topLogprobs = topLogprobs;
            return this;
        }

        /**
         * Sets the fallback model candidates ({@code models}) that OpenRouter tries in
         * order when the primary {@link #model(String)} cannot serve the request.
         * <p>
         * JSON field: {@code models}. Default: unset (the key is not sent).
         * Trap: the primary {@code model} key is always emitted alongside; per the API
         * semantics the {@code models} list acts as fallback candidates for {@code model},
         * it does not replace it. Passing an empty list removes previously registered
         * candidates and emits nothing.
         *
         * @param slugs the fallback model slugs in preference order
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/routing/model-fallbacks">Model fallbacks</a>
         */
        public Builder models(String... slugs) {
            return models(Arrays.asList(slugs));
        }

        /**
         * List-based variant of {@link #models(String...)}.
         * Passing an empty list removes previously registered candidates and emits nothing.
         *
         * @param slugs the fallback model slugs in preference order
         * @return This builder instance
         */
        public Builder models(List<String> slugs) {
            this.models.clear();
            if (slugs != null) {
                this.models.addAll(slugs);
            }
            return this;
        }

        /**
         * Sets the app URL sent as the {@code HTTP-Referer} attribution header - the
         * primary identifier for the OpenRouter leaderboards.
         * <p>
         * Header: {@code HTTP-Referer}. Default: unset, unless a client-level attribution
         * is configured via {@code OpenRouterClient.appAttribution(...)}; the per-request
         * value wins for this request.
         *
         * @param url the app URL
         * @return This builder instance
         */
        public Builder httpReferer(String url) {
            this.httpReferer = url;
            return this;
        }

        /**
         * Sets the display name sent as the {@code X-OpenRouter-Title} attribution header,
         * shown in rankings and analytics.
         * <p>
         * Header: {@code X-OpenRouter-Title}. Default: unset, unless a client-level
         * attribution is configured via {@code OpenRouterClient.appAttribution(...)};
         * the per-request value wins for this request. (The API still accepts the legacy
         * {@code X-Title} header as a documented alias, but this library always sends
         * {@code X-OpenRouter-Title}.)
         *
         * @param title the app display name
         * @return This builder instance
         */
        public Builder appTitle(String title) {
            this.appTitle = title;
            return this;
        }

        /**
         * Replaces the marketplace categories sent as the {@code X-OpenRouter-Categories}
         * attribution header.
         * <p>
         * Header: {@code X-OpenRouter-Categories}. Default: unset, unless a client-level
         * attribution is configured via {@code OpenRouterClient.appAttribution(...)}; the
         * per-request value wins for this request.
         * Trap: OpenRouter accepts at most 2 categories per request - more throw an
         * {@link IllegalArgumentException}.
         *
         * @param categories the marketplace categories (at most 2)
         * @return This builder instance
         */
        public Builder appCategories(String... categories) {
            return appCategories(Arrays.asList(categories));
        }

        /**
         * List-based variant of {@link #appCategories(String...)}.
         * Trap: OpenRouter accepts at most 2 categories per request - more throw an
         * {@link IllegalArgumentException}.
         *
         * @param categories the marketplace categories (at most 2)
         * @return This builder instance
         */
        public Builder appCategories(List<String> categories) {
            if (categories != null && categories.size() > OpenRouterAppAttribution.MAX_CATEGORIES) {
                throw new IllegalArgumentException(
                        "At most " + OpenRouterAppAttribution.MAX_CATEGORIES
                                + " categories are allowed per request, got " + categories.size());
            }
            this.appCategories.clear();
            if (categories != null) {
                this.appCategories.addAll(categories);
            }
            return this;
        }

        /**
         * Sets {@code metadata}: up to 16 string key/value pairs (keys at most 64 chars,
         * values at most 512 chars) attached to the generation and returned in
         * generation listings.
         * <p>
         * JSON field: {@code metadata}. Default: unset (the key is not sent).
         * Trap: OpenRouter rejects requests whose metadata exceeds the limits; this
         * builder validates the limits up front and throws an
         * {@link IllegalArgumentException} instead of letting the API fail later.
         *
         * @param keyValues the metadata entries
         * @return This builder instance
         */
        public Builder metadata(Map<String, String> keyValues) {
            validateMetadata(keyValues);
            this.metadata.clear();
            if (keyValues != null) {
                this.metadata.putAll(keyValues);
            }
            return this;
        }

        /**
         * Adds a single {@code metadata} entry (see {@link #metadata(Map)} for the limits).
         *
         * @param key the metadata key (at most 64 chars)
         * @param value the metadata value (at most 512 chars)
         * @return This builder instance
         */
        public Builder addMetadata(String key, String value) {
            validateMetadata(Map.of(key, value));
            if (this.metadata.size() >= METADATA_MAX_ENTRIES) {
                throw new IllegalArgumentException(
                        "At most " + METADATA_MAX_ENTRIES + " metadata entries are allowed");
            }
            this.metadata.put(key, value);
            return this;
        }

        /**
         * Sets {@code user}: a stable identifier of the end user this request belongs to,
         * used by OpenRouter for abuse isolation.
         * <p>
         * JSON field: {@code user}. Default: unset (the key is not sent).
         *
         * @param user the stable per-end-user identifier
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/limits/usage-accounting">Usage accounting</a>
         */
        public Builder user(String user) {
            this.user = user;
            return this;
        }

        /**
         * Sets {@code session_id}: groups related requests into one session. OpenRouter
         * uses it as sticky-routing key to maximise prompt-cache hits.
         * <p>
         * JSON field: {@code session_id}. Default: unset (the key is not sent).
         * Additionally, the {@code x-session-id} header is set to the same value;
         * per the API specification the body field takes precedence when both are present.
         *
         * @param sessionId the session identifier (the API accepts at most 256 chars;
         *        not validated by the builder)
         * @return This builder instance
         */
        public Builder sessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }

        /**
         * Opts in to receiving routing metadata on the response: when {@code true}, the
         * {@code X-OpenRouter-Metadata: enabled} header is sent and the response may
         * carry an {@code openrouter_metadata} object. (The legacy
         * {@code X-OpenRouter-Experimental-Metadata} header remains an accepted alias
         * in the API, but this library always sends the current one.)
         * <p>
         * Header: {@code X-OpenRouter-Metadata}. Default: unset (the header is not sent).
         *
         * @param enabled true to opt in
         * @return This builder instance
         */
        public Builder metadataInResponse(boolean enabled) {
            this.metadataInResponse = enabled;
            return this;
        }

        /**
         * Requests Anthropic beta features for Claude models.
         * <p>
         * Header: {@code x-anthropic-beta}, the values joined with commas. Default:
         * unset. Documented values: {@code "interleaved-thinking-2025-05-14"}
         * (thinking interleaved with regular output) and
         * {@code "structured-outputs-2025-11-13"} (strict tool use).
         * <p>
         * Traps: without {@code structured-outputs-2025-11-13} OpenRouter removes
         * {@code strict: true} from tools on Claude and routes normally, with no
         * error. With it, Claude requires {@code additionalProperties: false} in
         * the schema of a strict tool and answers 400 without it. Values that are
         * not on OpenRouter's allowlist for the serving provider are dropped
         * silently as well. {@link de.entwicklertraining.openrouter4j.OpenRouterToolDefinition}
         * cannot set that key: pass such a tool with
         * {@code tools(ChatFunctionTool.of(json))} and send the request with
         * {@code client.sendRequest(builder.build())}, because {@code execute()}
         * fails on a tool call for a tool without a callback.
         * <p>
         * Each call replaces the earlier value, also one set through
         * {@link #header(String, String)} under the same lower-case name. Calling
         * it without values, or with {@code null}, removes the header.
         *
         * @param features the beta feature names
         * @return this builder
         * @throws IllegalArgumentException if a name is {@code null}, blank or
         *         contains CR or LF
         * @see <a href="https://openrouter.ai/docs/guides/routing/provider-selection">Provider selection</a>
         */
        public Builder anthropicBeta(String... features) {
            if (features == null || features.length == 0) {
                return header(OpenRouterRequest.HEADER_ANTHROPIC_BETA, null);
            }
            for (String feature : features) {
                if (feature == null || feature.isBlank()) {
                    throw new IllegalArgumentException("Beta feature names must not be blank");
                }
            }
            return header(OpenRouterRequest.HEADER_ANTHROPIC_BETA, String.join(",", features));
        }

        /**
         * Sends an arbitrary HTTP header with this request - the escape hatch for
         * headers the library does not type (mirrors the {@code queryParam} /
         * {@code option} hatches). Headers set here are applied after the derived
         * typed headers (app attribution, {@code x-session-id},
         * {@code X-OpenRouter-Metadata}), so a custom header of the same name wins
         * over those. The {@link #responseCache(Boolean)} family shares this header
         * map instead of deriving headers separately, so for the
         * {@code X-OpenRouter-Cache*} names the <em>last</em> builder call wins.
         * <p>
         * Header names and values must not contain CR or LF (header injection) -
         * rejected with {@link IllegalArgumentException}, like a blank name. A
         * {@code null} value removes a previously set header of that name again.
         * A value sent here gets none of the typed methods' validation - e.g. a
         * raw {@code X-OpenRouter-Cache-TTL} is parsed leniently by the API
         * ({@code 60abc} becomes 60, {@code 1.5} becomes 1, unparseable values
         * fall through to the preset or default TTL).
         * <p>
         * The headers ride along every follow-up request of the tool-call loop
         * like the app-attribution headers do.
         *
         * @param name the header name (non-blank, no CR/LF)
         * @param value the header value (no CR/LF), or {@code null} to remove the
         *        header again
         * @return This builder instance
         */
        public Builder header(String name, String value) {
            if (name == null || name.isBlank()) {
                throw new IllegalArgumentException("Header name must not be blank");
            }
            if (name.indexOf('\r') >= 0 || name.indexOf('\n') >= 0) {
                throw new IllegalArgumentException("Header name must not contain CR or LF");
            }
            if (value == null) {
                customHeaders.remove(name);
                return this;
            }
            if (value.indexOf('\r') >= 0 || value.indexOf('\n') >= 0) {
                throw new IllegalArgumentException("Header value must not contain CR or LF");
            }
            customHeaders.put(name, value);
            return this;
        }

        /**
         * Enables or disables OpenRouter-level <b>response caching</b> for this
         * request: identical requests (same API key, model, endpoint type,
         * streaming mode and request body) are then answered from cache with
         * zeroed usage counters and no billing.
         * <p>
         * Header: {@code X-OpenRouter-Cache}. {@code true} enables caching,
         * {@code false} disables it for this request even when a preset enables
         * it, {@code null} (default) sends no header and leaves the decision to
         * the preset (or caching stays off).
         * <p>
         * Traps: the cache key covers the API key, model, endpoint type,
         * streaming mode and a SHA-256 of the request body - the JSON <em>property
         * order</em> is significant (whitespace is not) and omitting an optional
         * field is not the same as sending its default. Cached responses are
         * returned verbatim regardless of stochastic parameters like
         * {@code temperature} - send {@link #responseCacheClear(Boolean)} or a
         * short {@link #responseCacheTtl(Integer)} when you need fresh answers.
         * On a cache HIT the response's {@code id} / {@code created} (and the
         * {@code X-Generation-Id} header) reflect the new cache-hit generation
         * record, not the original. A preset that sets {@code cache_enabled:
         * false} wins over this header - the header cannot override a preset
         * opt-out. Caching is unavailable when account-level zero-data-retention
         * is enforced (per-request {@code zdr(true)} does not affect cache
         * eligibility). Attribution headers are not part of the cache key.
         * <p>
         * Supported endpoints: chat completions (this builder), Responses,
         * Anthropic Messages and Embeddings.
         *
         * @param enabled {@code true} to enable caching, {@code false} to force
         *        caching off for this request, {@code null} to send no header
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/features/response-caching">Response caching</a>
         */
        public Builder responseCache(Boolean enabled) {
            if (enabled == null) {
                customHeaders.remove(HEADER_RESPONSE_CACHE);
            } else {
                customHeaders.put(HEADER_RESPONSE_CACHE, enabled.toString());
            }
            return this;
        }

        /**
         * Forces a cache refresh for this request: the existing cache entry for
         * this request's cache key is deleted, the request goes to the provider
         * and the fresh response is cached again (under this request's TTL).
         * Only this one entry is cleared - not the whole cache. Has no effect
         * unless caching is enabled for the request (via
         * {@link #responseCache(Boolean)} or a preset).
         * <p>
         * Header: {@code X-OpenRouter-Cache-Clear}. {@code true} clears,
         * {@code false} and {@code null} (default) send no header (the API only
         * documents the {@code true} value).
         *
         * @param clear {@code true} to force a cache refresh
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/features/response-caching">Response caching</a>
         */
        public Builder responseCacheClear(Boolean clear) {
            if (Boolean.TRUE.equals(clear)) {
                customHeaders.put(HEADER_RESPONSE_CACHE_CLEAR, "true");
            } else {
                customHeaders.remove(HEADER_RESPONSE_CACHE_CLEAR);
            }
            return this;
        }

        /**
         * Sets the cache lifetime for this request in seconds (1-86400, API
         * default 300). Overrides a preset's {@code cache_ttl_seconds}.
         * <p>
         * Header: {@code X-OpenRouter-Cache-TTL}. The documented range is
         * validated loudly here - the API would instead clamp to
         * {@code [1, 86400]} and parse leniently (see
         * {@link #header(String, String)}); {@code null} sends no header and
         * removes a previously set value again.
         *
         * @param seconds the TTL in seconds (1-86400)
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/features/response-caching">Response caching</a>
         */
        public Builder responseCacheTtl(Integer seconds) {
            if (seconds == null) {
                customHeaders.remove(HEADER_RESPONSE_CACHE_TTL);
                return this;
            }
            if (seconds < 1 || seconds > 86400) {
                throw new IllegalArgumentException(
                        "Cache TTL must be between 1 and 86400 seconds, was " + seconds);
            }
            customHeaders.put(HEADER_RESPONSE_CACHE_TTL, seconds.toString());
            return this;
        }

        /**
         * Sets {@code provider.data_collection}: whether the request may be routed to
         * providers that train on prompts/completions.
         * <p>
         * JSON field: {@code provider.data_collection}. Default: unset (the key is not sent).
         * Documented values: {@code "allow"} and {@code "deny"}; {@code "deny"} restricts
         * routing to providers that do not train on the data - this can reduce the number
         * of eligible endpoints noticeably.
         *
         * @param policy {@code "allow"} or {@code "deny"}
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/routing/provider-selection">Provider selection</a>
         */
        public Builder dataCollection(String policy) {
            this.dataCollection = policy;
            return this;
        }

        /**
         * Replaces {@code provider.ignore}: provider slugs that must not serve the request.
         * <p>
         * JSON field: {@code provider.ignore}. Default: unset (the key is not sent).
         * Passing an empty list removes previously registered slugs and emits nothing.
         *
         * @param slugs provider slugs to skip
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/routing/provider-selection">Provider selection</a>
         */
        public Builder ignoreProviders(String... slugs) {
            return ignoreProviders(Arrays.asList(slugs));
        }

        /**
         * List-based variant of {@link #ignoreProviders(String...)}.
         * Passing an empty list removes previously registered slugs and emits nothing.
         *
         * @param slugs provider slugs to skip
         * @return This builder instance
         */
        public Builder ignoreProviders(List<String> slugs) {
            this.ignoreProviders.clear();
            if (slugs != null) {
                this.ignoreProviders.addAll(slugs);
            }
            return this;
        }

        /**
         * Adds a provider slug to {@code provider.ignore} (see {@link #ignoreProviders(String...)}).
         *
         * @param slug the provider slug to skip
         * @return This builder instance
         */
        public Builder addIgnoreProvider(String slug) {
            this.ignoreProviders.add(slug);
            return this;
        }

        /**
         * Replaces {@code provider.only}: restricts routing to exactly these provider slugs.
         * <p>
         * JSON field: {@code provider.only}. Default: unset (the key is not sent).
         * Trap: unlike the order list ({@link #provider(String...)}), no other provider
         * may serve the request; if none of the listed providers can, the call fails.
         * Passing an empty list removes previously registered slugs and emits nothing.
         *
         * @param slugs the only providers allowed to serve the request
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/routing/provider-selection">Provider selection</a>
         */
        public Builder onlyProviders(String... slugs) {
            return onlyProviders(Arrays.asList(slugs));
        }

        /**
         * List-based variant of {@link #onlyProviders(String...)}.
         * Trap: unlike the order list ({@link #provider(String...)}), no other provider
         * may serve the request; if none of the listed providers can, the call fails.
         * Passing an empty list removes previously registered slugs and emits nothing.
         *
         * @param slugs the only providers allowed to serve the request
         * @return This builder instance
         */
        public Builder onlyProviders(List<String> slugs) {
            this.onlyProviders.clear();
            if (slugs != null) {
                this.onlyProviders.addAll(slugs);
            }
            return this;
        }

        /**
         * Adds a provider slug to {@code provider.only} (see {@link #onlyProviders(String...)}).
         *
         * @param slug a provider slug allowed to serve the request
         * @return This builder instance
         */
        public Builder addOnlyProvider(String slug) {
            this.onlyProviders.add(slug);
            return this;
        }

        /**
         * Sets {@code provider.max_price} caps for prompt and completion tokens. Prices are
         * strings of the token price in USD per million tokens (e.g. {@code "0.5"}).
         * <p>
         * JSON field: {@code provider.max_price}. Default: unset (the key is not sent).
         * The two-argument form leaves {@code image}/{@code audio} caps unset.
         *
         * @param prompt maximum prompt price, or {@code null} to leave it unset
         * @param completion maximum completion price, or {@code null} to leave it unset
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/routing/provider-selection">Provider selection</a>
         */
        public Builder maxPrice(String prompt, String completion) {
            return maxPrice(prompt, completion, null, null);
        }

        /**
         * Sets {@code provider.max_price} caps for all four price categories.
         *
         * @param prompt maximum prompt price, or {@code null} to leave it unset
         * @param completion maximum completion price, or {@code null} to leave it unset
         * @param image maximum image price, or {@code null} to leave it unset
         * @param audio maximum audio price, or {@code null} to leave it unset
         * @return This builder instance
         */
        public Builder maxPrice(String prompt, String completion, String image, String audio) {
            this.maxPricePrompt = prompt;
            this.maxPriceCompletion = completion;
            this.maxPriceImage = image;
            this.maxPriceAudio = audio;
            return this;
        }

        /**
         * Replaces {@code provider.quantizations}: the quantization levels the request may
         * be served with (e.g. {@code int4}, {@code fp8}, {@code fp16}, {@code bf16},
         * {@code fp8_int8}).
         * <p>
         * JSON field: {@code provider.quantizations}. Default: unset (the key is not sent).
         * Passing an empty list removes previously registered levels and emits nothing.
         *
         * @param levels the accepted quantization levels
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/routing/provider-selection">Provider selection</a>
         */
        public Builder quantizations(String... levels) {
            return quantizations(Arrays.asList(levels));
        }

        /**
         * List-based variant of {@link #quantizations(String...)}.
         * Passing an empty list removes previously registered levels and emits nothing.
         *
         * @param levels the accepted quantization levels
         * @return This builder instance
         */
        public Builder quantizations(List<String> levels) {
            this.quantizations.clear();
            if (levels != null) {
                this.quantizations.addAll(levels);
            }
            return this;
        }

        /**
         * Sets {@code provider.sort}: the criterion providers are sorted by when routing.
         * <p>
         * JSON field: {@code provider.sort}. Default: unset (the key is not sent).
         * Documented values: {@code "price"}, {@code "throughput"} and {@code "latency"}.
         *
         * @param criterion one of the documented sort criteria
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/routing/provider-selection">Provider selection</a>
         */
        public Builder sort(String criterion) {
            this.sort = criterion;
            return this;
        }

        /**
         * Sets {@code provider.enforce_distillable_text}: when {@code true}, only endpoints
         * that support distillable text output are eligible.
         * <p>
         * JSON field: {@code provider.enforce_distillable_text}. Default: unset (the key
         * is not sent).
         *
         * @param enforce true to restrict routing to distillable-text endpoints
         * @return This builder instance
         */
        public Builder enforceDistillableText(Boolean enforce) {
            this.enforceDistillableText = enforce;
            return this;
        }

        /**
         * Sets the object form of {@code provider.sort}:
         * {@code {"by": <criterion>, "partition": <partition>}}. The
         * {@code partition} key controls how endpoints are grouped before
         * sorting: {@code "model"} (the API default) groups endpoints by model
         * before sorting, so fallback models remain fallbacks after re-sorting;
         * {@code "none"} sorts all endpoints together regardless of model -
         * the documented way to get "whichever model is fastest right now"
         * behaviour with a {@code models(...)} fallback list.
         * <p>
         * JSON field: {@code provider.sort} (object form). Default: unset (the
         * plain string form from {@link #sort(String)} applies, or nothing).
         * When both forms are set, the object form wins.
         * <p>
         * Trap: the API requires {@code partition} on the object form - a null
         * or blank partition is rejected here, loudly. {@code criterion} itself
         * is not validated: a {@code null} criterion makes the whole object
         * form a silent no-op - no {@code sort} key is emitted at all (even
         * though {@code partition} was set), and the plain string form applies
         * if it was set. Pass a real criterion such as {@code "price"},
         * {@code "throughput"} or {@code "latency"}.
         *
         * @param criterion the sort criterion (e.g. {@code "price"},
         *        {@code "throughput"}, {@code "latency"}; passed through verbatim)
         * @param partition {@code "model"} or {@code "none"}
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/routing/provider-selection">Provider selection</a>
         */
        public Builder sortBy(String criterion, String partition) {
            if (partition == null || partition.isBlank()) {
                throw new IllegalArgumentException(
                        "partition is required on the provider.sort object form (\"model\" or \"none\")");
            }
            this.sortBy = criterion;
            this.sortPartition = partition;
            return this;
        }

        /**
         * Sets {@code provider.preferred_max_latency} in the plain number form:
         * the maximum acceptable median (p50) end-to-end latency in seconds.
         * Endpoints beyond the threshold are still usable but deprioritized -
         * unlike {@code max_price}, this never prevents execution, and with a
         * fallback model list a better-performing fallback may be chosen over
         * the primary model.
         * <p>
         * JSON field: {@code provider.preferred_max_latency}. Default: unset
         * (the key is not sent). The plain number form wins over the percentile
         * cutoffs form ({@link #preferredMaxLatency(OpenRouterPercentileCutoffs)})
         * when both are set.
         *
         * @param seconds maximum median latency in seconds
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/routing/provider-selection">Provider selection</a>
         */
        public Builder preferredMaxLatency(Double seconds) {
            this.preferredMaxLatency = seconds;
            return this;
        }

        /**
         * Sets {@code provider.preferred_max_latency} in the percentile
         * cutoffs form (p50/p75/p90/p99), for routing decisions that must hold
         * beyond the median. See {@link #preferredMaxLatency(Double)} for the
         * deprioritize-not-exclude semantics.
         * <p>
         * JSON field: {@code provider.preferred_max_latency} (object form).
         * Default: unset (the key is not sent). The plain number form wins when
         * both are set. Only percentiles explicitly configured on
         * {@link OpenRouterPercentileCutoffs} are emitted.
         *
         * @param cutoffs the percentile-specific latency cutoffs
         * @return This builder instance
         */
        public Builder preferredMaxLatency(OpenRouterPercentileCutoffs cutoffs) {
            this.preferredMaxLatencyCutoffs = cutoffs;
            return this;
        }

        /**
         * Sets {@code provider.preferred_min_throughput} in the plain number
         * form: the minimum acceptable median (p50) throughput in tokens per
         * second. Endpoints beyond the threshold are still usable but
         * deprioritized - unlike {@code max_price}, this never prevents
         * execution, and with a fallback model list a better-performing
         * fallback may be chosen over the primary model.
         * <p>
         * JSON field: {@code provider.preferred_min_throughput}. Default: unset
         * (the key is not sent). The plain number form wins over the percentile
         * cutoffs form ({@link #preferredMinThroughput(OpenRouterPercentileCutoffs)})
         * when both are set.
         *
         * @param tokensPerSecond minimum median throughput in tokens/s
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/routing/provider-selection">Provider selection</a>
         */
        public Builder preferredMinThroughput(Double tokensPerSecond) {
            this.preferredMinThroughput = tokensPerSecond;
            return this;
        }

        /**
         * Sets {@code provider.preferred_min_throughput} in the percentile
         * cutoffs form (p50/p75/p90/p99). See
         * {@link #preferredMinThroughput(Double)} for the
         * deprioritize-not-exclude semantics.
         * <p>
         * JSON field: {@code provider.preferred_min_throughput} (object form).
         * Default: unset (the key is not sent). The plain number form wins when
         * both are set. Only percentiles explicitly configured on
         * {@link OpenRouterPercentileCutoffs} are emitted.
         *
         * @param cutoffs the percentile-specific throughput cutoffs
         * @return This builder instance
         */
        public Builder preferredMinThroughput(OpenRouterPercentileCutoffs cutoffs) {
            this.preferredMinThroughputCutoffs = cutoffs;
            return this;
        }

        /**
         * Sets {@code provider.zdr}: when {@code true}, routing is restricted to
         * Zero Data Retention endpoints - only providers that do not retain
         * prompts will serve the request. This is a stronger guarantee than
         * {@code dataCollection("deny")} (transient-data routing); the two can be
         * combined.
         * <p>
         * JSON field: {@code provider.zdr}. Default: unset (the key is not sent,
         * routing is not restricted). Like every routing option, setting it
         * triggers the {@code provider} object emission.
         *
         * @param zdr {@code Boolean.TRUE} to restrict routing to ZDR endpoints
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/features/zdr">OpenRouter ZDR routing</a>
         */
        public Builder zdr(Boolean zdr) {
            this.zdr = zdr;
            return this;
        }

        private static String truncateForMessage(String value) {
            return value.length() <= 20 ? value : value.substring(0, 20) + "...";
        }

        /**
         * Replaces the server-side plugins attached to this request ({@code plugins}).
         * <p>
         * JSON field: {@code plugins} (array). Default: unset (the key is not sent).
         * Each plugin is emitted with its discriminator {@code id} plus its
         * configured fields; {@link OpenRouterWebSearchPlugin} is the typed
         * implementation of the {@code web} plugin, {@link OpenRouterPlugin#of(String)}
         * creates a generic escape hatch for every other plugin id.
         * <p>
         * Trap: web search results are delivered to the model as tool calls
         * ({@code server_tool_calls}) executed server-side by OpenRouter. Combining
         * plugins with client-side {@code tools} / {@code tool_choice} means two
         * independent tool-call flows in one request.
         * <p>
         * Passing an empty list removes previously registered plugins and emits nothing.
         *
         * @param plugins the plugins to enable for this request
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/features/plugins">OpenRouter plugins</a>
         */
        public Builder plugins(OpenRouterPlugin... plugins) {
            return plugins(Arrays.asList(plugins));
        }

        /**
         * List-based variant of {@link #plugins(OpenRouterPlugin...)}.
         * Passing an empty list removes previously registered plugins and emits nothing.
         *
         * @param plugins the plugins to enable for this request
         * @return This builder instance
         */
        public Builder plugins(List<OpenRouterPlugin> plugins) {
            this.plugins.clear();
            if (plugins != null) {
                this.plugins.addAll(plugins);
            }
            return this;
        }

        /**
         * Adds a single plugin to the {@code plugins} array
         * (see {@link #plugins(OpenRouterPlugin...)}).
         *
         * @param plugin the plugin to enable for this request
         * @return This builder instance
         */
        public Builder addPlugin(OpenRouterPlugin plugin) {
            this.plugins.add(plugin);
            return this;
        }

        /**
         * Sets the requested output modalities ({@code modalities}).
         * <p>
         * JSON field: {@code modalities} (array of {@code "text"}, {@code "image"},
         * {@code "audio"}). Default: unset (the key is not sent; the provider's
         * default - text only - applies).
         * <p>
         * Trap: multimodal-output models (e.g. image-generating Gemini models) do
         * not produce images unless {@code "image"} is requested here; combine with
         * {@link #imageConfig(OpenRouterImageConfig)} for image count, aspect ratio
         * or resolution. Not every provider supports non-text output - pair with
         * {@link #requireParameters(boolean)} where it matters.
         * <p>
         * Passing an empty list removes previously registered modalities and emits nothing.
         *
         * @param modalities the output modalities to request
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/overview/multimodal/image-generation">Image generation</a>
         */
        public Builder modalities(String... modalities) {
            return modalities(Arrays.asList(modalities));
        }

        /**
         * List-based variant of {@link #modalities(String...)}.
         * Passing an empty list removes previously registered modalities and emits nothing.
         *
         * @param modalities the output modalities to request
         * @return This builder instance
         */
        public Builder modalities(List<String> modalities) {
            this.modalities.clear();
            if (modalities != null) {
                this.modalities.addAll(modalities);
            }
            return this;
        }

        /**
         * Adds a single output modality to {@code modalities}
         * (see {@link #modalities(String...)}).
         *
         * @param modality one of {@code "text"}, {@code "image"}, {@code "audio"}
         * @return This builder instance
         */
        public Builder addModality(String modality) {
            this.modalities.add(modality);
            return this;
        }

        /**
         * Sets the provider-specific image generation configuration
         * ({@code image_config}): image count, aspect ratio, resolution and similar
         * provider-specific options.
         * <p>
         * JSON field: {@code image_config}. Default: unset (the key is not sent).
         * <p>
         * Trap: the key is only meaningful for multimodal-output models and must be
         * combined with {@link #modalities(String...)} containing {@code "image"} -
         * without that, providers ignore it.
         *
         * @param config the image generation configuration
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/overview/multimodal/image-generation">Image generation</a>
         */
        public Builder imageConfig(OpenRouterImageConfig config) {
            this.imageConfig = config;
            return this;
        }

        /**
         * Sets {@code deferred_tools}: opts the conversation into OpenRouter's
         * versioned router-level deferred-tool protocol - the router withholds
         * the deferred tools from the model, serves their discovery with its
         * own search and call wrappers on any model, keeps the provider-facing
         * tool list stable and replays assistant reasoning unchanged on
         * continuation turns.
         * <p>
         * JSON field: {@code deferred_tools}. Default: unset (the key is not
         * sent). {@code null} unsets a previously set control object again.
         * Build the value with {@link OpenRouterDeferredToolsControl#builder()}
         * (required: {@code protocol("v1")}, {@code profile}, {@code
         * validation("runtime")} and a {@link OpenRouterDeferredToolsSearchStrategy}
         * search).
         * <p>
         * Traps: the tool-call loop carries the control object into every
         * follow-up turn; the Batch API rejects {@code deferred_tools}; a
         * conversation cannot be enabled partway once earlier assistant
         * messages carry tool calls; the portable profile needs the catalog
         * byte-stable across turns; {@code openrouter:tool_search} in
         * {@code tools} is not accepted here - this protocol is its
         * replacement on Chat Completions. The full trap list lives on
         * {@link OpenRouterDeferredToolsControl}.
         *
         * @param deferredTools the control object, or {@code null} to unset
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/features/server-tools/tool-search">Server tools: tool search</a>
         */
        public Builder deferredTools(OpenRouterDeferredToolsControl deferredTools) {
            this.deferredTools = deferredTools;
            return this;
        }

        /**
         * Sets {@code service_tier}: pins the request to a capacity tier, the explicit
         * counterpart to the {@code :nitro}/{@code :floor} model variants.
         * <p>
         * JSON field: {@code service_tier}. Default: unset (the key is not sent).
         * Accepted values: {@code "auto"}, {@code "default"}, {@code "fast"} (alias for
         * {@code "priority"}), {@code "flex"}, {@code "priority"}, {@code "scale"}.
         * Per the API semantics, {@code "flex"} never falls back to default-tier
         * endpoints, and {@code "priority"} is tried first. The tier actually used is
         * echoed back in the top-level {@code service_tier} response field
         * (see {@code OpenRouterChatCompletionResponse#serviceTier()}).
         *
         * @param tier one of {@code "auto"}, {@code "default"}, {@code "fast"},
         *             {@code "flex"}, {@code "priority"}, {@code "scale"}
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/features/service-tiers">Service tiers</a>
         */
        public Builder serviceTier(String tier) {
            this.serviceTier = tier;
            return this;
        }

        /**
         * Sets {@code prediction} (predicted outputs): static content the model can
         * largely reuse, reducing latency when much of the response is known in
         * advance - e.g. regenerating an existing file or template with small edits.
         * <p>
         * JSON field: {@code prediction} as {@code {"type":"content","content":<string>}}.
         * Default: unset (the key is not sent). The parts form
         * ({@link #predictionParts(List)}) emits the same key as an array of text parts;
         * when both are set the string form wins.
         * <p>
         * Trap: only supported models profit from a prediction - on others the API may
         * reject or ignore it. How much of the prediction was actually used is reported
         * in {@code usage.completion_tokens_details} as
         * {@code accepted_prediction_tokens}/{@code rejected_prediction_tokens}
         * (see {@code OpenRouterChatCompletionResponse#acceptedPredictionTokens()}).
         *
         * @param content the predicted output content as a single string
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/api_reference/parameters">API parameters</a>
         */
        public Builder prediction(String content) {
            this.predictionContent = content;
            return this;
        }

        /**
         * Sets {@code prediction} in its text-parts form
         * ({@code {"type":"content","content":[{"type":"text","text":...}, ...]}}) -
         * the array alternative to the single-string form
         * ({@link #prediction(String)}). Default: unset (the key is not sent).
         * The string form wins when both are set. Passing an empty list removes
         * previously registered parts and emits nothing.
         *
         * @param parts the predicted output as text parts
         * @return This builder instance
         */
        public Builder predictionParts(List<String> parts) {
            this.predictionParts.clear();
            if (parts != null) {
                this.predictionParts.addAll(parts);
            }
            return this;
        }

        /**
         * Varargs convenience overload of {@link #predictionParts(List)}.
         *
         * @param parts the predicted output as text parts
         * @return This builder instance
         */
        public Builder predictionParts(String... parts) {
            return predictionParts(Arrays.asList(parts));
        }

        /**
         * Enables automatic prompt caching via request-root {@code cache_control}
         * ({@code {"type":"ephemeral"}}): OpenRouter applies the cache breakpoint to
         * the last cacheable block and advances it as the conversation grows.
         * Supported by Anthropic, Google Vertex, Azure and Amazon Bedrock.
         * <p>
         * JSON field: {@code cache_control}. Default: unset (the key is not sent).
         * The TTL defaults to {@code "5m"}; use {@link #cacheControl(String)} for a
         * longer window.
         *
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/best-practices/prompt-caching">Prompt caching</a>
         */
        public Builder cacheControl() {
            this.cacheControlType = "ephemeral";
            this.cacheControlTtl = null;
            return this;
        }

        /**
         * Enables automatic prompt caching via request-root {@code cache_control}
         * with an explicit TTL
         * ({@code {"type":"ephemeral","ttl":<ttl>}}).
         * <p>
         * JSON field: {@code cache_control}. Default: unset (the key is not sent).
         * Documented TTL values: {@code "5m"} (the default) and {@code "1h"}.
         *
         * @param ttl the cache time-to-live, e.g. {@code "1h"}
         * @return This builder instance
         * @see #cacheControl()
         */
        public Builder cacheControl(String ttl) {
            this.cacheControlType = "ephemeral";
            this.cacheControlTtl = ttl;
            return this;
        }

        /**
         * Sets {@code prompt_cache_key}: a sticky-routing key that routes related
         * requests to the same provider to maximise prompt-cache hits.
         * <p>
         * JSON field: {@code prompt_cache_key}. Default: unset (the key is not sent).
         * Precedence: per the docs, {@code prompt_cache_key} is only used as the
         * sticky-routing key when neither {@code session_id} nor the
         * {@code x-session-id} header is set - {@link #sessionId(String)} wins.
         *
         * @param key the sticky-routing key for prompt-cache hits
         * @return This builder instance
         * @see #sessionId(String)
         */
        public Builder promptCacheKey(String key) {
            this.promptCacheKey = key;
            return this;
        }

        /**
         * Sets {@code prompt_cache_options} with an explicit mode
         * ({@code {"mode":<mode>}}). Documented mode: {@code "explicit"} - disables
         * OpenAI-managed breakpoints so only blocks marked with
         * {@code prompt_cache_breakpoint} participate in caching
         * (OpenAI GPT-5.6+).
         * <p>
         * JSON field: {@code prompt_cache_options}. Default: unset (the key is not sent).
         *
         * @param mode the caching mode, e.g. {@code "explicit"}
         * @return This builder instance
         * @see #promptCacheOptions(String, String)
         */
        public Builder promptCacheOptions(String mode) {
            this.promptCacheOptionsMode = mode;
            this.promptCacheOptionsTtl = null;
            return this;
        }

        /**
         * Sets {@code prompt_cache_options} with an explicit mode and TTL
         * ({@code {"mode":<mode>,"ttl":<ttl>}}) - see
         * {@link #promptCacheOptions(String)} for the mode semantics.
         *
         * @param mode the caching mode, e.g. {@code "explicit"}
         * @param ttl the cache time-to-live, e.g. {@code "30m"}
         * @return This builder instance
         */
        public Builder promptCacheOptions(String mode, String ttl) {
            this.promptCacheOptionsMode = mode;
            this.promptCacheOptionsTtl = ttl;
            return this;
        }

        /**
         * Sets {@code debug.echo_upstream_body}: when {@code true}, OpenRouter
         * emits a debug chunk at the start of the stream containing the
         * transformed upstream request body - exactly what OpenRouter sent to
         * the provider after applying its own request transformations. Invaluable
         * when debugging provider-specific silent parameter drops (e.g. a
         * {@code responseSchema} that is dropped without an error).
         * <p>
         * JSON field: {@code debug.echo_upstream_body}. Default: unset (the key
         * is not sent).
         * <p>
         * Trap: this option is streaming-only - the key is still sent on the
         * wire when set, but without {@link #stream(boolean) stream(true)}
         * OpenRouter ignores it. Per the API docs it also applies to the
         * Responses API.
         *
         * @param echo true to echo the transformed upstream request body
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/api_reference/errors-and-debugging">Errors and debugging</a>
         */
        public Builder debugEchoUpstreamBody(Boolean echo) {
            this.debugEchoUpstreamBody = echo;
            return this;
        }

        /**
         * Sets the {@code trace} request object: metadata for observability and
         * tracing, forwarded by OpenRouter to configured broadcast destinations
         * (Langfuse, Datadog, Weave, ...). The schema names five keys with
         * special handling - {@code trace_id}, {@code trace_name},
         * {@code span_name}, {@code generation_name}, {@code parent_span_id}
         * (grouping, root trace display name, span naming, per-generation naming
         * and span linking) - plus arbitrary additional properties passed
         * through as custom metadata; configure both on
         * {@link OpenRouterTraceConfig}. This is a separate mechanism from the
         * {@code metadata} request field added in 1.5.0.
         * <p>
         * JSON field: {@code trace}. Default: unset (the key is not sent).
         *
         * @param trace the trace configuration, or {@code null} to unset
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/features/broadcast">Broadcast</a>
         */
        public Builder trace(OpenRouterTraceConfig trace) {
            this.trace = trace;
            return this;
        }

        private static void validateMetadata(Map<String, String> keyValues) {
            if (keyValues == null) {
                return;
            }
            if (keyValues.size() > METADATA_MAX_ENTRIES) {
                throw new IllegalArgumentException(
                        "At most " + METADATA_MAX_ENTRIES + " metadata entries are allowed, got "
                                + keyValues.size());
            }
            for (Map.Entry<String, String> e : keyValues.entrySet()) {
                if (e.getKey() != null && e.getKey().length() > METADATA_MAX_KEY_LENGTH) {
                    throw new IllegalArgumentException(
                            "Metadata key '" + truncateForMessage(e.getKey()) + "' exceeds "
                                    + METADATA_MAX_KEY_LENGTH + " characters");
                }
                if (e.getValue() != null && e.getValue().length() > METADATA_MAX_VALUE_LENGTH) {
                    throw new IllegalArgumentException(
                            "Metadata value of key '" + truncateForMessage(e.getKey()) + "' exceeds "
                                    + METADATA_MAX_VALUE_LENGTH + " characters");
                }
            }
        }

        /**
         * Enables or disables streaming for this request.
         * When enabled, partial message deltas will be sent as server-sent events.
         *
         * @param enableStream true to enable streaming, false to disable
         * @return This builder instance
         */
        public Builder stream(boolean enableStream) {
            this.streamEnabled = enableStream;
            return this;
        }

        /**
         * Adds typed messages to the conversation, in the order of the calls and together with those of
         * {@link #addMessage(String, String)}.
         *
         * @param values the messages, {@code null} is ignored
         * @return This builder instance
         */
        public Builder messages(List<ChatMessages> values) {
            if (values != null) {
                values.forEach(message -> messages.add((JSONObject) message.raw()));
            }
            return this;
        }

        /**
         * Sets any body field, for options newer than this library. {@code model} replaces the preset model and
         * {@code messages} joins the messages added so far, like the methods of the same names.
         */
        @Override
        public Builder set(String field, Object value) {
            if (field.equals("model") && value instanceof String name) {
                return model(name);
            }
            JSONObject plain = new JSONObject();
            Json.put(plain, field, value);
            if (field.equals("messages") && plain.opt(field) instanceof JSONArray list) {
                for (int i = 0; i < list.length(); i++) {
                    messages.add(list.getJSONObject(i));
                }
                return this;
            }
            return super.set(field, value);
        }

        /** See {@link #messages(List)}. */
        @Override
        public Builder messages(ChatMessages... values) {
            return messages(Arrays.asList(values));
        }

        /**
         * Streams the answer to a handler, which is told exactly once that the stream is complete. A
         * {@link StreamingToolCallHandler} is passed on unchanged, because the tool-call loop talks to it directly.
         *
         * @param handler receives the text as it arrives
         * @return This builder instance
         */
        @Override
        public Builder stream(StreamingResponseHandler<?> handler) {
            return super.stream(handler instanceof StreamingToolCallHandler ? handler : OnceCompleteHandler.of(handler));
        }

        void setRawJsonStreaming(StreamingResponseHandler<String> handler) {
            SSEStreamProcessor<String> rawProcessor = new SSEStreamProcessor<>(
                    String.class, SSEStreamProcessor.CommonExtractors.RAW_JSON
            );
            this.streamingInfo = StreamingInfo.builder()
                    .format(StreamingFormat.SERVER_SENT_EVENTS)
                    .handler(handler)
                    .customProcessor(rawProcessor)
                    .build();
        }

        /**
         * Sets provider preference order (OpenRouter-specific).
         * Example: provider("deepseek", "deepinfra")
         */
        public Builder provider(String... providerNames) {
            this.providers.clear();
            this.providers.addAll(Arrays.asList(providerNames));
            return this;
        }

        /**
         * Sets provider.require_parameters (OpenRouter-specific).
         * <p>
         * When {@code true}, OpenRouter only routes the request to endpoints that support
         * ALL parameters of the request (e.g. structured outputs via response_format,
         * tools, ...). This matters because by default OpenRouter silently ignores
         * unsupported parameters: with a responseSchema set, the request may be routed
         * to an endpoint without structured_outputs support and the schema is then
         * dropped without any error - the model answers with free-form text instead.
         * <p>
         * Note: if no endpoint of the model supports all requested parameters,
         * OpenRouter responds with HTTP 404 ("No endpoints found that can handle the
         * requested parameters") instead of silently degrading.
         *
         * @param require true to restrict routing to fully compatible endpoints
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/routing/provider-selection">Provider selection</a>
         */
        public Builder requireParameters(boolean require) {
            this.requireParameters = require;
            return this;
        }

        /**
         * Sets provider.allow_fallbacks (OpenRouter-specific).
         * <p>
         * By default ({@code true}), OpenRouter may fall back to other providers when
         * the preferred providers (see {@link #provider(String...)}) are unavailable or
         * fail. Set to {@code false} to pin the request strictly to the providers given
         * in the order list - if none of them can serve the request, OpenRouter returns
         * an error instead of routing elsewhere.
         *
         * @param allow false to disable fallbacks to providers outside the order list
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/routing/provider-selection">Provider selection</a>
         */
        public Builder allowFallbacks(boolean allow) {
            this.allowFallbacks = allow;
            return this;
        }

        /**
         * Adds an image via external URL. Validates supported file extensions.
         * OpenRouter supports multimodal inputs similar to OpenAI.
         */
        public Builder addImageByUrl(String url) {
            return addImageByUrl(url, null);
        }

        /**
         * Adds an image via external URL with an explicit resolution tier
         * ({@code detail}), telling the vision model which fidelity to use when
         * processing the image.
         * <p>
         * JSON field: {@code content[].image_url.detail}. Default: unset (the
         * key is not sent and the provider default applies). The {@code original}
         * tier is an OpenRouter extension not present in the OpenAI Chat
         * Completions spec - it is downgraded to {@code high} on providers
         * without an original-resolution tier.
         *
         * @param url the image URL (supported extensions: jpg, jpeg, png, webp, heic, heif)
         * @param detail the resolution tier, or {@code null} to leave it unset
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/overview/multimodal/image-understanding">Image understanding</a>
         */
        public Builder addImageByUrl(String url, OpenRouterImageDetail detail) {
            Objects.requireNonNull(url, "url must not be null");

            String fileExt = extractExtension(url).toLowerCase(Locale.ROOT);
            if (!ALLOWED_EXTENSIONS.contains(fileExt)) {
                throw new IllegalArgumentException(
                        "Unsupported file extension: " + fileExt + ". Allowed: " + ALLOWED_EXTENSIONS
                );
            }

            // For OpenRouter, we can use the image URL directly in content array
            JSONObject msg = new JSONObject();
            msg.put("role", "user");

            JSONArray contentArr = new JSONArray();
            JSONObject imageContent = new JSONObject();
            imageContent.put("type", "image_url");
            JSONObject imageUrl = new JSONObject();
            imageUrl.put("url", url);
            if (detail != null) {
                imageUrl.put("detail", detail.wireName());
            }
            imageContent.put("image_url", imageUrl);
            contentArr.put(imageContent);

            msg.put("content", contentArr);
            messages.add(msg);

            return this;
        }

        /**
         * Reads a local image file, base64-encodes it, and adds it as a user message.
         */
        public Builder addImageByBase64(Path filePath) {
            return addImageByBase64(filePath, null);
        }

        /**
         * Reads a local image file, base64-encodes it, and adds it as a user
         * message with an explicit resolution tier ({@code detail}) - the
         * base64 variant of {@link #addImageByUrl(String, OpenRouterImageDetail)}.
         * <p>
         * JSON field: {@code content[].image_url.detail}. Default: unset (the
         * key is not sent and the provider default applies). The {@code original}
         * tier is an OpenRouter extension not present in the OpenAI Chat
         * Completions spec - it is downgraded to {@code high} on providers
         * without an original-resolution tier.
         *
         * @param filePath the local image file (supported extensions: jpg, jpeg, png, webp, heic, heif)
         * @param detail the resolution tier, or {@code null} to leave it unset
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/overview/multimodal/image-understanding">Image understanding</a>
         */
        public Builder addImageByBase64(Path filePath, OpenRouterImageDetail detail) {
            Objects.requireNonNull(filePath, "filePath must not be null");

            String fileName = filePath.getFileName().toString().toLowerCase(Locale.ROOT);
            String ext = extractExtension(fileName);
            if (!ALLOWED_EXTENSIONS.contains(ext)) {
                throw new IllegalArgumentException(
                        "Unsupported file extension: " + ext + ". Allowed: " + ALLOWED_EXTENSIONS
                );
            }

            String mimeType = extensionToMime(ext);

            byte[] fileBytes;
            try {
                fileBytes = Files.readAllBytes(filePath);
            } catch (IOException e) {
                throw new RuntimeException("Failed to read file: " + filePath + " => " + e.getMessage(), e);
            }
            String base64Data = Base64.getEncoder().encodeToString(fileBytes);

            // Create message with base64 image
            JSONObject msg = new JSONObject();
            msg.put("role", "user");

            JSONArray contentArr = new JSONArray();
            JSONObject imageContent = new JSONObject();
            imageContent.put("type", "image_url");
            JSONObject imageUrl = new JSONObject();
            imageUrl.put("url", "data:" + mimeType + ";base64," + base64Data);
            if (detail != null) {
                imageUrl.put("detail", detail.wireName());
            }
            imageContent.put("image_url", imageUrl);
            contentArr.put(imageContent);

            msg.put("content", contentArr);
            messages.add(msg);

            return this;
        }

        /**
         * Adds a {@code file} content part carrying a document (typically a PDF)
         * to a user message - the document-understanding input for vision-capable
         * models.
         * <p>
         * Emitted as {@code {"type":"file","file":{"file_data":...[,"filename":...]}}}
         * on a user message; {@code file_data} is either an external URL or a
         * base64 data URL. The {@code filename} key is only emitted when non-null
         * and helps the model name and ground the document.
         * <p>
         * Trap: document understanding is model-dependent - route to a model that
         * supports file inputs, otherwise the part is ignored or the request is
         * rejected by the provider.
         *
         * @param fileData the document URL or base64 data URL (e.g. {@code data:application/pdf;base64,...})
         * @param filename the display filename, or {@code null} to omit the key
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/overview/multimodal/pdfs">PDFs</a>
         */
        public Builder addFileByUrl(String fileData, String filename) {
            Objects.requireNonNull(fileData, "fileData must not be null");

            JSONObject msg = new JSONObject();
            msg.put("role", "user");

            JSONArray contentArr = new JSONArray();
            JSONObject fileContent = new JSONObject();
            fileContent.put("type", "file");
            JSONObject file = new JSONObject();
            file.put("file_data", fileData);
            if (filename != null) {
                file.put("filename", filename);
            }
            fileContent.put("file", file);
            contentArr.put(fileContent);

            msg.put("content", contentArr);
            messages.add(msg);
            return this;
        }

        /**
         * Adds a {@code file} content part referencing a previously uploaded file
         * by its {@code file_id} (OpenRouter Files API upload flow) - see
         * {@link #addFileByUrl(String, String)} for the URL/data-URL variant.
         * <p>
         * Emitted as {@code {"type":"file","file":{"file_id":...[,"filename":...]}}}.
         * The {@code filename} key is only emitted when non-null.
         * <p>
         * Trap: like every file input, document understanding is model-dependent -
         * route to a model that supports file inputs.
         *
         * @param fileId the id returned by the OpenRouter Files API upload
         * @param filename the display filename, or {@code null} to omit the key
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/features/files-api">Files API</a>
         */
        public Builder addFileById(String fileId, String filename) {
            Objects.requireNonNull(fileId, "fileId must not be null");

            JSONObject msg = new JSONObject();
            msg.put("role", "user");

            JSONArray contentArr = new JSONArray();
            JSONObject fileContent = new JSONObject();
            fileContent.put("type", "file");
            JSONObject file = new JSONObject();
            file.put("file_id", fileId);
            if (filename != null) {
                file.put("filename", filename);
            }
            fileContent.put("file", file);
            contentArr.put(fileContent);

            msg.put("content", contentArr);
            messages.add(msg);
            return this;
        }

        /**
         * Adds an {@code input_audio} content part carrying base64-encoded audio
         * - the audio-understanding input for audio-capable models.
         * <p>
         * Emitted as {@code {"type":"input_audio","input_audio":{"data":...,"format":...}}}
         * on a user message. Supported formats per the API schema: {@code wav},
         * {@code mp3}, {@code flac}, {@code m4a}, {@code ogg}, {@code aiff},
         * {@code aac}, {@code pcm16}, {@code pcm24} - anything else is rejected
         * loudly here instead of by the API.
         *
         * @param base64Data the base64-encoded audio data (without the data-URL prefix)
         * @param format one of {@code wav}, {@code mp3}, {@code flac}, {@code m4a},
         *               {@code ogg}, {@code aiff}, {@code aac}, {@code pcm16}, {@code pcm24}
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/overview/multimodal/audio">Audio</a>
         */
        public Builder addAudioByBase64(String base64Data, String format) {
            Objects.requireNonNull(base64Data, "base64Data must not be null");
            if (!AUDIO_FORMATS.contains(format == null ? "" : format.toLowerCase(Locale.ROOT))) {
                throw new IllegalArgumentException(
                        "Unsupported audio format: " + format + ". Allowed: " + AUDIO_FORMATS
                );
            }

            JSONObject msg = new JSONObject();
            msg.put("role", "user");

            JSONArray contentArr = new JSONArray();
            JSONObject audioContent = new JSONObject();
            audioContent.put("type", "input_audio");
            JSONObject inputAudio = new JSONObject();
            inputAudio.put("data", base64Data);
            inputAudio.put("format", format.toLowerCase(Locale.ROOT));
            audioContent.put("input_audio", inputAudio);
            contentArr.put(audioContent);

            msg.put("content", contentArr);
            messages.add(msg);
            return this;
        }

        /**
         * Reads a local audio file, base64-encodes it, and adds it as an
         * {@code input_audio} content part - the Path variant of
         * {@link #addAudioByBase64(String, String)}.
         *
         * @param filePath the local audio file
         * @param format one of {@code wav}, {@code mp3}, {@code flac}, {@code m4a},
         *               {@code ogg}, {@code aiff}, {@code aac}, {@code pcm16}, {@code pcm24}
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/overview/multimodal/audio">Audio</a>
         */
        public Builder addAudioByBase64(Path filePath, String format) {
            Objects.requireNonNull(filePath, "filePath must not be null");

            byte[] fileBytes;
            try {
                fileBytes = Files.readAllBytes(filePath);
            } catch (IOException e) {
                throw new RuntimeException("Failed to read file: " + filePath + " => " + e.getMessage(), e);
            }
            return addAudioByBase64(Base64.getEncoder().encodeToString(fileBytes), format);
        }

        /**
         * Adds a {@code video_url} content part carrying a video - the
         * video-understanding input for video-capable models.
         * <p>
         * Emitted as {@code {"type":"video_url","video_url":{"url":...}}} on a
         * user message; {@code url} is either an external URL or a base64 data
         * URL. No {@code processing} key is sent (provider default) - see
         * {@link #addVideoByUrl(String, OpenRouterVideoProcessing)} to set one.
         * The legacy {@code input_video} variant has no typed helper - use
         * the verbatim escape hatch {@link #addContentPart(JSONObject)} for it.
         *
         * @param url the video URL or data URL
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/overview/multimodal/videos">Videos</a>
         */
        public Builder addVideoByUrl(String url) {
            return addVideoByUrl(url, null);
        }

        /**
         * Adds a {@code video_url} content part carrying a video, with an
         * explicit {@code processing} mode.
         * <p>
         * Emitted as {@code {"type":"video_url","video_url":{"url":...[,"processing":...]}}}
         * on a user message; {@code processing} is emitted only when non-null.
         * {@link OpenRouterVideoProcessing#AGENTIC} enables agentic video
         * processing; {@link OpenRouterVideoProcessing#STATIC} forces
         * fixed-rate frame sampling on providers that support it (currently
         * Google Gemini). Trap: the mode is provider-dependent - a provider
         * without the requested behaviour may ignore it or reject the request;
         * the same field exists on the legacy {@code input_video} variant,
         * which has no typed helper (use {@link #addContentPart(JSONObject)}).
         *
         * @param url the video URL or data URL
         * @param processing the processing mode, or {@code null} for the provider default
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/guides/overview/multimodal/videos">Videos</a>
         */
        public Builder addVideoByUrl(String url, OpenRouterVideoProcessing processing) {
            Objects.requireNonNull(url, "url must not be null");

            JSONObject msg = new JSONObject();
            msg.put("role", "user");

            JSONArray contentArr = new JSONArray();
            JSONObject videoContent = new JSONObject();
            videoContent.put("type", "video_url");
            JSONObject videoUrl = new JSONObject();
            videoUrl.put("url", url);
            if (processing != null) {
                videoUrl.put("processing", processing.wireName());
            }
            videoContent.put("video_url", videoUrl);
            contentArr.put(videoContent);

            msg.put("content", contentArr);
            messages.add(msg);
            return this;
        }

        /**
         * Adds a user message carrying one <b>verbatim content part</b> - the
         * escape hatch for content-part types the library has no typed helper for
         * (for example the legacy {@code input_video} variant or a type OpenRouter
         * adds later). The given object is emitted exactly as provided inside the
         * {@code content} array of a user message.
         *
         * @param contentPart the content part object (should carry a {@code type}
         *                    key, as every schema-defined content part does)
         * @return This builder instance
         * @see <a href="https://openrouter.ai/docs/api/api-reference/chat/create-a-chat-completion">ChatContentItems</a>
         */
        public Builder addContentPart(JSONObject contentPart) {
            Objects.requireNonNull(contentPart, "contentPart must not be null");

            JSONObject msg = new JSONObject();
            msg.put("role", "user");
            JSONArray contentArr = new JSONArray();
            contentArr.put(contentPart);
            msg.put("content", contentArr);
            messages.add(msg);
            return this;
        }

        private static String extractExtension(String path) {
            int dotIdx = path.lastIndexOf('.');
            if (dotIdx < 0) {
                return "";
            }
            String raw = path.substring(dotIdx + 1).toLowerCase(Locale.ROOT);
            // strip query params if any
            int qMark = raw.indexOf('?');
            return (qMark >= 0) ? raw.substring(0, qMark) : raw;
        }

        private static String extensionToMime(String ext) {
            return switch (ext) {
                case "jpg", "jpeg" -> "image/jpeg";
                case "png" -> "image/png";
                case "webp" -> "image/webp";
                case "heic" -> "image/heic";
                case "heif" -> "image/heif";
                default -> throw new IllegalArgumentException("Unsupported extension (mime lookup) " + ext);
            };
        }

        public OpenRouterChatCompletionRequest build() {
            // If streaming is enabled via api-base StreamingInfo, also set the stream flag
            boolean shouldStream = streamEnabled || (getStreamingInfo() != null && getStreamingInfo().isEnabled());

            OpenRouterChatCompletionRequest request = new OpenRouterChatCompletionRequest(
                    this,
                    client,
                    model,
                    presetSlug,
                    temperature,
                    topK,
                    topP,
                    maxTokens,
                    maxCompletionTokens,
                    List.copyOf(stopSequences),
                    List.copyOf(messages),
                    List.copyOf(tools),
                    toolChoice,
                    toolChoiceFunction,
                    toolChoiceServerTool,
                    parallelToolCalls,
                    responseSchema,
                    responseMimeType,
                    responseGrammar,
                    responsePython,
                    responseSchemaName,
                    responseSchemaStrict,
                    responseSchemaDescription,
                    serverTools.isEmpty() ? null : List.copyOf(serverTools),
                    stopServerToolsWhen.isEmpty() ? null : List.copyOf(stopServerToolsWhen),
                    List.copyOf(providers),
                    requireParameters,
                    allowFallbacks,
                    reasoningEffort,
                    reasoningMaxTokens,
                    reasoningExclude,
                    reasoningEnabled,
                    frequencyPenalty,
                    presencePenalty,
                    repetitionPenalty,
                    seed,
                    minP,
                    topA,
                    logitBias.isEmpty() ? null : Map.copyOf(logitBias),
                    logprobs,
                    topLogprobs,
                    models.isEmpty() ? null : List.copyOf(models),
                    httpReferer,
                    appTitle,
                    appCategories.isEmpty() ? null : List.copyOf(appCategories),
                    metadata.isEmpty() ? null : Map.copyOf(metadata),
                    user,
                    sessionId,
                    metadataInResponse,
                    dataCollection,
                    ignoreProviders.isEmpty() ? null : List.copyOf(ignoreProviders),
                    onlyProviders.isEmpty() ? null : List.copyOf(onlyProviders),
                    maxPricePrompt,
                    maxPriceCompletion,
                    maxPriceImage,
                    maxPriceAudio,
                    quantizations.isEmpty() ? null : List.copyOf(quantizations),
                    sort,
                    enforceDistillableText,
                    plugins.isEmpty() ? null : List.copyOf(plugins),
                    modalities.isEmpty() ? null : List.copyOf(modalities),
                    imageConfig,
                    serviceTier,
                    predictionContent,
                    predictionParts.isEmpty() ? null : List.copyOf(predictionParts),
                    cacheControlType,
                    cacheControlTtl,
                    promptCacheKey,
                    promptCacheOptionsMode,
                    promptCacheOptionsTtl,
                    reasoningSummary,
                    debugEchoUpstreamBody,
                    trace,
                    sortBy,
                    sortPartition,
                    preferredMaxLatency,
                    preferredMaxLatencyCutoffs,
                    preferredMinThroughput,
                    preferredMinThroughputCutoffs,
                    zdr,
                    shouldStream,
                    deferredTools
            );
            applyHeaders(request);
            if (!specFields.isEmpty()) {
                request.getBody(); // reports values that were set twice
            }
            return request;
        }

        /**
         * Applies the derived HTTP headers to a freshly built request:
         * app attribution (per-request values win over the client-level default),
         * {@code x-session-id} when a session identifier is configured, the
         * opt-in {@code X-OpenRouter-Metadata} header, and finally the verbatim
         * {@link #header(String, String)} headers (which win on name conflicts).
         */
        private void applyHeaders(OpenRouterChatCompletionRequest request) {
            OpenRouterAppAttribution clientAttribution =
                    client != null ? client.appAttribution() : null;

            String referer = httpReferer != null ? httpReferer
                    : clientAttribution != null ? clientAttribution.httpReferer() : null;
            if (referer != null) {
                request.setHeader(HEADER_HTTP_REFERER, referer);
            }

            String title = appTitle != null ? appTitle
                    : clientAttribution != null ? clientAttribution.appTitle() : null;
            if (title != null) {
                request.setHeader(HEADER_APP_TITLE, title);
            }

            List<String> categories = !appCategories.isEmpty() ? appCategories
                    : clientAttribution != null ? clientAttribution.categories() : List.of();
            if (!categories.isEmpty()) {
                request.setHeader(HEADER_APP_CATEGORIES, String.join(",", categories));
            }

            if (clientAttribution != null && clientAttribution.hidden()) {
                request.setHeader(OpenRouterRequest.HEADER_APP_VISIBILITY, "hidden");
            }

            if (sessionId != null) {
                request.setHeader(HEADER_SESSION_ID, sessionId);
            }

            if (Boolean.TRUE.equals(metadataInResponse)) {
                request.setHeader(HEADER_METADATA, "enabled");
            }

            for (Map.Entry<String, String> header : customHeaders.entrySet()) {
                request.setHeader(header.getKey(), header.getValue());
            }
        }

        @Override
        public OpenRouterChatCompletionResponse execute() {
            OpenRouterChatCompletionRequest req = build();
            var handler = new OpenRouterChatCompletionCallHandler(client);
            if (!req.tools().isEmpty() && req.isStreamingEnabled()) {
                return joined(handler.handleStreamingRequest(req, extractStreamingHandler(), false));
            }
            return handler.handleRequest(req, false);
        }

        @Override
        public OpenRouterChatCompletionResponse executeWithExponentialBackoff() {
            OpenRouterChatCompletionRequest req = build();
            var handler = new OpenRouterChatCompletionCallHandler(client);
            if (!req.tools().isEmpty() && req.isStreamingEnabled()) {
                return joined(handler.handleStreamingRequest(req, extractStreamingHandler(), true));
            }
            return handler.handleRequest(req, true);
        }

        /** The loop runs on another thread, which wraps errors: callers get the exception itself. */
        private static OpenRouterChatCompletionResponse joined(
                java.util.concurrent.CompletableFuture<OpenRouterChatCompletionResponse> loop) {
            try {
                return loop.join();
            } catch (java.util.concurrent.CompletionException e) {
                throw e.getCause() instanceof RuntimeException cause ? cause : e;
            }
        }

        @SuppressWarnings("unchecked")
        private StreamingResponseHandler<String> extractStreamingHandler() {
            var info = getStreamingInfo();
            if (info != null && info.isEnabled() && info.getHandler() != null) {
                return (StreamingResponseHandler<String>) info.getHandler();
            }
            throw new IllegalStateException("Streaming handler is required for streaming + tool calling");
        }
    }
}

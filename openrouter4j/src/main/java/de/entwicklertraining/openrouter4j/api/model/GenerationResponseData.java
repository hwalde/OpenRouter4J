package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Generation data
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GenerationResponseData extends JsonValue {

    private GenerationResponseData(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static GenerationResponseData of(Object raw) {
        return raw == null ? null : new GenerationResponseData(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "api_type") && Json.has(raw, "app_id") && Json.has(raw, "cache_discount") && Json.has(raw, "cancelled") && Json.has(raw, "created_at") && Json.has(raw, "data_region") && Json.has(raw, "external_user") && Json.has(raw, "finish_reason") && Json.has(raw, "generation_time") && Json.has(raw, "http_referer") && Json.has(raw, "id") && Json.has(raw, "is_byok") && Json.has(raw, "latency") && Json.has(raw, "model") && Json.has(raw, "moderation_latency") && Json.has(raw, "native_finish_reason") && Json.has(raw, "native_tokens_cached") && Json.has(raw, "native_tokens_completion") && Json.has(raw, "native_tokens_completion_images") && Json.has(raw, "native_tokens_prompt") && Json.has(raw, "native_tokens_reasoning") && Json.has(raw, "num_fetches") && Json.has(raw, "num_input_audio_prompt") && Json.has(raw, "num_media_completion") && Json.has(raw, "num_media_prompt") && Json.has(raw, "num_search_results") && Json.has(raw, "origin") && Json.has(raw, "preset_id") && Json.has(raw, "provider_name") && Json.has(raw, "provider_responses") && Json.has(raw, "router") && Json.has(raw, "service_tier") && Json.has(raw, "streamed") && Json.has(raw, "tokens_completion") && Json.has(raw, "tokens_prompt") && Json.has(raw, "total_cost") && Json.has(raw, "upstream_id") && Json.has(raw, "upstream_inference_cost") && Json.has(raw, "usage") && Json.has(raw, "user_agent") && Json.has(raw, "web_search_engine") && Json.has(raw, "workspace_id") && raw != null;
    }

    /**
     * Type of API used for the generation
     *
     * @return JSON field {@code api_type}, {@code null} (a list or map: empty) when absent
     */
    public String apiType() {
        return get("api_type", Json::string);
    }

    /**
     * ID of the app that made the request
     *
     * @return JSON field {@code app_id}, {@code null} (a list or map: empty) when absent
     */
    public Long appId() {
        return get("app_id", Json::integer);
    }

    /**
     * Billed duration in milliseconds for duration-metered generations, or null if not applicable
     *
     * @return JSON field {@code billed_duration_ms}, {@code null} (a list or map: empty) when absent
     */
    public Long billedDurationMs() {
        return get("billed_duration_ms", Json::integer);
    }

    /**
     * Discount applied due to caching
     *
     * @return JSON field {@code cache_discount}, {@code null} (a list or map: empty) when absent
     */
    public Double cacheDiscount() {
        return get("cache_discount", Json::number);
    }

    /**
     * Whether the generation was cancelled
     *
     * @return JSON field {@code cancelled}, {@code null} (a list or map: empty) when absent
     */
    public Boolean cancelled() {
        return get("cancelled", Json::bool);
    }

    /**
     * ISO 8601 timestamp of when the generation was created
     *
     * @return JSON field {@code created_at}, {@code null} (a list or map: empty) when absent
     */
    public String createdAt() {
        return get("created_at", Json::string);
    }

    /**
     * The data region this generation was routed through: 'global', 'europe', or 'us'.
     *
     * @return JSON field {@code data_region}, {@code null} (a list or map: empty) when absent
     */
    public String dataRegion() {
        return get("data_region", Json::string);
    }

    /**
     * External user identifier
     *
     * @return JSON field {@code external_user}, {@code null} (a list or map: empty) when absent
     */
    public String externalUser() {
        return get("external_user", Json::string);
    }

    /**
     * Reason the generation finished
     *
     * @return JSON field {@code finish_reason}, {@code null} (a list or map: empty) when absent
     */
    public String finishReason() {
        return get("finish_reason", Json::string);
    }

    /**
     * Time taken for generation in milliseconds
     *
     * @return JSON field {@code generation_time}, {@code null} (a list or map: empty) when absent
     */
    public Double generationTime() {
        return get("generation_time", Json::number);
    }

    /**
     * Referer header from the request
     *
     * @return JSON field {@code http_referer}, {@code null} (a list or map: empty) when absent
     */
    public String httpReferer() {
        return get("http_referer", Json::string);
    }

    /**
     * Unique identifier for the generation
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * Whether this used bring-your-own-key
     *
     * @return JSON field {@code is_byok}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isByok() {
        return get("is_byok", Json::bool);
    }

    /**
     * Total latency in milliseconds
     *
     * @return JSON field {@code latency}, {@code null} (a list or map: empty) when absent
     */
    public Double latency() {
        return get("latency", Json::number);
    }

    /**
     * Metadata stored on this generation: the request body `metadata` plus custom `trace` keys. Present only when the workspace has request metadata storage enabled and the generation has metadata.
     *
     * @return JSON field {@code metadata}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, String> metadata() {
        return getMap("metadata", Json.map(Json::string));
    }

    /**
     * Model used for the generation
     *
     * @return JSON field {@code model}, {@code null} (a list or map: empty) when absent
     */
    public String model() {
        return get("model", Json::string);
    }

    /**
     * Moderation latency in milliseconds
     *
     * @return JSON field {@code moderation_latency}, {@code null} (a list or map: empty) when absent
     */
    public Double moderationLatency() {
        return get("moderation_latency", Json::number);
    }

    /**
     * Native finish reason as reported by provider
     *
     * @return JSON field {@code native_finish_reason}, {@code null} (a list or map: empty) when absent
     */
    public String nativeFinishReason() {
        return get("native_finish_reason", Json::string);
    }

    /**
     * Native cached tokens as reported by provider
     *
     * @return JSON field {@code native_tokens_cached}, {@code null} (a list or map: empty) when absent
     */
    public Long nativeTokensCached() {
        return get("native_tokens_cached", Json::integer);
    }

    /**
     * Native completion tokens as reported by provider
     *
     * @return JSON field {@code native_tokens_completion}, {@code null} (a list or map: empty) when absent
     */
    public Long nativeTokensCompletion() {
        return get("native_tokens_completion", Json::integer);
    }

    /**
     * Native completion image tokens as reported by provider
     *
     * @return JSON field {@code native_tokens_completion_images}, {@code null} (a list or map: empty) when absent
     */
    public Long nativeTokensCompletionImages() {
        return get("native_tokens_completion_images", Json::integer);
    }

    /**
     * Native prompt tokens as reported by provider
     *
     * @return JSON field {@code native_tokens_prompt}, {@code null} (a list or map: empty) when absent
     */
    public Long nativeTokensPrompt() {
        return get("native_tokens_prompt", Json::integer);
    }

    /**
     * Native reasoning tokens as reported by provider
     *
     * @return JSON field {@code native_tokens_reasoning}, {@code null} (a list or map: empty) when absent
     */
    public Long nativeTokensReasoning() {
        return get("native_tokens_reasoning", Json::integer);
    }

    /**
     * Number of web fetches performed
     *
     * @return JSON field {@code num_fetches}, {@code null} (a list or map: empty) when absent
     */
    public Long numFetches() {
        return get("num_fetches", Json::integer);
    }

    /**
     * Number of audio inputs in the prompt
     *
     * @return JSON field {@code num_input_audio_prompt}, {@code null} (a list or map: empty) when absent
     */
    public Long numInputAudioPrompt() {
        return get("num_input_audio_prompt", Json::integer);
    }

    /**
     * Number of media items in the completion
     *
     * @return JSON field {@code num_media_completion}, {@code null} (a list or map: empty) when absent
     */
    public Long numMediaCompletion() {
        return get("num_media_completion", Json::integer);
    }

    /**
     * Number of media items in the prompt
     *
     * @return JSON field {@code num_media_prompt}, {@code null} (a list or map: empty) when absent
     */
    public Long numMediaPrompt() {
        return get("num_media_prompt", Json::integer);
    }

    /**
     * Number of search results included
     *
     * @return JSON field {@code num_search_results}, {@code null} (a list or map: empty) when absent
     */
    public Long numSearchResults() {
        return get("num_search_results", Json::integer);
    }

    /**
     * Origin URL of the request
     *
     * @return JSON field {@code origin}, {@code null} (a list or map: empty) when absent
     */
    public String origin() {
        return get("origin", Json::string);
    }

    /**
     * ID of the preset used for this generation, null if no preset was used
     *
     * @return JSON field {@code preset_id}, {@code null} (a list or map: empty) when absent
     */
    public String presetId() {
        return get("preset_id", Json::string);
    }

    /**
     * Name of the provider that served the request
     *
     * @return JSON field {@code provider_name}, {@code null} (a list or map: empty) when absent
     */
    public String providerName() {
        return get("provider_name", Json::string);
    }

    /**
     * List of provider responses for this generation, including fallback attempts
     *
     * @return JSON field {@code provider_responses}, {@code null} (a list or map: empty) when absent
     */
    public List<ProviderResponse> providerResponses() {
        return getList("provider_responses", Json.list(ProviderResponse::of));
    }

    /**
     * Unique identifier grouping all generations from a single API request
     *
     * @return JSON field {@code request_id}, {@code null} (a list or map: empty) when absent
     */
    public String requestId() {
        return get("request_id", Json::string);
    }

    /**
     * If this generation was served from response cache, contains the original generation ID. Null otherwise.
     *
     * @return JSON field {@code response_cache_source_id}, {@code null} (a list or map: empty) when absent
     */
    public String responseCacheSourceId() {
        return get("response_cache_source_id", Json::string);
    }

    /**
     * Router used for the request (e.g., openrouter/auto)
     *
     * @return JSON field {@code router}, {@code null} (a list or map: empty) when absent
     */
    public String router() {
        return get("router", Json::string);
    }

    /**
     * Service tier the upstream provider reported running this request on, or null if it did not report one.
     *
     * @return JSON field {@code service_tier}, {@code null} (a list or map: empty) when absent
     */
    public String serviceTier() {
        return get("service_tier", Json::string);
    }

    /**
     * Session identifier grouping multiple generations in the same session
     *
     * @return JSON field {@code session_id}, {@code null} (a list or map: empty) when absent
     */
    public String sessionId() {
        return get("session_id", Json::string);
    }

    /**
     * Whether the response was streamed
     *
     * @return JSON field {@code streamed}, {@code null} (a list or map: empty) when absent
     */
    public Boolean streamed() {
        return get("streamed", Json::bool);
    }

    /**
     * Number of tokens in the completion
     *
     * @return JSON field {@code tokens_completion}, {@code null} (a list or map: empty) when absent
     */
    public Long tokensCompletion() {
        return get("tokens_completion", Json::integer);
    }

    /**
     * Number of tokens in the prompt
     *
     * @return JSON field {@code tokens_prompt}, {@code null} (a list or map: empty) when absent
     */
    public Long tokensPrompt() {
        return get("tokens_prompt", Json::integer);
    }

    /**
     * Total cost of the generation in USD
     *
     * @return JSON field {@code total_cost}, {@code null} (a list or map: empty) when absent
     */
    public Double totalCost() {
        return get("total_cost", Json::number);
    }

    /**
     * Upstream provider's identifier for this generation
     *
     * @return JSON field {@code upstream_id}, {@code null} (a list or map: empty) when absent
     */
    public String upstreamId() {
        return get("upstream_id", Json::string);
    }

    /**
     * Billed cost of the completion tokens in USD, after any discount, or null if not recorded. Not a breakdown of upstream_inference_cost
     *
     * @return JSON field {@code upstream_inference_completions_cost}, {@code null} (a list or map: empty) when absent
     */
    public Double upstreamInferenceCompletionsCost() {
        return get("upstream_inference_completions_cost", Json::number);
    }

    /**
     * Cost the upstream provider charged on your own provider key (BYOK only; null or 0 otherwise). Not the sum of the upstream_inference_*_cost lines
     *
     * @return JSON field {@code upstream_inference_cost}, {@code null} (a list or map: empty) when absent
     */
    public Double upstreamInferenceCost() {
        return get("upstream_inference_cost", Json::number);
    }

    /**
     * Billed cost of the prompt tokens in USD, after any discount, or null if not recorded. Not a breakdown of upstream_inference_cost
     *
     * @return JSON field {@code upstream_inference_prompt_cost}, {@code null} (a list or map: empty) when absent
     */
    public Double upstreamInferencePromptCost() {
        return get("upstream_inference_prompt_cost", Json::number);
    }

    /**
     * Flat per-request fee the endpoint charged for this generation in USD, or null if the endpoint has no per-request fee or the fee was not recorded (generations stored before this field existed). Never discounted. Not a breakdown of upstream_inference_cost
     *
     * @return JSON field {@code upstream_inference_request_cost}, {@code null} (a list or map: empty) when absent
     */
    public Double upstreamInferenceRequestCost() {
        return get("upstream_inference_request_cost", Json::number);
    }

    /**
     * Usage amount in USD
     *
     * @return JSON field {@code usage}, {@code null} (a list or map: empty) when absent
     */
    public Double usage() {
        return get("usage", Json::number);
    }

    /**
     * User-Agent header from the request
     *
     * @return JSON field {@code user_agent}, {@code null} (a list or map: empty) when absent
     */
    public String userAgent() {
        return get("user_agent", Json::string);
    }

    /**
     * The resolved web search engine used for this generation (e.g. exa, firecrawl, parallel)
     *
     * @return JSON field {@code web_search_engine}, {@code null} (a list or map: empty) when absent
     */
    public String webSearchEngine() {
        return get("web_search_engine", Json::string);
    }

    /**
     * ID of the workspace this generation is attributed to. Null for accounts without workspaces. Generations created before workspace resolution existed are attributed to the account default workspace.
     *
     * @return JSON field {@code workspace_id}, {@code null} (a list or map: empty) when absent
     */
    public String workspaceId() {
        return get("workspace_id", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code api_type}. Type of API used for the generation */
        public Builder apiType(String value) {
            Json.put(json, "api_type", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code api_type}. */
        public Builder apiTypeNull() {
            json.put("api_type", JSONObject.NULL);
            return this;
        }

        /** Sets {@code app_id}. ID of the app that made the request */
        public Builder appId(Long value) {
            Json.put(json, "app_id", value);
            return this;
        }

        /** Sets {@code app_id}. ID of the app that made the request */
        public Builder appId(long value) {
            Json.put(json, "app_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code app_id}. */
        public Builder appIdNull() {
            json.put("app_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code billed_duration_ms}. Billed duration in milliseconds for duration-metered generations, or null if not applicable */
        public Builder billedDurationMs(Long value) {
            Json.put(json, "billed_duration_ms", value);
            return this;
        }

        /** Sets {@code billed_duration_ms}. Billed duration in milliseconds for duration-metered generations, or null if not applicable */
        public Builder billedDurationMs(long value) {
            Json.put(json, "billed_duration_ms", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code billed_duration_ms}. */
        public Builder billedDurationMsNull() {
            json.put("billed_duration_ms", JSONObject.NULL);
            return this;
        }

        /** Sets {@code cache_discount}. Discount applied due to caching */
        public Builder cacheDiscount(Double value) {
            Json.put(json, "cache_discount", value);
            return this;
        }

        /** Sets {@code cache_discount}. Discount applied due to caching */
        public Builder cacheDiscount(double value) {
            Json.put(json, "cache_discount", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code cache_discount}. */
        public Builder cacheDiscountNull() {
            json.put("cache_discount", JSONObject.NULL);
            return this;
        }

        /** Sets {@code cancelled}. Whether the generation was cancelled */
        public Builder cancelled(Boolean value) {
            Json.put(json, "cancelled", value);
            return this;
        }

        /** Sets {@code cancelled}. Whether the generation was cancelled */
        public Builder cancelled(boolean value) {
            Json.put(json, "cancelled", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code cancelled}. */
        public Builder cancelledNull() {
            json.put("cancelled", JSONObject.NULL);
            return this;
        }

        /** Sets {@code created_at}. ISO 8601 timestamp of when the generation was created */
        public Builder createdAt(String value) {
            Json.put(json, "created_at", value);
            return this;
        }

        /** Sets {@code data_region}. The data region this generation was routed through: 'global', 'europe', or 'us'. */
        public Builder dataRegion(String value) {
            Json.put(json, "data_region", value);
            return this;
        }

        /** Sets {@code external_user}. External user identifier */
        public Builder externalUser(String value) {
            Json.put(json, "external_user", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code external_user}. */
        public Builder externalUserNull() {
            json.put("external_user", JSONObject.NULL);
            return this;
        }

        /** Sets {@code finish_reason}. Reason the generation finished */
        public Builder finishReason(String value) {
            Json.put(json, "finish_reason", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code finish_reason}. */
        public Builder finishReasonNull() {
            json.put("finish_reason", JSONObject.NULL);
            return this;
        }

        /** Sets {@code generation_time}. Time taken for generation in milliseconds */
        public Builder generationTime(Double value) {
            Json.put(json, "generation_time", value);
            return this;
        }

        /** Sets {@code generation_time}. Time taken for generation in milliseconds */
        public Builder generationTime(double value) {
            Json.put(json, "generation_time", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code generation_time}. */
        public Builder generationTimeNull() {
            json.put("generation_time", JSONObject.NULL);
            return this;
        }

        /** Sets {@code http_referer}. Referer header from the request */
        public Builder httpReferer(String value) {
            Json.put(json, "http_referer", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code http_referer}. */
        public Builder httpRefererNull() {
            json.put("http_referer", JSONObject.NULL);
            return this;
        }

        /** Sets {@code id}. Unique identifier for the generation */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code is_byok}. Whether this used bring-your-own-key */
        public Builder isByok(Boolean value) {
            Json.put(json, "is_byok", value);
            return this;
        }

        /** Sets {@code is_byok}. Whether this used bring-your-own-key */
        public Builder isByok(boolean value) {
            Json.put(json, "is_byok", value);
            return this;
        }

        /** Sets {@code latency}. Total latency in milliseconds */
        public Builder latency(Double value) {
            Json.put(json, "latency", value);
            return this;
        }

        /** Sets {@code latency}. Total latency in milliseconds */
        public Builder latency(double value) {
            Json.put(json, "latency", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code latency}. */
        public Builder latencyNull() {
            json.put("latency", JSONObject.NULL);
            return this;
        }

        /** Sets {@code metadata}. Metadata stored on this generation: the request body `metadata` plus custom `trace` keys. Present only when the workspace has request metadata storage enabled and the generation has metadata. */
        public Builder metadata(Map<String, String> value) {
            Json.put(json, "metadata", value);
            return this;
        }

        /** Adds one entry to {@code metadata}. Metadata stored on this generation: the request body `metadata` plus custom `trace` keys. Present only when the workspace has request metadata storage enabled and the generation has metadata. */
        public Builder addMetadata(String key, String value) {
            Json.entry(json, "metadata", key, value);
            return this;
        }

        /** Sets {@code model}. Model used for the generation */
        public Builder model(String value) {
            Json.put(json, "model", value);
            return this;
        }

        /** Sets {@code moderation_latency}. Moderation latency in milliseconds */
        public Builder moderationLatency(Double value) {
            Json.put(json, "moderation_latency", value);
            return this;
        }

        /** Sets {@code moderation_latency}. Moderation latency in milliseconds */
        public Builder moderationLatency(double value) {
            Json.put(json, "moderation_latency", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code moderation_latency}. */
        public Builder moderationLatencyNull() {
            json.put("moderation_latency", JSONObject.NULL);
            return this;
        }

        /** Sets {@code native_finish_reason}. Native finish reason as reported by provider */
        public Builder nativeFinishReason(String value) {
            Json.put(json, "native_finish_reason", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code native_finish_reason}. */
        public Builder nativeFinishReasonNull() {
            json.put("native_finish_reason", JSONObject.NULL);
            return this;
        }

        /** Sets {@code native_tokens_cached}. Native cached tokens as reported by provider */
        public Builder nativeTokensCached(Long value) {
            Json.put(json, "native_tokens_cached", value);
            return this;
        }

        /** Sets {@code native_tokens_cached}. Native cached tokens as reported by provider */
        public Builder nativeTokensCached(long value) {
            Json.put(json, "native_tokens_cached", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code native_tokens_cached}. */
        public Builder nativeTokensCachedNull() {
            json.put("native_tokens_cached", JSONObject.NULL);
            return this;
        }

        /** Sets {@code native_tokens_completion}. Native completion tokens as reported by provider */
        public Builder nativeTokensCompletion(Long value) {
            Json.put(json, "native_tokens_completion", value);
            return this;
        }

        /** Sets {@code native_tokens_completion}. Native completion tokens as reported by provider */
        public Builder nativeTokensCompletion(long value) {
            Json.put(json, "native_tokens_completion", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code native_tokens_completion}. */
        public Builder nativeTokensCompletionNull() {
            json.put("native_tokens_completion", JSONObject.NULL);
            return this;
        }

        /** Sets {@code native_tokens_completion_images}. Native completion image tokens as reported by provider */
        public Builder nativeTokensCompletionImages(Long value) {
            Json.put(json, "native_tokens_completion_images", value);
            return this;
        }

        /** Sets {@code native_tokens_completion_images}. Native completion image tokens as reported by provider */
        public Builder nativeTokensCompletionImages(long value) {
            Json.put(json, "native_tokens_completion_images", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code native_tokens_completion_images}. */
        public Builder nativeTokensCompletionImagesNull() {
            json.put("native_tokens_completion_images", JSONObject.NULL);
            return this;
        }

        /** Sets {@code native_tokens_prompt}. Native prompt tokens as reported by provider */
        public Builder nativeTokensPrompt(Long value) {
            Json.put(json, "native_tokens_prompt", value);
            return this;
        }

        /** Sets {@code native_tokens_prompt}. Native prompt tokens as reported by provider */
        public Builder nativeTokensPrompt(long value) {
            Json.put(json, "native_tokens_prompt", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code native_tokens_prompt}. */
        public Builder nativeTokensPromptNull() {
            json.put("native_tokens_prompt", JSONObject.NULL);
            return this;
        }

        /** Sets {@code native_tokens_reasoning}. Native reasoning tokens as reported by provider */
        public Builder nativeTokensReasoning(Long value) {
            Json.put(json, "native_tokens_reasoning", value);
            return this;
        }

        /** Sets {@code native_tokens_reasoning}. Native reasoning tokens as reported by provider */
        public Builder nativeTokensReasoning(long value) {
            Json.put(json, "native_tokens_reasoning", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code native_tokens_reasoning}. */
        public Builder nativeTokensReasoningNull() {
            json.put("native_tokens_reasoning", JSONObject.NULL);
            return this;
        }

        /** Sets {@code num_fetches}. Number of web fetches performed */
        public Builder numFetches(Long value) {
            Json.put(json, "num_fetches", value);
            return this;
        }

        /** Sets {@code num_fetches}. Number of web fetches performed */
        public Builder numFetches(long value) {
            Json.put(json, "num_fetches", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code num_fetches}. */
        public Builder numFetchesNull() {
            json.put("num_fetches", JSONObject.NULL);
            return this;
        }

        /** Sets {@code num_input_audio_prompt}. Number of audio inputs in the prompt */
        public Builder numInputAudioPrompt(Long value) {
            Json.put(json, "num_input_audio_prompt", value);
            return this;
        }

        /** Sets {@code num_input_audio_prompt}. Number of audio inputs in the prompt */
        public Builder numInputAudioPrompt(long value) {
            Json.put(json, "num_input_audio_prompt", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code num_input_audio_prompt}. */
        public Builder numInputAudioPromptNull() {
            json.put("num_input_audio_prompt", JSONObject.NULL);
            return this;
        }

        /** Sets {@code num_media_completion}. Number of media items in the completion */
        public Builder numMediaCompletion(Long value) {
            Json.put(json, "num_media_completion", value);
            return this;
        }

        /** Sets {@code num_media_completion}. Number of media items in the completion */
        public Builder numMediaCompletion(long value) {
            Json.put(json, "num_media_completion", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code num_media_completion}. */
        public Builder numMediaCompletionNull() {
            json.put("num_media_completion", JSONObject.NULL);
            return this;
        }

        /** Sets {@code num_media_prompt}. Number of media items in the prompt */
        public Builder numMediaPrompt(Long value) {
            Json.put(json, "num_media_prompt", value);
            return this;
        }

        /** Sets {@code num_media_prompt}. Number of media items in the prompt */
        public Builder numMediaPrompt(long value) {
            Json.put(json, "num_media_prompt", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code num_media_prompt}. */
        public Builder numMediaPromptNull() {
            json.put("num_media_prompt", JSONObject.NULL);
            return this;
        }

        /** Sets {@code num_search_results}. Number of search results included */
        public Builder numSearchResults(Long value) {
            Json.put(json, "num_search_results", value);
            return this;
        }

        /** Sets {@code num_search_results}. Number of search results included */
        public Builder numSearchResults(long value) {
            Json.put(json, "num_search_results", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code num_search_results}. */
        public Builder numSearchResultsNull() {
            json.put("num_search_results", JSONObject.NULL);
            return this;
        }

        /** Sets {@code origin}. Origin URL of the request */
        public Builder origin(String value) {
            Json.put(json, "origin", value);
            return this;
        }

        /** Sets {@code preset_id}. ID of the preset used for this generation, null if no preset was used */
        public Builder presetId(String value) {
            Json.put(json, "preset_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code preset_id}. */
        public Builder presetIdNull() {
            json.put("preset_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code provider_name}. Name of the provider that served the request */
        public Builder providerName(String value) {
            Json.put(json, "provider_name", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code provider_name}. */
        public Builder providerNameNull() {
            json.put("provider_name", JSONObject.NULL);
            return this;
        }

        /** Sets {@code provider_responses}. List of provider responses for this generation, including fallback attempts */
        public Builder providerResponses(List<ProviderResponse> value) {
            Json.put(json, "provider_responses", value);
            return this;
        }

        /** Sets {@code provider_responses}. List of provider responses for this generation, including fallback attempts */
        public Builder providerResponses(ProviderResponse... values) {
            Json.put(json, "provider_responses", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code provider_responses}. List of provider responses for this generation, including fallback attempts */
        public Builder addProviderResponse(ProviderResponse value) {
            Json.add(json, "provider_responses", value);
            return this;
        }

        /** Adds one entry to {@code provider_responses}. List of provider responses for this generation, including fallback attempts */
        public Builder addProviderResponse(UnaryOperator<ProviderResponse.Builder> spec) {
            Json.add(json, "provider_responses", spec.apply(ProviderResponse.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code provider_responses}. */
        public Builder providerResponsesNull() {
            json.put("provider_responses", JSONObject.NULL);
            return this;
        }

        /** Sets {@code request_id}. Unique identifier grouping all generations from a single API request */
        public Builder requestId(String value) {
            Json.put(json, "request_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code request_id}. */
        public Builder requestIdNull() {
            json.put("request_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code response_cache_source_id}. If this generation was served from response cache, contains the original generation ID. Null otherwise. */
        public Builder responseCacheSourceId(String value) {
            Json.put(json, "response_cache_source_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code response_cache_source_id}. */
        public Builder responseCacheSourceIdNull() {
            json.put("response_cache_source_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code router}. Router used for the request (e.g., openrouter/auto) */
        public Builder router(String value) {
            Json.put(json, "router", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code router}. */
        public Builder routerNull() {
            json.put("router", JSONObject.NULL);
            return this;
        }

        /** Sets {@code service_tier}. Service tier the upstream provider reported running this request on, or null if it did not report one. */
        public Builder serviceTier(String value) {
            Json.put(json, "service_tier", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code service_tier}. */
        public Builder serviceTierNull() {
            json.put("service_tier", JSONObject.NULL);
            return this;
        }

        /** Sets {@code session_id}. Session identifier grouping multiple generations in the same session */
        public Builder sessionId(String value) {
            Json.put(json, "session_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code session_id}. */
        public Builder sessionIdNull() {
            json.put("session_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code streamed}. Whether the response was streamed */
        public Builder streamed(Boolean value) {
            Json.put(json, "streamed", value);
            return this;
        }

        /** Sets {@code streamed}. Whether the response was streamed */
        public Builder streamed(boolean value) {
            Json.put(json, "streamed", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code streamed}. */
        public Builder streamedNull() {
            json.put("streamed", JSONObject.NULL);
            return this;
        }

        /** Sets {@code tokens_completion}. Number of tokens in the completion */
        public Builder tokensCompletion(Long value) {
            Json.put(json, "tokens_completion", value);
            return this;
        }

        /** Sets {@code tokens_completion}. Number of tokens in the completion */
        public Builder tokensCompletion(long value) {
            Json.put(json, "tokens_completion", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code tokens_completion}. */
        public Builder tokensCompletionNull() {
            json.put("tokens_completion", JSONObject.NULL);
            return this;
        }

        /** Sets {@code tokens_prompt}. Number of tokens in the prompt */
        public Builder tokensPrompt(Long value) {
            Json.put(json, "tokens_prompt", value);
            return this;
        }

        /** Sets {@code tokens_prompt}. Number of tokens in the prompt */
        public Builder tokensPrompt(long value) {
            Json.put(json, "tokens_prompt", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code tokens_prompt}. */
        public Builder tokensPromptNull() {
            json.put("tokens_prompt", JSONObject.NULL);
            return this;
        }

        /** Sets {@code total_cost}. Total cost of the generation in USD */
        public Builder totalCost(Double value) {
            Json.put(json, "total_cost", value);
            return this;
        }

        /** Sets {@code total_cost}. Total cost of the generation in USD */
        public Builder totalCost(double value) {
            Json.put(json, "total_cost", value);
            return this;
        }

        /** Sets {@code upstream_id}. Upstream provider's identifier for this generation */
        public Builder upstreamId(String value) {
            Json.put(json, "upstream_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code upstream_id}. */
        public Builder upstreamIdNull() {
            json.put("upstream_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code upstream_inference_completions_cost}. Billed cost of the completion tokens in USD, after any discount, or null if not recorded. Not a breakdown of upstream_inference_cost */
        public Builder upstreamInferenceCompletionsCost(Double value) {
            Json.put(json, "upstream_inference_completions_cost", value);
            return this;
        }

        /** Sets {@code upstream_inference_completions_cost}. Billed cost of the completion tokens in USD, after any discount, or null if not recorded. Not a breakdown of upstream_inference_cost */
        public Builder upstreamInferenceCompletionsCost(double value) {
            Json.put(json, "upstream_inference_completions_cost", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code upstream_inference_completions_cost}. */
        public Builder upstreamInferenceCompletionsCostNull() {
            json.put("upstream_inference_completions_cost", JSONObject.NULL);
            return this;
        }

        /** Sets {@code upstream_inference_cost}. Cost the upstream provider charged on your own provider key (BYOK only; null or 0 otherwise). Not the sum of the upstream_inference_*_cost lines */
        public Builder upstreamInferenceCost(Double value) {
            Json.put(json, "upstream_inference_cost", value);
            return this;
        }

        /** Sets {@code upstream_inference_cost}. Cost the upstream provider charged on your own provider key (BYOK only; null or 0 otherwise). Not the sum of the upstream_inference_*_cost lines */
        public Builder upstreamInferenceCost(double value) {
            Json.put(json, "upstream_inference_cost", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code upstream_inference_cost}. */
        public Builder upstreamInferenceCostNull() {
            json.put("upstream_inference_cost", JSONObject.NULL);
            return this;
        }

        /** Sets {@code upstream_inference_prompt_cost}. Billed cost of the prompt tokens in USD, after any discount, or null if not recorded. Not a breakdown of upstream_inference_cost */
        public Builder upstreamInferencePromptCost(Double value) {
            Json.put(json, "upstream_inference_prompt_cost", value);
            return this;
        }

        /** Sets {@code upstream_inference_prompt_cost}. Billed cost of the prompt tokens in USD, after any discount, or null if not recorded. Not a breakdown of upstream_inference_cost */
        public Builder upstreamInferencePromptCost(double value) {
            Json.put(json, "upstream_inference_prompt_cost", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code upstream_inference_prompt_cost}. */
        public Builder upstreamInferencePromptCostNull() {
            json.put("upstream_inference_prompt_cost", JSONObject.NULL);
            return this;
        }

        /** Sets {@code upstream_inference_request_cost}. Flat per-request fee the endpoint charged for this generation in USD, or null if the endpoint has no per-request fee or the fee was not recorded (generations stored before this field existed). Never discounted. Not a breakdown of upstream_inference_cost */
        public Builder upstreamInferenceRequestCost(Double value) {
            Json.put(json, "upstream_inference_request_cost", value);
            return this;
        }

        /** Sets {@code upstream_inference_request_cost}. Flat per-request fee the endpoint charged for this generation in USD, or null if the endpoint has no per-request fee or the fee was not recorded (generations stored before this field existed). Never discounted. Not a breakdown of upstream_inference_cost */
        public Builder upstreamInferenceRequestCost(double value) {
            Json.put(json, "upstream_inference_request_cost", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code upstream_inference_request_cost}. */
        public Builder upstreamInferenceRequestCostNull() {
            json.put("upstream_inference_request_cost", JSONObject.NULL);
            return this;
        }

        /** Sets {@code usage}. Usage amount in USD */
        public Builder usage(Double value) {
            Json.put(json, "usage", value);
            return this;
        }

        /** Sets {@code usage}. Usage amount in USD */
        public Builder usage(double value) {
            Json.put(json, "usage", value);
            return this;
        }

        /** Sets {@code user_agent}. User-Agent header from the request */
        public Builder userAgent(String value) {
            Json.put(json, "user_agent", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code user_agent}. */
        public Builder userAgentNull() {
            json.put("user_agent", JSONObject.NULL);
            return this;
        }

        /** Sets {@code web_search_engine}. The resolved web search engine used for this generation (e.g. exa, firecrawl, parallel) */
        public Builder webSearchEngine(String value) {
            Json.put(json, "web_search_engine", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code web_search_engine}. */
        public Builder webSearchEngineNull() {
            json.put("web_search_engine", JSONObject.NULL);
            return this;
        }

        /** Sets {@code workspace_id}. ID of the workspace this generation is attributed to. Null for accounts without workspaces. Generations created before workspace resolution existed are attributed to the account default workspace. */
        public Builder workspaceId(String value) {
            Json.put(json, "workspace_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code workspace_id}. */
        public Builder workspaceIdNull() {
            json.put("workspace_id", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public GenerationResponseData build() {

            Json.require(json, "api_type");

            Json.require(json, "app_id");

            Json.require(json, "cache_discount");

            Json.require(json, "cancelled");

            Json.require(json, "created_at");

            Json.require(json, "data_region");

            Json.require(json, "external_user");

            Json.require(json, "finish_reason");

            Json.require(json, "generation_time");

            Json.require(json, "http_referer");

            Json.require(json, "id");

            Json.require(json, "is_byok");

            Json.require(json, "latency");

            Json.require(json, "model");

            Json.require(json, "moderation_latency");

            Json.require(json, "native_finish_reason");

            Json.require(json, "native_tokens_cached");

            Json.require(json, "native_tokens_completion");

            Json.require(json, "native_tokens_completion_images");

            Json.require(json, "native_tokens_prompt");

            Json.require(json, "native_tokens_reasoning");

            Json.require(json, "num_fetches");

            Json.require(json, "num_input_audio_prompt");

            Json.require(json, "num_media_completion");

            Json.require(json, "num_media_prompt");

            Json.require(json, "num_search_results");

            Json.require(json, "origin");

            Json.require(json, "preset_id");

            Json.require(json, "provider_name");

            Json.require(json, "provider_responses");

            Json.require(json, "router");

            Json.require(json, "service_tier");

            Json.require(json, "streamed");

            Json.require(json, "tokens_completion");

            Json.require(json, "tokens_prompt");

            Json.require(json, "total_cost");

            Json.require(json, "upstream_id");

            Json.require(json, "upstream_inference_cost");

            Json.require(json, "usage");

            Json.require(json, "user_agent");

            Json.require(json, "web_search_engine");

            Json.require(json, "workspace_id");

            return of(Json.copy(json));
        }
    }
}

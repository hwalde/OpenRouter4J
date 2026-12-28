package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * An endpoint whose data policy does not retain prompts by default
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class PublicZdrEndpoint extends JsonValue {

    private PublicZdrEndpoint(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PublicZdrEndpoint of(Object raw) {
        return raw == null ? null : new PublicZdrEndpoint(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "context_length") && Json.has(raw, "latency_last_30m") && Json.has(raw, "max_completion_tokens") && Json.has(raw, "max_prompt_tokens") && Json.has(raw, "model_id") && Json.has(raw, "model_name") && Json.has(raw, "name") && Json.has(raw, "native_tools") && Json.has(raw, "pricing") && Json.has(raw, "provider_name") && Json.has(raw, "quantization") && Json.has(raw, "service_tier") && Json.has(raw, "supported_parameters") && Json.has(raw, "supports_diarization") && Json.has(raw, "supports_implicit_caching") && Json.has(raw, "supports_tool_choice") && Json.has(raw, "tag") && Json.has(raw, "throughput_last_30m") && Json.has(raw, "uptime_last_1d") && Json.has(raw, "uptime_last_30m") && Json.has(raw, "uptime_last_5m") && Json.has(raw, "safety_retention") && raw != null;
    }

    /**
     * Provider-specific options this STT endpoint accepts under `provider.options`, keyed by the endpoint's `tag`. Only present on transcription endpoints. Some providers also receive options that are not listed here.
     *
     * @return JSON field {@code allowed_passthrough_parameters}, {@code null} (a list or map: empty) when absent
     */
    public List<String> allowedPassthroughParameters() {
        return getList("allowed_passthrough_parameters", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code context_length}, {@code null} (a list or map: empty) when absent
     */
    public Long contextLength() {
        return get("context_length", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code latency_last_30m}, {@code null} (a list or map: empty) when absent
     */
    public PercentileStats latencyLast30m() {
        return get("latency_last_30m", PercentileStats::of);
    }

    /**
     * Maximum completion tokens for this endpoint. Input and output tokens share the context window, so the effective maximum output for a request is further limited by the context remaining after input tokens.
     *
     * @return JSON field {@code max_completion_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long maxCompletionTokens() {
        return get("max_completion_tokens", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code max_prompt_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long maxPromptTokens() {
        return get("max_prompt_tokens", Json::integer);
    }

    /**
     * The unique identifier for the model (permaslug)
     *
     * @return JSON field {@code model_id}, {@code null} (a list or map: empty) when absent
     */
    public String modelId() {
        return get("model_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code model_name}, {@code null} (a list or map: empty) when absent
     */
    public String modelName() {
        return get("model_name", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     * The server tools this endpoint accepts as the provider's own built-in tool (`engine: "native"`) instead of an OpenRouter engine, keyed by canonical `openrouter:*` name. Each value names the provider tool type the request is translated to. Where that tool runs (provider-side, or returned to the client as with Anthropic bash) is documented per tool. Empty when the provider has none.
     *
     * @return JSON field {@code native_tools}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, NativeTools> nativeTools() {
        return getMap("native_tools", Json.map(NativeTools::of));
    }

    /**
     *
     *
     * @return JSON field {@code perf_last_30m_by_workload}, {@code null} (a list or map: empty) when absent
     */
    public PerfLast30mByWorkload perfLast30mByWorkload() {
        return get("perf_last_30m_by_workload", PerfLast30mByWorkload::of);
    }

    /**
     *
     *
     * @return JSON field {@code pricing}, {@code null} (a list or map: empty) when absent
     */
    public Pricing pricing() {
        return get("pricing", Pricing::of);
    }

    /**
     *
     *
     * @return JSON field {@code provider_name}, {@code null} (a list or map: empty) when absent
     */
    public ProviderName providerName() {
        return get("provider_name", ProviderName::of);
    }

    /**
     *
     *
     * @return JSON field {@code quantization}, {@code null} (a list or map: empty) when absent
     */
    public Quantization quantization() {
        return get("quantization", Quantization::of);
    }

    /**
     *
     *
     * @return JSON field {@code service_tier}, {@code null} (a list or map: empty) when absent
     */
    public PublicServiceTier serviceTier() {
        return get("service_tier", PublicServiceTier::of);
    }

    /**
     *
     *
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public EndpointStatus status() {
        return get("status", EndpointStatus::of);
    }

    /**
     *
     *
     * @return JSON field {@code supported_parameters}, {@code null} (a list or map: empty) when absent
     */
    public List<Parameter> supportedParameters() {
        return getList("supported_parameters", Json.list(Parameter::of));
    }

    /**
     * Whether this STT endpoint can label each transcript segment with a speaker (speaker diarization). For transcription endpoints, derived from the serving STT adapter: true when that adapter supports `diarize: true` for this model. Diarized requests also need `response_format: verbose_json`.
     *
     * @return JSON field {@code supports_diarization}, {@code null} (a list or map: empty) when absent
     */
    public Boolean supportsDiarization() {
        return get("supports_diarization", Json::bool);
    }

    /**
     * Whether this TTS endpoint accepts an `image_url` reference describing the desired voice. Requests carrying an image reference are only routed to endpoints where this is true.
     *
     * @return JSON field {@code supports_image_reference}, {@code null} (a list or map: empty) when absent
     */
    public Boolean supportsImageReference() {
        return get("supports_image_reference", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code supports_implicit_caching}, {@code null} (a list or map: empty) when absent
     */
    public Boolean supportsImplicitCaching() {
        return get("supports_implicit_caching", Json::bool);
    }

    /**
     * Whether this TTS endpoint accepts more than one `input_audio` reference clip per request. Requests carrying several clips are only routed to endpoints where this is true.
     *
     * @return JSON field {@code supports_multiple_audio_references}, {@code null} (a list or map: empty) when absent
     */
    public Boolean supportsMultipleAudioReferences() {
        return get("supports_multiple_audio_references", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code supports_tool_choice}, {@code null} (a list or map: empty) when absent
     */
    public ToolChoiceSupport supportsToolChoice() {
        return get("supports_tool_choice", ToolChoiceSupport::of);
    }

    /**
     * Whether this TTS endpoint accepts inline reference audio (`input_references`) for stateless voice cloning. Requests carrying reference audio are only routed to endpoints where this is true.
     *
     * @return JSON field {@code supports_voice_cloning}, {@code null} (a list or map: empty) when absent
     */
    public Boolean supportsVoiceCloning() {
        return get("supports_voice_cloning", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code tag}, {@code null} (a list or map: empty) when absent
     */
    public String tag() {
        return get("tag", Json::string);
    }

    /**
     * Throughput percentiles in tokens per second over the last 30 minutes. Throughput measures output token generation speed; pN is the speed that N% of requests reached or exceeded, so p90 is lower than p50. Only visible when authenticated with an API key or cookie; returns null for unauthenticated requests.
     *
     * @return JSON field {@code throughput_last_30m}, {@code null} (a list or map: empty) when absent
     */
    public PercentileStats throughputLast30m() {
        return get("throughput_last_30m", PercentileStats::of);
    }

    /**
     * Uptime percentage over the last day: the share of minutes in which at least 80% of provider attempts succeeded, counting only minutes with 10 or more attempts. Rate-limited and caller-caused failures are excluded. Null when no minute had enough traffic.
     *
     * @return JSON field {@code uptime_last_1d}, {@code null} (a list or map: empty) when absent
     */
    public Double uptimeLast1d() {
        return get("uptime_last_1d", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code uptime_last_30m}, {@code null} (a list or map: empty) when absent
     */
    public Double uptimeLast30m() {
        return get("uptime_last_30m", Json::number);
    }

    /**
     * Uptime percentage over the last 5 minutes: the share of minutes in which at least 80% of provider attempts succeeded, counting only minutes with 10 or more attempts. Rate-limited and caller-caused failures are excluded. Null when no minute had enough traffic.
     *
     * @return JSON field {@code uptime_last_5m}, {@code null} (a list or map: empty) when absent
     */
    public Double uptimeLast5m() {
        return get("uptime_last_5m", Json::number);
    }

    /**
     * Whether the endpoint uses Safety Retention: prompts are not retained by default, but the provider may retain prompts its safety classifiers flag. A ZDR-enforced request reaches these endpoints only when the account allows Safety Retention and no applied guardrail disallows it.
     *
     * @return JSON field {@code safety_retention}, {@code null} (a list or map: empty) when absent
     */
    public Boolean safetyRetention() {
        return get("safety_retention", Json::bool);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code allowed_passthrough_parameters}. Provider-specific options this STT endpoint accepts under `provider.options`, keyed by the endpoint's `tag`. Only present on transcription endpoints. Some providers also receive options that are not listed here. */
        public Builder allowedPassthroughParameters(List<String> value) {
            Json.put(json, "allowed_passthrough_parameters", value);
            return this;
        }

        /** Sets {@code allowed_passthrough_parameters}. Provider-specific options this STT endpoint accepts under `provider.options`, keyed by the endpoint's `tag`. Only present on transcription endpoints. Some providers also receive options that are not listed here. */
        public Builder allowedPassthroughParameters(String... values) {
            Json.put(json, "allowed_passthrough_parameters", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code allowed_passthrough_parameters}. Provider-specific options this STT endpoint accepts under `provider.options`, keyed by the endpoint's `tag`. Only present on transcription endpoints. Some providers also receive options that are not listed here. */
        public Builder addAllowedPassthroughParameter(String value) {
            Json.add(json, "allowed_passthrough_parameters", value);
            return this;
        }

        /** Sets {@code context_length}.  */
        public Builder contextLength(Long value) {
            Json.put(json, "context_length", value);
            return this;
        }

        /** Sets {@code context_length}.  */
        public Builder contextLength(long value) {
            Json.put(json, "context_length", value);
            return this;
        }

        /** Sets {@code latency_last_30m}.  */
        public Builder latencyLast30m(PercentileStats value) {
            Json.put(json, "latency_last_30m", value);
            return this;
        }

        /** Sets {@code latency_last_30m}.  */
        public Builder latencyLast30m(UnaryOperator<PercentileStats.Builder> spec) {
            Json.put(json, "latency_last_30m", spec.apply(PercentileStats.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code latency_last_30m}. */
        public Builder latencyLast30mNull() {
            json.put("latency_last_30m", JSONObject.NULL);
            return this;
        }

        /** Sets {@code max_completion_tokens}. Maximum completion tokens for this endpoint. Input and output tokens share the context window, so the effective maximum output for a request is further limited by the context remaining after input tokens. */
        public Builder maxCompletionTokens(Long value) {
            Json.put(json, "max_completion_tokens", value);
            return this;
        }

        /** Sets {@code max_completion_tokens}. Maximum completion tokens for this endpoint. Input and output tokens share the context window, so the effective maximum output for a request is further limited by the context remaining after input tokens. */
        public Builder maxCompletionTokens(long value) {
            Json.put(json, "max_completion_tokens", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code max_completion_tokens}. */
        public Builder maxCompletionTokensNull() {
            json.put("max_completion_tokens", JSONObject.NULL);
            return this;
        }

        /** Sets {@code max_prompt_tokens}.  */
        public Builder maxPromptTokens(Long value) {
            Json.put(json, "max_prompt_tokens", value);
            return this;
        }

        /** Sets {@code max_prompt_tokens}.  */
        public Builder maxPromptTokens(long value) {
            Json.put(json, "max_prompt_tokens", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code max_prompt_tokens}. */
        public Builder maxPromptTokensNull() {
            json.put("max_prompt_tokens", JSONObject.NULL);
            return this;
        }

        /** Sets {@code model_id}. The unique identifier for the model (permaslug) */
        public Builder modelId(String value) {
            Json.put(json, "model_id", value);
            return this;
        }

        /** Sets {@code model_name}.  */
        public Builder modelName(String value) {
            Json.put(json, "model_name", value);
            return this;
        }

        /** Sets {@code name}.  */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code native_tools}. The server tools this endpoint accepts as the provider's own built-in tool (`engine: "native"`) instead of an OpenRouter engine, keyed by canonical `openrouter:*` name. Each value names the provider tool type the request is translated to. Where that tool runs (provider-side, or returned to the client as with Anthropic bash) is documented per tool. Empty when the provider has none. */
        public Builder nativeTools(Map<String, NativeTools> value) {
            Json.put(json, "native_tools", value);
            return this;
        }

        /** Adds one entry to {@code native_tools}. The server tools this endpoint accepts as the provider's own built-in tool (`engine: "native"`) instead of an OpenRouter engine, keyed by canonical `openrouter:*` name. Each value names the provider tool type the request is translated to. Where that tool runs (provider-side, or returned to the client as with Anthropic bash) is documented per tool. Empty when the provider has none. */
        public Builder addNativeTool(String key, NativeTools value) {
            Json.entry(json, "native_tools", key, value);
            return this;
        }

        /** Adds one entry to {@code native_tools}. The server tools this endpoint accepts as the provider's own built-in tool (`engine: "native"`) instead of an OpenRouter engine, keyed by canonical `openrouter:*` name. Each value names the provider tool type the request is translated to. Where that tool runs (provider-side, or returned to the client as with Anthropic bash) is documented per tool. Empty when the provider has none. */
        public Builder addNativeTool(String key, UnaryOperator<NativeTools.Builder> spec) {
            Json.entry(json, "native_tools", key, spec.apply(NativeTools.builder()).build());
            return this;
        }

        /** Sets {@code perf_last_30m_by_workload}.  */
        public Builder perfLast30mByWorkload(PerfLast30mByWorkload value) {
            Json.put(json, "perf_last_30m_by_workload", value);
            return this;
        }

        /** Sets {@code perf_last_30m_by_workload}.  */
        public Builder perfLast30mByWorkload(UnaryOperator<PerfLast30mByWorkload.Builder> spec) {
            Json.put(json, "perf_last_30m_by_workload", spec.apply(PerfLast30mByWorkload.builder()).build());
            return this;
        }

        /** Sets {@code pricing}.  */
        public Builder pricing(Pricing value) {
            Json.put(json, "pricing", value);
            return this;
        }

        /** Sets {@code pricing}.  */
        public Builder pricing(UnaryOperator<Pricing.Builder> spec) {
            Json.put(json, "pricing", spec.apply(Pricing.builder()).build());
            return this;
        }

        /** Sets {@code provider_name}.  */
        public Builder providerName(ProviderName value) {
            Json.put(json, "provider_name", value);
            return this;
        }

        /** Sets {@code provider_name}.  */
        public Builder providerName(String value) {
            Json.put(json, "provider_name", ProviderName.of(value));
            return this;
        }

        /** Sets {@code quantization}.  */
        public Builder quantization(Quantization value) {
            Json.put(json, "quantization", value);
            return this;
        }

        /** Sets {@code quantization}.  */
        public Builder quantization(String value) {
            Json.put(json, "quantization", Quantization.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code quantization}. */
        public Builder quantizationNull() {
            json.put("quantization", JSONObject.NULL);
            return this;
        }

        /** Sets {@code service_tier}.  */
        public Builder serviceTier(PublicServiceTier value) {
            Json.put(json, "service_tier", value);
            return this;
        }

        /** Sets {@code service_tier}.  */
        public Builder serviceTier(String value) {
            Json.put(json, "service_tier", PublicServiceTier.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code service_tier}. */
        public Builder serviceTierNull() {
            json.put("service_tier", JSONObject.NULL);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(EndpointStatus value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(String value) {
            Json.put(json, "status", EndpointStatus.of(value));
            return this;
        }

        /** Sets {@code supported_parameters}.  */
        public Builder supportedParameters(List<Parameter> value) {
            Json.put(json, "supported_parameters", value);
            return this;
        }

        /** Sets {@code supported_parameters}.  */
        public Builder supportedParameters(Parameter... values) {
            Json.put(json, "supported_parameters", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code supported_parameters}.  */
        public Builder supportedParameters(String... values) {
            Json.put(json, "supported_parameters", java.util.Arrays.stream(values).map(Parameter::of).toList());
            return this;
        }

        /** Adds one entry to {@code supported_parameters}.  */
        public Builder addSupportedParameter(Parameter value) {
            Json.add(json, "supported_parameters", value);
            return this;
        }

        /** Adds one entry to {@code supported_parameters}.  */
        public Builder addSupportedParameter(String value) {
            Json.add(json, "supported_parameters", Parameter.of(value));
            return this;
        }

        /** Sets {@code supports_diarization}. Whether this STT endpoint can label each transcript segment with a speaker (speaker diarization). For transcription endpoints, derived from the serving STT adapter: true when that adapter supports `diarize: true` for this model. Diarized requests also need `response_format: verbose_json`. */
        public Builder supportsDiarization(Boolean value) {
            Json.put(json, "supports_diarization", value);
            return this;
        }

        /** Sets {@code supports_diarization}. Whether this STT endpoint can label each transcript segment with a speaker (speaker diarization). For transcription endpoints, derived from the serving STT adapter: true when that adapter supports `diarize: true` for this model. Diarized requests also need `response_format: verbose_json`. */
        public Builder supportsDiarization(boolean value) {
            Json.put(json, "supports_diarization", value);
            return this;
        }

        /** Sets {@code supports_image_reference}. Whether this TTS endpoint accepts an `image_url` reference describing the desired voice. Requests carrying an image reference are only routed to endpoints where this is true. */
        public Builder supportsImageReference(Boolean value) {
            Json.put(json, "supports_image_reference", value);
            return this;
        }

        /** Sets {@code supports_image_reference}. Whether this TTS endpoint accepts an `image_url` reference describing the desired voice. Requests carrying an image reference are only routed to endpoints where this is true. */
        public Builder supportsImageReference(boolean value) {
            Json.put(json, "supports_image_reference", value);
            return this;
        }

        /** Sets {@code supports_implicit_caching}.  */
        public Builder supportsImplicitCaching(Boolean value) {
            Json.put(json, "supports_implicit_caching", value);
            return this;
        }

        /** Sets {@code supports_implicit_caching}.  */
        public Builder supportsImplicitCaching(boolean value) {
            Json.put(json, "supports_implicit_caching", value);
            return this;
        }

        /** Sets {@code supports_multiple_audio_references}. Whether this TTS endpoint accepts more than one `input_audio` reference clip per request. Requests carrying several clips are only routed to endpoints where this is true. */
        public Builder supportsMultipleAudioReferences(Boolean value) {
            Json.put(json, "supports_multiple_audio_references", value);
            return this;
        }

        /** Sets {@code supports_multiple_audio_references}. Whether this TTS endpoint accepts more than one `input_audio` reference clip per request. Requests carrying several clips are only routed to endpoints where this is true. */
        public Builder supportsMultipleAudioReferences(boolean value) {
            Json.put(json, "supports_multiple_audio_references", value);
            return this;
        }

        /** Sets {@code supports_tool_choice}.  */
        public Builder supportsToolChoice(ToolChoiceSupport value) {
            Json.put(json, "supports_tool_choice", value);
            return this;
        }

        /** Sets {@code supports_tool_choice}.  */
        public Builder supportsToolChoice(UnaryOperator<ToolChoiceSupport.Builder> spec) {
            Json.put(json, "supports_tool_choice", spec.apply(ToolChoiceSupport.builder()).build());
            return this;
        }

        /** Sets {@code supports_voice_cloning}. Whether this TTS endpoint accepts inline reference audio (`input_references`) for stateless voice cloning. Requests carrying reference audio are only routed to endpoints where this is true. */
        public Builder supportsVoiceCloning(Boolean value) {
            Json.put(json, "supports_voice_cloning", value);
            return this;
        }

        /** Sets {@code supports_voice_cloning}. Whether this TTS endpoint accepts inline reference audio (`input_references`) for stateless voice cloning. Requests carrying reference audio are only routed to endpoints where this is true. */
        public Builder supportsVoiceCloning(boolean value) {
            Json.put(json, "supports_voice_cloning", value);
            return this;
        }

        /** Sets {@code tag}.  */
        public Builder tag(String value) {
            Json.put(json, "tag", value);
            return this;
        }

        /** Sets {@code throughput_last_30m}. Throughput percentiles in tokens per second over the last 30 minutes. Throughput measures output token generation speed; pN is the speed that N% of requests reached or exceeded, so p90 is lower than p50. Only visible when authenticated with an API key or cookie; returns null for unauthenticated requests. */
        public Builder throughputLast30m(PercentileStats value) {
            Json.put(json, "throughput_last_30m", value);
            return this;
        }

        /** Sets {@code throughput_last_30m}. Throughput percentiles in tokens per second over the last 30 minutes. Throughput measures output token generation speed; pN is the speed that N% of requests reached or exceeded, so p90 is lower than p50. Only visible when authenticated with an API key or cookie; returns null for unauthenticated requests. */
        public Builder throughputLast30m(UnaryOperator<PercentileStats.Builder> spec) {
            Json.put(json, "throughput_last_30m", spec.apply(PercentileStats.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code throughput_last_30m}. */
        public Builder throughputLast30mNull() {
            json.put("throughput_last_30m", JSONObject.NULL);
            return this;
        }

        /** Sets {@code uptime_last_1d}. Uptime percentage over the last day: the share of minutes in which at least 80% of provider attempts succeeded, counting only minutes with 10 or more attempts. Rate-limited and caller-caused failures are excluded. Null when no minute had enough traffic. */
        public Builder uptimeLast1d(Double value) {
            Json.put(json, "uptime_last_1d", value);
            return this;
        }

        /** Sets {@code uptime_last_1d}. Uptime percentage over the last day: the share of minutes in which at least 80% of provider attempts succeeded, counting only minutes with 10 or more attempts. Rate-limited and caller-caused failures are excluded. Null when no minute had enough traffic. */
        public Builder uptimeLast1d(double value) {
            Json.put(json, "uptime_last_1d", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code uptime_last_1d}. */
        public Builder uptimeLast1dNull() {
            json.put("uptime_last_1d", JSONObject.NULL);
            return this;
        }

        /** Sets {@code uptime_last_30m}.  */
        public Builder uptimeLast30m(Double value) {
            Json.put(json, "uptime_last_30m", value);
            return this;
        }

        /** Sets {@code uptime_last_30m}.  */
        public Builder uptimeLast30m(double value) {
            Json.put(json, "uptime_last_30m", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code uptime_last_30m}. */
        public Builder uptimeLast30mNull() {
            json.put("uptime_last_30m", JSONObject.NULL);
            return this;
        }

        /** Sets {@code uptime_last_5m}. Uptime percentage over the last 5 minutes: the share of minutes in which at least 80% of provider attempts succeeded, counting only minutes with 10 or more attempts. Rate-limited and caller-caused failures are excluded. Null when no minute had enough traffic. */
        public Builder uptimeLast5m(Double value) {
            Json.put(json, "uptime_last_5m", value);
            return this;
        }

        /** Sets {@code uptime_last_5m}. Uptime percentage over the last 5 minutes: the share of minutes in which at least 80% of provider attempts succeeded, counting only minutes with 10 or more attempts. Rate-limited and caller-caused failures are excluded. Null when no minute had enough traffic. */
        public Builder uptimeLast5m(double value) {
            Json.put(json, "uptime_last_5m", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code uptime_last_5m}. */
        public Builder uptimeLast5mNull() {
            json.put("uptime_last_5m", JSONObject.NULL);
            return this;
        }

        /** Sets {@code safety_retention}. Whether the endpoint uses Safety Retention: prompts are not retained by default, but the provider may retain prompts its safety classifiers flag. A ZDR-enforced request reaches these endpoints only when the account allows Safety Retention and no applied guardrail disallows it. */
        public Builder safetyRetention(Boolean value) {
            Json.put(json, "safety_retention", value);
            return this;
        }

        /** Sets {@code safety_retention}. Whether the endpoint uses Safety Retention: prompts are not retained by default, but the provider may retain prompts its safety classifiers flag. A ZDR-enforced request reaches these endpoints only when the account allows Safety Retention and no applied guardrail disallows it. */
        public Builder safetyRetention(boolean value) {
            Json.put(json, "safety_retention", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public PublicZdrEndpoint build() {

            Json.require(json, "context_length");

            Json.require(json, "latency_last_30m");

            Json.require(json, "max_completion_tokens");

            Json.require(json, "max_prompt_tokens");

            Json.require(json, "model_id");

            Json.require(json, "model_name");

            Json.require(json, "name");

            Json.require(json, "native_tools");

            Json.require(json, "pricing");

            Json.require(json, "provider_name");

            Json.require(json, "quantization");

            Json.require(json, "service_tier");

            Json.require(json, "supported_parameters");

            Json.require(json, "supports_diarization");

            Json.require(json, "supports_implicit_caching");

            Json.require(json, "supports_tool_choice");

            Json.require(json, "tag");

            Json.require(json, "throughput_last_30m");

            Json.require(json, "uptime_last_1d");

            Json.require(json, "uptime_last_30m");

            Json.require(json, "uptime_last_5m");

            Json.require(json, "safety_retention");

            return of(Json.copy(json));
        }
    }
}

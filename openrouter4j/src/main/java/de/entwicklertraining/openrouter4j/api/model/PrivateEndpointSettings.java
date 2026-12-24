package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Capabilities and limits routing uses for this endpoint. A new endpoint copies them from the public endpoint for the same model and provider, or from the model, and the owner can change them. Rate limits are not part of this object: a private endpoint is billed to its own upstream key, so request limits stay with the provider.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class PrivateEndpointSettings extends JsonValue {

    private PrivateEndpointSettings(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PrivateEndpointSettings of(Object raw) {
        return raw == null ? null : new PrivateEndpointSettings(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "completions") && Json.has(raw, "context_length") && Json.has(raw, "excluded_parameters") && Json.has(raw, "inputs") && Json.has(raw, "max_completion_tokens") && Json.has(raw, "max_prompt_tokens") && Json.has(raw, "quantization") && Json.has(raw, "reasoning") && Json.has(raw, "tool_choice") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code completions}, {@code null} (a list or map: empty) when absent
     */
    public PrivateEndpointSettingsCompletions completions() {
        return get("completions", PrivateEndpointSettingsCompletions::of);
    }

    /**
     * Longest prompt plus completion, in tokens, or `null` to keep the model default.
     *
     * @return JSON field {@code context_length}, {@code null} (a list or map: empty) when absent
     */
    public Long contextLength() {
        return get("context_length", Json::integer);
    }

    /**
     * Request parameters the upstream rejects even though the model supports them; requests using one do not route here. Cannot name a tested parameter.
     *
     * @return JSON field {@code excluded_parameters}, {@code null} (a list or map: empty) when absent
     */
    public List<String> excludedParameters() {
        return getList("excluded_parameters", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code inputs}, {@code null} (a list or map: empty) when absent
     */
    public PrivateEndpointSettingsInputs inputs() {
        return get("inputs", PrivateEndpointSettingsInputs::of);
    }

    /**
     * Longest completion the upstream returns, in tokens, or `null` to keep the model default.
     *
     * @return JSON field {@code max_completion_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long maxCompletionTokens() {
        return get("max_completion_tokens", Json::integer);
    }

    /**
     * Longest prompt, in tokens, or `null` for no cap below the context length. Cannot exceed `context_length`, or the model context length while `context_length` is `null`.
     *
     * @return JSON field {@code max_prompt_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long maxPromptTokens() {
        return get("max_prompt_tokens", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code prompt_caching}, {@code null} (a list or map: empty) when absent
     */
    public PrivateEndpointPromptCaching promptCaching() {
        return get("prompt_caching", PrivateEndpointPromptCaching::of);
    }

    /**
     *
     *
     * @return JSON field {@code quantization}, {@code null} (a list or map: empty) when absent
     */
    public PrivateEndpointQuantization quantization() {
        return get("quantization", PrivateEndpointQuantization::of);
    }

    /**
     *
     *
     * @return JSON field {@code reasoning}, {@code null} (a list or map: empty) when absent
     */
    public PrivateEndpointSettingsReasoning reasoning() {
        return get("reasoning", PrivateEndpointSettingsReasoning::of);
    }

    /**
     *
     *
     * @return JSON field {@code tool_choice}, {@code null} (a list or map: empty) when absent
     */
    public PrivateEndpointSettingsToolChoice toolChoice() {
        return get("tool_choice", PrivateEndpointSettingsToolChoice::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code completions}.  */
        public Builder completions(PrivateEndpointSettingsCompletions value) {
            Json.put(json, "completions", value);
            return this;
        }

        /** Sets {@code completions}.  */
        public Builder completions(UnaryOperator<PrivateEndpointSettingsCompletions.Builder> spec) {
            Json.put(json, "completions", spec.apply(PrivateEndpointSettingsCompletions.builder()).build());
            return this;
        }

        /** Sets {@code context_length}. Longest prompt plus completion, in tokens, or `null` to keep the model default. */
        public Builder contextLength(Long value) {
            Json.put(json, "context_length", value);
            return this;
        }

        /** Sets {@code context_length}. Longest prompt plus completion, in tokens, or `null` to keep the model default. */
        public Builder contextLength(long value) {
            Json.put(json, "context_length", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code context_length}. */
        public Builder contextLengthNull() {
            json.put("context_length", JSONObject.NULL);
            return this;
        }

        /** Sets {@code excluded_parameters}. Request parameters the upstream rejects even though the model supports them; requests using one do not route here. Cannot name a tested parameter. */
        public Builder excludedParameters(List<String> value) {
            Json.put(json, "excluded_parameters", value);
            return this;
        }

        /** Sets {@code excluded_parameters}. Request parameters the upstream rejects even though the model supports them; requests using one do not route here. Cannot name a tested parameter. */
        public Builder excludedParameters(String... values) {
            Json.put(json, "excluded_parameters", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code excluded_parameters}. Request parameters the upstream rejects even though the model supports them; requests using one do not route here. Cannot name a tested parameter. */
        public Builder addExcludedParameter(String value) {
            Json.add(json, "excluded_parameters", value);
            return this;
        }

        /** Sets {@code inputs}.  */
        public Builder inputs(PrivateEndpointSettingsInputs value) {
            Json.put(json, "inputs", value);
            return this;
        }

        /** Sets {@code inputs}.  */
        public Builder inputs(UnaryOperator<PrivateEndpointSettingsInputs.Builder> spec) {
            Json.put(json, "inputs", spec.apply(PrivateEndpointSettingsInputs.builder()).build());
            return this;
        }

        /** Sets {@code max_completion_tokens}. Longest completion the upstream returns, in tokens, or `null` to keep the model default. */
        public Builder maxCompletionTokens(Long value) {
            Json.put(json, "max_completion_tokens", value);
            return this;
        }

        /** Sets {@code max_completion_tokens}. Longest completion the upstream returns, in tokens, or `null` to keep the model default. */
        public Builder maxCompletionTokens(long value) {
            Json.put(json, "max_completion_tokens", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code max_completion_tokens}. */
        public Builder maxCompletionTokensNull() {
            json.put("max_completion_tokens", JSONObject.NULL);
            return this;
        }

        /** Sets {@code max_prompt_tokens}. Longest prompt, in tokens, or `null` for no cap below the context length. Cannot exceed `context_length`, or the model context length while `context_length` is `null`. */
        public Builder maxPromptTokens(Long value) {
            Json.put(json, "max_prompt_tokens", value);
            return this;
        }

        /** Sets {@code max_prompt_tokens}. Longest prompt, in tokens, or `null` for no cap below the context length. Cannot exceed `context_length`, or the model context length while `context_length` is `null`. */
        public Builder maxPromptTokens(long value) {
            Json.put(json, "max_prompt_tokens", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code max_prompt_tokens}. */
        public Builder maxPromptTokensNull() {
            json.put("max_prompt_tokens", JSONObject.NULL);
            return this;
        }

        /** Sets {@code prompt_caching}.  */
        public Builder promptCaching(PrivateEndpointPromptCaching value) {
            Json.put(json, "prompt_caching", value);
            return this;
        }

        /** Sets {@code prompt_caching}.  */
        public Builder promptCaching(UnaryOperator<PrivateEndpointPromptCaching.Builder> spec) {
            Json.put(json, "prompt_caching", spec.apply(PrivateEndpointPromptCaching.builder()).build());
            return this;
        }

        /** Sets {@code quantization}.  */
        public Builder quantization(PrivateEndpointQuantization value) {
            Json.put(json, "quantization", value);
            return this;
        }

        /** Sets {@code quantization}.  */
        public Builder quantization(String value) {
            Json.put(json, "quantization", PrivateEndpointQuantization.of(value));
            return this;
        }

        /** Sets {@code reasoning}.  */
        public Builder reasoning(PrivateEndpointSettingsReasoning value) {
            Json.put(json, "reasoning", value);
            return this;
        }

        /** Sets {@code reasoning}.  */
        public Builder reasoning(UnaryOperator<PrivateEndpointSettingsReasoning.Builder> spec) {
            Json.put(json, "reasoning", spec.apply(PrivateEndpointSettingsReasoning.builder()).build());
            return this;
        }

        /** Sets {@code tool_choice}.  */
        public Builder toolChoice(PrivateEndpointSettingsToolChoice value) {
            Json.put(json, "tool_choice", value);
            return this;
        }

        /** Sets {@code tool_choice}.  */
        public Builder toolChoice(UnaryOperator<PrivateEndpointSettingsToolChoice.Builder> spec) {
            Json.put(json, "tool_choice", spec.apply(PrivateEndpointSettingsToolChoice.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public PrivateEndpointSettings build() {

            Json.require(json, "completions");

            Json.require(json, "context_length");

            Json.require(json, "excluded_parameters");

            Json.require(json, "inputs");

            Json.require(json, "max_completion_tokens");

            Json.require(json, "max_prompt_tokens");

            Json.require(json, "quantization");

            Json.require(json, "reasoning");

            Json.require(json, "tool_choice");

            return of(Json.copy(json));
        }
    }
}

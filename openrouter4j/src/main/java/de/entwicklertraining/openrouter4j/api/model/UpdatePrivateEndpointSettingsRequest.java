package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Capabilities and limits to set over the ones copied from the public endpoint for this model and provider (or from the model). Omitted fields keep the copied values.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UpdatePrivateEndpointSettingsRequest extends JsonValue {

    private UpdatePrivateEndpointSettingsRequest(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static UpdatePrivateEndpointSettingsRequest of(Object raw) {
        return raw == null ? null : new UpdatePrivateEndpointSettingsRequest(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code completions}, {@code null} (a list or map: empty) when absent
     */
    public UpdatePrivateEndpointSettingsRequestCompletions completions() {
        return get("completions", UpdatePrivateEndpointSettingsRequestCompletions::of);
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
    public UpdatePrivateEndpointSettingsRequestInputs inputs() {
        return get("inputs", UpdatePrivateEndpointSettingsRequestInputs::of);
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
    public UpdatePrivateEndpointPromptCaching promptCaching() {
        return get("prompt_caching", UpdatePrivateEndpointPromptCaching::of);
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
    public UpdatePrivateEndpointSettingsRequestReasoning reasoning() {
        return get("reasoning", UpdatePrivateEndpointSettingsRequestReasoning::of);
    }

    /**
     *
     *
     * @return JSON field {@code tool_choice}, {@code null} (a list or map: empty) when absent
     */
    public UpdatePrivateEndpointSettingsRequestToolChoice toolChoice() {
        return get("tool_choice", UpdatePrivateEndpointSettingsRequestToolChoice::of);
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
        public Builder completions(UpdatePrivateEndpointSettingsRequestCompletions value) {
            Json.put(json, "completions", value);
            return this;
        }

        /** Sets {@code completions}.  */
        public Builder completions(UnaryOperator<UpdatePrivateEndpointSettingsRequestCompletions.Builder> spec) {
            Json.put(json, "completions", spec.apply(UpdatePrivateEndpointSettingsRequestCompletions.builder()).build());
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
        public Builder inputs(UpdatePrivateEndpointSettingsRequestInputs value) {
            Json.put(json, "inputs", value);
            return this;
        }

        /** Sets {@code inputs}.  */
        public Builder inputs(UnaryOperator<UpdatePrivateEndpointSettingsRequestInputs.Builder> spec) {
            Json.put(json, "inputs", spec.apply(UpdatePrivateEndpointSettingsRequestInputs.builder()).build());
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
        public Builder promptCaching(UpdatePrivateEndpointPromptCaching value) {
            Json.put(json, "prompt_caching", value);
            return this;
        }

        /** Sets {@code prompt_caching}.  */
        public Builder promptCaching(UnaryOperator<UpdatePrivateEndpointPromptCaching.Builder> spec) {
            Json.put(json, "prompt_caching", spec.apply(UpdatePrivateEndpointPromptCaching.builder()).build());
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
        public Builder reasoning(UpdatePrivateEndpointSettingsRequestReasoning value) {
            Json.put(json, "reasoning", value);
            return this;
        }

        /** Sets {@code reasoning}.  */
        public Builder reasoning(UnaryOperator<UpdatePrivateEndpointSettingsRequestReasoning.Builder> spec) {
            Json.put(json, "reasoning", spec.apply(UpdatePrivateEndpointSettingsRequestReasoning.builder()).build());
            return this;
        }

        /** Sets {@code tool_choice}.  */
        public Builder toolChoice(UpdatePrivateEndpointSettingsRequestToolChoice value) {
            Json.put(json, "tool_choice", value);
            return this;
        }

        /** Sets {@code tool_choice}.  */
        public Builder toolChoice(UnaryOperator<UpdatePrivateEndpointSettingsRequestToolChoice.Builder> spec) {
            Json.put(json, "tool_choice", spec.apply(UpdatePrivateEndpointSettingsRequestToolChoice.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public UpdatePrivateEndpointSettingsRequest build() {

            return of(Json.copy(json));
        }
    }
}

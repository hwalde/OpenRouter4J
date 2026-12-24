package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 *
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class MessagesDeltaEventUsage extends JsonValue {

    private MessagesDeltaEventUsage(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesDeltaEventUsage of(Object raw) {
        return raw == null ? null : new MessagesDeltaEventUsage(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "cache_creation_input_tokens") && Json.has(raw, "cache_read_input_tokens") && Json.has(raw, "input_tokens") && Json.has(raw, "output_tokens") && Json.has(raw, "output_tokens_details") && Json.has(raw, "server_tool_use") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code cache_creation}, {@code null} (a list or map: empty) when absent
     */
    public AnthropicCacheCreation cacheCreation() {
        return get("cache_creation", AnthropicCacheCreation::of);
    }

    /**
     *
     *
     * @return JSON field {@code cache_creation_input_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long cacheCreationInputTokens() {
        return get("cache_creation_input_tokens", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code cache_read_input_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long cacheReadInputTokens() {
        return get("cache_read_input_tokens", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code input_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long inputTokens() {
        return get("input_tokens", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code iterations}, {@code null} (a list or map: empty) when absent
     */
    public List<AnthropicUsageIteration> iterations() {
        return getList("iterations", Json.list(AnthropicUsageIteration::of));
    }

    /**
     *
     *
     * @return JSON field {@code output_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long outputTokens() {
        return get("output_tokens", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code output_tokens_details}, {@code null} (a list or map: empty) when absent
     */
    public AnthropicOutputTokensDetails outputTokensDetails() {
        return get("output_tokens_details", AnthropicOutputTokensDetails::of);
    }

    /**
     *
     *
     * @return JSON field {@code server_tool_use}, {@code null} (a list or map: empty) when absent
     */
    public ORAnthropicServerToolUsage serverToolUse() {
        return get("server_tool_use", ORAnthropicServerToolUsage::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code cache_creation}.  */
        public Builder cacheCreation(AnthropicCacheCreation value) {
            Json.put(json, "cache_creation", value);
            return this;
        }

        /** Sets {@code cache_creation}.  */
        public Builder cacheCreation(UnaryOperator<AnthropicCacheCreation.Builder> spec) {
            Json.put(json, "cache_creation", spec.apply(AnthropicCacheCreation.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code cache_creation}. */
        public Builder cacheCreationNull() {
            json.put("cache_creation", JSONObject.NULL);
            return this;
        }

        /** Sets {@code cache_creation_input_tokens}.  */
        public Builder cacheCreationInputTokens(Long value) {
            Json.put(json, "cache_creation_input_tokens", value);
            return this;
        }

        /** Sets {@code cache_creation_input_tokens}.  */
        public Builder cacheCreationInputTokens(long value) {
            Json.put(json, "cache_creation_input_tokens", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code cache_creation_input_tokens}. */
        public Builder cacheCreationInputTokensNull() {
            json.put("cache_creation_input_tokens", JSONObject.NULL);
            return this;
        }

        /** Sets {@code cache_read_input_tokens}.  */
        public Builder cacheReadInputTokens(Long value) {
            Json.put(json, "cache_read_input_tokens", value);
            return this;
        }

        /** Sets {@code cache_read_input_tokens}.  */
        public Builder cacheReadInputTokens(long value) {
            Json.put(json, "cache_read_input_tokens", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code cache_read_input_tokens}. */
        public Builder cacheReadInputTokensNull() {
            json.put("cache_read_input_tokens", JSONObject.NULL);
            return this;
        }

        /** Sets {@code input_tokens}.  */
        public Builder inputTokens(Long value) {
            Json.put(json, "input_tokens", value);
            return this;
        }

        /** Sets {@code input_tokens}.  */
        public Builder inputTokens(long value) {
            Json.put(json, "input_tokens", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code input_tokens}. */
        public Builder inputTokensNull() {
            json.put("input_tokens", JSONObject.NULL);
            return this;
        }

        /** Sets {@code iterations}.  */
        public Builder iterations(List<AnthropicUsageIteration> value) {
            Json.put(json, "iterations", value);
            return this;
        }

        /** Sets {@code iterations}.  */
        public Builder iterations(AnthropicUsageIteration... values) {
            Json.put(json, "iterations", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code iterations}.  */
        public Builder addIteration(AnthropicUsageIteration value) {
            Json.add(json, "iterations", value);
            return this;
        }

        /** Adds one entry to {@code iterations}.  */
        public Builder addIteration(AnthropicCompactionUsageIteration value) {
            Json.add(json, "iterations", AnthropicUsageIteration.of(value));
            return this;
        }

        /** Adds one entry to {@code iterations}.  */
        public Builder addIteration(AnthropicMessageUsageIteration value) {
            Json.add(json, "iterations", AnthropicUsageIteration.of(value));
            return this;
        }

        /** Adds one entry to {@code iterations}.  */
        public Builder addIteration(AnthropicAdvisorMessageUsageIteration value) {
            Json.add(json, "iterations", AnthropicUsageIteration.of(value));
            return this;
        }

        /** Adds one entry to {@code iterations}.  */
        public Builder addIteration(AnthropicUnknownUsageIteration value) {
            Json.add(json, "iterations", AnthropicUsageIteration.of(value));
            return this;
        }

        /** Sets {@code output_tokens}.  */
        public Builder outputTokens(Long value) {
            Json.put(json, "output_tokens", value);
            return this;
        }

        /** Sets {@code output_tokens}.  */
        public Builder outputTokens(long value) {
            Json.put(json, "output_tokens", value);
            return this;
        }

        /** Sets {@code output_tokens_details}.  */
        public Builder outputTokensDetails(AnthropicOutputTokensDetails value) {
            Json.put(json, "output_tokens_details", value);
            return this;
        }

        /** Sets {@code output_tokens_details}.  */
        public Builder outputTokensDetails(UnaryOperator<AnthropicOutputTokensDetails.Builder> spec) {
            Json.put(json, "output_tokens_details", spec.apply(AnthropicOutputTokensDetails.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code output_tokens_details}. */
        public Builder outputTokensDetailsNull() {
            json.put("output_tokens_details", JSONObject.NULL);
            return this;
        }

        /** Sets {@code server_tool_use}.  */
        public Builder serverToolUse(ORAnthropicServerToolUsage value) {
            Json.put(json, "server_tool_use", value);
            return this;
        }

        /** Sets {@code server_tool_use}.  */
        public Builder serverToolUse(UnaryOperator<ORAnthropicServerToolUsage.Builder> spec) {
            Json.put(json, "server_tool_use", spec.apply(ORAnthropicServerToolUsage.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code server_tool_use}. */
        public Builder serverToolUseNull() {
            json.put("server_tool_use", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public MessagesDeltaEventUsage build() {

            Json.require(json, "cache_creation_input_tokens");

            Json.require(json, "cache_read_input_tokens");

            Json.require(json, "input_tokens");

            Json.require(json, "output_tokens");

            Json.require(json, "output_tokens_details");

            Json.require(json, "server_tool_use");

            return of(Json.copy(json));
        }
    }
}

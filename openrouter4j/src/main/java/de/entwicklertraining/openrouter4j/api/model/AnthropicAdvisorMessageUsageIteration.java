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
public final class AnthropicAdvisorMessageUsageIteration extends JsonValue {

    private AnthropicAdvisorMessageUsageIteration(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicAdvisorMessageUsageIteration of(Object raw) {
        return raw == null ? null : new AnthropicAdvisorMessageUsageIteration(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "advisor_message") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code cache_creation}, {@code null} (a list or map: empty) when absent
     */
    public AnthropicIterationCacheCreation cacheCreation() {
        return get("cache_creation", AnthropicIterationCacheCreation::of);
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
     * @return JSON field {@code output_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long outputTokens() {
        return get("output_tokens", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code model}, {@code null} (a list or map: empty) when absent
     */
    public String model() {
        return get("model", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "advisor_message");
        }

        /** Sets {@code cache_creation}.  */
        public Builder cacheCreation(AnthropicIterationCacheCreation value) {
            Json.put(json, "cache_creation", value);
            return this;
        }

        /** Sets {@code cache_creation}.  */
        public Builder cacheCreation(UnaryOperator<AnthropicIterationCacheCreation.Builder> spec) {
            Json.put(json, "cache_creation", spec.apply(AnthropicIterationCacheCreation.builder()).build());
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

        /** Sets {@code model}.  */
        public Builder model(String value) {
            Json.put(json, "model", value);
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public AnthropicAdvisorMessageUsageIteration build() {

            Json.require(json, "model");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

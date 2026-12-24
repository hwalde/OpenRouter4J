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
public final class OpenAIResponsesUsage extends JsonValue {

    private OpenAIResponsesUsage(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OpenAIResponsesUsage of(Object raw) {
        return raw == null ? null : new OpenAIResponsesUsage(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "input_tokens") && Json.has(raw, "input_tokens_details") && Json.has(raw, "output_tokens") && Json.has(raw, "output_tokens_details") && Json.has(raw, "total_tokens") && raw != null;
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
     * @return JSON field {@code input_tokens_details}, {@code null} (a list or map: empty) when absent
     */
    public OpenAIResponsesUsageInputTokensDetails inputTokensDetails() {
        return get("input_tokens_details", OpenAIResponsesUsageInputTokensDetails::of);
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
    public OpenAIResponsesUsageOutputTokensDetails outputTokensDetails() {
        return get("output_tokens_details", OpenAIResponsesUsageOutputTokensDetails::of);
    }

    /**
     *
     *
     * @return JSON field {@code total_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long totalTokens() {
        return get("total_tokens", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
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

        /** Sets {@code input_tokens_details}.  */
        public Builder inputTokensDetails(OpenAIResponsesUsageInputTokensDetails value) {
            Json.put(json, "input_tokens_details", value);
            return this;
        }

        /** Sets {@code input_tokens_details}.  */
        public Builder inputTokensDetails(UnaryOperator<OpenAIResponsesUsageInputTokensDetails.Builder> spec) {
            Json.put(json, "input_tokens_details", spec.apply(OpenAIResponsesUsageInputTokensDetails.builder()).build());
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
        public Builder outputTokensDetails(OpenAIResponsesUsageOutputTokensDetails value) {
            Json.put(json, "output_tokens_details", value);
            return this;
        }

        /** Sets {@code output_tokens_details}.  */
        public Builder outputTokensDetails(UnaryOperator<OpenAIResponsesUsageOutputTokensDetails.Builder> spec) {
            Json.put(json, "output_tokens_details", spec.apply(OpenAIResponsesUsageOutputTokensDetails.builder()).build());
            return this;
        }

        /** Sets {@code total_tokens}.  */
        public Builder totalTokens(Long value) {
            Json.put(json, "total_tokens", value);
            return this;
        }

        /** Sets {@code total_tokens}.  */
        public Builder totalTokens(long value) {
            Json.put(json, "total_tokens", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public OpenAIResponsesUsage build() {

            Json.require(json, "input_tokens");

            Json.require(json, "input_tokens_details");

            Json.require(json, "output_tokens");

            Json.require(json, "output_tokens_details");

            Json.require(json, "total_tokens");

            return of(Json.copy(json));
        }
    }
}

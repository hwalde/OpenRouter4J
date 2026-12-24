package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Aggregated usage statistics for the request
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class STTUsage extends JsonValue {

    private STTUsage(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static STTUsage of(Object raw) {
        return raw == null ? null : new STTUsage(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Total cost of the request in USD
     *
     * @return JSON field {@code cost}, {@code null} (a list or map: empty) when absent
     */
    public Double cost() {
        return get("cost", Json::number);
    }

    /**
     * Number of input tokens billed for this request
     *
     * @return JSON field {@code input_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long inputTokens() {
        return get("input_tokens", Json::integer);
    }

    /**
     * Number of output tokens generated
     *
     * @return JSON field {@code output_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long outputTokens() {
        return get("output_tokens", Json::integer);
    }

    /**
     * Duration of the input audio in seconds
     *
     * @return JSON field {@code seconds}, {@code null} (a list or map: empty) when absent
     */
    public Double seconds() {
        return get("seconds", Json::number);
    }

    /**
     * Total number of tokens used (input + output)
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

        /** Sets {@code cost}. Total cost of the request in USD */
        public Builder cost(Double value) {
            Json.put(json, "cost", value);
            return this;
        }

        /** Sets {@code cost}. Total cost of the request in USD */
        public Builder cost(double value) {
            Json.put(json, "cost", value);
            return this;
        }

        /** Sets {@code input_tokens}. Number of input tokens billed for this request */
        public Builder inputTokens(Long value) {
            Json.put(json, "input_tokens", value);
            return this;
        }

        /** Sets {@code input_tokens}. Number of input tokens billed for this request */
        public Builder inputTokens(long value) {
            Json.put(json, "input_tokens", value);
            return this;
        }

        /** Sets {@code output_tokens}. Number of output tokens generated */
        public Builder outputTokens(Long value) {
            Json.put(json, "output_tokens", value);
            return this;
        }

        /** Sets {@code output_tokens}. Number of output tokens generated */
        public Builder outputTokens(long value) {
            Json.put(json, "output_tokens", value);
            return this;
        }

        /** Sets {@code seconds}. Duration of the input audio in seconds */
        public Builder seconds(Double value) {
            Json.put(json, "seconds", value);
            return this;
        }

        /** Sets {@code seconds}. Duration of the input audio in seconds */
        public Builder seconds(double value) {
            Json.put(json, "seconds", value);
            return this;
        }

        /** Sets {@code total_tokens}. Total number of tokens used (input + output) */
        public Builder totalTokens(Long value) {
            Json.put(json, "total_tokens", value);
            return this;
        }

        /** Sets {@code total_tokens}. Total number of tokens used (input + output) */
        public Builder totalTokens(long value) {
            Json.put(json, "total_tokens", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public STTUsage build() {

            return of(Json.copy(json));
        }
    }
}

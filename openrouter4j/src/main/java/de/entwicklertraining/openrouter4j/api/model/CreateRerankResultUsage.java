package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Usage statistics
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateRerankResultUsage extends JsonValue {

    private CreateRerankResultUsage(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CreateRerankResultUsage of(Object raw) {
        return raw == null ? null : new CreateRerankResultUsage(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Cost of the request in credits
     *
     * @return JSON field {@code cost}, {@code null} (a list or map: empty) when absent
     */
    public Double cost() {
        return get("cost", Json::number);
    }

    /**
     * Number of search units consumed (Cohere billing)
     *
     * @return JSON field {@code search_units}, {@code null} (a list or map: empty) when absent
     */
    public Long searchUnits() {
        return get("search_units", Json::integer);
    }

    /**
     * Total number of tokens used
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

        /** Sets {@code cost}. Cost of the request in credits */
        public Builder cost(Double value) {
            Json.put(json, "cost", value);
            return this;
        }

        /** Sets {@code cost}. Cost of the request in credits */
        public Builder cost(double value) {
            Json.put(json, "cost", value);
            return this;
        }

        /** Sets {@code search_units}. Number of search units consumed (Cohere billing) */
        public Builder searchUnits(Long value) {
            Json.put(json, "search_units", value);
            return this;
        }

        /** Sets {@code search_units}. Number of search units consumed (Cohere billing) */
        public Builder searchUnits(long value) {
            Json.put(json, "search_units", value);
            return this;
        }

        /** Sets {@code total_tokens}. Total number of tokens used */
        public Builder totalTokens(Long value) {
            Json.put(json, "total_tokens", value);
            return this;
        }

        /** Sets {@code total_tokens}. Total number of tokens used */
        public Builder totalTokens(long value) {
            Json.put(json, "total_tokens", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public CreateRerankResultUsage build() {

            return of(Json.copy(json));
        }
    }
}

package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * OpenRouter pricing per token for this model. Null if pricing is unavailable.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UnifiedBenchmarkPricing extends JsonValue {

    private UnifiedBenchmarkPricing(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static UnifiedBenchmarkPricing of(Object raw) {
        return raw == null ? null : new UnifiedBenchmarkPricing(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "completion") && Json.has(raw, "prompt") && raw != null;
    }

    /**
     * Cost per output token (USD, decimal string).
     *
     * @return JSON field {@code completion}, {@code null} (a list or map: empty) when absent
     */
    public String completion() {
        return get("completion", Json::string);
    }

    /**
     * Cost per input token (USD, decimal string).
     *
     * @return JSON field {@code prompt}, {@code null} (a list or map: empty) when absent
     */
    public String prompt() {
        return get("prompt", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code completion}. Cost per output token (USD, decimal string). */
        public Builder completion(String value) {
            Json.put(json, "completion", value);
            return this;
        }

        /** Sets {@code prompt}. Cost per input token (USD, decimal string). */
        public Builder prompt(String value) {
            Json.put(json, "prompt", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public UnifiedBenchmarkPricing build() {

            Json.require(json, "completion");

            Json.require(json, "prompt");

            return of(Json.copy(json));
        }
    }
}

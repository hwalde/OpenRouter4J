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
public final class ExtractionsUsage extends JsonValue {

    private ExtractionsUsage(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ExtractionsUsage of(Object raw) {
        return raw == null ? null : new ExtractionsUsage(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "input_tokens") && Json.has(raw, "output_tokens") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code cost}, {@code null} (a list or map: empty) when absent
     */
    public Double cost() {
        return get("cost", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code image_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long imageTokens() {
        return get("image_tokens", Json::integer);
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
     * Number of upstream passes when the fields did not fit in one.
     *
     * @return JSON field {@code passes}, {@code null} (a list or map: empty) when absent
     */
    public Long passes() {
        return get("passes", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code schema_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long schemaTokens() {
        return get("schema_tokens", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code state_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long stateTokens() {
        return get("state_tokens", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code cost}.  */
        public Builder cost(Double value) {
            Json.put(json, "cost", value);
            return this;
        }

        /** Sets {@code cost}.  */
        public Builder cost(double value) {
            Json.put(json, "cost", value);
            return this;
        }

        /** Sets {@code image_tokens}.  */
        public Builder imageTokens(Long value) {
            Json.put(json, "image_tokens", value);
            return this;
        }

        /** Sets {@code image_tokens}.  */
        public Builder imageTokens(long value) {
            Json.put(json, "image_tokens", value);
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

        /** Sets {@code passes}. Number of upstream passes when the fields did not fit in one. */
        public Builder passes(Long value) {
            Json.put(json, "passes", value);
            return this;
        }

        /** Sets {@code passes}. Number of upstream passes when the fields did not fit in one. */
        public Builder passes(long value) {
            Json.put(json, "passes", value);
            return this;
        }

        /** Sets {@code schema_tokens}.  */
        public Builder schemaTokens(Long value) {
            Json.put(json, "schema_tokens", value);
            return this;
        }

        /** Sets {@code schema_tokens}.  */
        public Builder schemaTokens(long value) {
            Json.put(json, "schema_tokens", value);
            return this;
        }

        /** Sets {@code state_tokens}.  */
        public Builder stateTokens(Long value) {
            Json.put(json, "state_tokens", value);
            return this;
        }

        /** Sets {@code state_tokens}.  */
        public Builder stateTokens(long value) {
            Json.put(json, "state_tokens", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ExtractionsUsage build() {

            Json.require(json, "input_tokens");

            Json.require(json, "output_tokens");

            return of(Json.copy(json));
        }
    }
}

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
public final class DecisionsV1ResponseUsage extends JsonValue {

    private DecisionsV1ResponseUsage(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsV1ResponseUsage of(Object raw) {
        return raw == null ? null : new DecisionsV1ResponseUsage(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "input_tokens") && Json.has(raw, "output_tokens") && raw != null;
    }

    /**
     * What OpenRouter charges for the request, in credits. On a BYOK request this is the OpenRouter fee only.
     *
     * @return JSON field {@code cost}, {@code null} (a list or map: empty) when absent
     */
    public Double cost() {
        return get("cost", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code cost_details}, {@code null} (a list or map: empty) when absent
     */
    public CostDetails costDetails() {
        return get("cost_details", CostDetails::of);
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
     * @return JSON field {@code input_tokens_details}, {@code null} (a list or map: empty) when absent
     */
    public DecisionsUsageInputTokensDetails inputTokensDetails() {
        return get("input_tokens_details", DecisionsUsageInputTokensDetails::of);
    }

    /**
     * Whether a request was made using a Bring Your Own Key configuration
     *
     * @return JSON field {@code is_byok}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isByok() {
        return get("is_byok", Json::bool);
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

        /** Sets {@code cost}. What OpenRouter charges for the request, in credits. On a BYOK request this is the OpenRouter fee only. */
        public Builder cost(Double value) {
            Json.put(json, "cost", value);
            return this;
        }

        /** Sets {@code cost}. What OpenRouter charges for the request, in credits. On a BYOK request this is the OpenRouter fee only. */
        public Builder cost(double value) {
            Json.put(json, "cost", value);
            return this;
        }

        /** Sets {@code cost_details}.  */
        public Builder costDetails(CostDetails value) {
            Json.put(json, "cost_details", value);
            return this;
        }

        /** Sets {@code cost_details}.  */
        public Builder costDetails(UnaryOperator<CostDetails.Builder> spec) {
            Json.put(json, "cost_details", spec.apply(CostDetails.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code cost_details}. */
        public Builder costDetailsNull() {
            json.put("cost_details", JSONObject.NULL);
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

        /** Sets {@code input_tokens_details}.  */
        public Builder inputTokensDetails(DecisionsUsageInputTokensDetails value) {
            Json.put(json, "input_tokens_details", value);
            return this;
        }

        /** Sets {@code input_tokens_details}.  */
        public Builder inputTokensDetails(UnaryOperator<DecisionsUsageInputTokensDetails.Builder> spec) {
            Json.put(json, "input_tokens_details", spec.apply(DecisionsUsageInputTokensDetails.builder()).build());
            return this;
        }

        /** Sets {@code is_byok}. Whether a request was made using a Bring Your Own Key configuration */
        public Builder isByok(Boolean value) {
            Json.put(json, "is_byok", value);
            return this;
        }

        /** Sets {@code is_byok}. Whether a request was made using a Bring Your Own Key configuration */
        public Builder isByok(boolean value) {
            Json.put(json, "is_byok", value);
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

        public DecisionsV1ResponseUsage build() {

            Json.require(json, "input_tokens");

            Json.require(json, "output_tokens");

            return of(Json.copy(json));
        }
    }
}

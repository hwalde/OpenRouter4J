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
public final class DecisionsResponseUsage extends JsonValue {

    private DecisionsResponseUsage(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsResponseUsage of(Object raw) {
        return raw == null ? null : new DecisionsResponseUsage(Json.wire(raw));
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

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public DecisionsResponseUsage build() {

            Json.require(json, "input_tokens");

            Json.require(json, "output_tokens");

            return of(Json.copy(json));
        }
    }
}

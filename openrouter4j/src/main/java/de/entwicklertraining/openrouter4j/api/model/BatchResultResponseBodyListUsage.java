package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Token usage statistics
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class BatchResultResponseBodyListUsage extends JsonValue {

    private BatchResultResponseBodyListUsage(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchResultResponseBodyListUsage of(Object raw) {
        return raw == null ? null : new BatchResultResponseBodyListUsage(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "prompt_tokens") && Json.has(raw, "total_tokens") && raw != null;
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
     *
     *
     * @return JSON field {@code cost_details}, {@code null} (a list or map: empty) when absent
     */
    public CostDetails costDetails() {
        return get("cost_details", CostDetails::of);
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
     * Number of tokens in the input
     *
     * @return JSON field {@code prompt_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long promptTokens() {
        return get("prompt_tokens", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code prompt_tokens_details}, {@code null} (a list or map: empty) when absent
     */
    public BatchResultResponseBodyListUsagePromptTokensDetails promptTokensDetails() {
        return get("prompt_tokens_details", BatchResultResponseBodyListUsagePromptTokensDetails::of);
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

        /** Sets {@code prompt_tokens}. Number of tokens in the input */
        public Builder promptTokens(Long value) {
            Json.put(json, "prompt_tokens", value);
            return this;
        }

        /** Sets {@code prompt_tokens}. Number of tokens in the input */
        public Builder promptTokens(long value) {
            Json.put(json, "prompt_tokens", value);
            return this;
        }

        /** Sets {@code prompt_tokens_details}.  */
        public Builder promptTokensDetails(BatchResultResponseBodyListUsagePromptTokensDetails value) {
            Json.put(json, "prompt_tokens_details", value);
            return this;
        }

        /** Sets {@code prompt_tokens_details}.  */
        public Builder promptTokensDetails(UnaryOperator<BatchResultResponseBodyListUsagePromptTokensDetails.Builder> spec) {
            Json.put(json, "prompt_tokens_details", spec.apply(BatchResultResponseBodyListUsagePromptTokensDetails.builder()).build());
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

        public BatchResultResponseBodyListUsage build() {

            Json.require(json, "prompt_tokens");

            Json.require(json, "total_tokens");

            return of(Json.copy(json));
        }
    }
}

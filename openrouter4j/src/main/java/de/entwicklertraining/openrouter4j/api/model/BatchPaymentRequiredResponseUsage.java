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
public final class BatchPaymentRequiredResponseUsage extends JsonValue {

    private BatchPaymentRequiredResponseUsage(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchPaymentRequiredResponseUsage of(Object raw) {
        return raw == null ? null : new BatchPaymentRequiredResponseUsage(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "completion_tokens") && Json.has(raw, "prompt_tokens") && Json.has(raw, "total_tokens") && raw != null;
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
     * The tokens generated
     *
     * @return JSON field {@code completion_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long completionTokens() {
        return get("completion_tokens", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code completion_tokens_details}, {@code null} (a list or map: empty) when absent
     */
    public BatchPaymentRequiredResponseUsageCompletionTokensDetails completionTokensDetails() {
        return get("completion_tokens_details", BatchPaymentRequiredResponseUsageCompletionTokensDetails::of);
    }

    /**
     * Cost of the completion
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
     *
     *
     * @return JSON field {@code iterations}, {@code null} (a list or map: empty) when absent
     */
    public List<AnthropicUsageIteration> iterations() {
        return getList("iterations", Json.list(AnthropicUsageIteration::of));
    }

    /**
     * Including images, input audio, and tools if any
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
    public BatchPaymentRequiredResponseUsagePromptTokensDetails promptTokensDetails() {
        return get("prompt_tokens_details", BatchPaymentRequiredResponseUsagePromptTokensDetails::of);
    }

    /**
     *
     *
     * @return JSON field {@code server_tool_use}, {@code null} (a list or map: empty) when absent
     */
    public BatchPaymentRequiredResponseUsageServerToolUse serverToolUse() {
        return get("server_tool_use", BatchPaymentRequiredResponseUsageServerToolUse::of);
    }

    /**
     * The service tier used by the upstream provider for this request
     *
     * @return JSON field {@code service_tier}, {@code null} (a list or map: empty) when absent
     */
    public String serviceTier() {
        return get("service_tier", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code speed}, {@code null} (a list or map: empty) when absent
     */
    public AnthropicSpeed speed() {
        return get("speed", AnthropicSpeed::of);
    }

    /**
     * Sum of the above two fields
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

        /** Sets {@code completion_tokens}. The tokens generated */
        public Builder completionTokens(Long value) {
            Json.put(json, "completion_tokens", value);
            return this;
        }

        /** Sets {@code completion_tokens}. The tokens generated */
        public Builder completionTokens(long value) {
            Json.put(json, "completion_tokens", value);
            return this;
        }

        /** Sets {@code completion_tokens_details}.  */
        public Builder completionTokensDetails(BatchPaymentRequiredResponseUsageCompletionTokensDetails value) {
            Json.put(json, "completion_tokens_details", value);
            return this;
        }

        /** Sets {@code completion_tokens_details}.  */
        public Builder completionTokensDetails(UnaryOperator<BatchPaymentRequiredResponseUsageCompletionTokensDetails.Builder> spec) {
            Json.put(json, "completion_tokens_details", spec.apply(BatchPaymentRequiredResponseUsageCompletionTokensDetails.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code completion_tokens_details}. */
        public Builder completionTokensDetailsNull() {
            json.put("completion_tokens_details", JSONObject.NULL);
            return this;
        }

        /** Sets {@code cost}. Cost of the completion */
        public Builder cost(Double value) {
            Json.put(json, "cost", value);
            return this;
        }

        /** Sets {@code cost}. Cost of the completion */
        public Builder cost(double value) {
            Json.put(json, "cost", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code cost}. */
        public Builder costNull() {
            json.put("cost", JSONObject.NULL);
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

        /** Sends an explicit JSON {@code null} for {@code iterations}. */
        public Builder iterationsNull() {
            json.put("iterations", JSONObject.NULL);
            return this;
        }

        /** Sets {@code prompt_tokens}. Including images, input audio, and tools if any */
        public Builder promptTokens(Long value) {
            Json.put(json, "prompt_tokens", value);
            return this;
        }

        /** Sets {@code prompt_tokens}. Including images, input audio, and tools if any */
        public Builder promptTokens(long value) {
            Json.put(json, "prompt_tokens", value);
            return this;
        }

        /** Sets {@code prompt_tokens_details}.  */
        public Builder promptTokensDetails(BatchPaymentRequiredResponseUsagePromptTokensDetails value) {
            Json.put(json, "prompt_tokens_details", value);
            return this;
        }

        /** Sets {@code prompt_tokens_details}.  */
        public Builder promptTokensDetails(UnaryOperator<BatchPaymentRequiredResponseUsagePromptTokensDetails.Builder> spec) {
            Json.put(json, "prompt_tokens_details", spec.apply(BatchPaymentRequiredResponseUsagePromptTokensDetails.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code prompt_tokens_details}. */
        public Builder promptTokensDetailsNull() {
            json.put("prompt_tokens_details", JSONObject.NULL);
            return this;
        }

        /** Sets {@code server_tool_use}.  */
        public Builder serverToolUse(BatchPaymentRequiredResponseUsageServerToolUse value) {
            Json.put(json, "server_tool_use", value);
            return this;
        }

        /** Sets {@code server_tool_use}.  */
        public Builder serverToolUse(UnaryOperator<BatchPaymentRequiredResponseUsageServerToolUse.Builder> spec) {
            Json.put(json, "server_tool_use", spec.apply(BatchPaymentRequiredResponseUsageServerToolUse.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code server_tool_use}. */
        public Builder serverToolUseNull() {
            json.put("server_tool_use", JSONObject.NULL);
            return this;
        }

        /** Sets {@code service_tier}. The service tier used by the upstream provider for this request */
        public Builder serviceTier(String value) {
            Json.put(json, "service_tier", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code service_tier}. */
        public Builder serviceTierNull() {
            json.put("service_tier", JSONObject.NULL);
            return this;
        }

        /** Sets {@code speed}.  */
        public Builder speed(AnthropicSpeed value) {
            Json.put(json, "speed", value);
            return this;
        }

        /** Sets {@code speed}.  */
        public Builder speed(String value) {
            Json.put(json, "speed", AnthropicSpeed.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code speed}. */
        public Builder speedNull() {
            json.put("speed", JSONObject.NULL);
            return this;
        }

        /** Sets {@code total_tokens}. Sum of the above two fields */
        public Builder totalTokens(Long value) {
            Json.put(json, "total_tokens", value);
            return this;
        }

        /** Sets {@code total_tokens}. Sum of the above two fields */
        public Builder totalTokens(long value) {
            Json.put(json, "total_tokens", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BatchPaymentRequiredResponseUsage build() {

            Json.require(json, "completion_tokens");

            Json.require(json, "prompt_tokens");

            Json.require(json, "total_tokens");

            return of(Json.copy(json));
        }
    }
}

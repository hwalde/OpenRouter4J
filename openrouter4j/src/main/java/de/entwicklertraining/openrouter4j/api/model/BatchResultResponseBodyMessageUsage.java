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
public final class BatchResultResponseBodyMessageUsage extends JsonValue {

    private BatchResultResponseBodyMessageUsage(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchResultResponseBodyMessageUsage of(Object raw) {
        return raw == null ? null : new BatchResultResponseBodyMessageUsage(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "cache_creation") && Json.has(raw, "cache_creation_input_tokens") && Json.has(raw, "cache_read_input_tokens") && Json.has(raw, "inference_geo") && Json.has(raw, "input_tokens") && Json.has(raw, "output_tokens") && Json.has(raw, "output_tokens_details") && Json.has(raw, "server_tool_use") && Json.has(raw, "service_tier") && raw != null;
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
     * @return JSON field {@code deferred_tools_details}, {@code null} (a list or map: empty) when absent
     */
    public BatchResultResponseBodyMessageUsageDeferredToolsDetails deferredToolsDetails() {
        return get("deferred_tools_details", BatchResultResponseBodyMessageUsageDeferredToolsDetails::of);
    }

    /**
     *
     *
     * @return JSON field {@code inference_geo}, {@code null} (a list or map: empty) when absent
     */
    public String inferenceGeo() {
        return get("inference_geo", Json::string);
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
    public AnthropicOutputTokensDetails outputTokensDetails() {
        return get("output_tokens_details", AnthropicOutputTokensDetails::of);
    }

    /**
     *
     *
     * @return JSON field {@code server_tool_use}, {@code null} (a list or map: empty) when absent
     */
    public ORAnthropicServerToolUsage serverToolUse() {
        return get("server_tool_use", ORAnthropicServerToolUsage::of);
    }

    /**
     *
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

        /** Sends an explicit JSON {@code null} for {@code cache_creation_input_tokens}. */
        public Builder cacheCreationInputTokensNull() {
            json.put("cache_creation_input_tokens", JSONObject.NULL);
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

        /** Sends an explicit JSON {@code null} for {@code cache_read_input_tokens}. */
        public Builder cacheReadInputTokensNull() {
            json.put("cache_read_input_tokens", JSONObject.NULL);
            return this;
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

        /** Sets {@code deferred_tools_details}.  */
        public Builder deferredToolsDetails(BatchResultResponseBodyMessageUsageDeferredToolsDetails value) {
            Json.put(json, "deferred_tools_details", value);
            return this;
        }

        /** Sets {@code deferred_tools_details}.  */
        public Builder deferredToolsDetails(UnaryOperator<BatchResultResponseBodyMessageUsageDeferredToolsDetails.Builder> spec) {
            Json.put(json, "deferred_tools_details", spec.apply(BatchResultResponseBodyMessageUsageDeferredToolsDetails.builder()).build());
            return this;
        }

        /** Sets {@code inference_geo}.  */
        public Builder inferenceGeo(String value) {
            Json.put(json, "inference_geo", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code inference_geo}. */
        public Builder inferenceGeoNull() {
            json.put("inference_geo", JSONObject.NULL);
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

        /** Sets {@code is_byok}.  */
        public Builder isByok(Boolean value) {
            Json.put(json, "is_byok", value);
            return this;
        }

        /** Sets {@code is_byok}.  */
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
        public Builder outputTokensDetails(AnthropicOutputTokensDetails value) {
            Json.put(json, "output_tokens_details", value);
            return this;
        }

        /** Sets {@code output_tokens_details}.  */
        public Builder outputTokensDetails(UnaryOperator<AnthropicOutputTokensDetails.Builder> spec) {
            Json.put(json, "output_tokens_details", spec.apply(AnthropicOutputTokensDetails.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code output_tokens_details}. */
        public Builder outputTokensDetailsNull() {
            json.put("output_tokens_details", JSONObject.NULL);
            return this;
        }

        /** Sets {@code server_tool_use}.  */
        public Builder serverToolUse(ORAnthropicServerToolUsage value) {
            Json.put(json, "server_tool_use", value);
            return this;
        }

        /** Sets {@code server_tool_use}.  */
        public Builder serverToolUse(UnaryOperator<ORAnthropicServerToolUsage.Builder> spec) {
            Json.put(json, "server_tool_use", spec.apply(ORAnthropicServerToolUsage.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code server_tool_use}. */
        public Builder serverToolUseNull() {
            json.put("server_tool_use", JSONObject.NULL);
            return this;
        }

        /** Sets {@code service_tier}.  */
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

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BatchResultResponseBodyMessageUsage build() {

            Json.require(json, "cache_creation");

            Json.require(json, "cache_creation_input_tokens");

            Json.require(json, "cache_read_input_tokens");

            Json.require(json, "inference_geo");

            Json.require(json, "input_tokens");

            Json.require(json, "output_tokens");

            Json.require(json, "output_tokens_details");

            Json.require(json, "server_tool_use");

            Json.require(json, "service_tier");

            return of(Json.copy(json));
        }
    }
}

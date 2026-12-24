package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Token usage information for the response
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class Usage extends JsonValue {

    private Usage(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static Usage of(Object raw) {
        return raw == null ? null : new Usage(Json.wire(raw));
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
    public UsageObjectCostDetails costDetails() {
        return get("cost_details", UsageObjectCostDetails::of);
    }

    /**
     *
     *
     * @return JSON field {@code deferred_tools_details}, {@code null} (a list or map: empty) when absent
     */
    public DeferredToolsDetails deferredToolsDetails() {
        return get("deferred_tools_details", DeferredToolsDetails::of);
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
     * @return JSON field {@code server_tool_use_details}, {@code null} (a list or map: empty) when absent
     */
    public ServerToolUseDetails serverToolUseDetails() {
        return get("server_tool_use_details", ServerToolUseDetails::of);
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
        public Builder costDetails(UsageObjectCostDetails value) {
            Json.put(json, "cost_details", value);
            return this;
        }

        /** Sets {@code cost_details}.  */
        public Builder costDetails(UnaryOperator<UsageObjectCostDetails.Builder> spec) {
            Json.put(json, "cost_details", spec.apply(UsageObjectCostDetails.builder()).build());
            return this;
        }

        /** Sets {@code deferred_tools_details}.  */
        public Builder deferredToolsDetails(DeferredToolsDetails value) {
            Json.put(json, "deferred_tools_details", value);
            return this;
        }

        /** Sets {@code deferred_tools_details}.  */
        public Builder deferredToolsDetails(UnaryOperator<DeferredToolsDetails.Builder> spec) {
            Json.put(json, "deferred_tools_details", spec.apply(DeferredToolsDetails.builder()).build());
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

        /** Sets {@code server_tool_use_details}.  */
        public Builder serverToolUseDetails(ServerToolUseDetails value) {
            Json.put(json, "server_tool_use_details", value);
            return this;
        }

        /** Sets {@code server_tool_use_details}.  */
        public Builder serverToolUseDetails(UnaryOperator<ServerToolUseDetails.Builder> spec) {
            Json.put(json, "server_tool_use_details", spec.apply(ServerToolUseDetails.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code server_tool_use_details}. */
        public Builder serverToolUseDetailsNull() {
            json.put("server_tool_use_details", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public Usage build() {

            Json.require(json, "input_tokens");

            Json.require(json, "input_tokens_details");

            Json.require(json, "output_tokens");

            Json.require(json, "output_tokens_details");

            Json.require(json, "total_tokens");

            return of(Json.copy(json));
        }
    }
}

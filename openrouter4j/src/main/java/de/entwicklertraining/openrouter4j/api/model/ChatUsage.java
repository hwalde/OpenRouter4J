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
public final class ChatUsage extends JsonValue {

    private ChatUsage(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatUsage of(Object raw) {
        return raw == null ? null : new ChatUsage(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "completion_tokens") && Json.has(raw, "prompt_tokens") && Json.has(raw, "total_tokens") && raw != null;
    }

    /**
     * Number of tokens in the completion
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
    public ChatUsageCompletionTokensDetails completionTokensDetails() {
        return get("completion_tokens_details", ChatUsageCompletionTokensDetails::of);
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
     * Number of tokens in the prompt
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
    public ChatUsagePromptTokensDetails promptTokensDetails() {
        return get("prompt_tokens_details", ChatUsagePromptTokensDetails::of);
    }

    /**
     *
     *
     * @return JSON field {@code server_tool_use_details}, {@code null} (a list or map: empty) when absent
     */
    public ServerToolUseDetails serverToolUseDetails() {
        return get("server_tool_use_details", ServerToolUseDetails::of);
    }

    /**
     * Total number of tokens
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

        /** Sets {@code completion_tokens}. Number of tokens in the completion */
        public Builder completionTokens(Long value) {
            Json.put(json, "completion_tokens", value);
            return this;
        }

        /** Sets {@code completion_tokens}. Number of tokens in the completion */
        public Builder completionTokens(long value) {
            Json.put(json, "completion_tokens", value);
            return this;
        }

        /** Sets {@code completion_tokens_details}.  */
        public Builder completionTokensDetails(ChatUsageCompletionTokensDetails value) {
            Json.put(json, "completion_tokens_details", value);
            return this;
        }

        /** Sets {@code completion_tokens_details}.  */
        public Builder completionTokensDetails(UnaryOperator<ChatUsageCompletionTokensDetails.Builder> spec) {
            Json.put(json, "completion_tokens_details", spec.apply(ChatUsageCompletionTokensDetails.builder()).build());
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

        /** Sets {@code prompt_tokens}. Number of tokens in the prompt */
        public Builder promptTokens(Long value) {
            Json.put(json, "prompt_tokens", value);
            return this;
        }

        /** Sets {@code prompt_tokens}. Number of tokens in the prompt */
        public Builder promptTokens(long value) {
            Json.put(json, "prompt_tokens", value);
            return this;
        }

        /** Sets {@code prompt_tokens_details}.  */
        public Builder promptTokensDetails(ChatUsagePromptTokensDetails value) {
            Json.put(json, "prompt_tokens_details", value);
            return this;
        }

        /** Sets {@code prompt_tokens_details}.  */
        public Builder promptTokensDetails(UnaryOperator<ChatUsagePromptTokensDetails.Builder> spec) {
            Json.put(json, "prompt_tokens_details", spec.apply(ChatUsagePromptTokensDetails.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code prompt_tokens_details}. */
        public Builder promptTokensDetailsNull() {
            json.put("prompt_tokens_details", JSONObject.NULL);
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

        /** Sets {@code total_tokens}. Total number of tokens */
        public Builder totalTokens(Long value) {
            Json.put(json, "total_tokens", value);
            return this;
        }

        /** Sets {@code total_tokens}. Total number of tokens */
        public Builder totalTokens(long value) {
            Json.put(json, "total_tokens", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ChatUsage build() {

            Json.require(json, "completion_tokens");

            Json.require(json, "prompt_tokens");

            Json.require(json, "total_tokens");

            return of(Json.copy(json));
        }
    }
}

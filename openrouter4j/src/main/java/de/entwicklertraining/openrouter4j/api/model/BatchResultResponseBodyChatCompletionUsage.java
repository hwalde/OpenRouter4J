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
public final class BatchResultResponseBodyChatCompletionUsage extends JsonValue {

    private BatchResultResponseBodyChatCompletionUsage(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchResultResponseBodyChatCompletionUsage of(Object raw) {
        return raw == null ? null : new BatchResultResponseBodyChatCompletionUsage(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "completion_tokens") && Json.has(raw, "prompt_tokens") && Json.has(raw, "total_tokens") && raw != null;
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
    public BatchResultResponseBodyChatCompletionUsageCompletionTokensDetails completionTokensDetails() {
        return get("completion_tokens_details", BatchResultResponseBodyChatCompletionUsageCompletionTokensDetails::of);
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
    public BatchResultResponseBodyChatCompletionUsagePromptTokensDetails promptTokensDetails() {
        return get("prompt_tokens_details", BatchResultResponseBodyChatCompletionUsagePromptTokensDetails::of);
    }

    /**
     *
     *
     * @return JSON field {@code server_tool_use}, {@code null} (a list or map: empty) when absent
     */
    public BatchResultResponseBodyChatCompletionUsageServerToolUse serverToolUse() {
        return get("server_tool_use", BatchResultResponseBodyChatCompletionUsageServerToolUse::of);
    }

    /**
     *
     *
     * @return JSON field {@code server_tool_use_details}, {@code null} (a list or map: empty) when absent
     */
    public BatchResultResponseBodyChatCompletionUsageServerToolUseDetails serverToolUseDetails() {
        return get("server_tool_use_details", BatchResultResponseBodyChatCompletionUsageServerToolUseDetails::of);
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
        public Builder completionTokensDetails(BatchResultResponseBodyChatCompletionUsageCompletionTokensDetails value) {
            Json.put(json, "completion_tokens_details", value);
            return this;
        }

        /** Sets {@code completion_tokens_details}.  */
        public Builder completionTokensDetails(UnaryOperator<BatchResultResponseBodyChatCompletionUsageCompletionTokensDetails.Builder> spec) {
            Json.put(json, "completion_tokens_details", spec.apply(BatchResultResponseBodyChatCompletionUsageCompletionTokensDetails.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code completion_tokens_details}. */
        public Builder completionTokensDetailsNull() {
            json.put("completion_tokens_details", JSONObject.NULL);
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
        public Builder promptTokensDetails(BatchResultResponseBodyChatCompletionUsagePromptTokensDetails value) {
            Json.put(json, "prompt_tokens_details", value);
            return this;
        }

        /** Sets {@code prompt_tokens_details}.  */
        public Builder promptTokensDetails(UnaryOperator<BatchResultResponseBodyChatCompletionUsagePromptTokensDetails.Builder> spec) {
            Json.put(json, "prompt_tokens_details", spec.apply(BatchResultResponseBodyChatCompletionUsagePromptTokensDetails.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code prompt_tokens_details}. */
        public Builder promptTokensDetailsNull() {
            json.put("prompt_tokens_details", JSONObject.NULL);
            return this;
        }

        /** Sets {@code server_tool_use}.  */
        public Builder serverToolUse(BatchResultResponseBodyChatCompletionUsageServerToolUse value) {
            Json.put(json, "server_tool_use", value);
            return this;
        }

        /** Sets {@code server_tool_use}.  */
        public Builder serverToolUse(UnaryOperator<BatchResultResponseBodyChatCompletionUsageServerToolUse.Builder> spec) {
            Json.put(json, "server_tool_use", spec.apply(BatchResultResponseBodyChatCompletionUsageServerToolUse.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code server_tool_use}. */
        public Builder serverToolUseNull() {
            json.put("server_tool_use", JSONObject.NULL);
            return this;
        }

        /** Sets {@code server_tool_use_details}.  */
        public Builder serverToolUseDetails(BatchResultResponseBodyChatCompletionUsageServerToolUseDetails value) {
            Json.put(json, "server_tool_use_details", value);
            return this;
        }

        /** Sets {@code server_tool_use_details}.  */
        public Builder serverToolUseDetails(UnaryOperator<BatchResultResponseBodyChatCompletionUsageServerToolUseDetails.Builder> spec) {
            Json.put(json, "server_tool_use_details", spec.apply(BatchResultResponseBodyChatCompletionUsageServerToolUseDetails.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code server_tool_use_details}. */
        public Builder serverToolUseDetailsNull() {
            json.put("server_tool_use_details", JSONObject.NULL);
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

        public BatchResultResponseBodyChatCompletionUsage build() {

            Json.require(json, "completion_tokens");

            Json.require(json, "prompt_tokens");

            Json.require(json, "total_tokens");

            return of(Json.copy(json));
        }
    }
}

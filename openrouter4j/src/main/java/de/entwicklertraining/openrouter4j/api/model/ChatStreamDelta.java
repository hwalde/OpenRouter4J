package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Delta changes in streaming response
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatStreamDelta extends JsonValue {

    private ChatStreamDelta(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatStreamDelta of(Object raw) {
        return raw == null ? null : new ChatStreamDelta(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Audio output data
     *
     * @return JSON field {@code audio}, {@code null} (a list or map: empty) when absent
     */
    public ChatAudioOutput audio() {
        return get("audio", ChatAudioOutput::of);
    }

    /**
     * Message content delta
     *
     * @return JSON field {@code content}, {@code null} (a list or map: empty) when absent
     */
    public String content() {
        return get("content", Json::string);
    }

    /**
     * Reasoning content delta
     *
     * @return JSON field {@code reasoning}, {@code null} (a list or map: empty) when absent
     */
    public String reasoning() {
        return get("reasoning", Json::string);
    }

    /**
     * Reasoning details for extended thinking models
     *
     * @return JSON field {@code reasoning_details}, {@code null} (a list or map: empty) when absent
     */
    public List<ReasoningDetailUnion> reasoningDetails() {
        return getList("reasoning_details", Json.list(ReasoningDetailUnion::of));
    }

    /**
     * Refusal message delta
     *
     * @return JSON field {@code refusal}, {@code null} (a list or map: empty) when absent
     */
    public String refusal() {
        return get("refusal", Json::string);
    }

    /**
     * The role of the message author
     *
     * @return JSON field {@code role}, {@code null} (a list or map: empty) when absent
     */
    public String role() {
        return get("role", Json::string);
    }

    /**
     * Tool calls delta
     *
     * @return JSON field {@code tool_calls}, {@code null} (a list or map: empty) when absent
     */
    public List<ChatStreamToolCall> toolCalls() {
        return getList("tool_calls", Json.list(ChatStreamToolCall::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code audio}. Audio output data */
        public Builder audio(ChatAudioOutput value) {
            Json.put(json, "audio", value);
            return this;
        }

        /** Sets {@code audio}. Audio output data */
        public Builder audio(UnaryOperator<ChatAudioOutput.Builder> spec) {
            Json.put(json, "audio", spec.apply(ChatAudioOutput.builder()).build());
            return this;
        }

        /** Sets {@code content}. Message content delta */
        public Builder content(String value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code content}. */
        public Builder contentNull() {
            json.put("content", JSONObject.NULL);
            return this;
        }

        /** Sets {@code reasoning}. Reasoning content delta */
        public Builder reasoning(String value) {
            Json.put(json, "reasoning", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code reasoning}. */
        public Builder reasoningNull() {
            json.put("reasoning", JSONObject.NULL);
            return this;
        }

        /** Sets {@code reasoning_details}. Reasoning details for extended thinking models */
        public Builder reasoningDetails(List<ReasoningDetailUnion> value) {
            Json.put(json, "reasoning_details", value);
            return this;
        }

        /** Sets {@code reasoning_details}. Reasoning details for extended thinking models */
        public Builder reasoningDetails(ReasoningDetailUnion... values) {
            Json.put(json, "reasoning_details", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code reasoning_details}. Reasoning details for extended thinking models */
        public Builder addReasoningDetail(ReasoningDetailUnion value) {
            Json.add(json, "reasoning_details", value);
            return this;
        }

        /** Adds one entry to {@code reasoning_details}. Reasoning details for extended thinking models */
        public Builder addReasoningDetail(ReasoningDetailSummary value) {
            Json.add(json, "reasoning_details", ReasoningDetailUnion.of(value));
            return this;
        }

        /** Adds one entry to {@code reasoning_details}. Reasoning details for extended thinking models */
        public Builder addReasoningDetail(ReasoningDetailEncrypted value) {
            Json.add(json, "reasoning_details", ReasoningDetailUnion.of(value));
            return this;
        }

        /** Adds one entry to {@code reasoning_details}. Reasoning details for extended thinking models */
        public Builder addReasoningDetail(ReasoningDetailText value) {
            Json.add(json, "reasoning_details", ReasoningDetailUnion.of(value));
            return this;
        }

        /** Adds one entry to {@code reasoning_details}. Reasoning details for extended thinking models */
        public Builder addReasoningDetail(ReasoningDetailServerToolCall value) {
            Json.add(json, "reasoning_details", ReasoningDetailUnion.of(value));
            return this;
        }

        /** Sets {@code refusal}. Refusal message delta */
        public Builder refusal(String value) {
            Json.put(json, "refusal", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code refusal}. */
        public Builder refusalNull() {
            json.put("refusal", JSONObject.NULL);
            return this;
        }

        /** Sets {@code role}. The role of the message author */
        public Builder role(String value) {
            Json.put(json, "role", value);
            return this;
        }

        /** Sets {@code tool_calls}. Tool calls delta */
        public Builder toolCalls(List<ChatStreamToolCall> value) {
            Json.put(json, "tool_calls", value);
            return this;
        }

        /** Sets {@code tool_calls}. Tool calls delta */
        public Builder toolCalls(ChatStreamToolCall... values) {
            Json.put(json, "tool_calls", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code tool_calls}. Tool calls delta */
        public Builder addToolCall(ChatStreamToolCall value) {
            Json.add(json, "tool_calls", value);
            return this;
        }

        /** Adds one entry to {@code tool_calls}. Tool calls delta */
        public Builder addToolCall(UnaryOperator<ChatStreamToolCall.Builder> spec) {
            Json.add(json, "tool_calls", spec.apply(ChatStreamToolCall.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ChatStreamDelta build() {

            return of(Json.copy(json));
        }
    }
}

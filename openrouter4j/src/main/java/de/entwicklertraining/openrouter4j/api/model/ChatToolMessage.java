package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Tool response message
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatToolMessage extends JsonValue {

    private ChatToolMessage(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatToolMessage of(Object raw) {
        return raw == null ? null : new ChatToolMessage(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "role", "tool") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code content}, {@code null} (a list or map: empty) when absent
     */
    public ChatToolMessageContent content() {
        return get("content", ChatToolMessageContent::of);
    }

    /**
     *
     *
     * @return JSON field {@code role}, {@code null} (a list or map: empty) when absent
     */
    public String role() {
        return get("role", Json::string);
    }

    /**
     * ID of the assistant message tool call this message responds to
     *
     * @return JSON field {@code tool_call_id}, {@code null} (a list or map: empty) when absent
     */
    public String toolCallId() {
        return get("tool_call_id", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("role", "tool");
        }

        /** Sets {@code content}.  */
        public Builder content(ChatToolMessageContent value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(String value) {
            Json.put(json, "content", ChatToolMessageContent.of(value));
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(List<ChatContentItems> value) {
            Json.put(json, "content", ChatToolMessageContent.ofListChatContentItems(value));
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(ChatContentItems... values) {
            Json.put(json, "content", ChatToolMessageContent.ofListChatContentItems(java.util.Arrays.asList(values)));
            return this;
        }

        /** Sets {@code role}.  */
        public Builder role(String value) {
            Json.put(json, "role", value);
            return this;
        }

        /** Sets {@code tool_call_id}. ID of the assistant message tool call this message responds to */
        public Builder toolCallId(String value) {
            Json.put(json, "tool_call_id", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ChatToolMessage build() {

            Json.require(json, "content");

            Json.require(json, "role");

            Json.require(json, "tool_call_id");

            return of(Json.copy(json));
        }
    }
}

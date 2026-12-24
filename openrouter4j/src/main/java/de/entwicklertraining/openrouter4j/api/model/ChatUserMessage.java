package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * User message
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatUserMessage extends JsonValue {

    private ChatUserMessage(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatUserMessage of(Object raw) {
        return raw == null ? null : new ChatUserMessage(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "role", "user") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code content}, {@code null} (a list or map: empty) when absent
     */
    public ChatUserMessageContent content() {
        return get("content", ChatUserMessageContent::of);
    }

    /**
     * Optional name for the user
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code role}, {@code null} (a list or map: empty) when absent
     */
    public String role() {
        return get("role", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("role", "user");
        }

        /** Sets {@code content}.  */
        public Builder content(ChatUserMessageContent value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(String value) {
            Json.put(json, "content", ChatUserMessageContent.of(value));
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(List<ChatContentItems> value) {
            Json.put(json, "content", ChatUserMessageContent.ofListChatContentItems(value));
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(ChatContentItems... values) {
            Json.put(json, "content", ChatUserMessageContent.ofListChatContentItems(java.util.Arrays.asList(values)));
            return this;
        }

        /** Sets {@code name}. Optional name for the user */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code role}.  */
        public Builder role(String value) {
            Json.put(json, "role", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ChatUserMessage build() {

            Json.require(json, "content");

            Json.require(json, "role");

            return of(Json.copy(json));
        }
    }
}

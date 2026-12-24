package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Developer message
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatDeveloperMessage extends JsonValue {

    private ChatDeveloperMessage(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatDeveloperMessage of(Object raw) {
        return raw == null ? null : new ChatDeveloperMessage(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "role", "developer") && raw != null;
    }

    /**
     * OpenRouter extension. Same as the system message `configuration_update`: changes reasoning effort from this point in the conversation onward without invalidating the prompt cache for the preceding turns.
     *
     * @return JSON field {@code configuration_update}, {@code null} (a list or map: empty) when absent
     */
    public ConfigurationUpdate configurationUpdate() {
        return get("configuration_update", ConfigurationUpdate::of);
    }

    /**
     *
     *
     * @return JSON field {@code content}, {@code null} (a list or map: empty) when absent
     */
    public ChatDeveloperMessageContent content() {
        return get("content", ChatDeveloperMessageContent::of);
    }

    /**
     * Optional name for the developer message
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
            json.put("role", "developer");
        }

        /** Sets {@code configuration_update}. OpenRouter extension. Same as the system message `configuration_update`: changes reasoning effort from this point in the conversation onward without invalidating the prompt cache for the preceding turns. */
        public Builder configurationUpdate(ConfigurationUpdate value) {
            Json.put(json, "configuration_update", value);
            return this;
        }

        /** Sets {@code configuration_update}. OpenRouter extension. Same as the system message `configuration_update`: changes reasoning effort from this point in the conversation onward without invalidating the prompt cache for the preceding turns. */
        public Builder configurationUpdate(UnaryOperator<ConfigurationUpdate.Builder> spec) {
            Json.put(json, "configuration_update", spec.apply(ConfigurationUpdate.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code configuration_update}. */
        public Builder configurationUpdateNull() {
            json.put("configuration_update", JSONObject.NULL);
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(ChatDeveloperMessageContent value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(String value) {
            Json.put(json, "content", ChatDeveloperMessageContent.of(value));
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(List<ChatContentText> value) {
            Json.put(json, "content", ChatDeveloperMessageContent.ofListChatContentText(value));
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(ChatContentText... values) {
            Json.put(json, "content", ChatDeveloperMessageContent.ofListChatContentText(java.util.Arrays.asList(values)));
            return this;
        }

        /** Sets {@code name}. Optional name for the developer message */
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

        public ChatDeveloperMessage build() {

            Json.require(json, "content");

            Json.require(json, "role");

            return of(Json.copy(json));
        }
    }
}

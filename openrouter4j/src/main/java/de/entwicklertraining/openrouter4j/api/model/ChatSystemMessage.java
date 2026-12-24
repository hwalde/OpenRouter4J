package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * System message for setting behavior
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatSystemMessage extends JsonValue {

    private ChatSystemMessage(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatSystemMessage of(Object raw) {
        return raw == null ? null : new ChatSystemMessage(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "role", "system") && raw != null;
    }

    /**
     * OpenRouter extension. Changes reasoning effort from this point in the conversation onward without invalidating the prompt cache for the preceding turns. Place it on a content-less system message (`content: ""`) directly before the user message it should apply to, and keep it at that position in later requests. Equivalent to the OpenAI Responses `configuration_update` input item and the Anthropic Messages per-message `output_config.effort`.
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
    public ChatSystemMessageContent content() {
        return get("content", ChatSystemMessageContent::of);
    }

    /**
     * Optional name for the system message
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
            json.put("role", "system");
        }

        /** Sets {@code configuration_update}. OpenRouter extension. Changes reasoning effort from this point in the conversation onward without invalidating the prompt cache for the preceding turns. Place it on a content-less system message (`content: ""`) directly before the user message it should apply to, and keep it at that position in later requests. Equivalent to the OpenAI Responses `configuration_update` input item and the Anthropic Messages per-message `output_config.effort`. */
        public Builder configurationUpdate(ConfigurationUpdate value) {
            Json.put(json, "configuration_update", value);
            return this;
        }

        /** Sets {@code configuration_update}. OpenRouter extension. Changes reasoning effort from this point in the conversation onward without invalidating the prompt cache for the preceding turns. Place it on a content-less system message (`content: ""`) directly before the user message it should apply to, and keep it at that position in later requests. Equivalent to the OpenAI Responses `configuration_update` input item and the Anthropic Messages per-message `output_config.effort`. */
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
        public Builder content(ChatSystemMessageContent value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(String value) {
            Json.put(json, "content", ChatSystemMessageContent.of(value));
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(List<ChatContentText> value) {
            Json.put(json, "content", ChatSystemMessageContent.ofListChatContentText(value));
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(ChatContentText... values) {
            Json.put(json, "content", ChatSystemMessageContent.ofListChatContentText(java.util.Arrays.asList(values)));
            return this;
        }

        /** Sets {@code name}. Optional name for the system message */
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

        public ChatSystemMessage build() {

            Json.require(json, "content");

            Json.require(json, "role");

            return of(Json.copy(json));
        }
    }
}

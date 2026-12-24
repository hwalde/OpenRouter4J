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
public final class MessagesRequestContextManagementEditsItemClearThinking20251015 extends JsonValue {

    private MessagesRequestContextManagementEditsItemClearThinking20251015(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesRequestContextManagementEditsItemClearThinking20251015 of(Object raw) {
        return raw == null ? null : new MessagesRequestContextManagementEditsItemClearThinking20251015(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "clear_thinking_20251015") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code keep}, {@code null} (a list or map: empty) when absent
     */
    public MessagesRequestContextManagementEditsItemClearThinking20251015Keep keep() {
        return get("keep", MessagesRequestContextManagementEditsItemClearThinking20251015Keep::of);
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "clear_thinking_20251015");
        }

        /** Sets {@code keep}.  */
        public Builder keep(MessagesRequestContextManagementEditsItemClearThinking20251015Keep value) {
            Json.put(json, "keep", value);
            return this;
        }

        /** Sets {@code keep}.  */
        public Builder keep(AnthropicThinkingTurns value) {
            Json.put(json, "keep", MessagesRequestContextManagementEditsItemClearThinking20251015Keep.of(value));
            return this;
        }

        /** Sets {@code keep}.  */
        public Builder keep(MessagesRequestContextManagementEditsItemClearThinking20251015KeepAll value) {
            Json.put(json, "keep", MessagesRequestContextManagementEditsItemClearThinking20251015Keep.of(value));
            return this;
        }

        /** Sets {@code keep}.  */
        public Builder keep(String value) {
            Json.put(json, "keep", MessagesRequestContextManagementEditsItemClearThinking20251015Keep.of(value));
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public MessagesRequestContextManagementEditsItemClearThinking20251015 build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

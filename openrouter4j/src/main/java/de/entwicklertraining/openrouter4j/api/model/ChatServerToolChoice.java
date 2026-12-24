package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * OpenRouter extension: force a specific server tool by naming it directly in `tool_choice.type` instead of wrapping it in `{ type: "function", function: { name } }`.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatServerToolChoice extends JsonValue {

    private ChatServerToolChoice(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatServerToolChoice of(Object raw) {
        return raw == null ? null : new ChatServerToolChoice(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "type") && raw != null;
    }

    /**
     * OpenRouter server-tool type to force (e.g. `openrouter:web_search`, `web_search`, `web_search_preview`).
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
        }

        /** Sets {@code type}. OpenRouter server-tool type to force (e.g. `openrouter:web_search`, `web_search`, `web_search_preview`). */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ChatServerToolChoice build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

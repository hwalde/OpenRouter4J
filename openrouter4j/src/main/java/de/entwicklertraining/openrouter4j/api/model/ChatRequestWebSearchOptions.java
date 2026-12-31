package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Options of the native web search of models that can search the web.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatRequestWebSearchOptions extends JsonValue {

    private ChatRequestWebSearchOptions(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatRequestWebSearchOptions of(Object raw) {
        return raw == null ? null : new ChatRequestWebSearchOptions(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * How much search context to retrieve: low, medium or high.
     *
     * @return JSON field {@code search_context_size}, {@code null} (a list or map: empty) when absent
     */
    public String searchContextSize() {
        return get("search_context_size", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code search_context_size}. How much search context to retrieve: low, medium or high. */
        public Builder searchContextSize(String value) {
            Json.put(json, "search_context_size", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ChatRequestWebSearchOptions build() {

            return of(Json.copy(json));
        }
    }
}

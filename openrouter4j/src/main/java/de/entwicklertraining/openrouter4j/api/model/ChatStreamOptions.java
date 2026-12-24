package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Streaming configuration options
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatStreamOptions extends JsonValue {

    private ChatStreamOptions(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatStreamOptions of(Object raw) {
        return raw == null ? null : new ChatStreamOptions(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Deprecated: This field has no effect. Full usage details are always included.
     *
     * @return JSON field {@code include_usage}, {@code null} (a list or map: empty) when absent
     */
    @Deprecated
    public Boolean includeUsage() {
        return get("include_usage", Json::bool);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code include_usage}. Deprecated: This field has no effect. Full usage details are always included. */
        @Deprecated
        public Builder includeUsage(Boolean value) {
            Json.put(json, "include_usage", value);
            return this;
        }

        /** Sets {@code include_usage}. Deprecated: This field has no effect. Full usage details are always included. */
        @Deprecated
        public Builder includeUsage(boolean value) {
            Json.put(json, "include_usage", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ChatStreamOptions build() {

            return of(Json.copy(json));
        }
    }
}

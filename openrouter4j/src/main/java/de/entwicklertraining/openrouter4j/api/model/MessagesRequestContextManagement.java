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
public final class MessagesRequestContextManagement extends JsonValue {

    private MessagesRequestContextManagement(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesRequestContextManagement of(Object raw) {
        return raw == null ? null : new MessagesRequestContextManagement(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code edits}, or {@code null} when absent
     */
    public List<MessagesRequestContextManagementEditsItem> edits() {
        return get("edits", Json.list(MessagesRequestContextManagementEditsItem::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code edits}.  */
        public Builder edits(List<MessagesRequestContextManagementEditsItem> value) {
            Json.put(json, "edits", value);
            return this;
        }

        /** Sets {@code edits}.  */
        public Builder edits(MessagesRequestContextManagementEditsItem... values) {
            Json.put(json, "edits", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public MessagesRequestContextManagement build() {

            return of(json);
        }
    }
}

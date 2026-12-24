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
     * @return JSON field {@code edits}, {@code null} (a list or map: empty) when absent
     */
    public List<MessagesRequestContextManagementEditsItem> edits() {
        return getList("edits", Json.list(MessagesRequestContextManagementEditsItem::of));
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

        /** Adds one entry to {@code edits}.  */
        public Builder addEdit(MessagesRequestContextManagementEditsItem value) {
            Json.add(json, "edits", value);
            return this;
        }

        /** Adds one entry to {@code edits}.  */
        public Builder addEdit(MessagesRequestContextManagementEditsItemClearToolUses20250919 value) {
            Json.add(json, "edits", MessagesRequestContextManagementEditsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code edits}.  */
        public Builder addEdit(MessagesRequestContextManagementEditsItemClearThinking20251015 value) {
            Json.add(json, "edits", MessagesRequestContextManagementEditsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code edits}.  */
        public Builder addEdit(MessagesRequestContextManagementEditsItemCompact20260112 value) {
            Json.add(json, "edits", MessagesRequestContextManagementEditsItem.of(value));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public MessagesRequestContextManagement build() {

            return of(Json.copy(json));
        }
    }
}

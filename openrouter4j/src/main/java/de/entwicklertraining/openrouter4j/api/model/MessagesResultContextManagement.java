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
public final class MessagesResultContextManagement extends JsonValue {

    private MessagesResultContextManagement(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesResultContextManagement of(Object raw) {
        return raw == null ? null : new MessagesResultContextManagement(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "applied_edits") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code applied_edits}, {@code null} (a list or map: empty) when absent
     */
    public List<Map<String, Object>> appliedEdits() {
        return getList("applied_edits", Json.list(Json.map(Json::any)));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code applied_edits}.  */
        public Builder appliedEdits(List<Map<String, Object>> value) {
            Json.put(json, "applied_edits", value);
            return this;
        }

        /** Adds one entry to {@code applied_edits}.  */
        public Builder addAppliedEdit(Map<String, Object> value) {
            Json.add(json, "applied_edits", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public MessagesResultContextManagement build() {

            Json.require(json, "applied_edits");

            return of(Json.copy(json));
        }
    }
}

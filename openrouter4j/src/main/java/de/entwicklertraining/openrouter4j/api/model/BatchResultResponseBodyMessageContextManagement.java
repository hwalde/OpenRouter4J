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
public final class BatchResultResponseBodyMessageContextManagement extends JsonValue {

    private BatchResultResponseBodyMessageContextManagement(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchResultResponseBodyMessageContextManagement of(Object raw) {
        return raw == null ? null : new BatchResultResponseBodyMessageContextManagement(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code applied_edits}, or {@code null} when absent
     */
    public List<BatchResultResponseBodyMessageContextManagementAppliedEditsItem> appliedEdits() {
        return get("applied_edits", Json.list(BatchResultResponseBodyMessageContextManagementAppliedEditsItem::of));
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
        public Builder appliedEdits(List<BatchResultResponseBodyMessageContextManagementAppliedEditsItem> value) {
            Json.put(json, "applied_edits", value);
            return this;
        }

        /** Sets {@code applied_edits}.  */
        public Builder appliedEdits(BatchResultResponseBodyMessageContextManagementAppliedEditsItem... values) {
            Json.put(json, "applied_edits", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BatchResultResponseBodyMessageContextManagement build() {

            Json.require(json, "applied_edits");

            return of(json);
        }
    }
}

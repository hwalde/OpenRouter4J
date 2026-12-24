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
        return Json.has(raw, "applied_edits") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code applied_edits}, {@code null} (a list or map: empty) when absent
     */
    public List<BatchResultResponseBodyMessageContextManagementAppliedEditsItem> appliedEdits() {
        return getList("applied_edits", Json.list(BatchResultResponseBodyMessageContextManagementAppliedEditsItem::of));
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

        /** Adds one entry to {@code applied_edits}.  */
        public Builder addAppliedEdit(BatchResultResponseBodyMessageContextManagementAppliedEditsItem value) {
            Json.add(json, "applied_edits", value);
            return this;
        }

        /** Adds one entry to {@code applied_edits}.  */
        public Builder addAppliedEdit(UnaryOperator<BatchResultResponseBodyMessageContextManagementAppliedEditsItem.Builder> spec) {
            Json.add(json, "applied_edits", spec.apply(BatchResultResponseBodyMessageContextManagementAppliedEditsItem.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BatchResultResponseBodyMessageContextManagement build() {

            Json.require(json, "applied_edits");

            return of(Json.copy(json));
        }
    }
}

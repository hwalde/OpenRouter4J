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
public final class TaskClassificationResponseData extends JsonValue {

    private TaskClassificationResponseData(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static TaskClassificationResponseData of(Object raw) {
        return raw == null ? null : new TaskClassificationResponseData(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "as_of") && Json.has(raw, "classifications") && Json.has(raw, "macro_categories") && Json.has(raw, "window_days") && raw != null;
    }

    /**
     * UTC date (YYYY-MM-DD) of the window upper bound (yesterday). Data is exclusive of the current incomplete UTC day. This is the expected latest date in the snapshot; it does not confirm data presence for that date.
     *
     * @return JSON field {@code as_of}, {@code null} (a list or map: empty) when absent
     */
    public String asOf() {
        return get("as_of", Json::string);
    }

    /**
     * Per-task classification market-share data, sorted by usage_share descending.
     *
     * @return JSON field {@code classifications}, {@code null} (a list or map: empty) when absent
     */
    public List<TaskClassificationItem> classifications() {
        return getList("classifications", Json.list(TaskClassificationItem::of));
    }

    /**
     * Aggregate market-share data per macro-category (code, data, agent, general).
     *
     * @return JSON field {@code macro_categories}, {@code null} (a list or map: empty) when absent
     */
    public List<TaskClassificationMacroCategory> macroCategories() {
        return getList("macro_categories", Json.list(TaskClassificationMacroCategory::of));
    }

    /**
     * Number of trailing days covered by this snapshot.
     *
     * @return JSON field {@code window_days}, {@code null} (a list or map: empty) when absent
     */
    public Long windowDays() {
        return get("window_days", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code as_of}. UTC date (YYYY-MM-DD) of the window upper bound (yesterday). Data is exclusive of the current incomplete UTC day. This is the expected latest date in the snapshot; it does not confirm data presence for that date. */
        public Builder asOf(String value) {
            Json.put(json, "as_of", value);
            return this;
        }

        /** Sets {@code classifications}. Per-task classification market-share data, sorted by usage_share descending. */
        public Builder classifications(List<TaskClassificationItem> value) {
            Json.put(json, "classifications", value);
            return this;
        }

        /** Sets {@code classifications}. Per-task classification market-share data, sorted by usage_share descending. */
        public Builder classifications(TaskClassificationItem... values) {
            Json.put(json, "classifications", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code classifications}. Per-task classification market-share data, sorted by usage_share descending. */
        public Builder addClassification(TaskClassificationItem value) {
            Json.add(json, "classifications", value);
            return this;
        }

        /** Adds one entry to {@code classifications}. Per-task classification market-share data, sorted by usage_share descending. */
        public Builder addClassification(UnaryOperator<TaskClassificationItem.Builder> spec) {
            Json.add(json, "classifications", spec.apply(TaskClassificationItem.builder()).build());
            return this;
        }

        /** Sets {@code macro_categories}. Aggregate market-share data per macro-category (code, data, agent, general). */
        public Builder macroCategories(List<TaskClassificationMacroCategory> value) {
            Json.put(json, "macro_categories", value);
            return this;
        }

        /** Sets {@code macro_categories}. Aggregate market-share data per macro-category (code, data, agent, general). */
        public Builder macroCategories(TaskClassificationMacroCategory... values) {
            Json.put(json, "macro_categories", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code macro_categories}. Aggregate market-share data per macro-category (code, data, agent, general). */
        public Builder addMacroCategory(TaskClassificationMacroCategory value) {
            Json.add(json, "macro_categories", value);
            return this;
        }

        /** Adds one entry to {@code macro_categories}. Aggregate market-share data per macro-category (code, data, agent, general). */
        public Builder addMacroCategory(UnaryOperator<TaskClassificationMacroCategory.Builder> spec) {
            Json.add(json, "macro_categories", spec.apply(TaskClassificationMacroCategory.builder()).build());
            return this;
        }

        /** Sets {@code window_days}. Number of trailing days covered by this snapshot. */
        public Builder windowDays(Long value) {
            Json.put(json, "window_days", value);
            return this;
        }

        /** Sets {@code window_days}. Number of trailing days covered by this snapshot. */
        public Builder windowDays(long value) {
            Json.put(json, "window_days", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public TaskClassificationResponseData build() {

            Json.require(json, "as_of");

            Json.require(json, "classifications");

            Json.require(json, "macro_categories");

            Json.require(json, "window_days");

            return of(Json.copy(json));
        }
    }
}

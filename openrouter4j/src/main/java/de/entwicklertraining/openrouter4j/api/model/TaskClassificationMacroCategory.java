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
public final class TaskClassificationMacroCategory extends JsonValue {

    private TaskClassificationMacroCategory(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static TaskClassificationMacroCategory of(Object raw) {
        return raw == null ? null : new TaskClassificationMacroCategory(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "key") && Json.has(raw, "label") && Json.has(raw, "token_share") && Json.has(raw, "usage_share") && raw != null;
    }

    /**
     * Macro-category identifier.
     *
     * @return JSON field {@code key}, {@code null} (a list or map: empty) when absent
     */
    public String key() {
        return get("key", Json::string);
    }

    /**
     * Human-readable label for the macro-category.
     *
     * @return JSON field {@code label}, {@code null} (a list or map: empty) when absent
     */
    public String label() {
        return get("label", Json::string);
    }

    /**
     * Combined token share of all classifications in this macro-category (0–1).
     *
     * @return JSON field {@code token_share}, {@code null} (a list or map: empty) when absent
     */
    public Double tokenShare() {
        return get("token_share", Json::number);
    }

    /**
     * Combined usage share of all classifications in this macro-category (0–1).
     *
     * @return JSON field {@code usage_share}, {@code null} (a list or map: empty) when absent
     */
    public Double usageShare() {
        return get("usage_share", Json::number);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code key}. Macro-category identifier. */
        public Builder key(String value) {
            Json.put(json, "key", value);
            return this;
        }

        /** Sets {@code label}. Human-readable label for the macro-category. */
        public Builder label(String value) {
            Json.put(json, "label", value);
            return this;
        }

        /** Sets {@code token_share}. Combined token share of all classifications in this macro-category (0–1). */
        public Builder tokenShare(Double value) {
            Json.put(json, "token_share", value);
            return this;
        }

        /** Sets {@code token_share}. Combined token share of all classifications in this macro-category (0–1). */
        public Builder tokenShare(double value) {
            Json.put(json, "token_share", value);
            return this;
        }

        /** Sets {@code usage_share}. Combined usage share of all classifications in this macro-category (0–1). */
        public Builder usageShare(Double value) {
            Json.put(json, "usage_share", value);
            return this;
        }

        /** Sets {@code usage_share}. Combined usage share of all classifications in this macro-category (0–1). */
        public Builder usageShare(double value) {
            Json.put(json, "usage_share", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public TaskClassificationMacroCategory build() {

            Json.require(json, "key");

            Json.require(json, "label");

            Json.require(json, "token_share");

            Json.require(json, "usage_share");

            return of(Json.copy(json));
        }
    }
}

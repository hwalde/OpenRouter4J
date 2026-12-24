package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Settings for this value type. `type` and `instructions` stay on the question, and `multi_extract_*` criteria take no `items`: the question type sets the item type.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DecisionsV1ExtractDurationQuestionCriteria extends JsonValue {

    private DecisionsV1ExtractDurationQuestionCriteria(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsV1ExtractDurationQuestionCriteria of(Object raw) {
        return raw == null ? null : new DecisionsV1ExtractDurationQuestionCriteria(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Decimal places kept in `value`.
     *
     * @return JSON field {@code decimals}, {@code null} (a list or map: empty) when absent
     */
    public Long decimals() {
        return get("decimals", Json::integer);
    }

    /**
     * Whole numbers only.
     *
     * @return JSON field {@code integer}, {@code null} (a list or map: empty) when absent
     */
    public Boolean integer() {
        return get("integer", Json::bool);
    }

    /**
     * Probability of null above which `value` is null. Default 0.5.
     *
     * @return JSON field {@code null_threshold}, {@code null} (a list or map: empty) when absent
     */
    public Double nullThreshold() {
        return get("null_threshold", Json::number);
    }

    /**
     * seconds, minutes, hours, days, weeks, months or years.
     *
     * @return JSON field {@code unit}, {@code null} (a list or map: empty) when absent
     */
    public String unit() {
        return get("unit", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code decimals}. Decimal places kept in `value`. */
        public Builder decimals(Long value) {
            Json.put(json, "decimals", value);
            return this;
        }

        /** Sets {@code decimals}. Decimal places kept in `value`. */
        public Builder decimals(long value) {
            Json.put(json, "decimals", value);
            return this;
        }

        /** Sets {@code integer}. Whole numbers only. */
        public Builder integer(Boolean value) {
            Json.put(json, "integer", value);
            return this;
        }

        /** Sets {@code integer}. Whole numbers only. */
        public Builder integer(boolean value) {
            Json.put(json, "integer", value);
            return this;
        }

        /** Sets {@code null_threshold}. Probability of null above which `value` is null. Default 0.5. */
        public Builder nullThreshold(Double value) {
            Json.put(json, "null_threshold", value);
            return this;
        }

        /** Sets {@code null_threshold}. Probability of null above which `value` is null. Default 0.5. */
        public Builder nullThreshold(double value) {
            Json.put(json, "null_threshold", value);
            return this;
        }

        /** Sets {@code unit}. seconds, minutes, hours, days, weeks, months or years. */
        public Builder unit(String value) {
            Json.put(json, "unit", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public DecisionsV1ExtractDurationQuestionCriteria build() {

            return of(Json.copy(json));
        }
    }
}

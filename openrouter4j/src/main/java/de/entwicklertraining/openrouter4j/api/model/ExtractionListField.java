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
public final class ExtractionListField extends JsonValue {

    private ExtractionListField(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ExtractionListField of(Object raw) {
        return raw == null ? null : new ExtractionListField(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "list") && raw != null;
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
     * What the field should contain.
     *
     * @return JSON field {@code instructions}, {@code null} (a list or map: empty) when absent
     */
    public String instructions() {
        return get("instructions", Json::string);
    }

    /**
     * Whole numbers only. Lists of numbers only.
     *
     * @return JSON field {@code integer}, {@code null} (a list or map: empty) when absent
     */
    public Boolean integer() {
        return get("integer", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code items}, {@code null} (a list or map: empty) when absent
     */
    public String items() {
        return get("items", Json::string);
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
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    /**
     * Unit label for the value.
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
            json.put("type", "list");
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

        /** Sets {@code instructions}. What the field should contain. */
        public Builder instructions(String value) {
            Json.put(json, "instructions", value);
            return this;
        }

        /** Sets {@code integer}. Whole numbers only. Lists of numbers only. */
        public Builder integer(Boolean value) {
            Json.put(json, "integer", value);
            return this;
        }

        /** Sets {@code integer}. Whole numbers only. Lists of numbers only. */
        public Builder integer(boolean value) {
            Json.put(json, "integer", value);
            return this;
        }

        /** Sets {@code items}.  */
        public Builder items(String value) {
            Json.put(json, "items", value);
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

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets {@code unit}. Unit label for the value. */
        public Builder unit(String value) {
            Json.put(json, "unit", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ExtractionListField build() {

            Json.require(json, "items");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

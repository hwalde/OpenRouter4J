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
public final class ScalarFilter extends JsonValue {

    private ScalarFilter(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ScalarFilter of(Object raw) {
        return raw == null ? null : new ScalarFilter(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "field") && Json.has(raw, "operator") && Json.has(raw, "value") && raw != null;
    }

    /**
     * Dimension to filter on. Use the /meta endpoint for available dimensions.
     *
     * @return JSON field {@code field}, {@code null} (a list or map: empty) when absent
     */
    public String field_() {
        return get("field", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code operator}, {@code null} (a list or map: empty) when absent
     */
    public ScalarFilterOperator operator() {
        return get("operator", ScalarFilterOperator::of);
    }

    /**
     *
     *
     * @return JSON field {@code value}, {@code null} (a list or map: empty) when absent
     */
    public ScalarFilterValue value() {
        return get("value", ScalarFilterValue::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code field}. Dimension to filter on. Use the /meta endpoint for available dimensions. */
        public Builder field_(String value) {
            Json.put(json, "field", value);
            return this;
        }

        /** Sets {@code operator}.  */
        public Builder operator(ScalarFilterOperator value) {
            Json.put(json, "operator", value);
            return this;
        }

        /** Sets {@code operator}.  */
        public Builder operator(String value) {
            Json.put(json, "operator", ScalarFilterOperator.of(value));
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(ScalarFilterValue value) {
            Json.put(json, "value", value);
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(String value) {
            Json.put(json, "value", ScalarFilterValue.of(value));
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(Double value) {
            Json.put(json, "value", ScalarFilterValue.of(value));
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(double value) {
            Json.put(json, "value", ScalarFilterValue.of((Double) value));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ScalarFilter build() {

            Json.require(json, "field");

            Json.require(json, "operator");

            Json.require(json, "value");

            return of(Json.copy(json));
        }
    }
}

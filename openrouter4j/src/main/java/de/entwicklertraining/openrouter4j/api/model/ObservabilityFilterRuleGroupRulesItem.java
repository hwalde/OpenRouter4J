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
public final class ObservabilityFilterRuleGroupRulesItem extends JsonValue {

    private ObservabilityFilterRuleGroupRulesItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ObservabilityFilterRuleGroupRulesItem of(Object raw) {
        return raw == null ? null : new ObservabilityFilterRuleGroupRulesItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "field") && Json.has(raw, "operator") && raw != null;
    }

    /**
     *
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
    public String operator() {
        return get("operator", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code value}, {@code null} (a list or map: empty) when absent
     */
    public ObservabilityFilterRuleGroupRulesItemValue value() {
        return get("value", ObservabilityFilterRuleGroupRulesItemValue::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code field}.  */
        public Builder field_(String value) {
            Json.put(json, "field", value);
            return this;
        }

        /** Sets {@code operator}.  */
        public Builder operator(String value) {
            Json.put(json, "operator", value);
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(ObservabilityFilterRuleGroupRulesItemValue value) {
            Json.put(json, "value", value);
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(String value) {
            Json.put(json, "value", ObservabilityFilterRuleGroupRulesItemValue.of(value));
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(Double value) {
            Json.put(json, "value", ObservabilityFilterRuleGroupRulesItemValue.of(value));
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(double value) {
            Json.put(json, "value", ObservabilityFilterRuleGroupRulesItemValue.of((Double) value));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ObservabilityFilterRuleGroupRulesItem build() {

            Json.require(json, "field");

            Json.require(json, "operator");

            return of(Json.copy(json));
        }
    }
}

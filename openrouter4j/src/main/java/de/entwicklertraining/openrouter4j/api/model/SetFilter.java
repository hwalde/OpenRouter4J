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
public final class SetFilter extends JsonValue {

    private SetFilter(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SetFilter of(Object raw) {
        return raw == null ? null : new SetFilter(Json.wire(raw));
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
     * Include rows where the dimension has no value. Applies only to dimensions that have an unset bucket.
     *
     * @return JSON field {@code include_unset}, {@code null} (a list or map: empty) when absent
     */
    public Boolean includeUnset() {
        return get("include_unset", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code operator}, {@code null} (a list or map: empty) when absent
     */
    public SetFilterOperator operator() {
        return get("operator", SetFilterOperator::of);
    }

    /**
     *
     *
     * @return JSON field {@code value}, {@code null} (a list or map: empty) when absent
     */
    public List<SetFilterValueItem> value() {
        return getList("value", Json.list(SetFilterValueItem::of));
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

        /** Sets {@code include_unset}. Include rows where the dimension has no value. Applies only to dimensions that have an unset bucket. */
        public Builder includeUnset(Boolean value) {
            Json.put(json, "include_unset", value);
            return this;
        }

        /** Sets {@code include_unset}. Include rows where the dimension has no value. Applies only to dimensions that have an unset bucket. */
        public Builder includeUnset(boolean value) {
            Json.put(json, "include_unset", value);
            return this;
        }

        /** Sets {@code operator}.  */
        public Builder operator(SetFilterOperator value) {
            Json.put(json, "operator", value);
            return this;
        }

        /** Sets {@code operator}.  */
        public Builder operator(String value) {
            Json.put(json, "operator", SetFilterOperator.of(value));
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(List<SetFilterValueItem> value) {
            Json.put(json, "value", value);
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(SetFilterValueItem... values) {
            Json.put(json, "value", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(String... values) {
            Json.put(json, "value", java.util.Arrays.stream(values).map(SetFilterValueItem::of).toList());
            return this;
        }

        /** Adds one entry to {@code value}.  */
        public Builder addValue(SetFilterValueItem value) {
            Json.add(json, "value", value);
            return this;
        }

        /** Adds one entry to {@code value}.  */
        public Builder addValue(String value) {
            Json.add(json, "value", SetFilterValueItem.of(value));
            return this;
        }

        /** Adds one entry to {@code value}.  */
        public Builder addValue(Double value) {
            Json.add(json, "value", SetFilterValueItem.of(value));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public SetFilter build() {

            Json.require(json, "field");

            Json.require(json, "operator");

            Json.require(json, "value");

            return of(Json.copy(json));
        }
    }
}

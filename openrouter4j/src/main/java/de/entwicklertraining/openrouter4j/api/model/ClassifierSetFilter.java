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
public final class ClassifierSetFilter extends JsonValue {

    private ClassifierSetFilter(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ClassifierSetFilter of(Object raw) {
        return raw == null ? null : new ClassifierSetFilter(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Classifier dimension name to filter on (snake_case identifier, e.g. "department", "work_type").
     *
     * @return JSON field {@code field}, or {@code null} when absent
     */
    public String field_() {
        return get("field", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code operator}, or {@code null} when absent
     */
    public ClassifierSetFilterOperator operator() {
        return get("operator", ClassifierSetFilterOperator::of);
    }

    /**
     * Array of scalar filter values.
     *
     * @return JSON field {@code value}, or {@code null} when absent
     */
    public List<ClassifierSetFilterValueItem> value() {
        return get("value", Json.list(ClassifierSetFilterValueItem::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code field}. Classifier dimension name to filter on (snake_case identifier, e.g. "department", "work_type"). */
        public Builder field_(String value) {
            Json.put(json, "field", value);
            return this;
        }

        /** Sets {@code operator}.  */
        public Builder operator(ClassifierSetFilterOperator value) {
            Json.put(json, "operator", value);
            return this;
        }

        /** Sets {@code operator}.  */
        public Builder operator(String value) {
            Json.put(json, "operator", ClassifierSetFilterOperator.of(value));
            return this;
        }

        /** Sets {@code value}. Array of scalar filter values. */
        public Builder value(List<ClassifierSetFilterValueItem> value) {
            Json.put(json, "value", value);
            return this;
        }

        /** Sets {@code value}. Array of scalar filter values. */
        public Builder value(ClassifierSetFilterValueItem... values) {
            Json.put(json, "value", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code value}. Array of scalar filter values. */
        public Builder value(String... values) {
            Json.put(json, "value", java.util.Arrays.stream(values).map(ClassifierSetFilterValueItem::of).toList());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ClassifierSetFilter build() {

            Json.require(json, "field");

            Json.require(json, "operator");

            Json.require(json, "value");

            return of(json);
        }
    }
}

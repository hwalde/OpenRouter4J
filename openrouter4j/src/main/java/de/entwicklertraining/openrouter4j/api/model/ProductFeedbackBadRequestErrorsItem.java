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
public final class ProductFeedbackBadRequestErrorsItem extends JsonValue {

    private ProductFeedbackBadRequestErrorsItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ProductFeedbackBadRequestErrorsItem of(Object raw) {
        return raw == null ? null : new ProductFeedbackBadRequestErrorsItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "code") && Json.has(raw, "expected") && Json.has(raw, "location") && Json.has(raw, "path") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code allowed_values}, {@code null} (a list or map: empty) when absent
     */
    public List<ProductFeedbackBadRequestErrorsItemAllowedValuesItem> allowedValues() {
        return getList("allowed_values", Json.list(ProductFeedbackBadRequestErrorsItemAllowedValuesItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code code}, {@code null} (a list or map: empty) when absent
     */
    public String code() {
        return get("code", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code expected}, {@code null} (a list or map: empty) when absent
     */
    public String expected() {
        return get("expected", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code location}, {@code null} (a list or map: empty) when absent
     */
    public String location() {
        return get("location", Json::string);
    }

    /**
     * JSON Pointer to the invalid field.
     *
     * @return JSON field {@code path}, {@code null} (a list or map: empty) when absent
     */
    public String path() {
        return get("path", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code allowed_values}.  */
        public Builder allowedValues(List<ProductFeedbackBadRequestErrorsItemAllowedValuesItem> value) {
            Json.put(json, "allowed_values", value);
            return this;
        }

        /** Sets {@code allowed_values}.  */
        public Builder allowedValues(ProductFeedbackBadRequestErrorsItemAllowedValuesItem... values) {
            Json.put(json, "allowed_values", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code allowed_values}.  */
        public Builder allowedValues(String... values) {
            Json.put(json, "allowed_values", java.util.Arrays.stream(values).map(ProductFeedbackBadRequestErrorsItemAllowedValuesItem::of).toList());
            return this;
        }

        /** Adds one entry to {@code allowed_values}.  */
        public Builder addAllowedValue(ProductFeedbackBadRequestErrorsItemAllowedValuesItem value) {
            Json.add(json, "allowed_values", value);
            return this;
        }

        /** Adds one entry to {@code allowed_values}.  */
        public Builder addAllowedValue(String value) {
            Json.add(json, "allowed_values", ProductFeedbackBadRequestErrorsItemAllowedValuesItem.of(value));
            return this;
        }

        /** Adds one entry to {@code allowed_values}.  */
        public Builder addAllowedValue(Double value) {
            Json.add(json, "allowed_values", ProductFeedbackBadRequestErrorsItemAllowedValuesItem.of(value));
            return this;
        }

        /** Adds one entry to {@code allowed_values}.  */
        public Builder addAllowedValue(Boolean value) {
            Json.add(json, "allowed_values", ProductFeedbackBadRequestErrorsItemAllowedValuesItem.of(value));
            return this;
        }

        /** Sets {@code code}.  */
        public Builder code(String value) {
            Json.put(json, "code", value);
            return this;
        }

        /** Sets {@code expected}.  */
        public Builder expected(String value) {
            Json.put(json, "expected", value);
            return this;
        }

        /** Sets {@code location}.  */
        public Builder location(String value) {
            Json.put(json, "location", value);
            return this;
        }

        /** Sets {@code path}. JSON Pointer to the invalid field. */
        public Builder path(String value) {
            Json.put(json, "path", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ProductFeedbackBadRequestErrorsItem build() {

            Json.require(json, "code");

            Json.require(json, "expected");

            Json.require(json, "location");

            Json.require(json, "path");

            return of(Json.copy(json));
        }
    }
}

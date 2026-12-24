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
public final class FileSearchServerToolFiltersWithKey extends JsonValue {

    private FileSearchServerToolFiltersWithKey(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static FileSearchServerToolFiltersWithKey of(Object raw) {
        return raw == null ? null : new FileSearchServerToolFiltersWithKey(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "eq", "ne", "gt", "gte", "lt", "lte") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code key}, {@code null} (a list or map: empty) when absent
     */
    public String key() {
        return get("key", Json::string);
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
     *
     *
     * @return JSON field {@code value}, {@code null} (a list or map: empty) when absent
     */
    public FileSearchServerToolFiltersWithKeyValue value() {
        return get("value", FileSearchServerToolFiltersWithKeyValue::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code key}.  */
        public Builder key(String value) {
            Json.put(json, "key", value);
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(FileSearchServerToolFiltersWithKeyValue value) {
            Json.put(json, "value", value);
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(String value) {
            Json.put(json, "value", FileSearchServerToolFiltersWithKeyValue.of(value));
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(Double value) {
            Json.put(json, "value", FileSearchServerToolFiltersWithKeyValue.of(value));
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(double value) {
            Json.put(json, "value", FileSearchServerToolFiltersWithKeyValue.of((Double) value));
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(Boolean value) {
            Json.put(json, "value", FileSearchServerToolFiltersWithKeyValue.of(value));
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(boolean value) {
            Json.put(json, "value", FileSearchServerToolFiltersWithKeyValue.of((Boolean) value));
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(List<FileSearchServerToolFiltersWithKeyValueObjectListItem> value) {
            Json.put(json, "value", FileSearchServerToolFiltersWithKeyValue.ofListFileSearchServerToolFiltersWithKeyValueObjectListItem(value));
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(FileSearchServerToolFiltersWithKeyValueObjectListItem... values) {
            Json.put(json, "value", FileSearchServerToolFiltersWithKeyValue.ofListFileSearchServerToolFiltersWithKeyValueObjectListItem(java.util.Arrays.asList(values)));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public FileSearchServerToolFiltersWithKey build() {

            Json.require(json, "key");

            Json.require(json, "type");

            Json.require(json, "value");

            return of(Json.copy(json));
        }
    }
}

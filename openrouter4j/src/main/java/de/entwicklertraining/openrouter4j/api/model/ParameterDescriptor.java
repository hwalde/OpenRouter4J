package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A request parameter descriptor: `type` is range, integer, boolean, enum, array, object or unknown, with the constraint fields of that type.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ParameterDescriptor extends JsonValue {

    private ParameterDescriptor(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ParameterDescriptor of(Object raw) {
        return raw == null ? null : new ParameterDescriptor(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "range", "integer", "boolean", "enum", "array", "object", "unknown") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code default}, {@code null} (a list or map: empty) when absent
     */
    public ParameterDescriptorDefault default_() {
        return get("default", ParameterDescriptorDefault::of);
    }

    /**
     *
     *
     * @return JSON field {@code items}, {@code null} (a list or map: empty) when absent
     */
    public ParameterDescriptor items() {
        return get("items", ParameterDescriptor::of);
    }

    /**
     *
     *
     * @return JSON field {@code max}, {@code null} (a list or map: empty) when absent
     */
    public Double max() {
        return get("max", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code max_items}, {@code null} (a list or map: empty) when absent
     */
    public Long maxItems() {
        return get("max_items", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code min}, {@code null} (a list or map: empty) when absent
     */
    public Double min() {
        return get("min", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code properties}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, ParameterDescriptor> properties() {
        return getMap("properties", Json.map(ParameterDescriptor::of));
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
     * @return JSON field {@code unit}, {@code null} (a list or map: empty) when absent
     */
    public String unit() {
        return get("unit", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code values}, {@code null} (a list or map: empty) when absent
     */
    public List<ParameterDescriptorValuesItem> values() {
        return getList("values", Json.list(ParameterDescriptorValuesItem::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code default}.  */
        public Builder default_(ParameterDescriptorDefault value) {
            Json.put(json, "default", value);
            return this;
        }

        /** Sets {@code default}.  */
        public Builder default_(String value) {
            Json.put(json, "default", ParameterDescriptorDefault.of(value));
            return this;
        }

        /** Sets {@code default}.  */
        public Builder default_(Double value) {
            Json.put(json, "default", ParameterDescriptorDefault.of(value));
            return this;
        }

        /** Sets {@code default}.  */
        public Builder default_(double value) {
            Json.put(json, "default", ParameterDescriptorDefault.of((Double) value));
            return this;
        }

        /** Sets {@code default}.  */
        public Builder default_(Boolean value) {
            Json.put(json, "default", ParameterDescriptorDefault.of(value));
            return this;
        }

        /** Sets {@code default}.  */
        public Builder default_(boolean value) {
            Json.put(json, "default", ParameterDescriptorDefault.of((Boolean) value));
            return this;
        }

        /** Sets {@code items}.  */
        public Builder items(ParameterDescriptor value) {
            Json.put(json, "items", value);
            return this;
        }

        /** Sets {@code items}.  */
        public Builder items(UnaryOperator<ParameterDescriptor.Builder> spec) {
            Json.put(json, "items", spec.apply(ParameterDescriptor.builder()).build());
            return this;
        }

        /** Sets {@code max}.  */
        public Builder max(Double value) {
            Json.put(json, "max", value);
            return this;
        }

        /** Sets {@code max}.  */
        public Builder max(double value) {
            Json.put(json, "max", value);
            return this;
        }

        /** Sets {@code max_items}.  */
        public Builder maxItems(Long value) {
            Json.put(json, "max_items", value);
            return this;
        }

        /** Sets {@code max_items}.  */
        public Builder maxItems(long value) {
            Json.put(json, "max_items", value);
            return this;
        }

        /** Sets {@code min}.  */
        public Builder min(Double value) {
            Json.put(json, "min", value);
            return this;
        }

        /** Sets {@code min}.  */
        public Builder min(double value) {
            Json.put(json, "min", value);
            return this;
        }

        /** Sets {@code properties}.  */
        public Builder properties(Map<String, ParameterDescriptor> value) {
            Json.put(json, "properties", value);
            return this;
        }

        /** Adds one entry to {@code properties}.  */
        public Builder addProperty(String key, ParameterDescriptor value) {
            Json.entry(json, "properties", key, value);
            return this;
        }

        /** Adds one entry to {@code properties}.  */
        public Builder addProperty(String key, UnaryOperator<ParameterDescriptor.Builder> spec) {
            Json.entry(json, "properties", key, spec.apply(ParameterDescriptor.builder()).build());
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets {@code unit}.  */
        public Builder unit(String value) {
            Json.put(json, "unit", value);
            return this;
        }

        /** Sets {@code values}.  */
        public Builder values(List<ParameterDescriptorValuesItem> value) {
            Json.put(json, "values", value);
            return this;
        }

        /** Sets {@code values}.  */
        public Builder values(ParameterDescriptorValuesItem... values) {
            Json.put(json, "values", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code values}.  */
        public Builder values(String... values) {
            Json.put(json, "values", java.util.Arrays.stream(values).map(ParameterDescriptorValuesItem::of).toList());
            return this;
        }

        /** Adds one entry to {@code values}.  */
        public Builder addValue(ParameterDescriptorValuesItem value) {
            Json.add(json, "values", value);
            return this;
        }

        /** Adds one entry to {@code values}.  */
        public Builder addValue(String value) {
            Json.add(json, "values", ParameterDescriptorValuesItem.of(value));
            return this;
        }

        /** Adds one entry to {@code values}.  */
        public Builder addValue(Double value) {
            Json.add(json, "values", ParameterDescriptorValuesItem.of(value));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ParameterDescriptor build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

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
public final class OutputItemMcpListToolsToolsItem extends JsonValue {

    private OutputItemMcpListToolsToolsItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputItemMcpListToolsToolsItem of(Object raw) {
        return raw == null ? null : new OutputItemMcpListToolsToolsItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "input_schema") && Json.has(raw, "name") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code annotations}, {@code null} (a list or map: empty) when absent
     */
    public Object annotations() {
        return get("annotations", Json::any);
    }

    /**
     *
     *
     * @return JSON field {@code description}, {@code null} (a list or map: empty) when absent
     */
    public String description() {
        return get("description", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code input_schema}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> inputSchema() {
        return getMap("input_schema", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code annotations}.  */
        public Builder annotations(Object value) {
            Json.put(json, "annotations", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code annotations}. */
        public Builder annotationsNull() {
            json.put("annotations", JSONObject.NULL);
            return this;
        }

        /** Sets {@code description}.  */
        public Builder description(String value) {
            Json.put(json, "description", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code description}. */
        public Builder descriptionNull() {
            json.put("description", JSONObject.NULL);
            return this;
        }

        /** Sets {@code input_schema}.  */
        public Builder inputSchema(Map<String, Object> value) {
            Json.put(json, "input_schema", value);
            return this;
        }

        /** Sets {@code input_schema}.  */
        public Builder inputSchema(org.json.JSONObject value) {
            Json.put(json, "input_schema", value);
            return this;
        }

        /** Adds one entry to {@code input_schema}.  */
        public Builder addInputSchema(String key, Object value) {
            Json.entry(json, "input_schema", key, value);
            return this;
        }

        /** Sets {@code name}.  */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public OutputItemMcpListToolsToolsItem build() {

            Json.require(json, "input_schema");

            Json.require(json, "name");

            return of(Json.copy(json));
        }
    }
}

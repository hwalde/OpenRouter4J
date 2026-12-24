package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * JSON schema constrained response format
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class FormatJsonSchemaConfig extends JsonValue {

    private FormatJsonSchemaConfig(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static FormatJsonSchemaConfig of(Object raw) {
        return raw == null ? null : new FormatJsonSchemaConfig(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "json_schema") && raw != null;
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
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code schema}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> schema() {
        return getMap("schema", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code strict}, {@code null} (a list or map: empty) when absent
     */
    public Boolean strict() {
        return get("strict", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "json_schema");
        }

        /** Sets {@code description}.  */
        public Builder description(String value) {
            Json.put(json, "description", value);
            return this;
        }

        /** Sets {@code name}.  */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code schema}.  */
        public Builder schema(Map<String, Object> value) {
            Json.put(json, "schema", value);
            return this;
        }

        /** Sets {@code schema}.  */
        public Builder schema(org.json.JSONObject value) {
            Json.put(json, "schema", value);
            return this;
        }

        /** Adds one entry to {@code schema}.  */
        public Builder addSchema(String key, Object value) {
            Json.entry(json, "schema", key, value);
            return this;
        }

        /** Sets {@code strict}.  */
        public Builder strict(Boolean value) {
            Json.put(json, "strict", value);
            return this;
        }

        /** Sets {@code strict}.  */
        public Builder strict(boolean value) {
            Json.put(json, "strict", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code strict}. */
        public Builder strictNull() {
            json.put("strict", JSONObject.NULL);
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public FormatJsonSchemaConfig build() {

            Json.require(json, "name");

            Json.require(json, "schema");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

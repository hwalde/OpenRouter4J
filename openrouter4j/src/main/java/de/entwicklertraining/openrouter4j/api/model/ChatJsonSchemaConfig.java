package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * JSON Schema configuration object
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatJsonSchemaConfig extends JsonValue {

    private ChatJsonSchemaConfig(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatJsonSchemaConfig of(Object raw) {
        return raw == null ? null : new ChatJsonSchemaConfig(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "name") && raw != null;
    }

    /**
     * Schema description for the model
     *
     * @return JSON field {@code description}, {@code null} (a list or map: empty) when absent
     */
    public String description() {
        return get("description", Json::string);
    }

    /**
     * Schema name (a-z, A-Z, 0-9, underscores, dashes, max 64 chars)
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     * JSON Schema object
     *
     * @return JSON field {@code schema}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> schema() {
        return getMap("schema", Json.map(Json::any));
    }

    /**
     * Enable strict schema adherence
     *
     * @return JSON field {@code strict}, {@code null} (a list or map: empty) when absent
     */
    public Boolean strict() {
        return get("strict", Json::bool);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code description}. Schema description for the model */
        public Builder description(String value) {
            Json.put(json, "description", value);
            return this;
        }

        /** Sets {@code name}. Schema name (a-z, A-Z, 0-9, underscores, dashes, max 64 chars) */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code schema}. JSON Schema object */
        public Builder schema(Map<String, Object> value) {
            Json.put(json, "schema", value);
            return this;
        }

        /** Sets {@code schema}. JSON Schema object */
        public Builder schema(org.json.JSONObject value) {
            Json.put(json, "schema", value);
            return this;
        }

        /** Adds one entry to {@code schema}. JSON Schema object */
        public Builder addSchema(String key, Object value) {
            Json.entry(json, "schema", key, value);
            return this;
        }

        /** Sets {@code strict}. Enable strict schema adherence */
        public Builder strict(Boolean value) {
            Json.put(json, "strict", value);
            return this;
        }

        /** Sets {@code strict}. Enable strict schema adherence */
        public Builder strict(boolean value) {
            Json.put(json, "strict", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code strict}. */
        public Builder strictNull() {
            json.put("strict", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ChatJsonSchemaConfig build() {

            Json.require(json, "name");

            return of(Json.copy(json));
        }
    }
}

package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A schema to specify Claude's output format in responses. See [structured outputs](https://platform.claude.com/docs/en/build-with-claude/structured-outputs).
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class MessagesOutputConfigFormat extends JsonValue {

    private MessagesOutputConfigFormat(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesOutputConfigFormat of(Object raw) {
        return raw == null ? null : new MessagesOutputConfigFormat(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "json_schema") && raw != null;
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

        public MessagesOutputConfigFormat build() {

            Json.require(json, "schema");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

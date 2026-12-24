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
public final class OutputToolSearchServerToolItemMatchesItem extends JsonValue {

    private OutputToolSearchServerToolItemMatchesItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputToolSearchServerToolItemMatchesItem of(Object raw) {
        return raw == null ? null : new OutputToolSearchServerToolItemMatchesItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "definition") && Json.has(raw, "schema_digest") && Json.has(raw, "tool_id") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code definition}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> definition() {
        return getMap("definition", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code schema_digest}, {@code null} (a list or map: empty) when absent
     */
    public String schemaDigest() {
        return get("schema_digest", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code tool_id}, {@code null} (a list or map: empty) when absent
     */
    public String toolId() {
        return get("tool_id", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code definition}.  */
        public Builder definition(Map<String, Object> value) {
            Json.put(json, "definition", value);
            return this;
        }

        /** Sets {@code definition}.  */
        public Builder definition(org.json.JSONObject value) {
            Json.put(json, "definition", value);
            return this;
        }

        /** Adds one entry to {@code definition}.  */
        public Builder addDefinition(String key, Object value) {
            Json.entry(json, "definition", key, value);
            return this;
        }

        /** Sets {@code schema_digest}.  */
        public Builder schemaDigest(String value) {
            Json.put(json, "schema_digest", value);
            return this;
        }

        /** Sets {@code tool_id}.  */
        public Builder toolId(String value) {
            Json.put(json, "tool_id", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public OutputToolSearchServerToolItemMatchesItem build() {

            Json.require(json, "definition");

            Json.require(json, "schema_digest");

            Json.require(json, "tool_id");

            return of(Json.copy(json));
        }
    }
}

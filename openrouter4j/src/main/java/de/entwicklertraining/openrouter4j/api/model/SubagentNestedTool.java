package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A tool made available to the subagent. Only OpenRouter server tools (e.g. openrouter:web_search) are supported; function tools are rejected because the worker has no way to execute them. The subagent tool may not list itself.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class SubagentNestedTool extends JsonValue {

    private SubagentNestedTool(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SubagentNestedTool of(Object raw) {
        return raw == null ? null : new SubagentNestedTool(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "type") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code parameters}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> parameters() {
        return getMap("parameters", Json.map(Json::any));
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
        }

        /** Sets {@code parameters}.  */
        public Builder parameters(Map<String, Object> value) {
            Json.put(json, "parameters", value);
            return this;
        }

        /** Sets {@code parameters}.  */
        public Builder parameters(org.json.JSONObject value) {
            Json.put(json, "parameters", value);
            return this;
        }

        /** Adds one entry to {@code parameters}.  */
        public Builder addParameter(String key, Object value) {
            Json.entry(json, "parameters", key, value);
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

        public SubagentNestedTool build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

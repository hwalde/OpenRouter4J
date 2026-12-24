package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Constrains the model to a pre-defined set of allowed tools
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ToolChoiceAllowed extends JsonValue {

    private ToolChoiceAllowed(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ToolChoiceAllowed of(Object raw) {
        return raw == null ? null : new ToolChoiceAllowed(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "allowed_tools") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code mode}, {@code null} (a list or map: empty) when absent
     */
    public String mode() {
        return get("mode", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code tools}, {@code null} (a list or map: empty) when absent
     */
    public List<Map<String, Object>> tools() {
        return getList("tools", Json.list(Json.map(Json::any)));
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
            json.put("type", "allowed_tools");
        }

        /** Sets {@code mode}.  */
        public Builder mode(String value) {
            Json.put(json, "mode", value);
            return this;
        }

        /** Sets {@code tools}.  */
        public Builder tools(List<Map<String, Object>> value) {
            Json.put(json, "tools", value);
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(Map<String, Object> value) {
            Json.add(json, "tools", value);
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

        public ToolChoiceAllowed build() {

            Json.require(json, "mode");

            Json.require(json, "tools");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

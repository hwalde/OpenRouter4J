package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * OpenRouter built-in server tool: finds tools marked `defer_loading` and makes them callable
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ToolSearchServerTool extends JsonValue {

    private ToolSearchServerTool(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ToolSearchServerTool of(Object raw) {
        return raw == null ? null : new ToolSearchServerTool(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "openrouter:tool_search") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code parameters}, {@code null} (a list or map: empty) when absent
     */
    public ToolSearchServerToolConfig parameters() {
        return get("parameters", ToolSearchServerToolConfig::of);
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
            json.put("type", "openrouter:tool_search");
        }

        /** Sets {@code parameters}.  */
        public Builder parameters(ToolSearchServerToolConfig value) {
            Json.put(json, "parameters", value);
            return this;
        }

        /** Sets {@code parameters}.  */
        public Builder parameters(UnaryOperator<ToolSearchServerToolConfig.Builder> spec) {
            Json.put(json, "parameters", spec.apply(ToolSearchServerToolConfig.builder()).build());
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

        public ToolSearchServerTool build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

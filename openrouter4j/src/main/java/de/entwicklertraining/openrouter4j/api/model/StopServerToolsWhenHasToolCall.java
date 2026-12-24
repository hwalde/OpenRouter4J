package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Stop after a tool with this name has been called.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class StopServerToolsWhenHasToolCall extends JsonValue {

    private StopServerToolsWhenHasToolCall(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static StopServerToolsWhenHasToolCall of(Object raw) {
        return raw == null ? null : new StopServerToolsWhenHasToolCall(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "has_tool_call") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code tool_name}, {@code null} (a list or map: empty) when absent
     */
    public String toolName() {
        return get("tool_name", Json::string);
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
            json.put("type", "has_tool_call");
        }

        /** Sets {@code tool_name}.  */
        public Builder toolName(String value) {
            Json.put(json, "tool_name", value);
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

        public StopServerToolsWhenHasToolCall build() {

            Json.require(json, "tool_name");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

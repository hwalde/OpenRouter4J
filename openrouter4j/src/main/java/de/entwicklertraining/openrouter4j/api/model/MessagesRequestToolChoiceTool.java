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
public final class MessagesRequestToolChoiceTool extends JsonValue {

    private MessagesRequestToolChoiceTool(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesRequestToolChoiceTool of(Object raw) {
        return raw == null ? null : new MessagesRequestToolChoiceTool(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "tool") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code disable_parallel_tool_use}, {@code null} (a list or map: empty) when absent
     */
    public Boolean disableParallelToolUse() {
        return get("disable_parallel_tool_use", Json::bool);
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
            json.put("type", "tool");
        }

        /** Sets {@code disable_parallel_tool_use}.  */
        public Builder disableParallelToolUse(Boolean value) {
            Json.put(json, "disable_parallel_tool_use", value);
            return this;
        }

        /** Sets {@code disable_parallel_tool_use}.  */
        public Builder disableParallelToolUse(boolean value) {
            Json.put(json, "disable_parallel_tool_use", value);
            return this;
        }

        /** Sets {@code name}.  */
        public Builder name(String value) {
            Json.put(json, "name", value);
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

        public MessagesRequestToolChoiceTool build() {

            Json.require(json, "name");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

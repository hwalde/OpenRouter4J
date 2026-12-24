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
public final class ORAnthropicServerToolUseBlock extends JsonValue {

    private ORAnthropicServerToolUseBlock(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ORAnthropicServerToolUseBlock of(Object raw) {
        return raw == null ? null : new ORAnthropicServerToolUseBlock(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "server_tool_use") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code caller}, {@code null} (a list or map: empty) when absent
     */
    public ORAnthropicNullableCaller caller() {
        return get("caller", ORAnthropicNullableCaller::of);
    }

    /**
     *
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code input}, {@code null} (a list or map: empty) when absent
     */
    public Object input() {
        return get("input", Json::any);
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
            json.put("type", "server_tool_use");
        }

        /** Sets {@code caller}.  */
        public Builder caller(ORAnthropicNullableCaller value) {
            Json.put(json, "caller", value);
            return this;
        }

        /** Sets {@code caller}.  */
        public Builder caller(AnthropicDirectCaller value) {
            Json.put(json, "caller", ORAnthropicNullableCaller.of(value));
            return this;
        }

        /** Sets {@code caller}.  */
        public Builder caller(AnthropicCodeExecution20250825Caller value) {
            Json.put(json, "caller", ORAnthropicNullableCaller.of(value));
            return this;
        }

        /** Sets {@code caller}.  */
        public Builder caller(AnthropicCodeExecution20260120Caller value) {
            Json.put(json, "caller", ORAnthropicNullableCaller.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code caller}. */
        public Builder callerNull() {
            json.put("caller", JSONObject.NULL);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code input}.  */
        public Builder input(Object value) {
            Json.put(json, "input", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code input}. */
        public Builder inputNull() {
            json.put("input", JSONObject.NULL);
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

        public ORAnthropicServerToolUseBlock build() {

            Json.require(json, "id");

            Json.require(json, "name");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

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
public final class OutputItemMcpCallErrorMcpProtocolError extends JsonValue {

    private OutputItemMcpCallErrorMcpProtocolError(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputItemMcpCallErrorMcpProtocolError of(Object raw) {
        return raw == null ? null : new OutputItemMcpCallErrorMcpProtocolError(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "mcp_protocol_error") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code code}, {@code null} (a list or map: empty) when absent
     */
    public Long code() {
        return get("code", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code message}, {@code null} (a list or map: empty) when absent
     */
    public String message() {
        return get("message", Json::string);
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
            json.put("type", "mcp_protocol_error");
        }

        /** Sets {@code code}.  */
        public Builder code(Long value) {
            Json.put(json, "code", value);
            return this;
        }

        /** Sets {@code code}.  */
        public Builder code(long value) {
            Json.put(json, "code", value);
            return this;
        }

        /** Sets {@code message}.  */
        public Builder message(String value) {
            Json.put(json, "message", value);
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

        public OutputItemMcpCallErrorMcpProtocolError build() {

            Json.require(json, "code");

            Json.require(json, "message");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

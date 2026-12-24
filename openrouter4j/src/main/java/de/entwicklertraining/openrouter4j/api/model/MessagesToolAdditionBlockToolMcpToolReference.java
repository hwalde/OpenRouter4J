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
public final class MessagesToolAdditionBlockToolMcpToolReference extends JsonValue {

    private MessagesToolAdditionBlockToolMcpToolReference(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesToolAdditionBlockToolMcpToolReference of(Object raw) {
        return raw == null ? null : new MessagesToolAdditionBlockToolMcpToolReference(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "mcp_tool_reference") && raw != null;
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
     * @return JSON field {@code server_name}, {@code null} (a list or map: empty) when absent
     */
    public String serverName() {
        return get("server_name", Json::string);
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
            json.put("type", "mcp_tool_reference");
        }

        /** Sets {@code name}.  */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code server_name}.  */
        public Builder serverName(String value) {
            Json.put(json, "server_name", value);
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

        public MessagesToolAdditionBlockToolMcpToolReference build() {

            Json.require(json, "name");

            Json.require(json, "server_name");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

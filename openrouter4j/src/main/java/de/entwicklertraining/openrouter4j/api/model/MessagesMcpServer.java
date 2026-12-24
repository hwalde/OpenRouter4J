package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A remote MCP server whose tools the model can call. OpenRouter connects to it and runs the calls.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class MessagesMcpServer extends JsonValue {

    private MessagesMcpServer(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesMcpServer of(Object raw) {
        return raw == null ? null : new MessagesMcpServer(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "url") && raw != null;
    }

    /**
     * OAuth access token sent to the server as a bearer token.
     *
     * @return JSON field {@code authorization_token}, {@code null} (a list or map: empty) when absent
     */
    public String authorizationToken() {
        return get("authorization_token", Json::string);
    }

    /**
     * ID (a UUID) of an MCP connection stored in the caller's workspace, used instead of url and authorization_token. Needs deferred_tools; without it the request is refused. Not yet available: a request naming one is refused until stored connections are enabled.
     *
     * @return JSON field {@code connection_id}, {@code null} (a list or map: empty) when absent
     */
    public String connectionId() {
        return get("connection_id", Json::string);
    }

    /**
     * Name of the MCP server; prefixes its tools.
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code tool_configuration}, {@code null} (a list or map: empty) when absent
     */
    public MessagesMcpServerToolConfiguration toolConfiguration() {
        return get("tool_configuration", MessagesMcpServerToolConfiguration::of);
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    /**
     * Streamable HTTP address of the server.
     *
     * @return JSON field {@code url}, {@code null} (a list or map: empty) when absent
     */
    public String url() {
        return get("url", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "url");
        }

        /** Sets {@code authorization_token}. OAuth access token sent to the server as a bearer token. */
        public Builder authorizationToken(String value) {
            Json.put(json, "authorization_token", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code authorization_token}. */
        public Builder authorizationTokenNull() {
            json.put("authorization_token", JSONObject.NULL);
            return this;
        }

        /** Sets {@code connection_id}. ID (a UUID) of an MCP connection stored in the caller's workspace, used instead of url and authorization_token. Needs deferred_tools; without it the request is refused. Not yet available: a request naming one is refused until stored connections are enabled. */
        public Builder connectionId(String value) {
            Json.put(json, "connection_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code connection_id}. */
        public Builder connectionIdNull() {
            json.put("connection_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code name}. Name of the MCP server; prefixes its tools. */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code tool_configuration}.  */
        public Builder toolConfiguration(MessagesMcpServerToolConfiguration value) {
            Json.put(json, "tool_configuration", value);
            return this;
        }

        /** Sets {@code tool_configuration}.  */
        public Builder toolConfiguration(UnaryOperator<MessagesMcpServerToolConfiguration.Builder> spec) {
            Json.put(json, "tool_configuration", spec.apply(MessagesMcpServerToolConfiguration.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code tool_configuration}. */
        public Builder toolConfigurationNull() {
            json.put("tool_configuration", JSONObject.NULL);
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets {@code url}. Streamable HTTP address of the server. */
        public Builder url(String value) {
            Json.put(json, "url", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public MessagesMcpServer build() {

            Json.require(json, "name");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

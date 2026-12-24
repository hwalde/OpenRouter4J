package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Configuration for a remote MCP server tool.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class McpServerToolParameters extends JsonValue {

    private McpServerToolParameters(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static McpServerToolParameters of(Object raw) {
        return raw == null ? null : new McpServerToolParameters(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "server_label") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code allowed_tools}, {@code null} (a list or map: empty) when absent
     */
    public McpServerToolParametersAllowedTools allowedTools() {
        return get("allowed_tools", McpServerToolParametersAllowedTools::of);
    }

    /**
     * OAuth access token sent as the Authorization bearer to the server.
     *
     * @return JSON field {@code authorization}, {@code null} (a list or map: empty) when absent
     */
    public String authorization() {
        return get("authorization", Json::string);
    }

    /**
     * ID (a UUID) of an MCP connection stored in the caller's workspace, used instead of server_url, authorization and headers. OpenRouter reaches the connection's server with its stored credential, which never leaves OpenRouter's vault. Needs deferred_tools. Not yet available: a request naming one is refused until stored connections are enabled.
     *
     * @return JSON field {@code connection_id}, {@code null} (a list or map: empty) when absent
     */
    public String connectionId() {
        return get("connection_id", Json::string);
    }

    /**
     * Provider-defined connector identifier, forwarded as written to providers that run MCP themselves.
     *
     * @return JSON field {@code connector_id}, {@code null} (a list or map: empty) when absent
     */
    public String connectorId() {
        return get("connector_id", Json::string);
    }

    /**
     * Extra headers sent on every request to the server.
     *
     * @return JSON field {@code headers}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, String> headers() {
        return getMap("headers", Json.map(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code require_approval}, {@code null} (a list or map: empty) when absent
     */
    public McpServerToolParametersRequireApproval requireApproval() {
        return get("require_approval", McpServerToolParametersRequireApproval::of);
    }

    /**
     * Extra context about the server, shown to the model.
     *
     * @return JSON field {@code server_description}, {@code null} (a list or map: empty) when absent
     */
    public String serverDescription() {
        return get("server_description", Json::string);
    }

    /**
     * Label for this MCP server, used in mcp_list_tools and mcp_call items.
     *
     * @return JSON field {@code server_label}, {@code null} (a list or map: empty) when absent
     */
    public String serverLabel() {
        return get("server_label", Json::string);
    }

    /**
     * URL of the remote MCP server (streamable HTTP).
     *
     * @return JSON field {@code server_url}, {@code null} (a list or map: empty) when absent
     */
    public String serverUrl() {
        return get("server_url", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code allowed_tools}.  */
        public Builder allowedTools(McpServerToolParametersAllowedTools value) {
            Json.put(json, "allowed_tools", value);
            return this;
        }

        /** Sets {@code allowed_tools}.  */
        public Builder allowedTools(List<String> value) {
            Json.put(json, "allowed_tools", McpServerToolParametersAllowedTools.ofListString(value));
            return this;
        }

        /** Sets {@code allowed_tools}.  */
        public Builder allowedTools(String... values) {
            Json.put(json, "allowed_tools", McpServerToolParametersAllowedTools.ofListString(java.util.Arrays.asList(values)));
            return this;
        }

        /** Sets {@code allowed_tools}.  */
        public Builder allowedTools(McpServerToolParametersAllowedToolsObject value) {
            Json.put(json, "allowed_tools", McpServerToolParametersAllowedTools.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code allowed_tools}. */
        public Builder allowedToolsNull() {
            json.put("allowed_tools", JSONObject.NULL);
            return this;
        }

        /** Sets {@code authorization}. OAuth access token sent as the Authorization bearer to the server. */
        public Builder authorization(String value) {
            Json.put(json, "authorization", value);
            return this;
        }

        /** Sets {@code connection_id}. ID (a UUID) of an MCP connection stored in the caller's workspace, used instead of server_url, authorization and headers. OpenRouter reaches the connection's server with its stored credential, which never leaves OpenRouter's vault. Needs deferred_tools. Not yet available: a request naming one is refused until stored connections are enabled. */
        public Builder connectionId(String value) {
            Json.put(json, "connection_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code connection_id}. */
        public Builder connectionIdNull() {
            json.put("connection_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code connector_id}. Provider-defined connector identifier, forwarded as written to providers that run MCP themselves. */
        public Builder connectorId(String value) {
            Json.put(json, "connector_id", value);
            return this;
        }

        /** Sets {@code headers}. Extra headers sent on every request to the server. */
        public Builder headers(Map<String, String> value) {
            Json.put(json, "headers", value);
            return this;
        }

        /** Adds one entry to {@code headers}. Extra headers sent on every request to the server. */
        public Builder addHeader(String key, String value) {
            Json.entry(json, "headers", key, value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code headers}. */
        public Builder headersNull() {
            json.put("headers", JSONObject.NULL);
            return this;
        }

        /** Sets {@code require_approval}.  */
        public Builder requireApproval(McpServerToolParametersRequireApproval value) {
            Json.put(json, "require_approval", value);
            return this;
        }

        /** Sets {@code require_approval}.  */
        public Builder requireApproval(McpServerToolParametersRequireApprovalObject value) {
            Json.put(json, "require_approval", McpServerToolParametersRequireApproval.of(value));
            return this;
        }

        /** Sets {@code require_approval}.  */
        public Builder requireApproval(String value) {
            Json.put(json, "require_approval", McpServerToolParametersRequireApproval.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code require_approval}. */
        public Builder requireApprovalNull() {
            json.put("require_approval", JSONObject.NULL);
            return this;
        }

        /** Sets {@code server_description}. Extra context about the server, shown to the model. */
        public Builder serverDescription(String value) {
            Json.put(json, "server_description", value);
            return this;
        }

        /** Sets {@code server_label}. Label for this MCP server, used in mcp_list_tools and mcp_call items. */
        public Builder serverLabel(String value) {
            Json.put(json, "server_label", value);
            return this;
        }

        /** Sets {@code server_url}. URL of the remote MCP server (streamable HTTP). */
        public Builder serverUrl(String value) {
            Json.put(json, "server_url", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public McpServerToolParameters build() {

            Json.require(json, "server_label");

            return of(Json.copy(json));
        }
    }
}

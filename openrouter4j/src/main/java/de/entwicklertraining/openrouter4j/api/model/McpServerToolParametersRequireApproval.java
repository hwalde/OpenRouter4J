package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Approval policy for tool calls. Defaults to always: a call that needs approval ends the response with an mcp_approval_request item, answered with an mcp_approval_response on the next request.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class McpServerToolParametersRequireApproval extends JsonValue {

    private McpServerToolParametersRequireApproval(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static McpServerToolParametersRequireApproval of(Object raw) {
        return raw == null ? null : new McpServerToolParametersRequireApproval(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code McpServerToolParametersRequireApprovalObject} form. */
    public static McpServerToolParametersRequireApproval of(McpServerToolParametersRequireApprovalObject value) {
        return of((Object) value);
    }

    /** @return this value as {@code McpServerToolParametersRequireApprovalObject}, or {@code null} when it has another form */
    public McpServerToolParametersRequireApprovalObject asMcpServerToolParametersRequireApprovalObject() {
        return Json.<McpServerToolParametersRequireApprovalObject>as(raw(), McpServerToolParametersRequireApprovalObject::matches, McpServerToolParametersRequireApprovalObject::of);
    }

    /** Creates this value from its {@code String} form. */
    public static McpServerToolParametersRequireApproval of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }
}

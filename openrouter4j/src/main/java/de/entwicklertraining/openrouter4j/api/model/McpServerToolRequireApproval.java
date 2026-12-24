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
public final class McpServerToolRequireApproval extends JsonValue {

    private McpServerToolRequireApproval(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static McpServerToolRequireApproval of(Object raw) {
        return raw == null ? null : new McpServerToolRequireApproval(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code McpServerToolRequireApprovalObject} form. */
    public static McpServerToolRequireApproval of(McpServerToolRequireApprovalObject value) {
        return of((Object) value);
    }

    /** @return this value as {@code McpServerToolRequireApprovalObject}, or {@code null} when it has another form */
    public McpServerToolRequireApprovalObject asMcpServerToolRequireApprovalObject() {
        return Json.<McpServerToolRequireApprovalObject>as(raw(), McpServerToolRequireApprovalObject::matches, McpServerToolRequireApprovalObject::of);
    }

    /** Creates this value from its {@code String} form. */
    public static McpServerToolRequireApproval of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }
}

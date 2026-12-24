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
public final class McpServerToolAllowedTools extends JsonValue {

    private McpServerToolAllowedTools(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static McpServerToolAllowedTools of(Object raw) {
        return raw == null ? null : new McpServerToolAllowedTools(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code List<String>} form. */
    public static McpServerToolAllowedTools ofListString(List<String> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<String>}, or {@code null} when it has another form */
    public List<String> asListString() {
        return Json.<List<String>>as(raw(), Json.isList(Json::isString), Json.list(Json::string));
    }

    /** Creates this value from its {@code McpServerToolAllowedToolsObject} form. */
    public static McpServerToolAllowedTools of(McpServerToolAllowedToolsObject value) {
        return of((Object) value);
    }

    /** @return this value as {@code McpServerToolAllowedToolsObject}, or {@code null} when it has another form */
    public McpServerToolAllowedToolsObject asMcpServerToolAllowedToolsObject() {
        return Json.<McpServerToolAllowedToolsObject>as(raw(), McpServerToolAllowedToolsObject::matches, McpServerToolAllowedToolsObject::of);
    }
}

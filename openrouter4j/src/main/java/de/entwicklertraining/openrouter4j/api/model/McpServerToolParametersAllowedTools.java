package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Restrict the tools exposed to the model to this list or filter.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class McpServerToolParametersAllowedTools extends JsonValue {

    private McpServerToolParametersAllowedTools(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static McpServerToolParametersAllowedTools of(Object raw) {
        return raw == null ? null : new McpServerToolParametersAllowedTools(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code List<String>} form. */
    public static McpServerToolParametersAllowedTools ofListString(List<String> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<String>}, or {@code null} when it has another form */
    public List<String> asListString() {
        return Json.<List<String>>as(raw(), Json.isList(Json::isString), Json.list(Json::string));
    }

    /** Creates this value from its {@code McpServerToolParametersAllowedToolsObject} form. */
    public static McpServerToolParametersAllowedTools of(McpServerToolParametersAllowedToolsObject value) {
        return of((Object) value);
    }

    /** @return this value as {@code McpServerToolParametersAllowedToolsObject}, or {@code null} when it has another form */
    public McpServerToolParametersAllowedToolsObject asMcpServerToolParametersAllowedToolsObject() {
        return Json.<McpServerToolParametersAllowedToolsObject>as(raw(), McpServerToolParametersAllowedToolsObject::matches, McpServerToolParametersAllowedToolsObject::of);
    }
}

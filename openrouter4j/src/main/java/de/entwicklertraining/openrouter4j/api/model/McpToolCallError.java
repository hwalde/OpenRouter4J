package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Error from an MCP tool call, either a plain message or a structured error
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class McpToolCallError extends JsonValue {

    private McpToolCallError(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static McpToolCallError of(Object raw) {
        return raw == null ? null : new McpToolCallError(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code String} form. */
    public static McpToolCallError of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }

    /** Creates this value from its {@code McpProtocolError} form. */
    public static McpToolCallError of(McpProtocolError value) {
        return of((Object) value);
    }

    /** @return this value as {@code McpProtocolError}, or {@code null} when it has another form */
    public McpProtocolError asMcpProtocolError() {
        return Json.<McpProtocolError>as(raw(), McpProtocolError::matches, McpProtocolError::of);
    }

    /** Creates this value from its {@code McpToolExecutionError} form. */
    public static McpToolCallError of(McpToolExecutionError value) {
        return of((Object) value);
    }

    /** @return this value as {@code McpToolExecutionError}, or {@code null} when it has another form */
    public McpToolExecutionError asMcpToolExecutionError() {
        return Json.<McpToolExecutionError>as(raw(), McpToolExecutionError::matches, McpToolExecutionError::of);
    }

    /** Creates this value from its {@code McpHttpError} form. */
    public static McpToolCallError of(McpHttpError value) {
        return of((Object) value);
    }

    /** @return this value as {@code McpHttpError}, or {@code null} when it has another form */
    public McpHttpError asMcpHttpError() {
        return Json.<McpHttpError>as(raw(), McpHttpError::matches, McpHttpError::of);
    }
}

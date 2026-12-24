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
public final class OutputItemMcpCallError extends JsonValue {

    private OutputItemMcpCallError(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputItemMcpCallError of(Object raw) {
        return raw == null ? null : new OutputItemMcpCallError(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code String} form. */
    public static OutputItemMcpCallError of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }

    /** Creates this value from its {@code OutputItemMcpCallErrorMcpProtocolError} form. */
    public static OutputItemMcpCallError of(OutputItemMcpCallErrorMcpProtocolError value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputItemMcpCallErrorMcpProtocolError}, or {@code null} when it has another form */
    public OutputItemMcpCallErrorMcpProtocolError asOutputItemMcpCallErrorMcpProtocolError() {
        return Json.<OutputItemMcpCallErrorMcpProtocolError>as(raw(), OutputItemMcpCallErrorMcpProtocolError::matches, OutputItemMcpCallErrorMcpProtocolError::of);
    }

    /** Creates this value from its {@code OutputItemMcpCallErrorMcpToolExecutionError} form. */
    public static OutputItemMcpCallError of(OutputItemMcpCallErrorMcpToolExecutionError value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputItemMcpCallErrorMcpToolExecutionError}, or {@code null} when it has another form */
    public OutputItemMcpCallErrorMcpToolExecutionError asOutputItemMcpCallErrorMcpToolExecutionError() {
        return Json.<OutputItemMcpCallErrorMcpToolExecutionError>as(raw(), OutputItemMcpCallErrorMcpToolExecutionError::matches, OutputItemMcpCallErrorMcpToolExecutionError::of);
    }

    /** Creates this value from its {@code OutputItemMcpCallErrorHttpError} form. */
    public static OutputItemMcpCallError of(OutputItemMcpCallErrorHttpError value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputItemMcpCallErrorHttpError}, or {@code null} when it has another form */
    public OutputItemMcpCallErrorHttpError asOutputItemMcpCallErrorHttpError() {
        return Json.<OutputItemMcpCallErrorHttpError>as(raw(), OutputItemMcpCallErrorHttpError::matches, OutputItemMcpCallErrorHttpError::of);
    }
}

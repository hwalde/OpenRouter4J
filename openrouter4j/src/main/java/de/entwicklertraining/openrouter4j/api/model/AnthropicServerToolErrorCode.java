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
public final class AnthropicServerToolErrorCode extends JsonValue {
    public static final AnthropicServerToolErrorCode INVALID_TOOL_INPUT = of("invalid_tool_input");
    public static final AnthropicServerToolErrorCode UNAVAILABLE = of("unavailable");
    public static final AnthropicServerToolErrorCode TOO_MANY_REQUESTS = of("too_many_requests");
    public static final AnthropicServerToolErrorCode EXECUTION_TIME_EXCEEDED = of("execution_time_exceeded");

    private AnthropicServerToolErrorCode(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicServerToolErrorCode of(Object raw) {
        return raw == null ? null : new AnthropicServerToolErrorCode(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

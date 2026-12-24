package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Why a tool search returned no result.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class MessagesToolSearchToolResultErrorCode extends JsonValue {
    public static final MessagesToolSearchToolResultErrorCode INVALID_TOOL_INPUT = of("invalid_tool_input");
    public static final MessagesToolSearchToolResultErrorCode UNAVAILABLE = of("unavailable");
    public static final MessagesToolSearchToolResultErrorCode TOO_MANY_REQUESTS = of("too_many_requests");
    public static final MessagesToolSearchToolResultErrorCode EXECUTION_TIME_EXCEEDED = of("execution_time_exceeded");

    private MessagesToolSearchToolResultErrorCode(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesToolSearchToolResultErrorCode of(Object raw) {
        return raw == null ? null : new MessagesToolSearchToolResultErrorCode(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

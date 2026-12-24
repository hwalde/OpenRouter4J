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
public final class FinishReason extends JsonValue {
    public static final FinishReason STOP = of("stop");
    public static final FinishReason LENGTH = of("length");
    public static final FinishReason TOOL_CALLS = of("tool_calls");
    public static final FinishReason CONTENT_FILTER = of("content_filter");
    public static final FinishReason FUNCTION_CALL = of("function_call");
    public static final FinishReason ERROR = of("error");

    private FinishReason(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static FinishReason of(Object raw) {
        return raw == null ? null : new FinishReason(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

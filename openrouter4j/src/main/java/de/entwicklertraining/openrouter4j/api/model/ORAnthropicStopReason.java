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
public final class ORAnthropicStopReason extends JsonValue {
    public static final ORAnthropicStopReason END_TURN = of("end_turn");
    public static final ORAnthropicStopReason MAX_TOKENS = of("max_tokens");
    public static final ORAnthropicStopReason MODEL_CONTEXT_WINDOW_EXCEEDED = of("model_context_window_exceeded");
    public static final ORAnthropicStopReason STOP_SEQUENCE = of("stop_sequence");
    public static final ORAnthropicStopReason TOOL_USE = of("tool_use");
    public static final ORAnthropicStopReason PAUSE_TURN = of("pause_turn");
    public static final ORAnthropicStopReason REFUSAL = of("refusal");
    public static final ORAnthropicStopReason COMPACTION = of("compaction");
    public static final ORAnthropicStopReason SCHEMA_ENFORCEMENT_FAILED = of("schema_enforcement_failed");

    private ORAnthropicStopReason(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ORAnthropicStopReason of(Object raw) {
        return raw == null ? null : new ORAnthropicStopReason(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

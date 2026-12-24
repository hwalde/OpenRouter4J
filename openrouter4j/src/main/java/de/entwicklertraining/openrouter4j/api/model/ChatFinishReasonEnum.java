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
public final class ChatFinishReasonEnum extends JsonValue {
    public static final ChatFinishReasonEnum TOOL_CALLS = of("tool_calls");
    public static final ChatFinishReasonEnum STOP = of("stop");
    public static final ChatFinishReasonEnum LENGTH = of("length");
    public static final ChatFinishReasonEnum CONTENT_FILTER = of("content_filter");
    public static final ChatFinishReasonEnum ERROR = of("error");

    private ChatFinishReasonEnum(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatFinishReasonEnum of(Object raw) {
        return raw == null ? null : new ChatFinishReasonEnum(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

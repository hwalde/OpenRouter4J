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
public final class ToolCallStatus extends JsonValue {
    public static final ToolCallStatus IN_PROGRESS = of("in_progress");
    public static final ToolCallStatus COMPLETED = of("completed");
    public static final ToolCallStatus INCOMPLETE = of("incomplete");

    private ToolCallStatus(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ToolCallStatus of(Object raw) {
        return raw == null ? null : new ToolCallStatus(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

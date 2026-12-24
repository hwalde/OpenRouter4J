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
public final class FailableToolCallStatus extends JsonValue {
    public static final FailableToolCallStatus IN_PROGRESS = of("in_progress");
    public static final FailableToolCallStatus COMPLETED = of("completed");
    public static final FailableToolCallStatus INCOMPLETE = of("incomplete");
    public static final FailableToolCallStatus FAILED = of("failed");

    private FailableToolCallStatus(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static FailableToolCallStatus of(Object raw) {
        return raw == null ? null : new FailableToolCallStatus(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Status of a shell call or its output.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ShellCallStatus extends JsonValue {
    public static final ShellCallStatus IN_PROGRESS = of("in_progress");
    public static final ShellCallStatus COMPLETED = of("completed");
    public static final ShellCallStatus INCOMPLETE = of("incomplete");

    private ShellCallStatus(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ShellCallStatus of(Object raw) {
        return raw == null ? null : new ShellCallStatus(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

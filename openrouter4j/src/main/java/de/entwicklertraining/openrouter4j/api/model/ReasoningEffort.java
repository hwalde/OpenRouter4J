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
public final class ReasoningEffort extends JsonValue {
    public static final ReasoningEffort MAX = of("max");
    public static final ReasoningEffort XHIGH = of("xhigh");
    public static final ReasoningEffort HIGH = of("high");
    public static final ReasoningEffort MEDIUM = of("medium");
    public static final ReasoningEffort LOW = of("low");
    public static final ReasoningEffort MINIMAL = of("minimal");
    public static final ReasoningEffort NONE = of("none");

    private ReasoningEffort(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ReasoningEffort of(Object raw) {
        return raw == null ? null : new ReasoningEffort(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

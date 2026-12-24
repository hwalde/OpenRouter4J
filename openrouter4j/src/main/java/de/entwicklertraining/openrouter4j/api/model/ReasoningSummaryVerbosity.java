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
public final class ReasoningSummaryVerbosity extends JsonValue {
    public static final ReasoningSummaryVerbosity AUTO = of("auto");
    public static final ReasoningSummaryVerbosity CONCISE = of("concise");
    public static final ReasoningSummaryVerbosity DETAILED = of("detailed");

    private ReasoningSummaryVerbosity(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ReasoningSummaryVerbosity of(Object raw) {
        return raw == null ? null : new ReasoningSummaryVerbosity(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

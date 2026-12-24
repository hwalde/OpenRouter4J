package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Set-membership operator taking an array filter value.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class SetFilterOperator extends JsonValue {
    public static final SetFilterOperator IN = of("in");
    public static final SetFilterOperator NOT_IN = of("not_in");

    private SetFilterOperator(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SetFilterOperator of(Object raw) {
        return raw == null ? null : new SetFilterOperator(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

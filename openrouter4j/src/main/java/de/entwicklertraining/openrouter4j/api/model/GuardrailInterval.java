package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Interval at which the limit resets (daily, weekly, monthly)
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GuardrailInterval extends JsonValue {
    public static final GuardrailInterval DAILY = of("daily");
    public static final GuardrailInterval WEEKLY = of("weekly");
    public static final GuardrailInterval MONTHLY = of("monthly");

    private GuardrailInterval(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static GuardrailInterval of(Object raw) {
        return raw == null ? null : new GuardrailInterval(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

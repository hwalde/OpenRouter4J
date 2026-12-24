package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Budget reset interval. Use "lifetime" for a one-time budget that never resets.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class WorkspaceBudgetInterval extends JsonValue {
    public static final WorkspaceBudgetInterval DAILY = of("daily");
    public static final WorkspaceBudgetInterval WEEKLY = of("weekly");
    public static final WorkspaceBudgetInterval MONTHLY = of("monthly");
    public static final WorkspaceBudgetInterval LIFETIME = of("lifetime");

    private WorkspaceBudgetInterval(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static WorkspaceBudgetInterval of(Object raw) {
        return raw == null ? null : new WorkspaceBudgetInterval(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

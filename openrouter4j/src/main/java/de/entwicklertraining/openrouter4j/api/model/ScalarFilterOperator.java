package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Comparison operator taking a scalar filter value.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ScalarFilterOperator extends JsonValue {
    public static final ScalarFilterOperator EQ = of("eq");
    public static final ScalarFilterOperator NEQ = of("neq");
    public static final ScalarFilterOperator GT = of("gt");
    public static final ScalarFilterOperator GTE = of("gte");
    public static final ScalarFilterOperator LT = of("lt");
    public static final ScalarFilterOperator LTE = of("lte");

    private ScalarFilterOperator(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ScalarFilterOperator of(Object raw) {
        return raw == null ? null : new ScalarFilterOperator(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

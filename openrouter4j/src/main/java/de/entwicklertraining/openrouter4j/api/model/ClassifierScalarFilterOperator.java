package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Equality operator taking a scalar filter value. Ordered comparisons are not available because classification values are strings.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ClassifierScalarFilterOperator extends JsonValue {
    public static final ClassifierScalarFilterOperator EQ = of("eq");
    public static final ClassifierScalarFilterOperator NEQ = of("neq");

    private ClassifierScalarFilterOperator(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ClassifierScalarFilterOperator of(Object raw) {
        return raw == null ? null : new ClassifierScalarFilterOperator(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

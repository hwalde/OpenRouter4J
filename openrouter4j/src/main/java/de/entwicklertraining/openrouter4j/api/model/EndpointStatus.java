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
public final class EndpointStatus extends JsonValue {
    public static final EndpointStatus _0 = of(0);
    public static final EndpointStatus _1 = of(-1);
    public static final EndpointStatus _2 = of(-2);
    public static final EndpointStatus _3 = of(-3);
    public static final EndpointStatus _5 = of(-5);
    public static final EndpointStatus _10 = of(-10);

    private EndpointStatus(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static EndpointStatus of(Object raw) {
        return raw == null ? null : new EndpointStatus(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

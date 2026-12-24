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
public final class RoutingStrategy extends JsonValue {
    public static final RoutingStrategy DIRECT = of("direct");
    public static final RoutingStrategy AUTO = of("auto");
    public static final RoutingStrategy FREE = of("free");
    public static final RoutingStrategy LATEST = of("latest");
    public static final RoutingStrategy ALIAS = of("alias");
    public static final RoutingStrategy FALLBACK = of("fallback");
    public static final RoutingStrategy PARETO = of("pareto");
    public static final RoutingStrategy BODYBUILDER = of("bodybuilder");
    public static final RoutingStrategy FUSION = of("fusion");

    private RoutingStrategy(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static RoutingStrategy of(Object raw) {
        return raw == null ? null : new RoutingStrategy(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

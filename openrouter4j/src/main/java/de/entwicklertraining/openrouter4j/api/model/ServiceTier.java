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
public final class ServiceTier extends JsonValue {
    public static final ServiceTier AUTO = of("auto");
    public static final ServiceTier DEFAULT = of("default");
    public static final ServiceTier FLEX = of("flex");
    public static final ServiceTier PRIORITY = of("priority");
    public static final ServiceTier SCALE = of("scale");
    public static final ServiceTier ULTRAFAST = of("ultrafast");

    private ServiceTier(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ServiceTier of(Object raw) {
        return raw == null ? null : new ServiceTier(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

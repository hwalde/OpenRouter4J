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
public final class ObservabilityDataRegion extends JsonValue {
    public static final ObservabilityDataRegion GLOBAL = of("global");
    public static final ObservabilityDataRegion EUROPE = of("europe");
    public static final ObservabilityDataRegion US = of("us");

    private ObservabilityDataRegion(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ObservabilityDataRegion of(Object raw) {
        return raw == null ? null : new ObservabilityDataRegion(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

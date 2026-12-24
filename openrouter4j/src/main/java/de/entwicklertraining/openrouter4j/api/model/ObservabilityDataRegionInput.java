package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * `eu` is accepted as an alias for `europe` and normalizes to `europe`.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ObservabilityDataRegionInput extends JsonValue {
    public static final ObservabilityDataRegionInput GLOBAL = of("global");
    public static final ObservabilityDataRegionInput EUROPE = of("europe");
    public static final ObservabilityDataRegionInput US = of("us");
    public static final ObservabilityDataRegionInput EU = of("eu");

    private ObservabilityDataRegionInput(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ObservabilityDataRegionInput of(Object raw) {
        return raw == null ? null : new ObservabilityDataRegionInput(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

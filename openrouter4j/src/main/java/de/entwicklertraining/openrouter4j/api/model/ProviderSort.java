package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The provider sorting strategy (price, throughput, latency)
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ProviderSort extends JsonValue {
    public static final ProviderSort PRICE = of("price");
    public static final ProviderSort THROUGHPUT = of("throughput");
    public static final ProviderSort LATENCY = of("latency");
    public static final ProviderSort EXACTO = of("exacto");

    private ProviderSort(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ProviderSort of(Object raw) {
        return raw == null ? null : new ProviderSort(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

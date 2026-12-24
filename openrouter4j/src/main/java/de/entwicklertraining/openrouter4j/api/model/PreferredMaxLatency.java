package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Preferred maximum latency (in seconds). Can be a number (applies to p50) or an object with percentile-specific cutoffs. Endpoints above the threshold(s) may still be used, but are deprioritized in routing. When using fallback models, this may cause a fallback model to be used instead of the primary model if it meets the threshold.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class PreferredMaxLatency extends JsonValue {

    private PreferredMaxLatency(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PreferredMaxLatency of(Object raw) {
        return raw == null ? null : new PreferredMaxLatency(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code Double} form. */
    public static PreferredMaxLatency of(Double value) {
        return of((Object) value);
    }

    /** @return this value as {@code Double}, or {@code null} when it has another form */
    public Double asDouble() {
        return Json.<Double>as(raw(), Json::isNumber, Json::number);
    }

    /** Creates this value from its {@code PercentileLatencyCutoffs} form. */
    public static PreferredMaxLatency of(PercentileLatencyCutoffs value) {
        return of((Object) value);
    }

    /** @return this value as {@code PercentileLatencyCutoffs}, or {@code null} when it has another form */
    public PercentileLatencyCutoffs asPercentileLatencyCutoffs() {
        return Json.<PercentileLatencyCutoffs>as(raw(), PercentileLatencyCutoffs::matches, PercentileLatencyCutoffs::of);
    }
}

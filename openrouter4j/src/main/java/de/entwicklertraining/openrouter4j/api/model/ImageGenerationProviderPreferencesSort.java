package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The sorting strategy to use for this request, if "order" is not specified. With partition "none", no load balancing is performed; otherwise "price", "latency" and "throughput" keep load balancing but prioritize the endpoints that do best on that attribute.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ImageGenerationProviderPreferencesSort extends JsonValue {

    private ImageGenerationProviderPreferencesSort(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ImageGenerationProviderPreferencesSort of(Object raw) {
        return raw == null ? null : new ImageGenerationProviderPreferencesSort(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code ProviderSort} form. */
    public static ImageGenerationProviderPreferencesSort of(ProviderSort value) {
        return of((Object) value);
    }

    /** @return this value as {@code ProviderSort}, or {@code null} when it has another form */
    public ProviderSort asProviderSort() {
        return Json.<ProviderSort>as(raw(), ProviderSort::matches, ProviderSort::of);
    }

    /** Creates this value from its {@code ProviderSortConfig} form. */
    public static ImageGenerationProviderPreferencesSort of(ProviderSortConfig value) {
        return of((Object) value);
    }

    /** @return this value as {@code ProviderSortConfig}, or {@code null} when it has another form */
    public ProviderSortConfig asProviderSortConfig() {
        return Json.<ProviderSortConfig>as(raw(), ProviderSortConfig::matches, ProviderSortConfig::of);
    }
}

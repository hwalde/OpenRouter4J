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
public final class ProviderRoutingConfigSummaryDefaultItem extends JsonValue {

    private ProviderRoutingConfigSummaryDefaultItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ProviderRoutingConfigSummaryDefaultItem of(Object raw) {
        return raw == null ? null : new ProviderRoutingConfigSummaryDefaultItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code ProviderRoutingConfigSummaryDefaultItemWithProvider} form. */
    public static ProviderRoutingConfigSummaryDefaultItem of(ProviderRoutingConfigSummaryDefaultItemWithProvider value) {
        return of((Object) value);
    }

    /** @return this value as {@code ProviderRoutingConfigSummaryDefaultItemWithProvider}, or {@code null} when it has another form */
    public ProviderRoutingConfigSummaryDefaultItemWithProvider asProviderRoutingConfigSummaryDefaultItemWithProvider() {
        return Json.<ProviderRoutingConfigSummaryDefaultItemWithProvider>as(raw(), ProviderRoutingConfigSummaryDefaultItemWithProvider::matches, ProviderRoutingConfigSummaryDefaultItemWithProvider::of);
    }

    /** Creates this value from its {@code ProviderRoutingConfigSummaryDefaultItemWithSplit} form. */
    public static ProviderRoutingConfigSummaryDefaultItem of(ProviderRoutingConfigSummaryDefaultItemWithSplit value) {
        return of((Object) value);
    }

    /** @return this value as {@code ProviderRoutingConfigSummaryDefaultItemWithSplit}, or {@code null} when it has another form */
    public ProviderRoutingConfigSummaryDefaultItemWithSplit asProviderRoutingConfigSummaryDefaultItemWithSplit() {
        return Json.<ProviderRoutingConfigSummaryDefaultItemWithSplit>as(raw(), ProviderRoutingConfigSummaryDefaultItemWithSplit::matches, ProviderRoutingConfigSummaryDefaultItemWithSplit::of);
    }
}

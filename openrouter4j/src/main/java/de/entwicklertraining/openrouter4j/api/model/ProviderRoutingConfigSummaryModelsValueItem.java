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
public final class ProviderRoutingConfigSummaryModelsValueItem extends JsonValue {

    private ProviderRoutingConfigSummaryModelsValueItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ProviderRoutingConfigSummaryModelsValueItem of(Object raw) {
        return raw == null ? null : new ProviderRoutingConfigSummaryModelsValueItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code ProviderRoutingConfigSummaryModelsValueItemWithProvider} form. */
    public static ProviderRoutingConfigSummaryModelsValueItem of(ProviderRoutingConfigSummaryModelsValueItemWithProvider value) {
        return of((Object) value);
    }

    /** @return this value as {@code ProviderRoutingConfigSummaryModelsValueItemWithProvider}, or {@code null} when it has another form */
    public ProviderRoutingConfigSummaryModelsValueItemWithProvider asProviderRoutingConfigSummaryModelsValueItemWithProvider() {
        return Json.<ProviderRoutingConfigSummaryModelsValueItemWithProvider>as(raw(), ProviderRoutingConfigSummaryModelsValueItemWithProvider::matches, ProviderRoutingConfigSummaryModelsValueItemWithProvider::of);
    }

    /** Creates this value from its {@code ProviderRoutingConfigSummaryModelsValueItemWithSplit} form. */
    public static ProviderRoutingConfigSummaryModelsValueItem of(ProviderRoutingConfigSummaryModelsValueItemWithSplit value) {
        return of((Object) value);
    }

    /** @return this value as {@code ProviderRoutingConfigSummaryModelsValueItemWithSplit}, or {@code null} when it has another form */
    public ProviderRoutingConfigSummaryModelsValueItemWithSplit asProviderRoutingConfigSummaryModelsValueItemWithSplit() {
        return Json.<ProviderRoutingConfigSummaryModelsValueItemWithSplit>as(raw(), ProviderRoutingConfigSummaryModelsValueItemWithSplit::matches, ProviderRoutingConfigSummaryModelsValueItemWithSplit::of);
    }
}

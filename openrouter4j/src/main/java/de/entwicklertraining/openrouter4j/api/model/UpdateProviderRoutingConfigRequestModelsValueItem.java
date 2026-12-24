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
public final class UpdateProviderRoutingConfigRequestModelsValueItem extends JsonValue {

    private UpdateProviderRoutingConfigRequestModelsValueItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static UpdateProviderRoutingConfigRequestModelsValueItem of(Object raw) {
        return raw == null ? null : new UpdateProviderRoutingConfigRequestModelsValueItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code UpdateProviderRoutingConfigRequestModelsValueItemWithProvider} form. */
    public static UpdateProviderRoutingConfigRequestModelsValueItem of(UpdateProviderRoutingConfigRequestModelsValueItemWithProvider value) {
        return of((Object) value);
    }

    /** @return this value as {@code UpdateProviderRoutingConfigRequestModelsValueItemWithProvider}, or {@code null} when it has another form */
    public UpdateProviderRoutingConfigRequestModelsValueItemWithProvider asUpdateProviderRoutingConfigRequestModelsValueItemWithProvider() {
        return Json.<UpdateProviderRoutingConfigRequestModelsValueItemWithProvider>as(raw(), UpdateProviderRoutingConfigRequestModelsValueItemWithProvider::matches, UpdateProviderRoutingConfigRequestModelsValueItemWithProvider::of);
    }

    /** Creates this value from its {@code UpdateProviderRoutingConfigRequestModelsValueItemWithSplit} form. */
    public static UpdateProviderRoutingConfigRequestModelsValueItem of(UpdateProviderRoutingConfigRequestModelsValueItemWithSplit value) {
        return of((Object) value);
    }

    /** @return this value as {@code UpdateProviderRoutingConfigRequestModelsValueItemWithSplit}, or {@code null} when it has another form */
    public UpdateProviderRoutingConfigRequestModelsValueItemWithSplit asUpdateProviderRoutingConfigRequestModelsValueItemWithSplit() {
        return Json.<UpdateProviderRoutingConfigRequestModelsValueItemWithSplit>as(raw(), UpdateProviderRoutingConfigRequestModelsValueItemWithSplit::matches, UpdateProviderRoutingConfigRequestModelsValueItemWithSplit::of);
    }
}

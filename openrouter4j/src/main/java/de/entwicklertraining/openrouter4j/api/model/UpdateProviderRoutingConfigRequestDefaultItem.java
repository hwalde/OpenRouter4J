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
public final class UpdateProviderRoutingConfigRequestDefaultItem extends JsonValue {

    private UpdateProviderRoutingConfigRequestDefaultItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static UpdateProviderRoutingConfigRequestDefaultItem of(Object raw) {
        return raw == null ? null : new UpdateProviderRoutingConfigRequestDefaultItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code UpdateProviderRoutingConfigRequestDefaultItemWithProvider} form. */
    public static UpdateProviderRoutingConfigRequestDefaultItem of(UpdateProviderRoutingConfigRequestDefaultItemWithProvider value) {
        return of((Object) value);
    }

    /** @return this value as {@code UpdateProviderRoutingConfigRequestDefaultItemWithProvider}, or {@code null} when it has another form */
    public UpdateProviderRoutingConfigRequestDefaultItemWithProvider asUpdateProviderRoutingConfigRequestDefaultItemWithProvider() {
        return Json.<UpdateProviderRoutingConfigRequestDefaultItemWithProvider>as(raw(), UpdateProviderRoutingConfigRequestDefaultItemWithProvider::matches, UpdateProviderRoutingConfigRequestDefaultItemWithProvider::of);
    }

    /** Creates this value from its {@code UpdateProviderRoutingConfigRequestDefaultItemWithSplit} form. */
    public static UpdateProviderRoutingConfigRequestDefaultItem of(UpdateProviderRoutingConfigRequestDefaultItemWithSplit value) {
        return of((Object) value);
    }

    /** @return this value as {@code UpdateProviderRoutingConfigRequestDefaultItemWithSplit}, or {@code null} when it has another form */
    public UpdateProviderRoutingConfigRequestDefaultItemWithSplit asUpdateProviderRoutingConfigRequestDefaultItemWithSplit() {
        return Json.<UpdateProviderRoutingConfigRequestDefaultItemWithSplit>as(raw(), UpdateProviderRoutingConfigRequestDefaultItemWithSplit::matches, UpdateProviderRoutingConfigRequestDefaultItemWithSplit::of);
    }
}

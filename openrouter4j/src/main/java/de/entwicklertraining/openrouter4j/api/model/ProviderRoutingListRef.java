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
public final class ProviderRoutingListRef extends JsonValue {

    private ProviderRoutingListRef(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ProviderRoutingListRef of(Object raw) {
        return raw == null ? null : new ProviderRoutingListRef(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code ProviderRoutingListRefWithLevel} form. */
    public static ProviderRoutingListRef of(ProviderRoutingListRefWithLevel value) {
        return of((Object) value);
    }

    /** @return this value as {@code ProviderRoutingListRefWithLevel}, or {@code null} when it has another form */
    public ProviderRoutingListRefWithLevel asProviderRoutingListRefWithLevel() {
        return Json.<ProviderRoutingListRefWithLevel>as(raw(), ProviderRoutingListRefWithLevel::matches, ProviderRoutingListRefWithLevel::of);
    }

    /** Creates this value from its {@code ProviderRoutingListRefWithKey} form. */
    public static ProviderRoutingListRef of(ProviderRoutingListRefWithKey value) {
        return of((Object) value);
    }

    /** @return this value as {@code ProviderRoutingListRefWithKey}, or {@code null} when it has another form */
    public ProviderRoutingListRefWithKey asProviderRoutingListRefWithKey() {
        return Json.<ProviderRoutingListRefWithKey>as(raw(), ProviderRoutingListRefWithKey::matches, ProviderRoutingListRefWithKey::of);
    }

    /** @return JSON field {@code level}, which every form has, or {@code null} when absent */
    public String level() {
        return get("level", Json::string);
    }
}

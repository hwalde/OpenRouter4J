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
public final class STTRequestProviderOnlyItem extends JsonValue {

    private STTRequestProviderOnlyItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static STTRequestProviderOnlyItem of(Object raw) {
        return raw == null ? null : new STTRequestProviderOnlyItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code ProviderName} form. */
    public static STTRequestProviderOnlyItem of(ProviderName value) {
        return of((Object) value);
    }

    /** @return this value as {@code ProviderName}, or {@code null} when it has another form */
    public ProviderName asProviderName() {
        return Json.<ProviderName>as(raw(), ProviderName::matches, ProviderName::of);
    }

    /** Creates this value from its {@code String} form. */
    public static STTRequestProviderOnlyItem of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }
}

package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Either `"all"` to cover every model or a non-empty list of exact model slugs.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GuardrailCapacityLimitModels extends JsonValue {

    private GuardrailCapacityLimitModels(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static GuardrailCapacityLimitModels of(Object raw) {
        return raw == null ? null : new GuardrailCapacityLimitModels(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code String} form. */
    public static GuardrailCapacityLimitModels of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }

    /** Creates this value from its {@code List<String>} form. */
    public static GuardrailCapacityLimitModels ofListString(List<String> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<String>}, or {@code null} when it has another form */
    public List<String> asListString() {
        return Json.<List<String>>as(raw(), Json.isList(Json::isString), Json.list(Json::string));
    }
}

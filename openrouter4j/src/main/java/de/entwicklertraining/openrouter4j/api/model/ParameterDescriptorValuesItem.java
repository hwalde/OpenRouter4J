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
public final class ParameterDescriptorValuesItem extends JsonValue {

    private ParameterDescriptorValuesItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ParameterDescriptorValuesItem of(Object raw) {
        return raw == null ? null : new ParameterDescriptorValuesItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code String} form. */
    public static ParameterDescriptorValuesItem of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }

    /** Creates this value from its {@code Double} form. */
    public static ParameterDescriptorValuesItem of(Double value) {
        return of((Object) value);
    }

    /** @return this value as {@code Double}, or {@code null} when it has another form */
    public Double asDouble() {
        return Json.<Double>as(raw(), Json::isNumber, Json::number);
    }
}

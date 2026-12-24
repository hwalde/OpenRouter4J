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
public final class ImageGenerationServerToolConfigValue extends JsonValue {

    private ImageGenerationServerToolConfigValue(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ImageGenerationServerToolConfigValue of(Object raw) {
        return raw == null ? null : new ImageGenerationServerToolConfigValue(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code String} form. */
    public static ImageGenerationServerToolConfigValue of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }

    /** Creates this value from its {@code Double} form. */
    public static ImageGenerationServerToolConfigValue of(Double value) {
        return of((Object) value);
    }

    /** @return this value as {@code Double}, or {@code null} when it has another form */
    public Double asDouble() {
        return Json.<Double>as(raw(), Json::isNumber, Json::number);
    }

    /** Creates this value from its {@code Boolean} form. */
    public static ImageGenerationServerToolConfigValue of(Boolean value) {
        return of((Object) value);
    }

    /** @return this value as {@code Boolean}, or {@code null} when it has another form */
    public Boolean asBoolean() {
        return Json.<Boolean>as(raw(), Json::isBoolean, Json::bool);
    }

    /** Creates this value from its {@code List<Object>} form. */
    public static ImageGenerationServerToolConfigValue ofListObject(List<Object> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<Object>}, or {@code null} when it has another form */
    public List<Object> asListObject() {
        return Json.<List<Object>>as(raw(), Json.isList(Json::anything), Json.list(Json::any));
    }
}

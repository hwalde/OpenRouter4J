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
public final class ArmorAutoModeSoftDenyItem extends JsonValue {

    private ArmorAutoModeSoftDenyItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ArmorAutoModeSoftDenyItem of(Object raw) {
        return raw == null ? null : new ArmorAutoModeSoftDenyItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code String} form. */
    public static ArmorAutoModeSoftDenyItem of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }

    /** Creates this value from its {@code ArmorRule} form. */
    public static ArmorAutoModeSoftDenyItem of(ArmorRule value) {
        return of((Object) value);
    }

    /** @return this value as {@code ArmorRule}, or {@code null} when it has another form */
    public ArmorRule asArmorRule() {
        return Json.<ArmorRule>as(raw(), ArmorRule::matches, ArmorRule::of);
    }
}

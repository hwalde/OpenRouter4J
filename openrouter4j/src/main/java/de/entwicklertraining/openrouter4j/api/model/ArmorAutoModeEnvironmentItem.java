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
public final class ArmorAutoModeEnvironmentItem extends JsonValue {

    private ArmorAutoModeEnvironmentItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ArmorAutoModeEnvironmentItem of(Object raw) {
        return raw == null ? null : new ArmorAutoModeEnvironmentItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code String} form. */
    public static ArmorAutoModeEnvironmentItem of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }

    /** Creates this value from its {@code ArmorEnvironmentEntry} form. */
    public static ArmorAutoModeEnvironmentItem of(ArmorEnvironmentEntry value) {
        return of((Object) value);
    }

    /** @return this value as {@code ArmorEnvironmentEntry}, or {@code null} when it has another form */
    public ArmorEnvironmentEntry asArmorEnvironmentEntry() {
        return Json.<ArmorEnvironmentEntry>as(raw(), ArmorEnvironmentEntry::matches, ArmorEnvironmentEntry::of);
    }
}

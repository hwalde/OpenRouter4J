package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Text response format configuration
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class Formats extends JsonValue {

    private Formats(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static Formats of(Object raw) {
        return raw == null ? null : new Formats(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code FormatTextConfig} form. */
    public static Formats of(FormatTextConfig value) {
        return of((Object) value);
    }

    /** @return this value as {@code FormatTextConfig}, or {@code null} when it has another form */
    public FormatTextConfig asFormatTextConfig() {
        return Json.<FormatTextConfig>as(raw(), FormatTextConfig::matches, FormatTextConfig::of);
    }

    /** Creates this value from its {@code FormatJsonObjectConfig} form. */
    public static Formats of(FormatJsonObjectConfig value) {
        return of((Object) value);
    }

    /** @return this value as {@code FormatJsonObjectConfig}, or {@code null} when it has another form */
    public FormatJsonObjectConfig asFormatJsonObjectConfig() {
        return Json.<FormatJsonObjectConfig>as(raw(), FormatJsonObjectConfig::matches, FormatJsonObjectConfig::of);
    }

    /** Creates this value from its {@code FormatJsonSchemaConfig} form. */
    public static Formats of(FormatJsonSchemaConfig value) {
        return of((Object) value);
    }

    /** @return this value as {@code FormatJsonSchemaConfig}, or {@code null} when it has another form */
    public FormatJsonSchemaConfig asFormatJsonSchemaConfig() {
        return Json.<FormatJsonSchemaConfig>as(raw(), FormatJsonSchemaConfig::matches, FormatJsonSchemaConfig::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}

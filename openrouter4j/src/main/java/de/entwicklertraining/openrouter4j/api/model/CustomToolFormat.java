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
public final class CustomToolFormat extends JsonValue {

    private CustomToolFormat(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CustomToolFormat of(Object raw) {
        return raw == null ? null : new CustomToolFormat(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code CustomToolFormatText} form. */
    public static CustomToolFormat of(CustomToolFormatText value) {
        return of((Object) value);
    }

    /** @return this value as {@code CustomToolFormatText}, or {@code null} when it has another form */
    public CustomToolFormatText asCustomToolFormatText() {
        return Json.<CustomToolFormatText>as(raw(), CustomToolFormatText::matches, CustomToolFormatText::of);
    }

    /** Creates this value from its {@code CustomToolFormatGrammar} form. */
    public static CustomToolFormat of(CustomToolFormatGrammar value) {
        return of((Object) value);
    }

    /** @return this value as {@code CustomToolFormatGrammar}, or {@code null} when it has another form */
    public CustomToolFormatGrammar asCustomToolFormatGrammar() {
        return Json.<CustomToolFormatGrammar>as(raw(), CustomToolFormatGrammar::matches, CustomToolFormatGrammar::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}

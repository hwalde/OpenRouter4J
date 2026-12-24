package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Audio to transcribe: inline base64 bytes, or a URL the provider downloads directly.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class STTInputAudio extends JsonValue {

    private STTInputAudio(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static STTInputAudio of(Object raw) {
        return raw == null ? null : new STTInputAudio(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code STTInlineInputAudio} form. */
    public static STTInputAudio of(STTInlineInputAudio value) {
        return of((Object) value);
    }

    /** @return this value as {@code STTInlineInputAudio}, or {@code null} when it has another form */
    public STTInlineInputAudio asSTTInlineInputAudio() {
        return Json.<STTInlineInputAudio>as(raw(), STTInlineInputAudio::matches, STTInlineInputAudio::of);
    }

    /** Creates this value from its {@code STTUrlInputAudio} form. */
    public static STTInputAudio of(STTUrlInputAudio value) {
        return of((Object) value);
    }

    /** @return this value as {@code STTUrlInputAudio}, or {@code null} when it has another form */
    public STTUrlInputAudio asSTTUrlInputAudio() {
        return Json.<STTUrlInputAudio>as(raw(), STTUrlInputAudio::matches, STTUrlInputAudio::of);
    }

    /** @return JSON field {@code format}, which every form has, or {@code null} when absent */
    public String format() {
        return get("format", Json::string);
    }
}

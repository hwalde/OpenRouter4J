package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Text to synthesize, or a list of turns for multi-speaker input. Each turn has its own text, voice, and instructions. Multi-speaker input is supported by Gemini TTS models, by Fish Audio models other than S1, and by Speechify dialogue models.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class SpeechInput extends JsonValue {

    private SpeechInput(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SpeechInput of(Object raw) {
        return raw == null ? null : new SpeechInput(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code String} form. */
    public static SpeechInput of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }

    /** Creates this value from its {@code List<SpeechTurn>} form. */
    public static SpeechInput ofListSpeechTurn(List<SpeechTurn> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<SpeechTurn>}, or {@code null} when it has another form */
    public List<SpeechTurn> asListSpeechTurn() {
        return Json.<List<SpeechTurn>>as(raw(), Json.isList(SpeechTurn::matches), Json.list(SpeechTurn::of));
    }
}

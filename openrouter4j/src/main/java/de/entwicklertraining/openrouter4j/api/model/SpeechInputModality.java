package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * An input the model accepts. `audio` and `image` are `input_references` for voice cloning and voice design, and `audio` is also the clip `separate_tracks` splits; `video` is a reference video the generated audio is made for.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class SpeechInputModality extends JsonValue {

    private SpeechInputModality(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SpeechInputModality of(Object raw) {
        return raw == null ? null : new SpeechInputModality(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code SpeechInputModalityText} form. */
    public static SpeechInputModality of(SpeechInputModalityText value) {
        return of((Object) value);
    }

    /** @return this value as {@code SpeechInputModalityText}, or {@code null} when it has another form */
    public SpeechInputModalityText asSpeechInputModalityText() {
        return Json.<SpeechInputModalityText>as(raw(), SpeechInputModalityText::matches, SpeechInputModalityText::of);
    }

    /** Creates this value from its {@code SpeechInputModalityAudio} form. */
    public static SpeechInputModality of(SpeechInputModalityAudio value) {
        return of((Object) value);
    }

    /** @return this value as {@code SpeechInputModalityAudio}, or {@code null} when it has another form */
    public SpeechInputModalityAudio asSpeechInputModalityAudio() {
        return Json.<SpeechInputModalityAudio>as(raw(), SpeechInputModalityAudio::matches, SpeechInputModalityAudio::of);
    }

    /** Creates this value from its {@code SpeechInputModalityImage} form. */
    public static SpeechInputModality of(SpeechInputModalityImage value) {
        return of((Object) value);
    }

    /** @return this value as {@code SpeechInputModalityImage}, or {@code null} when it has another form */
    public SpeechInputModalityImage asSpeechInputModalityImage() {
        return Json.<SpeechInputModalityImage>as(raw(), SpeechInputModalityImage::matches, SpeechInputModalityImage::of);
    }

    /** Creates this value from its {@code SpeechInputModalityVideo} form. */
    public static SpeechInputModality of(SpeechInputModalityVideo value) {
        return of((Object) value);
    }

    /** @return this value as {@code SpeechInputModalityVideo}, or {@code null} when it has another form */
    public SpeechInputModalityVideo asSpeechInputModalityVideo() {
        return Json.<SpeechInputModalityVideo>as(raw(), SpeechInputModalityVideo::matches, SpeechInputModalityVideo::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}

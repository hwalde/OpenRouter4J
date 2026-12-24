package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Reference content part for stateless voice cloning or voice design
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class SpeechInputReference extends JsonValue {

    private SpeechInputReference(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SpeechInputReference of(Object raw) {
        return raw == null ? null : new SpeechInputReference(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code SpeechInputReferenceAudio} form. */
    public static SpeechInputReference of(SpeechInputReferenceAudio value) {
        return of((Object) value);
    }

    /** @return this value as {@code SpeechInputReferenceAudio}, or {@code null} when it has another form */
    public SpeechInputReferenceAudio asSpeechInputReferenceAudio() {
        return Json.<SpeechInputReferenceAudio>as(raw(), SpeechInputReferenceAudio::matches, SpeechInputReferenceAudio::of);
    }

    /** Creates this value from its {@code SpeechInputReferenceText} form. */
    public static SpeechInputReference of(SpeechInputReferenceText value) {
        return of((Object) value);
    }

    /** @return this value as {@code SpeechInputReferenceText}, or {@code null} when it has another form */
    public SpeechInputReferenceText asSpeechInputReferenceText() {
        return Json.<SpeechInputReferenceText>as(raw(), SpeechInputReferenceText::matches, SpeechInputReferenceText::of);
    }

    /** Creates this value from its {@code SpeechInputReferenceImage} form. */
    public static SpeechInputReference of(SpeechInputReferenceImage value) {
        return of((Object) value);
    }

    /** @return this value as {@code SpeechInputReferenceImage}, or {@code null} when it has another form */
    public SpeechInputReferenceImage asSpeechInputReferenceImage() {
        return Json.<SpeechInputReferenceImage>as(raw(), SpeechInputReferenceImage::matches, SpeechInputReferenceImage::of);
    }

    /** Creates this value from its {@code SpeechInputReferenceVideo} form. */
    public static SpeechInputReference of(SpeechInputReferenceVideo value) {
        return of((Object) value);
    }

    /** @return this value as {@code SpeechInputReferenceVideo}, or {@code null} when it has another form */
    public SpeechInputReferenceVideo asSpeechInputReferenceVideo() {
        return Json.<SpeechInputReferenceVideo>as(raw(), SpeechInputReferenceVideo::matches, SpeechInputReferenceVideo::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}

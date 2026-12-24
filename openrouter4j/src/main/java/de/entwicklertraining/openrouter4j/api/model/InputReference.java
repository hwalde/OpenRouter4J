package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A reference asset used to guide video generation. Image references are the most widely supported; audio and video references are only accepted by providers that advertise those input modalities (including BytePlus Seedance generation 2 and newer).
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class InputReference extends JsonValue {

    private InputReference(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static InputReference of(Object raw) {
        return raw == null ? null : new InputReference(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code ContentPartImage} form. */
    public static InputReference of(ContentPartImage value) {
        return of((Object) value);
    }

    /** @return this value as {@code ContentPartImage}, or {@code null} when it has another form */
    public ContentPartImage asContentPartImage() {
        return Json.<ContentPartImage>as(raw(), ContentPartImage::matches, ContentPartImage::of);
    }

    /** Creates this value from its {@code ContentPartAudio} form. */
    public static InputReference of(ContentPartAudio value) {
        return of((Object) value);
    }

    /** @return this value as {@code ContentPartAudio}, or {@code null} when it has another form */
    public ContentPartAudio asContentPartAudio() {
        return Json.<ContentPartAudio>as(raw(), ContentPartAudio::matches, ContentPartAudio::of);
    }

    /** Creates this value from its {@code ContentPartVideo} form. */
    public static InputReference of(ContentPartVideo value) {
        return of((Object) value);
    }

    /** @return this value as {@code ContentPartVideo}, or {@code null} when it has another form */
    public ContentPartVideo asContentPartVideo() {
        return Json.<ContentPartVideo>as(raw(), ContentPartVideo::matches, ContentPartVideo::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}

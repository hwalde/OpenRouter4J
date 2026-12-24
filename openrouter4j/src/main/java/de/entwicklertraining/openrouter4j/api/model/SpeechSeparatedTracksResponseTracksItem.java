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
public final class SpeechSeparatedTracksResponseTracksItem extends JsonValue {

    private SpeechSeparatedTracksResponseTracksItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SpeechSeparatedTracksResponseTracksItem of(Object raw) {
        return raw == null ? null : new SpeechSeparatedTracksResponseTracksItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code SpeechAudioTrack} form. */
    public static SpeechSeparatedTracksResponseTracksItem of(SpeechAudioTrack value) {
        return of((Object) value);
    }

    /** @return this value as {@code SpeechAudioTrack}, or {@code null} when it has another form */
    public SpeechAudioTrack asSpeechAudioTrack() {
        return Json.<SpeechAudioTrack>as(raw(), SpeechAudioTrack::matches, SpeechAudioTrack::of);
    }

    /** Creates this value from its {@code SpeechAudioTrackUrl} form. */
    public static SpeechSeparatedTracksResponseTracksItem of(SpeechAudioTrackUrl value) {
        return of((Object) value);
    }

    /** @return this value as {@code SpeechAudioTrackUrl}, or {@code null} when it has another form */
    public SpeechAudioTrackUrl asSpeechAudioTrackUrl() {
        return Json.<SpeechAudioTrackUrl>as(raw(), SpeechAudioTrackUrl::matches, SpeechAudioTrackUrl::of);
    }

    /** @return JSON field {@code description}, which every form has, or {@code null} when absent */
    public String description() {
        return get("description", Json::string);
    }

    /** @return JSON field {@code media_type}, which every form has, or {@code null} when absent */
    public String mediaType() {
        return get("media_type", Json::string);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}

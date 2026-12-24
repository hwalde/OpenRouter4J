package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * One separated track with its audio as base64.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class SpeechAudioTrack extends JsonValue {

    private SpeechAudioTrack(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SpeechAudioTrack of(Object raw) {
        return raw == null ? null : new SpeechAudioTrack(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "speaker", "sfx", "bgm", "composite") && raw != null;
    }

    /**
     * Base64-encoded audio in the format named by `media_type`.
     *
     * @return JSON field {@code audio}, {@code null} (a list or map: empty) when absent
     */
    public String audio() {
        return get("audio", Json::string);
    }

    /**
     * The provider's short description of the track.
     *
     * @return JSON field {@code description}, {@code null} (a list or map: empty) when absent
     */
    public String description() {
        return get("description", Json::string);
    }

    /**
     * MIME type of the generated audio (for example `audio/mpeg` for mp3 or `audio/pcm;rate=24000;channels=1` for pcm).
     *
     * @return JSON field {@code media_type}, {@code null} (a list or map: empty) when absent
     */
    public String mediaType() {
        return get("media_type", Json::string);
    }

    /**
     * What the track holds: `speaker` (speech), `sfx` (sound effects), `bgm` (background music), or `composite` (several categories merged because the prompt asked for it).
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code audio}. Base64-encoded audio in the format named by `media_type`. */
        public Builder audio(String value) {
            Json.put(json, "audio", value);
            return this;
        }

        /** Sets {@code description}. The provider's short description of the track. */
        public Builder description(String value) {
            Json.put(json, "description", value);
            return this;
        }

        /** Sets {@code media_type}. MIME type of the generated audio (for example `audio/mpeg` for mp3 or `audio/pcm;rate=24000;channels=1` for pcm). */
        public Builder mediaType(String value) {
            Json.put(json, "media_type", value);
            return this;
        }

        /** Sets {@code type}. What the track holds: `speaker` (speech), `sfx` (sound effects), `bgm` (background music), or `composite` (several categories merged because the prompt asked for it). */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public SpeechAudioTrack build() {

            Json.require(json, "audio");

            Json.require(json, "media_type");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

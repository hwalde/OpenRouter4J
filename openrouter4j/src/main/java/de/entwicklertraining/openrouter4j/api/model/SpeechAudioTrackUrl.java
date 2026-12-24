package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * One separated track as a signed download URL.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class SpeechAudioTrackUrl extends JsonValue {

    private SpeechAudioTrackUrl(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SpeechAudioTrackUrl of(Object raw) {
        return raw == null ? null : new SpeechAudioTrackUrl(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "speaker", "sfx", "bgm", "composite") && raw != null;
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
     * Unix timestamp (seconds) when the signed download URL expires.
     *
     * @return JSON field {@code expires_at}, {@code null} (a list or map: empty) when absent
     */
    public Long expiresAt() {
        return get("expires_at", Json::integer);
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

    /**
     * Signed download URL for the generated audio, valid until `expires_at` (up to 24 hours).
     *
     * @return JSON field {@code url}, {@code null} (a list or map: empty) when absent
     */
    public String url() {
        return get("url", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code description}. The provider's short description of the track. */
        public Builder description(String value) {
            Json.put(json, "description", value);
            return this;
        }

        /** Sets {@code expires_at}. Unix timestamp (seconds) when the signed download URL expires. */
        public Builder expiresAt(Long value) {
            Json.put(json, "expires_at", value);
            return this;
        }

        /** Sets {@code expires_at}. Unix timestamp (seconds) when the signed download URL expires. */
        public Builder expiresAt(long value) {
            Json.put(json, "expires_at", value);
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

        /** Sets {@code url}. Signed download URL for the generated audio, valid until `expires_at` (up to 24 hours). */
        public Builder url(String value) {
            Json.put(json, "url", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public SpeechAudioTrackUrl build() {

            Json.require(json, "expires_at");

            Json.require(json, "media_type");

            Json.require(json, "type");

            Json.require(json, "url");

            return of(Json.copy(json));
        }
    }
}

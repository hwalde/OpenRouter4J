package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Signed download URL response for a request with `timestamp_granularities`, plus the requested timings.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class SpeechTimedUrlResponse extends JsonValue {

    private SpeechTimedUrlResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SpeechTimedUrlResponse of(Object raw) {
        return raw == null ? null : new SpeechTimedUrlResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "expires_at") && Json.has(raw, "media_type") && Json.has(raw, "url") && raw != null;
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
     * Signed download URL for the generated audio, valid until `expires_at` (up to 24 hours).
     *
     * @return JSON field {@code url}, {@code null} (a list or map: empty) when absent
     */
    public String url() {
        return get("url", Json::string);
    }

    /**
     * Character timings, present when `timestamp_granularities` includes `character`.
     *
     * @return JSON field {@code characters}, {@code null} (a list or map: empty) when absent
     */
    public List<SpeechTimestamp> characters() {
        return getList("characters", Json.list(SpeechTimestamp::of));
    }

    /**
     * Word timings, present when `timestamp_granularities` includes `word`. Grouped from character timings by splitting on whitespace, so unspaced scripts (such as Japanese or Chinese) may return one span per unspaced run.
     *
     * @return JSON field {@code words}, {@code null} (a list or map: empty) when absent
     */
    public List<SpeechTimestamp> words() {
        return getList("words", Json.list(SpeechTimestamp::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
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

        /** Sets {@code url}. Signed download URL for the generated audio, valid until `expires_at` (up to 24 hours). */
        public Builder url(String value) {
            Json.put(json, "url", value);
            return this;
        }

        /** Sets {@code characters}. Character timings, present when `timestamp_granularities` includes `character`. */
        public Builder characters(List<SpeechTimestamp> value) {
            Json.put(json, "characters", value);
            return this;
        }

        /** Sets {@code characters}. Character timings, present when `timestamp_granularities` includes `character`. */
        public Builder characters(SpeechTimestamp... values) {
            Json.put(json, "characters", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code characters}. Character timings, present when `timestamp_granularities` includes `character`. */
        public Builder addCharacter(SpeechTimestamp value) {
            Json.add(json, "characters", value);
            return this;
        }

        /** Adds one entry to {@code characters}. Character timings, present when `timestamp_granularities` includes `character`. */
        public Builder addCharacter(UnaryOperator<SpeechTimestamp.Builder> spec) {
            Json.add(json, "characters", spec.apply(SpeechTimestamp.builder()).build());
            return this;
        }

        /** Sets {@code words}. Word timings, present when `timestamp_granularities` includes `word`. Grouped from character timings by splitting on whitespace, so unspaced scripts (such as Japanese or Chinese) may return one span per unspaced run. */
        public Builder words(List<SpeechTimestamp> value) {
            Json.put(json, "words", value);
            return this;
        }

        /** Sets {@code words}. Word timings, present when `timestamp_granularities` includes `word`. Grouped from character timings by splitting on whitespace, so unspaced scripts (such as Japanese or Chinese) may return one span per unspaced run. */
        public Builder words(SpeechTimestamp... values) {
            Json.put(json, "words", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code words}. Word timings, present when `timestamp_granularities` includes `word`. Grouped from character timings by splitting on whitespace, so unspaced scripts (such as Japanese or Chinese) may return one span per unspaced run. */
        public Builder addWord(SpeechTimestamp value) {
            Json.add(json, "words", value);
            return this;
        }

        /** Adds one entry to {@code words}. Word timings, present when `timestamp_granularities` includes `word`. Grouped from character timings by splitting on whitespace, so unspaced scripts (such as Japanese or Chinese) may return one span per unspaced run. */
        public Builder addWord(UnaryOperator<SpeechTimestamp.Builder> spec) {
            Json.add(json, "words", spec.apply(SpeechTimestamp.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public SpeechTimedUrlResponse build() {

            Json.require(json, "expires_at");

            Json.require(json, "media_type");

            Json.require(json, "url");

            return of(Json.copy(json));
        }
    }
}

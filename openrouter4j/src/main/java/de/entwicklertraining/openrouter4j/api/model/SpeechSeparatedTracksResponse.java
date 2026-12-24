package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * JSON response for a request with `separate_tracks`: one entry per separated track.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class SpeechSeparatedTracksResponse extends JsonValue {

    private SpeechSeparatedTracksResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SpeechSeparatedTracksResponse of(Object raw) {
        return raw == null ? null : new SpeechSeparatedTracksResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "tracks") && raw != null;
    }

    /**
     * The separated tracks in provider order (up to six). Each carries base64 `audio`, or `url` and `expires_at` when `output_delivery` is `url` and a signed URL could be issued.
     *
     * @return JSON field {@code tracks}, {@code null} (a list or map: empty) when absent
     */
    public List<SpeechSeparatedTracksResponseTracksItem> tracks() {
        return getList("tracks", Json.list(SpeechSeparatedTracksResponseTracksItem::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code tracks}. The separated tracks in provider order (up to six). Each carries base64 `audio`, or `url` and `expires_at` when `output_delivery` is `url` and a signed URL could be issued. */
        public Builder tracks(List<SpeechSeparatedTracksResponseTracksItem> value) {
            Json.put(json, "tracks", value);
            return this;
        }

        /** Sets {@code tracks}. The separated tracks in provider order (up to six). Each carries base64 `audio`, or `url` and `expires_at` when `output_delivery` is `url` and a signed URL could be issued. */
        public Builder tracks(SpeechSeparatedTracksResponseTracksItem... values) {
            Json.put(json, "tracks", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code tracks}. The separated tracks in provider order (up to six). Each carries base64 `audio`, or `url` and `expires_at` when `output_delivery` is `url` and a signed URL could be issued. */
        public Builder addTrack(SpeechSeparatedTracksResponseTracksItem value) {
            Json.add(json, "tracks", value);
            return this;
        }

        /** Adds one entry to {@code tracks}. The separated tracks in provider order (up to six). Each carries base64 `audio`, or `url` and `expires_at` when `output_delivery` is `url` and a signed URL could be issued. */
        public Builder addTrack(SpeechAudioTrack value) {
            Json.add(json, "tracks", SpeechSeparatedTracksResponseTracksItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tracks}. The separated tracks in provider order (up to six). Each carries base64 `audio`, or `url` and `expires_at` when `output_delivery` is `url` and a signed URL could be issued. */
        public Builder addTrack(SpeechAudioTrackUrl value) {
            Json.add(json, "tracks", SpeechSeparatedTracksResponseTracksItem.of(value));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public SpeechSeparatedTracksResponse build() {

            Json.require(json, "tracks");

            return of(Json.copy(json));
        }
    }
}

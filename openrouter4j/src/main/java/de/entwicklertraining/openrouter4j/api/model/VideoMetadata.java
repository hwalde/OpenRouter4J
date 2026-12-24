package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Metadata your app read from the video.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class VideoMetadata extends JsonValue {

    private VideoMetadata(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VideoMetadata of(Object raw) {
        return raw == null ? null : new VideoMetadata(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "duration_seconds") && Json.has(raw, "has_audio") && Json.has(raw, "height") && Json.has(raw, "width") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code duration_seconds}, {@code null} (a list or map: empty) when absent
     */
    public Double durationSeconds() {
        return get("duration_seconds", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code has_audio}, {@code null} (a list or map: empty) when absent
     */
    public Boolean hasAudio() {
        return get("has_audio", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code height}, {@code null} (a list or map: empty) when absent
     */
    public Double height() {
        return get("height", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code source_fps}, {@code null} (a list or map: empty) when absent
     */
    public Double sourceFps() {
        return get("source_fps", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code width}, {@code null} (a list or map: empty) when absent
     */
    public Double width() {
        return get("width", Json::number);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code duration_seconds}.  */
        public Builder durationSeconds(Double value) {
            Json.put(json, "duration_seconds", value);
            return this;
        }

        /** Sets {@code duration_seconds}.  */
        public Builder durationSeconds(double value) {
            Json.put(json, "duration_seconds", value);
            return this;
        }

        /** Sets {@code has_audio}.  */
        public Builder hasAudio(Boolean value) {
            Json.put(json, "has_audio", value);
            return this;
        }

        /** Sets {@code has_audio}.  */
        public Builder hasAudio(boolean value) {
            Json.put(json, "has_audio", value);
            return this;
        }

        /** Sets {@code height}.  */
        public Builder height(Double value) {
            Json.put(json, "height", value);
            return this;
        }

        /** Sets {@code height}.  */
        public Builder height(double value) {
            Json.put(json, "height", value);
            return this;
        }

        /** Sets {@code source_fps}.  */
        public Builder sourceFps(Double value) {
            Json.put(json, "source_fps", value);
            return this;
        }

        /** Sets {@code source_fps}.  */
        public Builder sourceFps(double value) {
            Json.put(json, "source_fps", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code source_fps}. */
        public Builder sourceFpsNull() {
            json.put("source_fps", JSONObject.NULL);
            return this;
        }

        /** Sets {@code width}.  */
        public Builder width(Double value) {
            Json.put(json, "width", value);
            return this;
        }

        /** Sets {@code width}.  */
        public Builder width(double value) {
            Json.put(json, "width", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public VideoMetadata build() {

            Json.require(json, "duration_seconds");

            Json.require(json, "has_audio");

            Json.require(json, "height");

            Json.require(json, "width");

            return of(Json.copy(json));
        }
    }
}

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
public final class VideoReadResultAudio extends JsonValue {

    private VideoReadResultAudio(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VideoReadResultAudio of(Object raw) {
        return raw == null ? null : new VideoReadResultAudio(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "audio_url") && Json.has(raw, "start_seconds") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code audio_url}, {@code null} (a list or map: empty) when absent
     */
    public String audioUrl() {
        return get("audio_url", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code start_seconds}, {@code null} (a list or map: empty) when absent
     */
    public Double startSeconds() {
        return get("start_seconds", Json::number);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code audio_url}.  */
        public Builder audioUrl(String value) {
            Json.put(json, "audio_url", value);
            return this;
        }

        /** Sets {@code start_seconds}.  */
        public Builder startSeconds(Double value) {
            Json.put(json, "start_seconds", value);
            return this;
        }

        /** Sets {@code start_seconds}.  */
        public Builder startSeconds(double value) {
            Json.put(json, "start_seconds", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public VideoReadResultAudio build() {

            Json.require(json, "audio_url");

            Json.require(json, "start_seconds");

            return of(Json.copy(json));
        }
    }
}

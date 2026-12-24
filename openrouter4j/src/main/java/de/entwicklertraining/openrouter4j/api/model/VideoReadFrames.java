package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * How to sample frames: crop in source pixels first, then resize to `size`.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class VideoReadFrames extends JsonValue {

    private VideoReadFrames(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VideoReadFrames of(Object raw) {
        return raw == null ? null : new VideoReadFrames(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "fps") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code crop}, {@code null} (a list or map: empty) when absent
     */
    public VideoReadFramesCrop crop() {
        return get("crop", VideoReadFramesCrop::of);
    }

    /**
     *
     *
     * @return JSON field {@code fps}, {@code null} (a list or map: empty) when absent
     */
    public Double fps() {
        return get("fps", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code size}, {@code null} (a list or map: empty) when absent
     */
    public VideoReadFramesSize size() {
        return get("size", VideoReadFramesSize::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code crop}.  */
        public Builder crop(VideoReadFramesCrop value) {
            Json.put(json, "crop", value);
            return this;
        }

        /** Sets {@code crop}.  */
        public Builder crop(UnaryOperator<VideoReadFramesCrop.Builder> spec) {
            Json.put(json, "crop", spec.apply(VideoReadFramesCrop.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code crop}. */
        public Builder cropNull() {
            json.put("crop", JSONObject.NULL);
            return this;
        }

        /** Sets {@code fps}.  */
        public Builder fps(Double value) {
            Json.put(json, "fps", value);
            return this;
        }

        /** Sets {@code fps}.  */
        public Builder fps(double value) {
            Json.put(json, "fps", value);
            return this;
        }

        /** Sets {@code size}.  */
        public Builder size(VideoReadFramesSize value) {
            Json.put(json, "size", value);
            return this;
        }

        /** Sets {@code size}.  */
        public Builder size(UnaryOperator<VideoReadFramesSize.Builder> spec) {
            Json.put(json, "size", spec.apply(VideoReadFramesSize.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code size}. */
        public Builder sizeNull() {
            json.put("size", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public VideoReadFrames build() {

            Json.require(json, "fps");

            return of(Json.copy(json));
        }
    }
}

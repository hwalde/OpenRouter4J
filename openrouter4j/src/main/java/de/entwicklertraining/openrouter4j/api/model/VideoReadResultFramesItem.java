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
public final class VideoReadResultFramesItem extends JsonValue {

    private VideoReadResultFramesItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VideoReadResultFramesItem of(Object raw) {
        return raw == null ? null : new VideoReadResultFramesItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "image_url") && Json.has(raw, "timestamp_seconds") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code image_url}, {@code null} (a list or map: empty) when absent
     */
    public String imageUrl() {
        return get("image_url", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code timestamp_seconds}, {@code null} (a list or map: empty) when absent
     */
    public Double timestampSeconds() {
        return get("timestamp_seconds", Json::number);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code image_url}.  */
        public Builder imageUrl(String value) {
            Json.put(json, "image_url", value);
            return this;
        }

        /** Sets {@code timestamp_seconds}.  */
        public Builder timestampSeconds(Double value) {
            Json.put(json, "timestamp_seconds", value);
            return this;
        }

        /** Sets {@code timestamp_seconds}.  */
        public Builder timestampSeconds(double value) {
            Json.put(json, "timestamp_seconds", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public VideoReadResultFramesItem build() {

            Json.require(json, "image_url");

            Json.require(json, "timestamp_seconds");

            return of(Json.copy(json));
        }
    }
}

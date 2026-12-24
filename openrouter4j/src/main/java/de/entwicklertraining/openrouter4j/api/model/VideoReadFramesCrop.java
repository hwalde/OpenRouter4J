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
public final class VideoReadFramesCrop extends JsonValue {

    private VideoReadFramesCrop(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VideoReadFramesCrop of(Object raw) {
        return raw == null ? null : new VideoReadFramesCrop(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "height") && Json.has(raw, "width") && Json.has(raw, "x") && Json.has(raw, "y") && raw != null;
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
     * @return JSON field {@code width}, {@code null} (a list or map: empty) when absent
     */
    public Double width() {
        return get("width", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code x}, {@code null} (a list or map: empty) when absent
     */
    public Double x() {
        return get("x", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code y}, {@code null} (a list or map: empty) when absent
     */
    public Double y() {
        return get("y", Json::number);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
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

        /** Sets {@code x}.  */
        public Builder x(Double value) {
            Json.put(json, "x", value);
            return this;
        }

        /** Sets {@code x}.  */
        public Builder x(double value) {
            Json.put(json, "x", value);
            return this;
        }

        /** Sets {@code y}.  */
        public Builder y(Double value) {
            Json.put(json, "y", value);
            return this;
        }

        /** Sets {@code y}.  */
        public Builder y(double value) {
            Json.put(json, "y", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public VideoReadFramesCrop build() {

            Json.require(json, "height");

            Json.require(json, "width");

            Json.require(json, "x");

            Json.require(json, "y");

            return of(Json.copy(json));
        }
    }
}

package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Supported upscale factor range for video upscaling models
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class VideoModelUpscaleFactor extends JsonValue {

    private VideoModelUpscaleFactor(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VideoModelUpscaleFactor of(Object raw) {
        return raw == null ? null : new VideoModelUpscaleFactor(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code max}, {@code null} (a list or map: empty) when absent
     */
    public Double max() {
        return get("max", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code min}, {@code null} (a list or map: empty) when absent
     */
    public Double min() {
        return get("min", Json::number);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code max}.  */
        public Builder max(Double value) {
            Json.put(json, "max", value);
            return this;
        }

        /** Sets {@code max}.  */
        public Builder max(double value) {
            Json.put(json, "max", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code max}. */
        public Builder maxNull() {
            json.put("max", JSONObject.NULL);
            return this;
        }

        /** Sets {@code min}.  */
        public Builder min(Double value) {
            Json.put(json, "min", value);
            return this;
        }

        /** Sets {@code min}.  */
        public Builder min(double value) {
            Json.put(json, "min", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code min}. */
        public Builder minNull() {
            json.put("min", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public VideoModelUpscaleFactor build() {

            return of(Json.copy(json));
        }
    }
}

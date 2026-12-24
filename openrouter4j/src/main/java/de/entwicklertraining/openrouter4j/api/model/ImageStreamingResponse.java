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
public final class ImageStreamingResponse extends JsonValue {

    private ImageStreamingResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ImageStreamingResponse of(Object raw) {
        return raw == null ? null : new ImageStreamingResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "data") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public ImageStreamingResponseData data() {
        return get("data", ImageStreamingResponseData::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code data}.  */
        public Builder data(ImageStreamingResponseData value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(ImageGenPartialImageEvent value) {
            Json.put(json, "data", ImageStreamingResponseData.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(ImageGenTextChunkEvent value) {
            Json.put(json, "data", ImageStreamingResponseData.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(ImageGenCompletedEvent value) {
            Json.put(json, "data", ImageStreamingResponseData.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(ImageGenStreamErrorEvent value) {
            Json.put(json, "data", ImageStreamingResponseData.of(value));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ImageStreamingResponse build() {

            Json.require(json, "data");

            return of(Json.copy(json));
        }
    }
}

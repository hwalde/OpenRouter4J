package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Emitted when generation completes and the final image is available
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ImageGenCompletedEvent extends JsonValue {

    private ImageGenCompletedEvent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ImageGenCompletedEvent of(Object raw) {
        return raw == null ? null : new ImageGenCompletedEvent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "image_generation.completed") && raw != null;
    }

    /**
     * Base64-encoded final image data
     *
     * @return JSON field {@code b64_json}, {@code null} (a list or map: empty) when absent
     */
    public String b64Json() {
        return get("b64_json", Json::string);
    }

    /** @return the decoded {@code b64_json}, or {@code null} when absent */
    public byte[] b64JsonBytes() {
        return Json.base64(b64Json());
    }

    /**
     * Unix timestamp (seconds) when the image was generated
     *
     * @return JSON field {@code created}, {@code null} (a list or map: empty) when absent
     */
    public Long created() {
        return get("created", Json::integer);
    }

    /**
     * Media type (MIME type) of the image, e.g. `image/png`, `image/jpeg`, `image/webp`, `image/svg+xml`. May be omitted if the format could not be determined.
     *
     * @return JSON field {@code media_type}, {@code null} (a list or map: empty) when absent
     */
    public String mediaType() {
        return get("media_type", Json::string);
    }

    /**
     * The event type
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code usage}, {@code null} (a list or map: empty) when absent
     */
    public ImageGenerationUsage usage() {
        return get("usage", ImageGenerationUsage::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "image_generation.completed");
        }

        /** Sets {@code b64_json}. Base64-encoded final image data */
        public Builder b64Json(String value) {
            Json.put(json, "b64_json", value);
            return this;
        }

        /** Sets {@code created}. Unix timestamp (seconds) when the image was generated */
        public Builder created(Long value) {
            Json.put(json, "created", value);
            return this;
        }

        /** Sets {@code created}. Unix timestamp (seconds) when the image was generated */
        public Builder created(long value) {
            Json.put(json, "created", value);
            return this;
        }

        /** Sets {@code media_type}. Media type (MIME type) of the image, e.g. `image/png`, `image/jpeg`, `image/webp`, `image/svg+xml`. May be omitted if the format could not be determined. */
        public Builder mediaType(String value) {
            Json.put(json, "media_type", value);
            return this;
        }

        /** Sets {@code type}. The event type */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets {@code usage}.  */
        public Builder usage(ImageGenerationUsage value) {
            Json.put(json, "usage", value);
            return this;
        }

        /** Sets {@code usage}.  */
        public Builder usage(UnaryOperator<ImageGenerationUsage.Builder> spec) {
            Json.put(json, "usage", spec.apply(ImageGenerationUsage.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ImageGenCompletedEvent build() {

            Json.require(json, "b64_json");

            Json.require(json, "created");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

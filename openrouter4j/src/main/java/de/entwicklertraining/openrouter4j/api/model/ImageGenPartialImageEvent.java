package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Emitted when a partial image becomes available during streaming generation
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ImageGenPartialImageEvent extends JsonValue {

    private ImageGenPartialImageEvent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ImageGenPartialImageEvent of(Object raw) {
        return raw == null ? null : new ImageGenPartialImageEvent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "image_generation.partial_image") && raw != null;
    }

    /**
     * Base64-encoded partial image data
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
     * 0-based index indicating which partial image this is in the sequence
     *
     * @return JSON field {@code partial_image_index}, {@code null} (a list or map: empty) when absent
     */
    public Long partialImageIndex() {
        return get("partial_image_index", Json::integer);
    }

    /**
     * The event type
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "image_generation.partial_image");
        }

        /** Sets {@code b64_json}. Base64-encoded partial image data */
        public Builder b64Json(String value) {
            Json.put(json, "b64_json", value);
            return this;
        }

        /** Sets {@code partial_image_index}. 0-based index indicating which partial image this is in the sequence */
        public Builder partialImageIndex(Long value) {
            Json.put(json, "partial_image_index", value);
            return this;
        }

        /** Sets {@code partial_image_index}. 0-based index indicating which partial image this is in the sequence */
        public Builder partialImageIndex(long value) {
            Json.put(json, "partial_image_index", value);
            return this;
        }

        /** Sets {@code type}. The event type */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ImageGenPartialImageEvent build() {

            Json.require(json, "b64_json");

            Json.require(json, "partial_image_index");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

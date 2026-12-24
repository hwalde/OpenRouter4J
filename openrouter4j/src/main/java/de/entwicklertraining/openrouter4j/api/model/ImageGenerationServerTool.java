package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Image generation tool configuration
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ImageGenerationServerTool extends JsonValue {

    private ImageGenerationServerTool(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ImageGenerationServerTool of(Object raw) {
        return raw == null ? null : new ImageGenerationServerTool(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "image_generation") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code background}, {@code null} (a list or map: empty) when absent
     */
    public String background() {
        return get("background", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code input_fidelity}, {@code null} (a list or map: empty) when absent
     */
    public String inputFidelity() {
        return get("input_fidelity", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code input_image_mask}, {@code null} (a list or map: empty) when absent
     */
    public ImageGenerationServerToolInputImageMask inputImageMask() {
        return get("input_image_mask", ImageGenerationServerToolInputImageMask::of);
    }

    /**
     *
     *
     * @return JSON field {@code model}, {@code null} (a list or map: empty) when absent
     */
    public String model() {
        return get("model", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code moderation}, {@code null} (a list or map: empty) when absent
     */
    public String moderation() {
        return get("moderation", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code output_compression}, {@code null} (a list or map: empty) when absent
     */
    public Long outputCompression() {
        return get("output_compression", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code output_format}, {@code null} (a list or map: empty) when absent
     */
    public String outputFormat() {
        return get("output_format", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code partial_images}, {@code null} (a list or map: empty) when absent
     */
    public Long partialImages() {
        return get("partial_images", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code quality}, {@code null} (a list or map: empty) when absent
     */
    public String quality() {
        return get("quality", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code size}, {@code null} (a list or map: empty) when absent
     */
    public String size() {
        return get("size", Json::string);
    }

    /**
     *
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
            json.put("type", "image_generation");
        }

        /** Sets {@code background}.  */
        public Builder background(String value) {
            Json.put(json, "background", value);
            return this;
        }

        /** Sets {@code input_fidelity}.  */
        public Builder inputFidelity(String value) {
            Json.put(json, "input_fidelity", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code input_fidelity}. */
        public Builder inputFidelityNull() {
            json.put("input_fidelity", JSONObject.NULL);
            return this;
        }

        /** Sets {@code input_image_mask}.  */
        public Builder inputImageMask(ImageGenerationServerToolInputImageMask value) {
            Json.put(json, "input_image_mask", value);
            return this;
        }

        /** Sets {@code input_image_mask}.  */
        public Builder inputImageMask(UnaryOperator<ImageGenerationServerToolInputImageMask.Builder> spec) {
            Json.put(json, "input_image_mask", spec.apply(ImageGenerationServerToolInputImageMask.builder()).build());
            return this;
        }

        /** Sets {@code model}.  */
        public Builder model(String value) {
            Json.put(json, "model", value);
            return this;
        }

        /** Sets {@code moderation}.  */
        public Builder moderation(String value) {
            Json.put(json, "moderation", value);
            return this;
        }

        /** Sets {@code output_compression}.  */
        public Builder outputCompression(Long value) {
            Json.put(json, "output_compression", value);
            return this;
        }

        /** Sets {@code output_compression}.  */
        public Builder outputCompression(long value) {
            Json.put(json, "output_compression", value);
            return this;
        }

        /** Sets {@code output_format}.  */
        public Builder outputFormat(String value) {
            Json.put(json, "output_format", value);
            return this;
        }

        /** Sets {@code partial_images}.  */
        public Builder partialImages(Long value) {
            Json.put(json, "partial_images", value);
            return this;
        }

        /** Sets {@code partial_images}.  */
        public Builder partialImages(long value) {
            Json.put(json, "partial_images", value);
            return this;
        }

        /** Sets {@code quality}.  */
        public Builder quality(String value) {
            Json.put(json, "quality", value);
            return this;
        }

        /** Sets {@code size}.  */
        public Builder size(String value) {
            Json.put(json, "size", value);
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ImageGenerationServerTool build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

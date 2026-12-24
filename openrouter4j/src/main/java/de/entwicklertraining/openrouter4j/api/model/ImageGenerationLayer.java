package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Layer metadata, present when the request asked the provider to split the image into layers (Seedream: `provider.options.seed.layer_decomposition: true` with the required `layer_decomposition_options.max_images`, 2 to 16). Decomposition requires `n` to be 1 or omitted; the response returns up to `max_images` images (the base image plus its layers).
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ImageGenerationLayer extends JsonValue {

    private ImageGenerationLayer(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ImageGenerationLayer of(Object raw) {
        return raw == null ? null : new ImageGenerationLayer(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "z_index") && raw != null;
    }

    /**
     * Whether the layer image has a transparent background
     *
     * @return JSON field {@code background}, {@code null} (a list or map: empty) when absent
     */
    public String background() {
        return get("background", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code bounding_box}, {@code null} (a list or map: empty) when absent
     */
    public ImageGenerationLayerBoundingBox boundingBox() {
        return get("bounding_box", ImageGenerationLayerBoundingBox::of);
    }

    /**
     * Provider description of the layer
     *
     * @return JSON field {@code description}, {@code null} (a list or map: empty) when absent
     */
    public String description() {
        return get("description", Json::string);
    }

    /**
     * Short provider-assigned layer name
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code text_recognition}, {@code null} (a list or map: empty) when absent
     */
    public ImageGenerationLayerTextRecognition textRecognition() {
        return get("text_recognition", ImageGenerationLayerTextRecognition::of);
    }

    /**
     * Stacking order; 0 is the opaque base image and higher values sit on top
     *
     * @return JSON field {@code z_index}, {@code null} (a list or map: empty) when absent
     */
    public Long zIndex() {
        return get("z_index", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code background}. Whether the layer image has a transparent background */
        public Builder background(String value) {
            Json.put(json, "background", value);
            return this;
        }

        /** Sets {@code bounding_box}.  */
        public Builder boundingBox(ImageGenerationLayerBoundingBox value) {
            Json.put(json, "bounding_box", value);
            return this;
        }

        /** Sets {@code bounding_box}.  */
        public Builder boundingBox(UnaryOperator<ImageGenerationLayerBoundingBox.Builder> spec) {
            Json.put(json, "bounding_box", spec.apply(ImageGenerationLayerBoundingBox.builder()).build());
            return this;
        }

        /** Sets {@code description}. Provider description of the layer */
        public Builder description(String value) {
            Json.put(json, "description", value);
            return this;
        }

        /** Sets {@code name}. Short provider-assigned layer name */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code text_recognition}.  */
        public Builder textRecognition(ImageGenerationLayerTextRecognition value) {
            Json.put(json, "text_recognition", value);
            return this;
        }

        /** Sets {@code text_recognition}.  */
        public Builder textRecognition(UnaryOperator<ImageGenerationLayerTextRecognition.Builder> spec) {
            Json.put(json, "text_recognition", spec.apply(ImageGenerationLayerTextRecognition.builder()).build());
            return this;
        }

        /** Sets {@code z_index}. Stacking order; 0 is the opaque base image and higher values sit on top */
        public Builder zIndex(Long value) {
            Json.put(json, "z_index", value);
            return this;
        }

        /** Sets {@code z_index}. Stacking order; 0 is the opaque base image and higher values sit on top */
        public Builder zIndex(long value) {
            Json.put(json, "z_index", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ImageGenerationLayer build() {

            Json.require(json, "z_index");

            return of(Json.copy(json));
        }
    }
}

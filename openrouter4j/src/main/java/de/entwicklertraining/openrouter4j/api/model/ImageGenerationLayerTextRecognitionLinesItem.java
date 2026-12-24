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
public final class ImageGenerationLayerTextRecognitionLinesItem extends JsonValue {

    private ImageGenerationLayerTextRecognitionLinesItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ImageGenerationLayerTextRecognitionLinesItem of(Object raw) {
        return raw == null ? null : new ImageGenerationLayerTextRecognitionLinesItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code bounding_box}, or {@code null} when absent
     */
    public ImageGenerationLayerBoundingBox boundingBox() {
        return get("bounding_box", ImageGenerationLayerBoundingBox::of);
    }

    /**
     *
     *
     * @return JSON field {@code runs}, or {@code null} when absent
     */
    public List<ImageGenerationLayerTextRun> runs() {
        return get("runs", Json.list(ImageGenerationLayerTextRun::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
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

        /** Sets {@code runs}.  */
        public Builder runs(List<ImageGenerationLayerTextRun> value) {
            Json.put(json, "runs", value);
            return this;
        }

        /** Sets {@code runs}.  */
        public Builder runs(ImageGenerationLayerTextRun... values) {
            Json.put(json, "runs", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ImageGenerationLayerTextRecognitionLinesItem build() {

            Json.require(json, "runs");

            return of(json);
        }
    }
}

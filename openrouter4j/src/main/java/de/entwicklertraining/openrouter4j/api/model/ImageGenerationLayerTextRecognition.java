package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Text found in the layer, present when the provider ran text recognition
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ImageGenerationLayerTextRecognition extends JsonValue {

    private ImageGenerationLayerTextRecognition(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ImageGenerationLayerTextRecognition of(Object raw) {
        return raw == null ? null : new ImageGenerationLayerTextRecognition(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "text") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code lines}, {@code null} (a list or map: empty) when absent
     */
    public List<ImageGenerationLayerTextRecognitionLinesItem> lines() {
        return getList("lines", Json.list(ImageGenerationLayerTextRecognitionLinesItem::of));
    }

    /**
     * Full text recognized in the layer
     *
     * @return JSON field {@code text}, {@code null} (a list or map: empty) when absent
     */
    public String text() {
        return get("text", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code lines}.  */
        public Builder lines(List<ImageGenerationLayerTextRecognitionLinesItem> value) {
            Json.put(json, "lines", value);
            return this;
        }

        /** Sets {@code lines}.  */
        public Builder lines(ImageGenerationLayerTextRecognitionLinesItem... values) {
            Json.put(json, "lines", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code lines}.  */
        public Builder addLine(ImageGenerationLayerTextRecognitionLinesItem value) {
            Json.add(json, "lines", value);
            return this;
        }

        /** Adds one entry to {@code lines}.  */
        public Builder addLine(UnaryOperator<ImageGenerationLayerTextRecognitionLinesItem.Builder> spec) {
            Json.add(json, "lines", spec.apply(ImageGenerationLayerTextRecognitionLinesItem.builder()).build());
            return this;
        }

        /** Sets {@code text}. Full text recognized in the layer */
        public Builder text(String value) {
            Json.put(json, "text", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ImageGenerationLayerTextRecognition build() {

            Json.require(json, "text");

            return of(Json.copy(json));
        }
    }
}

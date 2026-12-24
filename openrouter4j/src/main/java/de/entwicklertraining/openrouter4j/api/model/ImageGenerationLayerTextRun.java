package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A run of text that shares one style
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ImageGenerationLayerTextRun extends JsonValue {

    private ImageGenerationLayerTextRun(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ImageGenerationLayerTextRun of(Object raw) {
        return raw == null ? null : new ImageGenerationLayerTextRun(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "text") && raw != null;
    }

    /**
     * Font and style the provider recognized for this run, e.g. `similar_font_family`, `foreground_color`, `bold`
     *
     * @return JSON field {@code style}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, ImageGenerationLayerTextRunStyleValue> style() {
        return getMap("style", Json.map(ImageGenerationLayerTextRunStyleValue::of));
    }

    /**
     *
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

        /** Sets {@code style}. Font and style the provider recognized for this run, e.g. `similar_font_family`, `foreground_color`, `bold` */
        public Builder style(Map<String, ImageGenerationLayerTextRunStyleValue> value) {
            Json.put(json, "style", value);
            return this;
        }

        /** Adds one entry to {@code style}. Font and style the provider recognized for this run, e.g. `similar_font_family`, `foreground_color`, `bold` */
        public Builder addStyle(String key, ImageGenerationLayerTextRunStyleValue value) {
            Json.entry(json, "style", key, value);
            return this;
        }

        /** Adds one entry to {@code style}. Font and style the provider recognized for this run, e.g. `similar_font_family`, `foreground_color`, `bold` */
        public Builder addStyle(String key, String value) {
            Json.entry(json, "style", key, ImageGenerationLayerTextRunStyleValue.of(value));
            return this;
        }

        /** Adds one entry to {@code style}. Font and style the provider recognized for this run, e.g. `similar_font_family`, `foreground_color`, `bold` */
        public Builder addStyle(String key, Boolean value) {
            Json.entry(json, "style", key, ImageGenerationLayerTextRunStyleValue.of(value));
            return this;
        }

        /** Adds one entry to {@code style}. Font and style the provider recognized for this run, e.g. `similar_font_family`, `foreground_color`, `bold` */
        public Builder addStyle(String key, Double value) {
            Json.entry(json, "style", key, ImageGenerationLayerTextRunStyleValue.of(value));
            return this;
        }

        /** Sets {@code text}.  */
        public Builder text(String value) {
            Json.put(json, "text", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ImageGenerationLayerTextRun build() {

            Json.require(json, "text");

            return of(Json.copy(json));
        }
    }
}

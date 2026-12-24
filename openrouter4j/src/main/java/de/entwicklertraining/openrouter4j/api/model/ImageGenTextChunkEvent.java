package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Emitted when a text chunk becomes available during streaming generation of text-based formats (e.g. SVG)
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ImageGenTextChunkEvent extends JsonValue {

    private ImageGenTextChunkEvent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ImageGenTextChunkEvent of(Object raw) {
        return raw == null ? null : new ImageGenTextChunkEvent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "image_generation.text_chunk") && raw != null;
    }

    /**
     * The generation phase this chunk belongs to. `content` is the renderable output; `reasoning` and `draft` are intermediate provider phases.
     *
     * @return JSON field {@code phase}, {@code null} (a list or map: empty) when absent
     */
    public String phase() {
        return get("phase", Json::string);
    }

    /**
     * A text fragment of the image being generated (e.g. partial SVG markup)
     *
     * @return JSON field {@code text}, {@code null} (a list or map: empty) when absent
     */
    public String text() {
        return get("text", Json::string);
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
            json.put("type", "image_generation.text_chunk");
        }

        /** Sets {@code phase}. The generation phase this chunk belongs to. `content` is the renderable output; `reasoning` and `draft` are intermediate provider phases. */
        public Builder phase(String value) {
            Json.put(json, "phase", value);
            return this;
        }

        /** Sets {@code text}. A text fragment of the image being generated (e.g. partial SVG markup) */
        public Builder text(String value) {
            Json.put(json, "text", value);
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

        public ImageGenTextChunkEvent build() {

            Json.require(json, "phase");

            Json.require(json, "text");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

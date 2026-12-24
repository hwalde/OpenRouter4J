package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Emitted when streaming generation fails after the SSE response starts
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ImageGenStreamErrorEvent extends JsonValue {

    private ImageGenStreamErrorEvent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ImageGenStreamErrorEvent of(Object raw) {
        return raw == null ? null : new ImageGenStreamErrorEvent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "error") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code error}, {@code null} (a list or map: empty) when absent
     */
    public ImageGenStreamErrorEventError error() {
        return get("error", ImageGenStreamErrorEventError::of);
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
            json.put("type", "error");
        }

        /** Sets {@code error}.  */
        public Builder error(ImageGenStreamErrorEventError value) {
            Json.put(json, "error", value);
            return this;
        }

        /** Sets {@code error}.  */
        public Builder error(UnaryOperator<ImageGenStreamErrorEventError.Builder> spec) {
            Json.put(json, "error", spec.apply(ImageGenStreamErrorEventError.builder()).build());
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

        public ImageGenStreamErrorEvent build() {

            Json.require(json, "error");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

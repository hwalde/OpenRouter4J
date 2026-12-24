package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Encrypted provider state for continuing an edit of a generated image, such as OpenAI gpt-image `encrypted_edit_state` or the Gemini image `thoughtSignature`.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ImageEditDetail extends JsonValue {

    private ImageEditDetail(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ImageEditDetail of(Object raw) {
        return raw == null ? null : new ImageEditDetail(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "image_edit.encrypted") && raw != null;
    }

    /**
     * Opaque provider state. Pass it back unchanged.
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public String data() {
        return get("data", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code format}, {@code null} (a list or map: empty) when absent
     */
    public String format() {
        return get("format", Json::string);
    }

    /**
     * Provider identifier of the generation the state belongs to, when it returns one.
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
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
            json.put("type", "image_edit.encrypted");
        }

        /** Sets {@code data}. Opaque provider state. Pass it back unchanged. */
        public Builder data(String value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code format}.  */
        public Builder format(String value) {
            Json.put(json, "format", value);
            return this;
        }

        /** Sets {@code id}. Provider identifier of the generation the state belongs to, when it returns one. */
        public Builder id(String value) {
            Json.put(json, "id", value);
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

        public ImageEditDetail build() {

            Json.require(json, "data");

            Json.require(json, "format");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

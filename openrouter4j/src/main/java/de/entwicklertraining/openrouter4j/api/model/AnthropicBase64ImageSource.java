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
public final class AnthropicBase64ImageSource extends JsonValue {

    private AnthropicBase64ImageSource(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicBase64ImageSource of(Object raw) {
        return raw == null ? null : new AnthropicBase64ImageSource(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "base64") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public String data() {
        return get("data", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code media_type}, {@code null} (a list or map: empty) when absent
     */
    public AnthropicImageMimeType mediaType() {
        return get("media_type", AnthropicImageMimeType::of);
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
            json.put("type", "base64");
        }

        /** Sets {@code data}.  */
        public Builder data(String value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code media_type}.  */
        public Builder mediaType(AnthropicImageMimeType value) {
            Json.put(json, "media_type", value);
            return this;
        }

        /** Sets {@code media_type}.  */
        public Builder mediaType(String value) {
            Json.put(json, "media_type", AnthropicImageMimeType.of(value));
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

        public AnthropicBase64ImageSource build() {

            Json.require(json, "data");

            Json.require(json, "media_type");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Provider error details
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ImageGenStreamErrorEventError extends JsonValue {

    private ImageGenStreamErrorEventError(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ImageGenStreamErrorEventError of(Object raw) {
        return raw == null ? null : new ImageGenStreamErrorEventError(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "message") && raw != null;
    }

    /**
     * Provider error code, when supplied
     *
     * @return JSON field {@code code}, {@code null} (a list or map: empty) when absent
     */
    public String code() {
        return get("code", Json::string);
    }

    /**
     * Provider error message
     *
     * @return JSON field {@code message}, {@code null} (a list or map: empty) when absent
     */
    public String message() {
        return get("message", Json::string);
    }

    /**
     * Request parameter associated with the error, when supplied
     *
     * @return JSON field {@code param}, {@code null} (a list or map: empty) when absent
     */
    public String param() {
        return get("param", Json::string);
    }

    /**
     * Provider error type, when supplied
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
        }

        /** Sets {@code code}. Provider error code, when supplied */
        public Builder code(String value) {
            Json.put(json, "code", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code code}. */
        public Builder codeNull() {
            json.put("code", JSONObject.NULL);
            return this;
        }

        /** Sets {@code message}. Provider error message */
        public Builder message(String value) {
            Json.put(json, "message", value);
            return this;
        }

        /** Sets {@code param}. Request parameter associated with the error, when supplied */
        public Builder param(String value) {
            Json.put(json, "param", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code param}. */
        public Builder paramNull() {
            json.put("param", JSONObject.NULL);
            return this;
        }

        /** Sets {@code type}. Provider error type, when supplied */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code type}. */
        public Builder typeNull() {
            json.put("type", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ImageGenStreamErrorEventError build() {

            Json.require(json, "message");

            return of(Json.copy(json));
        }
    }
}

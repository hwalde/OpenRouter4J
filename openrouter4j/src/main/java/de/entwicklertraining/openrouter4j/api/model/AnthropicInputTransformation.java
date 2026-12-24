package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A server-side transformation Anthropic applied to the request input
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class AnthropicInputTransformation extends JsonValue {

    private AnthropicInputTransformation(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicInputTransformation of(Object raw) {
        return raw == null ? null : new AnthropicInputTransformation(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "type") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code path}, {@code null} (a list or map: empty) when absent
     */
    public String path() {
        return get("path", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code reason}, {@code null} (a list or map: empty) when absent
     */
    public String reason() {
        return get("reason", Json::string);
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
        }

        /** Sets {@code path}.  */
        public Builder path(String value) {
            Json.put(json, "path", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code path}. */
        public Builder pathNull() {
            json.put("path", JSONObject.NULL);
            return this;
        }

        /** Sets {@code reason}.  */
        public Builder reason(String value) {
            Json.put(json, "reason", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code reason}. */
        public Builder reasonNull() {
            json.put("reason", JSONObject.NULL);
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

        public AnthropicInputTransformation build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

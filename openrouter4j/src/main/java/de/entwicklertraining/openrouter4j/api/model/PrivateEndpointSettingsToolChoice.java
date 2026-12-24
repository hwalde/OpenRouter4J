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
public final class PrivateEndpointSettingsToolChoice extends JsonValue {

    private PrivateEndpointSettingsToolChoice(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PrivateEndpointSettingsToolChoice of(Object raw) {
        return raw == null ? null : new PrivateEndpointSettingsToolChoice(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "auto") && Json.has(raw, "function") && Json.has(raw, "none") && Json.has(raw, "required") && raw != null;
    }

    /**
     * Accepts `tool_choice: "auto"`.
     *
     * @return JSON field {@code auto}, {@code null} (a list or map: empty) when absent
     */
    public Boolean auto() {
        return get("auto", Json::bool);
    }

    /**
     * Accepts a named function in `tool_choice`.
     *
     * @return JSON field {@code function}, {@code null} (a list or map: empty) when absent
     */
    public Boolean function() {
        return get("function", Json::bool);
    }

    /**
     * Accepts `tool_choice: "none"`.
     *
     * @return JSON field {@code none}, {@code null} (a list or map: empty) when absent
     */
    public Boolean none() {
        return get("none", Json::bool);
    }

    /**
     * Accepts `tool_choice: "required"`.
     *
     * @return JSON field {@code required}, {@code null} (a list or map: empty) when absent
     */
    public Boolean required() {
        return get("required", Json::bool);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code auto}. Accepts `tool_choice: "auto"`. */
        public Builder auto(Boolean value) {
            Json.put(json, "auto", value);
            return this;
        }

        /** Sets {@code auto}. Accepts `tool_choice: "auto"`. */
        public Builder auto(boolean value) {
            Json.put(json, "auto", value);
            return this;
        }

        /** Sets {@code function}. Accepts a named function in `tool_choice`. */
        public Builder function(Boolean value) {
            Json.put(json, "function", value);
            return this;
        }

        /** Sets {@code function}. Accepts a named function in `tool_choice`. */
        public Builder function(boolean value) {
            Json.put(json, "function", value);
            return this;
        }

        /** Sets {@code none}. Accepts `tool_choice: "none"`. */
        public Builder none(Boolean value) {
            Json.put(json, "none", value);
            return this;
        }

        /** Sets {@code none}. Accepts `tool_choice: "none"`. */
        public Builder none(boolean value) {
            Json.put(json, "none", value);
            return this;
        }

        /** Sets {@code required}. Accepts `tool_choice: "required"`. */
        public Builder required(Boolean value) {
            Json.put(json, "required", value);
            return this;
        }

        /** Sets {@code required}. Accepts `tool_choice: "required"`. */
        public Builder required(boolean value) {
            Json.put(json, "required", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public PrivateEndpointSettingsToolChoice build() {

            Json.require(json, "auto");

            Json.require(json, "function");

            Json.require(json, "none");

            Json.require(json, "required");

            return of(Json.copy(json));
        }
    }
}

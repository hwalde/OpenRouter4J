package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Structured information about a refusal
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class AnthropicRefusalStopDetails extends JsonValue {

    private AnthropicRefusalStopDetails(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicRefusalStopDetails of(Object raw) {
        return raw == null ? null : new AnthropicRefusalStopDetails(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "refusal") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code category}, {@code null} (a list or map: empty) when absent
     */
    public String category() {
        return get("category", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code explanation}, {@code null} (a list or map: empty) when absent
     */
    public String explanation() {
        return get("explanation", Json::string);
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
            json.put("type", "refusal");
        }

        /** Sets {@code category}.  */
        public Builder category(String value) {
            Json.put(json, "category", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code category}. */
        public Builder categoryNull() {
            json.put("category", JSONObject.NULL);
            return this;
        }

        /** Sets {@code explanation}.  */
        public Builder explanation(String value) {
            Json.put(json, "explanation", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code explanation}. */
        public Builder explanationNull() {
            json.put("explanation", JSONObject.NULL);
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

        public AnthropicRefusalStopDetails build() {

            Json.require(json, "category");

            Json.require(json, "explanation");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

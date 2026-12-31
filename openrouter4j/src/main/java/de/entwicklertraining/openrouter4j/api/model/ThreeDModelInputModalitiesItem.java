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
public final class ThreeDModelInputModalitiesItem extends JsonValue {

    private ThreeDModelInputModalitiesItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ThreeDModelInputModalitiesItem of(Object raw) {
        return raw == null ? null : new ThreeDModelInputModalitiesItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "type") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code supported_inputs}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> supportedInputs() {
        return getMap("supported_inputs", Json.map(Json::any));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets {@code supported_inputs}.  */
        public Builder supportedInputs(Map<String, Object> value) {
            Json.put(json, "supported_inputs", value);
            return this;
        }

        /** Sets {@code supported_inputs}.  */
        public Builder supportedInputs(org.json.JSONObject value) {
            Json.put(json, "supported_inputs", value);
            return this;
        }

        /** Adds one entry to {@code supported_inputs}.  */
        public Builder addSupportedInput(String key, Object value) {
            Json.entry(json, "supported_inputs", key, value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ThreeDModelInputModalitiesItem build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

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
public final class PrivateEndpointParameterCheck extends JsonValue {

    private PrivateEndpointParameterCheck(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PrivateEndpointParameterCheck of(Object raw) {
        return raw == null ? null : new PrivateEndpointParameterCheck(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "parameter") && Json.has(raw, "supported") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code parameter}, {@code null} (a list or map: empty) when absent
     */
    public String parameter() {
        return get("parameter", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code supported}, {@code null} (a list or map: empty) when absent
     */
    public Boolean supported() {
        return get("supported", Json::bool);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code parameter}.  */
        public Builder parameter(String value) {
            Json.put(json, "parameter", value);
            return this;
        }

        /** Sets {@code supported}.  */
        public Builder supported(Boolean value) {
            Json.put(json, "supported", value);
            return this;
        }

        /** Sets {@code supported}.  */
        public Builder supported(boolean value) {
            Json.put(json, "supported", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public PrivateEndpointParameterCheck build() {

            Json.require(json, "parameter");

            Json.require(json, "supported");

            return of(Json.copy(json));
        }
    }
}

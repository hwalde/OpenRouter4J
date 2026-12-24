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
public final class PrivateEndpointSettingsReasoning extends JsonValue {

    private PrivateEndpointSettingsReasoning(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PrivateEndpointSettingsReasoning of(Object raw) {
        return raw == null ? null : new PrivateEndpointSettingsReasoning(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "return_mechanism") && Json.has(raw, "supported") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code return_mechanism}, {@code null} (a list or map: empty) when absent
     */
    public PrivateEndpointReasoningReturnMechanism returnMechanism() {
        return get("return_mechanism", PrivateEndpointReasoningReturnMechanism::of);
    }

    /**
     * Whether requests with `reasoning` route to this endpoint.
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

        /** Sets {@code return_mechanism}.  */
        public Builder returnMechanism(PrivateEndpointReasoningReturnMechanism value) {
            Json.put(json, "return_mechanism", value);
            return this;
        }

        /** Sets {@code return_mechanism}.  */
        public Builder returnMechanism(String value) {
            Json.put(json, "return_mechanism", PrivateEndpointReasoningReturnMechanism.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code return_mechanism}. */
        public Builder returnMechanismNull() {
            json.put("return_mechanism", JSONObject.NULL);
            return this;
        }

        /** Sets {@code supported}. Whether requests with `reasoning` route to this endpoint. */
        public Builder supported(Boolean value) {
            Json.put(json, "supported", value);
            return this;
        }

        /** Sets {@code supported}. Whether requests with `reasoning` route to this endpoint. */
        public Builder supported(boolean value) {
            Json.put(json, "supported", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public PrivateEndpointSettingsReasoning build() {

            Json.require(json, "return_mechanism");

            Json.require(json, "supported");

            return of(Json.copy(json));
        }
    }
}

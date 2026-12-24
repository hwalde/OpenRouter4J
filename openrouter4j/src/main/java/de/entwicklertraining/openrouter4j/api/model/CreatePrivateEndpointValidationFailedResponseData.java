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
public final class CreatePrivateEndpointValidationFailedResponseData extends JsonValue {

    private CreatePrivateEndpointValidationFailedResponseData(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CreatePrivateEndpointValidationFailedResponseData of(Object raw) {
        return raw == null ? null : new CreatePrivateEndpointValidationFailedResponseData(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "endpoint") && Json.has(raw, "validation") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code endpoint}, {@code null} (a list or map: empty) when absent
     */
    public ManagedPrivateEndpoint endpoint() {
        return get("endpoint", ManagedPrivateEndpoint::of);
    }

    /**
     *
     *
     * @return JSON field {@code validation}, {@code null} (a list or map: empty) when absent
     */
    public PrivateEndpointValidationNullable validation() {
        return get("validation", PrivateEndpointValidationNullable::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code endpoint}.  */
        public Builder endpoint(ManagedPrivateEndpoint value) {
            Json.put(json, "endpoint", value);
            return this;
        }

        /** Sets {@code endpoint}.  */
        public Builder endpoint(UnaryOperator<ManagedPrivateEndpoint.Builder> spec) {
            Json.put(json, "endpoint", spec.apply(ManagedPrivateEndpoint.builder()).build());
            return this;
        }

        /** Sets {@code validation}.  */
        public Builder validation(PrivateEndpointValidationNullable value) {
            Json.put(json, "validation", value);
            return this;
        }

        /** Sets {@code validation}.  */
        public Builder validation(UnaryOperator<PrivateEndpointValidationNullable.Builder> spec) {
            Json.put(json, "validation", spec.apply(PrivateEndpointValidationNullable.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code validation}. */
        public Builder validationNull() {
            json.put("validation", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public CreatePrivateEndpointValidationFailedResponseData build() {

            Json.require(json, "endpoint");

            Json.require(json, "validation");

            return of(Json.copy(json));
        }
    }
}

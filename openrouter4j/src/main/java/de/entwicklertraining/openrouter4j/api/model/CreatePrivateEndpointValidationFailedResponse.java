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
public final class CreatePrivateEndpointValidationFailedResponse extends JsonValue {

    private CreatePrivateEndpointValidationFailedResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CreatePrivateEndpointValidationFailedResponse of(Object raw) {
        return raw == null ? null : new CreatePrivateEndpointValidationFailedResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "data") && Json.has(raw, "error") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public CreatePrivateEndpointValidationFailedResponseData data() {
        return get("data", CreatePrivateEndpointValidationFailedResponseData::of);
    }

    /**
     *
     *
     * @return JSON field {@code error}, {@code null} (a list or map: empty) when absent
     */
    public CreatePrivateEndpointValidationFailedResponseError error() {
        return get("error", CreatePrivateEndpointValidationFailedResponseError::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code data}.  */
        public Builder data(CreatePrivateEndpointValidationFailedResponseData value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(UnaryOperator<CreatePrivateEndpointValidationFailedResponseData.Builder> spec) {
            Json.put(json, "data", spec.apply(CreatePrivateEndpointValidationFailedResponseData.builder()).build());
            return this;
        }

        /** Sets {@code error}.  */
        public Builder error(CreatePrivateEndpointValidationFailedResponseError value) {
            Json.put(json, "error", value);
            return this;
        }

        /** Sets {@code error}.  */
        public Builder error(UnaryOperator<CreatePrivateEndpointValidationFailedResponseError.Builder> spec) {
            Json.put(json, "error", spec.apply(CreatePrivateEndpointValidationFailedResponseError.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public CreatePrivateEndpointValidationFailedResponse build() {

            Json.require(json, "data");

            Json.require(json, "error");

            return of(Json.copy(json));
        }
    }
}

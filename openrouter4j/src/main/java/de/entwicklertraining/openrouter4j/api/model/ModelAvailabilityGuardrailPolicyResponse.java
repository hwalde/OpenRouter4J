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
public final class ModelAvailabilityGuardrailPolicyResponse extends JsonValue {

    private ModelAvailabilityGuardrailPolicyResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ModelAvailabilityGuardrailPolicyResponse of(Object raw) {
        return raw == null ? null : new ModelAvailabilityGuardrailPolicyResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "data") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public ModelAvailabilityGuardrailPolicy data() {
        return get("data", ModelAvailabilityGuardrailPolicy::of);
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
        public Builder data(ModelAvailabilityGuardrailPolicy value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(UnaryOperator<ModelAvailabilityGuardrailPolicy.Builder> spec) {
            Json.put(json, "data", spec.apply(ModelAvailabilityGuardrailPolicy.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ModelAvailabilityGuardrailPolicyResponse build() {

            Json.require(json, "data");

            return of(Json.copy(json));
        }
    }
}

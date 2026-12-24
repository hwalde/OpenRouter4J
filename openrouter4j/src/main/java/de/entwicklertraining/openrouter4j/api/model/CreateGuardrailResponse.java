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
public final class CreateGuardrailResponse extends JsonValue {

    private CreateGuardrailResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CreateGuardrailResponse of(Object raw) {
        return raw == null ? null : new CreateGuardrailResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "data") && raw != null;
    }

    /**
     * The created guardrail
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public Guardrail data() {
        return get("data", Guardrail::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code data}. The created guardrail */
        public Builder data(Guardrail value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}. The created guardrail */
        public Builder data(UnaryOperator<Guardrail.Builder> spec) {
            Json.put(json, "data", spec.apply(Guardrail.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public CreateGuardrailResponse build() {

            Json.require(json, "data");

            return of(Json.copy(json));
        }
    }
}

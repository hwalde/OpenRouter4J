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
public final class DeleteKeysResult extends JsonValue {

    private DeleteKeysResult(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DeleteKeysResult of(Object raw) {
        return raw == null ? null : new DeleteKeysResult(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "deleted") && Json.has(raw, "propagation_seconds") && raw != null;
    }

    /**
     * Confirmation that the API key was deleted
     *
     * @return JSON field {@code deleted}, {@code null} (a list or map: empty) when absent
     */
    public Boolean deleted() {
        return get("deleted", Json::bool);
    }

    /**
     * Requests using the deleted key may still succeed for up to this many seconds while the change propagates during normal operation.
     *
     * @return JSON field {@code propagation_seconds}, {@code null} (a list or map: empty) when absent
     */
    public Double propagationSeconds() {
        return get("propagation_seconds", Json::number);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code deleted}. Confirmation that the API key was deleted */
        public Builder deleted(Boolean value) {
            Json.put(json, "deleted", value);
            return this;
        }

        /** Sets {@code deleted}. Confirmation that the API key was deleted */
        public Builder deleted(boolean value) {
            Json.put(json, "deleted", value);
            return this;
        }

        /** Sets {@code propagation_seconds}. Requests using the deleted key may still succeed for up to this many seconds while the change propagates during normal operation. */
        public Builder propagationSeconds(Double value) {
            Json.put(json, "propagation_seconds", value);
            return this;
        }

        /** Sets {@code propagation_seconds}. Requests using the deleted key may still succeed for up to this many seconds while the change propagates during normal operation. */
        public Builder propagationSeconds(double value) {
            Json.put(json, "propagation_seconds", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public DeleteKeysResult build() {

            Json.require(json, "deleted");

            Json.require(json, "propagation_seconds");

            return of(Json.copy(json));
        }
    }
}

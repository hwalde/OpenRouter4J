package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Metadata for the stored secret.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class VaultSecretResponse extends JsonValue {

    private VaultSecretResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VaultSecretResponse of(Object raw) {
        return raw == null ? null : new VaultSecretResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "data") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public VaultSecret data() {
        return get("data", VaultSecret::of);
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
        public Builder data(VaultSecret value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(UnaryOperator<VaultSecret.Builder> spec) {
            Json.put(json, "data", spec.apply(VaultSecret.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public VaultSecretResponse build() {

            Json.require(json, "data");

            return of(Json.copy(json));
        }
    }
}

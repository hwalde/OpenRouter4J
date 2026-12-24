package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Workspace secrets to copy into the intern scope.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class VaultSecretCopyRequest extends JsonValue {

    private VaultSecretCopyRequest(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VaultSecretCopyRequest of(Object raw) {
        return raw == null ? null : new VaultSecretCopyRequest(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Names of workspace secrets to copy, 1 to 100 unique entries. Every name must exist in the workspace scope.
     *
     * @return JSON field {@code names}, or {@code null} when absent
     */
    public List<String> names() {
        return get("names", Json.list(Json::string));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code names}. Names of workspace secrets to copy, 1 to 100 unique entries. Every name must exist in the workspace scope. */
        public Builder names(List<String> value) {
            Json.put(json, "names", value);
            return this;
        }

        /** Sets {@code names}. Names of workspace secrets to copy, 1 to 100 unique entries. Every name must exist in the workspace scope. */
        public Builder names(String... values) {
            Json.put(json, "names", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public VaultSecretCopyRequest build() {

            Json.require(json, "names");

            return of(json);
        }
    }
}

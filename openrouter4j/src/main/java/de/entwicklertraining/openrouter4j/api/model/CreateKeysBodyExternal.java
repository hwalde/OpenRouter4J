package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Optional partner-defined identity associated with the created API key.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateKeysBodyExternal extends JsonValue {

    private CreateKeysBodyExternal(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CreateKeysBodyExternal of(Object raw) {
        return raw == null ? null : new CreateKeysBodyExternal(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "user") && raw != null;
    }

    /**
     * Partner's external user identifier for attribution: 1 to 512 characters after surrounding whitespace is trimmed, well-formed Unicode, no NUL. For organization keys outside HIPAA workspaces, the value is registered as an external user if it does not exist yet, and the key is linked to it.
     *
     * @return JSON field {@code user}, {@code null} (a list or map: empty) when absent
     */
    public String user() {
        return get("user", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code user}. Partner's external user identifier for attribution: 1 to 512 characters after surrounding whitespace is trimmed, well-formed Unicode, no NUL. For organization keys outside HIPAA workspaces, the value is registered as an external user if it does not exist yet, and the key is linked to it. */
        public Builder user(String value) {
            Json.put(json, "user", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public CreateKeysBodyExternal build() {

            Json.require(json, "user");

            return of(Json.copy(json));
        }
    }
}

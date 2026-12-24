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
public final class ExternalUser extends JsonValue {

    private ExternalUser(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ExternalUser of(Object raw) {
        return raw == null ? null : new ExternalUser(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "created_at") && Json.has(raw, "is_active") && Json.has(raw, "updated_at") && Json.has(raw, "user") && raw != null;
    }

    /**
     * Registration creation time.
     *
     * @return JSON field {@code created_at}, {@code null} (a list or map: empty) when absent
     */
    public String createdAt() {
        return get("created_at", Json::string);
    }

    /**
     * Whether this registration is active. Not an inference authorization decision.
     *
     * @return JSON field {@code is_active}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isActive() {
        return get("is_active", Json::bool);
    }

    /**
     * Last registration lifecycle update time.
     *
     * @return JSON field {@code updated_at}, {@code null} (a list or map: empty) when absent
     */
    public String updatedAt() {
        return get("updated_at", Json::string);
    }

    /**
     * Immutable case-sensitive tracking string supplied as user on inference requests or as external.user on API keys: 1 to 512 characters, well-formed Unicode, no NUL, no surrounding whitespace. URL-encode it in resource paths; an ID of `.` or `..` cannot be addressed by path, so look it up with the list filter.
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

        /** Sets {@code created_at}. Registration creation time. */
        public Builder createdAt(String value) {
            Json.put(json, "created_at", value);
            return this;
        }

        /** Sets {@code is_active}. Whether this registration is active. Not an inference authorization decision. */
        public Builder isActive(Boolean value) {
            Json.put(json, "is_active", value);
            return this;
        }

        /** Sets {@code is_active}. Whether this registration is active. Not an inference authorization decision. */
        public Builder isActive(boolean value) {
            Json.put(json, "is_active", value);
            return this;
        }

        /** Sets {@code updated_at}. Last registration lifecycle update time. */
        public Builder updatedAt(String value) {
            Json.put(json, "updated_at", value);
            return this;
        }

        /** Sets {@code user}. Immutable case-sensitive tracking string supplied as user on inference requests or as external.user on API keys: 1 to 512 characters, well-formed Unicode, no NUL, no surrounding whitespace. URL-encode it in resource paths; an ID of `.` or `..` cannot be addressed by path, so look it up with the list filter. */
        public Builder user(String value) {
            Json.put(json, "user", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ExternalUser build() {

            Json.require(json, "created_at");

            Json.require(json, "is_active");

            Json.require(json, "updated_at");

            Json.require(json, "user");

            return of(Json.copy(json));
        }
    }
}

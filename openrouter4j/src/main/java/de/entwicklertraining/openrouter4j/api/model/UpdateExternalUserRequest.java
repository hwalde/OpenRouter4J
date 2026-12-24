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
public final class UpdateExternalUserRequest extends JsonValue {

    private UpdateExternalUserRequest(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static UpdateExternalUserRequest of(Object raw) {
        return raw == null ? null : new UpdateExternalUserRequest(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "is_active") && raw != null;
    }

    /**
     * Registration state only; does not enforce inference access.
     *
     * @return JSON field {@code is_active}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isActive() {
        return get("is_active", Json::bool);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code is_active}. Registration state only; does not enforce inference access. */
        public Builder isActive(Boolean value) {
            Json.put(json, "is_active", value);
            return this;
        }

        /** Sets {@code is_active}. Registration state only; does not enforce inference access. */
        public Builder isActive(boolean value) {
            Json.put(json, "is_active", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public UpdateExternalUserRequest build() {

            Json.require(json, "is_active");

            return of(Json.copy(json));
        }
    }
}

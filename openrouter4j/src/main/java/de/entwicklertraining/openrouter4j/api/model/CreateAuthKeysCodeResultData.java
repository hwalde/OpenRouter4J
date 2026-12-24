package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Auth code data
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateAuthKeysCodeResultData extends JsonValue {

    private CreateAuthKeysCodeResultData(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CreateAuthKeysCodeResultData of(Object raw) {
        return raw == null ? null : new CreateAuthKeysCodeResultData(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "app_id") && Json.has(raw, "created_at") && Json.has(raw, "id") && raw != null;
    }

    /**
     * The application ID associated with this auth code
     *
     * @return JSON field {@code app_id}, {@code null} (a list or map: empty) when absent
     */
    public Long appId() {
        return get("app_id", Json::integer);
    }

    /**
     * ISO 8601 timestamp of when the auth code was created
     *
     * @return JSON field {@code created_at}, {@code null} (a list or map: empty) when absent
     */
    public String createdAt() {
        return get("created_at", Json::string);
    }

    /**
     * The authorization code ID to use in the exchange request
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code app_id}. The application ID associated with this auth code */
        public Builder appId(Long value) {
            Json.put(json, "app_id", value);
            return this;
        }

        /** Sets {@code app_id}. The application ID associated with this auth code */
        public Builder appId(long value) {
            Json.put(json, "app_id", value);
            return this;
        }

        /** Sets {@code created_at}. ISO 8601 timestamp of when the auth code was created */
        public Builder createdAt(String value) {
            Json.put(json, "created_at", value);
            return this;
        }

        /** Sets {@code id}. The authorization code ID to use in the exchange request */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public CreateAuthKeysCodeResultData build() {

            Json.require(json, "app_id");

            Json.require(json, "created_at");

            Json.require(json, "id");

            return of(Json.copy(json));
        }
    }
}

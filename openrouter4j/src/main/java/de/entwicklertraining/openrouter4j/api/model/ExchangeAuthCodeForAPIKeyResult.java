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
public final class ExchangeAuthCodeForAPIKeyResult extends JsonValue {

    private ExchangeAuthCodeForAPIKeyResult(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ExchangeAuthCodeForAPIKeyResult of(Object raw) {
        return raw == null ? null : new ExchangeAuthCodeForAPIKeyResult(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "key") && Json.has(raw, "user_id") && raw != null;
    }

    /**
     * The API key to use for OpenRouter requests
     *
     * @return JSON field {@code key}, {@code null} (a list or map: empty) when absent
     */
    public String key() {
        return get("key", Json::string);
    }

    /**
     * User ID associated with the API key
     *
     * @return JSON field {@code user_id}, {@code null} (a list or map: empty) when absent
     */
    public String userId() {
        return get("user_id", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code key}. The API key to use for OpenRouter requests */
        public Builder key(String value) {
            Json.put(json, "key", value);
            return this;
        }

        /** Sets {@code user_id}. User ID associated with the API key */
        public Builder userId(String value) {
            Json.put(json, "user_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code user_id}. */
        public Builder userIdNull() {
            json.put("user_id", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ExchangeAuthCodeForAPIKeyResult build() {

            Json.require(json, "key");

            Json.require(json, "user_id");

            return of(Json.copy(json));
        }
    }
}

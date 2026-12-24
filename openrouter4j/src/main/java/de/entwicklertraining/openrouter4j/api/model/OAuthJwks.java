package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * RFC 7517 JWK Set of the keys OpenRouter signs access tokens with.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class OAuthJwks extends JsonValue {

    private OAuthJwks(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OAuthJwks of(Object raw) {
        return raw == null ? null : new OAuthJwks(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code keys}, or {@code null} when absent
     */
    public List<OAuthJwksKeysItem> keys() {
        return get("keys", Json.list(OAuthJwksKeysItem::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code keys}.  */
        public Builder keys(List<OAuthJwksKeysItem> value) {
            Json.put(json, "keys", value);
            return this;
        }

        /** Sets {@code keys}.  */
        public Builder keys(OAuthJwksKeysItem... values) {
            Json.put(json, "keys", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public OAuthJwks build() {

            Json.require(json, "keys");

            return of(json);
        }
    }
}

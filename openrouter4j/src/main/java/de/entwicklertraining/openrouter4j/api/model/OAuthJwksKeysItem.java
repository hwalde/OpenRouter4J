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
public final class OAuthJwksKeysItem extends JsonValue {

    private OAuthJwksKeysItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OAuthJwksKeysItem of(Object raw) {
        return raw == null ? null : new OAuthJwksKeysItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "alg", "ES256") && Json.is(raw, "crv", "P-256") && Json.is(raw, "kty", "EC") && Json.is(raw, "use", "sig") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code alg}, {@code null} (a list or map: empty) when absent
     */
    public String alg() {
        return get("alg", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code crv}, {@code null} (a list or map: empty) when absent
     */
    public String crv() {
        return get("crv", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code kid}, {@code null} (a list or map: empty) when absent
     */
    public String kid() {
        return get("kid", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code kty}, {@code null} (a list or map: empty) when absent
     */
    public String kty() {
        return get("kty", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code use}, {@code null} (a list or map: empty) when absent
     */
    public String use() {
        return get("use", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code x}, {@code null} (a list or map: empty) when absent
     */
    public String x() {
        return get("x", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code y}, {@code null} (a list or map: empty) when absent
     */
    public String y() {
        return get("y", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("alg", "ES256");
            json.put("crv", "P-256");
            json.put("kty", "EC");
            json.put("use", "sig");
        }

        /** Sets {@code alg}.  */
        public Builder alg(String value) {
            Json.put(json, "alg", value);
            return this;
        }

        /** Sets {@code crv}.  */
        public Builder crv(String value) {
            Json.put(json, "crv", value);
            return this;
        }

        /** Sets {@code kid}.  */
        public Builder kid(String value) {
            Json.put(json, "kid", value);
            return this;
        }

        /** Sets {@code kty}.  */
        public Builder kty(String value) {
            Json.put(json, "kty", value);
            return this;
        }

        /** Sets {@code use}.  */
        public Builder use(String value) {
            Json.put(json, "use", value);
            return this;
        }

        /** Sets {@code x}.  */
        public Builder x(String value) {
            Json.put(json, "x", value);
            return this;
        }

        /** Sets {@code y}.  */
        public Builder y(String value) {
            Json.put(json, "y", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public OAuthJwksKeysItem build() {

            Json.require(json, "alg");

            Json.require(json, "crv");

            Json.require(json, "kid");

            Json.require(json, "kty");

            Json.require(json, "use");

            Json.require(json, "x");

            Json.require(json, "y");

            return of(Json.copy(json));
        }
    }
}

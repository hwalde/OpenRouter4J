package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * RFC 8693 token exchange response.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class TokenExchangeResponse extends JsonValue {

    private TokenExchangeResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static TokenExchangeResponse of(Object raw) {
        return raw == null ? null : new TokenExchangeResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "issued_token_type", "urn:ietf:params:oauth:token-type:access_token") && Json.is(raw, "token_type", "Bearer") && raw != null;
    }

    /**
     * A short-lived JWT to send as `Authorization: Bearer` to the inference API.
     *
     * @return JSON field {@code access_token}, {@code null} (a list or map: empty) when absent
     */
    public String accessToken() {
        return get("access_token", Json::string);
    }

    /**
     * Seconds until the access token expires: at most 15 minutes, and never later than the subject token expires.
     *
     * @return JSON field {@code expires_in}, {@code null} (a list or map: empty) when absent
     */
    public Long expiresIn() {
        return get("expires_in", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code issued_token_type}, {@code null} (a list or map: empty) when absent
     */
    public String issuedTokenType() {
        return get("issued_token_type", Json::string);
    }

    /**
     * The one capability the token grants, fixed by the kind of key the policy acts as: `inference` or `management`.
     *
     * @return JSON field {@code scope}, {@code null} (a list or map: empty) when absent
     */
    public String scope() {
        return get("scope", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code token_type}, {@code null} (a list or map: empty) when absent
     */
    public String tokenType() {
        return get("token_type", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("issued_token_type", "urn:ietf:params:oauth:token-type:access_token");
            json.put("token_type", "Bearer");
        }

        /** Sets {@code access_token}. A short-lived JWT to send as `Authorization: Bearer` to the inference API. */
        public Builder accessToken(String value) {
            Json.put(json, "access_token", value);
            return this;
        }

        /** Sets {@code expires_in}. Seconds until the access token expires: at most 15 minutes, and never later than the subject token expires. */
        public Builder expiresIn(Long value) {
            Json.put(json, "expires_in", value);
            return this;
        }

        /** Sets {@code expires_in}. Seconds until the access token expires: at most 15 minutes, and never later than the subject token expires. */
        public Builder expiresIn(long value) {
            Json.put(json, "expires_in", value);
            return this;
        }

        /** Sets {@code issued_token_type}.  */
        public Builder issuedTokenType(String value) {
            Json.put(json, "issued_token_type", value);
            return this;
        }

        /** Sets {@code scope}. The one capability the token grants, fixed by the kind of key the policy acts as: `inference` or `management`. */
        public Builder scope(String value) {
            Json.put(json, "scope", value);
            return this;
        }

        /** Sets {@code token_type}.  */
        public Builder tokenType(String value) {
            Json.put(json, "token_type", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public TokenExchangeResponse build() {

            Json.require(json, "access_token");

            Json.require(json, "expires_in");

            Json.require(json, "issued_token_type");

            Json.require(json, "scope");

            Json.require(json, "token_type");

            return of(Json.copy(json));
        }
    }
}

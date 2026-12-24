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
public final class ExchangeAuthCodeForAPIKeyBody extends JsonValue {

    private ExchangeAuthCodeForAPIKeyBody(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ExchangeAuthCodeForAPIKeyBody of(Object raw) {
        return raw == null ? null : new ExchangeAuthCodeForAPIKeyBody(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "code") && raw != null;
    }

    /**
     * The authorization code received from the OAuth redirect
     *
     * @return JSON field {@code code}, {@code null} (a list or map: empty) when absent
     */
    public String code() {
        return get("code", Json::string);
    }

    /**
     * The method used to generate the code challenge
     *
     * @return JSON field {@code code_challenge_method}, {@code null} (a list or map: empty) when absent
     */
    public String codeChallengeMethod() {
        return get("code_challenge_method", Json::string);
    }

    /**
     * The `code_verifier` whose SHA-256 hash was sent as `code_challenge` in the authorization request.
     *
     * @return JSON field {@code code_verifier}, {@code null} (a list or map: empty) when absent
     */
    public String codeVerifier() {
        return get("code_verifier", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code code}. The authorization code received from the OAuth redirect */
        public Builder code(String value) {
            Json.put(json, "code", value);
            return this;
        }

        /** Sets {@code code_challenge_method}. The method used to generate the code challenge */
        public Builder codeChallengeMethod(String value) {
            Json.put(json, "code_challenge_method", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code code_challenge_method}. */
        public Builder codeChallengeMethodNull() {
            json.put("code_challenge_method", JSONObject.NULL);
            return this;
        }

        /** Sets {@code code_verifier}. The `code_verifier` whose SHA-256 hash was sent as `code_challenge` in the authorization request. */
        public Builder codeVerifier(String value) {
            Json.put(json, "code_verifier", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ExchangeAuthCodeForAPIKeyBody build() {

            Json.require(json, "code");

            return of(Json.copy(json));
        }
    }
}

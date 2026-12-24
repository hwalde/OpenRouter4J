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
public final class CreateAuthKeysCodeBody extends JsonValue {

    private CreateAuthKeysCodeBody(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CreateAuthKeysCodeBody of(Object raw) {
        return raw == null ? null : new CreateAuthKeysCodeBody(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "callback_url") && raw != null;
    }

    /**
     * The callback URL to redirect to after authorization. Supports https URLs and localhost/127.0.0.1 URLs on any port for local CLI tools.
     *
     * @return JSON field {@code callback_url}, {@code null} (a list or map: empty) when absent
     */
    public String callbackUrl() {
        return get("callback_url", Json::string);
    }

    /**
     * PKCE code challenge: the base64url-encoded SHA-256 hash of your `code_verifier`. Send it with `code_challenge_method` set to `S256`.
     *
     * @return JSON field {@code code_challenge}, {@code null} (a list or map: empty) when absent
     */
    public String codeChallenge() {
        return get("code_challenge", Json::string);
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
     * Optional ISO 8601 UTC expiration timestamp. Must include seconds (YYYY-MM-DDTHH:MM:SSZ; fractional seconds allowed); minute-precision timestamps are rejected.
     *
     * @return JSON field {@code expires_at}, {@code null} (a list or map: empty) when absent
     */
    public String expiresAt() {
        return get("expires_at", Json::string);
    }

    /**
     * Optional custom label for the API key. Defaults to the app name if not provided.
     *
     * @return JSON field {@code key_label}, {@code null} (a list or map: empty) when absent
     */
    public String keyLabel() {
        return get("key_label", Json::string);
    }

    /**
     * Credit limit for the API key to be created
     *
     * @return JSON field {@code limit}, {@code null} (a list or map: empty) when absent
     */
    public Double limit() {
        return get("limit", Json::number);
    }

    /**
     * Optional credit limit reset interval. When set, the credit limit resets on this interval.
     *
     * @return JSON field {@code usage_limit_type}, {@code null} (a list or map: empty) when absent
     */
    public String usageLimitType() {
        return get("usage_limit_type", Json::string);
    }

    /**
     * Optional workspace ID to associate the API key with
     *
     * @return JSON field {@code workspace_id}, {@code null} (a list or map: empty) when absent
     */
    public String workspaceId() {
        return get("workspace_id", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code callback_url}. The callback URL to redirect to after authorization. Supports https URLs and localhost/127.0.0.1 URLs on any port for local CLI tools. */
        public Builder callbackUrl(String value) {
            Json.put(json, "callback_url", value);
            return this;
        }

        /** Sets {@code code_challenge}. PKCE code challenge: the base64url-encoded SHA-256 hash of your `code_verifier`. Send it with `code_challenge_method` set to `S256`. */
        public Builder codeChallenge(String value) {
            Json.put(json, "code_challenge", value);
            return this;
        }

        /** Sets {@code code_challenge_method}. The method used to generate the code challenge */
        public Builder codeChallengeMethod(String value) {
            Json.put(json, "code_challenge_method", value);
            return this;
        }

        /** Sets {@code expires_at}. Optional ISO 8601 UTC expiration timestamp. Must include seconds (YYYY-MM-DDTHH:MM:SSZ; fractional seconds allowed); minute-precision timestamps are rejected. */
        public Builder expiresAt(String value) {
            Json.put(json, "expires_at", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code expires_at}. */
        public Builder expiresAtNull() {
            json.put("expires_at", JSONObject.NULL);
            return this;
        }

        /** Sets {@code key_label}. Optional custom label for the API key. Defaults to the app name if not provided. */
        public Builder keyLabel(String value) {
            Json.put(json, "key_label", value);
            return this;
        }

        /** Sets {@code limit}. Credit limit for the API key to be created */
        public Builder limit(Double value) {
            Json.put(json, "limit", value);
            return this;
        }

        /** Sets {@code limit}. Credit limit for the API key to be created */
        public Builder limit(double value) {
            Json.put(json, "limit", value);
            return this;
        }

        /** Sets {@code usage_limit_type}. Optional credit limit reset interval. When set, the credit limit resets on this interval. */
        public Builder usageLimitType(String value) {
            Json.put(json, "usage_limit_type", value);
            return this;
        }

        /** Sets {@code workspace_id}. Optional workspace ID to associate the API key with */
        public Builder workspaceId(String value) {
            Json.put(json, "workspace_id", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public CreateAuthKeysCodeBody build() {

            Json.require(json, "callback_url");

            return of(Json.copy(json));
        }
    }
}

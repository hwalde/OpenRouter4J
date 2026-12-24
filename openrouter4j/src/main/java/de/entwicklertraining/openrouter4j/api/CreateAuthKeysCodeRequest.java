package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.api.base.ApiClient;
import de.entwicklertraining.api.base.ApiRequest;
import de.entwicklertraining.api.base.ApiRequestBuilderBase;
import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.OpenRouterRequest;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Create authorization code: {@code POST /auth/keys/code}
 *
 * <p>Create an authorization code for the PKCE flow to generate a user-controlled API key. Requires a Clerk session that completed reverification recently (Clerk `lax` level); otherwise the response is `403` with `error.metadata.reverification` set to `lax`, and the caller must reverify the session before retrying.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateAuthKeysCodeRequest extends OpenRouterRequest<CreateAuthKeysCodeResponse> {

    private final String url;
    private final String body;

    private CreateAuthKeysCodeRequest(Builder b) {
        super(b);
        this.url = "/auth/keys/code" + b.query;
        this.body = Json.text(b.whole != null ? b.whole : b.json);
        b.headers.forEach(this::setHeader);
        applyAppAttribution(b.client);
    }

    @Override
    public String getRelativeUrl() {
        return url;
    }

    @Override
    public String getHttpMethod() {
        return "POST";
    }

    @Override
    public String getBody() {
        return body;
    }

    @Override
    public CreateAuthKeysCodeResponse createResponse(String responseBody) {
        return new CreateAuthKeysCodeResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, CreateAuthKeysCodeRequest> {

        private final OpenRouterClient client;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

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

        /** Sets any request header; {@code null} removes it. */
        public Builder header(String name, String value) {
            if (value == null) {
                headers.remove(name);
            } else {
                headers.put(name, value);
            }
            return this;
        }

        /** Sets any query parameter, for options newer than this library. */
        public Builder queryParam(String name, Object value) {
            query.put(name, value);
            return this;
        }

        /** Sets any body field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        @Override
        public CreateAuthKeysCodeRequest build() {
            if (whole == null) {

                Json.require(json, "callback_url");

            }

            return new CreateAuthKeysCodeRequest(this);
        }

        @Override
        public CreateAuthKeysCodeResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public CreateAuthKeysCodeResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public CreateAuthKeysCodeResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}

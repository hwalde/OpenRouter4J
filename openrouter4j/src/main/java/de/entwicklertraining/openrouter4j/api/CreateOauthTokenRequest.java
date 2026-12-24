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
 * Exchange a workload identity token: {@code POST /oauth/token}
 *
 * <p>RFC 8693 token exchange. Presents a JWT from an issuer your organization trusts (Settings → Workload identity) and receives a short-lived OpenRouter access token that acts as the API key the matching federation policy targets.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateOauthTokenRequest extends OpenRouterRequest<CreateOauthTokenResponse> {

    private final String url;
    private final Json.Form form;

    private CreateOauthTokenRequest(Builder b) {
        super(b);
        this.url = "/oauth/token" + b.query;
        this.form = b.form;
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
        return form.text(false);
    }

    @Override
    public String getContentType() {
        return "application/x-www-form-urlencoded";
    }

    @Override
    public CreateOauthTokenResponse createResponse(String responseBody) {
        return new CreateOauthTokenResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, CreateOauthTokenRequest> {

        private final OpenRouterClient client;
        private final Json.Form form = new Json.Form();
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

            form.put("grant_type", "urn:ietf:params:oauth:grant-type:token-exchange");

            form.put("subject_token_type", "urn:ietf:params:oauth:token-type:jwt");

        }

        /** Form field {@code federation_policy_id}. The federation policy to evaluate, from Settings → Workload identity. Binds the exchange to one organization. Required unless `resource` is sent. */
        public Builder federationPolicyId(String value) {
            form.put("federation_policy_id", value);
            return this;
        }

        /** Form field {@code grant_type}. Must be `urn:ietf:params:oauth:grant-type:token-exchange`. */
        public Builder grantType(String value) {
            form.put("grant_type", value);
            return this;
        }

        /** Form field {@code requested_token_type}. Optional; when present must be `urn:ietf:params:oauth:token-type:access_token`. */
        public Builder requestedTokenType(String value) {
            form.put("requested_token_type", value);
            return this;
        }

        /** Form field {@code resource}. Optional RFC 8707 resource indicator: the workspace to issue for, as `https://openrouter.ai/workspaces/&lt;workspace id&gt;`. When sent without `federation_policy_id` it must be sent once and in exactly that form. Ignored when `federation_policy_id` names a policy that acts as an API key. */
        public Builder resource(String value) {
            form.put("resource", value);
            return this;
        }

        /** Form field {@code scope}. Optional; when present must match the policy's key: `management` for a management key, `inference` otherwise. */
        public Builder scope(String value) {
            form.put("scope", value);
            return this;
        }

        /** Form field {@code subject_token}. The JWT issued by your identity provider. */
        public Builder subjectToken(String value) {
            form.put("subject_token", value);
            return this;
        }

        /** Form field {@code subject_token_type}. Must be `urn:ietf:params:oauth:token-type:jwt`. */
        public Builder subjectTokenType(String value) {
            form.put("subject_token_type", value);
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

        @Override
        public CreateOauthTokenRequest build() {

            form.require("grant_type");

            form.require("subject_token");

            form.require("subject_token_type");

            return new CreateOauthTokenRequest(this);
        }

        @Override
        public CreateOauthTokenResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public CreateOauthTokenResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public CreateOauthTokenResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}

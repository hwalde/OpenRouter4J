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
 * Register an external user: {@code POST /external-users}
 *
 * <p>Register a caller-supplied tracking ID under the authenticated organization. No login account, policy, or credentials are created. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateExternalUserRequest extends OpenRouterRequest<CreateExternalUserResponse> {

    private final String url;
    private final String body;

    private CreateExternalUserRequest(Builder b) {
        super(b);
        this.url = "/external-users" + b.query;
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
    public CreateExternalUserResponse createResponse(String responseBody) {
        return new CreateExternalUserResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, CreateExternalUserRequest> {

        private final OpenRouterClient client;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

        }

        /** Sets {@code user}. Immutable case-sensitive tracking string supplied as user on inference requests or as external.user on API keys: 1 to 512 characters, well-formed Unicode, no NUL, no surrounding whitespace. URL-encode it in resource paths; an ID of `.` or `..` cannot be addressed by path, so look it up with the list filter. */
        public Builder user(String value) {
            Json.put(json, "user", value);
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
        public CreateExternalUserRequest build() {
            if (whole == null) {

                Json.require(json, "user");

            }

            return new CreateExternalUserRequest(this);
        }

        @Override
        public CreateExternalUserResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public CreateExternalUserResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public CreateExternalUserResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}

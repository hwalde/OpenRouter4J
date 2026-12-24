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
 * Update a registered external user: {@code PATCH /external-users/{user}}
 *
 * <p>Update registration state without changing identity. State changes do not enforce inference access. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UpdateExternalUserRequest extends OpenRouterRequest<UpdateExternalUserResponse> {

    private final String url;
    private final String body;

    private UpdateExternalUserRequest(Builder b) {
        super(b);
        this.url = "/external-users/" + Json.segment(b.user) + b.query;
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
        return "PATCH";
    }

    @Override
    public String getBody() {
        return body;
    }

    @Override
    public UpdateExternalUserResponse createResponse(String responseBody) {
        return new UpdateExternalUserResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String user) {
        return new Builder(client, user);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, UpdateExternalUserRequest> {

        private final OpenRouterClient client;
        private final String user;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String user) {
            super(client);
            this.client = client;
            this.user = user;

        }

        /** Sets {@code is_active}. Registration state only; does not enforce inference access. */
        public Builder isActive(Boolean value) {
            Json.put(json, "is_active", value);
            return this;
        }

        /** Sets {@code is_active}. Registration state only; does not enforce inference access. */
        public Builder isActive(boolean value) {
            Json.put(json, "is_active", value);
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
        public UpdateExternalUserRequest build() {
            if (whole == null) {

                Json.require(json, "is_active");

            }

            return new UpdateExternalUserRequest(this);
        }

        @Override
        public UpdateExternalUserResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public UpdateExternalUserResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public UpdateExternalUserResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}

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
 * Define an API key tag key: {@code POST /api-key-tags}
 *
 * <p>Define a tag key for the whole organization, optionally locking it to approved values. Defining a key that already exists returns 409. Requires an organization-scoped management key. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateApiKeyTagRequest extends OpenRouterRequest<CreateApiKeyTagResponse> {

    private final String url;
    private final String body;

    private CreateApiKeyTagRequest(Builder b) {
        super(b);
        this.url = "/api-key-tags" + b.query;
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
    public CreateApiKeyTagResponse createResponse(String responseBody) {
        return new CreateApiKeyTagResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, CreateApiKeyTagRequest> {

        private final OpenRouterClient client;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

        }

        /** Sets {@code allowed_values}. Approved values for the key, at most 100. Replaces the stored list as a whole. */
        public Builder allowedValues(List<String> value) {
            Json.put(json, "allowed_values", value);
            return this;
        }

        /** Sets {@code allowed_values}. Approved values for the key, at most 100. Replaces the stored list as a whole. */
        public Builder allowedValues(String... values) {
            Json.put(json, "allowed_values", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code allowed_values}. Approved values for the key, at most 100. Replaces the stored list as a whole. */
        public Builder addAllowedValue(String value) {
            Json.add(json, "allowed_values", value);
            return this;
        }

        /** Sets {@code is_values_locked}. When true, members may give this key only a value from `allowed_values`. Locking a key applies across the whole organization. Defaults to false. */
        public Builder isValuesLocked(Boolean value) {
            Json.put(json, "is_values_locked", value);
            return this;
        }

        /** Sets {@code is_values_locked}. When true, members may give this key only a value from `allowed_values`. Locking a key applies across the whole organization. Defaults to false. */
        public Builder isValuesLocked(boolean value) {
            Json.put(json, "is_values_locked", value);
            return this;
        }

        /** Sets {@code key}. The tag key, as API keys carry it (for example `team` in `team:search`). Matched case-insensitively. Must not consist only of periods, so the key works as a URL path segment. */
        public Builder key(String value) {
            Json.put(json, "key", value);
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
        public CreateApiKeyTagRequest build() {
            if (whole == null) {

                Json.require(json, "key");

            }

            return new CreateApiKeyTagRequest(this);
        }

        @Override
        public CreateApiKeyTagResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public CreateApiKeyTagResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public CreateApiKeyTagResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}

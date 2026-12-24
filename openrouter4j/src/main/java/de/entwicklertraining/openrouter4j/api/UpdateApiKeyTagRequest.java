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
 * Update an API key tag key: {@code PATCH /api-key-tags/{key}}
 *
 * <p>Update a defined tag key's lock or approved values. Omitted fields keep their value. Existing API key tags are not changed. Requires an organization-scoped management key. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UpdateApiKeyTagRequest extends OpenRouterRequest<UpdateApiKeyTagResponse> {

    private final String url;
    private final String body;

    private UpdateApiKeyTagRequest(Builder b) {
        super(b);
        this.url = "/api-key-tags/" + Json.segment(b.key) + b.query;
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
    public UpdateApiKeyTagResponse createResponse(String responseBody) {
        return new UpdateApiKeyTagResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String key) {
        return new Builder(client, key);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, UpdateApiKeyTagRequest> {

        private final OpenRouterClient client;
        private final String key;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String key) {
            super(client);
            this.client = client;
            this.key = key;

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

        /** Sets {@code is_values_locked}. When true, members may give this key only a value from `allowed_values`. Locking a key applies across the whole organization. */
        public Builder isValuesLocked(Boolean value) {
            Json.put(json, "is_values_locked", value);
            return this;
        }

        /** Sets {@code is_values_locked}. When true, members may give this key only a value from `allowed_values`. Locking a key applies across the whole organization. */
        public Builder isValuesLocked(boolean value) {
            Json.put(json, "is_values_locked", value);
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
        public UpdateApiKeyTagRequest build() {
            if (whole == null) {

            }

            return new UpdateApiKeyTagRequest(this);
        }

        @Override
        public UpdateApiKeyTagResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public UpdateApiKeyTagResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public UpdateApiKeyTagResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}

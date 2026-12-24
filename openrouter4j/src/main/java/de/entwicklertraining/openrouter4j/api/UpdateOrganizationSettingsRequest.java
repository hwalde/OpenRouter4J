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
 * Update organization settings: {@code PATCH /organization/settings}
 *
 * <p>Update the settings of the organization associated with the authenticated management key. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UpdateOrganizationSettingsRequest extends OpenRouterRequest<UpdateOrganizationSettingsResponse> {

    private final String url;
    private final String body;

    private UpdateOrganizationSettingsRequest(Builder b) {
        super(b);
        this.url = "/organization/settings" + b.query;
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
    public UpdateOrganizationSettingsResponse createResponse(String responseBody) {
        return new UpdateOrganizationSettingsResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, UpdateOrganizationSettingsRequest> {

        private final OpenRouterClient client;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

        }

        /** Sets {@code api_key_tag_policy}.  */
        public Builder apiKeyTagPolicy(ApiKeyTagPolicyRequest value) {
            Json.put(json, "api_key_tag_policy", value);
            return this;
        }

        /** Sets {@code api_key_tag_policy}.  */
        public Builder apiKeyTagPolicy(UnaryOperator<ApiKeyTagPolicyRequest.Builder> spec) {
            Json.put(json, "api_key_tag_policy", spec.apply(ApiKeyTagPolicyRequest.builder()).build());
            return this;
        }

        /** Sets {@code is_filtered_model_catalog_enabled}. When true, the signed-in dashboard lists only the models the organization can use. `GET /api/v1/models` called with an API key always returns only the models that key can use, whatever this setting says; anonymous requests receive the public catalog. */
        public Builder isFilteredModelCatalogEnabled(Boolean value) {
            Json.put(json, "is_filtered_model_catalog_enabled", value);
            return this;
        }

        /** Sets {@code is_filtered_model_catalog_enabled}. When true, the signed-in dashboard lists only the models the organization can use. `GET /api/v1/models` called with an API key always returns only the models that key can use, whatever this setting says; anonymous requests receive the public catalog. */
        public Builder isFilteredModelCatalogEnabled(boolean value) {
            Json.put(json, "is_filtered_model_catalog_enabled", value);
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
        public UpdateOrganizationSettingsRequest build() {
            if (whole == null) {

            }

            return new UpdateOrganizationSettingsRequest(this);
        }

        @Override
        public UpdateOrganizationSettingsResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public UpdateOrganizationSettingsResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public UpdateOrganizationSettingsResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}

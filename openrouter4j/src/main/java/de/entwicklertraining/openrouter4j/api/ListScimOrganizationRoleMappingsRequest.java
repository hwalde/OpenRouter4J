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
 * List SCIM organization role mappings: {@code GET /scim/organization-role-mappings}
 *
 * <p>List the SCIM group-to-organization-role mappings for the organization, and whether organization role mapping is enabled. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListScimOrganizationRoleMappingsRequest extends OpenRouterRequest<ListScimOrganizationRoleMappingsResponse> {

    private final String url;

    private ListScimOrganizationRoleMappingsRequest(Builder b) {
        super(b);
        this.url = "/scim/organization-role-mappings" + b.query;
        b.headers.forEach(this::setHeader);
        applyAppAttribution(b.client);
    }

    @Override
    public String getRelativeUrl() {
        return url;
    }

    @Override
    public String getHttpMethod() {
        return "GET";
    }

    @Override
    public String getBody() {
        return null;
    }

    @Override
    public ListScimOrganizationRoleMappingsResponse createResponse(String responseBody) {
        return new ListScimOrganizationRoleMappingsResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, ListScimOrganizationRoleMappingsRequest> {

        private final OpenRouterClient client;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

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
        public ListScimOrganizationRoleMappingsRequest build() {

            return new ListScimOrganizationRoleMappingsRequest(this);
        }

        @Override
        public ListScimOrganizationRoleMappingsResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public ListScimOrganizationRoleMappingsResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public ListScimOrganizationRoleMappingsResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}

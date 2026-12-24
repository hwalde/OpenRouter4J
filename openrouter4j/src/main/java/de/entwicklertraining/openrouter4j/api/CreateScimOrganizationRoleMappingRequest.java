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
 * Create a SCIM organization role mapping: {@code POST /scim/organization-role-mappings}
 *
 * <p>Map a SCIM group to an organization role (`admin` or `member`). Members of the group receive that organization role on their next SCIM sync. Organization role mapping must be enabled for the SCIM directory in the dashboard; otherwise writes return `409`. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateScimOrganizationRoleMappingRequest extends OpenRouterRequest<CreateScimOrganizationRoleMappingResponse> {

    private final String url;
    private final String body;

    private CreateScimOrganizationRoleMappingRequest(Builder b) {
        super(b);
        this.url = "/scim/organization-role-mappings" + b.query;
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
    public CreateScimOrganizationRoleMappingResponse createResponse(String responseBody) {
        return new CreateScimOrganizationRoleMappingResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, CreateScimOrganizationRoleMappingRequest> {

        private final OpenRouterClient client;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

        }

        /** Sets {@code role}. Organization role granted to members of the mapped SCIM group. `viewer` grants read-only organization access and is available only to organizations with viewer roles enabled; other organizations receive a 400 error. */
        public Builder role(String value) {
            Json.put(json, "role", value);
            return this;
        }

        /** Sets {@code scim_group_id}.  */
        public Builder scimGroupId(String value) {
            Json.put(json, "scim_group_id", value);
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
        public CreateScimOrganizationRoleMappingRequest build() {
            if (whole == null) {

                Json.require(json, "role");

                Json.require(json, "scim_group_id");

            }

            return new CreateScimOrganizationRoleMappingRequest(this);
        }

        @Override
        public CreateScimOrganizationRoleMappingResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public CreateScimOrganizationRoleMappingResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public CreateScimOrganizationRoleMappingResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}

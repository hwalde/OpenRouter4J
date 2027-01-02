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
 * List provider team members: {@code GET /providers/{provider_slug}/members}
 *
 * <p>Lists everyone with access to the provider and their role. Only for model providers: the API key must belong to an account that owns the provider or is a member of it, other keys get 403. The response is not modelled, because the full schema is only served to provider keys (GET /providers/{provider_slug}/openapi). The guide describes for each entry an id (needed to remove a member), the role (owner or member), email (missing on a row that stands for the organization itself), is_current_user and organization. Read them through getJson(). See https://openrouter.ai/docs/guides/providers/provider-api
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListProviderMembersRequest extends OpenRouterRequest<ListProviderMembersResponse> {

    private final String url;

    private ListProviderMembersRequest(Builder b) {
        super(b);
        this.url = "/providers/" + Json.segment(b.providerSlug) + "/members" + b.query;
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
    public ListProviderMembersResponse createResponse(String responseBody) {
        return new ListProviderMembersResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String providerSlug) {
        return new Builder(client, providerSlug);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, ListProviderMembersRequest> {

        private final OpenRouterClient client;
        private final String providerSlug;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String providerSlug) {
            super(client);
            this.client = client;
            this.providerSlug = providerSlug;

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
        public ListProviderMembersRequest build() {

            return new ListProviderMembersRequest(this);
        }

        @Override
        public ListProviderMembersResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public ListProviderMembersResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public ListProviderMembersResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}

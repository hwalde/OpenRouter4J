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
 * List intern secrets: {@code GET /vault/interns/{internId}/secrets}
 *
 * <p>Lists secret metadata stored for one intern. The list includes secrets stored from the dashboard or at provisioning before workspace-scoped storage; where both exist under one name, the one stored through this API is listed. Those older secrets cannot be deleted or copied through this API, and storing the same name through this API replaces them. Responses contain names, bound hosts, fingerprints and creation times, never secret values. Results are ordered by name and paginated with `limit` and `offset`. The scope is selected by the API key: workspace routes act on the key's active workspace and intern routes act on one intern inside that workspace. There is no default workspace and no fallback to another scope. Every vault route, including reads, requires access to the Intern API programme and returns 404 outside it. An intern's own API key is confined to that intern: it can always read the intern's secrets and effective secrets, writes to them follow the rules above, and every other intern and every workspace route answers 404. Requests on regional hostnames such as `eu.openrouter.ai` are refused. [API key](/docs/api-reference/authentication) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListInternVaultSecretsRequest extends OpenRouterRequest<ListInternVaultSecretsResponse> {

    private final String url;

    private ListInternVaultSecretsRequest(Builder b) {
        super(b);
        this.url = "/vault/interns/" + Json.segment(b.internId) + "/secrets" + b.query;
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
    public ListInternVaultSecretsResponse createResponse(String responseBody) {
        return new ListInternVaultSecretsResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String internId) {
        return new Builder(client, internId);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, ListInternVaultSecretsRequest> {

        private final OpenRouterClient client;
        private final String internId;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String internId) {
            super(client);
            this.client = client;
            this.internId = internId;

        }

        /** Query parameter {@code limit}. Page size, 1 to 100. Defaults to 100. */
        public Builder limit(Long value) {
            query.put("limit", value);
            return this;
        }

        /** Query parameter {@code limit}. Page size, 1 to 100. Defaults to 100. */
        public Builder limit(long value) {
            query.put("limit", value);
            return this;
        }

        /** Query parameter {@code offset}. Number of secrets to skip, 0 to 10000. Defaults to 0. */
        public Builder offset(Long value) {
            query.put("offset", value);
            return this;
        }

        /** Query parameter {@code offset}. Number of secrets to skip, 0 to 10000. Defaults to 0. */
        public Builder offset(long value) {
            query.put("offset", value);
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
        public ListInternVaultSecretsRequest build() {

            return new ListInternVaultSecretsRequest(this);
        }

        @Override
        public ListInternVaultSecretsResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public ListInternVaultSecretsResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public ListInternVaultSecretsResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}

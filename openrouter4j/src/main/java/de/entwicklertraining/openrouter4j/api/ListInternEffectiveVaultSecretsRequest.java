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
 * List the secrets an intern receives: {@code GET /vault/interns/{internId}/effective-secrets}
 *
 * <p>Lists, one entry per name, the secret the intern's outbound requests receive: its own secrets, secrets from an attached vault, and workspace secrets, including ones stored before workspace-scoped storage. Where several vaults hold a name, the entry is the one that wins, in the order intern, attached, workspace. The same resolution decides what outbound requests receive, so this list and the intern's requests agree. `scope` says which vault the entry comes from. Responses carry metadata only, never values. Results are ordered by name and paginated with `limit` and `offset`. Returns 404 when the intern's attached vault is no longer available, since the intern then receives no secrets. The scope is selected by the API key: workspace routes act on the key's active workspace and intern routes act on one intern inside that workspace. There is no default workspace and no fallback to another scope. Every vault route, including reads, requires access to the Intern API programme and returns 404 outside it. An intern's own API key is confined to that intern: it can always read the intern's secrets and effective secrets, writes to them follow the rules above, and every other intern and every workspace route answers 404. Requests on regional hostnames such as `eu.openrouter.ai` are refused. [API key](/docs/api-reference/authentication) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListInternEffectiveVaultSecretsRequest extends OpenRouterRequest<ListInternEffectiveVaultSecretsResponse> {

    private final String url;

    private ListInternEffectiveVaultSecretsRequest(Builder b) {
        super(b);
        this.url = "/vault/interns/" + Json.segment(b.internId) + "/effective-secrets" + b.query;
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
    public ListInternEffectiveVaultSecretsResponse createResponse(String responseBody) {
        return new ListInternEffectiveVaultSecretsResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String internId) {
        return new Builder(client, internId);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, ListInternEffectiveVaultSecretsRequest> {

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
        public ListInternEffectiveVaultSecretsRequest build() {

            return new ListInternEffectiveVaultSecretsRequest(this);
        }

        @Override
        public ListInternEffectiveVaultSecretsResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public ListInternEffectiveVaultSecretsResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public ListInternEffectiveVaultSecretsResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}

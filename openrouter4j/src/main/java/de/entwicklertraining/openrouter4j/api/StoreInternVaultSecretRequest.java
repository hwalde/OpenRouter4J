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
 * Store an intern secret: {@code PUT /vault/interns/{internId}/secrets/{name}}
 *
 * <p>Creates or replaces a secret stored for one intern. The value is encrypted at rest and released only to the exact hostnames in `hosts`. The response carries metadata only. Writes return 503 while vault writes are disabled for the caller. The scope is selected by the API key: workspace routes act on the key's active workspace and intern routes act on one intern inside that workspace. There is no default workspace and no fallback to another scope. Every vault route, including reads, requires access to the Intern API programme and returns 404 outside it. An intern's own API key is confined to that intern: it can always read the intern's secrets and effective secrets, writes to them follow the rules above, and every other intern and every workspace route answers 404. Requests on regional hostnames such as `eu.openrouter.ai` are refused. [API key](/docs/api-reference/authentication) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class StoreInternVaultSecretRequest extends OpenRouterRequest<StoreInternVaultSecretResponse> {

    private final String url;
    private final String body;

    private StoreInternVaultSecretRequest(Builder b) {
        super(b);
        this.url = "/vault/interns/" + Json.segment(b.internId) + "/secrets/" + Json.segment(b.name) + b.query;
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
        return "PUT";
    }

    @Override
    public String getBody() {
        return body;
    }

    @Override
    public StoreInternVaultSecretResponse createResponse(String responseBody) {
        return new StoreInternVaultSecretResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String internId, String name) {
        return new Builder(client, internId, name);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, StoreInternVaultSecretRequest> {

        private final OpenRouterClient client;
        private final String internId;
        private final String name;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String internId, String name) {
            super(client);
            this.client = client;
            this.internId = internId;
            this.name = name;

        }

        /** Sets {@code hosts}. Exact DNS hostnames the secret may be sent to, 1 to 100 entries. Each entry is lowercased and a trailing dot is removed, so `API.Example.com.` is stored as `api.example.com`. Schemes, ports, paths, wildcards and empty values are rejected. Duplicates after normalization are collapsed. Matching is exact: a secret bound to `api.example.com` is never released to `example.com` or any other hostname. */
        public Builder hosts(List<String> value) {
            Json.put(json, "hosts", value);
            return this;
        }

        /** Sets {@code hosts}. Exact DNS hostnames the secret may be sent to, 1 to 100 entries. Each entry is lowercased and a trailing dot is removed, so `API.Example.com.` is stored as `api.example.com`. Schemes, ports, paths, wildcards and empty values are rejected. Duplicates after normalization are collapsed. Matching is exact: a secret bound to `api.example.com` is never released to `example.com` or any other hostname. */
        public Builder hosts(String... values) {
            Json.put(json, "hosts", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code hosts}. Exact DNS hostnames the secret may be sent to, 1 to 100 entries. Each entry is lowercased and a trailing dot is removed, so `API.Example.com.` is stored as `api.example.com`. Schemes, ports, paths, wildcards and empty values are rejected. Duplicates after normalization are collapsed. Matching is exact: a secret bound to `api.example.com` is never released to `example.com` or any other hostname. */
        public Builder addHost(String value) {
            Json.add(json, "hosts", value);
            return this;
        }

        /** Sets {@code value}. Secret value, 1 to 65536 characters; a header-set credential (a JSON object of header name to value) may run to 985721 characters. It is encrypted at rest and never returned. */
        public Builder value(String value) {
            Json.put(json, "value", value);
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
        public StoreInternVaultSecretRequest build() {
            if (whole == null) {

                Json.require(json, "hosts");

                Json.require(json, "value");

            }

            return new StoreInternVaultSecretRequest(this);
        }

        @Override
        public StoreInternVaultSecretResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public StoreInternVaultSecretResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public StoreInternVaultSecretResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}

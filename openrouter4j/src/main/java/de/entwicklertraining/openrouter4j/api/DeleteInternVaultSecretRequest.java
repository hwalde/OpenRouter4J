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
 * Delete an intern secret: {@code DELETE /vault/interns/{internId}/secrets/{name}}
 *
 * <p>Deletes a secret stored for one intern. Returns 204 with no body on success and 404 when the secret does not exist in the selected scope. Writes return 503 while vault writes are disabled for the caller. The scope is selected by the API key: workspace routes act on the key's active workspace and intern routes act on one intern inside that workspace. There is no default workspace and no fallback to another scope. Every vault route, including reads, requires access to the Intern API programme and returns 404 outside it. An intern's own API key is confined to that intern: it can always read the intern's secrets and effective secrets, writes to them follow the rules above, and every other intern and every workspace route answers 404. Requests on regional hostnames such as `eu.openrouter.ai` are refused. [API key](/docs/api-reference/authentication) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DeleteInternVaultSecretRequest extends OpenRouterRequest<DeleteInternVaultSecretResponse> {

    private final String url;

    private DeleteInternVaultSecretRequest(Builder b) {
        super(b);
        this.url = "/vault/interns/" + Json.segment(b.internId) + "/secrets/" + Json.segment(b.name) + b.query;
        b.headers.forEach(this::setHeader);
        applyAppAttribution(b.client);
    }

    @Override
    public String getRelativeUrl() {
        return url;
    }

    @Override
    public String getHttpMethod() {
        return "DELETE";
    }

    @Override
    public String getBody() {
        return null;
    }

    @Override
    public DeleteInternVaultSecretResponse createResponse(String responseBody) {
        return new DeleteInternVaultSecretResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String internId, String name) {
        return new Builder(client, internId, name);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, DeleteInternVaultSecretRequest> {

        private final OpenRouterClient client;
        private final String internId;
        private final String name;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String internId, String name) {
            super(client);
            this.client = client;
            this.internId = internId;
            this.name = name;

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
        public DeleteInternVaultSecretRequest build() {

            return new DeleteInternVaultSecretRequest(this);
        }

        @Override
        public DeleteInternVaultSecretResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public DeleteInternVaultSecretResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public DeleteInternVaultSecretResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}

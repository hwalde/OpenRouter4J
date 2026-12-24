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
 * Delete a BYOK provider credential: {@code DELETE /byok/{id}}
 *
 * <p>Delete (soft-delete) a bring-your-own-key (BYOK) provider credential by its `id`. The encrypted key material is wiped and the record is marked as deleted. A workspace-scoped management key only reaches credentials in its own workspace; any other `id` returns 404. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DeleteBYOKKeyRequest extends OpenRouterRequest<DeleteBYOKKeyResponse> {

    private final String url;

    private DeleteBYOKKeyRequest(Builder b) {
        super(b);
        this.url = "/byok/" + Json.segment(b.id) + b.query;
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
    public DeleteBYOKKeyResponse createResponse(String responseBody) {
        return new DeleteBYOKKeyResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String id) {
        return new Builder(client, id);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, DeleteBYOKKeyRequest> {

        private final OpenRouterClient client;
        private final String id;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String id) {
            super(client);
            this.client = client;
            this.id = id;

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
        public DeleteBYOKKeyRequest build() {

            return new DeleteBYOKKeyRequest(this);
        }

        @Override
        public DeleteBYOKKeyResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public DeleteBYOKKeyResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public DeleteBYOKKeyResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}

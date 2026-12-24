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
 * Copy workspace secrets to an intern: {@code POST /vault/interns/{internId}/secrets/copy}
 *
 * <p>Copies the named workspace secrets into one intern's scope, replacing any intern secret with the same name. Each copy keeps the source value and host bindings. Every name must exist in the workspace scope or the request fails with 404 and nothing is copied. A workspace secret whose `hosts` is `null` cannot be copied: the request fails with 409 and nothing is copied until that secret is stored again with hosts. The response carries metadata only. Writes return 503 while vault writes are disabled for the caller. The scope is selected by the API key: workspace routes act on the key's active workspace and intern routes act on one intern inside that workspace. There is no default workspace and no fallback to another scope. Every vault route, including reads, requires access to the Intern API programme and returns 404 outside it. An intern's own API key is confined to that intern: it can always read the intern's secrets and effective secrets, writes to them follow the rules above, and every other intern and every workspace route answers 404. Requests on regional hostnames such as `eu.openrouter.ai` are refused. [API key](/docs/api-reference/authentication) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CopyVaultSecretsToInternRequest extends OpenRouterRequest<CopyVaultSecretsToInternResponse> {

    private final String url;
    private final String body;

    private CopyVaultSecretsToInternRequest(Builder b) {
        super(b);
        this.url = "/vault/interns/" + Json.segment(b.internId) + "/secrets/copy" + b.query;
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
    public CopyVaultSecretsToInternResponse createResponse(String responseBody) {
        return new CopyVaultSecretsToInternResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String internId) {
        return new Builder(client, internId);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, CopyVaultSecretsToInternRequest> {

        private final OpenRouterClient client;
        private final String internId;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String internId) {
            super(client);
            this.client = client;
            this.internId = internId;

        }

        /** Sets {@code names}. Names of workspace secrets to copy, 1 to 100 unique entries. Every name must exist in the workspace scope. */
        public Builder names(List<String> value) {
            Json.put(json, "names", value);
            return this;
        }

        /** Sets {@code names}. Names of workspace secrets to copy, 1 to 100 unique entries. Every name must exist in the workspace scope. */
        public Builder names(String... values) {
            Json.put(json, "names", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code names}. Names of workspace secrets to copy, 1 to 100 unique entries. Every name must exist in the workspace scope. */
        public Builder addName(String value) {
            Json.add(json, "names", value);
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
        public CopyVaultSecretsToInternRequest build() {
            if (whole == null) {

                Json.require(json, "names");

            }

            return new CopyVaultSecretsToInternRequest(this);
        }

        @Override
        public CopyVaultSecretsToInternResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public CopyVaultSecretsToInternResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public CopyVaultSecretsToInternResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}

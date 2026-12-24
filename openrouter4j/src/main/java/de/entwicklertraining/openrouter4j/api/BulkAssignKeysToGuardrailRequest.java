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
 * Bulk assign keys to a guardrail: {@code POST /guardrails/{id}/assignments/keys}
 *
 * <p>Assign multiple API keys to a specific guardrail. A key may hold at most one guardrail; assigning replaces any existing assignment. A workspace-scoped management key reaches only guardrails in its own workspace (any other returns 404), and a batch naming an unknown or out-of-workspace key hash is rejected with 400 before anything changes. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class BulkAssignKeysToGuardrailRequest extends OpenRouterRequest<BulkAssignKeysToGuardrailResponse> {

    private final String url;
    private final String body;

    private BulkAssignKeysToGuardrailRequest(Builder b) {
        super(b);
        this.url = "/guardrails/" + Json.segment(b.id) + "/assignments/keys" + b.query;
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
    public BulkAssignKeysToGuardrailResponse createResponse(String responseBody) {
        return new BulkAssignKeysToGuardrailResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String id) {
        return new Builder(client, id);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, BulkAssignKeysToGuardrailRequest> {

        private final OpenRouterClient client;
        private final String id;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String id) {
            super(client);
            this.client = client;
            this.id = id;

        }

        /** Sets {@code key_hashes}. Array of API key hashes to assign to the guardrail */
        public Builder keyHashes(List<String> value) {
            Json.put(json, "key_hashes", value);
            return this;
        }

        /** Sets {@code key_hashes}. Array of API key hashes to assign to the guardrail */
        public Builder keyHashes(String... values) {
            Json.put(json, "key_hashes", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code key_hashes}. Array of API key hashes to assign to the guardrail */
        public Builder addKeyHash(String value) {
            Json.add(json, "key_hashes", value);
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
        public BulkAssignKeysToGuardrailRequest build() {
            if (whole == null) {

                Json.require(json, "key_hashes");

            }

            return new BulkAssignKeysToGuardrailRequest(this);
        }

        @Override
        public BulkAssignKeysToGuardrailResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public BulkAssignKeysToGuardrailResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public BulkAssignKeysToGuardrailResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}

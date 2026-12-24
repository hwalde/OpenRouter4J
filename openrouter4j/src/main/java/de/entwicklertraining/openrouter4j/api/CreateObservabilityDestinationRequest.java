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
 * Create an observability destination: {@code POST /observability/destinations}
 *
 * <p>Create a new observability destination. The default of 5 enabled destinations per workspace applies across all destination types. Some workspaces have a higher limit. Disabled destinations do not count. A workspace above its limit keeps its enabled destinations but cannot add or enable more until the count drops below its limit. Defaults to the authenticated entity's default workspace, or a workspace-scoped management key's own workspace; use the `workspace_id` body field to scope to a different workspace. A workspace-scoped management key can only create in its own workspace; any other `workspace_id` returns 403. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateObservabilityDestinationRequest extends OpenRouterRequest<CreateObservabilityDestinationResponse> {

    private final String url;
    private final String body;

    private CreateObservabilityDestinationRequest(Builder b) {
        super(b);
        this.url = "/observability/destinations" + b.query;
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
    public CreateObservabilityDestinationResponse createResponse(String responseBody) {
        return new CreateObservabilityDestinationResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, CreateObservabilityDestinationRequest> {

        private final OpenRouterClient client;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

        }

        /** Sets {@code api_key_hashes}. Optional allowlist of OpenRouter API key hashes whose traffic is forwarded. `null` or omitted means all keys. Must contain at least one hash if provided. Every hash must belong to an API key in the destination's workspace; any other hash returns 400. */
        public Builder apiKeyHashes(List<String> value) {
            Json.put(json, "api_key_hashes", value);
            return this;
        }

        /** Sets {@code api_key_hashes}. Optional allowlist of OpenRouter API key hashes whose traffic is forwarded. `null` or omitted means all keys. Must contain at least one hash if provided. Every hash must belong to an API key in the destination's workspace; any other hash returns 400. */
        public Builder apiKeyHashes(String... values) {
            Json.put(json, "api_key_hashes", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code api_key_hashes}. Optional allowlist of OpenRouter API key hashes whose traffic is forwarded. `null` or omitted means all keys. Must contain at least one hash if provided. Every hash must belong to an API key in the destination's workspace; any other hash returns 400. */
        public Builder addApiKeyHash(String value) {
            Json.add(json, "api_key_hashes", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code api_key_hashes}. */
        public Builder apiKeyHashesNull() {
            json.put("api_key_hashes", JSONObject.NULL);
            return this;
        }

        /** Sets {@code broadcast_generation_cost}. When true, include cost and billing generation metadata. */
        public Builder broadcastGenerationCost(Boolean value) {
            Json.put(json, "broadcast_generation_cost", value);
            return this;
        }

        /** Sets {@code broadcast_generation_cost}. When true, include cost and billing generation metadata. */
        public Builder broadcastGenerationCost(boolean value) {
            Json.put(json, "broadcast_generation_cost", value);
            return this;
        }

        /** Sets {@code broadcast_generation_cost_allocation}. Beta. When true, include openrouter_cost_allocation: per-token-kind usage and cost, sent only when they reconcile with the billed cost. */
        public Builder broadcastGenerationCostAllocation(Boolean value) {
            Json.put(json, "broadcast_generation_cost_allocation", value);
            return this;
        }

        /** Sets {@code broadcast_generation_cost_allocation}. Beta. When true, include openrouter_cost_allocation: per-token-kind usage and cost, sent only when they reconcile with the billed cost. */
        public Builder broadcastGenerationCostAllocation(boolean value) {
            Json.put(json, "broadcast_generation_cost_allocation", value);
            return this;
        }

        /** Sets {@code broadcast_generation_identity}. When true, include identity generation metadata. */
        public Builder broadcastGenerationIdentity(Boolean value) {
            Json.put(json, "broadcast_generation_identity", value);
            return this;
        }

        /** Sets {@code broadcast_generation_identity}. When true, include identity generation metadata. */
        public Builder broadcastGenerationIdentity(boolean value) {
            Json.put(json, "broadcast_generation_identity", value);
            return this;
        }

        /** Sets {@code broadcast_generation_request_context}. When true, include request-context generation metadata. */
        public Builder broadcastGenerationRequestContext(Boolean value) {
            Json.put(json, "broadcast_generation_request_context", value);
            return this;
        }

        /** Sets {@code broadcast_generation_request_context}. When true, include request-context generation metadata. */
        public Builder broadcastGenerationRequestContext(boolean value) {
            Json.put(json, "broadcast_generation_request_context", value);
            return this;
        }

        /** Sets {@code config}. Provider-specific configuration. The shape depends on `type` and is validated server-side. */
        public Builder config(Map<String, Object> value) {
            Json.put(json, "config", value);
            return this;
        }

        /** Sets {@code config}. Provider-specific configuration. The shape depends on `type` and is validated server-side. */
        public Builder config(org.json.JSONObject value) {
            Json.put(json, "config", value);
            return this;
        }

        /** Adds one entry to {@code config}. Provider-specific configuration. The shape depends on `type` and is validated server-side. */
        public Builder addConfig(String key, Object value) {
            Json.entry(json, "config", key, value);
            return this;
        }

        /** Sets {@code enabled}. Whether this destination should be enabled immediately. */
        public Builder enabled(Boolean value) {
            Json.put(json, "enabled", value);
            return this;
        }

        /** Sets {@code enabled}. Whether this destination should be enabled immediately. */
        public Builder enabled(boolean value) {
            Json.put(json, "enabled", value);
            return this;
        }

        /** Sets {@code filter_rules}.  */
        public Builder filterRules(ObservabilityFilterRulesConfigNullable value) {
            Json.put(json, "filter_rules", value);
            return this;
        }

        /** Sets {@code filter_rules}.  */
        public Builder filterRules(UnaryOperator<ObservabilityFilterRulesConfigNullable.Builder> spec) {
            Json.put(json, "filter_rules", spec.apply(ObservabilityFilterRulesConfigNullable.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code filter_rules}. */
        public Builder filterRulesNull() {
            json.put("filter_rules", JSONObject.NULL);
            return this;
        }

        /** Sets {@code name}. Human-readable name for the destination. */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code privacy_mode}. When true, request/response bodies are not forwarded — only metadata. */
        public Builder privacyMode(Boolean value) {
            Json.put(json, "privacy_mode", value);
            return this;
        }

        /** Sets {@code privacy_mode}. When true, request/response bodies are not forwarded — only metadata. */
        public Builder privacyMode(boolean value) {
            Json.put(json, "privacy_mode", value);
            return this;
        }

        /** Sets {@code regions}. Data regions this destination applies to. `eu` is accepted as an alias for `europe` and normalizes to `europe`. Omitting this field defaults to ['global']; the array must be non-empty. */
        public Builder regions(List<ObservabilityDataRegionInput> value) {
            Json.put(json, "regions", value);
            return this;
        }

        /** Sets {@code regions}. Data regions this destination applies to. `eu` is accepted as an alias for `europe` and normalizes to `europe`. Omitting this field defaults to ['global']; the array must be non-empty. */
        public Builder regions(ObservabilityDataRegionInput... values) {
            Json.put(json, "regions", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code regions}. Data regions this destination applies to. `eu` is accepted as an alias for `europe` and normalizes to `europe`. Omitting this field defaults to ['global']; the array must be non-empty. */
        public Builder regions(String... values) {
            Json.put(json, "regions", java.util.Arrays.stream(values).map(ObservabilityDataRegionInput::of).toList());
            return this;
        }

        /** Adds one entry to {@code regions}. Data regions this destination applies to. `eu` is accepted as an alias for `europe` and normalizes to `europe`. Omitting this field defaults to ['global']; the array must be non-empty. */
        public Builder addRegion(ObservabilityDataRegionInput value) {
            Json.add(json, "regions", value);
            return this;
        }

        /** Adds one entry to {@code regions}. Data regions this destination applies to. `eu` is accepted as an alias for `europe` and normalizes to `europe`. Omitting this field defaults to ['global']; the array must be non-empty. */
        public Builder addRegion(String value) {
            Json.add(json, "regions", ObservabilityDataRegionInput.of(value));
            return this;
        }

        /** Sets {@code sampling_rate}. Sampling rate between 0.0001 and 1 (1 = 100%). */
        public Builder samplingRate(Double value) {
            Json.put(json, "sampling_rate", value);
            return this;
        }

        /** Sets {@code sampling_rate}. Sampling rate between 0.0001 and 1 (1 = 100%). */
        public Builder samplingRate(double value) {
            Json.put(json, "sampling_rate", value);
            return this;
        }

        /** Sets {@code type}. The destination type. Only stable destination types are accepted. */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets {@code workspace_id}. Optional workspace ID. Defaults to the authenticated entity's default workspace, or a workspace-scoped management key's own workspace. */
        public Builder workspaceId(String value) {
            Json.put(json, "workspace_id", value);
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
        public CreateObservabilityDestinationRequest build() {
            if (whole == null) {

                Json.require(json, "config");

                Json.require(json, "name");

                Json.require(json, "type");

            }

            return new CreateObservabilityDestinationRequest(this);
        }

        @Override
        public CreateObservabilityDestinationResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public CreateObservabilityDestinationResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public CreateObservabilityDestinationResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}

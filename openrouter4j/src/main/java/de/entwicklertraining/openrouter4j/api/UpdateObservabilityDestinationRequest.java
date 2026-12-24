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
 * Update an observability destination: {@code PATCH /observability/destinations/{id}}
 *
 * <p>Update an existing observability destination. Only the fields provided in the request body are updated. Enabling a disabled destination returns 400 if the workspace is at or above its limit for enabled destinations. A workspace-scoped management key only reaches destinations in its own workspace; any other `id` returns 404. Changing `config` of a destination that sends the member's email turns that email off: an organization admin, or the owner of a personal account, can turn it back on in the dashboard. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UpdateObservabilityDestinationRequest extends OpenRouterRequest<UpdateObservabilityDestinationResponse> {

    private final String url;
    private final String body;

    private UpdateObservabilityDestinationRequest(Builder b) {
        super(b);
        this.url = "/observability/destinations/" + Json.segment(b.id) + b.query;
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
        return "PATCH";
    }

    @Override
    public String getBody() {
        return body;
    }

    @Override
    public UpdateObservabilityDestinationResponse createResponse(String responseBody) {
        return new UpdateObservabilityDestinationResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String id) {
        return new Builder(client, id);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, UpdateObservabilityDestinationRequest> {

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

        /** Sets {@code api_key_hashes}. Optional allowlist of OpenRouter API key hashes. `null` clears the filter (all keys). Omitting leaves the current value. Must contain at least one hash if provided. Every hash must belong to an API key in the destination's workspace; any other hash returns 400. A hash the destination already lists is kept even if that key has since moved to another workspace, so an already-listed hash can always be written back. */
        public Builder apiKeyHashes(List<String> value) {
            Json.put(json, "api_key_hashes", value);
            return this;
        }

        /** Sets {@code api_key_hashes}. Optional allowlist of OpenRouter API key hashes. `null` clears the filter (all keys). Omitting leaves the current value. Must contain at least one hash if provided. Every hash must belong to an API key in the destination's workspace; any other hash returns 400. A hash the destination already lists is kept even if that key has since moved to another workspace, so an already-listed hash can always be written back. */
        public Builder apiKeyHashes(String... values) {
            Json.put(json, "api_key_hashes", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code api_key_hashes}. Optional allowlist of OpenRouter API key hashes. `null` clears the filter (all keys). Omitting leaves the current value. Must contain at least one hash if provided. Every hash must belong to an API key in the destination's workspace; any other hash returns 400. A hash the destination already lists is kept even if that key has since moved to another workspace, so an already-listed hash can always be written back. */
        public Builder addApiKeyHash(String value) {
            Json.add(json, "api_key_hashes", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code api_key_hashes}. */
        public Builder apiKeyHashesNull() {
            json.put("api_key_hashes", JSONObject.NULL);
            return this;
        }

        /** Sets {@code broadcast_generation_cost}. Whether to include cost and billing generation metadata. */
        public Builder broadcastGenerationCost(Boolean value) {
            Json.put(json, "broadcast_generation_cost", value);
            return this;
        }

        /** Sets {@code broadcast_generation_cost}. Whether to include cost and billing generation metadata. */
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

        /** Sets {@code broadcast_generation_identity}. Whether to include identity generation metadata. */
        public Builder broadcastGenerationIdentity(Boolean value) {
            Json.put(json, "broadcast_generation_identity", value);
            return this;
        }

        /** Sets {@code broadcast_generation_identity}. Whether to include identity generation metadata. */
        public Builder broadcastGenerationIdentity(boolean value) {
            Json.put(json, "broadcast_generation_identity", value);
            return this;
        }

        /** Sets {@code broadcast_generation_request_context}. Whether to include request-context generation metadata. */
        public Builder broadcastGenerationRequestContext(Boolean value) {
            Json.put(json, "broadcast_generation_request_context", value);
            return this;
        }

        /** Sets {@code broadcast_generation_request_context}. Whether to include request-context generation metadata. */
        public Builder broadcastGenerationRequestContext(boolean value) {
            Json.put(json, "broadcast_generation_request_context", value);
            return this;
        }

        /** Sets {@code config}. Provider-specific configuration fields to update. Masked values are ignored; unset fields keep their current value; `null` clears a field so its default applies. */
        public Builder config(Map<String, Object> value) {
            Json.put(json, "config", value);
            return this;
        }

        /** Sets {@code config}. Provider-specific configuration fields to update. Masked values are ignored; unset fields keep their current value; `null` clears a field so its default applies. */
        public Builder config(org.json.JSONObject value) {
            Json.put(json, "config", value);
            return this;
        }

        /** Adds one entry to {@code config}. Provider-specific configuration fields to update. Masked values are ignored; unset fields keep their current value; `null` clears a field so its default applies. */
        public Builder addConfig(String key, Object value) {
            Json.entry(json, "config", key, value);
            return this;
        }

        /** Sets {@code enabled}. Whether the destination is enabled. */
        public Builder enabled(Boolean value) {
            Json.put(json, "enabled", value);
            return this;
        }

        /** Sets {@code enabled}. Whether the destination is enabled. */
        public Builder enabled(boolean value) {
            Json.put(json, "enabled", value);
            return this;
        }

        /** Sets {@code filter_rules}. Optional structured filter rules. `null` clears the rules. Omitting keeps the current value. */
        public Builder filterRules(ObservabilityFilterRulesConfigNullable value) {
            Json.put(json, "filter_rules", value);
            return this;
        }

        /** Sets {@code filter_rules}. Optional structured filter rules. `null` clears the rules. Omitting keeps the current value. */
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

        /** Sets {@code regions}. Data regions this destination applies to. `eu` is accepted as an alias for `europe` and normalizes to `europe`. Omitting this field keeps the current value; it cannot be cleared. */
        public Builder regions(List<ObservabilityDataRegionInput> value) {
            Json.put(json, "regions", value);
            return this;
        }

        /** Sets {@code regions}. Data regions this destination applies to. `eu` is accepted as an alias for `europe` and normalizes to `europe`. Omitting this field keeps the current value; it cannot be cleared. */
        public Builder regions(ObservabilityDataRegionInput... values) {
            Json.put(json, "regions", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code regions}. Data regions this destination applies to. `eu` is accepted as an alias for `europe` and normalizes to `europe`. Omitting this field keeps the current value; it cannot be cleared. */
        public Builder regions(String... values) {
            Json.put(json, "regions", java.util.Arrays.stream(values).map(ObservabilityDataRegionInput::of).toList());
            return this;
        }

        /** Adds one entry to {@code regions}. Data regions this destination applies to. `eu` is accepted as an alias for `europe` and normalizes to `europe`. Omitting this field keeps the current value; it cannot be cleared. */
        public Builder addRegion(ObservabilityDataRegionInput value) {
            Json.add(json, "regions", value);
            return this;
        }

        /** Adds one entry to {@code regions}. Data regions this destination applies to. `eu` is accepted as an alias for `europe` and normalizes to `europe`. Omitting this field keeps the current value; it cannot be cleared. */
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
        public UpdateObservabilityDestinationRequest build() {
            if (whole == null) {

            }

            return new UpdateObservabilityDestinationRequest(this);
        }

        @Override
        public UpdateObservabilityDestinationResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public UpdateObservabilityDestinationResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public UpdateObservabilityDestinationResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}

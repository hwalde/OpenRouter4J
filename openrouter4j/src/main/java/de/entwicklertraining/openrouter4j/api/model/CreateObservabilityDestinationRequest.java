package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 *
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateObservabilityDestinationRequest extends JsonValue {

    private CreateObservabilityDestinationRequest(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CreateObservabilityDestinationRequest of(Object raw) {
        return raw == null ? null : new CreateObservabilityDestinationRequest(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "arize", "braintrust", "clickhouse", "datadog", "grafana", "langfuse", "langsmith", "newrelic", "opik", "otel-collector", "posthog", "ramp", "s3", "sentry", "snowflake", "weave", "webhook") && raw != null;
    }

    /**
     * Optional allowlist of OpenRouter API key hashes whose traffic is forwarded. `null` or omitted means all keys. Must contain at least one hash if provided. Every hash must belong to an API key in the destination's workspace; any other hash returns 400.
     *
     * @return JSON field {@code api_key_hashes}, {@code null} (a list or map: empty) when absent
     */
    public List<String> apiKeyHashes() {
        return getList("api_key_hashes", Json.list(Json::string));
    }

    /**
     * When true, include cost and billing generation metadata.
     *
     * @return JSON field {@code broadcast_generation_cost}, {@code null} (a list or map: empty) when absent
     */
    public Boolean broadcastGenerationCost() {
        return get("broadcast_generation_cost", Json::bool);
    }

    /**
     * Beta. When true, include openrouter_cost_allocation: per-token-kind usage and cost, sent only when they reconcile with the billed cost.
     *
     * @return JSON field {@code broadcast_generation_cost_allocation}, {@code null} (a list or map: empty) when absent
     */
    public Boolean broadcastGenerationCostAllocation() {
        return get("broadcast_generation_cost_allocation", Json::bool);
    }

    /**
     * When true, include identity generation metadata.
     *
     * @return JSON field {@code broadcast_generation_identity}, {@code null} (a list or map: empty) when absent
     */
    public Boolean broadcastGenerationIdentity() {
        return get("broadcast_generation_identity", Json::bool);
    }

    /**
     * When true, include request-context generation metadata.
     *
     * @return JSON field {@code broadcast_generation_request_context}, {@code null} (a list or map: empty) when absent
     */
    public Boolean broadcastGenerationRequestContext() {
        return get("broadcast_generation_request_context", Json::bool);
    }

    /**
     * Provider-specific configuration. The shape depends on `type` and is validated server-side.
     *
     * @return JSON field {@code config}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> config() {
        return getMap("config", Json.map(Json::any));
    }

    /**
     * Whether this destination should be enabled immediately.
     *
     * @return JSON field {@code enabled}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enabled() {
        return get("enabled", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code filter_rules}, {@code null} (a list or map: empty) when absent
     */
    public ObservabilityFilterRulesConfigNullable filterRules() {
        return get("filter_rules", ObservabilityFilterRulesConfigNullable::of);
    }

    /**
     * Human-readable name for the destination.
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     * When true, request/response bodies are not forwarded — only metadata.
     *
     * @return JSON field {@code privacy_mode}, {@code null} (a list or map: empty) when absent
     */
    public Boolean privacyMode() {
        return get("privacy_mode", Json::bool);
    }

    /**
     * Data regions this destination applies to. `eu` is accepted as an alias for `europe` and normalizes to `europe`. Omitting this field defaults to ['global']; the array must be non-empty.
     *
     * @return JSON field {@code regions}, {@code null} (a list or map: empty) when absent
     */
    public List<ObservabilityDataRegionInput> regions() {
        return getList("regions", Json.list(ObservabilityDataRegionInput::of));
    }

    /**
     * Sampling rate between 0.0001 and 1 (1 = 100%).
     *
     * @return JSON field {@code sampling_rate}, {@code null} (a list or map: empty) when absent
     */
    public Double samplingRate() {
        return get("sampling_rate", Json::number);
    }

    /**
     * The destination type. Only stable destination types are accepted.
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    /**
     * Optional workspace ID. Defaults to the authenticated entity's default workspace, or a workspace-scoped management key's own workspace.
     *
     * @return JSON field {@code workspace_id}, {@code null} (a list or map: empty) when absent
     */
    public String workspaceId() {
        return get("workspace_id", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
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

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public CreateObservabilityDestinationRequest build() {

            Json.require(json, "config");

            Json.require(json, "name");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

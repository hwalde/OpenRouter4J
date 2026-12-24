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
public final class ObservabilityOtelCollectorDestination extends JsonValue {

    private ObservabilityOtelCollectorDestination(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ObservabilityOtelCollectorDestination of(Object raw) {
        return raw == null ? null : new ObservabilityOtelCollectorDestination(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "otel-collector") && raw != null;
    }

    /**
     * Optional allowlist of OpenRouter API key hashes (`api_keys.hash`) whose traffic is forwarded to this destination. `null` means all keys.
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
     *
     *
     * @return JSON field {@code config}, {@code null} (a list or map: empty) when absent
     */
    public ObservabilityOtelCollectorDestinationConfig config() {
        return get("config", ObservabilityOtelCollectorDestinationConfig::of);
    }

    /**
     * ISO timestamp of when the destination was created.
     *
     * @return JSON field {@code created_at}, {@code null} (a list or map: empty) when absent
     */
    public String createdAt() {
        return get("created_at", Json::string);
    }

    /**
     * Whether this destination is currently enabled.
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
    public ObservabilityFilterRulesConfig filterRules() {
        return get("filter_rules", ObservabilityFilterRulesConfig::of);
    }

    /**
     * Stable public identifier for this destination.
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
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
     * When true, request/response bodies are not forwarded to this destination — only metadata.
     *
     * @return JSON field {@code privacy_mode}, {@code null} (a list or map: empty) when absent
     */
    public Boolean privacyMode() {
        return get("privacy_mode", Json::bool);
    }

    /**
     * Data regions this destination applies to. Requests served in a region only fan out to destinations that include that region.
     *
     * @return JSON field {@code regions}, {@code null} (a list or map: empty) when absent
     */
    public List<ObservabilityDataRegion> regions() {
        return getList("regions", Json.list(ObservabilityDataRegion::of));
    }

    /**
     * Sampling rate for events sent to this destination, between 0.0001 and 1 (1 = 100%).
     *
     * @return JSON field {@code sampling_rate}, {@code null} (a list or map: empty) when absent
     */
    public Double samplingRate() {
        return get("sampling_rate", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    /**
     * ISO timestamp of when the destination was last updated.
     *
     * @return JSON field {@code updated_at}, {@code null} (a list or map: empty) when absent
     */
    public String updatedAt() {
        return get("updated_at", Json::string);
    }

    /**
     * ID of the workspace this destination belongs to.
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
            json.put("type", "otel-collector");
        }

        /** Sets {@code api_key_hashes}. Optional allowlist of OpenRouter API key hashes (`api_keys.hash`) whose traffic is forwarded to this destination. `null` means all keys. */
        public Builder apiKeyHashes(List<String> value) {
            Json.put(json, "api_key_hashes", value);
            return this;
        }

        /** Sets {@code api_key_hashes}. Optional allowlist of OpenRouter API key hashes (`api_keys.hash`) whose traffic is forwarded to this destination. `null` means all keys. */
        public Builder apiKeyHashes(String... values) {
            Json.put(json, "api_key_hashes", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code api_key_hashes}. Optional allowlist of OpenRouter API key hashes (`api_keys.hash`) whose traffic is forwarded to this destination. `null` means all keys. */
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

        /** Sets {@code config}.  */
        public Builder config(ObservabilityOtelCollectorDestinationConfig value) {
            Json.put(json, "config", value);
            return this;
        }

        /** Sets {@code config}.  */
        public Builder config(UnaryOperator<ObservabilityOtelCollectorDestinationConfig.Builder> spec) {
            Json.put(json, "config", spec.apply(ObservabilityOtelCollectorDestinationConfig.builder()).build());
            return this;
        }

        /** Sets {@code created_at}. ISO timestamp of when the destination was created. */
        public Builder createdAt(String value) {
            Json.put(json, "created_at", value);
            return this;
        }

        /** Sets {@code enabled}. Whether this destination is currently enabled. */
        public Builder enabled(Boolean value) {
            Json.put(json, "enabled", value);
            return this;
        }

        /** Sets {@code enabled}. Whether this destination is currently enabled. */
        public Builder enabled(boolean value) {
            Json.put(json, "enabled", value);
            return this;
        }

        /** Sets {@code filter_rules}.  */
        public Builder filterRules(ObservabilityFilterRulesConfig value) {
            Json.put(json, "filter_rules", value);
            return this;
        }

        /** Sets {@code filter_rules}.  */
        public Builder filterRules(UnaryOperator<ObservabilityFilterRulesConfig.Builder> spec) {
            Json.put(json, "filter_rules", spec.apply(ObservabilityFilterRulesConfig.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code filter_rules}. */
        public Builder filterRulesNull() {
            json.put("filter_rules", JSONObject.NULL);
            return this;
        }

        /** Sets {@code id}. Stable public identifier for this destination. */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code name}. Human-readable name for the destination. */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code name}. */
        public Builder nameNull() {
            json.put("name", JSONObject.NULL);
            return this;
        }

        /** Sets {@code privacy_mode}. When true, request/response bodies are not forwarded to this destination — only metadata. */
        public Builder privacyMode(Boolean value) {
            Json.put(json, "privacy_mode", value);
            return this;
        }

        /** Sets {@code privacy_mode}. When true, request/response bodies are not forwarded to this destination — only metadata. */
        public Builder privacyMode(boolean value) {
            Json.put(json, "privacy_mode", value);
            return this;
        }

        /** Sets {@code regions}. Data regions this destination applies to. Requests served in a region only fan out to destinations that include that region. */
        public Builder regions(List<ObservabilityDataRegion> value) {
            Json.put(json, "regions", value);
            return this;
        }

        /** Sets {@code regions}. Data regions this destination applies to. Requests served in a region only fan out to destinations that include that region. */
        public Builder regions(ObservabilityDataRegion... values) {
            Json.put(json, "regions", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code regions}. Data regions this destination applies to. Requests served in a region only fan out to destinations that include that region. */
        public Builder regions(String... values) {
            Json.put(json, "regions", java.util.Arrays.stream(values).map(ObservabilityDataRegion::of).toList());
            return this;
        }

        /** Adds one entry to {@code regions}. Data regions this destination applies to. Requests served in a region only fan out to destinations that include that region. */
        public Builder addRegion(ObservabilityDataRegion value) {
            Json.add(json, "regions", value);
            return this;
        }

        /** Adds one entry to {@code regions}. Data regions this destination applies to. Requests served in a region only fan out to destinations that include that region. */
        public Builder addRegion(String value) {
            Json.add(json, "regions", ObservabilityDataRegion.of(value));
            return this;
        }

        /** Sets {@code sampling_rate}. Sampling rate for events sent to this destination, between 0.0001 and 1 (1 = 100%). */
        public Builder samplingRate(Double value) {
            Json.put(json, "sampling_rate", value);
            return this;
        }

        /** Sets {@code sampling_rate}. Sampling rate for events sent to this destination, between 0.0001 and 1 (1 = 100%). */
        public Builder samplingRate(double value) {
            Json.put(json, "sampling_rate", value);
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets {@code updated_at}. ISO timestamp of when the destination was last updated. */
        public Builder updatedAt(String value) {
            Json.put(json, "updated_at", value);
            return this;
        }

        /** Sets {@code workspace_id}. ID of the workspace this destination belongs to. */
        public Builder workspaceId(String value) {
            Json.put(json, "workspace_id", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ObservabilityOtelCollectorDestination build() {

            Json.require(json, "api_key_hashes");

            Json.require(json, "broadcast_generation_cost");

            Json.require(json, "broadcast_generation_cost_allocation");

            Json.require(json, "broadcast_generation_identity");

            Json.require(json, "broadcast_generation_request_context");

            Json.require(json, "config");

            Json.require(json, "created_at");

            Json.require(json, "enabled");

            Json.require(json, "filter_rules");

            Json.require(json, "id");

            Json.require(json, "name");

            Json.require(json, "privacy_mode");

            Json.require(json, "regions");

            Json.require(json, "sampling_rate");

            Json.require(json, "type");

            Json.require(json, "updated_at");

            Json.require(json, "workspace_id");

            return of(Json.copy(json));
        }
    }
}

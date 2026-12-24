package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Workspace metadata. Configuration fields are omitted without permission to view workspace settings.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class Workspace extends JsonValue {

    private Workspace(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static Workspace of(Object raw) {
        return raw == null ? null : new Workspace(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "created_at") && Json.has(raw, "created_by") && Json.has(raw, "default_guardrail_id") && Json.has(raw, "description") && Json.has(raw, "id") && Json.has(raw, "name") && Json.has(raw, "slug") && Json.has(raw, "updated_at") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code api_key_tag_policy}, {@code null} (a list or map: empty) when absent
     */
    public WorkspaceApiKeyTagPolicy apiKeyTagPolicy() {
        return get("api_key_tag_policy", WorkspaceApiKeyTagPolicy::of);
    }

    /**
     * ISO 8601 timestamp of when the workspace was created
     *
     * @return JSON field {@code created_at}, {@code null} (a list or map: empty) when absent
     */
    public String createdAt() {
        return get("created_at", Json::string);
    }

    /**
     * User ID of the workspace creator
     *
     * @return JSON field {@code created_by}, {@code null} (a list or map: empty) when absent
     */
    public String createdBy() {
        return get("created_by", Json::string);
    }

    /**
     * Deterministic ID derived from the workspace ID. The default guardrail is materialized when its configuration is first written.
     *
     * @return JSON field {@code default_guardrail_id}, {@code null} (a list or map: empty) when absent
     */
    public String defaultGuardrailId() {
        return get("default_guardrail_id", Json::string);
    }

    /**
     * Default image model for this workspace
     *
     * @return JSON field {@code default_image_model}, {@code null} (a list or map: empty) when absent
     */
    public String defaultImageModel() {
        return get("default_image_model", Json::string);
    }

    /**
     * Default provider sort preference (price, throughput, latency, exacto)
     *
     * @return JSON field {@code default_provider_sort}, {@code null} (a list or map: empty) when absent
     */
    public String defaultProviderSort() {
        return get("default_provider_sort", Json::string);
    }

    /**
     * Default text model for this workspace
     *
     * @return JSON field {@code default_text_model}, {@code null} (a list or map: empty) when absent
     */
    public String defaultTextModel() {
        return get("default_text_model", Json::string);
    }

    /**
     * Description of the workspace
     *
     * @return JSON field {@code description}, {@code null} (a list or map: empty) when absent
     */
    public String description() {
        return get("description", Json::string);
    }

    /**
     * OpenRouter server tools (e.g. openrouter:web_search) that requests in this workspace may not invoke. Null means no tools are disabled.
     *
     * @return JSON field {@code disabled_server_tools}, {@code null} (a list or map: empty) when absent
     */
    public List<String> disabledServerTools() {
        return getList("disabled_server_tools", Json.list(Json::string));
    }

    /**
     * Unique identifier for the workspace
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * Whether BYOK (bring-your-own-key) spend counts toward this workspace's budgets. Omitted without settings and budget visibility. Set it via the workspace budget endpoints.
     *
     * @return JSON field {@code include_byok_in_budgets}, {@code null} (a list or map: empty) when absent
     */
    public Boolean includeByokInBudgets() {
        return get("include_byok_in_budgets", Json::bool);
    }

    /**
     * API key IDs used to filter I/O logging. Null means all keys are logged. Omitted without access to workspace settings and API key identifiers.
     *
     * @return JSON field {@code io_logging_api_key_ids}, {@code null} (a list or map: empty) when absent
     */
    public List<Long> ioLoggingApiKeyIds() {
        return getList("io_logging_api_key_ids", Json.list(Json::integer));
    }

    /**
     * Sampling rate for I/O logging (0.0001-1). 1 means 100% of requests are logged.
     *
     * @return JSON field {@code io_logging_sampling_rate}, {@code null} (a list or map: empty) when absent
     */
    public Double ioLoggingSamplingRate() {
        return get("io_logging_sampling_rate", Json::number);
    }

    /**
     * Whether data discount logging is enabled for this workspace
     *
     * @return JSON field {@code is_data_discount_logging_enabled}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isDataDiscountLoggingEnabled() {
        return get("is_data_discount_logging_enabled", Json::bool);
    }

    /**
     * Whether broadcast is enabled for this workspace
     *
     * @return JSON field {@code is_observability_broadcast_enabled}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isObservabilityBroadcastEnabled() {
        return get("is_observability_broadcast_enabled", Json::bool);
    }

    /**
     * Whether private logging is enabled for this workspace
     *
     * @return JSON field {@code is_observability_io_logging_enabled}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isObservabilityIoLoggingEnabled() {
        return get("is_observability_io_logging_enabled", Json::bool);
    }

    /**
     * Name of the workspace
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     * Enterprise private beta. The API key (`hash` from `/api/v1/keys`) the workspace's shadow copies run as and bill to. Use a live key owned by this workspace, not by a member. Returned to API key readers with workspace settings access or organization-wide shadow rule and API key read access. `null` when unset or deleted.
     *
     * @return JSON field {@code shadow_api_key_hash}, {@code null} (a list or map: empty) when absent
     */
    public String shadowApiKeyHash() {
        return get("shadow_api_key_hash", Json::string);
    }

    /**
     * URL-friendly slug for the workspace
     *
     * @return JSON field {@code slug}, {@code null} (a list or map: empty) when absent
     */
    public String slug() {
        return get("slug", Json::string);
    }

    /**
     * ISO 8601 timestamp of when the workspace was last updated
     *
     * @return JSON field {@code updated_at}, {@code null} (a list or map: empty) when absent
     */
    public String updatedAt() {
        return get("updated_at", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code api_key_tag_policy}.  */
        public Builder apiKeyTagPolicy(WorkspaceApiKeyTagPolicy value) {
            Json.put(json, "api_key_tag_policy", value);
            return this;
        }

        /** Sets {@code api_key_tag_policy}.  */
        public Builder apiKeyTagPolicy(UnaryOperator<WorkspaceApiKeyTagPolicy.Builder> spec) {
            Json.put(json, "api_key_tag_policy", spec.apply(WorkspaceApiKeyTagPolicy.builder()).build());
            return this;
        }

        /** Sets {@code created_at}. ISO 8601 timestamp of when the workspace was created */
        public Builder createdAt(String value) {
            Json.put(json, "created_at", value);
            return this;
        }

        /** Sets {@code created_by}. User ID of the workspace creator */
        public Builder createdBy(String value) {
            Json.put(json, "created_by", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code created_by}. */
        public Builder createdByNull() {
            json.put("created_by", JSONObject.NULL);
            return this;
        }

        /** Sets {@code default_guardrail_id}. Deterministic ID derived from the workspace ID. The default guardrail is materialized when its configuration is first written. */
        public Builder defaultGuardrailId(String value) {
            Json.put(json, "default_guardrail_id", value);
            return this;
        }

        /** Sets {@code default_image_model}. Default image model for this workspace */
        public Builder defaultImageModel(String value) {
            Json.put(json, "default_image_model", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code default_image_model}. */
        public Builder defaultImageModelNull() {
            json.put("default_image_model", JSONObject.NULL);
            return this;
        }

        /** Sets {@code default_provider_sort}. Default provider sort preference (price, throughput, latency, exacto) */
        public Builder defaultProviderSort(String value) {
            Json.put(json, "default_provider_sort", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code default_provider_sort}. */
        public Builder defaultProviderSortNull() {
            json.put("default_provider_sort", JSONObject.NULL);
            return this;
        }

        /** Sets {@code default_text_model}. Default text model for this workspace */
        public Builder defaultTextModel(String value) {
            Json.put(json, "default_text_model", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code default_text_model}. */
        public Builder defaultTextModelNull() {
            json.put("default_text_model", JSONObject.NULL);
            return this;
        }

        /** Sets {@code description}. Description of the workspace */
        public Builder description(String value) {
            Json.put(json, "description", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code description}. */
        public Builder descriptionNull() {
            json.put("description", JSONObject.NULL);
            return this;
        }

        /** Sets {@code disabled_server_tools}. OpenRouter server tools (e.g. openrouter:web_search) that requests in this workspace may not invoke. Null means no tools are disabled. */
        public Builder disabledServerTools(List<String> value) {
            Json.put(json, "disabled_server_tools", value);
            return this;
        }

        /** Sets {@code disabled_server_tools}. OpenRouter server tools (e.g. openrouter:web_search) that requests in this workspace may not invoke. Null means no tools are disabled. */
        public Builder disabledServerTools(String... values) {
            Json.put(json, "disabled_server_tools", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code disabled_server_tools}. OpenRouter server tools (e.g. openrouter:web_search) that requests in this workspace may not invoke. Null means no tools are disabled. */
        public Builder addDisabledServerTool(String value) {
            Json.add(json, "disabled_server_tools", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code disabled_server_tools}. */
        public Builder disabledServerToolsNull() {
            json.put("disabled_server_tools", JSONObject.NULL);
            return this;
        }

        /** Sets {@code id}. Unique identifier for the workspace */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code include_byok_in_budgets}. Whether BYOK (bring-your-own-key) spend counts toward this workspace's budgets. Omitted without settings and budget visibility. Set it via the workspace budget endpoints. */
        public Builder includeByokInBudgets(Boolean value) {
            Json.put(json, "include_byok_in_budgets", value);
            return this;
        }

        /** Sets {@code include_byok_in_budgets}. Whether BYOK (bring-your-own-key) spend counts toward this workspace's budgets. Omitted without settings and budget visibility. Set it via the workspace budget endpoints. */
        public Builder includeByokInBudgets(boolean value) {
            Json.put(json, "include_byok_in_budgets", value);
            return this;
        }

        /** Sets {@code io_logging_api_key_ids}. API key IDs used to filter I/O logging. Null means all keys are logged. Omitted without access to workspace settings and API key identifiers. */
        public Builder ioLoggingApiKeyIds(List<Long> value) {
            Json.put(json, "io_logging_api_key_ids", value);
            return this;
        }

        /** Sets {@code io_logging_api_key_ids}. API key IDs used to filter I/O logging. Null means all keys are logged. Omitted without access to workspace settings and API key identifiers. */
        public Builder ioLoggingApiKeyIds(Long... values) {
            Json.put(json, "io_logging_api_key_ids", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code io_logging_api_key_ids}. API key IDs used to filter I/O logging. Null means all keys are logged. Omitted without access to workspace settings and API key identifiers. */
        public Builder addIoLoggingApiKeyId(Long value) {
            Json.add(json, "io_logging_api_key_ids", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code io_logging_api_key_ids}. */
        public Builder ioLoggingApiKeyIdsNull() {
            json.put("io_logging_api_key_ids", JSONObject.NULL);
            return this;
        }

        /** Sets {@code io_logging_sampling_rate}. Sampling rate for I/O logging (0.0001-1). 1 means 100% of requests are logged. */
        public Builder ioLoggingSamplingRate(Double value) {
            Json.put(json, "io_logging_sampling_rate", value);
            return this;
        }

        /** Sets {@code io_logging_sampling_rate}. Sampling rate for I/O logging (0.0001-1). 1 means 100% of requests are logged. */
        public Builder ioLoggingSamplingRate(double value) {
            Json.put(json, "io_logging_sampling_rate", value);
            return this;
        }

        /** Sets {@code is_data_discount_logging_enabled}. Whether data discount logging is enabled for this workspace */
        public Builder isDataDiscountLoggingEnabled(Boolean value) {
            Json.put(json, "is_data_discount_logging_enabled", value);
            return this;
        }

        /** Sets {@code is_data_discount_logging_enabled}. Whether data discount logging is enabled for this workspace */
        public Builder isDataDiscountLoggingEnabled(boolean value) {
            Json.put(json, "is_data_discount_logging_enabled", value);
            return this;
        }

        /** Sets {@code is_observability_broadcast_enabled}. Whether broadcast is enabled for this workspace */
        public Builder isObservabilityBroadcastEnabled(Boolean value) {
            Json.put(json, "is_observability_broadcast_enabled", value);
            return this;
        }

        /** Sets {@code is_observability_broadcast_enabled}. Whether broadcast is enabled for this workspace */
        public Builder isObservabilityBroadcastEnabled(boolean value) {
            Json.put(json, "is_observability_broadcast_enabled", value);
            return this;
        }

        /** Sets {@code is_observability_io_logging_enabled}. Whether private logging is enabled for this workspace */
        public Builder isObservabilityIoLoggingEnabled(Boolean value) {
            Json.put(json, "is_observability_io_logging_enabled", value);
            return this;
        }

        /** Sets {@code is_observability_io_logging_enabled}. Whether private logging is enabled for this workspace */
        public Builder isObservabilityIoLoggingEnabled(boolean value) {
            Json.put(json, "is_observability_io_logging_enabled", value);
            return this;
        }

        /** Sets {@code name}. Name of the workspace */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code shadow_api_key_hash}. Enterprise private beta. The API key (`hash` from `/api/v1/keys`) the workspace's shadow copies run as and bill to. Use a live key owned by this workspace, not by a member. Returned to API key readers with workspace settings access or organization-wide shadow rule and API key read access. `null` when unset or deleted. */
        public Builder shadowApiKeyHash(String value) {
            Json.put(json, "shadow_api_key_hash", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code shadow_api_key_hash}. */
        public Builder shadowApiKeyHashNull() {
            json.put("shadow_api_key_hash", JSONObject.NULL);
            return this;
        }

        /** Sets {@code slug}. URL-friendly slug for the workspace */
        public Builder slug(String value) {
            Json.put(json, "slug", value);
            return this;
        }

        /** Sets {@code updated_at}. ISO 8601 timestamp of when the workspace was last updated */
        public Builder updatedAt(String value) {
            Json.put(json, "updated_at", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code updated_at}. */
        public Builder updatedAtNull() {
            json.put("updated_at", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public Workspace build() {

            Json.require(json, "created_at");

            Json.require(json, "created_by");

            Json.require(json, "default_guardrail_id");

            Json.require(json, "description");

            Json.require(json, "id");

            Json.require(json, "name");

            Json.require(json, "slug");

            Json.require(json, "updated_at");

            return of(Json.copy(json));
        }
    }
}

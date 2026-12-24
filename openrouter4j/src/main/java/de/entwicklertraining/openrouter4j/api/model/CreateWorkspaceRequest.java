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
public final class CreateWorkspaceRequest extends JsonValue {

    private CreateWorkspaceRequest(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CreateWorkspaceRequest of(Object raw) {
        return raw == null ? null : new CreateWorkspaceRequest(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "name") && Json.has(raw, "slug") && raw != null;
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
     * OpenRouter server tools that requests in this workspace may not invoke. Requests naming a disabled tool are rejected with 403. An empty array or null clears the list.
     *
     * @return JSON field {@code disabled_server_tools}, {@code null} (a list or map: empty) when absent
     */
    public List<String> disabledServerTools() {
        return getList("disabled_server_tools", Json.list(Json::string));
    }

    /**
     * Optional array of API key IDs to filter I/O logging. Read-only for management keys: any value other than the default returns 403. Change it in the OpenRouter dashboard.
     *
     * @return JSON field {@code io_logging_api_key_ids}, {@code null} (a list or map: empty) when absent
     */
    public List<Long> ioLoggingApiKeyIds() {
        return getList("io_logging_api_key_ids", Json.list(Json::integer));
    }

    /**
     * Sampling rate for I/O logging (0.0001-1). Read-only for management keys: any value other than the default returns 403. Change it in the OpenRouter dashboard.
     *
     * @return JSON field {@code io_logging_sampling_rate}, {@code null} (a list or map: empty) when absent
     */
    public Double ioLoggingSamplingRate() {
        return get("io_logging_sampling_rate", Json::number);
    }

    /**
     * Whether data discount logging is enabled. Read-only for management keys: any value other than the default returns 403. Change it in the OpenRouter dashboard.
     *
     * @return JSON field {@code is_data_discount_logging_enabled}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isDataDiscountLoggingEnabled() {
        return get("is_data_discount_logging_enabled", Json::bool);
    }

    /**
     * Whether broadcast is enabled
     *
     * @return JSON field {@code is_observability_broadcast_enabled}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isObservabilityBroadcastEnabled() {
        return get("is_observability_broadcast_enabled", Json::bool);
    }

    /**
     * Whether private logging is enabled. Read-only for management keys: any value other than the default returns 403. Change it in the OpenRouter dashboard.
     *
     * @return JSON field {@code is_observability_io_logging_enabled}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isObservabilityIoLoggingEnabled() {
        return get("is_observability_io_logging_enabled", Json::bool);
    }

    /**
     * Name for the new workspace
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     * URL-friendly slug (lowercase alphanumeric segments separated by single hyphens, no leading/trailing hyphens)
     *
     * @return JSON field {@code slug}, {@code null} (a list or map: empty) when absent
     */
    public String slug() {
        return get("slug", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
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

        /** Sets {@code disabled_server_tools}. OpenRouter server tools that requests in this workspace may not invoke. Requests naming a disabled tool are rejected with 403. An empty array or null clears the list. */
        public Builder disabledServerTools(List<String> value) {
            Json.put(json, "disabled_server_tools", value);
            return this;
        }

        /** Sets {@code disabled_server_tools}. OpenRouter server tools that requests in this workspace may not invoke. Requests naming a disabled tool are rejected with 403. An empty array or null clears the list. */
        public Builder disabledServerTools(String... values) {
            Json.put(json, "disabled_server_tools", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code disabled_server_tools}. OpenRouter server tools that requests in this workspace may not invoke. Requests naming a disabled tool are rejected with 403. An empty array or null clears the list. */
        public Builder addDisabledServerTool(String value) {
            Json.add(json, "disabled_server_tools", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code disabled_server_tools}. */
        public Builder disabledServerToolsNull() {
            json.put("disabled_server_tools", JSONObject.NULL);
            return this;
        }

        /** Sets {@code io_logging_api_key_ids}. Optional array of API key IDs to filter I/O logging. Read-only for management keys: any value other than the default returns 403. Change it in the OpenRouter dashboard. */
        public Builder ioLoggingApiKeyIds(List<Long> value) {
            Json.put(json, "io_logging_api_key_ids", value);
            return this;
        }

        /** Sets {@code io_logging_api_key_ids}. Optional array of API key IDs to filter I/O logging. Read-only for management keys: any value other than the default returns 403. Change it in the OpenRouter dashboard. */
        public Builder ioLoggingApiKeyIds(Long... values) {
            Json.put(json, "io_logging_api_key_ids", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code io_logging_api_key_ids}. Optional array of API key IDs to filter I/O logging. Read-only for management keys: any value other than the default returns 403. Change it in the OpenRouter dashboard. */
        public Builder addIoLoggingApiKeyId(Long value) {
            Json.add(json, "io_logging_api_key_ids", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code io_logging_api_key_ids}. */
        public Builder ioLoggingApiKeyIdsNull() {
            json.put("io_logging_api_key_ids", JSONObject.NULL);
            return this;
        }

        /** Sets {@code io_logging_sampling_rate}. Sampling rate for I/O logging (0.0001-1). Read-only for management keys: any value other than the default returns 403. Change it in the OpenRouter dashboard. */
        public Builder ioLoggingSamplingRate(Double value) {
            Json.put(json, "io_logging_sampling_rate", value);
            return this;
        }

        /** Sets {@code io_logging_sampling_rate}. Sampling rate for I/O logging (0.0001-1). Read-only for management keys: any value other than the default returns 403. Change it in the OpenRouter dashboard. */
        public Builder ioLoggingSamplingRate(double value) {
            Json.put(json, "io_logging_sampling_rate", value);
            return this;
        }

        /** Sets {@code is_data_discount_logging_enabled}. Whether data discount logging is enabled. Read-only for management keys: any value other than the default returns 403. Change it in the OpenRouter dashboard. */
        public Builder isDataDiscountLoggingEnabled(Boolean value) {
            Json.put(json, "is_data_discount_logging_enabled", value);
            return this;
        }

        /** Sets {@code is_data_discount_logging_enabled}. Whether data discount logging is enabled. Read-only for management keys: any value other than the default returns 403. Change it in the OpenRouter dashboard. */
        public Builder isDataDiscountLoggingEnabled(boolean value) {
            Json.put(json, "is_data_discount_logging_enabled", value);
            return this;
        }

        /** Sets {@code is_observability_broadcast_enabled}. Whether broadcast is enabled */
        public Builder isObservabilityBroadcastEnabled(Boolean value) {
            Json.put(json, "is_observability_broadcast_enabled", value);
            return this;
        }

        /** Sets {@code is_observability_broadcast_enabled}. Whether broadcast is enabled */
        public Builder isObservabilityBroadcastEnabled(boolean value) {
            Json.put(json, "is_observability_broadcast_enabled", value);
            return this;
        }

        /** Sets {@code is_observability_io_logging_enabled}. Whether private logging is enabled. Read-only for management keys: any value other than the default returns 403. Change it in the OpenRouter dashboard. */
        public Builder isObservabilityIoLoggingEnabled(Boolean value) {
            Json.put(json, "is_observability_io_logging_enabled", value);
            return this;
        }

        /** Sets {@code is_observability_io_logging_enabled}. Whether private logging is enabled. Read-only for management keys: any value other than the default returns 403. Change it in the OpenRouter dashboard. */
        public Builder isObservabilityIoLoggingEnabled(boolean value) {
            Json.put(json, "is_observability_io_logging_enabled", value);
            return this;
        }

        /** Sets {@code name}. Name for the new workspace */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code slug}. URL-friendly slug (lowercase alphanumeric segments separated by single hyphens, no leading/trailing hyphens) */
        public Builder slug(String value) {
            Json.put(json, "slug", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public CreateWorkspaceRequest build() {

            Json.require(json, "name");

            Json.require(json, "slug");

            return of(Json.copy(json));
        }
    }
}

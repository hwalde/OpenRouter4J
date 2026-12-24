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
 * Create a workspace: {@code POST /workspaces}
 *
 * <p>Create a new workspace for the authenticated user. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateWorkspaceRequest extends OpenRouterRequest<CreateWorkspaceResponse> {

    private final String url;
    private final String body;

    private CreateWorkspaceRequest(Builder b) {
        super(b);
        this.url = "/workspaces" + b.query;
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
    public CreateWorkspaceResponse createResponse(String responseBody) {
        return new CreateWorkspaceResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, CreateWorkspaceRequest> {

        private final OpenRouterClient client;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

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
        public CreateWorkspaceRequest build() {
            if (whole == null) {

                Json.require(json, "name");

                Json.require(json, "slug");

            }

            return new CreateWorkspaceRequest(this);
        }

        @Override
        public CreateWorkspaceResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public CreateWorkspaceResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public CreateWorkspaceResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}

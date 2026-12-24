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
 * Update a workspace: {@code PATCH /workspaces/{id}}
 *
 * <p>Update an existing workspace by ID or slug. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UpdateWorkspaceRequest extends OpenRouterRequest<UpdateWorkspaceResponse> {

    private final String url;
    private final String body;

    private UpdateWorkspaceRequest(Builder b) {
        super(b);
        this.url = "/workspaces/" + Json.segment(b.id) + b.query;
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
    public UpdateWorkspaceResponse createResponse(String responseBody) {
        return new UpdateWorkspaceResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String id) {
        return new Builder(client, id);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, UpdateWorkspaceRequest> {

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

        /** Sets {@code api_key_tag_policy}. This workspace's rules for the tags on API keys. The organization's rules apply on top. Replaced as a whole: send every field. A policy that members could not meet together with the organization's returns 400. */
        public Builder apiKeyTagPolicy(ApiKeyTagPolicyRequest value) {
            Json.put(json, "api_key_tag_policy", value);
            return this;
        }

        /** Sets {@code api_key_tag_policy}. This workspace's rules for the tags on API keys. The organization's rules apply on top. Replaced as a whole: send every field. A policy that members could not meet together with the organization's returns 400. */
        public Builder apiKeyTagPolicy(UnaryOperator<ApiKeyTagPolicyRequest.Builder> spec) {
            Json.put(json, "api_key_tag_policy", spec.apply(ApiKeyTagPolicyRequest.builder()).build());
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

        /** Sets {@code description}. New description for the workspace */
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

        /** Sets {@code io_logging_api_key_ids}. Optional array of API key IDs to filter I/O logging. Read-only for management keys: any value other than the stored one returns 403. Change it in the OpenRouter dashboard. */
        public Builder ioLoggingApiKeyIds(List<Long> value) {
            Json.put(json, "io_logging_api_key_ids", value);
            return this;
        }

        /** Sets {@code io_logging_api_key_ids}. Optional array of API key IDs to filter I/O logging. Read-only for management keys: any value other than the stored one returns 403. Change it in the OpenRouter dashboard. */
        public Builder ioLoggingApiKeyIds(Long... values) {
            Json.put(json, "io_logging_api_key_ids", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code io_logging_api_key_ids}. Optional array of API key IDs to filter I/O logging. Read-only for management keys: any value other than the stored one returns 403. Change it in the OpenRouter dashboard. */
        public Builder addIoLoggingApiKeyId(Long value) {
            Json.add(json, "io_logging_api_key_ids", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code io_logging_api_key_ids}. */
        public Builder ioLoggingApiKeyIdsNull() {
            json.put("io_logging_api_key_ids", JSONObject.NULL);
            return this;
        }

        /** Sets {@code io_logging_sampling_rate}. Sampling rate for I/O logging (0.0001-1). Read-only for management keys: any value other than the stored one returns 403. Change it in the OpenRouter dashboard. */
        public Builder ioLoggingSamplingRate(Double value) {
            Json.put(json, "io_logging_sampling_rate", value);
            return this;
        }

        /** Sets {@code io_logging_sampling_rate}. Sampling rate for I/O logging (0.0001-1). Read-only for management keys: any value other than the stored one returns 403. Change it in the OpenRouter dashboard. */
        public Builder ioLoggingSamplingRate(double value) {
            Json.put(json, "io_logging_sampling_rate", value);
            return this;
        }

        /** Sets {@code is_data_discount_logging_enabled}. Whether data discount logging is enabled. Read-only for management keys: any value other than the stored one returns 403. Change it in the OpenRouter dashboard. */
        public Builder isDataDiscountLoggingEnabled(Boolean value) {
            Json.put(json, "is_data_discount_logging_enabled", value);
            return this;
        }

        /** Sets {@code is_data_discount_logging_enabled}. Whether data discount logging is enabled. Read-only for management keys: any value other than the stored one returns 403. Change it in the OpenRouter dashboard. */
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

        /** Sets {@code is_observability_io_logging_enabled}. Whether private logging is enabled. Read-only for management keys: any value other than the stored one returns 403. Change it in the OpenRouter dashboard. */
        public Builder isObservabilityIoLoggingEnabled(Boolean value) {
            Json.put(json, "is_observability_io_logging_enabled", value);
            return this;
        }

        /** Sets {@code is_observability_io_logging_enabled}. Whether private logging is enabled. Read-only for management keys: any value other than the stored one returns 403. Change it in the OpenRouter dashboard. */
        public Builder isObservabilityIoLoggingEnabled(boolean value) {
            Json.put(json, "is_observability_io_logging_enabled", value);
            return this;
        }

        /** Sets {@code name}. New name for the workspace */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code shadow_api_key_hash}. Enterprise private beta. The API key (`hash` from `/api/v1/keys`) the workspace's shadow copies run as and bill to. Use a live key owned by this workspace, not by a member. Returned to API key readers with workspace settings access or organization-wide shadow rule and API key read access. `null` when unset or deleted. Omit to keep it; `null` clears it. Changing it needs a management key granted `shadow_rules:write`. Setting one is refused in a workspace whose mode removes shadow traffic, such as HIPAA. */
        public Builder shadowApiKeyHash(String value) {
            Json.put(json, "shadow_api_key_hash", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code shadow_api_key_hash}. */
        public Builder shadowApiKeyHashNull() {
            json.put("shadow_api_key_hash", JSONObject.NULL);
            return this;
        }

        /** Sets {@code slug}. New URL-friendly slug (lowercase alphanumeric segments separated by single hyphens, no leading/trailing hyphens) */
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
        public UpdateWorkspaceRequest build() {
            if (whole == null) {

            }

            return new UpdateWorkspaceRequest(this);
        }

        @Override
        public UpdateWorkspaceResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public UpdateWorkspaceResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public UpdateWorkspaceResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}

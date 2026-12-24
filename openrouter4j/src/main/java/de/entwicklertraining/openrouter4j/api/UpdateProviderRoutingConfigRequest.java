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
 * Create or update a workspace provider routing configuration: {@code PATCH /routing/provider-configs/{workspace_id}}
 *
 * <p>Create or partially update the routing configuration for a workspace. Omitted fields keep their current value, and null clears a section. At least one section (default, models, or request_overrides) must remain, or the request returns 400. Use DELETE to delete the whole configuration where allowed. Send updated_at from a prior read to enforce optimistic concurrency. Enterprise private beta feature. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UpdateProviderRoutingConfigRequest extends OpenRouterRequest<UpdateProviderRoutingConfigResponse> {

    private final String url;
    private final String body;

    private UpdateProviderRoutingConfigRequest(Builder b) {
        super(b);
        this.url = "/routing/provider-configs/" + Json.segment(b.workspaceId) + b.query;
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
    public UpdateProviderRoutingConfigResponse createResponse(String responseBody) {
        return new UpdateProviderRoutingConfigResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String workspaceId) {
        return new Builder(client, workspaceId);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, UpdateProviderRoutingConfigRequest> {

        private final OpenRouterClient client;
        private final String workspaceId;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String workspaceId) {
            super(client);
            this.client = client;
            this.workspaceId = workspaceId;

        }

        /** Sets {@code default}. Ordered default provider list and optional traffic splits. Each list holds at most 8 routes (counting every split member), and split shares must total 100. Omit to keep the current value. Send null to clear. */
        public Builder default_(List<UpdateProviderRoutingConfigRequestDefaultItem> value) {
            Json.put(json, "default", value);
            return this;
        }

        /** Sets {@code default}. Ordered default provider list and optional traffic splits. Each list holds at most 8 routes (counting every split member), and split shares must total 100. Omit to keep the current value. Send null to clear. */
        public Builder default_(UpdateProviderRoutingConfigRequestDefaultItem... values) {
            Json.put(json, "default", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code default}. Ordered default provider list and optional traffic splits. Each list holds at most 8 routes (counting every split member), and split shares must total 100. Omit to keep the current value. Send null to clear. */
        public Builder addDefault_(UpdateProviderRoutingConfigRequestDefaultItem value) {
            Json.add(json, "default", value);
            return this;
        }

        /** Adds one entry to {@code default}. Ordered default provider list and optional traffic splits. Each list holds at most 8 routes (counting every split member), and split shares must total 100. Omit to keep the current value. Send null to clear. */
        public Builder addDefault_(UpdateProviderRoutingConfigRequestDefaultItemWithProvider value) {
            Json.add(json, "default", UpdateProviderRoutingConfigRequestDefaultItem.of(value));
            return this;
        }

        /** Adds one entry to {@code default}. Ordered default provider list and optional traffic splits. Each list holds at most 8 routes (counting every split member), and split shares must total 100. Omit to keep the current value. Send null to clear. */
        public Builder addDefault_(UpdateProviderRoutingConfigRequestDefaultItemWithSplit value) {
            Json.add(json, "default", UpdateProviderRoutingConfigRequestDefaultItem.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code default}. */
        public Builder default_Null() {
            json.put("default", JSONObject.NULL);
            return this;
        }

        /** Sets {@code models}. Per-model provider lists keyed by model permaslug. Each list holds at most 8 routes (counting every split member), and split shares must total 100. Replaces the entire models map when sent. Omit to keep the current value. Send null to clear all per-model lists. */
        public Builder models(Map<String, List<UpdateProviderRoutingConfigRequestModelsValueItem>> value) {
            Json.put(json, "models", value);
            return this;
        }

        /** Adds one entry to {@code models}. Per-model provider lists keyed by model permaslug. Each list holds at most 8 routes (counting every split member), and split shares must total 100. Replaces the entire models map when sent. Omit to keep the current value. Send null to clear all per-model lists. */
        public Builder addModel(String key, List<UpdateProviderRoutingConfigRequestModelsValueItem> value) {
            Json.entry(json, "models", key, value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code models}. */
        public Builder modelsNull() {
            json.put("models", JSONObject.NULL);
            return this;
        }

        /** Sets {@code request_overrides}.  */
        public Builder requestOverrides(UpdateProviderRoutingConfigRequestRequestOverrides value) {
            Json.put(json, "request_overrides", value);
            return this;
        }

        /** Sets {@code request_overrides}.  */
        public Builder requestOverrides(UnaryOperator<UpdateProviderRoutingConfigRequestRequestOverrides.Builder> spec) {
            Json.put(json, "request_overrides", spec.apply(UpdateProviderRoutingConfigRequestRequestOverrides.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code request_overrides}. */
        public Builder requestOverridesNull() {
            json.put("request_overrides", JSONObject.NULL);
            return this;
        }

        /** Sets {@code updated_at}. Optional concurrency timestamp from a prior read. When sent, the update returns 409 Conflict if the stored configuration changed. */
        public Builder updatedAt(String value) {
            Json.put(json, "updated_at", value);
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
        public UpdateProviderRoutingConfigRequest build() {
            if (whole == null) {

            }

            return new UpdateProviderRoutingConfigRequest(this);
        }

        @Override
        public UpdateProviderRoutingConfigResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public UpdateProviderRoutingConfigResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public UpdateProviderRoutingConfigResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}

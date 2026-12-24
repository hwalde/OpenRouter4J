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
 * Update an API key: {@code PATCH /keys/{hash}}
 *
 * <p>Update an existing API key. Authenticate with a [management key](/docs/guides/overview/auth/management-api-keys).
     *
     * Set `workspace_id` to move the key to another workspace.
     *
     * &lt;Warning&gt;
     * The request body accepts only the fields listed below, and unrecognized fields are ignored. If the body contains none of the accepted fields, the request fails with `400` and the message `No update fields provided`.
     * &lt;/Warning&gt;
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UpdateKeysRequest extends OpenRouterRequest<UpdateKeysResponse> {

    private final String url;
    private final String body;

    private UpdateKeysRequest(Builder b) {
        super(b);
        this.url = "/keys/" + Json.segment(b.hash) + b.query;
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
    public UpdateKeysResponse createResponse(String responseBody) {
        return new UpdateKeysResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String hash) {
        return new Builder(client, hash);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, UpdateKeysRequest> {

        private final OpenRouterClient client;
        private final String hash;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String hash) {
            super(client);
            this.client = client;
            this.hash = hash;

        }

        /** Sets {@code disabled}. Whether to disable the API key */
        public Builder disabled(Boolean value) {
            Json.put(json, "disabled", value);
            return this;
        }

        /** Sets {@code disabled}. Whether to disable the API key */
        public Builder disabled(boolean value) {
            Json.put(json, "disabled", value);
            return this;
        }

        /** Sets {@code include_byok_in_limit}. Whether external BYOK usage counts toward this key's limit. When false, only credit usage is checked against `limit`. */
        public Builder includeByokInLimit(Boolean value) {
            Json.put(json, "include_byok_in_limit", value);
            return this;
        }

        /** Sets {@code include_byok_in_limit}. Whether external BYOK usage counts toward this key's limit. When false, only credit usage is checked against `limit`. */
        public Builder includeByokInLimit(boolean value) {
            Json.put(json, "include_byok_in_limit", value);
            return this;
        }

        /** Sets {@code limit}. New spending limit for the API key in USD. Must be 0, or at least 0.000001 and less than 1000000. */
        public Builder limit(Double value) {
            Json.put(json, "limit", value);
            return this;
        }

        /** Sets {@code limit}. New spending limit for the API key in USD. Must be 0, or at least 0.000001 and less than 1000000. */
        public Builder limit(double value) {
            Json.put(json, "limit", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code limit}. */
        public Builder limitNull() {
            json.put("limit", JSONObject.NULL);
            return this;
        }

        /** Sets {@code limit_reset}. New limit reset type for the API key (daily, weekly, monthly, or null for no reset). Resets happen automatically at midnight UTC, and weeks are Monday through Sunday. */
        public Builder limitReset(String value) {
            Json.put(json, "limit_reset", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code limit_reset}. */
        public Builder limitResetNull() {
            json.put("limit_reset", JSONObject.NULL);
            return this;
        }

        /** Sets {@code name}. New name for the API key */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code tags}. Replace the API key's tags with this set (at most 5). Send an empty array to remove all tags. */
        public Builder tags(List<UpdateKeysBodyTagsItem> value) {
            Json.put(json, "tags", value);
            return this;
        }

        /** Sets {@code tags}. Replace the API key's tags with this set (at most 5). Send an empty array to remove all tags. */
        public Builder tags(UpdateKeysBodyTagsItem... values) {
            Json.put(json, "tags", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code tags}. Replace the API key's tags with this set (at most 5). Send an empty array to remove all tags. */
        public Builder addTag(UpdateKeysBodyTagsItem value) {
            Json.add(json, "tags", value);
            return this;
        }

        /** Adds one entry to {@code tags}. Replace the API key's tags with this set (at most 5). Send an empty array to remove all tags. */
        public Builder addTag(UnaryOperator<UpdateKeysBodyTagsItem.Builder> spec) {
            Json.add(json, "tags", spec.apply(UpdateKeysBodyTagsItem.builder()).build());
            return this;
        }

        /** Sets {@code workspace_id}. Move the API key to this workspace. The key keeps its value; guardrail selections move with it, except direct guardrail assignments owned by the key's current workspace, which are removed along with the selections derived from them, while other workspace-scoped settings (presets, BYOK keys, broadcast destinations, routing rules) do not. Sending the key's current workspace is a no-op. */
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
        public UpdateKeysRequest build() {
            if (whole == null) {

            }

            return new UpdateKeysRequest(this);
        }

        @Override
        public UpdateKeysResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public UpdateKeysResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public UpdateKeysResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}

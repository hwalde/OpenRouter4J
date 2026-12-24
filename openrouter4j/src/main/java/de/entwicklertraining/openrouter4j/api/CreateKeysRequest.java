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
 * Create a new API key: {@code POST /keys}
 *
 * <p>Create a new API key in the workspace given by `workspace_id`. For an organization, omit `creator_user_id` or set it to null to create a workspace-owned key that no individual member owns, or set it to a member's user ID to create a key owned by that member. The plaintext `key` is returned only in this response. Treat it as a write-only, sensitive value; it cannot be retrieved later. Authenticate with a [management key](/docs/guides/overview/auth/management-api-keys). The optional `external` object associates the key with a partner-defined user and lookup key.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateKeysRequest extends OpenRouterRequest<CreateKeysResponse> {

    private final String url;
    private final String body;

    private CreateKeysRequest(Builder b) {
        super(b);
        this.url = "/keys" + b.query;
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
    public CreateKeysResponse createResponse(String responseBody) {
        return new CreateKeysResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, CreateKeysRequest> {

        private final OpenRouterClient client;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

        }

        /** Sets {@code creator_user_id}. Optional user ID of the organization member who owns the key. Omit it or set it to null to create a workspace-owned key that belongs to the workspace instead of a member. The member must belong to the organization, and a workspace-scoped management key may only name a member of its own workspace. */
        public Builder creatorUserId(String value) {
            Json.put(json, "creator_user_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code creator_user_id}. */
        public Builder creatorUserIdNull() {
            json.put("creator_user_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code expires_at}. Optional ISO 8601 UTC expiration timestamp. Must include seconds (YYYY-MM-DDTHH:MM:SSZ; fractional seconds allowed); minute-precision timestamps are rejected. */
        public Builder expiresAt(String value) {
            Json.put(json, "expires_at", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code expires_at}. */
        public Builder expiresAtNull() {
            json.put("expires_at", JSONObject.NULL);
            return this;
        }

        /** Sets {@code external}.  */
        public Builder external(CreateKeysBodyExternal value) {
            Json.put(json, "external", value);
            return this;
        }

        /** Sets {@code external}.  */
        public Builder external(UnaryOperator<CreateKeysBodyExternal.Builder> spec) {
            Json.put(json, "external", spec.apply(CreateKeysBodyExternal.builder()).build());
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

        /** Sets {@code limit}. Optional spending limit for the API key in USD. Must be 0, or at least 0.000001 and less than 1000000. */
        public Builder limit(Double value) {
            Json.put(json, "limit", value);
            return this;
        }

        /** Sets {@code limit}. Optional spending limit for the API key in USD. Must be 0, or at least 0.000001 and less than 1000000. */
        public Builder limit(double value) {
            Json.put(json, "limit", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code limit}. */
        public Builder limitNull() {
            json.put("limit", JSONObject.NULL);
            return this;
        }

        /** Sets {@code limit_reset}. Type of limit reset for the API key (daily, weekly, monthly, or null for no reset). Resets happen automatically at midnight UTC, and weeks are Monday through Sunday. */
        public Builder limitReset(String value) {
            Json.put(json, "limit_reset", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code limit_reset}. */
        public Builder limitResetNull() {
            json.put("limit_reset", JSONObject.NULL);
            return this;
        }

        /** Sets {@code name}. Name for the new API key */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code tags}. Custom key-value tags for the API key (at most 5, each tag key at most once). Keys are 1-32 characters of letters, numbers, spaces and - _ . /; the optional value is 1-64 characters and may also contain ':'. Matching is case-insensitive. Your plan limits how many distinct tag keys your account uses and how many distinct values each key has. */
        public Builder tags(List<CreateKeysBodyTagsItem> value) {
            Json.put(json, "tags", value);
            return this;
        }

        /** Sets {@code tags}. Custom key-value tags for the API key (at most 5, each tag key at most once). Keys are 1-32 characters of letters, numbers, spaces and - _ . /; the optional value is 1-64 characters and may also contain ':'. Matching is case-insensitive. Your plan limits how many distinct tag keys your account uses and how many distinct values each key has. */
        public Builder tags(CreateKeysBodyTagsItem... values) {
            Json.put(json, "tags", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code tags}. Custom key-value tags for the API key (at most 5, each tag key at most once). Keys are 1-32 characters of letters, numbers, spaces and - _ . /; the optional value is 1-64 characters and may also contain ':'. Matching is case-insensitive. Your plan limits how many distinct tag keys your account uses and how many distinct values each key has. */
        public Builder addTag(CreateKeysBodyTagsItem value) {
            Json.add(json, "tags", value);
            return this;
        }

        /** Adds one entry to {@code tags}. Custom key-value tags for the API key (at most 5, each tag key at most once). Keys are 1-32 characters of letters, numbers, spaces and - _ . /; the optional value is 1-64 characters and may also contain ':'. Matching is case-insensitive. Your plan limits how many distinct tag keys your account uses and how many distinct values each key has. */
        public Builder addTag(UnaryOperator<CreateKeysBodyTagsItem.Builder> spec) {
            Json.add(json, "tags", spec.apply(CreateKeysBodyTagsItem.builder()).build());
            return this;
        }

        /** Sets {@code workspace_id}. The workspace to create the API key in. Defaults to the default workspace for an organization-scoped management key, or to the management key's own workspace for a workspace-scoped one, which cannot create keys elsewhere. */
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
        public CreateKeysRequest build() {
            if (whole == null) {

                Json.require(json, "name");

            }

            return new CreateKeysRequest(this);
        }

        @Override
        public CreateKeysResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public CreateKeysResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public CreateKeysResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}

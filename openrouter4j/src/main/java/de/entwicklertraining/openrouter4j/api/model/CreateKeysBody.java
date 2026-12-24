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
public final class CreateKeysBody extends JsonValue {

    private CreateKeysBody(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CreateKeysBody of(Object raw) {
        return raw == null ? null : new CreateKeysBody(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "name") && raw != null;
    }

    /**
     * Optional user ID of the organization member who owns the key. Omit it or set it to null to create a workspace-owned key that belongs to the workspace instead of a member. The member must belong to the organization, and a workspace-scoped management key may only name a member of its own workspace.
     *
     * @return JSON field {@code creator_user_id}, {@code null} (a list or map: empty) when absent
     */
    public String creatorUserId() {
        return get("creator_user_id", Json::string);
    }

    /**
     * Optional ISO 8601 UTC expiration timestamp. Must include seconds (YYYY-MM-DDTHH:MM:SSZ; fractional seconds allowed); minute-precision timestamps are rejected.
     *
     * @return JSON field {@code expires_at}, {@code null} (a list or map: empty) when absent
     */
    public String expiresAt() {
        return get("expires_at", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code external}, {@code null} (a list or map: empty) when absent
     */
    public CreateKeysBodyExternal external() {
        return get("external", CreateKeysBodyExternal::of);
    }

    /**
     * Whether external BYOK usage counts toward this key's limit. When false, only credit usage is checked against `limit`.
     *
     * @return JSON field {@code include_byok_in_limit}, {@code null} (a list or map: empty) when absent
     */
    public Boolean includeByokInLimit() {
        return get("include_byok_in_limit", Json::bool);
    }

    /**
     * Optional spending limit for the API key in USD. Must be 0, or at least 0.000001 and less than 1000000.
     *
     * @return JSON field {@code limit}, {@code null} (a list or map: empty) when absent
     */
    public Double limit() {
        return get("limit", Json::number);
    }

    /**
     * Type of limit reset for the API key (daily, weekly, monthly, or null for no reset). Resets happen automatically at midnight UTC, and weeks are Monday through Sunday.
     *
     * @return JSON field {@code limit_reset}, {@code null} (a list or map: empty) when absent
     */
    public String limitReset() {
        return get("limit_reset", Json::string);
    }

    /**
     * Name for the new API key
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     * Custom key-value tags for the API key (at most 5, each tag key at most once). Keys are 1-32 characters of letters, numbers, spaces and - _ . /; the optional value is 1-64 characters and may also contain ':'. Matching is case-insensitive. Your plan limits how many distinct tag keys your account uses and how many distinct values each key has.
     *
     * @return JSON field {@code tags}, {@code null} (a list or map: empty) when absent
     */
    public List<CreateKeysBodyTagsItem> tags() {
        return getList("tags", Json.list(CreateKeysBodyTagsItem::of));
    }

    /**
     * The workspace to create the API key in. Defaults to the default workspace for an organization-scoped management key, or to the management key's own workspace for a workspace-scoped one, which cannot create keys elsewhere.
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

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public CreateKeysBody build() {

            Json.require(json, "name");

            return of(Json.copy(json));
        }
    }
}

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
public final class UpdateKeysBody extends JsonValue {

    private UpdateKeysBody(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static UpdateKeysBody of(Object raw) {
        return raw == null ? null : new UpdateKeysBody(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Whether to disable the API key
     *
     * @return JSON field {@code disabled}, {@code null} (a list or map: empty) when absent
     */
    public Boolean disabled() {
        return get("disabled", Json::bool);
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
     * New spending limit for the API key in USD. Must be 0, or at least 0.000001 and less than 1000000.
     *
     * @return JSON field {@code limit}, {@code null} (a list or map: empty) when absent
     */
    public Double limit() {
        return get("limit", Json::number);
    }

    /**
     * New limit reset type for the API key (daily, weekly, monthly, or null for no reset). Resets happen automatically at midnight UTC, and weeks are Monday through Sunday.
     *
     * @return JSON field {@code limit_reset}, {@code null} (a list or map: empty) when absent
     */
    public String limitReset() {
        return get("limit_reset", Json::string);
    }

    /**
     * New name for the API key
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     * Replace the API key's tags with this set (at most 5). Send an empty array to remove all tags.
     *
     * @return JSON field {@code tags}, {@code null} (a list or map: empty) when absent
     */
    public List<UpdateKeysBodyTagsItem> tags() {
        return getList("tags", Json.list(UpdateKeysBodyTagsItem::of));
    }

    /**
     * Move the API key to this workspace. The key keeps its value; guardrail selections move with it, except direct guardrail assignments owned by the key's current workspace, which are removed along with the selections derived from them, while other workspace-scoped settings (presets, BYOK keys, broadcast destinations, routing rules) do not. Sending the key's current workspace is a no-op.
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

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public UpdateKeysBody build() {

            return of(Json.copy(json));
        }
    }
}

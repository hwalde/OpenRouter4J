package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * This workspace's rules for the tags on API keys. Returned by `GET` and `PATCH` on a single workspace, with permission to view workspace settings.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class WorkspaceApiKeyTagPolicy extends JsonValue {

    private WorkspaceApiKeyTagPolicy(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static WorkspaceApiKeyTagPolicy of(Object raw) {
        return raw == null ? null : new WorkspaceApiKeyTagPolicy(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "effective_required_tag_keys") && Json.has(raw, "is_admin_defined_keys_only") && Json.has(raw, "is_tags_required_on_new_keys") && Json.has(raw, "required_tag_keys") && raw != null;
    }

    /**
     * Read-only. The tag keys new API keys in this workspace must carry: the organization's required keys plus this workspace's, for each policy that requires tags.
     *
     * @return JSON field {@code effective_required_tag_keys}, {@code null} (a list or map: empty) when absent
     */
    public List<String> effectiveRequiredTagKeys() {
        return getList("effective_required_tag_keys", Json.list(Json::string));
    }

    /**
     * When true, members may tag API keys only with tag keys that already exist: those defined in `/api/v1/api-key-tags` and those already set on one of the organization's API keys.
     *
     * @return JSON field {@code is_admin_defined_keys_only}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isAdminDefinedKeysOnly() {
        return get("is_admin_defined_keys_only", Json::bool);
    }

    /**
     * When true, every new API key must carry at least one tag, plus each key in `required_tag_keys`.
     *
     * @return JSON field {@code is_tags_required_on_new_keys}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isTagsRequiredOnNewKeys() {
        return get("is_tags_required_on_new_keys", Json::bool);
    }

    /**
     * Tag keys every new API key must carry with a non-empty value, lowercased; a tag with the key but no value does not count. Applies only while `is_tags_required_on_new_keys` is true. At most 5, including the organization's own required keys.
     *
     * @return JSON field {@code required_tag_keys}, {@code null} (a list or map: empty) when absent
     */
    public List<String> requiredTagKeys() {
        return getList("required_tag_keys", Json.list(Json::string));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code effective_required_tag_keys}. Read-only. The tag keys new API keys in this workspace must carry: the organization's required keys plus this workspace's, for each policy that requires tags. */
        public Builder effectiveRequiredTagKeys(List<String> value) {
            Json.put(json, "effective_required_tag_keys", value);
            return this;
        }

        /** Sets {@code effective_required_tag_keys}. Read-only. The tag keys new API keys in this workspace must carry: the organization's required keys plus this workspace's, for each policy that requires tags. */
        public Builder effectiveRequiredTagKeys(String... values) {
            Json.put(json, "effective_required_tag_keys", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code effective_required_tag_keys}. Read-only. The tag keys new API keys in this workspace must carry: the organization's required keys plus this workspace's, for each policy that requires tags. */
        public Builder addEffectiveRequiredTagKey(String value) {
            Json.add(json, "effective_required_tag_keys", value);
            return this;
        }

        /** Sets {@code is_admin_defined_keys_only}. When true, members may tag API keys only with tag keys that already exist: those defined in `/api/v1/api-key-tags` and those already set on one of the organization's API keys. */
        public Builder isAdminDefinedKeysOnly(Boolean value) {
            Json.put(json, "is_admin_defined_keys_only", value);
            return this;
        }

        /** Sets {@code is_admin_defined_keys_only}. When true, members may tag API keys only with tag keys that already exist: those defined in `/api/v1/api-key-tags` and those already set on one of the organization's API keys. */
        public Builder isAdminDefinedKeysOnly(boolean value) {
            Json.put(json, "is_admin_defined_keys_only", value);
            return this;
        }

        /** Sets {@code is_tags_required_on_new_keys}. When true, every new API key must carry at least one tag, plus each key in `required_tag_keys`. */
        public Builder isTagsRequiredOnNewKeys(Boolean value) {
            Json.put(json, "is_tags_required_on_new_keys", value);
            return this;
        }

        /** Sets {@code is_tags_required_on_new_keys}. When true, every new API key must carry at least one tag, plus each key in `required_tag_keys`. */
        public Builder isTagsRequiredOnNewKeys(boolean value) {
            Json.put(json, "is_tags_required_on_new_keys", value);
            return this;
        }

        /** Sets {@code required_tag_keys}. Tag keys every new API key must carry with a non-empty value, lowercased; a tag with the key but no value does not count. Applies only while `is_tags_required_on_new_keys` is true. At most 5, including the organization's own required keys. */
        public Builder requiredTagKeys(List<String> value) {
            Json.put(json, "required_tag_keys", value);
            return this;
        }

        /** Sets {@code required_tag_keys}. Tag keys every new API key must carry with a non-empty value, lowercased; a tag with the key but no value does not count. Applies only while `is_tags_required_on_new_keys` is true. At most 5, including the organization's own required keys. */
        public Builder requiredTagKeys(String... values) {
            Json.put(json, "required_tag_keys", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code required_tag_keys}. Tag keys every new API key must carry with a non-empty value, lowercased; a tag with the key but no value does not count. Applies only while `is_tags_required_on_new_keys` is true. At most 5, including the organization's own required keys. */
        public Builder addRequiredTagKey(String value) {
            Json.add(json, "required_tag_keys", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public WorkspaceApiKeyTagPolicy build() {

            Json.require(json, "effective_required_tag_keys");

            Json.require(json, "is_admin_defined_keys_only");

            Json.require(json, "is_tags_required_on_new_keys");

            Json.require(json, "required_tag_keys");

            return of(Json.copy(json));
        }
    }
}

package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A preset with its currently designated version.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class PresetWithDesignatedVersion extends JsonValue {

    private PresetWithDesignatedVersion(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PresetWithDesignatedVersion of(Object raw) {
        return raw == null ? null : new PresetWithDesignatedVersion(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "created_at") && Json.has(raw, "creator_user_id") && Json.has(raw, "description") && Json.has(raw, "designated_version_id") && Json.has(raw, "id") && Json.has(raw, "name") && Json.has(raw, "slug") && Json.has(raw, "status") && Json.has(raw, "status_updated_at") && Json.has(raw, "updated_at") && Json.has(raw, "workspace_id") && Json.has(raw, "designated_version") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code created_at}, {@code null} (a list or map: empty) when absent
     */
    public String createdAt() {
        return get("created_at", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code creator_user_id}, {@code null} (a list or map: empty) when absent
     */
    public String creatorUserId() {
        return get("creator_user_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code description}, {@code null} (a list or map: empty) when absent
     */
    public String description() {
        return get("description", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code designated_version_id}, {@code null} (a list or map: empty) when absent
     */
    public String designatedVersionId() {
        return get("designated_version_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code slug}, {@code null} (a list or map: empty) when absent
     */
    public String slug() {
        return get("slug", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public PresetStatus status() {
        return get("status", PresetStatus::of);
    }

    /**
     *
     *
     * @return JSON field {@code status_updated_at}, {@code null} (a list or map: empty) when absent
     */
    public String statusUpdatedAt() {
        return get("status_updated_at", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code updated_at}, {@code null} (a list or map: empty) when absent
     */
    public String updatedAt() {
        return get("updated_at", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code workspace_id}, {@code null} (a list or map: empty) when absent
     */
    public String workspaceId() {
        return get("workspace_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code designated_version}, {@code null} (a list or map: empty) when absent
     */
    public PresetDesignatedVersion designatedVersion() {
        return get("designated_version", PresetDesignatedVersion::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code created_at}.  */
        public Builder createdAt(String value) {
            Json.put(json, "created_at", value);
            return this;
        }

        /** Sets {@code creator_user_id}.  */
        public Builder creatorUserId(String value) {
            Json.put(json, "creator_user_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code creator_user_id}. */
        public Builder creatorUserIdNull() {
            json.put("creator_user_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code description}.  */
        public Builder description(String value) {
            Json.put(json, "description", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code description}. */
        public Builder descriptionNull() {
            json.put("description", JSONObject.NULL);
            return this;
        }

        /** Sets {@code designated_version_id}.  */
        public Builder designatedVersionId(String value) {
            Json.put(json, "designated_version_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code designated_version_id}. */
        public Builder designatedVersionIdNull() {
            json.put("designated_version_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code name}.  */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code slug}.  */
        public Builder slug(String value) {
            Json.put(json, "slug", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(PresetStatus value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(String value) {
            Json.put(json, "status", PresetStatus.of(value));
            return this;
        }

        /** Sets {@code status_updated_at}.  */
        public Builder statusUpdatedAt(String value) {
            Json.put(json, "status_updated_at", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code status_updated_at}. */
        public Builder statusUpdatedAtNull() {
            json.put("status_updated_at", JSONObject.NULL);
            return this;
        }

        /** Sets {@code updated_at}.  */
        public Builder updatedAt(String value) {
            Json.put(json, "updated_at", value);
            return this;
        }

        /** Sets {@code workspace_id}.  */
        public Builder workspaceId(String value) {
            Json.put(json, "workspace_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code workspace_id}. */
        public Builder workspaceIdNull() {
            json.put("workspace_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code designated_version}.  */
        public Builder designatedVersion(PresetDesignatedVersion value) {
            Json.put(json, "designated_version", value);
            return this;
        }

        /** Sets {@code designated_version}.  */
        public Builder designatedVersion(UnaryOperator<PresetDesignatedVersion.Builder> spec) {
            Json.put(json, "designated_version", spec.apply(PresetDesignatedVersion.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code designated_version}. */
        public Builder designatedVersionNull() {
            json.put("designated_version", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public PresetWithDesignatedVersion build() {

            Json.require(json, "created_at");

            Json.require(json, "creator_user_id");

            Json.require(json, "description");

            Json.require(json, "designated_version_id");

            Json.require(json, "id");

            Json.require(json, "name");

            Json.require(json, "slug");

            Json.require(json, "status");

            Json.require(json, "status_updated_at");

            Json.require(json, "updated_at");

            Json.require(json, "workspace_id");

            Json.require(json, "designated_version");

            return of(Json.copy(json));
        }
    }
}

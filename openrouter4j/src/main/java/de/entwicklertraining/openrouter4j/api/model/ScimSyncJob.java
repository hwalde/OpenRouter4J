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
public final class ScimSyncJob extends JsonValue {

    private ScimSyncJob(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ScimSyncJob of(Object raw) {
        return raw == null ? null : new ScimSyncJob(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "created_at") && Json.has(raw, "deleted_groups") && Json.has(raw, "error_message") && Json.has(raw, "finished_at") && Json.has(raw, "id") && Json.has(raw, "started_at") && Json.has(raw, "status") && Json.has(raw, "synced_groups") && raw != null;
    }

    /**
     * Time when the sync job was created.
     *
     * @return JSON field {@code created_at}, {@code null} (a list or map: empty) when absent
     */
    public String createdAt() {
        return get("created_at", Json::string);
    }

    /**
     * Number of groups deleted, when the job completed successfully.
     *
     * @return JSON field {@code deleted_groups}, {@code null} (a list or map: empty) when absent
     */
    public Long deletedGroups() {
        return get("deleted_groups", Json::integer);
    }

    /**
     * Stable message code, or null. On a failed job, the failure reason. On a succeeded job, set when optional work beyond the group synchronization could not be completed; the groups were still synchronized.
     *
     * @return JSON field {@code error_message}, {@code null} (a list or map: empty) when absent
     */
    public String errorMessage() {
        return get("error_message", Json::string);
    }

    /**
     * Time when synchronization finished.
     *
     * @return JSON field {@code finished_at}, {@code null} (a list or map: empty) when absent
     */
    public String finishedAt() {
        return get("finished_at", Json::string);
    }

    /**
     * Unique identifier for the sync job.
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * Time when synchronization started.
     *
     * @return JSON field {@code started_at}, {@code null} (a list or map: empty) when absent
     */
    public String startedAt() {
        return get("started_at", Json::string);
    }

    /**
     * Current status of the sync job: queued, running, succeeded, or failed.
     *
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public String status() {
        return get("status", Json::string);
    }

    /**
     * Number of groups synchronized, when the job completed successfully.
     *
     * @return JSON field {@code synced_groups}, {@code null} (a list or map: empty) when absent
     */
    public Long syncedGroups() {
        return get("synced_groups", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code created_at}. Time when the sync job was created. */
        public Builder createdAt(String value) {
            Json.put(json, "created_at", value);
            return this;
        }

        /** Sets {@code deleted_groups}. Number of groups deleted, when the job completed successfully. */
        public Builder deletedGroups(Long value) {
            Json.put(json, "deleted_groups", value);
            return this;
        }

        /** Sets {@code deleted_groups}. Number of groups deleted, when the job completed successfully. */
        public Builder deletedGroups(long value) {
            Json.put(json, "deleted_groups", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code deleted_groups}. */
        public Builder deletedGroupsNull() {
            json.put("deleted_groups", JSONObject.NULL);
            return this;
        }

        /** Sets {@code error_message}. Stable message code, or null. On a failed job, the failure reason. On a succeeded job, set when optional work beyond the group synchronization could not be completed; the groups were still synchronized. */
        public Builder errorMessage(String value) {
            Json.put(json, "error_message", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code error_message}. */
        public Builder errorMessageNull() {
            json.put("error_message", JSONObject.NULL);
            return this;
        }

        /** Sets {@code finished_at}. Time when synchronization finished. */
        public Builder finishedAt(String value) {
            Json.put(json, "finished_at", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code finished_at}. */
        public Builder finishedAtNull() {
            json.put("finished_at", JSONObject.NULL);
            return this;
        }

        /** Sets {@code id}. Unique identifier for the sync job. */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code started_at}. Time when synchronization started. */
        public Builder startedAt(String value) {
            Json.put(json, "started_at", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code started_at}. */
        public Builder startedAtNull() {
            json.put("started_at", JSONObject.NULL);
            return this;
        }

        /** Sets {@code status}. Current status of the sync job: queued, running, succeeded, or failed. */
        public Builder status(String value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code synced_groups}. Number of groups synchronized, when the job completed successfully. */
        public Builder syncedGroups(Long value) {
            Json.put(json, "synced_groups", value);
            return this;
        }

        /** Sets {@code synced_groups}. Number of groups synchronized, when the job completed successfully. */
        public Builder syncedGroups(long value) {
            Json.put(json, "synced_groups", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code synced_groups}. */
        public Builder syncedGroupsNull() {
            json.put("synced_groups", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ScimSyncJob build() {

            Json.require(json, "created_at");

            Json.require(json, "deleted_groups");

            Json.require(json, "error_message");

            Json.require(json, "finished_at");

            Json.require(json, "id");

            Json.require(json, "started_at");

            Json.require(json, "status");

            Json.require(json, "synced_groups");

            return of(Json.copy(json));
        }
    }
}

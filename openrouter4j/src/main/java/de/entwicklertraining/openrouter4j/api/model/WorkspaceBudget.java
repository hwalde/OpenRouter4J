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
public final class WorkspaceBudget extends JsonValue {

    private WorkspaceBudget(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static WorkspaceBudget of(Object raw) {
        return raw == null ? null : new WorkspaceBudget(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "created_at") && Json.has(raw, "id") && Json.has(raw, "limit_usd") && Json.has(raw, "reset_interval") && Json.has(raw, "updated_at") && Json.has(raw, "workspace_id") && raw != null;
    }

    /**
     * ISO 8601 timestamp of when the budget was created
     *
     * @return JSON field {@code created_at}, {@code null} (a list or map: empty) when absent
     */
    public String createdAt() {
        return get("created_at", Json::string);
    }

    /**
     * Unique identifier for the budget
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * Spending limit in USD for this interval
     *
     * @return JSON field {@code limit_usd}, {@code null} (a list or map: empty) when absent
     */
    public Double limitUsd() {
        return get("limit_usd", Json::number);
    }

    /**
     * Interval at which spend resets. Null means a lifetime (one-time) budget.
     *
     * @return JSON field {@code reset_interval}, {@code null} (a list or map: empty) when absent
     */
    public String resetInterval() {
        return get("reset_interval", Json::string);
    }

    /**
     * ISO 8601 timestamp of when the budget was last updated
     *
     * @return JSON field {@code updated_at}, {@code null} (a list or map: empty) when absent
     */
    public String updatedAt() {
        return get("updated_at", Json::string);
    }

    /**
     * ID of the workspace the budget belongs to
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

        /** Sets {@code created_at}. ISO 8601 timestamp of when the budget was created */
        public Builder createdAt(String value) {
            Json.put(json, "created_at", value);
            return this;
        }

        /** Sets {@code id}. Unique identifier for the budget */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code limit_usd}. Spending limit in USD for this interval */
        public Builder limitUsd(Double value) {
            Json.put(json, "limit_usd", value);
            return this;
        }

        /** Sets {@code limit_usd}. Spending limit in USD for this interval */
        public Builder limitUsd(double value) {
            Json.put(json, "limit_usd", value);
            return this;
        }

        /** Sets {@code reset_interval}. Interval at which spend resets. Null means a lifetime (one-time) budget. */
        public Builder resetInterval(String value) {
            Json.put(json, "reset_interval", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code reset_interval}. */
        public Builder resetIntervalNull() {
            json.put("reset_interval", JSONObject.NULL);
            return this;
        }

        /** Sets {@code updated_at}. ISO 8601 timestamp of when the budget was last updated */
        public Builder updatedAt(String value) {
            Json.put(json, "updated_at", value);
            return this;
        }

        /** Sets {@code workspace_id}. ID of the workspace the budget belongs to */
        public Builder workspaceId(String value) {
            Json.put(json, "workspace_id", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public WorkspaceBudget build() {

            Json.require(json, "created_at");

            Json.require(json, "id");

            Json.require(json, "limit_usd");

            Json.require(json, "reset_interval");

            Json.require(json, "updated_at");

            Json.require(json, "workspace_id");

            return of(Json.copy(json));
        }
    }
}

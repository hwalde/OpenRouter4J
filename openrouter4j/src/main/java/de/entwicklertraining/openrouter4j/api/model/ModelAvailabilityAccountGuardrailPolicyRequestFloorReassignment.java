package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Move workspaces off this policy onto another workspace-wide policy in the same write
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ModelAvailabilityAccountGuardrailPolicyRequestFloorReassignment extends JsonValue {

    private ModelAvailabilityAccountGuardrailPolicyRequestFloorReassignment(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ModelAvailabilityAccountGuardrailPolicyRequestFloorReassignment of(Object raw) {
        return raw == null ? null : new ModelAvailabilityAccountGuardrailPolicyRequestFloorReassignment(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "policy_id") && Json.has(raw, "workspace_ids") && raw != null;
    }

    /**
     * Policy ID
     *
     * @return JSON field {@code policy_id}, {@code null} (a list or map: empty) when absent
     */
    public String policyId() {
        return get("policy_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code workspace_ids}, {@code null} (a list or map: empty) when absent
     */
    public List<String> workspaceIds() {
        return getList("workspace_ids", Json.list(Json::string));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code policy_id}. Policy ID */
        public Builder policyId(String value) {
            Json.put(json, "policy_id", value);
            return this;
        }

        /** Sets {@code workspace_ids}.  */
        public Builder workspaceIds(List<String> value) {
            Json.put(json, "workspace_ids", value);
            return this;
        }

        /** Sets {@code workspace_ids}.  */
        public Builder workspaceIds(String... values) {
            Json.put(json, "workspace_ids", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code workspace_ids}.  */
        public Builder addWorkspaceId(String value) {
            Json.add(json, "workspace_ids", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ModelAvailabilityAccountGuardrailPolicyRequestFloorReassignment build() {

            Json.require(json, "policy_id");

            Json.require(json, "workspace_ids");

            return of(Json.copy(json));
        }
    }
}

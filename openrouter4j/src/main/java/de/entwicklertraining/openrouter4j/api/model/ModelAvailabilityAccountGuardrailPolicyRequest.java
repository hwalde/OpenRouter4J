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
public final class ModelAvailabilityAccountGuardrailPolicyRequest extends JsonValue {

    private ModelAvailabilityAccountGuardrailPolicyRequest(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ModelAvailabilityAccountGuardrailPolicyRequest of(Object raw) {
        return raw == null ? null : new ModelAvailabilityAccountGuardrailPolicyRequest(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "policy_type", "model_availability") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code config}, {@code null} (a list or map: empty) when absent
     */
    public GuardrailModelAvailabilityPolicyAuthoringConfig config() {
        return get("config", GuardrailModelAvailabilityPolicyAuthoringConfig::of);
    }

    /**
     *
     *
     * @return JSON field {@code floor_reassignment}, {@code null} (a list or map: empty) when absent
     */
    public ModelAvailabilityAccountGuardrailPolicyRequestFloorReassignment floorReassignment() {
        return get("floor_reassignment", ModelAvailabilityAccountGuardrailPolicyRequestFloorReassignment::of);
    }

    /**
     * Cover every workspace in the account except `opted_out_workspace_ids`. On update, `false` on the current default unsets it.
     *
     * @return JSON field {@code is_default}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isDefault() {
        return get("is_default", Json::bool);
    }

    /**
     * Keep workspaces that inherited the replaced default on that policy. Cannot be combined with `released_floor_workspace_ids`.
     *
     * @return JSON field {@code keep_previous_default_workspaces}, {@code null} (a list or map: empty) when absent
     */
    public Boolean keepPreviousDefaultWorkspaces() {
        return get("keep_previous_default_workspaces", Json::bool);
    }

    /**
     * Policy name
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     * Workspaces left out of a default policy
     *
     * @return JSON field {@code opted_out_workspace_ids}, {@code null} (a list or map: empty) when absent
     */
    public List<String> optedOutWorkspaceIds() {
        return getList("opted_out_workspace_ids", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code policy_type}, {@code null} (a list or map: empty) when absent
     */
    public String policyType() {
        return get("policy_type", Json::string);
    }

    /**
     * Workspaces whose own workspace-wide policy of this type is dropped so they inherit this default
     *
     * @return JSON field {@code released_floor_workspace_ids}, {@code null} (a list or map: empty) when absent
     */
    public List<String> releasedFloorWorkspaceIds() {
        return getList("released_floor_workspace_ids", Json.list(Json::string));
    }

    /**
     * Workspaces the policy covers when it is not the default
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
            json.put("policy_type", "model_availability");
        }

        /** Sets {@code config}.  */
        public Builder config(GuardrailModelAvailabilityPolicyAuthoringConfig value) {
            Json.put(json, "config", value);
            return this;
        }

        /** Sets {@code config}.  */
        public Builder config(UnaryOperator<GuardrailModelAvailabilityPolicyAuthoringConfig.Builder> spec) {
            Json.put(json, "config", spec.apply(GuardrailModelAvailabilityPolicyAuthoringConfig.builder()).build());
            return this;
        }

        /** Sets {@code floor_reassignment}.  */
        public Builder floorReassignment(ModelAvailabilityAccountGuardrailPolicyRequestFloorReassignment value) {
            Json.put(json, "floor_reassignment", value);
            return this;
        }

        /** Sets {@code floor_reassignment}.  */
        public Builder floorReassignment(UnaryOperator<ModelAvailabilityAccountGuardrailPolicyRequestFloorReassignment.Builder> spec) {
            Json.put(json, "floor_reassignment", spec.apply(ModelAvailabilityAccountGuardrailPolicyRequestFloorReassignment.builder()).build());
            return this;
        }

        /** Sets {@code is_default}. Cover every workspace in the account except `opted_out_workspace_ids`. On update, `false` on the current default unsets it. */
        public Builder isDefault(Boolean value) {
            Json.put(json, "is_default", value);
            return this;
        }

        /** Sets {@code is_default}. Cover every workspace in the account except `opted_out_workspace_ids`. On update, `false` on the current default unsets it. */
        public Builder isDefault(boolean value) {
            Json.put(json, "is_default", value);
            return this;
        }

        /** Sets {@code keep_previous_default_workspaces}. Keep workspaces that inherited the replaced default on that policy. Cannot be combined with `released_floor_workspace_ids`. */
        public Builder keepPreviousDefaultWorkspaces(Boolean value) {
            Json.put(json, "keep_previous_default_workspaces", value);
            return this;
        }

        /** Sets {@code keep_previous_default_workspaces}. Keep workspaces that inherited the replaced default on that policy. Cannot be combined with `released_floor_workspace_ids`. */
        public Builder keepPreviousDefaultWorkspaces(boolean value) {
            Json.put(json, "keep_previous_default_workspaces", value);
            return this;
        }

        /** Sets {@code name}. Policy name */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code opted_out_workspace_ids}. Workspaces left out of a default policy */
        public Builder optedOutWorkspaceIds(List<String> value) {
            Json.put(json, "opted_out_workspace_ids", value);
            return this;
        }

        /** Sets {@code opted_out_workspace_ids}. Workspaces left out of a default policy */
        public Builder optedOutWorkspaceIds(String... values) {
            Json.put(json, "opted_out_workspace_ids", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code opted_out_workspace_ids}. Workspaces left out of a default policy */
        public Builder addOptedOutWorkspaceId(String value) {
            Json.add(json, "opted_out_workspace_ids", value);
            return this;
        }

        /** Sets {@code policy_type}.  */
        public Builder policyType(String value) {
            Json.put(json, "policy_type", value);
            return this;
        }

        /** Sets {@code released_floor_workspace_ids}. Workspaces whose own workspace-wide policy of this type is dropped so they inherit this default */
        public Builder releasedFloorWorkspaceIds(List<String> value) {
            Json.put(json, "released_floor_workspace_ids", value);
            return this;
        }

        /** Sets {@code released_floor_workspace_ids}. Workspaces whose own workspace-wide policy of this type is dropped so they inherit this default */
        public Builder releasedFloorWorkspaceIds(String... values) {
            Json.put(json, "released_floor_workspace_ids", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code released_floor_workspace_ids}. Workspaces whose own workspace-wide policy of this type is dropped so they inherit this default */
        public Builder addReleasedFloorWorkspaceId(String value) {
            Json.add(json, "released_floor_workspace_ids", value);
            return this;
        }

        /** Sets {@code workspace_ids}. Workspaces the policy covers when it is not the default */
        public Builder workspaceIds(List<String> value) {
            Json.put(json, "workspace_ids", value);
            return this;
        }

        /** Sets {@code workspace_ids}. Workspaces the policy covers when it is not the default */
        public Builder workspaceIds(String... values) {
            Json.put(json, "workspace_ids", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code workspace_ids}. Workspaces the policy covers when it is not the default */
        public Builder addWorkspaceId(String value) {
            Json.add(json, "workspace_ids", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ModelAvailabilityAccountGuardrailPolicyRequest build() {

            Json.require(json, "config");

            Json.require(json, "name");

            Json.require(json, "policy_type");

            return of(Json.copy(json));
        }
    }
}

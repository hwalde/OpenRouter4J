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
public final class GuardrailPolicyAssignmentState extends JsonValue {

    private GuardrailPolicyAssignmentState(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static GuardrailPolicyAssignmentState of(Object raw) {
        return raw == null ? null : new GuardrailPolicyAssignmentState(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Whether the subject is opted out of the workspace default
     *
     * @return JSON field {@code opted_out}, or {@code null} when absent
     */
    public Boolean optedOut() {
        return get("opted_out", Json::bool);
    }

    /**
     * Policies of this type assigned directly to the subject
     *
     * @return JSON field {@code policy_ids}, or {@code null} when absent
     */
    public List<String> policyIds() {
        return get("policy_ids", Json.list(Json::string));
    }

    /**
     * Workspace default policies of this type the subject inherits
     *
     * @return JSON field {@code workspace_default_policy_ids}, or {@code null} when absent
     */
    public List<String> workspaceDefaultPolicyIds() {
        return get("workspace_default_policy_ids", Json.list(Json::string));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code opted_out}. Whether the subject is opted out of the workspace default */
        public Builder optedOut(Boolean value) {
            Json.put(json, "opted_out", value);
            return this;
        }

        /** Sets {@code opted_out}. Whether the subject is opted out of the workspace default */
        public Builder optedOut(boolean value) {
            Json.put(json, "opted_out", value);
            return this;
        }

        /** Sets {@code policy_ids}. Policies of this type assigned directly to the subject */
        public Builder policyIds(List<String> value) {
            Json.put(json, "policy_ids", value);
            return this;
        }

        /** Sets {@code policy_ids}. Policies of this type assigned directly to the subject */
        public Builder policyIds(String... values) {
            Json.put(json, "policy_ids", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code workspace_default_policy_ids}. Workspace default policies of this type the subject inherits */
        public Builder workspaceDefaultPolicyIds(List<String> value) {
            Json.put(json, "workspace_default_policy_ids", value);
            return this;
        }

        /** Sets {@code workspace_default_policy_ids}. Workspace default policies of this type the subject inherits */
        public Builder workspaceDefaultPolicyIds(String... values) {
            Json.put(json, "workspace_default_policy_ids", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public GuardrailPolicyAssignmentState build() {

            Json.require(json, "opted_out");

            Json.require(json, "policy_ids");

            Json.require(json, "workspace_default_policy_ids");

            return of(json);
        }
    }
}

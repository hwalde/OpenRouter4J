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
public final class ChangeGuardrailPolicyAssignmentRequest extends JsonValue {

    private ChangeGuardrailPolicyAssignmentRequest(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChangeGuardrailPolicyAssignmentRequest of(Object raw) {
        return raw == null ? null : new ChangeGuardrailPolicyAssignmentRequest(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "policy_type", "budget", "model_availability", "moderation", "rate_limit") && raw != null;
    }

    /**
     * `true` assigns the policy to the subject, `false` removes it
     *
     * @return JSON field {@code assigned}, {@code null} (a list or map: empty) when absent
     */
    public Boolean assigned() {
        return get("assigned", Json::bool);
    }

    /**
     * The assignment state last read for the subject. The request fails with 409 if it changed since.
     *
     * @return JSON field {@code expected_assignment}, {@code null} (a list or map: empty) when absent
     */
    public GuardrailPolicyAssignmentState expectedAssignment() {
        return get("expected_assignment", GuardrailPolicyAssignmentState::of);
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
     * Policy type the assignment is read or changed for. `rate_limit` requires capacity policy access, which is included with the Enterprise plan.
     *
     * @return JSON field {@code policy_type}, {@code null} (a list or map: empty) when absent
     */
    public String policyType() {
        return get("policy_type", Json::string);
    }

    /**
     * Workspace the policy belongs to. Required for an organization management key; a workspace-scoped key defaults to its own workspace and gets 403 for any other.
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

        /** Sets {@code assigned}. `true` assigns the policy to the subject, `false` removes it */
        public Builder assigned(Boolean value) {
            Json.put(json, "assigned", value);
            return this;
        }

        /** Sets {@code assigned}. `true` assigns the policy to the subject, `false` removes it */
        public Builder assigned(boolean value) {
            Json.put(json, "assigned", value);
            return this;
        }

        /** Sets {@code expected_assignment}. The assignment state last read for the subject. The request fails with 409 if it changed since. */
        public Builder expectedAssignment(GuardrailPolicyAssignmentState value) {
            Json.put(json, "expected_assignment", value);
            return this;
        }

        /** Sets {@code expected_assignment}. The assignment state last read for the subject. The request fails with 409 if it changed since. */
        public Builder expectedAssignment(UnaryOperator<GuardrailPolicyAssignmentState.Builder> spec) {
            Json.put(json, "expected_assignment", spec.apply(GuardrailPolicyAssignmentState.builder()).build());
            return this;
        }

        /** Sets {@code policy_id}. Policy ID */
        public Builder policyId(String value) {
            Json.put(json, "policy_id", value);
            return this;
        }

        /** Sets {@code policy_type}. Policy type the assignment is read or changed for. `rate_limit` requires capacity policy access, which is included with the Enterprise plan. */
        public Builder policyType(String value) {
            Json.put(json, "policy_type", value);
            return this;
        }

        /** Sets {@code workspace_id}. Workspace the policy belongs to. Required for an organization management key; a workspace-scoped key defaults to its own workspace and gets 403 for any other. */
        public Builder workspaceId(String value) {
            Json.put(json, "workspace_id", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ChangeGuardrailPolicyAssignmentRequest build() {

            Json.require(json, "assigned");

            Json.require(json, "expected_assignment");

            Json.require(json, "policy_id");

            Json.require(json, "policy_type");

            return of(Json.copy(json));
        }
    }
}

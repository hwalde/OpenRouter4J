package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Guardrail policy attached to a SCIM group mapping for each policy type, or `null` when none. Members receive the group policy unless they have a manual assignment or opted out; when a member is in several mapped groups, the most restrictive policy of each type applies, and when policies cannot be ranked against each other (for example, a daily and a monthly budget), the policy from the newest mapping applies. `rate_limit` is `null` unless capacity policies are enabled for the account (Enterprise-only feature with a custom plan).
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ScimGroupPolicyAssignment extends JsonValue {

    private ScimGroupPolicyAssignment(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ScimGroupPolicyAssignment of(Object raw) {
        return raw == null ? null : new ScimGroupPolicyAssignment(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "budget") && Json.has(raw, "model_availability") && Json.has(raw, "moderation") && Json.has(raw, "rate_limit") && Json.has(raw, "scim_group_id") && Json.has(raw, "scim_group_mapping_id") && Json.has(raw, "workspace_id") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code budget}, {@code null} (a list or map: empty) when absent
     */
    public String budget() {
        return get("budget", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code model_availability}, {@code null} (a list or map: empty) when absent
     */
    public String modelAvailability() {
        return get("model_availability", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code moderation}, {@code null} (a list or map: empty) when absent
     */
    public String moderation() {
        return get("moderation", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code rate_limit}, {@code null} (a list or map: empty) when absent
     */
    public String rateLimit() {
        return get("rate_limit", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code scim_group_id}, {@code null} (a list or map: empty) when absent
     */
    public String scimGroupId() {
        return get("scim_group_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code scim_group_mapping_id}, {@code null} (a list or map: empty) when absent
     */
    public String scimGroupMappingId() {
        return get("scim_group_mapping_id", Json::string);
    }

    /**
     *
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

        /** Sets {@code budget}.  */
        public Builder budget(String value) {
            Json.put(json, "budget", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code budget}. */
        public Builder budgetNull() {
            json.put("budget", JSONObject.NULL);
            return this;
        }

        /** Sets {@code model_availability}.  */
        public Builder modelAvailability(String value) {
            Json.put(json, "model_availability", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code model_availability}. */
        public Builder modelAvailabilityNull() {
            json.put("model_availability", JSONObject.NULL);
            return this;
        }

        /** Sets {@code moderation}.  */
        public Builder moderation(String value) {
            Json.put(json, "moderation", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code moderation}. */
        public Builder moderationNull() {
            json.put("moderation", JSONObject.NULL);
            return this;
        }

        /** Sets {@code rate_limit}.  */
        public Builder rateLimit(String value) {
            Json.put(json, "rate_limit", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code rate_limit}. */
        public Builder rateLimitNull() {
            json.put("rate_limit", JSONObject.NULL);
            return this;
        }

        /** Sets {@code scim_group_id}.  */
        public Builder scimGroupId(String value) {
            Json.put(json, "scim_group_id", value);
            return this;
        }

        /** Sets {@code scim_group_mapping_id}.  */
        public Builder scimGroupMappingId(String value) {
            Json.put(json, "scim_group_mapping_id", value);
            return this;
        }

        /** Sets {@code workspace_id}.  */
        public Builder workspaceId(String value) {
            Json.put(json, "workspace_id", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ScimGroupPolicyAssignment build() {

            Json.require(json, "budget");

            Json.require(json, "model_availability");

            Json.require(json, "moderation");

            Json.require(json, "rate_limit");

            Json.require(json, "scim_group_id");

            Json.require(json, "scim_group_mapping_id");

            Json.require(json, "workspace_id");

            return of(Json.copy(json));
        }
    }
}

package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Merges per policy type: a policy ID attaches that policy, `null` removes the type, and an omitted type is unchanged; an unknown type is rejected. Every type is validated before any is written.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UpdateScimGroupPolicyAssignmentRequest extends JsonValue {

    private UpdateScimGroupPolicyAssignmentRequest(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static UpdateScimGroupPolicyAssignmentRequest of(Object raw) {
        return raw == null ? null : new UpdateScimGroupPolicyAssignmentRequest(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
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

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public UpdateScimGroupPolicyAssignmentRequest build() {

            return of(Json.copy(json));
        }
    }
}

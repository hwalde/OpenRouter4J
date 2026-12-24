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
public final class ScimGroupOptOut extends JsonValue {

    private ScimGroupOptOut(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ScimGroupOptOut of(Object raw) {
        return raw == null ? null : new ScimGroupOptOut(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "policy_type", "budget", "model_availability", "moderation", "rate_limit") && raw != null;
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
     * Member who opted out of the group policy.
     *
     * @return JSON field {@code user_id}, {@code null} (a list or map: empty) when absent
     */
    public String userId() {
        return get("user_id", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code policy_type}.  */
        public Builder policyType(String value) {
            Json.put(json, "policy_type", value);
            return this;
        }

        /** Sets {@code user_id}. Member who opted out of the group policy. */
        public Builder userId(String value) {
            Json.put(json, "user_id", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ScimGroupOptOut build() {

            Json.require(json, "policy_type");

            Json.require(json, "user_id");

            return of(Json.copy(json));
        }
    }
}

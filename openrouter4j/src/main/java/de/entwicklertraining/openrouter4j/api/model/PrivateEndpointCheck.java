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
public final class PrivateEndpointCheck extends JsonValue {

    private PrivateEndpointCheck(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PrivateEndpointCheck of(Object raw) {
        return raw == null ? null : new PrivateEndpointCheck(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "name") && Json.has(raw, "passed") && raw != null;
    }

    /**
     * Deprecated: validation no longer compares the model the upstream reports, so this field is never returned.
     *
     * @return JSON field {@code actual_model}, {@code null} (a list or map: empty) when absent
     */
    @Deprecated
    public String actualModel() {
        return get("actual_model", Json::string);
    }

    /**
     * Check name.
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code passed}, {@code null} (a list or map: empty) when absent
     */
    public Boolean passed() {
        return get("passed", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code reason}, {@code null} (a list or map: empty) when absent
     */
    public PrivateEndpointCheckReason reason() {
        return get("reason", PrivateEndpointCheckReason::of);
    }

    /**
     * Error message returned by your deployment when the call failed.
     *
     * @return JSON field {@code upstream_message}, {@code null} (a list or map: empty) when absent
     */
    public String upstreamMessage() {
        return get("upstream_message", Json::string);
    }

    /**
     * HTTP status returned by your deployment when the call failed.
     *
     * @return JSON field {@code upstream_status}, {@code null} (a list or map: empty) when absent
     */
    public Long upstreamStatus() {
        return get("upstream_status", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code actual_model}. Deprecated: validation no longer compares the model the upstream reports, so this field is never returned. */
        @Deprecated
        public Builder actualModel(String value) {
            Json.put(json, "actual_model", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code actual_model}. */
        public Builder actualModelNull() {
            json.put("actual_model", JSONObject.NULL);
            return this;
        }

        /** Sets {@code name}. Check name. */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code passed}.  */
        public Builder passed(Boolean value) {
            Json.put(json, "passed", value);
            return this;
        }

        /** Sets {@code passed}.  */
        public Builder passed(boolean value) {
            Json.put(json, "passed", value);
            return this;
        }

        /** Sets {@code reason}.  */
        public Builder reason(PrivateEndpointCheckReason value) {
            Json.put(json, "reason", value);
            return this;
        }

        /** Sets {@code reason}.  */
        public Builder reason(String value) {
            Json.put(json, "reason", PrivateEndpointCheckReason.of(value));
            return this;
        }

        /** Sets {@code upstream_message}. Error message returned by your deployment when the call failed. */
        public Builder upstreamMessage(String value) {
            Json.put(json, "upstream_message", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code upstream_message}. */
        public Builder upstreamMessageNull() {
            json.put("upstream_message", JSONObject.NULL);
            return this;
        }

        /** Sets {@code upstream_status}. HTTP status returned by your deployment when the call failed. */
        public Builder upstreamStatus(Long value) {
            Json.put(json, "upstream_status", value);
            return this;
        }

        /** Sets {@code upstream_status}. HTTP status returned by your deployment when the call failed. */
        public Builder upstreamStatus(long value) {
            Json.put(json, "upstream_status", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public PrivateEndpointCheck build() {

            Json.require(json, "name");

            Json.require(json, "passed");

            return of(Json.copy(json));
        }
    }
}

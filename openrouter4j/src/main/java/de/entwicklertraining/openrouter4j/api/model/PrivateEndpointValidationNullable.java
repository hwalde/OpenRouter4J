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
public final class PrivateEndpointValidationNullable extends JsonValue {

    private PrivateEndpointValidationNullable(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PrivateEndpointValidationNullable of(Object raw) {
        return raw == null ? null : new PrivateEndpointValidationNullable(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "checks") && Json.has(raw, "passed") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code checks}, {@code null} (a list or map: empty) when absent
     */
    public List<PrivateEndpointCheck> checks() {
        return getList("checks", Json.list(PrivateEndpointCheck::of));
    }

    /**
     * Request parameters probed after the checks passed, each with whether the upstream honored it. Supported ones are recorded in `tested_parameters`. Absent on a failed run and for providers that run no parameter probes; empty when every probe group was already proven.
     *
     * @return JSON field {@code parameters}, {@code null} (a list or map: empty) when absent
     */
    public List<PrivateEndpointParameterCheck> parameters() {
        return getList("parameters", Json.list(PrivateEndpointParameterCheck::of));
    }

    /**
     * Whether every check passed.
     *
     * @return JSON field {@code passed}, {@code null} (a list or map: empty) when absent
     */
    public Boolean passed() {
        return get("passed", Json::bool);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code checks}.  */
        public Builder checks(List<PrivateEndpointCheck> value) {
            Json.put(json, "checks", value);
            return this;
        }

        /** Sets {@code checks}.  */
        public Builder checks(PrivateEndpointCheck... values) {
            Json.put(json, "checks", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code checks}.  */
        public Builder addCheck(PrivateEndpointCheck value) {
            Json.add(json, "checks", value);
            return this;
        }

        /** Adds one entry to {@code checks}.  */
        public Builder addCheck(UnaryOperator<PrivateEndpointCheck.Builder> spec) {
            Json.add(json, "checks", spec.apply(PrivateEndpointCheck.builder()).build());
            return this;
        }

        /** Sets {@code parameters}. Request parameters probed after the checks passed, each with whether the upstream honored it. Supported ones are recorded in `tested_parameters`. Absent on a failed run and for providers that run no parameter probes; empty when every probe group was already proven. */
        public Builder parameters(List<PrivateEndpointParameterCheck> value) {
            Json.put(json, "parameters", value);
            return this;
        }

        /** Sets {@code parameters}. Request parameters probed after the checks passed, each with whether the upstream honored it. Supported ones are recorded in `tested_parameters`. Absent on a failed run and for providers that run no parameter probes; empty when every probe group was already proven. */
        public Builder parameters(PrivateEndpointParameterCheck... values) {
            Json.put(json, "parameters", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code parameters}. Request parameters probed after the checks passed, each with whether the upstream honored it. Supported ones are recorded in `tested_parameters`. Absent on a failed run and for providers that run no parameter probes; empty when every probe group was already proven. */
        public Builder addParameter(PrivateEndpointParameterCheck value) {
            Json.add(json, "parameters", value);
            return this;
        }

        /** Adds one entry to {@code parameters}. Request parameters probed after the checks passed, each with whether the upstream honored it. Supported ones are recorded in `tested_parameters`. Absent on a failed run and for providers that run no parameter probes; empty when every probe group was already proven. */
        public Builder addParameter(UnaryOperator<PrivateEndpointParameterCheck.Builder> spec) {
            Json.add(json, "parameters", spec.apply(PrivateEndpointParameterCheck.builder()).build());
            return this;
        }

        /** Sets {@code passed}. Whether every check passed. */
        public Builder passed(Boolean value) {
            Json.put(json, "passed", value);
            return this;
        }

        /** Sets {@code passed}. Whether every check passed. */
        public Builder passed(boolean value) {
            Json.put(json, "passed", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public PrivateEndpointValidationNullable build() {

            Json.require(json, "checks");

            Json.require(json, "passed");

            return of(Json.copy(json));
        }
    }
}

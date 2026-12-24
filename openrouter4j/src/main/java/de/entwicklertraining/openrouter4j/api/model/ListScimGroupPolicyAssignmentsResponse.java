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
public final class ListScimGroupPolicyAssignmentsResponse extends JsonValue {

    private ListScimGroupPolicyAssignmentsResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ListScimGroupPolicyAssignmentsResponse of(Object raw) {
        return raw == null ? null : new ListScimGroupPolicyAssignmentsResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "data") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<ScimGroupPolicyAssignment> data() {
        return getList("data", Json.list(ScimGroupPolicyAssignment::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code data}.  */
        public Builder data(List<ScimGroupPolicyAssignment> value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(ScimGroupPolicyAssignment... values) {
            Json.put(json, "data", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code data}.  */
        public Builder addData(ScimGroupPolicyAssignment value) {
            Json.add(json, "data", value);
            return this;
        }

        /** Adds one entry to {@code data}.  */
        public Builder addData(UnaryOperator<ScimGroupPolicyAssignment.Builder> spec) {
            Json.add(json, "data", spec.apply(ScimGroupPolicyAssignment.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ListScimGroupPolicyAssignmentsResponse build() {

            Json.require(json, "data");

            return of(Json.copy(json));
        }
    }
}

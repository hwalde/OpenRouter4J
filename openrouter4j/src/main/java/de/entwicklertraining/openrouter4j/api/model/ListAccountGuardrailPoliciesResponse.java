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
public final class ListAccountGuardrailPoliciesResponse extends JsonValue {

    private ListAccountGuardrailPoliciesResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ListAccountGuardrailPoliciesResponse of(Object raw) {
        return raw == null ? null : new ListAccountGuardrailPoliciesResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "data") && Json.has(raw, "total_count") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<AccountGuardrailPolicy> data() {
        return getList("data", Json.list(AccountGuardrailPolicy::of));
    }

    /**
     * Total number of policies
     *
     * @return JSON field {@code total_count}, {@code null} (a list or map: empty) when absent
     */
    public Long totalCount() {
        return get("total_count", Json::integer);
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
        public Builder data(List<AccountGuardrailPolicy> value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(AccountGuardrailPolicy... values) {
            Json.put(json, "data", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code data}.  */
        public Builder addData(AccountGuardrailPolicy value) {
            Json.add(json, "data", value);
            return this;
        }

        /** Adds one entry to {@code data}.  */
        public Builder addData(BudgetAccountGuardrailPolicy value) {
            Json.add(json, "data", AccountGuardrailPolicy.of(value));
            return this;
        }

        /** Adds one entry to {@code data}.  */
        public Builder addData(ModerationAccountGuardrailPolicy value) {
            Json.add(json, "data", AccountGuardrailPolicy.of(value));
            return this;
        }

        /** Adds one entry to {@code data}.  */
        public Builder addData(ModelAvailabilityAccountGuardrailPolicy value) {
            Json.add(json, "data", AccountGuardrailPolicy.of(value));
            return this;
        }

        /** Sets {@code total_count}. Total number of policies */
        public Builder totalCount(Long value) {
            Json.put(json, "total_count", value);
            return this;
        }

        /** Sets {@code total_count}. Total number of policies */
        public Builder totalCount(long value) {
            Json.put(json, "total_count", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ListAccountGuardrailPoliciesResponse build() {

            Json.require(json, "data");

            Json.require(json, "total_count");

            return of(Json.copy(json));
        }
    }
}

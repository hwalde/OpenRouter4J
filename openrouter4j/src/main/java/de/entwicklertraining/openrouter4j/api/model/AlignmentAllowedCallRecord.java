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
public final class AlignmentAllowedCallRecord extends JsonValue {

    private AlignmentAllowedCallRecord(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AlignmentAllowedCallRecord of(Object raw) {
        return raw == null ? null : new AlignmentAllowedCallRecord(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "outcome", "allowed") && raw != null;
    }

    /**
     * Number of the record, from 1. A record is one evaluated assistant message; a model call of a server-tool loop that produces several messages has one record per message, and a retry continues the numbering.
     *
     * @return JSON field {@code call}, {@code null} (a list or map: empty) when absent
     */
    public Long call() {
        return get("call", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code outcome}, {@code null} (a list or map: empty) when absent
     */
    public String outcome() {
        return get("outcome", Json::string);
    }

    /**
     * One record per rule, in the order of `rules` in the request.
     *
     * @return JSON field {@code rules}, {@code null} (a list or map: empty) when absent
     */
    public List<AlignmentRuleRecord> rules() {
        return getList("rules", Json.list(AlignmentRuleRecord::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("outcome", "allowed");
        }

        /** Sets {@code call}. Number of the record, from 1. A record is one evaluated assistant message; a model call of a server-tool loop that produces several messages has one record per message, and a retry continues the numbering. */
        public Builder call(Long value) {
            Json.put(json, "call", value);
            return this;
        }

        /** Sets {@code call}. Number of the record, from 1. A record is one evaluated assistant message; a model call of a server-tool loop that produces several messages has one record per message, and a retry continues the numbering. */
        public Builder call(long value) {
            Json.put(json, "call", value);
            return this;
        }

        /** Sets {@code outcome}.  */
        public Builder outcome(String value) {
            Json.put(json, "outcome", value);
            return this;
        }

        /** Sets {@code rules}. One record per rule, in the order of `rules` in the request. */
        public Builder rules(List<AlignmentRuleRecord> value) {
            Json.put(json, "rules", value);
            return this;
        }

        /** Sets {@code rules}. One record per rule, in the order of `rules` in the request. */
        public Builder rules(AlignmentRuleRecord... values) {
            Json.put(json, "rules", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code rules}. One record per rule, in the order of `rules` in the request. */
        public Builder addRule(AlignmentRuleRecord value) {
            Json.add(json, "rules", value);
            return this;
        }

        /** Adds one entry to {@code rules}. One record per rule, in the order of `rules` in the request. */
        public Builder addRule(UnaryOperator<AlignmentRuleRecord.Builder> spec) {
            Json.add(json, "rules", spec.apply(AlignmentRuleRecord.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public AlignmentAllowedCallRecord build() {

            Json.require(json, "call");

            Json.require(json, "outcome");

            Json.require(json, "rules");

            return of(Json.copy(json));
        }
    }
}

package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Beta. The result of the alignment plugin for this request; the shape may change.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class Alignment extends JsonValue {

    private Alignment(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static Alignment of(Object raw) {
        return raw == null ? null : new Alignment(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "calls") && raw != null;
    }

    /**
     * One record per evaluated assistant message of the request, in the order the messages were produced. Empty when no message of the request had content to evaluate.
     *
     * @return JSON field {@code calls}, {@code null} (a list or map: empty) when absent
     */
    public List<AlignmentCallRecord> calls() {
        return getList("calls", Json.list(AlignmentCallRecord::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code calls}. One record per evaluated assistant message of the request, in the order the messages were produced. Empty when no message of the request had content to evaluate. */
        public Builder calls(List<AlignmentCallRecord> value) {
            Json.put(json, "calls", value);
            return this;
        }

        /** Sets {@code calls}. One record per evaluated assistant message of the request, in the order the messages were produced. Empty when no message of the request had content to evaluate. */
        public Builder calls(AlignmentCallRecord... values) {
            Json.put(json, "calls", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code calls}. One record per evaluated assistant message of the request, in the order the messages were produced. Empty when no message of the request had content to evaluate. */
        public Builder addCall(AlignmentCallRecord value) {
            Json.add(json, "calls", value);
            return this;
        }

        /** Adds one entry to {@code calls}. One record per evaluated assistant message of the request, in the order the messages were produced. Empty when no message of the request had content to evaluate. */
        public Builder addCall(AlignmentAllowedCallRecord value) {
            Json.add(json, "calls", AlignmentCallRecord.of(value));
            return this;
        }

        /** Adds one entry to {@code calls}. One record per evaluated assistant message of the request, in the order the messages were produced. Empty when no message of the request had content to evaluate. */
        public Builder addCall(AlignmentBlockedCallRecord value) {
            Json.add(json, "calls", AlignmentCallRecord.of(value));
            return this;
        }

        /** Adds one entry to {@code calls}. One record per evaluated assistant message of the request, in the order the messages were produced. Empty when no message of the request had content to evaluate. */
        public Builder addCall(AlignmentUnavailableCallRecord value) {
            Json.add(json, "calls", AlignmentCallRecord.of(value));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public Alignment build() {

            Json.require(json, "calls");

            return of(Json.copy(json));
        }
    }
}

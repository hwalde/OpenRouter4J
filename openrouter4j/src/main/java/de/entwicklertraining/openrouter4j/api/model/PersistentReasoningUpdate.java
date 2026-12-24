package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Renew the deadline without changing the preceding conversation.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class PersistentReasoningUpdate extends JsonValue {

    private PersistentReasoningUpdate(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PersistentReasoningUpdate of(Object raw) {
        return raw == null ? null : new PersistentReasoningUpdate(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "experimental") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code experimental}, {@code null} (a list or map: empty) when absent
     */
    public ExperimentalReasoning experimental() {
        return get("experimental", ExperimentalReasoning::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code experimental}.  */
        public Builder experimental(ExperimentalReasoning value) {
            Json.put(json, "experimental", value);
            return this;
        }

        /** Sets {@code experimental}.  */
        public Builder experimental(UnaryOperator<ExperimentalReasoning.Builder> spec) {
            Json.put(json, "experimental", spec.apply(ExperimentalReasoning.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code experimental}. */
        public Builder experimentalNull() {
            json.put("experimental", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public PersistentReasoningUpdate build() {

            Json.require(json, "experimental");

            return of(Json.copy(json));
        }
    }
}

package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Responses-only persistent reasoning. Replay all output items in order, including encrypted reasoning.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ExperimentalReasoning extends JsonValue {

    private ExperimentalReasoning(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ExperimentalReasoning of(Object raw) {
        return raw == null ? null : new ExperimentalReasoning(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "persistent") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code persistent}, {@code null} (a list or map: empty) when absent
     */
    public PersistentReasoning persistent() {
        return get("persistent", PersistentReasoning::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code persistent}.  */
        public Builder persistent(PersistentReasoning value) {
            Json.put(json, "persistent", value);
            return this;
        }

        /** Sets {@code persistent}.  */
        public Builder persistent(UnaryOperator<PersistentReasoning.Builder> spec) {
            Json.put(json, "persistent", spec.apply(PersistentReasoning.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ExperimentalReasoning build() {

            Json.require(json, "persistent");

            return of(Json.copy(json));
        }
    }
}

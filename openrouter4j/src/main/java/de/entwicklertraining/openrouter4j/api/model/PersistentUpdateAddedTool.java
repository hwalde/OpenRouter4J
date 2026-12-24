package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Tool added by a persistent reasoning configuration update.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class PersistentUpdateAddedTool extends JsonValue {

    private PersistentUpdateAddedTool(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PersistentUpdateAddedTool of(Object raw) {
        return raw == null ? null : new PersistentUpdateAddedTool(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "definition") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code definition}, {@code null} (a list or map: empty) when absent
     */
    public PersistentUpdateClockToolDefinition definition() {
        return get("definition", PersistentUpdateClockToolDefinition::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code definition}.  */
        public Builder definition(PersistentUpdateClockToolDefinition value) {
            Json.put(json, "definition", value);
            return this;
        }

        /** Sets {@code definition}.  */
        public Builder definition(UnaryOperator<PersistentUpdateClockToolDefinition.Builder> spec) {
            Json.put(json, "definition", spec.apply(PersistentUpdateClockToolDefinition.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public PersistentUpdateAddedTool build() {

            Json.require(json, "definition");

            return of(Json.copy(json));
        }
    }
}

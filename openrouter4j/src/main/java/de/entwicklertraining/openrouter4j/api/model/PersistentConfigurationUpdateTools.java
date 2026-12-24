package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Tool changes applied with a mid-session switch to persistent reasoning.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class PersistentConfigurationUpdateTools extends JsonValue {

    private PersistentConfigurationUpdateTools(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PersistentConfigurationUpdateTools of(Object raw) {
        return raw == null ? null : new PersistentConfigurationUpdateTools(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "add") && raw != null;
    }

    /**
     * Tools added from this point in the conversation onward.
     *
     * @return JSON field {@code add}, {@code null} (a list or map: empty) when absent
     */
    public List<PersistentUpdateAddedTool> add() {
        return getList("add", Json.list(PersistentUpdateAddedTool::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code add}. Tools added from this point in the conversation onward. */
        public Builder add(List<PersistentUpdateAddedTool> value) {
            Json.put(json, "add", value);
            return this;
        }

        /** Sets {@code add}. Tools added from this point in the conversation onward. */
        public Builder add(PersistentUpdateAddedTool... values) {
            Json.put(json, "add", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code add}. Tools added from this point in the conversation onward. */
        public Builder addAdd(PersistentUpdateAddedTool value) {
            Json.add(json, "add", value);
            return this;
        }

        /** Adds one entry to {@code add}. Tools added from this point in the conversation onward. */
        public Builder addAdd(UnaryOperator<PersistentUpdateAddedTool.Builder> spec) {
            Json.add(json, "add", spec.apply(PersistentUpdateAddedTool.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public PersistentConfigurationUpdateTools build() {

            Json.require(json, "add");

            return of(Json.copy(json));
        }
    }
}

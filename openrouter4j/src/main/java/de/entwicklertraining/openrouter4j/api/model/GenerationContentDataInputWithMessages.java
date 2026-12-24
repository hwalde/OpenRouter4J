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
public final class GenerationContentDataInputWithMessages extends JsonValue {

    private GenerationContentDataInputWithMessages(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static GenerationContentDataInputWithMessages of(Object raw) {
        return raw == null ? null : new GenerationContentDataInputWithMessages(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "messages") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code messages}, {@code null} (a list or map: empty) when absent
     */
    public List<Object> messages() {
        return getList("messages", Json.list(Json::any));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code messages}.  */
        public Builder messages(List<Object> value) {
            Json.put(json, "messages", value);
            return this;
        }

        /** Sets {@code messages}.  */
        public Builder messages(Object... values) {
            Json.put(json, "messages", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code messages}.  */
        public Builder addMessage(Object value) {
            Json.add(json, "messages", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public GenerationContentDataInputWithMessages build() {

            Json.require(json, "messages");

            return of(Json.copy(json));
        }
    }
}

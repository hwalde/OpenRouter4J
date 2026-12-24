package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Let GPT-6.3 Astra manage its time until the deadline. Requires the hosted clock instead of reasoning effort.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class PersistentReasoning extends JsonValue {

    private PersistentReasoning(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PersistentReasoning of(Object raw) {
        return raw == null ? null : new PersistentReasoning(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "deadline", "24h") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code deadline}, {@code null} (a list or map: empty) when absent
     */
    public String deadline() {
        return get("deadline", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("deadline", "24h");
        }

        /** Sets {@code deadline}.  */
        public Builder deadline(String value) {
            Json.put(json, "deadline", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public PersistentReasoning build() {

            Json.require(json, "deadline");

            return of(Json.copy(json));
        }
    }
}

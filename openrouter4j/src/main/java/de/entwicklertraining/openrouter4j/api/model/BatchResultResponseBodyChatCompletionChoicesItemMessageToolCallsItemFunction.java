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
public final class BatchResultResponseBodyChatCompletionChoicesItemMessageToolCallsItemFunction extends JsonValue {

    private BatchResultResponseBodyChatCompletionChoicesItemMessageToolCallsItemFunction(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchResultResponseBodyChatCompletionChoicesItemMessageToolCallsItemFunction of(Object raw) {
        return raw == null ? null : new BatchResultResponseBodyChatCompletionChoicesItemMessageToolCallsItemFunction(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "arguments") && Json.has(raw, "name") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code arguments}, {@code null} (a list or map: empty) when absent
     */
    public String arguments() {
        return get("arguments", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code arguments}.  */
        public Builder arguments(String value) {
            Json.put(json, "arguments", value);
            return this;
        }

        /** Sets {@code name}.  */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BatchResultResponseBodyChatCompletionChoicesItemMessageToolCallsItemFunction build() {

            Json.require(json, "arguments");

            Json.require(json, "name");

            return of(Json.copy(json));
        }
    }
}

package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Named tool choice for specific function
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatNamedToolChoice extends JsonValue {

    private ChatNamedToolChoice(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatNamedToolChoice of(Object raw) {
        return raw == null ? null : new ChatNamedToolChoice(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "function") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code function}, {@code null} (a list or map: empty) when absent
     */
    public ChatNamedToolChoiceFunction function() {
        return get("function", ChatNamedToolChoiceFunction::of);
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "function");
        }

        /** Sets {@code function}.  */
        public Builder function(ChatNamedToolChoiceFunction value) {
            Json.put(json, "function", value);
            return this;
        }

        /** Sets {@code function}.  */
        public Builder function(UnaryOperator<ChatNamedToolChoiceFunction.Builder> spec) {
            Json.put(json, "function", spec.apply(ChatNamedToolChoiceFunction.builder()).build());
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ChatNamedToolChoice build() {

            Json.require(json, "function");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

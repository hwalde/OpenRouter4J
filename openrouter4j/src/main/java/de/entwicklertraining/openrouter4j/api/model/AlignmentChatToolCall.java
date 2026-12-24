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
public final class AlignmentChatToolCall extends JsonValue {

    private AlignmentChatToolCall(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AlignmentChatToolCall of(Object raw) {
        return raw == null ? null : new AlignmentChatToolCall(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "function") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code function}, {@code null} (a list or map: empty) when absent
     */
    public AlignmentChatToolCallFunction function() {
        return get("function", AlignmentChatToolCallFunction::of);
    }

    /**
     *
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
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
        public Builder function(AlignmentChatToolCallFunction value) {
            Json.put(json, "function", value);
            return this;
        }

        /** Sets {@code function}.  */
        public Builder function(UnaryOperator<AlignmentChatToolCallFunction.Builder> spec) {
            Json.put(json, "function", spec.apply(AlignmentChatToolCallFunction.builder()).build());
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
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

        public AlignmentChatToolCall build() {

            Json.require(json, "function");

            Json.require(json, "id");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

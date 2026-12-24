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
public final class MessagesContentBlockDeltaEventDeltaThinkingDelta extends JsonValue {

    private MessagesContentBlockDeltaEventDeltaThinkingDelta(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesContentBlockDeltaEventDeltaThinkingDelta of(Object raw) {
        return raw == null ? null : new MessagesContentBlockDeltaEventDeltaThinkingDelta(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "thinking_delta") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code estimated_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long estimatedTokens() {
        return get("estimated_tokens", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code thinking}, {@code null} (a list or map: empty) when absent
     */
    public String thinking() {
        return get("thinking", Json::string);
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
            json.put("type", "thinking_delta");
        }

        /** Sets {@code estimated_tokens}.  */
        public Builder estimatedTokens(Long value) {
            Json.put(json, "estimated_tokens", value);
            return this;
        }

        /** Sets {@code estimated_tokens}.  */
        public Builder estimatedTokens(long value) {
            Json.put(json, "estimated_tokens", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code estimated_tokens}. */
        public Builder estimatedTokensNull() {
            json.put("estimated_tokens", JSONObject.NULL);
            return this;
        }

        /** Sets {@code thinking}.  */
        public Builder thinking(String value) {
            Json.put(json, "thinking", value);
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

        public MessagesContentBlockDeltaEventDeltaThinkingDelta build() {

            Json.require(json, "thinking");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

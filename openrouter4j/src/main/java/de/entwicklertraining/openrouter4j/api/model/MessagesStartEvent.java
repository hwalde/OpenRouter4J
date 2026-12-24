package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Event sent at the start of a streaming message
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class MessagesStartEvent extends JsonValue {

    private MessagesStartEvent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesStartEvent of(Object raw) {
        return raw == null ? null : new MessagesStartEvent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "message_start") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code message}, {@code null} (a list or map: empty) when absent
     */
    public MessagesStartEventMessage message() {
        return get("message", MessagesStartEventMessage::of);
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
            json.put("type", "message_start");
        }

        /** Sets {@code message}.  */
        public Builder message(MessagesStartEventMessage value) {
            Json.put(json, "message", value);
            return this;
        }

        /** Sets {@code message}.  */
        public Builder message(UnaryOperator<MessagesStartEventMessage.Builder> spec) {
            Json.put(json, "message", spec.apply(MessagesStartEventMessage.builder()).build());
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

        public MessagesStartEvent build() {

            Json.require(json, "message");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

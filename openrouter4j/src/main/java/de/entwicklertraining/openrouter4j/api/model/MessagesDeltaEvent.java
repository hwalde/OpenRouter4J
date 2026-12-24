package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Event sent when the message metadata changes (e.g., stop_reason)
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class MessagesDeltaEvent extends JsonValue {

    private MessagesDeltaEvent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesDeltaEvent of(Object raw) {
        return raw == null ? null : new MessagesDeltaEvent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "message_delta") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code delta}, {@code null} (a list or map: empty) when absent
     */
    public MessagesDeltaEventDelta delta() {
        return get("delta", MessagesDeltaEventDelta::of);
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code usage}, {@code null} (a list or map: empty) when absent
     */
    public MessagesDeltaEventUsage usage() {
        return get("usage", MessagesDeltaEventUsage::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "message_delta");
        }

        /** Sets {@code delta}.  */
        public Builder delta(MessagesDeltaEventDelta value) {
            Json.put(json, "delta", value);
            return this;
        }

        /** Sets {@code delta}.  */
        public Builder delta(UnaryOperator<MessagesDeltaEventDelta.Builder> spec) {
            Json.put(json, "delta", spec.apply(MessagesDeltaEventDelta.builder()).build());
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets {@code usage}.  */
        public Builder usage(MessagesDeltaEventUsage value) {
            Json.put(json, "usage", value);
            return this;
        }

        /** Sets {@code usage}.  */
        public Builder usage(UnaryOperator<MessagesDeltaEventUsage.Builder> spec) {
            Json.put(json, "usage", spec.apply(MessagesDeltaEventUsage.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public MessagesDeltaEvent build() {

            Json.require(json, "delta");

            Json.require(json, "type");

            Json.require(json, "usage");

            return of(Json.copy(json));
        }
    }
}

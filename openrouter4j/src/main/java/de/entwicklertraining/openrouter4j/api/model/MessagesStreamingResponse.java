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
public final class MessagesStreamingResponse extends JsonValue {

    private MessagesStreamingResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesStreamingResponse of(Object raw) {
        return raw == null ? null : new MessagesStreamingResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "data") && Json.has(raw, "event") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public MessagesStreamEvents data() {
        return get("data", MessagesStreamEvents::of);
    }

    /**
     *
     *
     * @return JSON field {@code event}, {@code null} (a list or map: empty) when absent
     */
    public String event() {
        return get("event", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code data}.  */
        public Builder data(MessagesStreamEvents value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(MessagesStartEvent value) {
            Json.put(json, "data", MessagesStreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(MessagesDeltaEvent value) {
            Json.put(json, "data", MessagesStreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(MessagesStopEvent value) {
            Json.put(json, "data", MessagesStreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(MessagesContentBlockStartEvent value) {
            Json.put(json, "data", MessagesStreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(MessagesContentBlockDeltaEvent value) {
            Json.put(json, "data", MessagesStreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(MessagesContentBlockStopEvent value) {
            Json.put(json, "data", MessagesStreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(MessagesPingEvent value) {
            Json.put(json, "data", MessagesStreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(MessagesErrorEvent value) {
            Json.put(json, "data", MessagesStreamEvents.of(value));
            return this;
        }

        /** Sets {@code event}.  */
        public Builder event(String value) {
            Json.put(json, "event", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public MessagesStreamingResponse build() {

            Json.require(json, "data");

            Json.require(json, "event");

            return of(Json.copy(json));
        }
    }
}

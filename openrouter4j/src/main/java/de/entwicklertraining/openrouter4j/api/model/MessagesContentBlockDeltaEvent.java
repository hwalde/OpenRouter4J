package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Event sent when content is added to a content block
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class MessagesContentBlockDeltaEvent extends JsonValue {

    private MessagesContentBlockDeltaEvent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesContentBlockDeltaEvent of(Object raw) {
        return raw == null ? null : new MessagesContentBlockDeltaEvent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "content_block_delta") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code delta}, {@code null} (a list or map: empty) when absent
     */
    public MessagesContentBlockDeltaEventDelta delta() {
        return get("delta", MessagesContentBlockDeltaEventDelta::of);
    }

    /**
     *
     *
     * @return JSON field {@code index}, {@code null} (a list or map: empty) when absent
     */
    public Long index() {
        return get("index", Json::integer);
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
            json.put("type", "content_block_delta");
        }

        /** Sets {@code delta}.  */
        public Builder delta(MessagesContentBlockDeltaEventDelta value) {
            Json.put(json, "delta", value);
            return this;
        }

        /** Sets {@code delta}.  */
        public Builder delta(MessagesContentBlockDeltaEventDeltaTextDelta value) {
            Json.put(json, "delta", MessagesContentBlockDeltaEventDelta.of(value));
            return this;
        }

        /** Sets {@code delta}.  */
        public Builder delta(MessagesContentBlockDeltaEventDeltaInputJsonDelta value) {
            Json.put(json, "delta", MessagesContentBlockDeltaEventDelta.of(value));
            return this;
        }

        /** Sets {@code delta}.  */
        public Builder delta(MessagesContentBlockDeltaEventDeltaThinkingDelta value) {
            Json.put(json, "delta", MessagesContentBlockDeltaEventDelta.of(value));
            return this;
        }

        /** Sets {@code delta}.  */
        public Builder delta(MessagesContentBlockDeltaEventDeltaSignatureDelta value) {
            Json.put(json, "delta", MessagesContentBlockDeltaEventDelta.of(value));
            return this;
        }

        /** Sets {@code delta}.  */
        public Builder delta(MessagesContentBlockDeltaEventDeltaCitationsDelta value) {
            Json.put(json, "delta", MessagesContentBlockDeltaEventDelta.of(value));
            return this;
        }

        /** Sets {@code delta}.  */
        public Builder delta(MessagesContentBlockDeltaEventDeltaCompactionDelta value) {
            Json.put(json, "delta", MessagesContentBlockDeltaEventDelta.of(value));
            return this;
        }

        /** Sets {@code index}.  */
        public Builder index(Long value) {
            Json.put(json, "index", value);
            return this;
        }

        /** Sets {@code index}.  */
        public Builder index(long value) {
            Json.put(json, "index", value);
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

        public MessagesContentBlockDeltaEvent build() {

            Json.require(json, "delta");

            Json.require(json, "index");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

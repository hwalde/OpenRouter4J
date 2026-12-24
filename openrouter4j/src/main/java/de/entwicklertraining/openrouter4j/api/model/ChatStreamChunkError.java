package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Error information
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatStreamChunkError extends JsonValue {

    private ChatStreamChunkError(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatStreamChunkError of(Object raw) {
        return raw == null ? null : new ChatStreamChunkError(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "code") && Json.has(raw, "message") && raw != null;
    }

    /**
     * Error code
     *
     * @return JSON field {@code code}, {@code null} (a list or map: empty) when absent
     */
    public Long code() {
        return get("code", Json::integer);
    }

    /**
     * Error message
     *
     * @return JSON field {@code message}, {@code null} (a list or map: empty) when absent
     */
    public String message() {
        return get("message", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code metadata}, {@code null} (a list or map: empty) when absent
     */
    public ChatStreamChunkErrorMetadata metadata() {
        return get("metadata", ChatStreamChunkErrorMetadata::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code code}. Error code */
        public Builder code(Long value) {
            Json.put(json, "code", value);
            return this;
        }

        /** Sets {@code code}. Error code */
        public Builder code(long value) {
            Json.put(json, "code", value);
            return this;
        }

        /** Sets {@code message}. Error message */
        public Builder message(String value) {
            Json.put(json, "message", value);
            return this;
        }

        /** Sets {@code metadata}.  */
        public Builder metadata(ChatStreamChunkErrorMetadata value) {
            Json.put(json, "metadata", value);
            return this;
        }

        /** Sets {@code metadata}.  */
        public Builder metadata(UnaryOperator<ChatStreamChunkErrorMetadata.Builder> spec) {
            Json.put(json, "metadata", spec.apply(ChatStreamChunkErrorMetadata.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ChatStreamChunkError build() {

            Json.require(json, "code");

            Json.require(json, "message");

            return of(Json.copy(json));
        }
    }
}

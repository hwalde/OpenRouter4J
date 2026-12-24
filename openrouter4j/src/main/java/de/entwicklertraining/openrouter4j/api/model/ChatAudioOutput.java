package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Audio output data or reference
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatAudioOutput extends JsonValue {

    private ChatAudioOutput(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatAudioOutput of(Object raw) {
        return raw == null ? null : new ChatAudioOutput(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Base64 encoded audio data
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public String data() {
        return get("data", Json::string);
    }

    /**
     * Audio expiration timestamp
     *
     * @return JSON field {@code expires_at}, {@code null} (a list or map: empty) when absent
     */
    public Long expiresAt() {
        return get("expires_at", Json::integer);
    }

    /**
     * Audio output identifier
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * Audio transcript
     *
     * @return JSON field {@code transcript}, {@code null} (a list or map: empty) when absent
     */
    public String transcript() {
        return get("transcript", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code data}. Base64 encoded audio data */
        public Builder data(String value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code expires_at}. Audio expiration timestamp */
        public Builder expiresAt(Long value) {
            Json.put(json, "expires_at", value);
            return this;
        }

        /** Sets {@code expires_at}. Audio expiration timestamp */
        public Builder expiresAt(long value) {
            Json.put(json, "expires_at", value);
            return this;
        }

        /** Sets {@code id}. Audio output identifier */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code transcript}. Audio transcript */
        public Builder transcript(String value) {
            Json.put(json, "transcript", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ChatAudioOutput build() {

            return of(Json.copy(json));
        }
    }
}

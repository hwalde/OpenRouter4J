package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The audio of the withheld message: its `id` and `transcript`. The plugin does not retain `data` or `expires_at`.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class AlignmentChatAudio extends JsonValue {

    private AlignmentChatAudio(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AlignmentChatAudio of(Object raw) {
        return raw == null ? null : new AlignmentChatAudio(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "transcript") && raw != null;
    }

    /**
     * The provider id of the audio.
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * The transcript of the audio.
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

        /** Sets {@code id}. The provider id of the audio. */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code transcript}. The transcript of the audio. */
        public Builder transcript(String value) {
            Json.put(json, "transcript", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public AlignmentChatAudio build() {

            Json.require(json, "transcript");

            return of(Json.copy(json));
        }
    }
}

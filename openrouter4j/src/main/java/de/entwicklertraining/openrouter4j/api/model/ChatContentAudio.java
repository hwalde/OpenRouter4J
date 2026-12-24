package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Audio input content part. Supported audio formats vary by provider.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatContentAudio extends JsonValue {

    private ChatContentAudio(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatContentAudio of(Object raw) {
        return raw == null ? null : new ChatContentAudio(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "input_audio") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code input_audio}, {@code null} (a list or map: empty) when absent
     */
    public ChatContentAudioInputAudio inputAudio() {
        return get("input_audio", ChatContentAudioInputAudio::of);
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
            json.put("type", "input_audio");
        }

        /** Sets {@code input_audio}.  */
        public Builder inputAudio(ChatContentAudioInputAudio value) {
            Json.put(json, "input_audio", value);
            return this;
        }

        /** Sets {@code input_audio}.  */
        public Builder inputAudio(UnaryOperator<ChatContentAudioInputAudio.Builder> spec) {
            Json.put(json, "input_audio", spec.apply(ChatContentAudioInputAudio.builder()).build());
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

        public ChatContentAudio build() {

            Json.require(json, "input_audio");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

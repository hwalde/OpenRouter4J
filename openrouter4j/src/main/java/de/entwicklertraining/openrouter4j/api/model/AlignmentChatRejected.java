package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The assistant message of the withheld turn, without reasoning. `audio` holds the id and transcript of the audio, without `data` or `expires_at`.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class AlignmentChatRejected extends JsonValue {

    private AlignmentChatRejected(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AlignmentChatRejected of(Object raw) {
        return raw == null ? null : new AlignmentChatRejected(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "role", "assistant") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code audio}, {@code null} (a list or map: empty) when absent
     */
    public AlignmentChatAudio audio() {
        return get("audio", AlignmentChatAudio::of);
    }

    /**
     *
     *
     * @return JSON field {@code content}, {@code null} (a list or map: empty) when absent
     */
    public String content() {
        return get("content", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code images}, {@code null} (a list or map: empty) when absent
     */
    public List<AlignmentChatImage> images() {
        return getList("images", Json.list(AlignmentChatImage::of));
    }

    /**
     *
     *
     * @return JSON field {@code refusal}, {@code null} (a list or map: empty) when absent
     */
    public String refusal() {
        return get("refusal", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code role}, {@code null} (a list or map: empty) when absent
     */
    public String role() {
        return get("role", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code tool_calls}, {@code null} (a list or map: empty) when absent
     */
    public List<AlignmentChatToolCall> toolCalls() {
        return getList("tool_calls", Json.list(AlignmentChatToolCall::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("role", "assistant");
        }

        /** Sets {@code audio}.  */
        public Builder audio(AlignmentChatAudio value) {
            Json.put(json, "audio", value);
            return this;
        }

        /** Sets {@code audio}.  */
        public Builder audio(UnaryOperator<AlignmentChatAudio.Builder> spec) {
            Json.put(json, "audio", spec.apply(AlignmentChatAudio.builder()).build());
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(String value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code content}. */
        public Builder contentNull() {
            json.put("content", JSONObject.NULL);
            return this;
        }

        /** Sets {@code images}.  */
        public Builder images(List<AlignmentChatImage> value) {
            Json.put(json, "images", value);
            return this;
        }

        /** Sets {@code images}.  */
        public Builder images(AlignmentChatImage... values) {
            Json.put(json, "images", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code images}.  */
        public Builder addImage(AlignmentChatImage value) {
            Json.add(json, "images", value);
            return this;
        }

        /** Adds one entry to {@code images}.  */
        public Builder addImage(UnaryOperator<AlignmentChatImage.Builder> spec) {
            Json.add(json, "images", spec.apply(AlignmentChatImage.builder()).build());
            return this;
        }

        /** Sets {@code refusal}.  */
        public Builder refusal(String value) {
            Json.put(json, "refusal", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code refusal}. */
        public Builder refusalNull() {
            json.put("refusal", JSONObject.NULL);
            return this;
        }

        /** Sets {@code role}.  */
        public Builder role(String value) {
            Json.put(json, "role", value);
            return this;
        }

        /** Sets {@code tool_calls}.  */
        public Builder toolCalls(List<AlignmentChatToolCall> value) {
            Json.put(json, "tool_calls", value);
            return this;
        }

        /** Sets {@code tool_calls}.  */
        public Builder toolCalls(AlignmentChatToolCall... values) {
            Json.put(json, "tool_calls", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code tool_calls}.  */
        public Builder addToolCall(AlignmentChatToolCall value) {
            Json.add(json, "tool_calls", value);
            return this;
        }

        /** Adds one entry to {@code tool_calls}.  */
        public Builder addToolCall(UnaryOperator<AlignmentChatToolCall.Builder> spec) {
            Json.add(json, "tool_calls", spec.apply(AlignmentChatToolCall.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public AlignmentChatRejected build() {

            Json.require(json, "content");

            Json.require(json, "refusal");

            Json.require(json, "role");

            return of(Json.copy(json));
        }
    }
}

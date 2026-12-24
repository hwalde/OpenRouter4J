package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Assistant message for requests and responses
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatAssistantMessage extends JsonValue {

    private ChatAssistantMessage(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatAssistantMessage of(Object raw) {
        return raw == null ? null : new ChatAssistantMessage(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "role", "assistant") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code audio}, {@code null} (a list or map: empty) when absent
     */
    public ChatAudioOutput audio() {
        return get("audio", ChatAudioOutput::of);
    }

    /**
     *
     *
     * @return JSON field {@code content}, {@code null} (a list or map: empty) when absent
     */
    public ChatAssistantMessageContent content() {
        return get("content", ChatAssistantMessageContent::of);
    }

    /**
     * Generated images from image generation models
     *
     * @return JSON field {@code images}, {@code null} (a list or map: empty) when absent
     */
    public List<ChatAssistantImagesItem> images() {
        return getList("images", Json.list(ChatAssistantImagesItem::of));
    }

    /**
     * Model that generated this assistant message
     *
     * @return JSON field {@code model}, {@code null} (a list or map: empty) when absent
     */
    public String model() {
        return get("model", Json::string);
    }

    /**
     * Optional name for the assistant
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     * Reasoning output
     *
     * @return JSON field {@code reasoning}, {@code null} (a list or map: empty) when absent
     */
    public String reasoning() {
        return get("reasoning", Json::string);
    }

    /**
     * Reasoning details for extended thinking models
     *
     * @return JSON field {@code reasoning_details}, {@code null} (a list or map: empty) when absent
     */
    public List<ReasoningDetailUnion> reasoningDetails() {
        return getList("reasoning_details", Json.list(ReasoningDetailUnion::of));
    }

    /**
     * Refusal message if content was refused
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
     * Tool calls made by the assistant
     *
     * @return JSON field {@code tool_calls}, {@code null} (a list or map: empty) when absent
     */
    public List<ChatToolCall> toolCalls() {
        return getList("tool_calls", Json.list(ChatToolCall::of));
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
        public Builder audio(ChatAudioOutput value) {
            Json.put(json, "audio", value);
            return this;
        }

        /** Sets {@code audio}.  */
        public Builder audio(UnaryOperator<ChatAudioOutput.Builder> spec) {
            Json.put(json, "audio", spec.apply(ChatAudioOutput.builder()).build());
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(ChatAssistantMessageContent value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(String value) {
            Json.put(json, "content", ChatAssistantMessageContent.of(value));
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(List<ChatContentItems> value) {
            Json.put(json, "content", ChatAssistantMessageContent.ofListChatContentItems(value));
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(ChatContentItems... values) {
            Json.put(json, "content", ChatAssistantMessageContent.ofListChatContentItems(java.util.Arrays.asList(values)));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code content}. */
        public Builder contentNull() {
            json.put("content", JSONObject.NULL);
            return this;
        }

        /** Sets {@code images}. Generated images from image generation models */
        public Builder images(List<ChatAssistantImagesItem> value) {
            Json.put(json, "images", value);
            return this;
        }

        /** Sets {@code images}. Generated images from image generation models */
        public Builder images(ChatAssistantImagesItem... values) {
            Json.put(json, "images", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code images}. Generated images from image generation models */
        public Builder addImage(ChatAssistantImagesItem value) {
            Json.add(json, "images", value);
            return this;
        }

        /** Adds one entry to {@code images}. Generated images from image generation models */
        public Builder addImage(UnaryOperator<ChatAssistantImagesItem.Builder> spec) {
            Json.add(json, "images", spec.apply(ChatAssistantImagesItem.builder()).build());
            return this;
        }

        /** Sets {@code model}. Model that generated this assistant message */
        public Builder model(String value) {
            Json.put(json, "model", value);
            return this;
        }

        /** Sets {@code name}. Optional name for the assistant */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code reasoning}. Reasoning output */
        public Builder reasoning(String value) {
            Json.put(json, "reasoning", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code reasoning}. */
        public Builder reasoningNull() {
            json.put("reasoning", JSONObject.NULL);
            return this;
        }

        /** Sets {@code reasoning_details}. Reasoning details for extended thinking models */
        public Builder reasoningDetails(List<ReasoningDetailUnion> value) {
            Json.put(json, "reasoning_details", value);
            return this;
        }

        /** Sets {@code reasoning_details}. Reasoning details for extended thinking models */
        public Builder reasoningDetails(ReasoningDetailUnion... values) {
            Json.put(json, "reasoning_details", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code reasoning_details}. Reasoning details for extended thinking models */
        public Builder addReasoningDetail(ReasoningDetailUnion value) {
            Json.add(json, "reasoning_details", value);
            return this;
        }

        /** Adds one entry to {@code reasoning_details}. Reasoning details for extended thinking models */
        public Builder addReasoningDetail(ReasoningDetailSummary value) {
            Json.add(json, "reasoning_details", ReasoningDetailUnion.of(value));
            return this;
        }

        /** Adds one entry to {@code reasoning_details}. Reasoning details for extended thinking models */
        public Builder addReasoningDetail(ReasoningDetailEncrypted value) {
            Json.add(json, "reasoning_details", ReasoningDetailUnion.of(value));
            return this;
        }

        /** Adds one entry to {@code reasoning_details}. Reasoning details for extended thinking models */
        public Builder addReasoningDetail(ReasoningDetailText value) {
            Json.add(json, "reasoning_details", ReasoningDetailUnion.of(value));
            return this;
        }

        /** Adds one entry to {@code reasoning_details}. Reasoning details for extended thinking models */
        public Builder addReasoningDetail(ReasoningDetailServerToolCall value) {
            Json.add(json, "reasoning_details", ReasoningDetailUnion.of(value));
            return this;
        }

        /** Sets {@code refusal}. Refusal message if content was refused */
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

        /** Sets {@code tool_calls}. Tool calls made by the assistant */
        public Builder toolCalls(List<ChatToolCall> value) {
            Json.put(json, "tool_calls", value);
            return this;
        }

        /** Sets {@code tool_calls}. Tool calls made by the assistant */
        public Builder toolCalls(ChatToolCall... values) {
            Json.put(json, "tool_calls", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code tool_calls}. Tool calls made by the assistant */
        public Builder addToolCall(ChatToolCall value) {
            Json.add(json, "tool_calls", value);
            return this;
        }

        /** Adds one entry to {@code tool_calls}. Tool calls made by the assistant */
        public Builder addToolCall(UnaryOperator<ChatToolCall.Builder> spec) {
            Json.add(json, "tool_calls", spec.apply(ChatToolCall.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ChatAssistantMessage build() {

            Json.require(json, "role");

            return of(Json.copy(json));
        }
    }
}

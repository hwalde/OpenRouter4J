package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Event sent when a new content block starts
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class MessagesContentBlockStartEvent extends JsonValue {

    private MessagesContentBlockStartEvent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesContentBlockStartEvent of(Object raw) {
        return raw == null ? null : new MessagesContentBlockStartEvent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "content_block_start") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code content_block}, {@code null} (a list or map: empty) when absent
     */
    public MessagesContentBlockStartEventContentBlock contentBlock() {
        return get("content_block", MessagesContentBlockStartEventContentBlock::of);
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
            json.put("type", "content_block_start");
        }

        /** Sets {@code content_block}.  */
        public Builder contentBlock(MessagesContentBlockStartEventContentBlock value) {
            Json.put(json, "content_block", value);
            return this;
        }

        /** Sets {@code content_block}.  */
        public Builder contentBlock(AnthropicTextBlock value) {
            Json.put(json, "content_block", MessagesContentBlockStartEventContentBlock.of(value));
            return this;
        }

        /** Sets {@code content_block}.  */
        public Builder contentBlock(AnthropicToolUseBlock value) {
            Json.put(json, "content_block", MessagesContentBlockStartEventContentBlock.of(value));
            return this;
        }

        /** Sets {@code content_block}.  */
        public Builder contentBlock(AnthropicThinkingBlock value) {
            Json.put(json, "content_block", MessagesContentBlockStartEventContentBlock.of(value));
            return this;
        }

        /** Sets {@code content_block}.  */
        public Builder contentBlock(AnthropicRedactedThinkingBlock value) {
            Json.put(json, "content_block", MessagesContentBlockStartEventContentBlock.of(value));
            return this;
        }

        /** Sets {@code content_block}.  */
        public Builder contentBlock(ORAnthropicServerToolUseBlock value) {
            Json.put(json, "content_block", MessagesContentBlockStartEventContentBlock.of(value));
            return this;
        }

        /** Sets {@code content_block}.  */
        public Builder contentBlock(AnthropicWebSearchToolResult value) {
            Json.put(json, "content_block", MessagesContentBlockStartEventContentBlock.of(value));
            return this;
        }

        /** Sets {@code content_block}.  */
        public Builder contentBlock(AnthropicWebFetchToolResult value) {
            Json.put(json, "content_block", MessagesContentBlockStartEventContentBlock.of(value));
            return this;
        }

        /** Sets {@code content_block}.  */
        public Builder contentBlock(AnthropicCodeExecutionToolResult value) {
            Json.put(json, "content_block", MessagesContentBlockStartEventContentBlock.of(value));
            return this;
        }

        /** Sets {@code content_block}.  */
        public Builder contentBlock(AnthropicBashCodeExecutionToolResult value) {
            Json.put(json, "content_block", MessagesContentBlockStartEventContentBlock.of(value));
            return this;
        }

        /** Sets {@code content_block}.  */
        public Builder contentBlock(AnthropicTextEditorCodeExecutionToolResult value) {
            Json.put(json, "content_block", MessagesContentBlockStartEventContentBlock.of(value));
            return this;
        }

        /** Sets {@code content_block}.  */
        public Builder contentBlock(AnthropicToolSearchToolResult value) {
            Json.put(json, "content_block", MessagesContentBlockStartEventContentBlock.of(value));
            return this;
        }

        /** Sets {@code content_block}.  */
        public Builder contentBlock(AnthropicContainerUpload value) {
            Json.put(json, "content_block", MessagesContentBlockStartEventContentBlock.of(value));
            return this;
        }

        /** Sets {@code content_block}.  */
        public Builder contentBlock(AnthropicCompactionBlock value) {
            Json.put(json, "content_block", MessagesContentBlockStartEventContentBlock.of(value));
            return this;
        }

        /** Sets {@code content_block}.  */
        public Builder contentBlock(AnthropicAdvisorToolResult value) {
            Json.put(json, "content_block", MessagesContentBlockStartEventContentBlock.of(value));
            return this;
        }

        /** Sets {@code content_block}.  */
        public Builder contentBlock(ORAnthropicShellToolResult value) {
            Json.put(json, "content_block", MessagesContentBlockStartEventContentBlock.of(value));
            return this;
        }

        /** Sets {@code content_block}.  */
        public Builder contentBlock(ORAnthropicBashToolResult value) {
            Json.put(json, "content_block", MessagesContentBlockStartEventContentBlock.of(value));
            return this;
        }

        /** Sets {@code content_block}.  */
        public Builder contentBlock(ORAnthropicToolSearchResult value) {
            Json.put(json, "content_block", MessagesContentBlockStartEventContentBlock.of(value));
            return this;
        }

        /** Sets {@code content_block}.  */
        public Builder contentBlock(MessagesContentBlockStartEventContentBlockCompaction value) {
            Json.put(json, "content_block", MessagesContentBlockStartEventContentBlock.of(value));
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

        public MessagesContentBlockStartEvent build() {

            Json.require(json, "content_block");

            Json.require(json, "index");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

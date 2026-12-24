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
public final class MessagesContentBlockStartEventContentBlock extends JsonValue {

    private MessagesContentBlockStartEventContentBlock(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesContentBlockStartEventContentBlock of(Object raw) {
        return raw == null ? null : new MessagesContentBlockStartEventContentBlock(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code AnthropicTextBlock} form. */
    public static MessagesContentBlockStartEventContentBlock of(AnthropicTextBlock value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicTextBlock}, or {@code null} when it has another form */
    public AnthropicTextBlock asAnthropicTextBlock() {
        return Json.<AnthropicTextBlock>as(raw(), AnthropicTextBlock::matches, AnthropicTextBlock::of);
    }

    /** Creates this value from its {@code AnthropicToolUseBlock} form. */
    public static MessagesContentBlockStartEventContentBlock of(AnthropicToolUseBlock value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicToolUseBlock}, or {@code null} when it has another form */
    public AnthropicToolUseBlock asAnthropicToolUseBlock() {
        return Json.<AnthropicToolUseBlock>as(raw(), AnthropicToolUseBlock::matches, AnthropicToolUseBlock::of);
    }

    /** Creates this value from its {@code AnthropicThinkingBlock} form. */
    public static MessagesContentBlockStartEventContentBlock of(AnthropicThinkingBlock value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicThinkingBlock}, or {@code null} when it has another form */
    public AnthropicThinkingBlock asAnthropicThinkingBlock() {
        return Json.<AnthropicThinkingBlock>as(raw(), AnthropicThinkingBlock::matches, AnthropicThinkingBlock::of);
    }

    /** Creates this value from its {@code AnthropicRedactedThinkingBlock} form. */
    public static MessagesContentBlockStartEventContentBlock of(AnthropicRedactedThinkingBlock value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicRedactedThinkingBlock}, or {@code null} when it has another form */
    public AnthropicRedactedThinkingBlock asAnthropicRedactedThinkingBlock() {
        return Json.<AnthropicRedactedThinkingBlock>as(raw(), AnthropicRedactedThinkingBlock::matches, AnthropicRedactedThinkingBlock::of);
    }

    /** Creates this value from its {@code ORAnthropicServerToolUseBlock} form. */
    public static MessagesContentBlockStartEventContentBlock of(ORAnthropicServerToolUseBlock value) {
        return of((Object) value);
    }

    /** @return this value as {@code ORAnthropicServerToolUseBlock}, or {@code null} when it has another form */
    public ORAnthropicServerToolUseBlock asORAnthropicServerToolUseBlock() {
        return Json.<ORAnthropicServerToolUseBlock>as(raw(), ORAnthropicServerToolUseBlock::matches, ORAnthropicServerToolUseBlock::of);
    }

    /** Creates this value from its {@code AnthropicWebSearchToolResult} form. */
    public static MessagesContentBlockStartEventContentBlock of(AnthropicWebSearchToolResult value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicWebSearchToolResult}, or {@code null} when it has another form */
    public AnthropicWebSearchToolResult asAnthropicWebSearchToolResult() {
        return Json.<AnthropicWebSearchToolResult>as(raw(), AnthropicWebSearchToolResult::matches, AnthropicWebSearchToolResult::of);
    }

    /** Creates this value from its {@code AnthropicWebFetchToolResult} form. */
    public static MessagesContentBlockStartEventContentBlock of(AnthropicWebFetchToolResult value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicWebFetchToolResult}, or {@code null} when it has another form */
    public AnthropicWebFetchToolResult asAnthropicWebFetchToolResult() {
        return Json.<AnthropicWebFetchToolResult>as(raw(), AnthropicWebFetchToolResult::matches, AnthropicWebFetchToolResult::of);
    }

    /** Creates this value from its {@code AnthropicCodeExecutionToolResult} form. */
    public static MessagesContentBlockStartEventContentBlock of(AnthropicCodeExecutionToolResult value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicCodeExecutionToolResult}, or {@code null} when it has another form */
    public AnthropicCodeExecutionToolResult asAnthropicCodeExecutionToolResult() {
        return Json.<AnthropicCodeExecutionToolResult>as(raw(), AnthropicCodeExecutionToolResult::matches, AnthropicCodeExecutionToolResult::of);
    }

    /** Creates this value from its {@code AnthropicBashCodeExecutionToolResult} form. */
    public static MessagesContentBlockStartEventContentBlock of(AnthropicBashCodeExecutionToolResult value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicBashCodeExecutionToolResult}, or {@code null} when it has another form */
    public AnthropicBashCodeExecutionToolResult asAnthropicBashCodeExecutionToolResult() {
        return Json.<AnthropicBashCodeExecutionToolResult>as(raw(), AnthropicBashCodeExecutionToolResult::matches, AnthropicBashCodeExecutionToolResult::of);
    }

    /** Creates this value from its {@code AnthropicTextEditorCodeExecutionToolResult} form. */
    public static MessagesContentBlockStartEventContentBlock of(AnthropicTextEditorCodeExecutionToolResult value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicTextEditorCodeExecutionToolResult}, or {@code null} when it has another form */
    public AnthropicTextEditorCodeExecutionToolResult asAnthropicTextEditorCodeExecutionToolResult() {
        return Json.<AnthropicTextEditorCodeExecutionToolResult>as(raw(), AnthropicTextEditorCodeExecutionToolResult::matches, AnthropicTextEditorCodeExecutionToolResult::of);
    }

    /** Creates this value from its {@code AnthropicToolSearchToolResult} form. */
    public static MessagesContentBlockStartEventContentBlock of(AnthropicToolSearchToolResult value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicToolSearchToolResult}, or {@code null} when it has another form */
    public AnthropicToolSearchToolResult asAnthropicToolSearchToolResult() {
        return Json.<AnthropicToolSearchToolResult>as(raw(), AnthropicToolSearchToolResult::matches, AnthropicToolSearchToolResult::of);
    }

    /** Creates this value from its {@code AnthropicContainerUpload} form. */
    public static MessagesContentBlockStartEventContentBlock of(AnthropicContainerUpload value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicContainerUpload}, or {@code null} when it has another form */
    public AnthropicContainerUpload asAnthropicContainerUpload() {
        return Json.<AnthropicContainerUpload>as(raw(), AnthropicContainerUpload::matches, AnthropicContainerUpload::of);
    }

    /** Creates this value from its {@code AnthropicCompactionBlock} form. */
    public static MessagesContentBlockStartEventContentBlock of(AnthropicCompactionBlock value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicCompactionBlock}, or {@code null} when it has another form */
    public AnthropicCompactionBlock asAnthropicCompactionBlock() {
        return Json.<AnthropicCompactionBlock>as(raw(), AnthropicCompactionBlock::matches, AnthropicCompactionBlock::of);
    }

    /** Creates this value from its {@code AnthropicAdvisorToolResult} form. */
    public static MessagesContentBlockStartEventContentBlock of(AnthropicAdvisorToolResult value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicAdvisorToolResult}, or {@code null} when it has another form */
    public AnthropicAdvisorToolResult asAnthropicAdvisorToolResult() {
        return Json.<AnthropicAdvisorToolResult>as(raw(), AnthropicAdvisorToolResult::matches, AnthropicAdvisorToolResult::of);
    }

    /** Creates this value from its {@code ORAnthropicShellToolResult} form. */
    public static MessagesContentBlockStartEventContentBlock of(ORAnthropicShellToolResult value) {
        return of((Object) value);
    }

    /** @return this value as {@code ORAnthropicShellToolResult}, or {@code null} when it has another form */
    public ORAnthropicShellToolResult asORAnthropicShellToolResult() {
        return Json.<ORAnthropicShellToolResult>as(raw(), ORAnthropicShellToolResult::matches, ORAnthropicShellToolResult::of);
    }

    /** Creates this value from its {@code ORAnthropicBashToolResult} form. */
    public static MessagesContentBlockStartEventContentBlock of(ORAnthropicBashToolResult value) {
        return of((Object) value);
    }

    /** @return this value as {@code ORAnthropicBashToolResult}, or {@code null} when it has another form */
    public ORAnthropicBashToolResult asORAnthropicBashToolResult() {
        return Json.<ORAnthropicBashToolResult>as(raw(), ORAnthropicBashToolResult::matches, ORAnthropicBashToolResult::of);
    }

    /** Creates this value from its {@code ORAnthropicToolSearchResult} form. */
    public static MessagesContentBlockStartEventContentBlock of(ORAnthropicToolSearchResult value) {
        return of((Object) value);
    }

    /** @return this value as {@code ORAnthropicToolSearchResult}, or {@code null} when it has another form */
    public ORAnthropicToolSearchResult asORAnthropicToolSearchResult() {
        return Json.<ORAnthropicToolSearchResult>as(raw(), ORAnthropicToolSearchResult::matches, ORAnthropicToolSearchResult::of);
    }

    /** Creates this value from its {@code MessagesContentBlockStartEventContentBlockCompaction} form. */
    public static MessagesContentBlockStartEventContentBlock of(MessagesContentBlockStartEventContentBlockCompaction value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesContentBlockStartEventContentBlockCompaction}, or {@code null} when it has another form */
    public MessagesContentBlockStartEventContentBlockCompaction asMessagesContentBlockStartEventContentBlockCompaction() {
        return Json.<MessagesContentBlockStartEventContentBlockCompaction>as(raw(), MessagesContentBlockStartEventContentBlockCompaction::matches, MessagesContentBlockStartEventContentBlockCompaction::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}

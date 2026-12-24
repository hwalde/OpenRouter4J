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
public final class MessagesMessageParamContentListItem extends JsonValue {

    private MessagesMessageParamContentListItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesMessageParamContentListItem of(Object raw) {
        return raw == null ? null : new MessagesMessageParamContentListItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code AnthropicTextBlockParam} form. */
    public static MessagesMessageParamContentListItem of(AnthropicTextBlockParam value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicTextBlockParam}, or {@code null} when it has another form */
    public AnthropicTextBlockParam asAnthropicTextBlockParam() {
        return Json.<AnthropicTextBlockParam>as(raw(), AnthropicTextBlockParam::matches, AnthropicTextBlockParam::of);
    }

    /** Creates this value from its {@code AnthropicImageBlockParam} form. */
    public static MessagesMessageParamContentListItem of(AnthropicImageBlockParam value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicImageBlockParam}, or {@code null} when it has another form */
    public AnthropicImageBlockParam asAnthropicImageBlockParam() {
        return Json.<AnthropicImageBlockParam>as(raw(), AnthropicImageBlockParam::matches, AnthropicImageBlockParam::of);
    }

    /** Creates this value from its {@code AnthropicDocumentBlockParam} form. */
    public static MessagesMessageParamContentListItem of(AnthropicDocumentBlockParam value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicDocumentBlockParam}, or {@code null} when it has another form */
    public AnthropicDocumentBlockParam asAnthropicDocumentBlockParam() {
        return Json.<AnthropicDocumentBlockParam>as(raw(), AnthropicDocumentBlockParam::matches, AnthropicDocumentBlockParam::of);
    }

    /** Creates this value from its {@code MessagesMessageParamContentListItemToolUse} form. */
    public static MessagesMessageParamContentListItem of(MessagesMessageParamContentListItemToolUse value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesMessageParamContentListItemToolUse}, or {@code null} when it has another form */
    public MessagesMessageParamContentListItemToolUse asMessagesMessageParamContentListItemToolUse() {
        return Json.<MessagesMessageParamContentListItemToolUse>as(raw(), MessagesMessageParamContentListItemToolUse::matches, MessagesMessageParamContentListItemToolUse::of);
    }

    /** Creates this value from its {@code MessagesMessageParamContentListItemToolResult} form. */
    public static MessagesMessageParamContentListItem of(MessagesMessageParamContentListItemToolResult value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesMessageParamContentListItemToolResult}, or {@code null} when it has another form */
    public MessagesMessageParamContentListItemToolResult asMessagesMessageParamContentListItemToolResult() {
        return Json.<MessagesMessageParamContentListItemToolResult>as(raw(), MessagesMessageParamContentListItemToolResult::matches, MessagesMessageParamContentListItemToolResult::of);
    }

    /** Creates this value from its {@code MessagesMessageParamContentListItemThinking} form. */
    public static MessagesMessageParamContentListItem of(MessagesMessageParamContentListItemThinking value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesMessageParamContentListItemThinking}, or {@code null} when it has another form */
    public MessagesMessageParamContentListItemThinking asMessagesMessageParamContentListItemThinking() {
        return Json.<MessagesMessageParamContentListItemThinking>as(raw(), MessagesMessageParamContentListItemThinking::matches, MessagesMessageParamContentListItemThinking::of);
    }

    /** Creates this value from its {@code MessagesMessageParamContentListItemRedactedThinking} form. */
    public static MessagesMessageParamContentListItem of(MessagesMessageParamContentListItemRedactedThinking value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesMessageParamContentListItemRedactedThinking}, or {@code null} when it has another form */
    public MessagesMessageParamContentListItemRedactedThinking asMessagesMessageParamContentListItemRedactedThinking() {
        return Json.<MessagesMessageParamContentListItemRedactedThinking>as(raw(), MessagesMessageParamContentListItemRedactedThinking::matches, MessagesMessageParamContentListItemRedactedThinking::of);
    }

    /** Creates this value from its {@code MessagesMessageParamContentListItemServerToolUse} form. */
    public static MessagesMessageParamContentListItem of(MessagesMessageParamContentListItemServerToolUse value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesMessageParamContentListItemServerToolUse}, or {@code null} when it has another form */
    public MessagesMessageParamContentListItemServerToolUse asMessagesMessageParamContentListItemServerToolUse() {
        return Json.<MessagesMessageParamContentListItemServerToolUse>as(raw(), MessagesMessageParamContentListItemServerToolUse::matches, MessagesMessageParamContentListItemServerToolUse::of);
    }

    /** Creates this value from its {@code MessagesMessageParamContentListItemWebSearchToolResult} form. */
    public static MessagesMessageParamContentListItem of(MessagesMessageParamContentListItemWebSearchToolResult value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesMessageParamContentListItemWebSearchToolResult}, or {@code null} when it has another form */
    public MessagesMessageParamContentListItemWebSearchToolResult asMessagesMessageParamContentListItemWebSearchToolResult() {
        return Json.<MessagesMessageParamContentListItemWebSearchToolResult>as(raw(), MessagesMessageParamContentListItemWebSearchToolResult::matches, MessagesMessageParamContentListItemWebSearchToolResult::of);
    }

    /** Creates this value from its {@code AnthropicSearchResultBlockParam} form. */
    public static MessagesMessageParamContentListItem of(AnthropicSearchResultBlockParam value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicSearchResultBlockParam}, or {@code null} when it has another form */
    public AnthropicSearchResultBlockParam asAnthropicSearchResultBlockParam() {
        return Json.<AnthropicSearchResultBlockParam>as(raw(), AnthropicSearchResultBlockParam::matches, AnthropicSearchResultBlockParam::of);
    }

    /** Creates this value from its {@code MessagesMessageParamContentListItemCompaction} form. */
    public static MessagesMessageParamContentListItem of(MessagesMessageParamContentListItemCompaction value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesMessageParamContentListItemCompaction}, or {@code null} when it has another form */
    public MessagesMessageParamContentListItemCompaction asMessagesMessageParamContentListItemCompaction() {
        return Json.<MessagesMessageParamContentListItemCompaction>as(raw(), MessagesMessageParamContentListItemCompaction::matches, MessagesMessageParamContentListItemCompaction::of);
    }

    /** Creates this value from its {@code MessagesAdvisorToolResultBlock} form. */
    public static MessagesMessageParamContentListItem of(MessagesAdvisorToolResultBlock value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesAdvisorToolResultBlock}, or {@code null} when it has another form */
    public MessagesAdvisorToolResultBlock asMessagesAdvisorToolResultBlock() {
        return Json.<MessagesAdvisorToolResultBlock>as(raw(), MessagesAdvisorToolResultBlock::matches, MessagesAdvisorToolResultBlock::of);
    }

    /** Creates this value from its {@code MessagesToolAdditionBlock} form. */
    public static MessagesMessageParamContentListItem of(MessagesToolAdditionBlock value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesToolAdditionBlock}, or {@code null} when it has another form */
    public MessagesToolAdditionBlock asMessagesToolAdditionBlock() {
        return Json.<MessagesToolAdditionBlock>as(raw(), MessagesToolAdditionBlock::matches, MessagesToolAdditionBlock::of);
    }

    /** Creates this value from its {@code MessagesToolRemovalBlock} form. */
    public static MessagesMessageParamContentListItem of(MessagesToolRemovalBlock value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesToolRemovalBlock}, or {@code null} when it has another form */
    public MessagesToolRemovalBlock asMessagesToolRemovalBlock() {
        return Json.<MessagesToolRemovalBlock>as(raw(), MessagesToolRemovalBlock::matches, MessagesToolRemovalBlock::of);
    }

    /** Creates this value from its {@code MessagesShellToolResultBlock} form. */
    public static MessagesMessageParamContentListItem of(MessagesShellToolResultBlock value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesShellToolResultBlock}, or {@code null} when it has another form */
    public MessagesShellToolResultBlock asMessagesShellToolResultBlock() {
        return Json.<MessagesShellToolResultBlock>as(raw(), MessagesShellToolResultBlock::matches, MessagesShellToolResultBlock::of);
    }

    /** Creates this value from its {@code MessagesBashToolResultBlock} form. */
    public static MessagesMessageParamContentListItem of(MessagesBashToolResultBlock value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesBashToolResultBlock}, or {@code null} when it has another form */
    public MessagesBashToolResultBlock asMessagesBashToolResultBlock() {
        return Json.<MessagesBashToolResultBlock>as(raw(), MessagesBashToolResultBlock::matches, MessagesBashToolResultBlock::of);
    }

    /** Creates this value from its {@code ORAnthropicToolSearchResultParam} form. */
    public static MessagesMessageParamContentListItem of(ORAnthropicToolSearchResultParam value) {
        return of((Object) value);
    }

    /** @return this value as {@code ORAnthropicToolSearchResultParam}, or {@code null} when it has another form */
    public ORAnthropicToolSearchResultParam asORAnthropicToolSearchResultParam() {
        return Json.<ORAnthropicToolSearchResultParam>as(raw(), ORAnthropicToolSearchResultParam::matches, ORAnthropicToolSearchResultParam::of);
    }

    /** Creates this value from its {@code MessagesToolSearchToolResultBlock} form. */
    public static MessagesMessageParamContentListItem of(MessagesToolSearchToolResultBlock value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesToolSearchToolResultBlock}, or {@code null} when it has another form */
    public MessagesToolSearchToolResultBlock asMessagesToolSearchToolResultBlock() {
        return Json.<MessagesToolSearchToolResultBlock>as(raw(), MessagesToolSearchToolResultBlock::matches, MessagesToolSearchToolResultBlock::of);
    }

    /** Creates this value from its {@code MessagesMcpToolUseBlock} form. */
    public static MessagesMessageParamContentListItem of(MessagesMcpToolUseBlock value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesMcpToolUseBlock}, or {@code null} when it has another form */
    public MessagesMcpToolUseBlock asMessagesMcpToolUseBlock() {
        return Json.<MessagesMcpToolUseBlock>as(raw(), MessagesMcpToolUseBlock::matches, MessagesMcpToolUseBlock::of);
    }

    /** Creates this value from its {@code MessagesMcpToolResultBlock} form. */
    public static MessagesMessageParamContentListItem of(MessagesMcpToolResultBlock value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesMcpToolResultBlock}, or {@code null} when it has another form */
    public MessagesMcpToolResultBlock asMessagesMcpToolResultBlock() {
        return Json.<MessagesMcpToolResultBlock>as(raw(), MessagesMcpToolResultBlock::matches, MessagesMcpToolResultBlock::of);
    }
}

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
public final class MessagesMessageParamContentObjectListItem extends JsonValue {

    private MessagesMessageParamContentObjectListItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesMessageParamContentObjectListItem of(Object raw) {
        return raw == null ? null : new MessagesMessageParamContentObjectListItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code AnthropicTextBlockParam} form. */
    public static MessagesMessageParamContentObjectListItem of(AnthropicTextBlockParam value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicTextBlockParam}, or {@code null} when it has another form */
    public AnthropicTextBlockParam asAnthropicTextBlockParam() {
        return Json.<AnthropicTextBlockParam>as(raw(), AnthropicTextBlockParam::matches, AnthropicTextBlockParam::of);
    }

    /** Creates this value from its {@code AnthropicImageBlockParam} form. */
    public static MessagesMessageParamContentObjectListItem of(AnthropicImageBlockParam value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicImageBlockParam}, or {@code null} when it has another form */
    public AnthropicImageBlockParam asAnthropicImageBlockParam() {
        return Json.<AnthropicImageBlockParam>as(raw(), AnthropicImageBlockParam::matches, AnthropicImageBlockParam::of);
    }

    /** Creates this value from its {@code AnthropicDocumentBlockParam} form. */
    public static MessagesMessageParamContentObjectListItem of(AnthropicDocumentBlockParam value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicDocumentBlockParam}, or {@code null} when it has another form */
    public AnthropicDocumentBlockParam asAnthropicDocumentBlockParam() {
        return Json.<AnthropicDocumentBlockParam>as(raw(), AnthropicDocumentBlockParam::matches, AnthropicDocumentBlockParam::of);
    }

    /** Creates this value from its {@code MessagesMessageParamContentObjectListItemToolUse} form. */
    public static MessagesMessageParamContentObjectListItem of(MessagesMessageParamContentObjectListItemToolUse value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesMessageParamContentObjectListItemToolUse}, or {@code null} when it has another form */
    public MessagesMessageParamContentObjectListItemToolUse asMessagesMessageParamContentObjectListItemToolUse() {
        return Json.<MessagesMessageParamContentObjectListItemToolUse>as(raw(), MessagesMessageParamContentObjectListItemToolUse::matches, MessagesMessageParamContentObjectListItemToolUse::of);
    }

    /** Creates this value from its {@code MessagesMessageParamContentObjectListItemToolResult} form. */
    public static MessagesMessageParamContentObjectListItem of(MessagesMessageParamContentObjectListItemToolResult value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesMessageParamContentObjectListItemToolResult}, or {@code null} when it has another form */
    public MessagesMessageParamContentObjectListItemToolResult asMessagesMessageParamContentObjectListItemToolResult() {
        return Json.<MessagesMessageParamContentObjectListItemToolResult>as(raw(), MessagesMessageParamContentObjectListItemToolResult::matches, MessagesMessageParamContentObjectListItemToolResult::of);
    }

    /** Creates this value from its {@code MessagesMessageParamContentObjectListItemThinking} form. */
    public static MessagesMessageParamContentObjectListItem of(MessagesMessageParamContentObjectListItemThinking value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesMessageParamContentObjectListItemThinking}, or {@code null} when it has another form */
    public MessagesMessageParamContentObjectListItemThinking asMessagesMessageParamContentObjectListItemThinking() {
        return Json.<MessagesMessageParamContentObjectListItemThinking>as(raw(), MessagesMessageParamContentObjectListItemThinking::matches, MessagesMessageParamContentObjectListItemThinking::of);
    }

    /** Creates this value from its {@code MessagesMessageParamContentObjectListItemRedactedThinking} form. */
    public static MessagesMessageParamContentObjectListItem of(MessagesMessageParamContentObjectListItemRedactedThinking value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesMessageParamContentObjectListItemRedactedThinking}, or {@code null} when it has another form */
    public MessagesMessageParamContentObjectListItemRedactedThinking asMessagesMessageParamContentObjectListItemRedactedThinking() {
        return Json.<MessagesMessageParamContentObjectListItemRedactedThinking>as(raw(), MessagesMessageParamContentObjectListItemRedactedThinking::matches, MessagesMessageParamContentObjectListItemRedactedThinking::of);
    }

    /** Creates this value from its {@code MessagesMessageParamContentObjectListItemServerToolUse} form. */
    public static MessagesMessageParamContentObjectListItem of(MessagesMessageParamContentObjectListItemServerToolUse value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesMessageParamContentObjectListItemServerToolUse}, or {@code null} when it has another form */
    public MessagesMessageParamContentObjectListItemServerToolUse asMessagesMessageParamContentObjectListItemServerToolUse() {
        return Json.<MessagesMessageParamContentObjectListItemServerToolUse>as(raw(), MessagesMessageParamContentObjectListItemServerToolUse::matches, MessagesMessageParamContentObjectListItemServerToolUse::of);
    }

    /** Creates this value from its {@code MessagesMessageParamContentObjectListItemWebSearchToolResult} form. */
    public static MessagesMessageParamContentObjectListItem of(MessagesMessageParamContentObjectListItemWebSearchToolResult value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesMessageParamContentObjectListItemWebSearchToolResult}, or {@code null} when it has another form */
    public MessagesMessageParamContentObjectListItemWebSearchToolResult asMessagesMessageParamContentObjectListItemWebSearchToolResult() {
        return Json.<MessagesMessageParamContentObjectListItemWebSearchToolResult>as(raw(), MessagesMessageParamContentObjectListItemWebSearchToolResult::matches, MessagesMessageParamContentObjectListItemWebSearchToolResult::of);
    }

    /** Creates this value from its {@code AnthropicSearchResultBlockParam} form. */
    public static MessagesMessageParamContentObjectListItem of(AnthropicSearchResultBlockParam value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicSearchResultBlockParam}, or {@code null} when it has another form */
    public AnthropicSearchResultBlockParam asAnthropicSearchResultBlockParam() {
        return Json.<AnthropicSearchResultBlockParam>as(raw(), AnthropicSearchResultBlockParam::matches, AnthropicSearchResultBlockParam::of);
    }

    /** Creates this value from its {@code MessagesMessageParamContentObjectListItemCompaction} form. */
    public static MessagesMessageParamContentObjectListItem of(MessagesMessageParamContentObjectListItemCompaction value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesMessageParamContentObjectListItemCompaction}, or {@code null} when it has another form */
    public MessagesMessageParamContentObjectListItemCompaction asMessagesMessageParamContentObjectListItemCompaction() {
        return Json.<MessagesMessageParamContentObjectListItemCompaction>as(raw(), MessagesMessageParamContentObjectListItemCompaction::matches, MessagesMessageParamContentObjectListItemCompaction::of);
    }

    /** Creates this value from its {@code MessagesAdvisorToolResultBlock} form. */
    public static MessagesMessageParamContentObjectListItem of(MessagesAdvisorToolResultBlock value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesAdvisorToolResultBlock}, or {@code null} when it has another form */
    public MessagesAdvisorToolResultBlock asMessagesAdvisorToolResultBlock() {
        return Json.<MessagesAdvisorToolResultBlock>as(raw(), MessagesAdvisorToolResultBlock::matches, MessagesAdvisorToolResultBlock::of);
    }

    /** Creates this value from its {@code MessagesToolAdditionBlock} form. */
    public static MessagesMessageParamContentObjectListItem of(MessagesToolAdditionBlock value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesToolAdditionBlock}, or {@code null} when it has another form */
    public MessagesToolAdditionBlock asMessagesToolAdditionBlock() {
        return Json.<MessagesToolAdditionBlock>as(raw(), MessagesToolAdditionBlock::matches, MessagesToolAdditionBlock::of);
    }

    /** Creates this value from its {@code MessagesToolRemovalBlock} form. */
    public static MessagesMessageParamContentObjectListItem of(MessagesToolRemovalBlock value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesToolRemovalBlock}, or {@code null} when it has another form */
    public MessagesToolRemovalBlock asMessagesToolRemovalBlock() {
        return Json.<MessagesToolRemovalBlock>as(raw(), MessagesToolRemovalBlock::matches, MessagesToolRemovalBlock::of);
    }

    /** Creates this value from its {@code MessagesShellToolResultBlock} form. */
    public static MessagesMessageParamContentObjectListItem of(MessagesShellToolResultBlock value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesShellToolResultBlock}, or {@code null} when it has another form */
    public MessagesShellToolResultBlock asMessagesShellToolResultBlock() {
        return Json.<MessagesShellToolResultBlock>as(raw(), MessagesShellToolResultBlock::matches, MessagesShellToolResultBlock::of);
    }

    /** Creates this value from its {@code MessagesBashToolResultBlock} form. */
    public static MessagesMessageParamContentObjectListItem of(MessagesBashToolResultBlock value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesBashToolResultBlock}, or {@code null} when it has another form */
    public MessagesBashToolResultBlock asMessagesBashToolResultBlock() {
        return Json.<MessagesBashToolResultBlock>as(raw(), MessagesBashToolResultBlock::matches, MessagesBashToolResultBlock::of);
    }

    /** Creates this value from its {@code ORAnthropicToolSearchResultParam} form. */
    public static MessagesMessageParamContentObjectListItem of(ORAnthropicToolSearchResultParam value) {
        return of((Object) value);
    }

    /** @return this value as {@code ORAnthropicToolSearchResultParam}, or {@code null} when it has another form */
    public ORAnthropicToolSearchResultParam asORAnthropicToolSearchResultParam() {
        return Json.<ORAnthropicToolSearchResultParam>as(raw(), ORAnthropicToolSearchResultParam::matches, ORAnthropicToolSearchResultParam::of);
    }

    /** Creates this value from its {@code MessagesToolSearchToolResultBlock} form. */
    public static MessagesMessageParamContentObjectListItem of(MessagesToolSearchToolResultBlock value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesToolSearchToolResultBlock}, or {@code null} when it has another form */
    public MessagesToolSearchToolResultBlock asMessagesToolSearchToolResultBlock() {
        return Json.<MessagesToolSearchToolResultBlock>as(raw(), MessagesToolSearchToolResultBlock::matches, MessagesToolSearchToolResultBlock::of);
    }

    /** Creates this value from its {@code MessagesMcpToolUseBlock} form. */
    public static MessagesMessageParamContentObjectListItem of(MessagesMcpToolUseBlock value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesMcpToolUseBlock}, or {@code null} when it has another form */
    public MessagesMcpToolUseBlock asMessagesMcpToolUseBlock() {
        return Json.<MessagesMcpToolUseBlock>as(raw(), MessagesMcpToolUseBlock::matches, MessagesMcpToolUseBlock::of);
    }

    /** Creates this value from its {@code MessagesMcpToolResultBlock} form. */
    public static MessagesMessageParamContentObjectListItem of(MessagesMcpToolResultBlock value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesMcpToolResultBlock}, or {@code null} when it has another form */
    public MessagesMcpToolResultBlock asMessagesMcpToolResultBlock() {
        return Json.<MessagesMcpToolResultBlock>as(raw(), MessagesMcpToolResultBlock::matches, MessagesMcpToolResultBlock::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}

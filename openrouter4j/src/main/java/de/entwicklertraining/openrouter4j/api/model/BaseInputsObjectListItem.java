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
public final class BaseInputsObjectListItem extends JsonValue {

    private BaseInputsObjectListItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BaseInputsObjectListItem of(Object raw) {
        return raw == null ? null : new BaseInputsObjectListItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code BaseInputsObjectListItemMessage} form. */
    public static BaseInputsObjectListItem of(BaseInputsObjectListItemMessage value) {
        return of((Object) value);
    }

    /** @return this value as {@code BaseInputsObjectListItemMessage}, or {@code null} when it has another form */
    public BaseInputsObjectListItemMessage asBaseInputsObjectListItemMessage() {
        return Json.<BaseInputsObjectListItemMessage>as(raw(), BaseInputsObjectListItemMessage::matches, BaseInputsObjectListItemMessage::of);
    }

    /** Creates this value from its {@code OpenAIResponseInputMessageItem} form. */
    public static BaseInputsObjectListItem of(OpenAIResponseInputMessageItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OpenAIResponseInputMessageItem}, or {@code null} when it has another form */
    public OpenAIResponseInputMessageItem asOpenAIResponseInputMessageItem() {
        return Json.<OpenAIResponseInputMessageItem>as(raw(), OpenAIResponseInputMessageItem::matches, OpenAIResponseInputMessageItem::of);
    }

    /** Creates this value from its {@code OpenAIResponseFunctionToolCallOutput} form. */
    public static BaseInputsObjectListItem of(OpenAIResponseFunctionToolCallOutput value) {
        return of((Object) value);
    }

    /** @return this value as {@code OpenAIResponseFunctionToolCallOutput}, or {@code null} when it has another form */
    public OpenAIResponseFunctionToolCallOutput asOpenAIResponseFunctionToolCallOutput() {
        return Json.<OpenAIResponseFunctionToolCallOutput>as(raw(), OpenAIResponseFunctionToolCallOutput::matches, OpenAIResponseFunctionToolCallOutput::of);
    }

    /** Creates this value from its {@code OpenAIResponseFunctionToolCall} form. */
    public static BaseInputsObjectListItem of(OpenAIResponseFunctionToolCall value) {
        return of((Object) value);
    }

    /** @return this value as {@code OpenAIResponseFunctionToolCall}, or {@code null} when it has another form */
    public OpenAIResponseFunctionToolCall asOpenAIResponseFunctionToolCall() {
        return Json.<OpenAIResponseFunctionToolCall>as(raw(), OpenAIResponseFunctionToolCall::matches, OpenAIResponseFunctionToolCall::of);
    }

    /** Creates this value from its {@code OutputItemImageGenerationCall} form. */
    public static BaseInputsObjectListItem of(OutputItemImageGenerationCall value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputItemImageGenerationCall}, or {@code null} when it has another form */
    public OutputItemImageGenerationCall asOutputItemImageGenerationCall() {
        return Json.<OutputItemImageGenerationCall>as(raw(), OutputItemImageGenerationCall::matches, OutputItemImageGenerationCall::of);
    }

    /** Creates this value from its {@code OutputMessage} form. */
    public static BaseInputsObjectListItem of(OutputMessage value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputMessage}, or {@code null} when it has another form */
    public OutputMessage asOutputMessage() {
        return Json.<OutputMessage>as(raw(), OutputMessage::matches, OutputMessage::of);
    }

    /** Creates this value from its {@code OpenAIResponseCustomToolCall} form. */
    public static BaseInputsObjectListItem of(OpenAIResponseCustomToolCall value) {
        return of((Object) value);
    }

    /** @return this value as {@code OpenAIResponseCustomToolCall}, or {@code null} when it has another form */
    public OpenAIResponseCustomToolCall asOpenAIResponseCustomToolCall() {
        return Json.<OpenAIResponseCustomToolCall>as(raw(), OpenAIResponseCustomToolCall::matches, OpenAIResponseCustomToolCall::of);
    }

    /** Creates this value from its {@code OpenAIResponseCustomToolCallOutput} form. */
    public static BaseInputsObjectListItem of(OpenAIResponseCustomToolCallOutput value) {
        return of((Object) value);
    }

    /** @return this value as {@code OpenAIResponseCustomToolCallOutput}, or {@code null} when it has another form */
    public OpenAIResponseCustomToolCallOutput asOpenAIResponseCustomToolCallOutput() {
        return Json.<OpenAIResponseCustomToolCallOutput>as(raw(), OpenAIResponseCustomToolCallOutput::matches, OpenAIResponseCustomToolCallOutput::of);
    }

    /** Creates this value from its {@code ApplyPatchCallItem} form. */
    public static BaseInputsObjectListItem of(ApplyPatchCallItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code ApplyPatchCallItem}, or {@code null} when it has another form */
    public ApplyPatchCallItem asApplyPatchCallItem() {
        return Json.<ApplyPatchCallItem>as(raw(), ApplyPatchCallItem::matches, ApplyPatchCallItem::of);
    }

    /** Creates this value from its {@code ApplyPatchCallOutputItem} form. */
    public static BaseInputsObjectListItem of(ApplyPatchCallOutputItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code ApplyPatchCallOutputItem}, or {@code null} when it has another form */
    public ApplyPatchCallOutputItem asApplyPatchCallOutputItem() {
        return Json.<ApplyPatchCallOutputItem>as(raw(), ApplyPatchCallOutputItem::matches, ApplyPatchCallOutputItem::of);
    }

    /** Creates this value from its {@code ConfigurationUpdateItem} form. */
    public static BaseInputsObjectListItem of(ConfigurationUpdateItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code ConfigurationUpdateItem}, or {@code null} when it has another form */
    public ConfigurationUpdateItem asConfigurationUpdateItem() {
        return Json.<ConfigurationUpdateItem>as(raw(), ConfigurationUpdateItem::matches, ConfigurationUpdateItem::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}

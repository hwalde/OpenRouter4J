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
public final class OpenAIResponsesToolChoice extends JsonValue {

    private OpenAIResponsesToolChoice(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OpenAIResponsesToolChoice of(Object raw) {
        return raw == null ? null : new OpenAIResponsesToolChoice(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code String} form. */
    public static OpenAIResponsesToolChoice of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }

    /** Creates this value from its {@code OpenAIResponsesToolChoiceFunction} form. */
    public static OpenAIResponsesToolChoice of(OpenAIResponsesToolChoiceFunction value) {
        return of((Object) value);
    }

    /** @return this value as {@code OpenAIResponsesToolChoiceFunction}, or {@code null} when it has another form */
    public OpenAIResponsesToolChoiceFunction asOpenAIResponsesToolChoiceFunction() {
        return Json.<OpenAIResponsesToolChoiceFunction>as(raw(), OpenAIResponsesToolChoiceFunction::matches, OpenAIResponsesToolChoiceFunction::of);
    }

    /** Creates this value from its {@code OpenAIResponsesToolChoiceWithType} form. */
    public static OpenAIResponsesToolChoice of(OpenAIResponsesToolChoiceWithType value) {
        return of((Object) value);
    }

    /** @return this value as {@code OpenAIResponsesToolChoiceWithType}, or {@code null} when it has another form */
    public OpenAIResponsesToolChoiceWithType asOpenAIResponsesToolChoiceWithType() {
        return Json.<OpenAIResponsesToolChoiceWithType>as(raw(), OpenAIResponsesToolChoiceWithType::matches, OpenAIResponsesToolChoiceWithType::of);
    }

    /** Creates this value from its {@code ToolChoiceAllowed} form. */
    public static OpenAIResponsesToolChoice of(ToolChoiceAllowed value) {
        return of((Object) value);
    }

    /** @return this value as {@code ToolChoiceAllowed}, or {@code null} when it has another form */
    public ToolChoiceAllowed asToolChoiceAllowed() {
        return Json.<ToolChoiceAllowed>as(raw(), ToolChoiceAllowed::matches, ToolChoiceAllowed::of);
    }

    /** Creates this value from its {@code OpenAIResponsesToolChoiceApplyPatch} form. */
    public static OpenAIResponsesToolChoice of(OpenAIResponsesToolChoiceApplyPatch value) {
        return of((Object) value);
    }

    /** @return this value as {@code OpenAIResponsesToolChoiceApplyPatch}, or {@code null} when it has another form */
    public OpenAIResponsesToolChoiceApplyPatch asOpenAIResponsesToolChoiceApplyPatch() {
        return Json.<OpenAIResponsesToolChoiceApplyPatch>as(raw(), OpenAIResponsesToolChoiceApplyPatch::matches, OpenAIResponsesToolChoiceApplyPatch::of);
    }

    /** Creates this value from its {@code OpenAIResponsesToolChoiceShell} form. */
    public static OpenAIResponsesToolChoice of(OpenAIResponsesToolChoiceShell value) {
        return of((Object) value);
    }

    /** @return this value as {@code OpenAIResponsesToolChoiceShell}, or {@code null} when it has another form */
    public OpenAIResponsesToolChoiceShell asOpenAIResponsesToolChoiceShell() {
        return Json.<OpenAIResponsesToolChoiceShell>as(raw(), OpenAIResponsesToolChoiceShell::matches, OpenAIResponsesToolChoiceShell::of);
    }

    /** Creates this value from its {@code ToolChoiceMcp} form. */
    public static OpenAIResponsesToolChoice of(ToolChoiceMcp value) {
        return of((Object) value);
    }

    /** @return this value as {@code ToolChoiceMcp}, or {@code null} when it has another form */
    public ToolChoiceMcp asToolChoiceMcp() {
        return Json.<ToolChoiceMcp>as(raw(), ToolChoiceMcp::matches, ToolChoiceMcp::of);
    }

    /** Creates this value from its {@code ToolChoiceCustom} form. */
    public static OpenAIResponsesToolChoice of(ToolChoiceCustom value) {
        return of((Object) value);
    }

    /** @return this value as {@code ToolChoiceCustom}, or {@code null} when it has another form */
    public ToolChoiceCustom asToolChoiceCustom() {
        return Json.<ToolChoiceCustom>as(raw(), ToolChoiceCustom::matches, ToolChoiceCustom::of);
    }
}

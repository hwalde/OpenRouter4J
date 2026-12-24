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
public final class BatchResultResponseBodyChatCompletionChoicesItemMessageReasoningDetailsItem extends JsonValue {

    private BatchResultResponseBodyChatCompletionChoicesItemMessageReasoningDetailsItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchResultResponseBodyChatCompletionChoicesItemMessageReasoningDetailsItem of(Object raw) {
        return raw == null ? null : new BatchResultResponseBodyChatCompletionChoicesItemMessageReasoningDetailsItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code ReasoningDetailSummary} form. */
    public static BatchResultResponseBodyChatCompletionChoicesItemMessageReasoningDetailsItem of(ReasoningDetailSummary value) {
        return of((Object) value);
    }

    /** @return this value as {@code ReasoningDetailSummary}, or {@code null} when it has another form */
    public ReasoningDetailSummary asReasoningDetailSummary() {
        return Json.<ReasoningDetailSummary>as(raw(), ReasoningDetailSummary::matches, ReasoningDetailSummary::of);
    }

    /** Creates this value from its {@code ReasoningDetailEncrypted} form. */
    public static BatchResultResponseBodyChatCompletionChoicesItemMessageReasoningDetailsItem of(ReasoningDetailEncrypted value) {
        return of((Object) value);
    }

    /** @return this value as {@code ReasoningDetailEncrypted}, or {@code null} when it has another form */
    public ReasoningDetailEncrypted asReasoningDetailEncrypted() {
        return Json.<ReasoningDetailEncrypted>as(raw(), ReasoningDetailEncrypted::matches, ReasoningDetailEncrypted::of);
    }

    /** Creates this value from its {@code ReasoningDetailText} form. */
    public static BatchResultResponseBodyChatCompletionChoicesItemMessageReasoningDetailsItem of(ReasoningDetailText value) {
        return of((Object) value);
    }

    /** @return this value as {@code ReasoningDetailText}, or {@code null} when it has another form */
    public ReasoningDetailText asReasoningDetailText() {
        return Json.<ReasoningDetailText>as(raw(), ReasoningDetailText::matches, ReasoningDetailText::of);
    }

    /** Creates this value from its {@code ReasoningDetailServerToolCall} form. */
    public static BatchResultResponseBodyChatCompletionChoicesItemMessageReasoningDetailsItem of(ReasoningDetailServerToolCall value) {
        return of((Object) value);
    }

    /** @return this value as {@code ReasoningDetailServerToolCall}, or {@code null} when it has another form */
    public ReasoningDetailServerToolCall asReasoningDetailServerToolCall() {
        return Json.<ReasoningDetailServerToolCall>as(raw(), ReasoningDetailServerToolCall::matches, ReasoningDetailServerToolCall::of);
    }

    /** @return JSON field {@code format}, which every form has, or {@code null} when absent */
    public String format() {
        return get("format", Json::string);
    }

    /** @return JSON field {@code id}, which every form has, or {@code null} when absent */
    public String id() {
        return get("id", Json::string);
    }

    /** @return JSON field {@code index}, which every form has, or {@code null} when absent */
    public Long index() {
        return get("index", Json::integer);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}

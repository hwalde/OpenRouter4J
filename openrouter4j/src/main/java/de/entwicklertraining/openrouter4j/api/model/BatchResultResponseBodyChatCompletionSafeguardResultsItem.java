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
public final class BatchResultResponseBodyChatCompletionSafeguardResultsItem extends JsonValue {

    private BatchResultResponseBodyChatCompletionSafeguardResultsItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchResultResponseBodyChatCompletionSafeguardResultsItem of(Object raw) {
        return raw == null ? null : new BatchResultResponseBodyChatCompletionSafeguardResultsItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code AnthropicSafeguardResult} form. */
    public static BatchResultResponseBodyChatCompletionSafeguardResultsItem of(AnthropicSafeguardResult value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicSafeguardResult}, or {@code null} when it has another form */
    public AnthropicSafeguardResult asAnthropicSafeguardResult() {
        return Json.<AnthropicSafeguardResult>as(raw(), AnthropicSafeguardResult::matches, AnthropicSafeguardResult::of);
    }

    /** Creates this value from its {@code ArmorSafeguardResult} form. */
    public static BatchResultResponseBodyChatCompletionSafeguardResultsItem of(ArmorSafeguardResult value) {
        return of((Object) value);
    }

    /** @return this value as {@code ArmorSafeguardResult}, or {@code null} when it has another form */
    public ArmorSafeguardResult asArmorSafeguardResult() {
        return Json.<ArmorSafeguardResult>as(raw(), ArmorSafeguardResult::matches, ArmorSafeguardResult::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}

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
public final class ORAnthropicNullableCaller extends JsonValue {

    private ORAnthropicNullableCaller(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ORAnthropicNullableCaller of(Object raw) {
        return raw == null ? null : new ORAnthropicNullableCaller(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code AnthropicDirectCaller} form. */
    public static ORAnthropicNullableCaller of(AnthropicDirectCaller value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicDirectCaller}, or {@code null} when it has another form */
    public AnthropicDirectCaller asAnthropicDirectCaller() {
        return Json.<AnthropicDirectCaller>as(raw(), AnthropicDirectCaller::matches, AnthropicDirectCaller::of);
    }

    /** Creates this value from its {@code AnthropicCodeExecution20250825Caller} form. */
    public static ORAnthropicNullableCaller of(AnthropicCodeExecution20250825Caller value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicCodeExecution20250825Caller}, or {@code null} when it has another form */
    public AnthropicCodeExecution20250825Caller asAnthropicCodeExecution20250825Caller() {
        return Json.<AnthropicCodeExecution20250825Caller>as(raw(), AnthropicCodeExecution20250825Caller::matches, AnthropicCodeExecution20250825Caller::of);
    }

    /** Creates this value from its {@code AnthropicCodeExecution20260120Caller} form. */
    public static ORAnthropicNullableCaller of(AnthropicCodeExecution20260120Caller value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicCodeExecution20260120Caller}, or {@code null} when it has another form */
    public AnthropicCodeExecution20260120Caller asAnthropicCodeExecution20260120Caller() {
        return Json.<AnthropicCodeExecution20260120Caller>as(raw(), AnthropicCodeExecution20260120Caller::matches, AnthropicCodeExecution20260120Caller::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}

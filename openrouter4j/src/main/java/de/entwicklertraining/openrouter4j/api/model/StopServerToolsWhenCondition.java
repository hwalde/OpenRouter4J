package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A single condition that, when met, halts the server-tool agent loop.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class StopServerToolsWhenCondition extends JsonValue {

    private StopServerToolsWhenCondition(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static StopServerToolsWhenCondition of(Object raw) {
        return raw == null ? null : new StopServerToolsWhenCondition(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code StopServerToolsWhenStepCountIs} form. */
    public static StopServerToolsWhenCondition of(StopServerToolsWhenStepCountIs value) {
        return of((Object) value);
    }

    /** @return this value as {@code StopServerToolsWhenStepCountIs}, or {@code null} when it has another form */
    public StopServerToolsWhenStepCountIs asStopServerToolsWhenStepCountIs() {
        return Json.<StopServerToolsWhenStepCountIs>as(raw(), StopServerToolsWhenStepCountIs::matches, StopServerToolsWhenStepCountIs::of);
    }

    /** Creates this value from its {@code StopServerToolsWhenHasToolCall} form. */
    public static StopServerToolsWhenCondition of(StopServerToolsWhenHasToolCall value) {
        return of((Object) value);
    }

    /** @return this value as {@code StopServerToolsWhenHasToolCall}, or {@code null} when it has another form */
    public StopServerToolsWhenHasToolCall asStopServerToolsWhenHasToolCall() {
        return Json.<StopServerToolsWhenHasToolCall>as(raw(), StopServerToolsWhenHasToolCall::matches, StopServerToolsWhenHasToolCall::of);
    }

    /** Creates this value from its {@code StopServerToolsWhenMaxTokensUsed} form. */
    public static StopServerToolsWhenCondition of(StopServerToolsWhenMaxTokensUsed value) {
        return of((Object) value);
    }

    /** @return this value as {@code StopServerToolsWhenMaxTokensUsed}, or {@code null} when it has another form */
    public StopServerToolsWhenMaxTokensUsed asStopServerToolsWhenMaxTokensUsed() {
        return Json.<StopServerToolsWhenMaxTokensUsed>as(raw(), StopServerToolsWhenMaxTokensUsed::matches, StopServerToolsWhenMaxTokensUsed::of);
    }

    /** Creates this value from its {@code StopServerToolsWhenMaxCost} form. */
    public static StopServerToolsWhenCondition of(StopServerToolsWhenMaxCost value) {
        return of((Object) value);
    }

    /** @return this value as {@code StopServerToolsWhenMaxCost}, or {@code null} when it has another form */
    public StopServerToolsWhenMaxCost asStopServerToolsWhenMaxCost() {
        return Json.<StopServerToolsWhenMaxCost>as(raw(), StopServerToolsWhenMaxCost::matches, StopServerToolsWhenMaxCost::of);
    }

    /** Creates this value from its {@code StopServerToolsWhenFinishReasonIs} form. */
    public static StopServerToolsWhenCondition of(StopServerToolsWhenFinishReasonIs value) {
        return of((Object) value);
    }

    /** @return this value as {@code StopServerToolsWhenFinishReasonIs}, or {@code null} when it has another form */
    public StopServerToolsWhenFinishReasonIs asStopServerToolsWhenFinishReasonIs() {
        return Json.<StopServerToolsWhenFinishReasonIs>as(raw(), StopServerToolsWhenFinishReasonIs::matches, StopServerToolsWhenFinishReasonIs::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}

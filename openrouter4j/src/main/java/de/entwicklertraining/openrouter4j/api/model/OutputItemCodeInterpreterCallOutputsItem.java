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
public final class OutputItemCodeInterpreterCallOutputsItem extends JsonValue {

    private OutputItemCodeInterpreterCallOutputsItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputItemCodeInterpreterCallOutputsItem of(Object raw) {
        return raw == null ? null : new OutputItemCodeInterpreterCallOutputsItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code CodeInterpreterLogsOutput} form. */
    public static OutputItemCodeInterpreterCallOutputsItem of(CodeInterpreterLogsOutput value) {
        return of((Object) value);
    }

    /** @return this value as {@code CodeInterpreterLogsOutput}, or {@code null} when it has another form */
    public CodeInterpreterLogsOutput asCodeInterpreterLogsOutput() {
        return Json.<CodeInterpreterLogsOutput>as(raw(), CodeInterpreterLogsOutput::matches, CodeInterpreterLogsOutput::of);
    }

    /** Creates this value from its {@code CodeInterpreterImageOutput} form. */
    public static OutputItemCodeInterpreterCallOutputsItem of(CodeInterpreterImageOutput value) {
        return of((Object) value);
    }

    /** @return this value as {@code CodeInterpreterImageOutput}, or {@code null} when it has another form */
    public CodeInterpreterImageOutput asCodeInterpreterImageOutput() {
        return Json.<CodeInterpreterImageOutput>as(raw(), CodeInterpreterImageOutput::matches, CodeInterpreterImageOutput::of);
    }

    /** Creates this value from its {@code CodeInterpreterFileOutput} form. */
    public static OutputItemCodeInterpreterCallOutputsItem of(CodeInterpreterFileOutput value) {
        return of((Object) value);
    }

    /** @return this value as {@code CodeInterpreterFileOutput}, or {@code null} when it has another form */
    public CodeInterpreterFileOutput asCodeInterpreterFileOutput() {
        return Json.<CodeInterpreterFileOutput>as(raw(), CodeInterpreterFileOutput::matches, CodeInterpreterFileOutput::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}

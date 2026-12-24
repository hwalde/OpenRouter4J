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
public final class CodeInterpreterServerToolContainer extends JsonValue {

    private CodeInterpreterServerToolContainer(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CodeInterpreterServerToolContainer of(Object raw) {
        return raw == null ? null : new CodeInterpreterServerToolContainer(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code String} form. */
    public static CodeInterpreterServerToolContainer of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }

    /** Creates this value from its {@code CodeInterpreterServerToolContainerAuto} form. */
    public static CodeInterpreterServerToolContainer of(CodeInterpreterServerToolContainerAuto value) {
        return of((Object) value);
    }

    /** @return this value as {@code CodeInterpreterServerToolContainerAuto}, or {@code null} when it has another form */
    public CodeInterpreterServerToolContainerAuto asCodeInterpreterServerToolContainerAuto() {
        return Json.<CodeInterpreterServerToolContainerAuto>as(raw(), CodeInterpreterServerToolContainerAuto::matches, CodeInterpreterServerToolContainerAuto::of);
    }
}

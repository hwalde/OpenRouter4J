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
public final class NamespaceToolToolsItem extends JsonValue {

    private NamespaceToolToolsItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static NamespaceToolToolsItem of(Object raw) {
        return raw == null ? null : new NamespaceToolToolsItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code NamespaceFunctionTool} form. */
    public static NamespaceToolToolsItem of(NamespaceFunctionTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code NamespaceFunctionTool}, or {@code null} when it has another form */
    public NamespaceFunctionTool asNamespaceFunctionTool() {
        return Json.<NamespaceFunctionTool>as(raw(), NamespaceFunctionTool::matches, NamespaceFunctionTool::of);
    }

    /** Creates this value from its {@code CustomTool} form. */
    public static NamespaceToolToolsItem of(CustomTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code CustomTool}, or {@code null} when it has another form */
    public CustomTool asCustomTool() {
        return Json.<CustomTool>as(raw(), CustomTool::matches, CustomTool::of);
    }
}

package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Action taken when the builtin filter triggers
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ContentFilterBuiltinAction extends JsonValue {
    public static final ContentFilterBuiltinAction REDACT = of("redact");
    public static final ContentFilterBuiltinAction BLOCK = of("block");
    public static final ContentFilterBuiltinAction FLAG = of("flag");

    private ContentFilterBuiltinAction(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ContentFilterBuiltinAction of(Object raw) {
        return raw == null ? null : new ContentFilterBuiltinAction(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

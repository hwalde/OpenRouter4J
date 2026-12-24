package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Action taken when the pattern matches
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ContentFilterAction extends JsonValue {
    public static final ContentFilterAction REDACT = of("redact");
    public static final ContentFilterAction BLOCK = of("block");
    public static final ContentFilterAction FLAG = of("flag");

    private ContentFilterAction(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ContentFilterAction of(Object raw) {
        return raw == null ? null : new ContentFilterAction(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

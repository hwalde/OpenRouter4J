package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The compression engine to use. Defaults to "middle-out".
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ContextCompressionEngine extends JsonValue {
    public static final ContextCompressionEngine MIDDLE_OUT = of("middle-out");

    private ContextCompressionEngine(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ContextCompressionEngine of(Object raw) {
        return raw == null ? null : new ContextCompressionEngine(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

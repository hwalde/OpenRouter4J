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
public final class Truncation extends JsonValue {
    public static final Truncation AUTO = of("auto");
    public static final Truncation DISABLED = of("disabled");

    private Truncation(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static Truncation of(Object raw) {
        return raw == null ? null : new Truncation(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

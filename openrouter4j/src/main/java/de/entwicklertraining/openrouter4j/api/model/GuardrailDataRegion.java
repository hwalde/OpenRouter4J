package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * An OpenRouter data region: `global` (https://openrouter.ai), `europe` (https://eu.openrouter.ai), or `us` (https://us.openrouter.ai)
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GuardrailDataRegion extends JsonValue {
    public static final GuardrailDataRegion GLOBAL = of("global");
    public static final GuardrailDataRegion EUROPE = of("europe");
    public static final GuardrailDataRegion US = of("us");

    private GuardrailDataRegion(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static GuardrailDataRegion of(Object raw) {
        return raw == null ? null : new GuardrailDataRegion(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

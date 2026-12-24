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
public final class AnthropicCacheControlTtl extends JsonValue {
    public static final AnthropicCacheControlTtl _5M = of("5m");
    public static final AnthropicCacheControlTtl _1H = of("1h");

    private AnthropicCacheControlTtl(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicCacheControlTtl of(Object raw) {
        return raw == null ? null : new AnthropicCacheControlTtl(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

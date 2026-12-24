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
public final class AnthropicOutputEffort extends JsonValue {
    public static final AnthropicOutputEffort LOW = of("low");
    public static final AnthropicOutputEffort MEDIUM = of("medium");
    public static final AnthropicOutputEffort HIGH = of("high");
    public static final AnthropicOutputEffort XHIGH = of("xhigh");
    public static final AnthropicOutputEffort MAX = of("max");

    private AnthropicOutputEffort(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicOutputEffort of(Object raw) {
        return raw == null ? null : new AnthropicOutputEffort(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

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
public final class AnthropicThinkingDisplay extends JsonValue {
    public static final AnthropicThinkingDisplay SUMMARIZED = of("summarized");
    public static final AnthropicThinkingDisplay OMITTED = of("omitted");
    public static final AnthropicThinkingDisplay UPDATES = of("updates");
    public static final AnthropicThinkingDisplay TITLES = of("titles");

    private AnthropicThinkingDisplay(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicThinkingDisplay of(Object raw) {
        return raw == null ? null : new AnthropicThinkingDisplay(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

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
public final class AnthropicServiceTier extends JsonValue {
    public static final AnthropicServiceTier STANDARD = of("standard");
    public static final AnthropicServiceTier PRIORITY = of("priority");
    public static final AnthropicServiceTier BATCH = of("batch");

    private AnthropicServiceTier(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicServiceTier of(Object raw) {
        return raw == null ? null : new AnthropicServiceTier(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

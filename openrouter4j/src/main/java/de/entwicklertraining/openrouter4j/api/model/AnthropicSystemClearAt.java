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
public final class AnthropicSystemClearAt extends JsonValue {
    public static final AnthropicSystemClearAt NEXT_USER_MESSAGE = of("next_user_message");
    public static final AnthropicSystemClearAt NEVER = of("never");

    private AnthropicSystemClearAt(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicSystemClearAt of(Object raw) {
        return raw == null ? null : new AnthropicSystemClearAt(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

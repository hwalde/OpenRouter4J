package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Which shell engine to use. "openrouter" runs commands server-side in the OpenRouter sandbox. "auto" (default) keeps the provider's native hosted shell when available (OpenAI); on other providers the call is routed to the OpenRouter sandbox.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ShellServerToolEngine extends JsonValue {
    public static final ShellServerToolEngine AUTO = of("auto");
    public static final ShellServerToolEngine OPENROUTER = of("openrouter");

    private ShellServerToolEngine(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ShellServerToolEngine of(Object raw) {
        return raw == null ? null : new ShellServerToolEngine(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

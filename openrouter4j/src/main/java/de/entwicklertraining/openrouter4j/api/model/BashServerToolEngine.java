package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Which bash engine to use. "openrouter" runs commands server-side in the OpenRouter sandbox. "auto" (default) and "native" use native passthrough, returning the tool call to your application to run client-side; OpenRouter does not execute the commands.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class BashServerToolEngine extends JsonValue {
    public static final BashServerToolEngine AUTO = of("auto");
    public static final BashServerToolEngine NATIVE = of("native");
    public static final BashServerToolEngine OPENROUTER = of("openrouter");

    private BashServerToolEngine(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BashServerToolEngine of(Object raw) {
        return raw == null ? null : new BashServerToolEngine(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

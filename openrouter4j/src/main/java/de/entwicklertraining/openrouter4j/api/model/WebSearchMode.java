package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Engine-native search mode. Exa supports instant, fast, auto (default), deep-lite, deep, and deep-reasoning. Parallel supports turbo, fast, basic (default), and advanced. Modes unsupported by the selected engine are ignored.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class WebSearchMode extends JsonValue {
    public static final WebSearchMode INSTANT = of("instant");
    public static final WebSearchMode FAST = of("fast");
    public static final WebSearchMode AUTO = of("auto");
    public static final WebSearchMode DEEP_LITE = of("deep-lite");
    public static final WebSearchMode DEEP = of("deep");
    public static final WebSearchMode DEEP_REASONING = of("deep-reasoning");
    public static final WebSearchMode TURBO = of("turbo");
    public static final WebSearchMode BASIC = of("basic");
    public static final WebSearchMode ADVANCED = of("advanced");

    private WebSearchMode(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static WebSearchMode of(Object raw) {
        return raw == null ? null : new WebSearchMode(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

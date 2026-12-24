package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * **DEPRECATED** Use providers.sort.partition instead. Backwards-compatible alias for providers.sort.partition. Accepts legacy values: "fallback" (maps to "model"), "sort" (maps to "none").
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DeprecatedRoute extends JsonValue {
    public static final DeprecatedRoute FALLBACK = of("fallback");
    public static final DeprecatedRoute SORT = of("sort");

    private DeprecatedRoute(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DeprecatedRoute of(Object raw) {
        return raw == null ? null : new DeprecatedRoute(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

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
public final class WebSearchStatus extends JsonValue {
    public static final WebSearchStatus COMPLETED = of("completed");
    public static final WebSearchStatus SEARCHING = of("searching");
    public static final WebSearchStatus IN_PROGRESS = of("in_progress");
    public static final WebSearchStatus FAILED = of("failed");
    public static final WebSearchStatus INCOMPLETE = of("incomplete");

    private WebSearchStatus(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static WebSearchStatus of(Object raw) {
        return raw == null ? null : new WebSearchStatus(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

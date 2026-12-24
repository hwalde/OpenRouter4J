package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Size of the search context for web search tools
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class SearchContextSizeEnum extends JsonValue {
    public static final SearchContextSizeEnum LOW = of("low");
    public static final SearchContextSizeEnum MEDIUM = of("medium");
    public static final SearchContextSizeEnum HIGH = of("high");

    private SearchContextSizeEnum(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SearchContextSizeEnum of(Object raw) {
        return raw == null ? null : new SearchContextSizeEnum(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

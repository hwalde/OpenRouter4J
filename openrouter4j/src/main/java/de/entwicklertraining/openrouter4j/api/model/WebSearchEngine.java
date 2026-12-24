package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The search engine to use for web search.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class WebSearchEngine extends JsonValue {
    public static final WebSearchEngine NATIVE = of("native");
    public static final WebSearchEngine EXA = of("exa");
    public static final WebSearchEngine FIRECRAWL = of("firecrawl");
    public static final WebSearchEngine PARALLEL = of("parallel");
    public static final WebSearchEngine PERPLEXITY = of("perplexity");

    private WebSearchEngine(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static WebSearchEngine of(Object raw) {
        return raw == null ? null : new WebSearchEngine(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

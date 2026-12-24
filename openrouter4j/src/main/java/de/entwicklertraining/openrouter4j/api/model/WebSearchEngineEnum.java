package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Which search engine to use. "auto" (default) uses native if the provider supports it, otherwise Exa. "native" forces the provider's built-in search. "exa" forces the Exa search API. "firecrawl" uses the Firecrawl search API. "parallel" uses the Parallel search API. "perplexity" uses the Perplexity Search API (raw ranked results).
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class WebSearchEngineEnum extends JsonValue {
    public static final WebSearchEngineEnum NATIVE = of("native");
    public static final WebSearchEngineEnum EXA = of("exa");
    public static final WebSearchEngineEnum PARALLEL = of("parallel");
    public static final WebSearchEngineEnum FIRECRAWL = of("firecrawl");
    public static final WebSearchEngineEnum PERPLEXITY = of("perplexity");
    public static final WebSearchEngineEnum AUTO = of("auto");

    private WebSearchEngineEnum(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static WebSearchEngineEnum of(Object raw) {
        return raw == null ? null : new WebSearchEngineEnum(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

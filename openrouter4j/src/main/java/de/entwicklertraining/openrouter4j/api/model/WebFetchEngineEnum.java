package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Which fetch engine to use. "auto" (default) uses native if the provider supports it, otherwise Exa. "native" forces the provider's built-in fetch. "exa" uses Exa Contents API. "openrouter" uses direct HTTP fetch. "firecrawl" uses Firecrawl scrape. "parallel" uses the Parallel extract API.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class WebFetchEngineEnum extends JsonValue {
    public static final WebFetchEngineEnum AUTO = of("auto");
    public static final WebFetchEngineEnum NATIVE = of("native");
    public static final WebFetchEngineEnum OPENROUTER = of("openrouter");
    public static final WebFetchEngineEnum EXA = of("exa");
    public static final WebFetchEngineEnum PARALLEL = of("parallel");
    public static final WebFetchEngineEnum FIRECRAWL = of("firecrawl");

    private WebFetchEngineEnum(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static WebFetchEngineEnum of(Object raw) {
        return raw == null ? null : new WebFetchEngineEnum(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

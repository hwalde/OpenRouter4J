package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * How much context to retrieve per result. Applies to Exa, Parallel, and Perplexity engines; ignored with native provider search and Firecrawl. For Exa, pins a fixed per-result character cap (low=5,000, medium=15,000, high=30,000); when omitted, Exa picks an adaptive size per query and document (typically ~2,000–4,000 characters per result). For Parallel, controls the total characters across all results; when omitted, Parallel uses its own default size. For Perplexity, maps directly to the Search API's native search_context_size parameter. Overridden by `max_characters` when both are set.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class SearchQualityLevel extends JsonValue {
    public static final SearchQualityLevel LOW = of("low");
    public static final SearchQualityLevel MEDIUM = of("medium");
    public static final SearchQualityLevel HIGH = of("high");

    private SearchQualityLevel(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SearchQualityLevel of(Object raw) {
        return raw == null ? null : new SearchQualityLevel(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}

package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Router-local regex/BM25 or caller-owned custom search.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DeferredToolsSearchStrategy extends JsonValue {

    private DeferredToolsSearchStrategy(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DeferredToolsSearchStrategy of(Object raw) {
        return raw == null ? null : new DeferredToolsSearchStrategy(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code DeferredRegexSearch} form. */
    public static DeferredToolsSearchStrategy of(DeferredRegexSearch value) {
        return of((Object) value);
    }

    /** @return this value as {@code DeferredRegexSearch}, or {@code null} when it has another form */
    public DeferredRegexSearch asDeferredRegexSearch() {
        return Json.<DeferredRegexSearch>as(raw(), DeferredRegexSearch::matches, DeferredRegexSearch::of);
    }

    /** Creates this value from its {@code DeferredBm25Search} form. */
    public static DeferredToolsSearchStrategy of(DeferredBm25Search value) {
        return of((Object) value);
    }

    /** @return this value as {@code DeferredBm25Search}, or {@code null} when it has another form */
    public DeferredBm25Search asDeferredBm25Search() {
        return Json.<DeferredBm25Search>as(raw(), DeferredBm25Search::matches, DeferredBm25Search::of);
    }

    /** Creates this value from its {@code DeferredCustomSearch} form. */
    public static DeferredToolsSearchStrategy of(DeferredCustomSearch value) {
        return of((Object) value);
    }

    /** @return this value as {@code DeferredCustomSearch}, or {@code null} when it has another form */
    public DeferredCustomSearch asDeferredCustomSearch() {
        return Json.<DeferredCustomSearch>as(raw(), DeferredCustomSearch::matches, DeferredCustomSearch::of);
    }

    /** @return JSON field {@code max_results}, which every form has, or {@code null} when absent */
    public Long maxResults() {
        return get("max_results", Json::integer);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}

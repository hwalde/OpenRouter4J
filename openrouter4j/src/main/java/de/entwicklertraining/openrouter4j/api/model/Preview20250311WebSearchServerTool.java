package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Web search preview tool configuration (2025-03-11 version)
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class Preview20250311WebSearchServerTool extends JsonValue {

    private Preview20250311WebSearchServerTool(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static Preview20250311WebSearchServerTool of(Object raw) {
        return raw == null ? null : new Preview20250311WebSearchServerTool(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "web_search_preview_2025_03_11") && raw != null;
    }

    /**
     * Set to true to let the provider's own search run on an API key with a spend limit even when OpenRouter can't cap how many searches the provider runs, as with Google Search on Gemini. Takes effect only when a workspace admin has turned on uncapped native search for `openrouter:web_search` on the workspace's Server Tools page. Without both, such a request uses Exa instead. A request can then go over the key's remaining limit by the cost of the provider's searches; the overage is billed to your credits. Ignored on keys without a spend limit and when the provider accepts a search cap.
     *
     * @return JSON field {@code allow_uncapped_native}, {@code null} (a list or map: empty) when absent
     */
    public Boolean allowUncappedNative() {
        return get("allow_uncapped_native", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code engine}, {@code null} (a list or map: empty) when absent
     */
    public WebSearchEngineEnum engine() {
        return get("engine", WebSearchEngineEnum::of);
    }

    /**
     *
     *
     * @return JSON field {@code filters}, {@code null} (a list or map: empty) when absent
     */
    public WebSearchDomainFilter filters() {
        return get("filters", WebSearchDomainFilter::of);
    }

    /**
     * Maximum number of search results to return per search call. Defaults to 5. Applies to Exa, Firecrawl, Parallel, and Perplexity engines; ignored with native provider search. Perplexity supports a maximum of 20; values above 20 are clamped.
     *
     * @return JSON field {@code max_results}, {@code null} (a list or map: empty) when absent
     */
    public Long maxResults() {
        return get("max_results", Json::integer);
    }

    /**
     * Maximum number of web searches the model may perform in a single request. Once reached, further search calls return an error result instead of executing. Applies to the Exa, Firecrawl, Parallel, and Perplexity engines. With native provider search, forwarded only to Anthropic (as `max_uses`); other native search providers have no equivalent parameter and ignore it.
     *
     * @return JSON field {@code max_uses}, {@code null} (a list or map: empty) when absent
     */
    public Long maxUses() {
        return get("max_uses", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code mode}, {@code null} (a list or map: empty) when absent
     */
    public WebSearchMode mode() {
        return get("mode", WebSearchMode::of);
    }

    /**
     *
     *
     * @return JSON field {@code search_context_size}, {@code null} (a list or map: empty) when absent
     */
    public SearchContextSizeEnum searchContextSize() {
        return get("search_context_size", SearchContextSizeEnum::of);
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code user_location}, {@code null} (a list or map: empty) when absent
     */
    public PreviewWebSearchUserLocation userLocation() {
        return get("user_location", PreviewWebSearchUserLocation::of);
    }

    /**
     *
     *
     * @return JSON field {@code x_search}, {@code null} (a list or map: empty) when absent
     */
    public XSearchOptions xSearch() {
        return get("x_search", XSearchOptions::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "web_search_preview_2025_03_11");
        }

        /** Sets {@code allow_uncapped_native}. Set to true to let the provider's own search run on an API key with a spend limit even when OpenRouter can't cap how many searches the provider runs, as with Google Search on Gemini. Takes effect only when a workspace admin has turned on uncapped native search for `openrouter:web_search` on the workspace's Server Tools page. Without both, such a request uses Exa instead. A request can then go over the key's remaining limit by the cost of the provider's searches; the overage is billed to your credits. Ignored on keys without a spend limit and when the provider accepts a search cap. */
        public Builder allowUncappedNative(Boolean value) {
            Json.put(json, "allow_uncapped_native", value);
            return this;
        }

        /** Sets {@code allow_uncapped_native}. Set to true to let the provider's own search run on an API key with a spend limit even when OpenRouter can't cap how many searches the provider runs, as with Google Search on Gemini. Takes effect only when a workspace admin has turned on uncapped native search for `openrouter:web_search` on the workspace's Server Tools page. Without both, such a request uses Exa instead. A request can then go over the key's remaining limit by the cost of the provider's searches; the overage is billed to your credits. Ignored on keys without a spend limit and when the provider accepts a search cap. */
        public Builder allowUncappedNative(boolean value) {
            Json.put(json, "allow_uncapped_native", value);
            return this;
        }

        /** Sets {@code engine}.  */
        public Builder engine(WebSearchEngineEnum value) {
            Json.put(json, "engine", value);
            return this;
        }

        /** Sets {@code engine}.  */
        public Builder engine(String value) {
            Json.put(json, "engine", WebSearchEngineEnum.of(value));
            return this;
        }

        /** Sets {@code filters}.  */
        public Builder filters(WebSearchDomainFilter value) {
            Json.put(json, "filters", value);
            return this;
        }

        /** Sets {@code filters}.  */
        public Builder filters(UnaryOperator<WebSearchDomainFilter.Builder> spec) {
            Json.put(json, "filters", spec.apply(WebSearchDomainFilter.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code filters}. */
        public Builder filtersNull() {
            json.put("filters", JSONObject.NULL);
            return this;
        }

        /** Sets {@code max_results}. Maximum number of search results to return per search call. Defaults to 5. Applies to Exa, Firecrawl, Parallel, and Perplexity engines; ignored with native provider search. Perplexity supports a maximum of 20; values above 20 are clamped. */
        public Builder maxResults(Long value) {
            Json.put(json, "max_results", value);
            return this;
        }

        /** Sets {@code max_results}. Maximum number of search results to return per search call. Defaults to 5. Applies to Exa, Firecrawl, Parallel, and Perplexity engines; ignored with native provider search. Perplexity supports a maximum of 20; values above 20 are clamped. */
        public Builder maxResults(long value) {
            Json.put(json, "max_results", value);
            return this;
        }

        /** Sets {@code max_uses}. Maximum number of web searches the model may perform in a single request. Once reached, further search calls return an error result instead of executing. Applies to the Exa, Firecrawl, Parallel, and Perplexity engines. With native provider search, forwarded only to Anthropic (as `max_uses`); other native search providers have no equivalent parameter and ignore it. */
        public Builder maxUses(Long value) {
            Json.put(json, "max_uses", value);
            return this;
        }

        /** Sets {@code max_uses}. Maximum number of web searches the model may perform in a single request. Once reached, further search calls return an error result instead of executing. Applies to the Exa, Firecrawl, Parallel, and Perplexity engines. With native provider search, forwarded only to Anthropic (as `max_uses`); other native search providers have no equivalent parameter and ignore it. */
        public Builder maxUses(long value) {
            Json.put(json, "max_uses", value);
            return this;
        }

        /** Sets {@code mode}.  */
        public Builder mode(WebSearchMode value) {
            Json.put(json, "mode", value);
            return this;
        }

        /** Sets {@code mode}.  */
        public Builder mode(String value) {
            Json.put(json, "mode", WebSearchMode.of(value));
            return this;
        }

        /** Sets {@code search_context_size}.  */
        public Builder searchContextSize(SearchContextSizeEnum value) {
            Json.put(json, "search_context_size", value);
            return this;
        }

        /** Sets {@code search_context_size}.  */
        public Builder searchContextSize(String value) {
            Json.put(json, "search_context_size", SearchContextSizeEnum.of(value));
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets {@code user_location}.  */
        public Builder userLocation(PreviewWebSearchUserLocation value) {
            Json.put(json, "user_location", value);
            return this;
        }

        /** Sets {@code user_location}.  */
        public Builder userLocation(UnaryOperator<PreviewWebSearchUserLocation.Builder> spec) {
            Json.put(json, "user_location", spec.apply(PreviewWebSearchUserLocation.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code user_location}. */
        public Builder userLocationNull() {
            json.put("user_location", JSONObject.NULL);
            return this;
        }

        /** Sets {@code x_search}.  */
        public Builder xSearch(XSearchOptions value) {
            Json.put(json, "x_search", value);
            return this;
        }

        /** Sets {@code x_search}.  */
        public Builder xSearch(UnaryOperator<XSearchOptions.Builder> spec) {
            Json.put(json, "x_search", spec.apply(XSearchOptions.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public Preview20250311WebSearchServerTool build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

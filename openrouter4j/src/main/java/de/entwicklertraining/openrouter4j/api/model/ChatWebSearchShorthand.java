package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Web search tool using OpenAI Responses API syntax. Automatically converted to openrouter:web_search.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatWebSearchShorthand extends JsonValue {

    private ChatWebSearchShorthand(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatWebSearchShorthand of(Object raw) {
        return raw == null ? null : new ChatWebSearchShorthand(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "web_search", "web_search_preview", "web_search_preview_2025_03_11", "web_search_2025_08_26") && raw != null;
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
     * Limit search results to these domains. Supported by Exa, Firecrawl, Parallel, Perplexity, and most native providers (Anthropic, OpenAI, SpaceXSI). Cannot be used with excluded_domains.
     *
     * @return JSON field {@code allowed_domains}, {@code null} (a list or map: empty) when absent
     */
    public List<String> allowedDomains() {
        return getList("allowed_domains", Json.list(Json::string));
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
     * Alias of `excluded_domains`, matching the name the `web` plugin uses. Cannot be set together with `excluded_domains`.
     *
     * @return JSON field {@code exclude_domains}, {@code null} (a list or map: empty) when absent
     */
    public List<String> excludeDomains() {
        return getList("exclude_domains", Json.list(Json::string));
    }

    /**
     * Exclude search results from these domains. Supported by Exa, Firecrawl, Parallel, Perplexity, Anthropic, OpenAI, and SpaceXSI. Cannot be used with allowed_domains.
     *
     * @return JSON field {@code excluded_domains}, {@code null} (a list or map: empty) when absent
     */
    public List<String> excludedDomains() {
        return getList("excluded_domains", Json.list(Json::string));
    }

    /**
     * Alias of `allowed_domains`, matching the name the `web` plugin uses. Cannot be set together with `allowed_domains`.
     *
     * @return JSON field {@code include_domains}, {@code null} (a list or map: empty) when absent
     */
    public List<String> includeDomains() {
        return getList("include_domains", Json.list(Json::string));
    }

    /**
     * Exact maximum number of characters of content per search result. Applies to the Exa, Parallel, and Perplexity engines; ignored with native provider search and Firecrawl. For Exa, caps highlight content per result. For Parallel, caps excerpt content per result (default 1,500 when omitted). For Perplexity, maps to the native `max_tokens_per_page` parameter (converted from characters to tokens) and trims the response to the exact character cap. When both `max_characters` and `search_context_size` are set, `max_characters` takes precedence. When omitted, falls back to `search_context_size` mapping (Exa) or engine defaults (Parallel, Perplexity).
     *
     * @return JSON field {@code max_characters}, {@code null} (a list or map: empty) when absent
     */
    public Long maxCharacters() {
        return get("max_characters", Json::integer);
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
     * Maximum total number of search results across all search calls in a single request. Once this limit is reached, the tool will stop returning new results. Useful for controlling cost and context size in agentic loops. Defaults to 50 when not specified.
     *
     * @return JSON field {@code max_total_results}, {@code null} (a list or map: empty) when absent
     */
    public Long maxTotalResults() {
        return get("max_total_results", Json::integer);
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
     * @return JSON field {@code parameters}, {@code null} (a list or map: empty) when absent
     */
    public WebSearchConfig parameters() {
        return get("parameters", WebSearchConfig::of);
    }

    /**
     *
     *
     * @return JSON field {@code search_context_size}, {@code null} (a list or map: empty) when absent
     */
    public SearchQualityLevel searchContextSize() {
        return get("search_context_size", SearchQualityLevel::of);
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
    public WebSearchUserLocationServerTool userLocation() {
        return get("user_location", WebSearchUserLocationServerTool::of);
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

        /** Sets {@code allowed_domains}. Limit search results to these domains. Supported by Exa, Firecrawl, Parallel, Perplexity, and most native providers (Anthropic, OpenAI, SpaceXSI). Cannot be used with excluded_domains. */
        public Builder allowedDomains(List<String> value) {
            Json.put(json, "allowed_domains", value);
            return this;
        }

        /** Sets {@code allowed_domains}. Limit search results to these domains. Supported by Exa, Firecrawl, Parallel, Perplexity, and most native providers (Anthropic, OpenAI, SpaceXSI). Cannot be used with excluded_domains. */
        public Builder allowedDomains(String... values) {
            Json.put(json, "allowed_domains", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code allowed_domains}. Limit search results to these domains. Supported by Exa, Firecrawl, Parallel, Perplexity, and most native providers (Anthropic, OpenAI, SpaceXSI). Cannot be used with excluded_domains. */
        public Builder addAllowedDomain(String value) {
            Json.add(json, "allowed_domains", value);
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

        /** Sets {@code exclude_domains}. Alias of `excluded_domains`, matching the name the `web` plugin uses. Cannot be set together with `excluded_domains`. */
        public Builder excludeDomains(List<String> value) {
            Json.put(json, "exclude_domains", value);
            return this;
        }

        /** Sets {@code exclude_domains}. Alias of `excluded_domains`, matching the name the `web` plugin uses. Cannot be set together with `excluded_domains`. */
        public Builder excludeDomains(String... values) {
            Json.put(json, "exclude_domains", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code exclude_domains}. Alias of `excluded_domains`, matching the name the `web` plugin uses. Cannot be set together with `excluded_domains`. */
        public Builder addExcludeDomain(String value) {
            Json.add(json, "exclude_domains", value);
            return this;
        }

        /** Sets {@code excluded_domains}. Exclude search results from these domains. Supported by Exa, Firecrawl, Parallel, Perplexity, Anthropic, OpenAI, and SpaceXSI. Cannot be used with allowed_domains. */
        public Builder excludedDomains(List<String> value) {
            Json.put(json, "excluded_domains", value);
            return this;
        }

        /** Sets {@code excluded_domains}. Exclude search results from these domains. Supported by Exa, Firecrawl, Parallel, Perplexity, Anthropic, OpenAI, and SpaceXSI. Cannot be used with allowed_domains. */
        public Builder excludedDomains(String... values) {
            Json.put(json, "excluded_domains", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code excluded_domains}. Exclude search results from these domains. Supported by Exa, Firecrawl, Parallel, Perplexity, Anthropic, OpenAI, and SpaceXSI. Cannot be used with allowed_domains. */
        public Builder addExcludedDomain(String value) {
            Json.add(json, "excluded_domains", value);
            return this;
        }

        /** Sets {@code include_domains}. Alias of `allowed_domains`, matching the name the `web` plugin uses. Cannot be set together with `allowed_domains`. */
        public Builder includeDomains(List<String> value) {
            Json.put(json, "include_domains", value);
            return this;
        }

        /** Sets {@code include_domains}. Alias of `allowed_domains`, matching the name the `web` plugin uses. Cannot be set together with `allowed_domains`. */
        public Builder includeDomains(String... values) {
            Json.put(json, "include_domains", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code include_domains}. Alias of `allowed_domains`, matching the name the `web` plugin uses. Cannot be set together with `allowed_domains`. */
        public Builder addIncludeDomain(String value) {
            Json.add(json, "include_domains", value);
            return this;
        }

        /** Sets {@code max_characters}. Exact maximum number of characters of content per search result. Applies to the Exa, Parallel, and Perplexity engines; ignored with native provider search and Firecrawl. For Exa, caps highlight content per result. For Parallel, caps excerpt content per result (default 1,500 when omitted). For Perplexity, maps to the native `max_tokens_per_page` parameter (converted from characters to tokens) and trims the response to the exact character cap. When both `max_characters` and `search_context_size` are set, `max_characters` takes precedence. When omitted, falls back to `search_context_size` mapping (Exa) or engine defaults (Parallel, Perplexity). */
        public Builder maxCharacters(Long value) {
            Json.put(json, "max_characters", value);
            return this;
        }

        /** Sets {@code max_characters}. Exact maximum number of characters of content per search result. Applies to the Exa, Parallel, and Perplexity engines; ignored with native provider search and Firecrawl. For Exa, caps highlight content per result. For Parallel, caps excerpt content per result (default 1,500 when omitted). For Perplexity, maps to the native `max_tokens_per_page` parameter (converted from characters to tokens) and trims the response to the exact character cap. When both `max_characters` and `search_context_size` are set, `max_characters` takes precedence. When omitted, falls back to `search_context_size` mapping (Exa) or engine defaults (Parallel, Perplexity). */
        public Builder maxCharacters(long value) {
            Json.put(json, "max_characters", value);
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

        /** Sets {@code max_total_results}. Maximum total number of search results across all search calls in a single request. Once this limit is reached, the tool will stop returning new results. Useful for controlling cost and context size in agentic loops. Defaults to 50 when not specified. */
        public Builder maxTotalResults(Long value) {
            Json.put(json, "max_total_results", value);
            return this;
        }

        /** Sets {@code max_total_results}. Maximum total number of search results across all search calls in a single request. Once this limit is reached, the tool will stop returning new results. Useful for controlling cost and context size in agentic loops. Defaults to 50 when not specified. */
        public Builder maxTotalResults(long value) {
            Json.put(json, "max_total_results", value);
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

        /** Sets {@code parameters}.  */
        public Builder parameters(WebSearchConfig value) {
            Json.put(json, "parameters", value);
            return this;
        }

        /** Sets {@code parameters}.  */
        public Builder parameters(UnaryOperator<WebSearchConfig.Builder> spec) {
            Json.put(json, "parameters", spec.apply(WebSearchConfig.builder()).build());
            return this;
        }

        /** Sets {@code search_context_size}.  */
        public Builder searchContextSize(SearchQualityLevel value) {
            Json.put(json, "search_context_size", value);
            return this;
        }

        /** Sets {@code search_context_size}.  */
        public Builder searchContextSize(String value) {
            Json.put(json, "search_context_size", SearchQualityLevel.of(value));
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets {@code user_location}.  */
        public Builder userLocation(WebSearchUserLocationServerTool value) {
            Json.put(json, "user_location", value);
            return this;
        }

        /** Sets {@code user_location}.  */
        public Builder userLocation(UnaryOperator<WebSearchUserLocationServerTool.Builder> spec) {
            Json.put(json, "user_location", spec.apply(WebSearchUserLocationServerTool.builder()).build());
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

        public ChatWebSearchShorthand build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

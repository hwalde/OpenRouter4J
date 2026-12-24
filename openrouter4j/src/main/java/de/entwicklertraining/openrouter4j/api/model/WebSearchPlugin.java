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
public final class WebSearchPlugin extends JsonValue {

    private WebSearchPlugin(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static WebSearchPlugin of(Object raw) {
        return raw == null ? null : new WebSearchPlugin(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "id", "web") && raw != null;
    }

    /**
     * Set to false to disable the web-search plugin for this request. Defaults to true.
     *
     * @return JSON field {@code enabled}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enabled() {
        return get("enabled", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code engine}, {@code null} (a list or map: empty) when absent
     */
    public WebSearchEngine engine() {
        return get("engine", WebSearchEngine::of);
    }

    /**
     * A list of domains to exclude from web search results. Supports wildcards (e.g. "*.substack.com") and path filtering (e.g. "openai.com/blog").
     *
     * @return JSON field {@code exclude_domains}, {@code null} (a list or map: empty) when absent
     */
    public List<String> excludeDomains() {
        return getList("exclude_domains", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * A list of domains to restrict web search results to. Supports wildcards (e.g. "*.substack.com") and path filtering (e.g. "openai.com/blog").
     *
     * @return JSON field {@code include_domains}, {@code null} (a list or map: empty) when absent
     */
    public List<String> includeDomains() {
        return getList("include_domains", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code max_results}, {@code null} (a list or map: empty) when absent
     */
    public Long maxResults() {
        return get("max_results", Json::integer);
    }

    /**
     * Maximum number of times the model can invoke web search in a single turn. Passed through to native providers that support it (e.g. Anthropic).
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
     * @return JSON field {@code search_prompt}, {@code null} (a list or map: empty) when absent
     */
    public String searchPrompt() {
        return get("search_prompt", Json::string);
    }

    /**
     * Approximate user location for location-biased search results. Passed through to native providers that support it (e.g. Anthropic).
     *
     * @return JSON field {@code user_location}, {@code null} (a list or map: empty) when absent
     */
    public WebSearchUserLocation userLocation() {
        return get("user_location", WebSearchUserLocation::of);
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
            json.put("id", "web");
        }

        /** Sets {@code enabled}. Set to false to disable the web-search plugin for this request. Defaults to true. */
        public Builder enabled(Boolean value) {
            Json.put(json, "enabled", value);
            return this;
        }

        /** Sets {@code enabled}. Set to false to disable the web-search plugin for this request. Defaults to true. */
        public Builder enabled(boolean value) {
            Json.put(json, "enabled", value);
            return this;
        }

        /** Sets {@code engine}.  */
        public Builder engine(WebSearchEngine value) {
            Json.put(json, "engine", value);
            return this;
        }

        /** Sets {@code engine}.  */
        public Builder engine(String value) {
            Json.put(json, "engine", WebSearchEngine.of(value));
            return this;
        }

        /** Sets {@code exclude_domains}. A list of domains to exclude from web search results. Supports wildcards (e.g. "*.substack.com") and path filtering (e.g. "openai.com/blog"). */
        public Builder excludeDomains(List<String> value) {
            Json.put(json, "exclude_domains", value);
            return this;
        }

        /** Sets {@code exclude_domains}. A list of domains to exclude from web search results. Supports wildcards (e.g. "*.substack.com") and path filtering (e.g. "openai.com/blog"). */
        public Builder excludeDomains(String... values) {
            Json.put(json, "exclude_domains", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code exclude_domains}. A list of domains to exclude from web search results. Supports wildcards (e.g. "*.substack.com") and path filtering (e.g. "openai.com/blog"). */
        public Builder addExcludeDomain(String value) {
            Json.add(json, "exclude_domains", value);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code include_domains}. A list of domains to restrict web search results to. Supports wildcards (e.g. "*.substack.com") and path filtering (e.g. "openai.com/blog"). */
        public Builder includeDomains(List<String> value) {
            Json.put(json, "include_domains", value);
            return this;
        }

        /** Sets {@code include_domains}. A list of domains to restrict web search results to. Supports wildcards (e.g. "*.substack.com") and path filtering (e.g. "openai.com/blog"). */
        public Builder includeDomains(String... values) {
            Json.put(json, "include_domains", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code include_domains}. A list of domains to restrict web search results to. Supports wildcards (e.g. "*.substack.com") and path filtering (e.g. "openai.com/blog"). */
        public Builder addIncludeDomain(String value) {
            Json.add(json, "include_domains", value);
            return this;
        }

        /** Sets {@code max_results}.  */
        public Builder maxResults(Long value) {
            Json.put(json, "max_results", value);
            return this;
        }

        /** Sets {@code max_results}.  */
        public Builder maxResults(long value) {
            Json.put(json, "max_results", value);
            return this;
        }

        /** Sets {@code max_uses}. Maximum number of times the model can invoke web search in a single turn. Passed through to native providers that support it (e.g. Anthropic). */
        public Builder maxUses(Long value) {
            Json.put(json, "max_uses", value);
            return this;
        }

        /** Sets {@code max_uses}. Maximum number of times the model can invoke web search in a single turn. Passed through to native providers that support it (e.g. Anthropic). */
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

        /** Sets {@code search_prompt}.  */
        public Builder searchPrompt(String value) {
            Json.put(json, "search_prompt", value);
            return this;
        }

        /** Sets {@code user_location}. Approximate user location for location-biased search results. Passed through to native providers that support it (e.g. Anthropic). */
        public Builder userLocation(WebSearchUserLocation value) {
            Json.put(json, "user_location", value);
            return this;
        }

        /** Sets {@code user_location}. Approximate user location for location-biased search results. Passed through to native providers that support it (e.g. Anthropic). */
        public Builder userLocation(UnaryOperator<WebSearchUserLocation.Builder> spec) {
            Json.put(json, "user_location", spec.apply(WebSearchUserLocation.builder()).build());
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

        public WebSearchPlugin build() {

            Json.require(json, "id");

            return of(Json.copy(json));
        }
    }
}

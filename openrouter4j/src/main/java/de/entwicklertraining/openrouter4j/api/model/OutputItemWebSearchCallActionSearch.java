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
public final class OutputItemWebSearchCallActionSearch extends JsonValue {

    private OutputItemWebSearchCallActionSearch(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputItemWebSearchCallActionSearch of(Object raw) {
        return raw == null ? null : new OutputItemWebSearchCallActionSearch(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "search") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code queries}, {@code null} (a list or map: empty) when absent
     */
    public List<String> queries() {
        return getList("queries", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code query}, {@code null} (a list or map: empty) when absent
     */
    public String query() {
        return get("query", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code sources}, {@code null} (a list or map: empty) when absent
     */
    public List<WebSearchSource> sources() {
        return getList("sources", Json.list(WebSearchSource::of));
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "search");
        }

        /** Sets {@code queries}.  */
        public Builder queries(List<String> value) {
            Json.put(json, "queries", value);
            return this;
        }

        /** Sets {@code queries}.  */
        public Builder queries(String... values) {
            Json.put(json, "queries", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code queries}.  */
        public Builder addQuery(String value) {
            Json.add(json, "queries", value);
            return this;
        }

        /** Sets {@code query}.  */
        public Builder query(String value) {
            Json.put(json, "query", value);
            return this;
        }

        /** Sets {@code sources}.  */
        public Builder sources(List<WebSearchSource> value) {
            Json.put(json, "sources", value);
            return this;
        }

        /** Sets {@code sources}.  */
        public Builder sources(WebSearchSource... values) {
            Json.put(json, "sources", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code sources}.  */
        public Builder addSource(WebSearchSource value) {
            Json.add(json, "sources", value);
            return this;
        }

        /** Adds one entry to {@code sources}.  */
        public Builder addSource(UnaryOperator<WebSearchSource.Builder> spec) {
            Json.add(json, "sources", spec.apply(WebSearchSource.builder()).build());
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public OutputItemWebSearchCallActionSearch build() {

            Json.require(json, "query");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

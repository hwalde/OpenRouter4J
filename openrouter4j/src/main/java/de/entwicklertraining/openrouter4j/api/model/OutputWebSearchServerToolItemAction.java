package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The search action performed, matching OpenAI web_search_call.action shape. Includes the query the model issued and optional source URLs returned by the search provider.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class OutputWebSearchServerToolItemAction extends JsonValue {

    private OutputWebSearchServerToolItemAction(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputWebSearchServerToolItemAction of(Object raw) {
        return raw == null ? null : new OutputWebSearchServerToolItemAction(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "search") && raw != null;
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
    public List<OutputWebSearchServerToolItemActionSourcesItem> sources() {
        return getList("sources", Json.list(OutputWebSearchServerToolItemActionSourcesItem::of));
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

        /** Sets {@code query}.  */
        public Builder query(String value) {
            Json.put(json, "query", value);
            return this;
        }

        /** Sets {@code sources}.  */
        public Builder sources(List<OutputWebSearchServerToolItemActionSourcesItem> value) {
            Json.put(json, "sources", value);
            return this;
        }

        /** Sets {@code sources}.  */
        public Builder sources(OutputWebSearchServerToolItemActionSourcesItem... values) {
            Json.put(json, "sources", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code sources}.  */
        public Builder addSource(OutputWebSearchServerToolItemActionSourcesItem value) {
            Json.add(json, "sources", value);
            return this;
        }

        /** Adds one entry to {@code sources}.  */
        public Builder addSource(UnaryOperator<OutputWebSearchServerToolItemActionSourcesItem.Builder> spec) {
            Json.add(json, "sources", spec.apply(OutputWebSearchServerToolItemActionSourcesItem.builder()).build());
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

        public OutputWebSearchServerToolItemAction build() {

            Json.require(json, "query");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

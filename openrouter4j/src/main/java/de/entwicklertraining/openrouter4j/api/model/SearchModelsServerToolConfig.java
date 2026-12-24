package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Configuration for the openrouter:experimental__search_models server tool
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class SearchModelsServerToolConfig extends JsonValue {

    private SearchModelsServerToolConfig(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SearchModelsServerToolConfig of(Object raw) {
        return raw == null ? null : new SearchModelsServerToolConfig(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Maximum number of models to return. Defaults to 5, max 20.
     *
     * @return JSON field {@code max_results}, {@code null} (a list or map: empty) when absent
     */
    public Long maxResults() {
        return get("max_results", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code max_results}. Maximum number of models to return. Defaults to 5, max 20. */
        public Builder maxResults(Long value) {
            Json.put(json, "max_results", value);
            return this;
        }

        /** Sets {@code max_results}. Maximum number of models to return. Defaults to 5, max 20. */
        public Builder maxResults(long value) {
            Json.put(json, "max_results", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public SearchModelsServerToolConfig build() {

            return of(Json.copy(json));
        }
    }
}

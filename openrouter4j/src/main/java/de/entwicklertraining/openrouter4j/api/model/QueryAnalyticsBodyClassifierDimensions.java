package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Group results by custom classifier tags, breaking down metrics by the specified dimension values. Requires an active classifier on the workspace.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class QueryAnalyticsBodyClassifierDimensions extends JsonValue {

    private QueryAnalyticsBodyClassifierDimensions(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static QueryAnalyticsBodyClassifierDimensions of(Object raw) {
        return raw == null ? null : new QueryAnalyticsBodyClassifierDimensions(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "classifier_id") && raw != null;
    }

    /**
     * UUID of the classifier whose tags to group by.
     *
     * @return JSON field {@code classifier_id}, {@code null} (a list or map: empty) when absent
     */
    public String classifierId() {
        return get("classifier_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code dimension_names}, {@code null} (a list or map: empty) when absent
     */
    public List<String> dimensionNames() {
        return getList("dimension_names", Json.list(Json::string));
    }

    /**
     * When true, also include generations that have no tag from this classifier. Defaults to false, which returns only classified generations.
     *
     * @return JSON field {@code include_nulls}, {@code null} (a list or map: empty) when absent
     */
    public Boolean includeNulls() {
        return get("include_nulls", Json::bool);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code classifier_id}. UUID of the classifier whose tags to group by. */
        public Builder classifierId(String value) {
            Json.put(json, "classifier_id", value);
            return this;
        }

        /** Sets {@code dimension_names}.  */
        public Builder dimensionNames(List<String> value) {
            Json.put(json, "dimension_names", value);
            return this;
        }

        /** Sets {@code dimension_names}.  */
        public Builder dimensionNames(String... values) {
            Json.put(json, "dimension_names", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code dimension_names}.  */
        public Builder addDimensionName(String value) {
            Json.add(json, "dimension_names", value);
            return this;
        }

        /** Sets {@code include_nulls}. When true, also include generations that have no tag from this classifier. Defaults to false, which returns only classified generations. */
        public Builder includeNulls(Boolean value) {
            Json.put(json, "include_nulls", value);
            return this;
        }

        /** Sets {@code include_nulls}. When true, also include generations that have no tag from this classifier. Defaults to false, which returns only classified generations. */
        public Builder includeNulls(boolean value) {
            Json.put(json, "include_nulls", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public QueryAnalyticsBodyClassifierDimensions build() {

            Json.require(json, "classifier_id");

            return of(Json.copy(json));
        }
    }
}

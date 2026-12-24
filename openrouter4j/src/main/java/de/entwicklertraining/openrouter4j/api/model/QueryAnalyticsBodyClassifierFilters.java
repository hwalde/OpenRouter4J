package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Filter results to generations with specific classifier tag values. Can be combined with classifier_dimensions (must use the same classifier_id) or used independently with standard dimensions.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class QueryAnalyticsBodyClassifierFilters extends JsonValue {

    private QueryAnalyticsBodyClassifierFilters(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static QueryAnalyticsBodyClassifierFilters of(Object raw) {
        return raw == null ? null : new QueryAnalyticsBodyClassifierFilters(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "classifier_id") && Json.has(raw, "filters") && raw != null;
    }

    /**
     * UUID of the classifier whose tags to filter by. Must match classifier_dimensions.classifier_id when both are specified.
     *
     * @return JSON field {@code classifier_id}, {@code null} (a list or map: empty) when absent
     */
    public String classifierId() {
        return get("classifier_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code filters}, {@code null} (a list or map: empty) when absent
     */
    public List<ClassifierFiltersFilter> filters() {
        return getList("filters", Json.list(ClassifierFiltersFilter::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code classifier_id}. UUID of the classifier whose tags to filter by. Must match classifier_dimensions.classifier_id when both are specified. */
        public Builder classifierId(String value) {
            Json.put(json, "classifier_id", value);
            return this;
        }

        /** Sets {@code filters}.  */
        public Builder filters(List<ClassifierFiltersFilter> value) {
            Json.put(json, "filters", value);
            return this;
        }

        /** Sets {@code filters}.  */
        public Builder filters(ClassifierFiltersFilter... values) {
            Json.put(json, "filters", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code filters}.  */
        public Builder addFilter(ClassifierFiltersFilter value) {
            Json.add(json, "filters", value);
            return this;
        }

        /** Adds one entry to {@code filters}.  */
        public Builder addFilter(ClassifierScalarFilter value) {
            Json.add(json, "filters", ClassifierFiltersFilter.of(value));
            return this;
        }

        /** Adds one entry to {@code filters}.  */
        public Builder addFilter(ClassifierSetFilter value) {
            Json.add(json, "filters", ClassifierFiltersFilter.of(value));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public QueryAnalyticsBodyClassifierFilters build() {

            Json.require(json, "classifier_id");

            Json.require(json, "filters");

            return of(Json.copy(json));
        }
    }
}

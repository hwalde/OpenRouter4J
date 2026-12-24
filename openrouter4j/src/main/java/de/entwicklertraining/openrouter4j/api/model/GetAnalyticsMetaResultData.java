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
public final class GetAnalyticsMetaResultData extends JsonValue {

    private GetAnalyticsMetaResultData(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static GetAnalyticsMetaResultData of(Object raw) {
        return raw == null ? null : new GetAnalyticsMetaResultData(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "dimensions") && Json.has(raw, "granularities") && Json.has(raw, "metrics") && Json.has(raw, "operators") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code dimensions}, {@code null} (a list or map: empty) when absent
     */
    public List<GetAnalyticsMetaResultDataDimensionsItem> dimensions() {
        return getList("dimensions", Json.list(GetAnalyticsMetaResultDataDimensionsItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code granularities}, {@code null} (a list or map: empty) when absent
     */
    public List<GetAnalyticsMetaResultDataGranularitiesItem> granularities() {
        return getList("granularities", Json.list(GetAnalyticsMetaResultDataGranularitiesItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code metrics}, {@code null} (a list or map: empty) when absent
     */
    public List<GetAnalyticsMetaResultDataMetricsItem> metrics() {
        return getList("metrics", Json.list(GetAnalyticsMetaResultDataMetricsItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code operators}, {@code null} (a list or map: empty) when absent
     */
    public List<Operator> operators() {
        return getList("operators", Json.list(Operator::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code dimensions}.  */
        public Builder dimensions(List<GetAnalyticsMetaResultDataDimensionsItem> value) {
            Json.put(json, "dimensions", value);
            return this;
        }

        /** Sets {@code dimensions}.  */
        public Builder dimensions(GetAnalyticsMetaResultDataDimensionsItem... values) {
            Json.put(json, "dimensions", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code dimensions}.  */
        public Builder addDimension(GetAnalyticsMetaResultDataDimensionsItem value) {
            Json.add(json, "dimensions", value);
            return this;
        }

        /** Adds one entry to {@code dimensions}.  */
        public Builder addDimension(UnaryOperator<GetAnalyticsMetaResultDataDimensionsItem.Builder> spec) {
            Json.add(json, "dimensions", spec.apply(GetAnalyticsMetaResultDataDimensionsItem.builder()).build());
            return this;
        }

        /** Sets {@code granularities}.  */
        public Builder granularities(List<GetAnalyticsMetaResultDataGranularitiesItem> value) {
            Json.put(json, "granularities", value);
            return this;
        }

        /** Sets {@code granularities}.  */
        public Builder granularities(GetAnalyticsMetaResultDataGranularitiesItem... values) {
            Json.put(json, "granularities", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code granularities}.  */
        public Builder addGranularity(GetAnalyticsMetaResultDataGranularitiesItem value) {
            Json.add(json, "granularities", value);
            return this;
        }

        /** Adds one entry to {@code granularities}.  */
        public Builder addGranularity(UnaryOperator<GetAnalyticsMetaResultDataGranularitiesItem.Builder> spec) {
            Json.add(json, "granularities", spec.apply(GetAnalyticsMetaResultDataGranularitiesItem.builder()).build());
            return this;
        }

        /** Sets {@code metrics}.  */
        public Builder metrics(List<GetAnalyticsMetaResultDataMetricsItem> value) {
            Json.put(json, "metrics", value);
            return this;
        }

        /** Sets {@code metrics}.  */
        public Builder metrics(GetAnalyticsMetaResultDataMetricsItem... values) {
            Json.put(json, "metrics", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code metrics}.  */
        public Builder addMetric(GetAnalyticsMetaResultDataMetricsItem value) {
            Json.add(json, "metrics", value);
            return this;
        }

        /** Adds one entry to {@code metrics}.  */
        public Builder addMetric(UnaryOperator<GetAnalyticsMetaResultDataMetricsItem.Builder> spec) {
            Json.add(json, "metrics", spec.apply(GetAnalyticsMetaResultDataMetricsItem.builder()).build());
            return this;
        }

        /** Sets {@code operators}.  */
        public Builder operators(List<Operator> value) {
            Json.put(json, "operators", value);
            return this;
        }

        /** Sets {@code operators}.  */
        public Builder operators(Operator... values) {
            Json.put(json, "operators", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code operators}.  */
        public Builder addOperator(Operator value) {
            Json.add(json, "operators", value);
            return this;
        }

        /** Adds one entry to {@code operators}.  */
        public Builder addOperator(UnaryOperator<Operator.Builder> spec) {
            Json.add(json, "operators", spec.apply(Operator.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public GetAnalyticsMetaResultData build() {

            Json.require(json, "dimensions");

            Json.require(json, "granularities");

            Json.require(json, "metrics");

            Json.require(json, "operators");

            return of(Json.copy(json));
        }
    }
}

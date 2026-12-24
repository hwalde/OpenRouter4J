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
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code dimensions}, or {@code null} when absent
     */
    public List<GetAnalyticsMetaResultDataDimensionsItem> dimensions() {
        return get("dimensions", Json.list(GetAnalyticsMetaResultDataDimensionsItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code granularities}, or {@code null} when absent
     */
    public List<GetAnalyticsMetaResultDataGranularitiesItem> granularities() {
        return get("granularities", Json.list(GetAnalyticsMetaResultDataGranularitiesItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code metrics}, or {@code null} when absent
     */
    public List<GetAnalyticsMetaResultDataMetricsItem> metrics() {
        return get("metrics", Json.list(GetAnalyticsMetaResultDataMetricsItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code operators}, or {@code null} when absent
     */
    public List<Operator> operators() {
        return get("operators", Json.list(Operator::of));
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

            return of(json);
        }
    }
}

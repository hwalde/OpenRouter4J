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
public final class ExtractionForecastStep extends JsonValue {

    private ExtractionForecastStep(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ExtractionForecastStep of(Object raw) {
        return raw == null ? null : new ExtractionForecastStep(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "value") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code mean}, {@code null} (a list or map: empty) when absent
     */
    public ExtractionForecastStepMean mean() {
        return get("mean", ExtractionForecastStepMean::of);
    }

    /**
     *
     *
     * @return JSON field {@code median}, {@code null} (a list or map: empty) when absent
     */
    public ExtractionForecastStepMedian median() {
        return get("median", ExtractionForecastStepMedian::of);
    }

    /**
     * Probability mass above `max`.
     *
     * @return JSON field {@code p_above}, {@code null} (a list or map: empty) when absent
     */
    public Double pAbove() {
        return get("p_above", Json::number);
    }

    /**
     * Probability mass below `min`.
     *
     * @return JSON field {@code p_below}, {@code null} (a list or map: empty) when absent
     */
    public Double pBelow() {
        return get("p_below", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code p10}, {@code null} (a list or map: empty) when absent
     */
    public ExtractionForecastStepP10 p10() {
        return get("p10", ExtractionForecastStepP10::of);
    }

    /**
     *
     *
     * @return JSON field {@code p90}, {@code null} (a list or map: empty) when absent
     */
    public ExtractionForecastStepP90 p90() {
        return get("p90", ExtractionForecastStepP90::of);
    }

    /**
     * 99 percentiles, present when the provider is asked for quantiles.
     *
     * @return JSON field {@code quantiles}, {@code null} (a list or map: empty) when absent
     */
    public List<ExtractionForecastStepQuantilesItem> quantiles() {
        return getList("quantiles", Json.list(ExtractionForecastStepQuantilesItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code value}, {@code null} (a list or map: empty) when absent
     */
    public ExtractionForecastStepValue value() {
        return get("value", ExtractionForecastStepValue::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code mean}.  */
        public Builder mean(ExtractionForecastStepMean value) {
            Json.put(json, "mean", value);
            return this;
        }

        /** Sets {@code mean}.  */
        public Builder mean(Double value) {
            Json.put(json, "mean", ExtractionForecastStepMean.of(value));
            return this;
        }

        /** Sets {@code mean}.  */
        public Builder mean(double value) {
            Json.put(json, "mean", ExtractionForecastStepMean.of((Double) value));
            return this;
        }

        /** Sets {@code mean}.  */
        public Builder mean(String value) {
            Json.put(json, "mean", ExtractionForecastStepMean.of(value));
            return this;
        }

        /** Sets {@code median}.  */
        public Builder median(ExtractionForecastStepMedian value) {
            Json.put(json, "median", value);
            return this;
        }

        /** Sets {@code median}.  */
        public Builder median(Double value) {
            Json.put(json, "median", ExtractionForecastStepMedian.of(value));
            return this;
        }

        /** Sets {@code median}.  */
        public Builder median(double value) {
            Json.put(json, "median", ExtractionForecastStepMedian.of((Double) value));
            return this;
        }

        /** Sets {@code median}.  */
        public Builder median(String value) {
            Json.put(json, "median", ExtractionForecastStepMedian.of(value));
            return this;
        }

        /** Sets {@code p_above}. Probability mass above `max`. */
        public Builder pAbove(Double value) {
            Json.put(json, "p_above", value);
            return this;
        }

        /** Sets {@code p_above}. Probability mass above `max`. */
        public Builder pAbove(double value) {
            Json.put(json, "p_above", value);
            return this;
        }

        /** Sets {@code p_below}. Probability mass below `min`. */
        public Builder pBelow(Double value) {
            Json.put(json, "p_below", value);
            return this;
        }

        /** Sets {@code p_below}. Probability mass below `min`. */
        public Builder pBelow(double value) {
            Json.put(json, "p_below", value);
            return this;
        }

        /** Sets {@code p10}.  */
        public Builder p10(ExtractionForecastStepP10 value) {
            Json.put(json, "p10", value);
            return this;
        }

        /** Sets {@code p10}.  */
        public Builder p10(Double value) {
            Json.put(json, "p10", ExtractionForecastStepP10.of(value));
            return this;
        }

        /** Sets {@code p10}.  */
        public Builder p10(double value) {
            Json.put(json, "p10", ExtractionForecastStepP10.of((Double) value));
            return this;
        }

        /** Sets {@code p10}.  */
        public Builder p10(String value) {
            Json.put(json, "p10", ExtractionForecastStepP10.of(value));
            return this;
        }

        /** Sets {@code p90}.  */
        public Builder p90(ExtractionForecastStepP90 value) {
            Json.put(json, "p90", value);
            return this;
        }

        /** Sets {@code p90}.  */
        public Builder p90(Double value) {
            Json.put(json, "p90", ExtractionForecastStepP90.of(value));
            return this;
        }

        /** Sets {@code p90}.  */
        public Builder p90(double value) {
            Json.put(json, "p90", ExtractionForecastStepP90.of((Double) value));
            return this;
        }

        /** Sets {@code p90}.  */
        public Builder p90(String value) {
            Json.put(json, "p90", ExtractionForecastStepP90.of(value));
            return this;
        }

        /** Sets {@code quantiles}. 99 percentiles, present when the provider is asked for quantiles. */
        public Builder quantiles(List<ExtractionForecastStepQuantilesItem> value) {
            Json.put(json, "quantiles", value);
            return this;
        }

        /** Sets {@code quantiles}. 99 percentiles, present when the provider is asked for quantiles. */
        public Builder quantiles(ExtractionForecastStepQuantilesItem... values) {
            Json.put(json, "quantiles", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code quantiles}. 99 percentiles, present when the provider is asked for quantiles. */
        public Builder quantiles(String... values) {
            Json.put(json, "quantiles", java.util.Arrays.stream(values).map(ExtractionForecastStepQuantilesItem::of).toList());
            return this;
        }

        /** Adds one entry to {@code quantiles}. 99 percentiles, present when the provider is asked for quantiles. */
        public Builder addQuantile(ExtractionForecastStepQuantilesItem value) {
            Json.add(json, "quantiles", value);
            return this;
        }

        /** Adds one entry to {@code quantiles}. 99 percentiles, present when the provider is asked for quantiles. */
        public Builder addQuantile(Double value) {
            Json.add(json, "quantiles", ExtractionForecastStepQuantilesItem.of(value));
            return this;
        }

        /** Adds one entry to {@code quantiles}. 99 percentiles, present when the provider is asked for quantiles. */
        public Builder addQuantile(String value) {
            Json.add(json, "quantiles", ExtractionForecastStepQuantilesItem.of(value));
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(ExtractionForecastStepValue value) {
            Json.put(json, "value", value);
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(Double value) {
            Json.put(json, "value", ExtractionForecastStepValue.of(value));
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(double value) {
            Json.put(json, "value", ExtractionForecastStepValue.of((Double) value));
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(String value) {
            Json.put(json, "value", ExtractionForecastStepValue.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code value}. */
        public Builder valueNull() {
            json.put("value", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ExtractionForecastStep build() {

            Json.require(json, "value");

            return of(Json.copy(json));
        }
    }
}

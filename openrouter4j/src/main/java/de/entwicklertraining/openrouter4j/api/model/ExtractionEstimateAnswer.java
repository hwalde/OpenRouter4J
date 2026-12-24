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
public final class ExtractionEstimateAnswer extends JsonValue {

    private ExtractionEstimateAnswer(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ExtractionEstimateAnswer of(Object raw) {
        return raw == null ? null : new ExtractionEstimateAnswer(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "estimate") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code confidence}, {@code null} (a list or map: empty) when absent
     */
    public Double confidence() {
        return get("confidence", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code guess}, {@code null} (a list or map: empty) when absent
     */
    public ExtractionEstimateAnswerGuess guess() {
        return get("guess", ExtractionEstimateAnswerGuess::of);
    }

    /**
     *
     *
     * @return JSON field {@code mean}, {@code null} (a list or map: empty) when absent
     */
    public ExtractionEstimateAnswerMean mean() {
        return get("mean", ExtractionEstimateAnswerMean::of);
    }

    /**
     *
     *
     * @return JSON field {@code median}, {@code null} (a list or map: empty) when absent
     */
    public ExtractionEstimateAnswerMedian median() {
        return get("median", ExtractionEstimateAnswerMedian::of);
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
     * Probability that the state contains nothing for this field.
     *
     * @return JSON field {@code p_null}, {@code null} (a list or map: empty) when absent
     */
    public Double pNull() {
        return get("p_null", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code p10}, {@code null} (a list or map: empty) when absent
     */
    public ExtractionEstimateAnswerP10 p10() {
        return get("p10", ExtractionEstimateAnswerP10::of);
    }

    /**
     *
     *
     * @return JSON field {@code p90}, {@code null} (a list or map: empty) when absent
     */
    public ExtractionEstimateAnswerP90 p90() {
        return get("p90", ExtractionEstimateAnswerP90::of);
    }

    /**
     * 99 percentiles, present when the provider is asked for quantiles.
     *
     * @return JSON field {@code quantiles}, {@code null} (a list or map: empty) when absent
     */
    public List<ExtractionEstimateAnswerQuantilesItem> quantiles() {
        return getList("quantiles", Json.list(ExtractionEstimateAnswerQuantilesItem::of));
    }

    /**
     * Set to `image` or `document` when the answer was read from an image or a PDF rather than the state text.
     *
     * @return JSON field {@code source}, {@code null} (a list or map: empty) when absent
     */
    public String source() {
        return get("source", Json::string);
    }

    /**
     * Confidence in the spelling of text read from an image.
     *
     * @return JSON field {@code spell_confidence}, {@code null} (a list or map: empty) when absent
     */
    public Double spellConfidence() {
        return get("spell_confidence", Json::number);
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
     * @return JSON field {@code value}, {@code null} (a list or map: empty) when absent
     */
    public ExtractionEstimateAnswerValue value() {
        return get("value", ExtractionEstimateAnswerValue::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "estimate");
        }

        /** Sets {@code confidence}.  */
        public Builder confidence(Double value) {
            Json.put(json, "confidence", value);
            return this;
        }

        /** Sets {@code confidence}.  */
        public Builder confidence(double value) {
            Json.put(json, "confidence", value);
            return this;
        }

        /** Sets {@code guess}.  */
        public Builder guess(ExtractionEstimateAnswerGuess value) {
            Json.put(json, "guess", value);
            return this;
        }

        /** Sets {@code guess}.  */
        public Builder guess(Double value) {
            Json.put(json, "guess", ExtractionEstimateAnswerGuess.of(value));
            return this;
        }

        /** Sets {@code guess}.  */
        public Builder guess(double value) {
            Json.put(json, "guess", ExtractionEstimateAnswerGuess.of((Double) value));
            return this;
        }

        /** Sets {@code guess}.  */
        public Builder guess(String value) {
            Json.put(json, "guess", ExtractionEstimateAnswerGuess.of(value));
            return this;
        }

        /** Sets {@code mean}.  */
        public Builder mean(ExtractionEstimateAnswerMean value) {
            Json.put(json, "mean", value);
            return this;
        }

        /** Sets {@code mean}.  */
        public Builder mean(Double value) {
            Json.put(json, "mean", ExtractionEstimateAnswerMean.of(value));
            return this;
        }

        /** Sets {@code mean}.  */
        public Builder mean(double value) {
            Json.put(json, "mean", ExtractionEstimateAnswerMean.of((Double) value));
            return this;
        }

        /** Sets {@code mean}.  */
        public Builder mean(String value) {
            Json.put(json, "mean", ExtractionEstimateAnswerMean.of(value));
            return this;
        }

        /** Sets {@code median}.  */
        public Builder median(ExtractionEstimateAnswerMedian value) {
            Json.put(json, "median", value);
            return this;
        }

        /** Sets {@code median}.  */
        public Builder median(Double value) {
            Json.put(json, "median", ExtractionEstimateAnswerMedian.of(value));
            return this;
        }

        /** Sets {@code median}.  */
        public Builder median(double value) {
            Json.put(json, "median", ExtractionEstimateAnswerMedian.of((Double) value));
            return this;
        }

        /** Sets {@code median}.  */
        public Builder median(String value) {
            Json.put(json, "median", ExtractionEstimateAnswerMedian.of(value));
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

        /** Sets {@code p_null}. Probability that the state contains nothing for this field. */
        public Builder pNull(Double value) {
            Json.put(json, "p_null", value);
            return this;
        }

        /** Sets {@code p_null}. Probability that the state contains nothing for this field. */
        public Builder pNull(double value) {
            Json.put(json, "p_null", value);
            return this;
        }

        /** Sets {@code p10}.  */
        public Builder p10(ExtractionEstimateAnswerP10 value) {
            Json.put(json, "p10", value);
            return this;
        }

        /** Sets {@code p10}.  */
        public Builder p10(Double value) {
            Json.put(json, "p10", ExtractionEstimateAnswerP10.of(value));
            return this;
        }

        /** Sets {@code p10}.  */
        public Builder p10(double value) {
            Json.put(json, "p10", ExtractionEstimateAnswerP10.of((Double) value));
            return this;
        }

        /** Sets {@code p10}.  */
        public Builder p10(String value) {
            Json.put(json, "p10", ExtractionEstimateAnswerP10.of(value));
            return this;
        }

        /** Sets {@code p90}.  */
        public Builder p90(ExtractionEstimateAnswerP90 value) {
            Json.put(json, "p90", value);
            return this;
        }

        /** Sets {@code p90}.  */
        public Builder p90(Double value) {
            Json.put(json, "p90", ExtractionEstimateAnswerP90.of(value));
            return this;
        }

        /** Sets {@code p90}.  */
        public Builder p90(double value) {
            Json.put(json, "p90", ExtractionEstimateAnswerP90.of((Double) value));
            return this;
        }

        /** Sets {@code p90}.  */
        public Builder p90(String value) {
            Json.put(json, "p90", ExtractionEstimateAnswerP90.of(value));
            return this;
        }

        /** Sets {@code quantiles}. 99 percentiles, present when the provider is asked for quantiles. */
        public Builder quantiles(List<ExtractionEstimateAnswerQuantilesItem> value) {
            Json.put(json, "quantiles", value);
            return this;
        }

        /** Sets {@code quantiles}. 99 percentiles, present when the provider is asked for quantiles. */
        public Builder quantiles(ExtractionEstimateAnswerQuantilesItem... values) {
            Json.put(json, "quantiles", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code quantiles}. 99 percentiles, present when the provider is asked for quantiles. */
        public Builder quantiles(String... values) {
            Json.put(json, "quantiles", java.util.Arrays.stream(values).map(ExtractionEstimateAnswerQuantilesItem::of).toList());
            return this;
        }

        /** Adds one entry to {@code quantiles}. 99 percentiles, present when the provider is asked for quantiles. */
        public Builder addQuantile(ExtractionEstimateAnswerQuantilesItem value) {
            Json.add(json, "quantiles", value);
            return this;
        }

        /** Adds one entry to {@code quantiles}. 99 percentiles, present when the provider is asked for quantiles. */
        public Builder addQuantile(Double value) {
            Json.add(json, "quantiles", ExtractionEstimateAnswerQuantilesItem.of(value));
            return this;
        }

        /** Adds one entry to {@code quantiles}. 99 percentiles, present when the provider is asked for quantiles. */
        public Builder addQuantile(String value) {
            Json.add(json, "quantiles", ExtractionEstimateAnswerQuantilesItem.of(value));
            return this;
        }

        /** Sets {@code source}. Set to `image` or `document` when the answer was read from an image or a PDF rather than the state text. */
        public Builder source(String value) {
            Json.put(json, "source", value);
            return this;
        }

        /** Sets {@code spell_confidence}. Confidence in the spelling of text read from an image. */
        public Builder spellConfidence(Double value) {
            Json.put(json, "spell_confidence", value);
            return this;
        }

        /** Sets {@code spell_confidence}. Confidence in the spelling of text read from an image. */
        public Builder spellConfidence(double value) {
            Json.put(json, "spell_confidence", value);
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(ExtractionEstimateAnswerValue value) {
            Json.put(json, "value", value);
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(Double value) {
            Json.put(json, "value", ExtractionEstimateAnswerValue.of(value));
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(double value) {
            Json.put(json, "value", ExtractionEstimateAnswerValue.of((Double) value));
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(String value) {
            Json.put(json, "value", ExtractionEstimateAnswerValue.of(value));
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

        public ExtractionEstimateAnswer build() {

            Json.require(json, "type");

            Json.require(json, "value");

            return of(Json.copy(json));
        }
    }
}

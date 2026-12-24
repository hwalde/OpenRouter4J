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
public final class DecisionsV1ExtractForecastAnswer extends JsonValue {

    private DecisionsV1ExtractForecastAnswer(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsV1ExtractForecastAnswer of(Object raw) {
        return raw == null ? null : new DecisionsV1ExtractForecastAnswer(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "extract_forecast") && raw != null;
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
     * The most likely value even when `value` is null because `p_null` crossed the threshold.
     *
     * @return JSON field {@code guess}, {@code null} (a list or map: empty) when absent
     */
    public List<DecisionsV1ExtractForecastAnswerGuessItem> guess() {
        return getList("guess", Json.list(DecisionsV1ExtractForecastAnswerGuessItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code mean}, {@code null} (a list or map: empty) when absent
     */
    public List<DecisionsV1ExtractForecastAnswerMeanItem> mean() {
        return getList("mean", Json.list(DecisionsV1ExtractForecastAnswerMeanItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code median}, {@code null} (a list or map: empty) when absent
     */
    public List<DecisionsV1ExtractForecastAnswerMedianItem> median() {
        return getList("median", Json.list(DecisionsV1ExtractForecastAnswerMedianItem::of));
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
    public List<DecisionsV1ExtractForecastAnswerP10Item> p10() {
        return getList("p10", Json.list(DecisionsV1ExtractForecastAnswerP10Item::of));
    }

    /**
     *
     *
     * @return JSON field {@code p90}, {@code null} (a list or map: empty) when absent
     */
    public List<DecisionsV1ExtractForecastAnswerP90Item> p90() {
        return getList("p90", Json.list(DecisionsV1ExtractForecastAnswerP90Item::of));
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
     * @return JSON field {@code steps}, {@code null} (a list or map: empty) when absent
     */
    public List<ExtractionForecastStep> steps() {
        return getList("steps", Json.list(ExtractionForecastStep::of));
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
    public List<DecisionsV1ExtractForecastAnswerValueItem> value() {
        return getList("value", Json.list(DecisionsV1ExtractForecastAnswerValueItem::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "extract_forecast");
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

        /** Sets {@code guess}. The most likely value even when `value` is null because `p_null` crossed the threshold. */
        public Builder guess(List<DecisionsV1ExtractForecastAnswerGuessItem> value) {
            Json.put(json, "guess", value);
            return this;
        }

        /** Sets {@code guess}. The most likely value even when `value` is null because `p_null` crossed the threshold. */
        public Builder guess(DecisionsV1ExtractForecastAnswerGuessItem... values) {
            Json.put(json, "guess", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code guess}. The most likely value even when `value` is null because `p_null` crossed the threshold. */
        public Builder guess(String... values) {
            Json.put(json, "guess", java.util.Arrays.stream(values).map(DecisionsV1ExtractForecastAnswerGuessItem::of).toList());
            return this;
        }

        /** Adds one entry to {@code guess}. The most likely value even when `value` is null because `p_null` crossed the threshold. */
        public Builder addGuess(DecisionsV1ExtractForecastAnswerGuessItem value) {
            Json.add(json, "guess", value);
            return this;
        }

        /** Adds one entry to {@code guess}. The most likely value even when `value` is null because `p_null` crossed the threshold. */
        public Builder addGuess(Double value) {
            Json.add(json, "guess", DecisionsV1ExtractForecastAnswerGuessItem.of(value));
            return this;
        }

        /** Adds one entry to {@code guess}. The most likely value even when `value` is null because `p_null` crossed the threshold. */
        public Builder addGuess(String value) {
            Json.add(json, "guess", DecisionsV1ExtractForecastAnswerGuessItem.of(value));
            return this;
        }

        /** Sets {@code mean}.  */
        public Builder mean(List<DecisionsV1ExtractForecastAnswerMeanItem> value) {
            Json.put(json, "mean", value);
            return this;
        }

        /** Sets {@code mean}.  */
        public Builder mean(DecisionsV1ExtractForecastAnswerMeanItem... values) {
            Json.put(json, "mean", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code mean}.  */
        public Builder mean(String... values) {
            Json.put(json, "mean", java.util.Arrays.stream(values).map(DecisionsV1ExtractForecastAnswerMeanItem::of).toList());
            return this;
        }

        /** Adds one entry to {@code mean}.  */
        public Builder addMean(DecisionsV1ExtractForecastAnswerMeanItem value) {
            Json.add(json, "mean", value);
            return this;
        }

        /** Adds one entry to {@code mean}.  */
        public Builder addMean(Double value) {
            Json.add(json, "mean", DecisionsV1ExtractForecastAnswerMeanItem.of(value));
            return this;
        }

        /** Adds one entry to {@code mean}.  */
        public Builder addMean(String value) {
            Json.add(json, "mean", DecisionsV1ExtractForecastAnswerMeanItem.of(value));
            return this;
        }

        /** Sets {@code median}.  */
        public Builder median(List<DecisionsV1ExtractForecastAnswerMedianItem> value) {
            Json.put(json, "median", value);
            return this;
        }

        /** Sets {@code median}.  */
        public Builder median(DecisionsV1ExtractForecastAnswerMedianItem... values) {
            Json.put(json, "median", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code median}.  */
        public Builder median(String... values) {
            Json.put(json, "median", java.util.Arrays.stream(values).map(DecisionsV1ExtractForecastAnswerMedianItem::of).toList());
            return this;
        }

        /** Adds one entry to {@code median}.  */
        public Builder addMedian(DecisionsV1ExtractForecastAnswerMedianItem value) {
            Json.add(json, "median", value);
            return this;
        }

        /** Adds one entry to {@code median}.  */
        public Builder addMedian(Double value) {
            Json.add(json, "median", DecisionsV1ExtractForecastAnswerMedianItem.of(value));
            return this;
        }

        /** Adds one entry to {@code median}.  */
        public Builder addMedian(String value) {
            Json.add(json, "median", DecisionsV1ExtractForecastAnswerMedianItem.of(value));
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
        public Builder p10(List<DecisionsV1ExtractForecastAnswerP10Item> value) {
            Json.put(json, "p10", value);
            return this;
        }

        /** Sets {@code p10}.  */
        public Builder p10(DecisionsV1ExtractForecastAnswerP10Item... values) {
            Json.put(json, "p10", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code p10}.  */
        public Builder p10(String... values) {
            Json.put(json, "p10", java.util.Arrays.stream(values).map(DecisionsV1ExtractForecastAnswerP10Item::of).toList());
            return this;
        }

        /** Adds one entry to {@code p10}.  */
        public Builder addP10(DecisionsV1ExtractForecastAnswerP10Item value) {
            Json.add(json, "p10", value);
            return this;
        }

        /** Adds one entry to {@code p10}.  */
        public Builder addP10(Double value) {
            Json.add(json, "p10", DecisionsV1ExtractForecastAnswerP10Item.of(value));
            return this;
        }

        /** Adds one entry to {@code p10}.  */
        public Builder addP10(String value) {
            Json.add(json, "p10", DecisionsV1ExtractForecastAnswerP10Item.of(value));
            return this;
        }

        /** Sets {@code p90}.  */
        public Builder p90(List<DecisionsV1ExtractForecastAnswerP90Item> value) {
            Json.put(json, "p90", value);
            return this;
        }

        /** Sets {@code p90}.  */
        public Builder p90(DecisionsV1ExtractForecastAnswerP90Item... values) {
            Json.put(json, "p90", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code p90}.  */
        public Builder p90(String... values) {
            Json.put(json, "p90", java.util.Arrays.stream(values).map(DecisionsV1ExtractForecastAnswerP90Item::of).toList());
            return this;
        }

        /** Adds one entry to {@code p90}.  */
        public Builder addP90(DecisionsV1ExtractForecastAnswerP90Item value) {
            Json.add(json, "p90", value);
            return this;
        }

        /** Adds one entry to {@code p90}.  */
        public Builder addP90(Double value) {
            Json.add(json, "p90", DecisionsV1ExtractForecastAnswerP90Item.of(value));
            return this;
        }

        /** Adds one entry to {@code p90}.  */
        public Builder addP90(String value) {
            Json.add(json, "p90", DecisionsV1ExtractForecastAnswerP90Item.of(value));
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

        /** Sets {@code steps}.  */
        public Builder steps(List<ExtractionForecastStep> value) {
            Json.put(json, "steps", value);
            return this;
        }

        /** Sets {@code steps}.  */
        public Builder steps(ExtractionForecastStep... values) {
            Json.put(json, "steps", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code steps}.  */
        public Builder addStep(ExtractionForecastStep value) {
            Json.add(json, "steps", value);
            return this;
        }

        /** Adds one entry to {@code steps}.  */
        public Builder addStep(UnaryOperator<ExtractionForecastStep.Builder> spec) {
            Json.add(json, "steps", spec.apply(ExtractionForecastStep.builder()).build());
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(List<DecisionsV1ExtractForecastAnswerValueItem> value) {
            Json.put(json, "value", value);
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(DecisionsV1ExtractForecastAnswerValueItem... values) {
            Json.put(json, "value", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(String... values) {
            Json.put(json, "value", java.util.Arrays.stream(values).map(DecisionsV1ExtractForecastAnswerValueItem::of).toList());
            return this;
        }

        /** Adds one entry to {@code value}.  */
        public Builder addValue(DecisionsV1ExtractForecastAnswerValueItem value) {
            Json.add(json, "value", value);
            return this;
        }

        /** Adds one entry to {@code value}.  */
        public Builder addValue(Double value) {
            Json.add(json, "value", DecisionsV1ExtractForecastAnswerValueItem.of(value));
            return this;
        }

        /** Adds one entry to {@code value}.  */
        public Builder addValue(String value) {
            Json.add(json, "value", DecisionsV1ExtractForecastAnswerValueItem.of(value));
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

        public DecisionsV1ExtractForecastAnswer build() {

            Json.require(json, "type");

            Json.require(json, "value");

            return of(Json.copy(json));
        }
    }
}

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
public final class ExtractionListAnswer extends JsonValue {

    private ExtractionListAnswer(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ExtractionListAnswer of(Object raw) {
        return raw == null ? null : new ExtractionListAnswer(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "list") && raw != null;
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
     * One confidence per item of `value`, in the same order.
     *
     * @return JSON field {@code confidences}, {@code null} (a list or map: empty) when absent
     */
    public List<Double> confidences() {
        return getList("confidences", Json.list(Json::number));
    }

    /**
     * The most likely value even when `value` is null because `p_null` crossed the threshold.
     *
     * @return JSON field {@code guess}, {@code null} (a list or map: empty) when absent
     */
    public List<ExtractionListAnswerGuessItem> guess() {
        return getList("guess", Json.list(ExtractionListAnswerGuessItem::of));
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
     * Set to `image` or `document` when the answer was read from an image or a PDF rather than the state text.
     *
     * @return JSON field {@code source}, {@code null} (a list or map: empty) when absent
     */
    public String source() {
        return get("source", Json::string);
    }

    /**
     * One span per item of `value`, in the same order; null for an item that has no offsets in the state text: one read from an image or a document, or one the provider returned without offsets that delimit it.
     *
     * @return JSON field {@code spans}, {@code null} (a list or map: empty) when absent
     */
    public List<List<Long>> spans() {
        return getList("spans", Json.list(Json.list(Json::integer)));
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
    public List<ExtractionListAnswerValueItem> value() {
        return getList("value", Json.list(ExtractionListAnswerValueItem::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "list");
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

        /** Sets {@code confidences}. One confidence per item of `value`, in the same order. */
        public Builder confidences(List<Double> value) {
            Json.put(json, "confidences", value);
            return this;
        }

        /** Sets {@code confidences}. One confidence per item of `value`, in the same order. */
        public Builder confidences(Double... values) {
            Json.put(json, "confidences", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code confidences}. One confidence per item of `value`, in the same order. */
        public Builder addConfidence(Double value) {
            Json.add(json, "confidences", value);
            return this;
        }

        /** Sets {@code guess}. The most likely value even when `value` is null because `p_null` crossed the threshold. */
        public Builder guess(List<ExtractionListAnswerGuessItem> value) {
            Json.put(json, "guess", value);
            return this;
        }

        /** Sets {@code guess}. The most likely value even when `value` is null because `p_null` crossed the threshold. */
        public Builder guess(ExtractionListAnswerGuessItem... values) {
            Json.put(json, "guess", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code guess}. The most likely value even when `value` is null because `p_null` crossed the threshold. */
        public Builder guess(String... values) {
            Json.put(json, "guess", java.util.Arrays.stream(values).map(ExtractionListAnswerGuessItem::of).toList());
            return this;
        }

        /** Adds one entry to {@code guess}. The most likely value even when `value` is null because `p_null` crossed the threshold. */
        public Builder addGuess(ExtractionListAnswerGuessItem value) {
            Json.add(json, "guess", value);
            return this;
        }

        /** Adds one entry to {@code guess}. The most likely value even when `value` is null because `p_null` crossed the threshold. */
        public Builder addGuess(String value) {
            Json.add(json, "guess", ExtractionListAnswerGuessItem.of(value));
            return this;
        }

        /** Adds one entry to {@code guess}. The most likely value even when `value` is null because `p_null` crossed the threshold. */
        public Builder addGuess(Double value) {
            Json.add(json, "guess", ExtractionListAnswerGuessItem.of(value));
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

        /** Sets {@code source}. Set to `image` or `document` when the answer was read from an image or a PDF rather than the state text. */
        public Builder source(String value) {
            Json.put(json, "source", value);
            return this;
        }

        /** Sets {@code spans}. One span per item of `value`, in the same order; null for an item that has no offsets in the state text: one read from an image or a document, or one the provider returned without offsets that delimit it. */
        public Builder spans(List<List<Long>> value) {
            Json.put(json, "spans", value);
            return this;
        }

        /** Adds one entry to {@code spans}. One span per item of `value`, in the same order; null for an item that has no offsets in the state text: one read from an image or a document, or one the provider returned without offsets that delimit it. */
        public Builder addSpan(List<Long> value) {
            Json.add(json, "spans", value);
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
        public Builder value(List<ExtractionListAnswerValueItem> value) {
            Json.put(json, "value", value);
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(ExtractionListAnswerValueItem... values) {
            Json.put(json, "value", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(String... values) {
            Json.put(json, "value", java.util.Arrays.stream(values).map(ExtractionListAnswerValueItem::of).toList());
            return this;
        }

        /** Adds one entry to {@code value}.  */
        public Builder addValue(ExtractionListAnswerValueItem value) {
            Json.add(json, "value", value);
            return this;
        }

        /** Adds one entry to {@code value}.  */
        public Builder addValue(String value) {
            Json.add(json, "value", ExtractionListAnswerValueItem.of(value));
            return this;
        }

        /** Adds one entry to {@code value}.  */
        public Builder addValue(Double value) {
            Json.add(json, "value", ExtractionListAnswerValueItem.of(value));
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

        public ExtractionListAnswer build() {

            Json.require(json, "type");

            Json.require(json, "value");

            return of(Json.copy(json));
        }
    }
}

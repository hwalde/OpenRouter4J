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
public final class DecisionsV1ExtractDurationAnswer extends JsonValue {

    private DecisionsV1ExtractDurationAnswer(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsV1ExtractDurationAnswer of(Object raw) {
        return raw == null ? null : new DecisionsV1ExtractDurationAnswer(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "extract_duration") && raw != null;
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
    public Double guess() {
        return get("guess", Json::number);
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
     * Unicode code point offsets [start, end) into the state text: index code points (not UTF-16 code units or UTF-8 bytes), so an emoji or accented letter counts once. Absent for an answer that has no offsets in the state text, for example a null answer, one read from an image or a document, or one the provider returned without offsets that delimit it.
     *
     * @return JSON field {@code span}, {@code null} (a list or map: empty) when absent
     */
    public List<Long> span() {
        return getList("span", Json.list(Json::integer));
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
     * The unit `value` is expressed in.
     *
     * @return JSON field {@code unit}, {@code null} (a list or map: empty) when absent
     */
    public String unit() {
        return get("unit", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code value}, {@code null} (a list or map: empty) when absent
     */
    public Double value() {
        return get("value", Json::number);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "extract_duration");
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
        public Builder guess(Double value) {
            Json.put(json, "guess", value);
            return this;
        }

        /** Sets {@code guess}. The most likely value even when `value` is null because `p_null` crossed the threshold. */
        public Builder guess(double value) {
            Json.put(json, "guess", value);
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

        /** Sets {@code span}. Unicode code point offsets [start, end) into the state text: index code points (not UTF-16 code units or UTF-8 bytes), so an emoji or accented letter counts once. Absent for an answer that has no offsets in the state text, for example a null answer, one read from an image or a document, or one the provider returned without offsets that delimit it. */
        public Builder span(List<Long> value) {
            Json.put(json, "span", value);
            return this;
        }

        /** Sets {@code span}. Unicode code point offsets [start, end) into the state text: index code points (not UTF-16 code units or UTF-8 bytes), so an emoji or accented letter counts once. Absent for an answer that has no offsets in the state text, for example a null answer, one read from an image or a document, or one the provider returned without offsets that delimit it. */
        public Builder span(Long... values) {
            Json.put(json, "span", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code span}. Unicode code point offsets [start, end) into the state text: index code points (not UTF-16 code units or UTF-8 bytes), so an emoji or accented letter counts once. Absent for an answer that has no offsets in the state text, for example a null answer, one read from an image or a document, or one the provider returned without offsets that delimit it. */
        public Builder addSpan(Long value) {
            Json.add(json, "span", value);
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

        /** Sets {@code unit}. The unit `value` is expressed in. */
        public Builder unit(String value) {
            Json.put(json, "unit", value);
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(Double value) {
            Json.put(json, "value", value);
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(double value) {
            Json.put(json, "value", value);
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

        public DecisionsV1ExtractDurationAnswer build() {

            Json.require(json, "type");

            Json.require(json, "value");

            return of(Json.copy(json));
        }
    }
}

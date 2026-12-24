package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * One answer per requested field. `value` is null when the state does not determine it.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ExtractionsResponseAnswersValue extends JsonValue {

    private ExtractionsResponseAnswersValue(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ExtractionsResponseAnswersValue of(Object raw) {
        return raw == null ? null : new ExtractionsResponseAnswersValue(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code ExtractionTextAnswer} form. */
    public static ExtractionsResponseAnswersValue of(ExtractionTextAnswer value) {
        return of((Object) value);
    }

    /** @return this value as {@code ExtractionTextAnswer}, or {@code null} when it has another form */
    public ExtractionTextAnswer asExtractionTextAnswer() {
        return Json.<ExtractionTextAnswer>as(raw(), ExtractionTextAnswer::matches, ExtractionTextAnswer::of);
    }

    /** Creates this value from its {@code ExtractionNumberAnswer} form. */
    public static ExtractionsResponseAnswersValue of(ExtractionNumberAnswer value) {
        return of((Object) value);
    }

    /** @return this value as {@code ExtractionNumberAnswer}, or {@code null} when it has another form */
    public ExtractionNumberAnswer asExtractionNumberAnswer() {
        return Json.<ExtractionNumberAnswer>as(raw(), ExtractionNumberAnswer::matches, ExtractionNumberAnswer::of);
    }

    /** Creates this value from its {@code ExtractionDateAnswer} form. */
    public static ExtractionsResponseAnswersValue of(ExtractionDateAnswer value) {
        return of((Object) value);
    }

    /** @return this value as {@code ExtractionDateAnswer}, or {@code null} when it has another form */
    public ExtractionDateAnswer asExtractionDateAnswer() {
        return Json.<ExtractionDateAnswer>as(raw(), ExtractionDateAnswer::matches, ExtractionDateAnswer::of);
    }

    /** Creates this value from its {@code ExtractionTimeAnswer} form. */
    public static ExtractionsResponseAnswersValue of(ExtractionTimeAnswer value) {
        return of((Object) value);
    }

    /** @return this value as {@code ExtractionTimeAnswer}, or {@code null} when it has another form */
    public ExtractionTimeAnswer asExtractionTimeAnswer() {
        return Json.<ExtractionTimeAnswer>as(raw(), ExtractionTimeAnswer::matches, ExtractionTimeAnswer::of);
    }

    /** Creates this value from its {@code ExtractionDatetimeAnswer} form. */
    public static ExtractionsResponseAnswersValue of(ExtractionDatetimeAnswer value) {
        return of((Object) value);
    }

    /** @return this value as {@code ExtractionDatetimeAnswer}, or {@code null} when it has another form */
    public ExtractionDatetimeAnswer asExtractionDatetimeAnswer() {
        return Json.<ExtractionDatetimeAnswer>as(raw(), ExtractionDatetimeAnswer::matches, ExtractionDatetimeAnswer::of);
    }

    /** Creates this value from its {@code ExtractionDurationAnswer} form. */
    public static ExtractionsResponseAnswersValue of(ExtractionDurationAnswer value) {
        return of((Object) value);
    }

    /** @return this value as {@code ExtractionDurationAnswer}, or {@code null} when it has another form */
    public ExtractionDurationAnswer asExtractionDurationAnswer() {
        return Json.<ExtractionDurationAnswer>as(raw(), ExtractionDurationAnswer::matches, ExtractionDurationAnswer::of);
    }

    /** Creates this value from its {@code ExtractionListAnswer} form. */
    public static ExtractionsResponseAnswersValue of(ExtractionListAnswer value) {
        return of((Object) value);
    }

    /** @return this value as {@code ExtractionListAnswer}, or {@code null} when it has another form */
    public ExtractionListAnswer asExtractionListAnswer() {
        return Json.<ExtractionListAnswer>as(raw(), ExtractionListAnswer::matches, ExtractionListAnswer::of);
    }

    /** Creates this value from its {@code ExtractionEstimateAnswer} form. */
    public static ExtractionsResponseAnswersValue of(ExtractionEstimateAnswer value) {
        return of((Object) value);
    }

    /** @return this value as {@code ExtractionEstimateAnswer}, or {@code null} when it has another form */
    public ExtractionEstimateAnswer asExtractionEstimateAnswer() {
        return Json.<ExtractionEstimateAnswer>as(raw(), ExtractionEstimateAnswer::matches, ExtractionEstimateAnswer::of);
    }

    /** Creates this value from its {@code ExtractionForecastAnswer} form. */
    public static ExtractionsResponseAnswersValue of(ExtractionForecastAnswer value) {
        return of((Object) value);
    }

    /** @return this value as {@code ExtractionForecastAnswer}, or {@code null} when it has another form */
    public ExtractionForecastAnswer asExtractionForecastAnswer() {
        return Json.<ExtractionForecastAnswer>as(raw(), ExtractionForecastAnswer::matches, ExtractionForecastAnswer::of);
    }

    /** @return JSON field {@code confidence}, which every form has, or {@code null} when absent */
    public Double confidence() {
        return get("confidence", Json::number);
    }

    /** @return JSON field {@code p_null}, which every form has, or {@code null} when absent */
    public Double pNull() {
        return get("p_null", Json::number);
    }

    /** @return JSON field {@code source}, which every form has, or {@code null} when absent */
    public String source() {
        return get("source", Json::string);
    }

    /** @return JSON field {@code spell_confidence}, which every form has, or {@code null} when absent */
    public Double spellConfidence() {
        return get("spell_confidence", Json::number);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}

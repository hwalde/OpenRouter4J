package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A typed field to extract, compute, estimate or forecast from the state. Which types a model answers is model-specific; unsupported types are rejected with 400.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ExtractionsRequestFieldsValue extends JsonValue {

    private ExtractionsRequestFieldsValue(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ExtractionsRequestFieldsValue of(Object raw) {
        return raw == null ? null : new ExtractionsRequestFieldsValue(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code ExtractionTextField} form. */
    public static ExtractionsRequestFieldsValue of(ExtractionTextField value) {
        return of((Object) value);
    }

    /** @return this value as {@code ExtractionTextField}, or {@code null} when it has another form */
    public ExtractionTextField asExtractionTextField() {
        return Json.<ExtractionTextField>as(raw(), ExtractionTextField::matches, ExtractionTextField::of);
    }

    /** Creates this value from its {@code ExtractionNumberField} form. */
    public static ExtractionsRequestFieldsValue of(ExtractionNumberField value) {
        return of((Object) value);
    }

    /** @return this value as {@code ExtractionNumberField}, or {@code null} when it has another form */
    public ExtractionNumberField asExtractionNumberField() {
        return Json.<ExtractionNumberField>as(raw(), ExtractionNumberField::matches, ExtractionNumberField::of);
    }

    /** Creates this value from its {@code ExtractionDateField} form. */
    public static ExtractionsRequestFieldsValue of(ExtractionDateField value) {
        return of((Object) value);
    }

    /** @return this value as {@code ExtractionDateField}, or {@code null} when it has another form */
    public ExtractionDateField asExtractionDateField() {
        return Json.<ExtractionDateField>as(raw(), ExtractionDateField::matches, ExtractionDateField::of);
    }

    /** Creates this value from its {@code ExtractionTimeField} form. */
    public static ExtractionsRequestFieldsValue of(ExtractionTimeField value) {
        return of((Object) value);
    }

    /** @return this value as {@code ExtractionTimeField}, or {@code null} when it has another form */
    public ExtractionTimeField asExtractionTimeField() {
        return Json.<ExtractionTimeField>as(raw(), ExtractionTimeField::matches, ExtractionTimeField::of);
    }

    /** Creates this value from its {@code ExtractionDatetimeField} form. */
    public static ExtractionsRequestFieldsValue of(ExtractionDatetimeField value) {
        return of((Object) value);
    }

    /** @return this value as {@code ExtractionDatetimeField}, or {@code null} when it has another form */
    public ExtractionDatetimeField asExtractionDatetimeField() {
        return Json.<ExtractionDatetimeField>as(raw(), ExtractionDatetimeField::matches, ExtractionDatetimeField::of);
    }

    /** Creates this value from its {@code ExtractionDurationField} form. */
    public static ExtractionsRequestFieldsValue of(ExtractionDurationField value) {
        return of((Object) value);
    }

    /** @return this value as {@code ExtractionDurationField}, or {@code null} when it has another form */
    public ExtractionDurationField asExtractionDurationField() {
        return Json.<ExtractionDurationField>as(raw(), ExtractionDurationField::matches, ExtractionDurationField::of);
    }

    /** Creates this value from its {@code ExtractionListField} form. */
    public static ExtractionsRequestFieldsValue of(ExtractionListField value) {
        return of((Object) value);
    }

    /** @return this value as {@code ExtractionListField}, or {@code null} when it has another form */
    public ExtractionListField asExtractionListField() {
        return Json.<ExtractionListField>as(raw(), ExtractionListField::matches, ExtractionListField::of);
    }

    /** Creates this value from its {@code ExtractionEstimateField} form. */
    public static ExtractionsRequestFieldsValue of(ExtractionEstimateField value) {
        return of((Object) value);
    }

    /** @return this value as {@code ExtractionEstimateField}, or {@code null} when it has another form */
    public ExtractionEstimateField asExtractionEstimateField() {
        return Json.<ExtractionEstimateField>as(raw(), ExtractionEstimateField::matches, ExtractionEstimateField::of);
    }

    /** Creates this value from its {@code ExtractionForecastField} form. */
    public static ExtractionsRequestFieldsValue of(ExtractionForecastField value) {
        return of((Object) value);
    }

    /** @return this value as {@code ExtractionForecastField}, or {@code null} when it has another form */
    public ExtractionForecastField asExtractionForecastField() {
        return Json.<ExtractionForecastField>as(raw(), ExtractionForecastField::matches, ExtractionForecastField::of);
    }

    /** @return JSON field {@code instructions}, which every form has, or {@code null} when absent */
    public String instructions() {
        return get("instructions", Json::string);
    }

    /** @return JSON field {@code null_threshold}, which every form has, or {@code null} when absent */
    public Double nullThreshold() {
        return get("null_threshold", Json::number);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }

    /** @return JSON field {@code unit}, which every form has, or {@code null} when absent */
    public String unit() {
        return get("unit", Json::string);
    }
}

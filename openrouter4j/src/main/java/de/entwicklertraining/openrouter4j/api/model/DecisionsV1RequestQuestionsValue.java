package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A typed question. `noul`, `choice`, `score` and `box` are the original Decisions questions, and `predicate` is another name for `noul`. `multi_choice` selects every option in `criteria` that applies, possibly none. The value types (`extract_text`, `extract_number`, `extract_date`, `extract_time`, `extract_datetime`, `extract_duration`, `extract_estimate`, `extract_forecast`) take their settings in `criteria`. `multi_extract_text`, `multi_extract_number` and `multi_extract_date` answer with several values.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DecisionsV1RequestQuestionsValue extends JsonValue {

    private DecisionsV1RequestQuestionsValue(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsV1RequestQuestionsValue of(Object raw) {
        return raw == null ? null : new DecisionsV1RequestQuestionsValue(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code DecisionsNoulQuestion} form. */
    public static DecisionsV1RequestQuestionsValue of(DecisionsNoulQuestion value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsNoulQuestion}, or {@code null} when it has another form */
    public DecisionsNoulQuestion asDecisionsNoulQuestion() {
        return Json.<DecisionsNoulQuestion>as(raw(), DecisionsNoulQuestion::matches, DecisionsNoulQuestion::of);
    }

    /** Creates this value from its {@code DecisionsV1PredicateQuestion} form. */
    public static DecisionsV1RequestQuestionsValue of(DecisionsV1PredicateQuestion value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsV1PredicateQuestion}, or {@code null} when it has another form */
    public DecisionsV1PredicateQuestion asDecisionsV1PredicateQuestion() {
        return Json.<DecisionsV1PredicateQuestion>as(raw(), DecisionsV1PredicateQuestion::matches, DecisionsV1PredicateQuestion::of);
    }

    /** Creates this value from its {@code DecisionsChoiceQuestion} form. */
    public static DecisionsV1RequestQuestionsValue of(DecisionsChoiceQuestion value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsChoiceQuestion}, or {@code null} when it has another form */
    public DecisionsChoiceQuestion asDecisionsChoiceQuestion() {
        return Json.<DecisionsChoiceQuestion>as(raw(), DecisionsChoiceQuestion::matches, DecisionsChoiceQuestion::of);
    }

    /** Creates this value from its {@code DecisionsScoreQuestion} form. */
    public static DecisionsV1RequestQuestionsValue of(DecisionsScoreQuestion value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsScoreQuestion}, or {@code null} when it has another form */
    public DecisionsScoreQuestion asDecisionsScoreQuestion() {
        return Json.<DecisionsScoreQuestion>as(raw(), DecisionsScoreQuestion::matches, DecisionsScoreQuestion::of);
    }

    /** Creates this value from its {@code DecisionsBoxQuestion} form. */
    public static DecisionsV1RequestQuestionsValue of(DecisionsBoxQuestion value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsBoxQuestion}, or {@code null} when it has another form */
    public DecisionsBoxQuestion asDecisionsBoxQuestion() {
        return Json.<DecisionsBoxQuestion>as(raw(), DecisionsBoxQuestion::matches, DecisionsBoxQuestion::of);
    }

    /** Creates this value from its {@code DecisionsMultiChoiceQuestion} form. */
    public static DecisionsV1RequestQuestionsValue of(DecisionsMultiChoiceQuestion value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsMultiChoiceQuestion}, or {@code null} when it has another form */
    public DecisionsMultiChoiceQuestion asDecisionsMultiChoiceQuestion() {
        return Json.<DecisionsMultiChoiceQuestion>as(raw(), DecisionsMultiChoiceQuestion::matches, DecisionsMultiChoiceQuestion::of);
    }

    /** Creates this value from its {@code DecisionsV1ExtractTextQuestion} form. */
    public static DecisionsV1RequestQuestionsValue of(DecisionsV1ExtractTextQuestion value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsV1ExtractTextQuestion}, or {@code null} when it has another form */
    public DecisionsV1ExtractTextQuestion asDecisionsV1ExtractTextQuestion() {
        return Json.<DecisionsV1ExtractTextQuestion>as(raw(), DecisionsV1ExtractTextQuestion::matches, DecisionsV1ExtractTextQuestion::of);
    }

    /** Creates this value from its {@code DecisionsV1ExtractNumberQuestion} form. */
    public static DecisionsV1RequestQuestionsValue of(DecisionsV1ExtractNumberQuestion value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsV1ExtractNumberQuestion}, or {@code null} when it has another form */
    public DecisionsV1ExtractNumberQuestion asDecisionsV1ExtractNumberQuestion() {
        return Json.<DecisionsV1ExtractNumberQuestion>as(raw(), DecisionsV1ExtractNumberQuestion::matches, DecisionsV1ExtractNumberQuestion::of);
    }

    /** Creates this value from its {@code DecisionsV1ExtractDateQuestion} form. */
    public static DecisionsV1RequestQuestionsValue of(DecisionsV1ExtractDateQuestion value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsV1ExtractDateQuestion}, or {@code null} when it has another form */
    public DecisionsV1ExtractDateQuestion asDecisionsV1ExtractDateQuestion() {
        return Json.<DecisionsV1ExtractDateQuestion>as(raw(), DecisionsV1ExtractDateQuestion::matches, DecisionsV1ExtractDateQuestion::of);
    }

    /** Creates this value from its {@code DecisionsV1ExtractTimeQuestion} form. */
    public static DecisionsV1RequestQuestionsValue of(DecisionsV1ExtractTimeQuestion value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsV1ExtractTimeQuestion}, or {@code null} when it has another form */
    public DecisionsV1ExtractTimeQuestion asDecisionsV1ExtractTimeQuestion() {
        return Json.<DecisionsV1ExtractTimeQuestion>as(raw(), DecisionsV1ExtractTimeQuestion::matches, DecisionsV1ExtractTimeQuestion::of);
    }

    /** Creates this value from its {@code DecisionsV1ExtractDatetimeQuestion} form. */
    public static DecisionsV1RequestQuestionsValue of(DecisionsV1ExtractDatetimeQuestion value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsV1ExtractDatetimeQuestion}, or {@code null} when it has another form */
    public DecisionsV1ExtractDatetimeQuestion asDecisionsV1ExtractDatetimeQuestion() {
        return Json.<DecisionsV1ExtractDatetimeQuestion>as(raw(), DecisionsV1ExtractDatetimeQuestion::matches, DecisionsV1ExtractDatetimeQuestion::of);
    }

    /** Creates this value from its {@code DecisionsV1ExtractDurationQuestion} form. */
    public static DecisionsV1RequestQuestionsValue of(DecisionsV1ExtractDurationQuestion value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsV1ExtractDurationQuestion}, or {@code null} when it has another form */
    public DecisionsV1ExtractDurationQuestion asDecisionsV1ExtractDurationQuestion() {
        return Json.<DecisionsV1ExtractDurationQuestion>as(raw(), DecisionsV1ExtractDurationQuestion::matches, DecisionsV1ExtractDurationQuestion::of);
    }

    /** Creates this value from its {@code DecisionsV1ExtractEstimateQuestion} form. */
    public static DecisionsV1RequestQuestionsValue of(DecisionsV1ExtractEstimateQuestion value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsV1ExtractEstimateQuestion}, or {@code null} when it has another form */
    public DecisionsV1ExtractEstimateQuestion asDecisionsV1ExtractEstimateQuestion() {
        return Json.<DecisionsV1ExtractEstimateQuestion>as(raw(), DecisionsV1ExtractEstimateQuestion::matches, DecisionsV1ExtractEstimateQuestion::of);
    }

    /** Creates this value from its {@code DecisionsV1MultiExtractTextQuestion} form. */
    public static DecisionsV1RequestQuestionsValue of(DecisionsV1MultiExtractTextQuestion value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsV1MultiExtractTextQuestion}, or {@code null} when it has another form */
    public DecisionsV1MultiExtractTextQuestion asDecisionsV1MultiExtractTextQuestion() {
        return Json.<DecisionsV1MultiExtractTextQuestion>as(raw(), DecisionsV1MultiExtractTextQuestion::matches, DecisionsV1MultiExtractTextQuestion::of);
    }

    /** Creates this value from its {@code DecisionsV1MultiExtractNumberQuestion} form. */
    public static DecisionsV1RequestQuestionsValue of(DecisionsV1MultiExtractNumberQuestion value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsV1MultiExtractNumberQuestion}, or {@code null} when it has another form */
    public DecisionsV1MultiExtractNumberQuestion asDecisionsV1MultiExtractNumberQuestion() {
        return Json.<DecisionsV1MultiExtractNumberQuestion>as(raw(), DecisionsV1MultiExtractNumberQuestion::matches, DecisionsV1MultiExtractNumberQuestion::of);
    }

    /** Creates this value from its {@code DecisionsV1MultiExtractDateQuestion} form. */
    public static DecisionsV1RequestQuestionsValue of(DecisionsV1MultiExtractDateQuestion value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsV1MultiExtractDateQuestion}, or {@code null} when it has another form */
    public DecisionsV1MultiExtractDateQuestion asDecisionsV1MultiExtractDateQuestion() {
        return Json.<DecisionsV1MultiExtractDateQuestion>as(raw(), DecisionsV1MultiExtractDateQuestion::matches, DecisionsV1MultiExtractDateQuestion::of);
    }

    /** Creates this value from its {@code DecisionsV1ExtractForecastQuestion} form. */
    public static DecisionsV1RequestQuestionsValue of(DecisionsV1ExtractForecastQuestion value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsV1ExtractForecastQuestion}, or {@code null} when it has another form */
    public DecisionsV1ExtractForecastQuestion asDecisionsV1ExtractForecastQuestion() {
        return Json.<DecisionsV1ExtractForecastQuestion>as(raw(), DecisionsV1ExtractForecastQuestion::matches, DecisionsV1ExtractForecastQuestion::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}

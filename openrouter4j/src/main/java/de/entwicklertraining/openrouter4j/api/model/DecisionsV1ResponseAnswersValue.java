package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The answer to one question, typed like the question, or a refusal of that question.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DecisionsV1ResponseAnswersValue extends JsonValue {

    private DecisionsV1ResponseAnswersValue(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsV1ResponseAnswersValue of(Object raw) {
        return raw == null ? null : new DecisionsV1ResponseAnswersValue(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code DecisionsNoulAnswer} form. */
    public static DecisionsV1ResponseAnswersValue of(DecisionsNoulAnswer value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsNoulAnswer}, or {@code null} when it has another form */
    public DecisionsNoulAnswer asDecisionsNoulAnswer() {
        return Json.<DecisionsNoulAnswer>as(raw(), DecisionsNoulAnswer::matches, DecisionsNoulAnswer::of);
    }

    /** Creates this value from its {@code DecisionsChoiceAnswer} form. */
    public static DecisionsV1ResponseAnswersValue of(DecisionsChoiceAnswer value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsChoiceAnswer}, or {@code null} when it has another form */
    public DecisionsChoiceAnswer asDecisionsChoiceAnswer() {
        return Json.<DecisionsChoiceAnswer>as(raw(), DecisionsChoiceAnswer::matches, DecisionsChoiceAnswer::of);
    }

    /** Creates this value from its {@code DecisionsScoreAnswer} form. */
    public static DecisionsV1ResponseAnswersValue of(DecisionsScoreAnswer value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsScoreAnswer}, or {@code null} when it has another form */
    public DecisionsScoreAnswer asDecisionsScoreAnswer() {
        return Json.<DecisionsScoreAnswer>as(raw(), DecisionsScoreAnswer::matches, DecisionsScoreAnswer::of);
    }

    /** Creates this value from its {@code DecisionsBoxAnswer} form. */
    public static DecisionsV1ResponseAnswersValue of(DecisionsBoxAnswer value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsBoxAnswer}, or {@code null} when it has another form */
    public DecisionsBoxAnswer asDecisionsBoxAnswer() {
        return Json.<DecisionsBoxAnswer>as(raw(), DecisionsBoxAnswer::matches, DecisionsBoxAnswer::of);
    }

    /** Creates this value from its {@code DecisionsMultiChoiceAnswer} form. */
    public static DecisionsV1ResponseAnswersValue of(DecisionsMultiChoiceAnswer value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsMultiChoiceAnswer}, or {@code null} when it has another form */
    public DecisionsMultiChoiceAnswer asDecisionsMultiChoiceAnswer() {
        return Json.<DecisionsMultiChoiceAnswer>as(raw(), DecisionsMultiChoiceAnswer::matches, DecisionsMultiChoiceAnswer::of);
    }

    /** Creates this value from its {@code DecisionsRefusalAnswer} form. */
    public static DecisionsV1ResponseAnswersValue of(DecisionsRefusalAnswer value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsRefusalAnswer}, or {@code null} when it has another form */
    public DecisionsRefusalAnswer asDecisionsRefusalAnswer() {
        return Json.<DecisionsRefusalAnswer>as(raw(), DecisionsRefusalAnswer::matches, DecisionsRefusalAnswer::of);
    }

    /** Creates this value from its {@code DecisionsV1ExtractTextAnswer} form. */
    public static DecisionsV1ResponseAnswersValue of(DecisionsV1ExtractTextAnswer value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsV1ExtractTextAnswer}, or {@code null} when it has another form */
    public DecisionsV1ExtractTextAnswer asDecisionsV1ExtractTextAnswer() {
        return Json.<DecisionsV1ExtractTextAnswer>as(raw(), DecisionsV1ExtractTextAnswer::matches, DecisionsV1ExtractTextAnswer::of);
    }

    /** Creates this value from its {@code DecisionsV1ExtractNumberAnswer} form. */
    public static DecisionsV1ResponseAnswersValue of(DecisionsV1ExtractNumberAnswer value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsV1ExtractNumberAnswer}, or {@code null} when it has another form */
    public DecisionsV1ExtractNumberAnswer asDecisionsV1ExtractNumberAnswer() {
        return Json.<DecisionsV1ExtractNumberAnswer>as(raw(), DecisionsV1ExtractNumberAnswer::matches, DecisionsV1ExtractNumberAnswer::of);
    }

    /** Creates this value from its {@code DecisionsV1ExtractDateAnswer} form. */
    public static DecisionsV1ResponseAnswersValue of(DecisionsV1ExtractDateAnswer value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsV1ExtractDateAnswer}, or {@code null} when it has another form */
    public DecisionsV1ExtractDateAnswer asDecisionsV1ExtractDateAnswer() {
        return Json.<DecisionsV1ExtractDateAnswer>as(raw(), DecisionsV1ExtractDateAnswer::matches, DecisionsV1ExtractDateAnswer::of);
    }

    /** Creates this value from its {@code DecisionsV1ExtractTimeAnswer} form. */
    public static DecisionsV1ResponseAnswersValue of(DecisionsV1ExtractTimeAnswer value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsV1ExtractTimeAnswer}, or {@code null} when it has another form */
    public DecisionsV1ExtractTimeAnswer asDecisionsV1ExtractTimeAnswer() {
        return Json.<DecisionsV1ExtractTimeAnswer>as(raw(), DecisionsV1ExtractTimeAnswer::matches, DecisionsV1ExtractTimeAnswer::of);
    }

    /** Creates this value from its {@code DecisionsV1ExtractDatetimeAnswer} form. */
    public static DecisionsV1ResponseAnswersValue of(DecisionsV1ExtractDatetimeAnswer value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsV1ExtractDatetimeAnswer}, or {@code null} when it has another form */
    public DecisionsV1ExtractDatetimeAnswer asDecisionsV1ExtractDatetimeAnswer() {
        return Json.<DecisionsV1ExtractDatetimeAnswer>as(raw(), DecisionsV1ExtractDatetimeAnswer::matches, DecisionsV1ExtractDatetimeAnswer::of);
    }

    /** Creates this value from its {@code DecisionsV1ExtractDurationAnswer} form. */
    public static DecisionsV1ResponseAnswersValue of(DecisionsV1ExtractDurationAnswer value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsV1ExtractDurationAnswer}, or {@code null} when it has another form */
    public DecisionsV1ExtractDurationAnswer asDecisionsV1ExtractDurationAnswer() {
        return Json.<DecisionsV1ExtractDurationAnswer>as(raw(), DecisionsV1ExtractDurationAnswer::matches, DecisionsV1ExtractDurationAnswer::of);
    }

    /** Creates this value from its {@code DecisionsV1ExtractEstimateAnswer} form. */
    public static DecisionsV1ResponseAnswersValue of(DecisionsV1ExtractEstimateAnswer value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsV1ExtractEstimateAnswer}, or {@code null} when it has another form */
    public DecisionsV1ExtractEstimateAnswer asDecisionsV1ExtractEstimateAnswer() {
        return Json.<DecisionsV1ExtractEstimateAnswer>as(raw(), DecisionsV1ExtractEstimateAnswer::matches, DecisionsV1ExtractEstimateAnswer::of);
    }

    /** Creates this value from its {@code DecisionsV1ExtractForecastAnswer} form. */
    public static DecisionsV1ResponseAnswersValue of(DecisionsV1ExtractForecastAnswer value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsV1ExtractForecastAnswer}, or {@code null} when it has another form */
    public DecisionsV1ExtractForecastAnswer asDecisionsV1ExtractForecastAnswer() {
        return Json.<DecisionsV1ExtractForecastAnswer>as(raw(), DecisionsV1ExtractForecastAnswer::matches, DecisionsV1ExtractForecastAnswer::of);
    }

    /** Creates this value from its {@code DecisionsV1MultiExtractTextAnswer} form. */
    public static DecisionsV1ResponseAnswersValue of(DecisionsV1MultiExtractTextAnswer value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsV1MultiExtractTextAnswer}, or {@code null} when it has another form */
    public DecisionsV1MultiExtractTextAnswer asDecisionsV1MultiExtractTextAnswer() {
        return Json.<DecisionsV1MultiExtractTextAnswer>as(raw(), DecisionsV1MultiExtractTextAnswer::matches, DecisionsV1MultiExtractTextAnswer::of);
    }

    /** Creates this value from its {@code DecisionsV1MultiExtractNumberAnswer} form. */
    public static DecisionsV1ResponseAnswersValue of(DecisionsV1MultiExtractNumberAnswer value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsV1MultiExtractNumberAnswer}, or {@code null} when it has another form */
    public DecisionsV1MultiExtractNumberAnswer asDecisionsV1MultiExtractNumberAnswer() {
        return Json.<DecisionsV1MultiExtractNumberAnswer>as(raw(), DecisionsV1MultiExtractNumberAnswer::matches, DecisionsV1MultiExtractNumberAnswer::of);
    }

    /** Creates this value from its {@code DecisionsV1MultiExtractDateAnswer} form. */
    public static DecisionsV1ResponseAnswersValue of(DecisionsV1MultiExtractDateAnswer value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsV1MultiExtractDateAnswer}, or {@code null} when it has another form */
    public DecisionsV1MultiExtractDateAnswer asDecisionsV1MultiExtractDateAnswer() {
        return Json.<DecisionsV1MultiExtractDateAnswer>as(raw(), DecisionsV1MultiExtractDateAnswer::matches, DecisionsV1MultiExtractDateAnswer::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}

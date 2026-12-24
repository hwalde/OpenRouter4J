package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A Decisions answer using a boolean, choice, multiple-choice, score, or image bounding-box evaluation, or a refusal of that question.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DecisionsResponseAnswersValue extends JsonValue {

    private DecisionsResponseAnswersValue(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsResponseAnswersValue of(Object raw) {
        return raw == null ? null : new DecisionsResponseAnswersValue(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code DecisionsNoulAnswer} form. */
    public static DecisionsResponseAnswersValue of(DecisionsNoulAnswer value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsNoulAnswer}, or {@code null} when it has another form */
    public DecisionsNoulAnswer asDecisionsNoulAnswer() {
        return Json.<DecisionsNoulAnswer>as(raw(), DecisionsNoulAnswer::matches, DecisionsNoulAnswer::of);
    }

    /** Creates this value from its {@code DecisionsChoiceAnswer} form. */
    public static DecisionsResponseAnswersValue of(DecisionsChoiceAnswer value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsChoiceAnswer}, or {@code null} when it has another form */
    public DecisionsChoiceAnswer asDecisionsChoiceAnswer() {
        return Json.<DecisionsChoiceAnswer>as(raw(), DecisionsChoiceAnswer::matches, DecisionsChoiceAnswer::of);
    }

    /** Creates this value from its {@code DecisionsScoreAnswer} form. */
    public static DecisionsResponseAnswersValue of(DecisionsScoreAnswer value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsScoreAnswer}, or {@code null} when it has another form */
    public DecisionsScoreAnswer asDecisionsScoreAnswer() {
        return Json.<DecisionsScoreAnswer>as(raw(), DecisionsScoreAnswer::matches, DecisionsScoreAnswer::of);
    }

    /** Creates this value from its {@code DecisionsBoxAnswer} form. */
    public static DecisionsResponseAnswersValue of(DecisionsBoxAnswer value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsBoxAnswer}, or {@code null} when it has another form */
    public DecisionsBoxAnswer asDecisionsBoxAnswer() {
        return Json.<DecisionsBoxAnswer>as(raw(), DecisionsBoxAnswer::matches, DecisionsBoxAnswer::of);
    }

    /** Creates this value from its {@code DecisionsMultiChoiceAnswer} form. */
    public static DecisionsResponseAnswersValue of(DecisionsMultiChoiceAnswer value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsMultiChoiceAnswer}, or {@code null} when it has another form */
    public DecisionsMultiChoiceAnswer asDecisionsMultiChoiceAnswer() {
        return Json.<DecisionsMultiChoiceAnswer>as(raw(), DecisionsMultiChoiceAnswer::matches, DecisionsMultiChoiceAnswer::of);
    }

    /** Creates this value from its {@code DecisionsRefusalAnswer} form. */
    public static DecisionsResponseAnswersValue of(DecisionsRefusalAnswer value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsRefusalAnswer}, or {@code null} when it has another form */
    public DecisionsRefusalAnswer asDecisionsRefusalAnswer() {
        return Json.<DecisionsRefusalAnswer>as(raw(), DecisionsRefusalAnswer::matches, DecisionsRefusalAnswer::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}

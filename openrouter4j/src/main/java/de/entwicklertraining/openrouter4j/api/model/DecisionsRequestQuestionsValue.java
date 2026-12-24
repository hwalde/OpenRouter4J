package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A Decisions question using a boolean, choice, multiple-choice, ordered score, or image bounding-box evaluation.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DecisionsRequestQuestionsValue extends JsonValue {

    private DecisionsRequestQuestionsValue(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsRequestQuestionsValue of(Object raw) {
        return raw == null ? null : new DecisionsRequestQuestionsValue(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code DecisionsNoulQuestion} form. */
    public static DecisionsRequestQuestionsValue of(DecisionsNoulQuestion value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsNoulQuestion}, or {@code null} when it has another form */
    public DecisionsNoulQuestion asDecisionsNoulQuestion() {
        return Json.<DecisionsNoulQuestion>as(raw(), DecisionsNoulQuestion::matches, DecisionsNoulQuestion::of);
    }

    /** Creates this value from its {@code DecisionsChoiceQuestion} form. */
    public static DecisionsRequestQuestionsValue of(DecisionsChoiceQuestion value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsChoiceQuestion}, or {@code null} when it has another form */
    public DecisionsChoiceQuestion asDecisionsChoiceQuestion() {
        return Json.<DecisionsChoiceQuestion>as(raw(), DecisionsChoiceQuestion::matches, DecisionsChoiceQuestion::of);
    }

    /** Creates this value from its {@code DecisionsScoreQuestion} form. */
    public static DecisionsRequestQuestionsValue of(DecisionsScoreQuestion value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsScoreQuestion}, or {@code null} when it has another form */
    public DecisionsScoreQuestion asDecisionsScoreQuestion() {
        return Json.<DecisionsScoreQuestion>as(raw(), DecisionsScoreQuestion::matches, DecisionsScoreQuestion::of);
    }

    /** Creates this value from its {@code DecisionsBoxQuestion} form. */
    public static DecisionsRequestQuestionsValue of(DecisionsBoxQuestion value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsBoxQuestion}, or {@code null} when it has another form */
    public DecisionsBoxQuestion asDecisionsBoxQuestion() {
        return Json.<DecisionsBoxQuestion>as(raw(), DecisionsBoxQuestion::matches, DecisionsBoxQuestion::of);
    }

    /** Creates this value from its {@code DecisionsMultiChoiceQuestion} form. */
    public static DecisionsRequestQuestionsValue of(DecisionsMultiChoiceQuestion value) {
        return of((Object) value);
    }

    /** @return this value as {@code DecisionsMultiChoiceQuestion}, or {@code null} when it has another form */
    public DecisionsMultiChoiceQuestion asDecisionsMultiChoiceQuestion() {
        return Json.<DecisionsMultiChoiceQuestion>as(raw(), DecisionsMultiChoiceQuestion::matches, DecisionsMultiChoiceQuestion::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}

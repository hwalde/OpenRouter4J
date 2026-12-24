package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A description of the target to find, naming the image in `state` it is in; not a command, and no `criteria`.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DecisionsBoxQuestionInstructions extends JsonValue {

    private DecisionsBoxQuestionInstructions(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsBoxQuestionInstructions of(Object raw) {
        return raw == null ? null : new DecisionsBoxQuestionInstructions(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code String} form. */
    public static DecisionsBoxQuestionInstructions of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }

    /** Creates this value from its {@code Map<String, Object>} form. */
    public static DecisionsBoxQuestionInstructions ofMapStringObject(Map<String, Object> value) {
        return of((Object) value);
    }

    /** @return this value as {@code Map<String, Object>}, or {@code null} when it has another form */
    public Map<String, Object> asMapStringObject() {
        return Json.<Map<String, Object>>as(raw(), Json::isObject, Json.map(Json::any));
    }

    /** Creates this value from its {@code List<Object>} form. */
    public static DecisionsBoxQuestionInstructions ofListObject(List<Object> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<Object>}, or {@code null} when it has another form */
    public List<Object> asListObject() {
        return Json.<List<Object>>as(raw(), Json.isList(Json::anything), Json.list(Json::any));
    }
}

package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The content to evaluate: a plain string, or a JSON object or array of related context. Required when any question is `noul`, `choice`, `score` or `box`: omitting it then returns 400. A request whose questions are all value questions may omit it when it carries assets. Value questions read an object or array `state` as its JSON serialization, so their span offsets index that string, not the original field values; inline `image_url`, `input_audio` and `video_url` parts are not read by value questions and are rejected with 400.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DecisionsV1RequestState extends JsonValue {

    private DecisionsV1RequestState(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsV1RequestState of(Object raw) {
        return raw == null ? null : new DecisionsV1RequestState(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code String} form. */
    public static DecisionsV1RequestState of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }

    /** Creates this value from its {@code Map<String, Object>} form. */
    public static DecisionsV1RequestState ofMapStringObject(Map<String, Object> value) {
        return of((Object) value);
    }

    /** @return this value as {@code Map<String, Object>}, or {@code null} when it has another form */
    public Map<String, Object> asMapStringObject() {
        return Json.<Map<String, Object>>as(raw(), Json::isObject, Json.map(Json::any));
    }

    /** Creates this value from its {@code List<Object>} form. */
    public static DecisionsV1RequestState ofListObject(List<Object> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<Object>}, or {@code null} when it has another form */
    public List<Object> asListObject() {
        return Json.<List<Object>>as(raw(), Json.isList(Json::anything), Json.list(Json::any));
    }
}

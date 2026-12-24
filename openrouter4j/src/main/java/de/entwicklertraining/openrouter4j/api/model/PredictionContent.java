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
public final class PredictionContent extends JsonValue {

    private PredictionContent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PredictionContent of(Object raw) {
        return raw == null ? null : new PredictionContent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code String} form. */
    public static PredictionContent of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }

    /** Creates this value from its {@code List<PredictionContentText>} form. */
    public static PredictionContent ofListPredictionContentText(List<PredictionContentText> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<PredictionContentText>}, or {@code null} when it has another form */
    public List<PredictionContentText> asListPredictionContentText() {
        return Json.<List<PredictionContentText>>as(raw(), Json.isList(PredictionContentText::matches), Json.list(PredictionContentText::of));
    }
}

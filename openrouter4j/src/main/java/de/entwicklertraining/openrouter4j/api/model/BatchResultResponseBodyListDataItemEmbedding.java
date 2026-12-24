package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Embedding vector as an array of floats or a base64 string
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class BatchResultResponseBodyListDataItemEmbedding extends JsonValue {

    private BatchResultResponseBodyListDataItemEmbedding(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchResultResponseBodyListDataItemEmbedding of(Object raw) {
        return raw == null ? null : new BatchResultResponseBodyListDataItemEmbedding(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code List<Double>} form. */
    public static BatchResultResponseBodyListDataItemEmbedding ofListDouble(List<Double> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<Double>}, or {@code null} when it has another form */
    public List<Double> asListDouble() {
        return Json.<List<Double>>as(raw(), Json.isList(Json::isNumber), Json.list(Json::number));
    }

    /** Creates this value from its {@code String} form. */
    public static BatchResultResponseBodyListDataItemEmbedding of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }
}

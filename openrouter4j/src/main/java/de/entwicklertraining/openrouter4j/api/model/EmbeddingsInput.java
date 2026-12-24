package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Text, token, or multimodal input(s) to embed
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class EmbeddingsInput extends JsonValue {

    private EmbeddingsInput(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static EmbeddingsInput of(Object raw) {
        return raw == null ? null : new EmbeddingsInput(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code String} form. */
    public static EmbeddingsInput of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }

    /** Creates this value from its {@code List<String>} form. */
    public static EmbeddingsInput ofListString(List<String> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<String>}, or {@code null} when it has another form */
    public List<String> asListString() {
        return Json.<List<String>>as(raw(), Json.isList(Json::isString), Json.list(Json::string));
    }

    /** Creates this value from its {@code List<List<String>>} form. */
    public static EmbeddingsInput ofListListString(List<List<String>> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<List<String>>}, or {@code null} when it has another form */
    public List<List<String>> asListListString() {
        return Json.<List<List<String>>>as(raw(), Json.isList(Json.isList(Json::isString)), Json.list(Json.list(Json::string)));
    }

    /** Creates this value from its {@code List<Double>} form. */
    public static EmbeddingsInput ofListDouble(List<Double> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<Double>}, or {@code null} when it has another form */
    public List<Double> asListDouble() {
        return Json.<List<Double>>as(raw(), Json.isList(Json::isNumber), Json.list(Json::number));
    }

    /** Creates this value from its {@code List<List<Double>>} form. */
    public static EmbeddingsInput ofListListDouble(List<List<Double>> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<List<Double>>}, or {@code null} when it has another form */
    public List<List<Double>> asListListDouble() {
        return Json.<List<List<Double>>>as(raw(), Json.isList(Json.isList(Json::isNumber)), Json.list(Json.list(Json::number)));
    }

    /** Creates this value from its {@code List<EmbeddingsInputWithContentListItem>} form. */
    public static EmbeddingsInput ofListEmbeddingsInputWithContentListItem(List<EmbeddingsInputWithContentListItem> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<EmbeddingsInputWithContentListItem>}, or {@code null} when it has another form */
    public List<EmbeddingsInputWithContentListItem> asListEmbeddingsInputWithContentListItem() {
        return Json.<List<EmbeddingsInputWithContentListItem>>as(raw(), Json.isList(EmbeddingsInputWithContentListItem::matches), Json.list(EmbeddingsInputWithContentListItem::of));
    }
}

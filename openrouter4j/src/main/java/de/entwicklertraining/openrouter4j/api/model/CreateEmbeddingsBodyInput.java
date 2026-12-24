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
public final class CreateEmbeddingsBodyInput extends JsonValue {

    private CreateEmbeddingsBodyInput(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CreateEmbeddingsBodyInput of(Object raw) {
        return raw == null ? null : new CreateEmbeddingsBodyInput(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code String} form. */
    public static CreateEmbeddingsBodyInput of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), raw -> true, Json::string);
    }

    /** Creates this value from its {@code List<String>} form. */
    public static CreateEmbeddingsBodyInput ofListString(List<String> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<String>}, or {@code null} when it has another form */
    public List<String> asListString() {
        return Json.<List<String>>as(raw(), raw -> true, Json.list(Json::string));
    }

    /** Creates this value from its {@code List<List<String>>} form. */
    public static CreateEmbeddingsBodyInput ofListListString(List<List<String>> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<List<String>>}, or {@code null} when it has another form */
    public List<List<String>> asListListString() {
        return Json.<List<List<String>>>as(raw(), raw -> true, Json.list(Json.list(Json::string)));
    }

    /** Creates this value from its {@code List<Double>} form. */
    public static CreateEmbeddingsBodyInput ofListDouble(List<Double> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<Double>}, or {@code null} when it has another form */
    public List<Double> asListDouble() {
        return Json.<List<Double>>as(raw(), raw -> true, Json.list(Json::number));
    }

    /** Creates this value from its {@code List<List<Double>>} form. */
    public static CreateEmbeddingsBodyInput ofListListDouble(List<List<Double>> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<List<Double>>}, or {@code null} when it has another form */
    public List<List<Double>> asListListDouble() {
        return Json.<List<List<Double>>>as(raw(), raw -> true, Json.list(Json.list(Json::number)));
    }

    /** Creates this value from its {@code List<CreateEmbeddingsBodyInputList5Item>} form. */
    public static CreateEmbeddingsBodyInput ofListCreateEmbeddingsBodyInputList5Item(List<CreateEmbeddingsBodyInputList5Item> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<CreateEmbeddingsBodyInputList5Item>}, or {@code null} when it has another form */
    public List<CreateEmbeddingsBodyInputList5Item> asListCreateEmbeddingsBodyInputList5Item() {
        return Json.<List<CreateEmbeddingsBodyInputList5Item>>as(raw(), raw -> true, Json.list(CreateEmbeddingsBodyInputList5Item::of));
    }
}

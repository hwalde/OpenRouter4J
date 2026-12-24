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
public final class ModelInputModalityV2 extends JsonValue {

    private ModelInputModalityV2(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ModelInputModalityV2 of(Object raw) {
        return raw == null ? null : new ModelInputModalityV2(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code ModelInputModalityV2Text} form. */
    public static ModelInputModalityV2 of(ModelInputModalityV2Text value) {
        return of((Object) value);
    }

    /** @return this value as {@code ModelInputModalityV2Text}, or {@code null} when it has another form */
    public ModelInputModalityV2Text asModelInputModalityV2Text() {
        return Json.<ModelInputModalityV2Text>as(raw(), ModelInputModalityV2Text::matches, ModelInputModalityV2Text::of);
    }

    /** Creates this value from its {@code ModelInputModalityV2Image} form. */
    public static ModelInputModalityV2 of(ModelInputModalityV2Image value) {
        return of((Object) value);
    }

    /** @return this value as {@code ModelInputModalityV2Image}, or {@code null} when it has another form */
    public ModelInputModalityV2Image asModelInputModalityV2Image() {
        return Json.<ModelInputModalityV2Image>as(raw(), ModelInputModalityV2Image::matches, ModelInputModalityV2Image::of);
    }

    /** Creates this value from its {@code ModelInputModalityV2Video} form. */
    public static ModelInputModalityV2 of(ModelInputModalityV2Video value) {
        return of((Object) value);
    }

    /** @return this value as {@code ModelInputModalityV2Video}, or {@code null} when it has another form */
    public ModelInputModalityV2Video asModelInputModalityV2Video() {
        return Json.<ModelInputModalityV2Video>as(raw(), ModelInputModalityV2Video::matches, ModelInputModalityV2Video::of);
    }

    /** Creates this value from its {@code ModelInputModalityV2Audio} form. */
    public static ModelInputModalityV2 of(ModelInputModalityV2Audio value) {
        return of((Object) value);
    }

    /** @return this value as {@code ModelInputModalityV2Audio}, or {@code null} when it has another form */
    public ModelInputModalityV2Audio asModelInputModalityV2Audio() {
        return Json.<ModelInputModalityV2Audio>as(raw(), ModelInputModalityV2Audio::matches, ModelInputModalityV2Audio::of);
    }

    /** Creates this value from its {@code ModelInputModalityV2File} form. */
    public static ModelInputModalityV2 of(ModelInputModalityV2File value) {
        return of((Object) value);
    }

    /** @return this value as {@code ModelInputModalityV2File}, or {@code null} when it has another form */
    public ModelInputModalityV2File asModelInputModalityV2File() {
        return Json.<ModelInputModalityV2File>as(raw(), ModelInputModalityV2File::matches, ModelInputModalityV2File::of);
    }

    /** Creates this value from its {@code ModelInputModalityV2Decisions} form. */
    public static ModelInputModalityV2 of(ModelInputModalityV2Decisions value) {
        return of((Object) value);
    }

    /** @return this value as {@code ModelInputModalityV2Decisions}, or {@code null} when it has another form */
    public ModelInputModalityV2Decisions asModelInputModalityV2Decisions() {
        return Json.<ModelInputModalityV2Decisions>as(raw(), ModelInputModalityV2Decisions::matches, ModelInputModalityV2Decisions::of);
    }

    /** @return JSON field {@code passthrough_parameters}, which every form has, or {@code null} when absent */
    public Map<String, ParameterDescriptor> passthroughParameters() {
        return getMap("passthrough_parameters", Json.map(ParameterDescriptor::of));
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}

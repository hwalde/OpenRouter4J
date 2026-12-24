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
public final class ModelOutputModalityV2 extends JsonValue {

    private ModelOutputModalityV2(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ModelOutputModalityV2 of(Object raw) {
        return raw == null ? null : new ModelOutputModalityV2(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code ModelOutputModalityV2Text} form. */
    public static ModelOutputModalityV2 of(ModelOutputModalityV2Text value) {
        return of((Object) value);
    }

    /** @return this value as {@code ModelOutputModalityV2Text}, or {@code null} when it has another form */
    public ModelOutputModalityV2Text asModelOutputModalityV2Text() {
        return Json.<ModelOutputModalityV2Text>as(raw(), ModelOutputModalityV2Text::matches, ModelOutputModalityV2Text::of);
    }

    /** Creates this value from its {@code ModelOutputModalityV2Image} form. */
    public static ModelOutputModalityV2 of(ModelOutputModalityV2Image value) {
        return of((Object) value);
    }

    /** @return this value as {@code ModelOutputModalityV2Image}, or {@code null} when it has another form */
    public ModelOutputModalityV2Image asModelOutputModalityV2Image() {
        return Json.<ModelOutputModalityV2Image>as(raw(), ModelOutputModalityV2Image::matches, ModelOutputModalityV2Image::of);
    }

    /** Creates this value from its {@code ModelOutputModalityV2Video} form. */
    public static ModelOutputModalityV2 of(ModelOutputModalityV2Video value) {
        return of((Object) value);
    }

    /** @return this value as {@code ModelOutputModalityV2Video}, or {@code null} when it has another form */
    public ModelOutputModalityV2Video asModelOutputModalityV2Video() {
        return Json.<ModelOutputModalityV2Video>as(raw(), ModelOutputModalityV2Video::matches, ModelOutputModalityV2Video::of);
    }

    /** Creates this value from its {@code ModelOutputModalityV2Speech} form. */
    public static ModelOutputModalityV2 of(ModelOutputModalityV2Speech value) {
        return of((Object) value);
    }

    /** @return this value as {@code ModelOutputModalityV2Speech}, or {@code null} when it has another form */
    public ModelOutputModalityV2Speech asModelOutputModalityV2Speech() {
        return Json.<ModelOutputModalityV2Speech>as(raw(), ModelOutputModalityV2Speech::matches, ModelOutputModalityV2Speech::of);
    }

    /** Creates this value from its {@code ModelOutputModalityV2Transcription} form. */
    public static ModelOutputModalityV2 of(ModelOutputModalityV2Transcription value) {
        return of((Object) value);
    }

    /** @return this value as {@code ModelOutputModalityV2Transcription}, or {@code null} when it has another form */
    public ModelOutputModalityV2Transcription asModelOutputModalityV2Transcription() {
        return Json.<ModelOutputModalityV2Transcription>as(raw(), ModelOutputModalityV2Transcription::matches, ModelOutputModalityV2Transcription::of);
    }

    /** Creates this value from its {@code ModelOutputModalityV2Embeddings} form. */
    public static ModelOutputModalityV2 of(ModelOutputModalityV2Embeddings value) {
        return of((Object) value);
    }

    /** @return this value as {@code ModelOutputModalityV2Embeddings}, or {@code null} when it has another form */
    public ModelOutputModalityV2Embeddings asModelOutputModalityV2Embeddings() {
        return Json.<ModelOutputModalityV2Embeddings>as(raw(), ModelOutputModalityV2Embeddings::matches, ModelOutputModalityV2Embeddings::of);
    }

    /** Creates this value from its {@code ModelOutputModalityV2Rerank} form. */
    public static ModelOutputModalityV2 of(ModelOutputModalityV2Rerank value) {
        return of((Object) value);
    }

    /** @return this value as {@code ModelOutputModalityV2Rerank}, or {@code null} when it has another form */
    public ModelOutputModalityV2Rerank asModelOutputModalityV2Rerank() {
        return Json.<ModelOutputModalityV2Rerank>as(raw(), ModelOutputModalityV2Rerank::matches, ModelOutputModalityV2Rerank::of);
    }

    /** Creates this value from its {@code ModelOutputModalityV2Decisions} form. */
    public static ModelOutputModalityV2 of(ModelOutputModalityV2Decisions value) {
        return of((Object) value);
    }

    /** @return this value as {@code ModelOutputModalityV2Decisions}, or {@code null} when it has another form */
    public ModelOutputModalityV2Decisions asModelOutputModalityV2Decisions() {
        return Json.<ModelOutputModalityV2Decisions>as(raw(), ModelOutputModalityV2Decisions::matches, ModelOutputModalityV2Decisions::of);
    }

    /** Creates this value from its {@code ModelOutputModalityV2Audio} form. */
    public static ModelOutputModalityV2 of(ModelOutputModalityV2Audio value) {
        return of((Object) value);
    }

    /** @return this value as {@code ModelOutputModalityV2Audio}, or {@code null} when it has another form */
    public ModelOutputModalityV2Audio asModelOutputModalityV2Audio() {
        return Json.<ModelOutputModalityV2Audio>as(raw(), ModelOutputModalityV2Audio::matches, ModelOutputModalityV2Audio::of);
    }

    /** @return JSON field {@code passthrough_parameters}, which every form has, or {@code null} when absent */
    public Map<String, ParameterDescriptor> passthroughParameters() {
        return getMap("passthrough_parameters", Json.map(ParameterDescriptor::of));
    }

    /** @return JSON field {@code supported_parameters}, which every form has, or {@code null} when absent */
    public Map<String, ParameterDescriptor> supportedParameters() {
        return getMap("supported_parameters", Json.map(ParameterDescriptor::of));
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}

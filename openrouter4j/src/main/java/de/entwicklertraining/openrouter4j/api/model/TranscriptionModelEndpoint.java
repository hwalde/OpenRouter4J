package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * An endpoint that serves a speech-to-text model, with its own members.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class TranscriptionModelEndpoint extends JsonValue {

    private TranscriptionModelEndpoint(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static TranscriptionModelEndpoint of(Object raw) {
        return raw == null ? null : new TranscriptionModelEndpoint(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "input_modalities") && Json.has(raw, "output_modalities") && Json.has(raw, "provider_name") && Json.has(raw, "provider_slug") && raw != null;
    }

    /**
     * Typed inputs the model accepts, following the Models API V2 document.
     *
     * @return JSON field {@code input_modalities}, {@code null} (a list or map: empty) when absent
     */
    public List<ModelInputModalityV2> inputModalities() {
        return getList("input_modalities", Json.list(ModelInputModalityV2::of));
    }

    /**
     * Typed outputs with the /api/v1/audio/transcriptions request fields each accepts, following the Models API V2 document.
     *
     * @return JSON field {@code output_modalities}, {@code null} (a list or map: empty) when absent
     */
    public List<ModelOutputModalityV2> outputModalities() {
        return getList("output_modalities", Json.list(ModelOutputModalityV2::of));
    }

    /**
     *
     *
     * @return JSON field {@code provider_name}, {@code null} (a list or map: empty) when absent
     */
    public String providerName() {
        return get("provider_name", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code provider_slug}, {@code null} (a list or map: empty) when absent
     */
    public String providerSlug() {
        return get("provider_slug", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code input_modalities}. Typed inputs the model accepts, following the Models API V2 document. */
        public Builder inputModalities(List<ModelInputModalityV2> value) {
            Json.put(json, "input_modalities", value);
            return this;
        }

        /** Sets {@code input_modalities}. Typed inputs the model accepts, following the Models API V2 document. */
        public Builder inputModalities(ModelInputModalityV2... values) {
            Json.put(json, "input_modalities", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code input_modalities}. Typed inputs the model accepts, following the Models API V2 document. */
        public Builder addInputModality(ModelInputModalityV2 value) {
            Json.add(json, "input_modalities", value);
            return this;
        }

        /** Adds one entry to {@code input_modalities}. Typed inputs the model accepts, following the Models API V2 document. */
        public Builder addInputModality(ModelInputModalityV2Text value) {
            Json.add(json, "input_modalities", ModelInputModalityV2.of(value));
            return this;
        }

        /** Adds one entry to {@code input_modalities}. Typed inputs the model accepts, following the Models API V2 document. */
        public Builder addInputModality(ModelInputModalityV2Image value) {
            Json.add(json, "input_modalities", ModelInputModalityV2.of(value));
            return this;
        }

        /** Adds one entry to {@code input_modalities}. Typed inputs the model accepts, following the Models API V2 document. */
        public Builder addInputModality(ModelInputModalityV2Video value) {
            Json.add(json, "input_modalities", ModelInputModalityV2.of(value));
            return this;
        }

        /** Adds one entry to {@code input_modalities}. Typed inputs the model accepts, following the Models API V2 document. */
        public Builder addInputModality(ModelInputModalityV2Audio value) {
            Json.add(json, "input_modalities", ModelInputModalityV2.of(value));
            return this;
        }

        /** Adds one entry to {@code input_modalities}. Typed inputs the model accepts, following the Models API V2 document. */
        public Builder addInputModality(ModelInputModalityV2File value) {
            Json.add(json, "input_modalities", ModelInputModalityV2.of(value));
            return this;
        }

        /** Adds one entry to {@code input_modalities}. Typed inputs the model accepts, following the Models API V2 document. */
        public Builder addInputModality(ModelInputModalityV2Decisions value) {
            Json.add(json, "input_modalities", ModelInputModalityV2.of(value));
            return this;
        }

        /** Sets {@code output_modalities}. Typed outputs with the /api/v1/audio/transcriptions request fields each accepts, following the Models API V2 document. */
        public Builder outputModalities(List<ModelOutputModalityV2> value) {
            Json.put(json, "output_modalities", value);
            return this;
        }

        /** Sets {@code output_modalities}. Typed outputs with the /api/v1/audio/transcriptions request fields each accepts, following the Models API V2 document. */
        public Builder outputModalities(ModelOutputModalityV2... values) {
            Json.put(json, "output_modalities", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code output_modalities}. Typed outputs with the /api/v1/audio/transcriptions request fields each accepts, following the Models API V2 document. */
        public Builder addOutputModality(ModelOutputModalityV2 value) {
            Json.add(json, "output_modalities", value);
            return this;
        }

        /** Adds one entry to {@code output_modalities}. Typed outputs with the /api/v1/audio/transcriptions request fields each accepts, following the Models API V2 document. */
        public Builder addOutputModality(ModelOutputModalityV2Text value) {
            Json.add(json, "output_modalities", ModelOutputModalityV2.of(value));
            return this;
        }

        /** Adds one entry to {@code output_modalities}. Typed outputs with the /api/v1/audio/transcriptions request fields each accepts, following the Models API V2 document. */
        public Builder addOutputModality(ModelOutputModalityV2Image value) {
            Json.add(json, "output_modalities", ModelOutputModalityV2.of(value));
            return this;
        }

        /** Adds one entry to {@code output_modalities}. Typed outputs with the /api/v1/audio/transcriptions request fields each accepts, following the Models API V2 document. */
        public Builder addOutputModality(ModelOutputModalityV2Video value) {
            Json.add(json, "output_modalities", ModelOutputModalityV2.of(value));
            return this;
        }

        /** Adds one entry to {@code output_modalities}. Typed outputs with the /api/v1/audio/transcriptions request fields each accepts, following the Models API V2 document. */
        public Builder addOutputModality(ModelOutputModalityV2Speech value) {
            Json.add(json, "output_modalities", ModelOutputModalityV2.of(value));
            return this;
        }

        /** Adds one entry to {@code output_modalities}. Typed outputs with the /api/v1/audio/transcriptions request fields each accepts, following the Models API V2 document. */
        public Builder addOutputModality(ModelOutputModalityV2Transcription value) {
            Json.add(json, "output_modalities", ModelOutputModalityV2.of(value));
            return this;
        }

        /** Adds one entry to {@code output_modalities}. Typed outputs with the /api/v1/audio/transcriptions request fields each accepts, following the Models API V2 document. */
        public Builder addOutputModality(ModelOutputModalityV2Embeddings value) {
            Json.add(json, "output_modalities", ModelOutputModalityV2.of(value));
            return this;
        }

        /** Adds one entry to {@code output_modalities}. Typed outputs with the /api/v1/audio/transcriptions request fields each accepts, following the Models API V2 document. */
        public Builder addOutputModality(ModelOutputModalityV2Rerank value) {
            Json.add(json, "output_modalities", ModelOutputModalityV2.of(value));
            return this;
        }

        /** Adds one entry to {@code output_modalities}. Typed outputs with the /api/v1/audio/transcriptions request fields each accepts, following the Models API V2 document. */
        public Builder addOutputModality(ModelOutputModalityV2Decisions value) {
            Json.add(json, "output_modalities", ModelOutputModalityV2.of(value));
            return this;
        }

        /** Adds one entry to {@code output_modalities}. Typed outputs with the /api/v1/audio/transcriptions request fields each accepts, following the Models API V2 document. */
        public Builder addOutputModality(ModelOutputModalityV2Audio value) {
            Json.add(json, "output_modalities", ModelOutputModalityV2.of(value));
            return this;
        }

        /** Sets {@code provider_name}.  */
        public Builder providerName(String value) {
            Json.put(json, "provider_name", value);
            return this;
        }

        /** Sets {@code provider_slug}.  */
        public Builder providerSlug(String value) {
            Json.put(json, "provider_slug", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public TranscriptionModelEndpoint build() {

            Json.require(json, "input_modalities");

            Json.require(json, "output_modalities");

            Json.require(json, "provider_name");

            Json.require(json, "provider_slug");

            return of(Json.copy(json));
        }
    }
}

package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A speech-to-text model: its endpoints' members widened across endpoints, plus each endpoint with its own.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class TranscriptionModel extends JsonValue {

    private TranscriptionModel(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static TranscriptionModel of(Object raw) {
        return raw == null ? null : new TranscriptionModel(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "created") && Json.has(raw, "description") && Json.has(raw, "endpoints") && Json.has(raw, "id") && Json.has(raw, "input_modalities") && Json.has(raw, "name") && Json.has(raw, "output_modalities") && raw != null;
    }

    /**
     * Unix seconds when the model was added
     *
     * @return JSON field {@code created}, {@code null} (a list or map: empty) when absent
     */
    public Long created() {
        return get("created", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code description}, {@code null} (a list or map: empty) when absent
     */
    public String description() {
        return get("description", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code endpoints}, {@code null} (a list or map: empty) when absent
     */
    public List<TranscriptionModelEndpoint> endpoints() {
        return getList("endpoints", Json.list(TranscriptionModelEndpoint::of));
    }

    /**
     *
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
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
     *
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     * Typed outputs with the /api/v1/audio/transcriptions request fields each accepts, following the Models API V2 document.
     *
     * @return JSON field {@code output_modalities}, {@code null} (a list or map: empty) when absent
     */
    public List<ModelOutputModalityV2> outputModalities() {
        return getList("output_modalities", Json.list(ModelOutputModalityV2::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code created}. Unix seconds when the model was added */
        public Builder created(Long value) {
            Json.put(json, "created", value);
            return this;
        }

        /** Sets {@code created}. Unix seconds when the model was added */
        public Builder created(long value) {
            Json.put(json, "created", value);
            return this;
        }

        /** Sets {@code description}.  */
        public Builder description(String value) {
            Json.put(json, "description", value);
            return this;
        }

        /** Sets {@code endpoints}.  */
        public Builder endpoints(List<TranscriptionModelEndpoint> value) {
            Json.put(json, "endpoints", value);
            return this;
        }

        /** Sets {@code endpoints}.  */
        public Builder endpoints(TranscriptionModelEndpoint... values) {
            Json.put(json, "endpoints", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code endpoints}.  */
        public Builder addEndpoint(TranscriptionModelEndpoint value) {
            Json.add(json, "endpoints", value);
            return this;
        }

        /** Adds one entry to {@code endpoints}.  */
        public Builder addEndpoint(UnaryOperator<TranscriptionModelEndpoint.Builder> spec) {
            Json.add(json, "endpoints", spec.apply(TranscriptionModelEndpoint.builder()).build());
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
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

        /** Sets {@code name}.  */
        public Builder name(String value) {
            Json.put(json, "name", value);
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

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public TranscriptionModel build() {

            Json.require(json, "created");

            Json.require(json, "description");

            Json.require(json, "endpoints");

            Json.require(json, "id");

            Json.require(json, "input_modalities");

            Json.require(json, "name");

            Json.require(json, "output_modalities");

            return of(Json.copy(json));
        }
    }
}

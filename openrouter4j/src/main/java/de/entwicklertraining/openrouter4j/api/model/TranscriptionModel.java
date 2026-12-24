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
        return raw != null;
    }

    /**
     * Unix seconds when the model was added
     *
     * @return JSON field {@code created}, or {@code null} when absent
     */
    public Long created() {
        return get("created", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code description}, or {@code null} when absent
     */
    public String description() {
        return get("description", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code endpoints}, or {@code null} when absent
     */
    public List<TranscriptionModelEndpoint> endpoints() {
        return get("endpoints", Json.list(TranscriptionModelEndpoint::of));
    }

    /**
     *
     *
     * @return JSON field {@code id}, or {@code null} when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * Typed inputs the model accepts, following the Models API V2 document.
     *
     * @return JSON field {@code input_modalities}, or {@code null} when absent
     */
    public List<ModelInputModalityV2> inputModalities() {
        return get("input_modalities", Json.list(ModelInputModalityV2::of));
    }

    /**
     *
     *
     * @return JSON field {@code name}, or {@code null} when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     * Typed outputs with the /api/v1/audio/transcriptions request fields each accepts, following the Models API V2 document.
     *
     * @return JSON field {@code output_modalities}, or {@code null} when absent
     */
    public List<ModelOutputModalityV2> outputModalities() {
        return get("output_modalities", Json.list(ModelOutputModalityV2::of));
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

            return of(json);
        }
    }
}

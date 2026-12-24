package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A text-to-speech model. Its members are the envelope of its endpoints': enums are unioned and ranges widened, so a value inside a range may be accepted by no single endpoint. Each record in `endpoints` lists exactly what that endpoint accepts.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class SpeechModelResponse extends JsonValue {

    private SpeechModelResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SpeechModelResponse of(Object raw) {
        return raw == null ? null : new SpeechModelResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Unix timestamp (seconds) of when the model was created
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
     * Each endpoint serving the model, with exactly the inputs and parameters it accepts. Some endpoints route only after the caller accepts a provider requirement such as a self-attestation; until then, a request to them is rejected with a 403 that names the requirement.
     *
     * @return JSON field {@code endpoints}, or {@code null} when absent
     */
    public List<SpeechModelEndpoint> endpoints() {
        return get("endpoints", Json.list(SpeechModelEndpoint::of));
    }

    /**
     * Model slug
     *
     * @return JSON field {@code id}, or {@code null} when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code input_modalities}, or {@code null} when absent
     */
    public List<SpeechInputModality> inputModalities() {
        return get("input_modalities", Json.list(SpeechInputModality::of));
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
     *
     *
     * @return JSON field {@code output_modalities}, or {@code null} when absent
     */
    public List<SpeechOutputModality> outputModalities() {
        return get("output_modalities", Json.list(SpeechOutputModality::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code created}. Unix timestamp (seconds) of when the model was created */
        public Builder created(Long value) {
            Json.put(json, "created", value);
            return this;
        }

        /** Sets {@code created}. Unix timestamp (seconds) of when the model was created */
        public Builder created(long value) {
            Json.put(json, "created", value);
            return this;
        }

        /** Sets {@code description}.  */
        public Builder description(String value) {
            Json.put(json, "description", value);
            return this;
        }

        /** Sets {@code endpoints}. Each endpoint serving the model, with exactly the inputs and parameters it accepts. Some endpoints route only after the caller accepts a provider requirement such as a self-attestation; until then, a request to them is rejected with a 403 that names the requirement. */
        public Builder endpoints(List<SpeechModelEndpoint> value) {
            Json.put(json, "endpoints", value);
            return this;
        }

        /** Sets {@code endpoints}. Each endpoint serving the model, with exactly the inputs and parameters it accepts. Some endpoints route only after the caller accepts a provider requirement such as a self-attestation; until then, a request to them is rejected with a 403 that names the requirement. */
        public Builder endpoints(SpeechModelEndpoint... values) {
            Json.put(json, "endpoints", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code id}. Model slug */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code input_modalities}.  */
        public Builder inputModalities(List<SpeechInputModality> value) {
            Json.put(json, "input_modalities", value);
            return this;
        }

        /** Sets {@code input_modalities}.  */
        public Builder inputModalities(SpeechInputModality... values) {
            Json.put(json, "input_modalities", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code name}.  */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code output_modalities}.  */
        public Builder outputModalities(List<SpeechOutputModality> value) {
            Json.put(json, "output_modalities", value);
            return this;
        }

        /** Sets {@code output_modalities}.  */
        public Builder outputModalities(SpeechOutputModality... values) {
            Json.put(json, "output_modalities", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public SpeechModelResponse build() {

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

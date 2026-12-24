package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * One endpoint serving a speech model, with the inputs and parameters it accepts.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class SpeechModelEndpoint extends JsonValue {

    private SpeechModelEndpoint(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SpeechModelEndpoint of(Object raw) {
        return raw == null ? null : new SpeechModelEndpoint(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "input_modalities") && Json.has(raw, "output_modalities") && Json.has(raw, "provider_name") && Json.has(raw, "provider_slug") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code input_modalities}, {@code null} (a list or map: empty) when absent
     */
    public List<SpeechInputModality> inputModalities() {
        return getList("input_modalities", Json.list(SpeechInputModality::of));
    }

    /**
     *
     *
     * @return JSON field {@code output_modalities}, {@code null} (a list or map: empty) when absent
     */
    public List<SpeechOutputModality> outputModalities() {
        return getList("output_modalities", Json.list(SpeechOutputModality::of));
    }

    /**
     * Provider display name
     *
     * @return JSON field {@code provider_name}, {@code null} (a list or map: empty) when absent
     */
    public String providerName() {
        return get("provider_name", Json::string);
    }

    /**
     * Provider slug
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

        /** Adds one entry to {@code input_modalities}.  */
        public Builder addInputModality(SpeechInputModality value) {
            Json.add(json, "input_modalities", value);
            return this;
        }

        /** Adds one entry to {@code input_modalities}.  */
        public Builder addInputModality(SpeechInputModalityText value) {
            Json.add(json, "input_modalities", SpeechInputModality.of(value));
            return this;
        }

        /** Adds one entry to {@code input_modalities}.  */
        public Builder addInputModality(SpeechInputModalityAudio value) {
            Json.add(json, "input_modalities", SpeechInputModality.of(value));
            return this;
        }

        /** Adds one entry to {@code input_modalities}.  */
        public Builder addInputModality(SpeechInputModalityImage value) {
            Json.add(json, "input_modalities", SpeechInputModality.of(value));
            return this;
        }

        /** Adds one entry to {@code input_modalities}.  */
        public Builder addInputModality(SpeechInputModalityVideo value) {
            Json.add(json, "input_modalities", SpeechInputModality.of(value));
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

        /** Adds one entry to {@code output_modalities}.  */
        public Builder addOutputModality(SpeechOutputModality value) {
            Json.add(json, "output_modalities", value);
            return this;
        }

        /** Adds one entry to {@code output_modalities}.  */
        public Builder addOutputModality(UnaryOperator<SpeechOutputModality.Builder> spec) {
            Json.add(json, "output_modalities", spec.apply(SpeechOutputModality.builder()).build());
            return this;
        }

        /** Sets {@code provider_name}. Provider display name */
        public Builder providerName(String value) {
            Json.put(json, "provider_name", value);
            return this;
        }

        /** Sets {@code provider_slug}. Provider slug */
        public Builder providerSlug(String value) {
            Json.put(json, "provider_slug", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public SpeechModelEndpoint build() {

            Json.require(json, "input_modalities");

            Json.require(json, "output_modalities");

            Json.require(json, "provider_name");

            Json.require(json, "provider_slug");

            return of(Json.copy(json));
        }
    }
}

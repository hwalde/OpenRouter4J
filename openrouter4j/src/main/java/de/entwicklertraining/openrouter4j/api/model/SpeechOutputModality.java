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
public final class SpeechOutputModality extends JsonValue {

    private SpeechOutputModality(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SpeechOutputModality of(Object raw) {
        return raw == null ? null : new SpeechOutputModality(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "speech") && raw != null;
    }

    /**
     * BCP 47 tags of the languages the provider documents for this output, for example `en`, `hi` or `pt-BR`. How the language is chosen (from the text, the voice, or a provider option) varies by provider. Absent: not described.
     *
     * @return JSON field {@code languages}, {@code null} (a list or map: empty) when absent
     */
    public List<String> languages() {
        return getList("languages", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code supported_parameters}, {@code null} (a list or map: empty) when absent
     */
    public SpeechSupportedParameters supportedParameters() {
        return get("supported_parameters", SpeechSupportedParameters::of);
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "speech");
        }

        /** Sets {@code languages}. BCP 47 tags of the languages the provider documents for this output, for example `en`, `hi` or `pt-BR`. How the language is chosen (from the text, the voice, or a provider option) varies by provider. Absent: not described. */
        public Builder languages(List<String> value) {
            Json.put(json, "languages", value);
            return this;
        }

        /** Sets {@code languages}. BCP 47 tags of the languages the provider documents for this output, for example `en`, `hi` or `pt-BR`. How the language is chosen (from the text, the voice, or a provider option) varies by provider. Absent: not described. */
        public Builder languages(String... values) {
            Json.put(json, "languages", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code languages}. BCP 47 tags of the languages the provider documents for this output, for example `en`, `hi` or `pt-BR`. How the language is chosen (from the text, the voice, or a provider option) varies by provider. Absent: not described. */
        public Builder addLanguage(String value) {
            Json.add(json, "languages", value);
            return this;
        }

        /** Sets {@code supported_parameters}.  */
        public Builder supportedParameters(SpeechSupportedParameters value) {
            Json.put(json, "supported_parameters", value);
            return this;
        }

        /** Sets {@code supported_parameters}.  */
        public Builder supportedParameters(UnaryOperator<SpeechSupportedParameters.Builder> spec) {
            Json.put(json, "supported_parameters", spec.apply(SpeechSupportedParameters.builder()).build());
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public SpeechOutputModality build() {

            Json.require(json, "supported_parameters");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

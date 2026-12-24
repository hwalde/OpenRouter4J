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
public final class ModelOutputModalityV2Text extends JsonValue {

    private ModelOutputModalityV2Text(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ModelOutputModalityV2Text of(Object raw) {
        return raw == null ? null : new ModelOutputModalityV2Text(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "text") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code max_length}, {@code null} (a list or map: empty) when absent
     */
    public ModelOutputModalityV2TextMaxLength maxLength() {
        return get("max_length", ModelOutputModalityV2TextMaxLength::of);
    }

    /**
     *
     *
     * @return JSON field {@code passthrough_parameters}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, ParameterDescriptor> passthroughParameters() {
        return getMap("passthrough_parameters", Json.map(ParameterDescriptor::of));
    }

    /**
     *
     *
     * @return JSON field {@code streaming}, {@code null} (a list or map: empty) when absent
     */
    public Boolean streaming() {
        return get("streaming", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code supported_parameters}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, ParameterDescriptor> supportedParameters() {
        return getMap("supported_parameters", Json.map(ParameterDescriptor::of));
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
            json.put("type", "text");
        }

        /** Sets {@code max_length}.  */
        public Builder maxLength(ModelOutputModalityV2TextMaxLength value) {
            Json.put(json, "max_length", value);
            return this;
        }

        /** Sets {@code max_length}.  */
        public Builder maxLength(UnaryOperator<ModelOutputModalityV2TextMaxLength.Builder> spec) {
            Json.put(json, "max_length", spec.apply(ModelOutputModalityV2TextMaxLength.builder()).build());
            return this;
        }

        /** Sets {@code passthrough_parameters}.  */
        public Builder passthroughParameters(Map<String, ParameterDescriptor> value) {
            Json.put(json, "passthrough_parameters", value);
            return this;
        }

        /** Adds one entry to {@code passthrough_parameters}.  */
        public Builder addPassthroughParameter(String key, ParameterDescriptor value) {
            Json.entry(json, "passthrough_parameters", key, value);
            return this;
        }

        /** Adds one entry to {@code passthrough_parameters}.  */
        public Builder addPassthroughParameter(String key, UnaryOperator<ParameterDescriptor.Builder> spec) {
            Json.entry(json, "passthrough_parameters", key, spec.apply(ParameterDescriptor.builder()).build());
            return this;
        }

        /** Sets {@code streaming}.  */
        public Builder streaming(Boolean value) {
            Json.put(json, "streaming", value);
            return this;
        }

        /** Sets {@code streaming}.  */
        public Builder streaming(boolean value) {
            Json.put(json, "streaming", value);
            return this;
        }

        /** Sets {@code supported_parameters}.  */
        public Builder supportedParameters(Map<String, ParameterDescriptor> value) {
            Json.put(json, "supported_parameters", value);
            return this;
        }

        /** Adds one entry to {@code supported_parameters}.  */
        public Builder addSupportedParameter(String key, ParameterDescriptor value) {
            Json.entry(json, "supported_parameters", key, value);
            return this;
        }

        /** Adds one entry to {@code supported_parameters}.  */
        public Builder addSupportedParameter(String key, UnaryOperator<ParameterDescriptor.Builder> spec) {
            Json.entry(json, "supported_parameters", key, spec.apply(ParameterDescriptor.builder()).build());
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

        public ModelOutputModalityV2Text build() {

            Json.require(json, "supported_parameters");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

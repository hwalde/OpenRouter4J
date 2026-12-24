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
public final class ModelInputModalityV2Video extends JsonValue {

    private ModelInputModalityV2Video(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ModelInputModalityV2Video of(Object raw) {
        return raw == null ? null : new ModelInputModalityV2Video(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "video") && raw != null;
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
     * @return JSON field {@code supported_inputs}, {@code null} (a list or map: empty) when absent
     */
    public ModelInputModalityV2VideoSupportedInputs supportedInputs() {
        return get("supported_inputs", ModelInputModalityV2VideoSupportedInputs::of);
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
            json.put("type", "video");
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

        /** Sets {@code supported_inputs}.  */
        public Builder supportedInputs(ModelInputModalityV2VideoSupportedInputs value) {
            Json.put(json, "supported_inputs", value);
            return this;
        }

        /** Sets {@code supported_inputs}.  */
        public Builder supportedInputs(UnaryOperator<ModelInputModalityV2VideoSupportedInputs.Builder> spec) {
            Json.put(json, "supported_inputs", spec.apply(ModelInputModalityV2VideoSupportedInputs.builder()).build());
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

        public ModelInputModalityV2Video build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

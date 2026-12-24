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
public final class ModelOutputModalityV2Decisions extends JsonValue {

    private ModelOutputModalityV2Decisions(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ModelOutputModalityV2Decisions of(Object raw) {
        return raw == null ? null : new ModelOutputModalityV2Decisions(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "decisions") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code max_choice_options}, {@code null} (a list or map: empty) when absent
     */
    public Long maxChoiceOptions() {
        return get("max_choice_options", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code max_score_levels}, {@code null} (a list or map: empty) when absent
     */
    public Long maxScoreLevels() {
        return get("max_score_levels", Json::integer);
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
            json.put("type", "decisions");
        }

        /** Sets {@code max_choice_options}.  */
        public Builder maxChoiceOptions(Long value) {
            Json.put(json, "max_choice_options", value);
            return this;
        }

        /** Sets {@code max_choice_options}.  */
        public Builder maxChoiceOptions(long value) {
            Json.put(json, "max_choice_options", value);
            return this;
        }

        /** Sets {@code max_score_levels}.  */
        public Builder maxScoreLevels(Long value) {
            Json.put(json, "max_score_levels", value);
            return this;
        }

        /** Sets {@code max_score_levels}.  */
        public Builder maxScoreLevels(long value) {
            Json.put(json, "max_score_levels", value);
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

        public ModelOutputModalityV2Decisions build() {

            Json.require(json, "supported_parameters");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

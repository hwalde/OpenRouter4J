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
public final class DecisionsV1Response extends JsonValue {

    private DecisionsV1Response(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsV1Response of(Object raw) {
        return raw == null ? null : new DecisionsV1Response(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "answers") && Json.has(raw, "model") && Json.has(raw, "usage") && raw != null;
    }

    /**
     * Sources for the request as a whole, when the provider returns them. Not attributed to individual answers.
     *
     * @return JSON field {@code annotations}, {@code null} (a list or map: empty) when absent
     */
    public List<DecisionsUrlCitationAnnotation> annotations() {
        return getList("annotations", Json.list(DecisionsUrlCitationAnnotation::of));
    }

    /**
     *
     *
     * @return JSON field {@code answers}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, DecisionsV1ResponseAnswersValue> answers() {
        return getMap("answers", Json.map(DecisionsV1ResponseAnswersValue::of));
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
     *
     *
     * @return JSON field {@code model}, {@code null} (a list or map: empty) when absent
     */
    public String model() {
        return get("model", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code provider}, {@code null} (a list or map: empty) when absent
     */
    public String provider() {
        return get("provider", Json::string);
    }

    /**
     * The text that spans index into, when requested through provider options.
     *
     * @return JSON field {@code state_text}, {@code null} (a list or map: empty) when absent
     */
    public String stateText() {
        return get("state_text", Json::string);
    }

    /**
     * True when the provider read only a prefix of the state.
     *
     * @return JSON field {@code truncated}, {@code null} (a list or map: empty) when absent
     */
    public Boolean truncated() {
        return get("truncated", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code usage}, {@code null} (a list or map: empty) when absent
     */
    public DecisionsV1ResponseUsage usage() {
        return get("usage", DecisionsV1ResponseUsage::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code annotations}. Sources for the request as a whole, when the provider returns them. Not attributed to individual answers. */
        public Builder annotations(List<DecisionsUrlCitationAnnotation> value) {
            Json.put(json, "annotations", value);
            return this;
        }

        /** Sets {@code annotations}. Sources for the request as a whole, when the provider returns them. Not attributed to individual answers. */
        public Builder annotations(DecisionsUrlCitationAnnotation... values) {
            Json.put(json, "annotations", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code annotations}. Sources for the request as a whole, when the provider returns them. Not attributed to individual answers. */
        public Builder addAnnotation(DecisionsUrlCitationAnnotation value) {
            Json.add(json, "annotations", value);
            return this;
        }

        /** Adds one entry to {@code annotations}. Sources for the request as a whole, when the provider returns them. Not attributed to individual answers. */
        public Builder addAnnotation(UnaryOperator<DecisionsUrlCitationAnnotation.Builder> spec) {
            Json.add(json, "annotations", spec.apply(DecisionsUrlCitationAnnotation.builder()).build());
            return this;
        }

        /** Sets {@code answers}.  */
        public Builder answers(Map<String, DecisionsV1ResponseAnswersValue> value) {
            Json.put(json, "answers", value);
            return this;
        }

        /** Adds one entry to {@code answers}.  */
        public Builder addAnswer(String key, DecisionsV1ResponseAnswersValue value) {
            Json.entry(json, "answers", key, value);
            return this;
        }

        /** Adds one entry to {@code answers}.  */
        public Builder addAnswer(String key, DecisionsNoulAnswer value) {
            Json.entry(json, "answers", key, DecisionsV1ResponseAnswersValue.of(value));
            return this;
        }

        /** Adds one entry to {@code answers}.  */
        public Builder addAnswer(String key, DecisionsChoiceAnswer value) {
            Json.entry(json, "answers", key, DecisionsV1ResponseAnswersValue.of(value));
            return this;
        }

        /** Adds one entry to {@code answers}.  */
        public Builder addAnswer(String key, DecisionsScoreAnswer value) {
            Json.entry(json, "answers", key, DecisionsV1ResponseAnswersValue.of(value));
            return this;
        }

        /** Adds one entry to {@code answers}.  */
        public Builder addAnswer(String key, DecisionsBoxAnswer value) {
            Json.entry(json, "answers", key, DecisionsV1ResponseAnswersValue.of(value));
            return this;
        }

        /** Adds one entry to {@code answers}.  */
        public Builder addAnswer(String key, DecisionsMultiChoiceAnswer value) {
            Json.entry(json, "answers", key, DecisionsV1ResponseAnswersValue.of(value));
            return this;
        }

        /** Adds one entry to {@code answers}.  */
        public Builder addAnswer(String key, DecisionsRefusalAnswer value) {
            Json.entry(json, "answers", key, DecisionsV1ResponseAnswersValue.of(value));
            return this;
        }

        /** Adds one entry to {@code answers}.  */
        public Builder addAnswer(String key, DecisionsV1ExtractTextAnswer value) {
            Json.entry(json, "answers", key, DecisionsV1ResponseAnswersValue.of(value));
            return this;
        }

        /** Adds one entry to {@code answers}.  */
        public Builder addAnswer(String key, DecisionsV1ExtractNumberAnswer value) {
            Json.entry(json, "answers", key, DecisionsV1ResponseAnswersValue.of(value));
            return this;
        }

        /** Adds one entry to {@code answers}.  */
        public Builder addAnswer(String key, DecisionsV1ExtractDateAnswer value) {
            Json.entry(json, "answers", key, DecisionsV1ResponseAnswersValue.of(value));
            return this;
        }

        /** Adds one entry to {@code answers}.  */
        public Builder addAnswer(String key, DecisionsV1ExtractTimeAnswer value) {
            Json.entry(json, "answers", key, DecisionsV1ResponseAnswersValue.of(value));
            return this;
        }

        /** Adds one entry to {@code answers}.  */
        public Builder addAnswer(String key, DecisionsV1ExtractDatetimeAnswer value) {
            Json.entry(json, "answers", key, DecisionsV1ResponseAnswersValue.of(value));
            return this;
        }

        /** Adds one entry to {@code answers}.  */
        public Builder addAnswer(String key, DecisionsV1ExtractDurationAnswer value) {
            Json.entry(json, "answers", key, DecisionsV1ResponseAnswersValue.of(value));
            return this;
        }

        /** Adds one entry to {@code answers}.  */
        public Builder addAnswer(String key, DecisionsV1ExtractEstimateAnswer value) {
            Json.entry(json, "answers", key, DecisionsV1ResponseAnswersValue.of(value));
            return this;
        }

        /** Adds one entry to {@code answers}.  */
        public Builder addAnswer(String key, DecisionsV1ExtractForecastAnswer value) {
            Json.entry(json, "answers", key, DecisionsV1ResponseAnswersValue.of(value));
            return this;
        }

        /** Adds one entry to {@code answers}.  */
        public Builder addAnswer(String key, DecisionsV1MultiExtractTextAnswer value) {
            Json.entry(json, "answers", key, DecisionsV1ResponseAnswersValue.of(value));
            return this;
        }

        /** Adds one entry to {@code answers}.  */
        public Builder addAnswer(String key, DecisionsV1MultiExtractNumberAnswer value) {
            Json.entry(json, "answers", key, DecisionsV1ResponseAnswersValue.of(value));
            return this;
        }

        /** Adds one entry to {@code answers}.  */
        public Builder addAnswer(String key, DecisionsV1MultiExtractDateAnswer value) {
            Json.entry(json, "answers", key, DecisionsV1ResponseAnswersValue.of(value));
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code model}.  */
        public Builder model(String value) {
            Json.put(json, "model", value);
            return this;
        }

        /** Sets {@code provider}.  */
        public Builder provider(String value) {
            Json.put(json, "provider", value);
            return this;
        }

        /** Sets {@code state_text}. The text that spans index into, when requested through provider options. */
        public Builder stateText(String value) {
            Json.put(json, "state_text", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code state_text}. */
        public Builder stateTextNull() {
            json.put("state_text", JSONObject.NULL);
            return this;
        }

        /** Sets {@code truncated}. True when the provider read only a prefix of the state. */
        public Builder truncated(Boolean value) {
            Json.put(json, "truncated", value);
            return this;
        }

        /** Sets {@code truncated}. True when the provider read only a prefix of the state. */
        public Builder truncated(boolean value) {
            Json.put(json, "truncated", value);
            return this;
        }

        /** Sets {@code usage}.  */
        public Builder usage(DecisionsV1ResponseUsage value) {
            Json.put(json, "usage", value);
            return this;
        }

        /** Sets {@code usage}.  */
        public Builder usage(UnaryOperator<DecisionsV1ResponseUsage.Builder> spec) {
            Json.put(json, "usage", spec.apply(DecisionsV1ResponseUsage.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public DecisionsV1Response build() {

            Json.require(json, "answers");

            Json.require(json, "model");

            Json.require(json, "usage");

            return of(Json.copy(json));
        }
    }
}

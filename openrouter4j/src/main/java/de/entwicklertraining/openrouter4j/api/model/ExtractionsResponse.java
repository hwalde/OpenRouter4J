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
public final class ExtractionsResponse extends JsonValue {

    private ExtractionsResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ExtractionsResponse of(Object raw) {
        return raw == null ? null : new ExtractionsResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "answers") && Json.has(raw, "model") && Json.has(raw, "usage") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code answers}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, ExtractionsResponseAnswersValue> answers() {
        return getMap("answers", Json.map(ExtractionsResponseAnswersValue::of));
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
    public ExtractionsUsage usage() {
        return get("usage", ExtractionsUsage::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code answers}.  */
        public Builder answers(Map<String, ExtractionsResponseAnswersValue> value) {
            Json.put(json, "answers", value);
            return this;
        }

        /** Adds one entry to {@code answers}.  */
        public Builder addAnswer(String key, ExtractionsResponseAnswersValue value) {
            Json.entry(json, "answers", key, value);
            return this;
        }

        /** Adds one entry to {@code answers}.  */
        public Builder addAnswer(String key, ExtractionTextAnswer value) {
            Json.entry(json, "answers", key, ExtractionsResponseAnswersValue.of(value));
            return this;
        }

        /** Adds one entry to {@code answers}.  */
        public Builder addAnswer(String key, ExtractionNumberAnswer value) {
            Json.entry(json, "answers", key, ExtractionsResponseAnswersValue.of(value));
            return this;
        }

        /** Adds one entry to {@code answers}.  */
        public Builder addAnswer(String key, ExtractionDateAnswer value) {
            Json.entry(json, "answers", key, ExtractionsResponseAnswersValue.of(value));
            return this;
        }

        /** Adds one entry to {@code answers}.  */
        public Builder addAnswer(String key, ExtractionTimeAnswer value) {
            Json.entry(json, "answers", key, ExtractionsResponseAnswersValue.of(value));
            return this;
        }

        /** Adds one entry to {@code answers}.  */
        public Builder addAnswer(String key, ExtractionDatetimeAnswer value) {
            Json.entry(json, "answers", key, ExtractionsResponseAnswersValue.of(value));
            return this;
        }

        /** Adds one entry to {@code answers}.  */
        public Builder addAnswer(String key, ExtractionDurationAnswer value) {
            Json.entry(json, "answers", key, ExtractionsResponseAnswersValue.of(value));
            return this;
        }

        /** Adds one entry to {@code answers}.  */
        public Builder addAnswer(String key, ExtractionListAnswer value) {
            Json.entry(json, "answers", key, ExtractionsResponseAnswersValue.of(value));
            return this;
        }

        /** Adds one entry to {@code answers}.  */
        public Builder addAnswer(String key, ExtractionEstimateAnswer value) {
            Json.entry(json, "answers", key, ExtractionsResponseAnswersValue.of(value));
            return this;
        }

        /** Adds one entry to {@code answers}.  */
        public Builder addAnswer(String key, ExtractionForecastAnswer value) {
            Json.entry(json, "answers", key, ExtractionsResponseAnswersValue.of(value));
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
        public Builder usage(ExtractionsUsage value) {
            Json.put(json, "usage", value);
            return this;
        }

        /** Sets {@code usage}.  */
        public Builder usage(UnaryOperator<ExtractionsUsage.Builder> spec) {
            Json.put(json, "usage", spec.apply(ExtractionsUsage.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ExtractionsResponse build() {

            Json.require(json, "answers");

            Json.require(json, "model");

            Json.require(json, "usage");

            return of(Json.copy(json));
        }
    }
}

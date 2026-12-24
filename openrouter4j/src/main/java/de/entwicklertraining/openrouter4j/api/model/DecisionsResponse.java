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
public final class DecisionsResponse extends JsonValue {

    private DecisionsResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsResponse of(Object raw) {
        return raw == null ? null : new DecisionsResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Sources for the request as a whole, when the provider returns them. Not attributed to individual answers.
     *
     * @return JSON field {@code annotations}, or {@code null} when absent
     */
    public List<DecisionsUrlCitationAnnotation> annotations() {
        return get("annotations", Json.list(DecisionsUrlCitationAnnotation::of));
    }

    /**
     *
     *
     * @return JSON field {@code answers}, or {@code null} when absent
     */
    public Map<String, DecisionsResponseAnswersValue> answers() {
        return get("answers", Json.map(DecisionsResponseAnswersValue::of));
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
     *
     *
     * @return JSON field {@code model}, or {@code null} when absent
     */
    public String model() {
        return get("model", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code provider}, or {@code null} when absent
     */
    public String provider() {
        return get("provider", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code usage}, or {@code null} when absent
     */
    public DecisionsResponseUsage usage() {
        return get("usage", DecisionsResponseUsage::of);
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

        /** Sets {@code answers}.  */
        public Builder answers(Map<String, DecisionsResponseAnswersValue> value) {
            Json.put(json, "answers", value);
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

        /** Sets {@code usage}.  */
        public Builder usage(DecisionsResponseUsage value) {
            Json.put(json, "usage", value);
            return this;
        }

        /** Sets {@code usage}.  */
        public Builder usage(UnaryOperator<DecisionsResponseUsage.Builder> spec) {
            Json.put(json, "usage", spec.apply(DecisionsResponseUsage.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public DecisionsResponse build() {

            Json.require(json, "answers");

            Json.require(json, "model");

            Json.require(json, "usage");

            return of(json);
        }
    }
}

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
public final class FusionAnalysisResultUniqueInsightsItem extends JsonValue {

    private FusionAnalysisResultUniqueInsightsItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static FusionAnalysisResultUniqueInsightsItem of(Object raw) {
        return raw == null ? null : new FusionAnalysisResultUniqueInsightsItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "insight") && Json.has(raw, "model") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code insight}, {@code null} (a list or map: empty) when absent
     */
    public String insight() {
        return get("insight", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code model}, {@code null} (a list or map: empty) when absent
     */
    public String model() {
        return get("model", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code insight}.  */
        public Builder insight(String value) {
            Json.put(json, "insight", value);
            return this;
        }

        /** Sets {@code model}.  */
        public Builder model(String value) {
            Json.put(json, "model", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public FusionAnalysisResultUniqueInsightsItem build() {

            Json.require(json, "insight");

            Json.require(json, "model");

            return of(Json.copy(json));
        }
    }
}

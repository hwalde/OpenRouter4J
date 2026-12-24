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
public final class ModelInputModalityV2DecisionsSupportedInputsMediaParts extends JsonValue {

    private ModelInputModalityV2DecisionsSupportedInputsMediaParts(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ModelInputModalityV2DecisionsSupportedInputsMediaParts of(Object raw) {
        return raw == null ? null : new ModelInputModalityV2DecisionsSupportedInputsMediaParts(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "enum") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code values}, {@code null} (a list or map: empty) when absent
     */
    public List<String> values() {
        return getList("values", Json.list(Json::string));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "enum");
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets {@code values}.  */
        public Builder values(List<String> value) {
            Json.put(json, "values", value);
            return this;
        }

        /** Sets {@code values}.  */
        public Builder values(String... values) {
            Json.put(json, "values", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code values}.  */
        public Builder addValue(String value) {
            Json.add(json, "values", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ModelInputModalityV2DecisionsSupportedInputsMediaParts build() {

            Json.require(json, "type");

            Json.require(json, "values");

            return of(Json.copy(json));
        }
    }
}

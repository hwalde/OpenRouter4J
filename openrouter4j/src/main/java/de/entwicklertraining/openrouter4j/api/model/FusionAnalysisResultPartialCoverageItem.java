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
public final class FusionAnalysisResultPartialCoverageItem extends JsonValue {

    private FusionAnalysisResultPartialCoverageItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static FusionAnalysisResultPartialCoverageItem of(Object raw) {
        return raw == null ? null : new FusionAnalysisResultPartialCoverageItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "models") && Json.has(raw, "point") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code models}, {@code null} (a list or map: empty) when absent
     */
    public List<String> models() {
        return getList("models", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code point}, {@code null} (a list or map: empty) when absent
     */
    public String point() {
        return get("point", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code models}.  */
        public Builder models(List<String> value) {
            Json.put(json, "models", value);
            return this;
        }

        /** Sets {@code models}.  */
        public Builder models(String... values) {
            Json.put(json, "models", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code models}.  */
        public Builder addModel(String value) {
            Json.add(json, "models", value);
            return this;
        }

        /** Sets {@code point}.  */
        public Builder point(String value) {
            Json.put(json, "point", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public FusionAnalysisResultPartialCoverageItem build() {

            Json.require(json, "models");

            Json.require(json, "point");

            return of(Json.copy(json));
        }
    }
}

package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Model count data
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ModelsCountResponseData extends JsonValue {

    private ModelsCountResponseData(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ModelsCountResponseData of(Object raw) {
        return raw == null ? null : new ModelsCountResponseData(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "count") && raw != null;
    }

    /**
     * Total number of available models
     *
     * @return JSON field {@code count}, {@code null} (a list or map: empty) when absent
     */
    public Long count() {
        return get("count", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code count}. Total number of available models */
        public Builder count(Long value) {
            Json.put(json, "count", value);
            return this;
        }

        /** Sets {@code count}. Total number of available models */
        public Builder count(long value) {
            Json.put(json, "count", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ModelsCountResponseData build() {

            Json.require(json, "count");

            return of(Json.copy(json));
        }
    }
}

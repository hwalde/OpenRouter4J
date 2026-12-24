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
public final class OutputFusionServerToolItemFailedModelsItem extends JsonValue {

    private OutputFusionServerToolItemFailedModelsItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputFusionServerToolItemFailedModelsItem of(Object raw) {
        return raw == null ? null : new OutputFusionServerToolItemFailedModelsItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "error") && Json.has(raw, "model") && raw != null;
    }

    /**
     * Error message describing why the model failed.
     *
     * @return JSON field {@code error}, {@code null} (a list or map: empty) when absent
     */
    public String error() {
        return get("error", Json::string);
    }

    /**
     * Slug of the analysis model that failed.
     *
     * @return JSON field {@code model}, {@code null} (a list or map: empty) when absent
     */
    public String model() {
        return get("model", Json::string);
    }

    /**
     * HTTP status code from the upstream response, when available (e.g. 402, 429).
     *
     * @return JSON field {@code status_code}, {@code null} (a list or map: empty) when absent
     */
    public Long statusCode() {
        return get("status_code", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code error}. Error message describing why the model failed. */
        public Builder error(String value) {
            Json.put(json, "error", value);
            return this;
        }

        /** Sets {@code model}. Slug of the analysis model that failed. */
        public Builder model(String value) {
            Json.put(json, "model", value);
            return this;
        }

        /** Sets {@code status_code}. HTTP status code from the upstream response, when available (e.g. 402, 429). */
        public Builder statusCode(Long value) {
            Json.put(json, "status_code", value);
            return this;
        }

        /** Sets {@code status_code}. HTTP status code from the upstream response, when available (e.g. 402, 429). */
        public Builder statusCode(long value) {
            Json.put(json, "status_code", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public OutputFusionServerToolItemFailedModelsItem build() {

            Json.require(json, "error");

            Json.require(json, "model");

            return of(Json.copy(json));
        }
    }
}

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
public final class ThreeDGenerationSubmission extends JsonValue {

    private ThreeDGenerationSubmission(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ThreeDGenerationSubmission of(Object raw) {
        return raw == null ? null : new ThreeDGenerationSubmission(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "id") && Json.has(raw, "generation_id") && Json.has(raw, "polling_url") && raw != null;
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
     * Generation ID for billing and analytics.
     *
     * @return JSON field {@code generation_id}, {@code null} (a list or map: empty) when absent
     */
    public String generationId() {
        return get("generation_id", Json::string);
    }

    /**
     * Absolute URL to poll the job.
     *
     * @return JSON field {@code polling_url}, {@code null} (a list or map: empty) when absent
     */
    public String pollingUrl() {
        return get("polling_url", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code generation_id}. Generation ID for billing and analytics. */
        public Builder generationId(String value) {
            Json.put(json, "generation_id", value);
            return this;
        }

        /** Sets {@code polling_url}. Absolute URL to poll the job. */
        public Builder pollingUrl(String value) {
            Json.put(json, "polling_url", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ThreeDGenerationSubmission build() {

            Json.require(json, "id");

            Json.require(json, "generation_id");

            Json.require(json, "polling_url");

            return of(Json.copy(json));
        }
    }
}

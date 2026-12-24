package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A single failed upstream attempt recorded for the generation
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GenerationContentErrorAttempt extends JsonValue {

    private GenerationContentErrorAttempt(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static GenerationContentErrorAttempt of(Object raw) {
        return raw == null ? null : new GenerationContentErrorAttempt(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "code") && Json.has(raw, "message") && Json.has(raw, "provider_name") && Json.has(raw, "raw") && raw != null;
    }

    /**
     * HTTP status returned by this attempt
     *
     * @return JSON field {@code code}, {@code null} (a list or map: empty) when absent
     */
    public Long code() {
        return get("code", Json::integer);
    }

    /**
     * Error message returned by this attempt
     *
     * @return JSON field {@code message}, {@code null} (a list or map: empty) when absent
     */
    public String message() {
        return get("message", Json::string);
    }

    /**
     * Provider that served this attempt, when known
     *
     * @return JSON field {@code provider_name}, {@code null} (a list or map: empty) when absent
     */
    public String providerName() {
        return get("provider_name", Json::string);
    }

    /**
     * Raw error body returned by the provider, when stored
     *
     * @return JSON field {@code raw}, {@code null} (a list or map: empty) when absent
     */
    public String raw_() {
        return get("raw", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code code}. HTTP status returned by this attempt */
        public Builder code(Long value) {
            Json.put(json, "code", value);
            return this;
        }

        /** Sets {@code code}. HTTP status returned by this attempt */
        public Builder code(long value) {
            Json.put(json, "code", value);
            return this;
        }

        /** Sets {@code message}. Error message returned by this attempt */
        public Builder message(String value) {
            Json.put(json, "message", value);
            return this;
        }

        /** Sets {@code provider_name}. Provider that served this attempt, when known */
        public Builder providerName(String value) {
            Json.put(json, "provider_name", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code provider_name}. */
        public Builder providerNameNull() {
            json.put("provider_name", JSONObject.NULL);
            return this;
        }

        /** Sets {@code raw}. Raw error body returned by the provider, when stored */
        public Builder raw_(String value) {
            Json.put(json, "raw", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code raw}. */
        public Builder raw_Null() {
            json.put("raw", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public GenerationContentErrorAttempt build() {

            Json.require(json, "code");

            Json.require(json, "message");

            Json.require(json, "provider_name");

            Json.require(json, "raw");

            return of(Json.copy(json));
        }
    }
}

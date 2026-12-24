package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The stored failure for this generation, or null when it succeeded
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GenerationContentError extends JsonValue {

    private GenerationContentError(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static GenerationContentError of(Object raw) {
        return raw == null ? null : new GenerationContentError(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "message") && Json.has(raw, "previous_errors") && Json.has(raw, "provider_name") && Json.has(raw, "raw") && Json.has(raw, "status") && raw != null;
    }

    /**
     * Error message returned to the client
     *
     * @return JSON field {@code message}, {@code null} (a list or map: empty) when absent
     */
    public String message() {
        return get("message", Json::string);
    }

    /**
     * Every upstream attempt that failed before the returned error, in attempt order
     *
     * @return JSON field {@code previous_errors}, {@code null} (a list or map: empty) when absent
     */
    public List<GenerationContentErrorAttempt> previousErrors() {
        return getList("previous_errors", Json.list(GenerationContentErrorAttempt::of));
    }

    /**
     * Provider whose error was returned to the client, when known
     *
     * @return JSON field {@code provider_name}, {@code null} (a list or map: empty) when absent
     */
    public String providerName() {
        return get("provider_name", Json::string);
    }

    /**
     * Raw error body behind the returned error, when stored
     *
     * @return JSON field {@code raw}, {@code null} (a list or map: empty) when absent
     */
    public String raw_() {
        return get("raw", Json::string);
    }

    /**
     * HTTP status returned to the client
     *
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public Long status() {
        return get("status", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code message}. Error message returned to the client */
        public Builder message(String value) {
            Json.put(json, "message", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code message}. */
        public Builder messageNull() {
            json.put("message", JSONObject.NULL);
            return this;
        }

        /** Sets {@code previous_errors}. Every upstream attempt that failed before the returned error, in attempt order */
        public Builder previousErrors(List<GenerationContentErrorAttempt> value) {
            Json.put(json, "previous_errors", value);
            return this;
        }

        /** Sets {@code previous_errors}. Every upstream attempt that failed before the returned error, in attempt order */
        public Builder previousErrors(GenerationContentErrorAttempt... values) {
            Json.put(json, "previous_errors", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code previous_errors}. Every upstream attempt that failed before the returned error, in attempt order */
        public Builder addPreviousError(GenerationContentErrorAttempt value) {
            Json.add(json, "previous_errors", value);
            return this;
        }

        /** Adds one entry to {@code previous_errors}. Every upstream attempt that failed before the returned error, in attempt order */
        public Builder addPreviousError(UnaryOperator<GenerationContentErrorAttempt.Builder> spec) {
            Json.add(json, "previous_errors", spec.apply(GenerationContentErrorAttempt.builder()).build());
            return this;
        }

        /** Sets {@code provider_name}. Provider whose error was returned to the client, when known */
        public Builder providerName(String value) {
            Json.put(json, "provider_name", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code provider_name}. */
        public Builder providerNameNull() {
            json.put("provider_name", JSONObject.NULL);
            return this;
        }

        /** Sets {@code raw}. Raw error body behind the returned error, when stored */
        public Builder raw_(String value) {
            Json.put(json, "raw", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code raw}. */
        public Builder raw_Null() {
            json.put("raw", JSONObject.NULL);
            return this;
        }

        /** Sets {@code status}. HTTP status returned to the client */
        public Builder status(Long value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code status}. HTTP status returned to the client */
        public Builder status(long value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code status}. */
        public Builder statusNull() {
            json.put("status", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public GenerationContentError build() {

            Json.require(json, "message");

            Json.require(json, "previous_errors");

            Json.require(json, "provider_name");

            Json.require(json, "raw");

            Json.require(json, "status");

            return of(Json.copy(json));
        }
    }
}

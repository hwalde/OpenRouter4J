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
public final class AnthropicMessagesErrorResponseError extends JsonValue {

    private AnthropicMessagesErrorResponseError(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicMessagesErrorResponseError of(Object raw) {
        return raw == null ? null : new AnthropicMessagesErrorResponseError(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "invalid_request_error", "authentication_error", "permission_error", "not_found_error", "rate_limit_error", "api_error", "overloaded_error", "billing_error", "timeout_error") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code error_type}, {@code null} (a list or map: empty) when absent
     */
    public ApiErrorType errorType() {
        return get("error_type", ApiErrorType::of);
    }

    /**
     *
     *
     * @return JSON field {@code message}, {@code null} (a list or map: empty) when absent
     */
    public String message() {
        return get("message", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code error_type}.  */
        public Builder errorType(ApiErrorType value) {
            Json.put(json, "error_type", value);
            return this;
        }

        /** Sets {@code error_type}.  */
        public Builder errorType(String value) {
            Json.put(json, "error_type", ApiErrorType.of(value));
            return this;
        }

        /** Sets {@code message}.  */
        public Builder message(String value) {
            Json.put(json, "message", value);
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public AnthropicMessagesErrorResponseError build() {

            Json.require(json, "message");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

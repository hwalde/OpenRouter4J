package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Structured error metadata
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatStreamChunkErrorMetadata extends JsonValue {

    private ChatStreamChunkErrorMetadata(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatStreamChunkErrorMetadata of(Object raw) {
        return raw == null ? null : new ChatStreamChunkErrorMetadata(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "error_type") && raw != null;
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
     * Upstream provider-specific error code, when available
     *
     * @return JSON field {@code provider_code}, {@code null} (a list or map: empty) when absent
     */
    public String providerCode() {
        return get("provider_code", Json::string);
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

        /** Sets {@code provider_code}. Upstream provider-specific error code, when available */
        public Builder providerCode(String value) {
            Json.put(json, "provider_code", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ChatStreamChunkErrorMetadata build() {

            Json.require(json, "error_type");

            return of(Json.copy(json));
        }
    }
}

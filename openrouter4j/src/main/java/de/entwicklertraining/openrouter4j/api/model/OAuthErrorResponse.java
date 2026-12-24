package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * RFC 6749 §5.2 error response.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class OAuthErrorResponse extends JsonValue {

    private OAuthErrorResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OAuthErrorResponse of(Object raw) {
        return raw == null ? null : new OAuthErrorResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "error") && Json.has(raw, "error_description") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code error}, {@code null} (a list or map: empty) when absent
     */
    public String error() {
        return get("error", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code error_description}, {@code null} (a list or map: empty) when absent
     */
    public String errorDescription() {
        return get("error_description", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code error}.  */
        public Builder error(String value) {
            Json.put(json, "error", value);
            return this;
        }

        /** Sets {@code error_description}.  */
        public Builder errorDescription(String value) {
            Json.put(json, "error_description", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public OAuthErrorResponse build() {

            Json.require(json, "error");

            Json.require(json, "error_description");

            return of(Json.copy(json));
        }
    }
}

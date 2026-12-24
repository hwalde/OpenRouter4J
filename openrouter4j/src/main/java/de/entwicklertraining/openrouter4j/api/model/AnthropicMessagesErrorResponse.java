package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Error response from the Anthropic Messages API
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class AnthropicMessagesErrorResponse extends JsonValue {

    private AnthropicMessagesErrorResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicMessagesErrorResponse of(Object raw) {
        return raw == null ? null : new AnthropicMessagesErrorResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "error") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code error}, or {@code null} when absent
     */
    public AnthropicMessagesErrorResponseError error() {
        return get("error", AnthropicMessagesErrorResponseError::of);
    }

    /**
     *
     *
     * @return JSON field {@code metadata}, or {@code null} when absent
     */
    public Map<String, Object> metadata() {
        return get("metadata", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code openrouter_metadata}, or {@code null} when absent
     */
    public Map<String, Object> openrouterMetadata() {
        return get("openrouter_metadata", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code request_id}, or {@code null} when absent
     */
    public String requestId() {
        return get("request_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code type}, or {@code null} when absent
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
            json.put("type", "error");
        }

        /** Sets {@code error}.  */
        public Builder error(AnthropicMessagesErrorResponseError value) {
            Json.put(json, "error", value);
            return this;
        }

        /** Sets {@code error}.  */
        public Builder error(UnaryOperator<AnthropicMessagesErrorResponseError.Builder> spec) {
            Json.put(json, "error", spec.apply(AnthropicMessagesErrorResponseError.builder()).build());
            return this;
        }

        /** Sets {@code metadata}.  */
        public Builder metadata(Map<String, Object> value) {
            Json.put(json, "metadata", value);
            return this;
        }

        /** Sets {@code metadata}.  */
        public Builder metadata(org.json.JSONObject value) {
            Json.put(json, "metadata", value);
            return this;
        }

        /** Sets {@code openrouter_metadata}.  */
        public Builder openrouterMetadata(Map<String, Object> value) {
            Json.put(json, "openrouter_metadata", value);
            return this;
        }

        /** Sets {@code openrouter_metadata}.  */
        public Builder openrouterMetadata(org.json.JSONObject value) {
            Json.put(json, "openrouter_metadata", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code openrouter_metadata}. */
        public Builder openrouterMetadataNull() {
            json.put("openrouter_metadata", JSONObject.NULL);
            return this;
        }

        /** Sets {@code request_id}.  */
        public Builder requestId(String value) {
            Json.put(json, "request_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code request_id}. */
        public Builder requestIdNull() {
            json.put("request_id", JSONObject.NULL);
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

        public AnthropicMessagesErrorResponse build() {

            Json.require(json, "error");

            Json.require(json, "request_id");

            Json.require(json, "type");

            return of(json);
        }
    }
}

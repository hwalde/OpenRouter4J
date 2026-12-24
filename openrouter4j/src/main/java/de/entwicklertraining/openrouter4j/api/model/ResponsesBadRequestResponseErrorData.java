package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Error data for ResponsesBadRequestResponse
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ResponsesBadRequestResponseErrorData extends JsonValue {

    private ResponsesBadRequestResponseErrorData(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ResponsesBadRequestResponseErrorData of(Object raw) {
        return raw == null ? null : new ResponsesBadRequestResponseErrorData(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "code") && Json.has(raw, "message") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code code}, {@code null} (a list or map: empty) when absent
     */
    public ResponsesBadRequestResponseErrorDataCode code() {
        return get("code", ResponsesBadRequestResponseErrorDataCode::of);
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
     * @return JSON field {@code metadata}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> metadata() {
        return getMap("metadata", Json.map(Json::any));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code code}.  */
        public Builder code(ResponsesBadRequestResponseErrorDataCode value) {
            Json.put(json, "code", value);
            return this;
        }

        /** Sets {@code code}.  */
        public Builder code(Long value) {
            Json.put(json, "code", ResponsesBadRequestResponseErrorDataCode.of(value));
            return this;
        }

        /** Sets {@code code}.  */
        public Builder code(long value) {
            Json.put(json, "code", ResponsesBadRequestResponseErrorDataCode.of((Long) value));
            return this;
        }

        /** Sets {@code code}.  */
        public Builder code(String value) {
            Json.put(json, "code", ResponsesBadRequestResponseErrorDataCode.of(value));
            return this;
        }

        /** Sets {@code message}.  */
        public Builder message(String value) {
            Json.put(json, "message", value);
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

        /** Adds one entry to {@code metadata}.  */
        public Builder addMetadata(String key, Object value) {
            Json.entry(json, "metadata", key, value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code metadata}. */
        public Builder metadataNull() {
            json.put("metadata", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ResponsesBadRequestResponseErrorData build() {

            Json.require(json, "code");

            Json.require(json, "message");

            return of(Json.copy(json));
        }
    }
}

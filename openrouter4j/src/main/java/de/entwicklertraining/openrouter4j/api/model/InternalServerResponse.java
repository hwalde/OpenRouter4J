package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Internal Server Error - Unexpected server error
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class InternalServerResponse extends JsonValue {

    private InternalServerResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static InternalServerResponse of(Object raw) {
        return raw == null ? null : new InternalServerResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "error") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code error}, {@code null} (a list or map: empty) when absent
     */
    public InternalServerResponseErrorData error() {
        return get("error", InternalServerResponseErrorData::of);
    }

    /**
     *
     *
     * @return JSON field {@code openrouter_metadata}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> openrouterMetadata() {
        return getMap("openrouter_metadata", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code user_id}, {@code null} (a list or map: empty) when absent
     */
    public String userId() {
        return get("user_id", Json::string);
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
        public Builder error(InternalServerResponseErrorData value) {
            Json.put(json, "error", value);
            return this;
        }

        /** Sets {@code error}.  */
        public Builder error(UnaryOperator<InternalServerResponseErrorData.Builder> spec) {
            Json.put(json, "error", spec.apply(InternalServerResponseErrorData.builder()).build());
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

        /** Adds one entry to {@code openrouter_metadata}.  */
        public Builder addOpenrouterMetadata(String key, Object value) {
            Json.entry(json, "openrouter_metadata", key, value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code openrouter_metadata}. */
        public Builder openrouterMetadataNull() {
            json.put("openrouter_metadata", JSONObject.NULL);
            return this;
        }

        /** Sets {@code user_id}.  */
        public Builder userId(String value) {
            Json.put(json, "user_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code user_id}. */
        public Builder userIdNull() {
            json.put("user_id", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public InternalServerResponse build() {

            Json.require(json, "error");

            return of(Json.copy(json));
        }
    }
}

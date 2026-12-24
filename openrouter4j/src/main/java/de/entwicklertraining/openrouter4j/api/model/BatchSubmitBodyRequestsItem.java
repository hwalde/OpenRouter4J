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
public final class BatchSubmitBodyRequestsItem extends JsonValue {

    private BatchSubmitBodyRequestsItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchSubmitBodyRequestsItem of(Object raw) {
        return raw == null ? null : new BatchSubmitBodyRequestsItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "body") && Json.has(raw, "custom_id") && raw != null;
    }

    /**
     * Request payload for the batch `endpoint`.
     *
     * @return JSON field {@code body}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> body() {
        return getMap("body", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code custom_id}, {@code null} (a list or map: empty) when absent
     */
    public String customId() {
        return get("custom_id", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code body}. Request payload for the batch `endpoint`. */
        public Builder body(Map<String, Object> value) {
            Json.put(json, "body", value);
            return this;
        }

        /** Sets {@code body}. Request payload for the batch `endpoint`. */
        public Builder body(org.json.JSONObject value) {
            Json.put(json, "body", value);
            return this;
        }

        /** Adds one entry to {@code body}. Request payload for the batch `endpoint`. */
        public Builder addBody(String key, Object value) {
            Json.entry(json, "body", key, value);
            return this;
        }

        /** Sets {@code custom_id}.  */
        public Builder customId(String value) {
            Json.put(json, "custom_id", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BatchSubmitBodyRequestsItem build() {

            Json.require(json, "body");

            Json.require(json, "custom_id");

            return of(Json.copy(json));
        }
    }
}

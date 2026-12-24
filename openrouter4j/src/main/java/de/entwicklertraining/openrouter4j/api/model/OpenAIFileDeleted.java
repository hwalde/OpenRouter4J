package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Deletion result in OpenAI's shape.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class OpenAIFileDeleted extends JsonValue {

    private OpenAIFileDeleted(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OpenAIFileDeleted of(Object raw) {
        return raw == null ? null : new OpenAIFileDeleted(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "_shape", "openai") && Json.is(raw, "object", "file") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code _shape}, {@code null} (a list or map: empty) when absent
     */
    public String shape() {
        return get("_shape", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code deleted}, {@code null} (a list or map: empty) when absent
     */
    public Boolean deleted() {
        return get("deleted", Json::bool);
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
     *
     *
     * @return JSON field {@code object}, {@code null} (a list or map: empty) when absent
     */
    public String object() {
        return get("object", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("_shape", "openai");
            json.put("object", "file");
        }

        /** Sets {@code _shape}.  */
        public Builder shape(String value) {
            Json.put(json, "_shape", value);
            return this;
        }

        /** Sets {@code deleted}.  */
        public Builder deleted(Boolean value) {
            Json.put(json, "deleted", value);
            return this;
        }

        /** Sets {@code deleted}.  */
        public Builder deleted(boolean value) {
            Json.put(json, "deleted", value);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code object}.  */
        public Builder object(String value) {
            Json.put(json, "object", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public OpenAIFileDeleted build() {

            Json.require(json, "_shape");

            Json.require(json, "deleted");

            Json.require(json, "id");

            Json.require(json, "object");

            return of(Json.copy(json));
        }
    }
}

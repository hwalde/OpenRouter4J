package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A stored file in OpenAI's Files API shape.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class OpenAIFile extends JsonValue {

    private OpenAIFile(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OpenAIFile of(Object raw) {
        return raw == null ? null : new OpenAIFile(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "_shape", "openai") && Json.is(raw, "object", "file") && Json.is(raw, "status", "processed") && raw != null;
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
     * @return JSON field {@code bytes}, {@code null} (a list or map: empty) when absent
     */
    public Long bytes() {
        return get("bytes", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code created_at}, {@code null} (a list or map: empty) when absent
     */
    public Long createdAt() {
        return get("created_at", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code filename}, {@code null} (a list or map: empty) when absent
     */
    public String filename() {
        return get("filename", Json::string);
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

    /**
     *
     *
     * @return JSON field {@code purpose}, {@code null} (a list or map: empty) when absent
     */
    public String purpose() {
        return get("purpose", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public String status() {
        return get("status", Json::string);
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
            json.put("status", "processed");
        }

        /** Sets {@code _shape}.  */
        public Builder shape(String value) {
            Json.put(json, "_shape", value);
            return this;
        }

        /** Sets {@code bytes}.  */
        public Builder bytes(Long value) {
            Json.put(json, "bytes", value);
            return this;
        }

        /** Sets {@code bytes}.  */
        public Builder bytes(long value) {
            Json.put(json, "bytes", value);
            return this;
        }

        /** Sets {@code created_at}.  */
        public Builder createdAt(Long value) {
            Json.put(json, "created_at", value);
            return this;
        }

        /** Sets {@code created_at}.  */
        public Builder createdAt(long value) {
            Json.put(json, "created_at", value);
            return this;
        }

        /** Sets {@code filename}.  */
        public Builder filename(String value) {
            Json.put(json, "filename", value);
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

        /** Sets {@code purpose}.  */
        public Builder purpose(String value) {
            Json.put(json, "purpose", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(String value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public OpenAIFile build() {

            Json.require(json, "_shape");

            Json.require(json, "bytes");

            Json.require(json, "created_at");

            Json.require(json, "filename");

            Json.require(json, "id");

            Json.require(json, "object");

            Json.require(json, "purpose");

            Json.require(json, "status");

            return of(Json.copy(json));
        }
    }
}

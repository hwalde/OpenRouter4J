package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A stored file in the OpenRouter superset shape: Anthropic-shaped, plus OpenRouter-only fields.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class OpenRouterFile extends JsonValue {

    private OpenRouterFile(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OpenRouterFile of(Object raw) {
        return raw == null ? null : new OpenRouterFile(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "_shape", "openrouter") && Json.is(raw, "type", "file") && raw != null;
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
     * @return JSON field {@code created_at}, {@code null} (a list or map: empty) when absent
     */
    public String createdAt() {
        return get("created_at", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code downloadable}, {@code null} (a list or map: empty) when absent
     */
    public Boolean downloadable() {
        return get("downloadable", Json::bool);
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
     * @return JSON field {@code mime_type}, {@code null} (a list or map: empty) when absent
     */
    public String mimeType() {
        return get("mime_type", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code size_bytes}, {@code null} (a list or map: empty) when absent
     */
    public Long sizeBytes() {
        return get("size_bytes", Json::integer);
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
            json.put("_shape", "openrouter");
            json.put("type", "file");
        }

        /** Sets {@code _shape}.  */
        public Builder shape(String value) {
            Json.put(json, "_shape", value);
            return this;
        }

        /** Sets {@code created_at}.  */
        public Builder createdAt(String value) {
            Json.put(json, "created_at", value);
            return this;
        }

        /** Sets {@code downloadable}.  */
        public Builder downloadable(Boolean value) {
            Json.put(json, "downloadable", value);
            return this;
        }

        /** Sets {@code downloadable}.  */
        public Builder downloadable(boolean value) {
            Json.put(json, "downloadable", value);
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

        /** Sets {@code mime_type}.  */
        public Builder mimeType(String value) {
            Json.put(json, "mime_type", value);
            return this;
        }

        /** Sets {@code size_bytes}.  */
        public Builder sizeBytes(Long value) {
            Json.put(json, "size_bytes", value);
            return this;
        }

        /** Sets {@code size_bytes}.  */
        public Builder sizeBytes(long value) {
            Json.put(json, "size_bytes", value);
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

        public OpenRouterFile build() {

            Json.require(json, "_shape");

            Json.require(json, "created_at");

            Json.require(json, "downloadable");

            Json.require(json, "filename");

            Json.require(json, "id");

            Json.require(json, "mime_type");

            Json.require(json, "size_bytes");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

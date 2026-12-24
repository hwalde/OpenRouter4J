package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A page of files in OpenAI's shape.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class OpenAIFileList extends JsonValue {

    private OpenAIFileList(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OpenAIFileList of(Object raw) {
        return raw == null ? null : new OpenAIFileList(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "_shape", "openai") && Json.is(raw, "object", "list") && raw != null;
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
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<OpenAIFile> data() {
        return getList("data", Json.list(OpenAIFile::of));
    }

    /**
     *
     *
     * @return JSON field {@code first_id}, {@code null} (a list or map: empty) when absent
     */
    public String firstId() {
        return get("first_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code has_more}, {@code null} (a list or map: empty) when absent
     */
    public Boolean hasMore() {
        return get("has_more", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code last_id}, {@code null} (a list or map: empty) when absent
     */
    public String lastId() {
        return get("last_id", Json::string);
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
            json.put("object", "list");
        }

        /** Sets {@code _shape}.  */
        public Builder shape(String value) {
            Json.put(json, "_shape", value);
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(List<OpenAIFile> value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(OpenAIFile... values) {
            Json.put(json, "data", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code data}.  */
        public Builder addData(OpenAIFile value) {
            Json.add(json, "data", value);
            return this;
        }

        /** Adds one entry to {@code data}.  */
        public Builder addData(UnaryOperator<OpenAIFile.Builder> spec) {
            Json.add(json, "data", spec.apply(OpenAIFile.builder()).build());
            return this;
        }

        /** Sets {@code first_id}.  */
        public Builder firstId(String value) {
            Json.put(json, "first_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code first_id}. */
        public Builder firstIdNull() {
            json.put("first_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code has_more}.  */
        public Builder hasMore(Boolean value) {
            Json.put(json, "has_more", value);
            return this;
        }

        /** Sets {@code has_more}.  */
        public Builder hasMore(boolean value) {
            Json.put(json, "has_more", value);
            return this;
        }

        /** Sets {@code last_id}.  */
        public Builder lastId(String value) {
            Json.put(json, "last_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code last_id}. */
        public Builder lastIdNull() {
            json.put("last_id", JSONObject.NULL);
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

        public OpenAIFileList build() {

            Json.require(json, "_shape");

            Json.require(json, "data");

            Json.require(json, "first_id");

            Json.require(json, "has_more");

            Json.require(json, "last_id");

            Json.require(json, "object");

            return of(Json.copy(json));
        }
    }
}

package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A page of files in the OpenRouter shape.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class OpenRouterFileList extends JsonValue {

    private OpenRouterFileList(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OpenRouterFileList of(Object raw) {
        return raw == null ? null : new OpenRouterFileList(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "_shape", "openrouter") && raw != null;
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
     * Opaque cursor for the next page; null when there are no more results.
     *
     * @return JSON field {@code cursor}, {@code null} (a list or map: empty) when absent
     */
    public String cursor() {
        return get("cursor", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<OpenRouterFile> data() {
        return getList("data", Json.list(OpenRouterFile::of));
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

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("_shape", "openrouter");
        }

        /** Sets {@code _shape}.  */
        public Builder shape(String value) {
            Json.put(json, "_shape", value);
            return this;
        }

        /** Sets {@code cursor}. Opaque cursor for the next page; null when there are no more results. */
        public Builder cursor(String value) {
            Json.put(json, "cursor", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code cursor}. */
        public Builder cursorNull() {
            json.put("cursor", JSONObject.NULL);
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(List<OpenRouterFile> value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(OpenRouterFile... values) {
            Json.put(json, "data", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code data}.  */
        public Builder addData(OpenRouterFile value) {
            Json.add(json, "data", value);
            return this;
        }

        /** Adds one entry to {@code data}.  */
        public Builder addData(UnaryOperator<OpenRouterFile.Builder> spec) {
            Json.add(json, "data", spec.apply(OpenRouterFile.builder()).build());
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

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public OpenRouterFileList build() {

            Json.require(json, "_shape");

            Json.require(json, "cursor");

            Json.require(json, "data");

            Json.require(json, "first_id");

            Json.require(json, "has_more");

            Json.require(json, "last_id");

            return of(Json.copy(json));
        }
    }
}

package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * An openrouter:web_fetch server tool output item
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class OutputWebFetchServerToolItem extends JsonValue {

    private OutputWebFetchServerToolItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputWebFetchServerToolItem of(Object raw) {
        return raw == null ? null : new OutputWebFetchServerToolItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "openrouter:web_fetch") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code content}, {@code null} (a list or map: empty) when absent
     */
    public String content() {
        return get("content", Json::string);
    }

    /**
     * The error message if the fetch failed.
     *
     * @return JSON field {@code error}, {@code null} (a list or map: empty) when absent
     */
    public String error() {
        return get("error", Json::string);
    }

    /**
     * The HTTP status code returned by the upstream URL fetch.
     *
     * @return JSON field {@code httpStatus}, {@code null} (a list or map: empty) when absent
     */
    public Long httpStatus() {
        return get("httpStatus", Json::integer);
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
     * The time the content was fetched, as an ISO 8601 timestamp.
     *
     * @return JSON field {@code retrieved_at}, {@code null} (a list or map: empty) when absent
     */
    public String retrievedAt() {
        return get("retrieved_at", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public ToolCallStatus status() {
        return get("status", ToolCallStatus::of);
    }

    /**
     *
     *
     * @return JSON field {@code title}, {@code null} (a list or map: empty) when absent
     */
    public String title() {
        return get("title", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code url}, {@code null} (a list or map: empty) when absent
     */
    public String url() {
        return get("url", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "openrouter:web_fetch");
        }

        /** Sets {@code content}.  */
        public Builder content(String value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sets {@code error}. The error message if the fetch failed. */
        public Builder error(String value) {
            Json.put(json, "error", value);
            return this;
        }

        /** Sets {@code httpStatus}. The HTTP status code returned by the upstream URL fetch. */
        public Builder httpStatus(Long value) {
            Json.put(json, "httpStatus", value);
            return this;
        }

        /** Sets {@code httpStatus}. The HTTP status code returned by the upstream URL fetch. */
        public Builder httpStatus(long value) {
            Json.put(json, "httpStatus", value);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code retrieved_at}. The time the content was fetched, as an ISO 8601 timestamp. */
        public Builder retrievedAt(String value) {
            Json.put(json, "retrieved_at", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(ToolCallStatus value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(String value) {
            Json.put(json, "status", ToolCallStatus.of(value));
            return this;
        }

        /** Sets {@code title}.  */
        public Builder title(String value) {
            Json.put(json, "title", value);
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets {@code url}.  */
        public Builder url(String value) {
            Json.put(json, "url", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public OutputWebFetchServerToolItem build() {

            Json.require(json, "status");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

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
public final class URLCitation extends JsonValue {

    private URLCitation(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static URLCitation of(Object raw) {
        return raw == null ? null : new URLCitation(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "url_citation") && raw != null;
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
     *
     *
     * @return JSON field {@code end_index}, {@code null} (a list or map: empty) when absent
     */
    public Long endIndex() {
        return get("end_index", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code start_index}, {@code null} (a list or map: empty) when absent
     */
    public Long startIndex() {
        return get("start_index", Json::integer);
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
     * @return JSON field {@code uncited}, {@code null} (a list or map: empty) when absent
     */
    public Boolean uncited() {
        return get("uncited", Json::bool);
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
            json.put("type", "url_citation");
        }

        /** Sets {@code content}.  */
        public Builder content(String value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sets {@code end_index}.  */
        public Builder endIndex(Long value) {
            Json.put(json, "end_index", value);
            return this;
        }

        /** Sets {@code end_index}.  */
        public Builder endIndex(long value) {
            Json.put(json, "end_index", value);
            return this;
        }

        /** Sets {@code start_index}.  */
        public Builder startIndex(Long value) {
            Json.put(json, "start_index", value);
            return this;
        }

        /** Sets {@code start_index}.  */
        public Builder startIndex(long value) {
            Json.put(json, "start_index", value);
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

        /** Sets {@code uncited}.  */
        public Builder uncited(Boolean value) {
            Json.put(json, "uncited", value);
            return this;
        }

        /** Sets {@code uncited}.  */
        public Builder uncited(boolean value) {
            Json.put(json, "uncited", value);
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

        public URLCitation build() {

            Json.require(json, "end_index");

            Json.require(json, "start_index");

            Json.require(json, "title");

            Json.require(json, "type");

            Json.require(json, "url");

            return of(Json.copy(json));
        }
    }
}

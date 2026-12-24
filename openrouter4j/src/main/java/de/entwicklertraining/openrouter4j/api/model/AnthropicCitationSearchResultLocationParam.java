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
public final class AnthropicCitationSearchResultLocationParam extends JsonValue {

    private AnthropicCitationSearchResultLocationParam(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicCitationSearchResultLocationParam of(Object raw) {
        return raw == null ? null : new AnthropicCitationSearchResultLocationParam(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "search_result_location") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code cited_text}, {@code null} (a list or map: empty) when absent
     */
    public String citedText() {
        return get("cited_text", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code end_block_index}, {@code null} (a list or map: empty) when absent
     */
    public Long endBlockIndex() {
        return get("end_block_index", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code search_result_index}, {@code null} (a list or map: empty) when absent
     */
    public Long searchResultIndex() {
        return get("search_result_index", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code source}, {@code null} (a list or map: empty) when absent
     */
    public String source() {
        return get("source", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code start_block_index}, {@code null} (a list or map: empty) when absent
     */
    public Long startBlockIndex() {
        return get("start_block_index", Json::integer);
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

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "search_result_location");
        }

        /** Sets {@code cited_text}.  */
        public Builder citedText(String value) {
            Json.put(json, "cited_text", value);
            return this;
        }

        /** Sets {@code end_block_index}.  */
        public Builder endBlockIndex(Long value) {
            Json.put(json, "end_block_index", value);
            return this;
        }

        /** Sets {@code end_block_index}.  */
        public Builder endBlockIndex(long value) {
            Json.put(json, "end_block_index", value);
            return this;
        }

        /** Sets {@code search_result_index}.  */
        public Builder searchResultIndex(Long value) {
            Json.put(json, "search_result_index", value);
            return this;
        }

        /** Sets {@code search_result_index}.  */
        public Builder searchResultIndex(long value) {
            Json.put(json, "search_result_index", value);
            return this;
        }

        /** Sets {@code source}.  */
        public Builder source(String value) {
            Json.put(json, "source", value);
            return this;
        }

        /** Sets {@code start_block_index}.  */
        public Builder startBlockIndex(Long value) {
            Json.put(json, "start_block_index", value);
            return this;
        }

        /** Sets {@code start_block_index}.  */
        public Builder startBlockIndex(long value) {
            Json.put(json, "start_block_index", value);
            return this;
        }

        /** Sets {@code title}.  */
        public Builder title(String value) {
            Json.put(json, "title", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code title}. */
        public Builder titleNull() {
            json.put("title", JSONObject.NULL);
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

        public AnthropicCitationSearchResultLocationParam build() {

            Json.require(json, "cited_text");

            Json.require(json, "end_block_index");

            Json.require(json, "search_result_index");

            Json.require(json, "source");

            Json.require(json, "start_block_index");

            Json.require(json, "title");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

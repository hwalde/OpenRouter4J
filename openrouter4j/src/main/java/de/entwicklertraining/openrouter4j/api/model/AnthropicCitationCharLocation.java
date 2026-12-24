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
public final class AnthropicCitationCharLocation extends JsonValue {

    private AnthropicCitationCharLocation(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicCitationCharLocation of(Object raw) {
        return raw == null ? null : new AnthropicCitationCharLocation(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "char_location") && raw != null;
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
     * @return JSON field {@code document_index}, {@code null} (a list or map: empty) when absent
     */
    public Long documentIndex() {
        return get("document_index", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code document_title}, {@code null} (a list or map: empty) when absent
     */
    public String documentTitle() {
        return get("document_title", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code end_char_index}, {@code null} (a list or map: empty) when absent
     */
    public Long endCharIndex() {
        return get("end_char_index", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code file_id}, {@code null} (a list or map: empty) when absent
     */
    public String fileId() {
        return get("file_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code start_char_index}, {@code null} (a list or map: empty) when absent
     */
    public Long startCharIndex() {
        return get("start_char_index", Json::integer);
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
            json.put("type", "char_location");
        }

        /** Sets {@code cited_text}.  */
        public Builder citedText(String value) {
            Json.put(json, "cited_text", value);
            return this;
        }

        /** Sets {@code document_index}.  */
        public Builder documentIndex(Long value) {
            Json.put(json, "document_index", value);
            return this;
        }

        /** Sets {@code document_index}.  */
        public Builder documentIndex(long value) {
            Json.put(json, "document_index", value);
            return this;
        }

        /** Sets {@code document_title}.  */
        public Builder documentTitle(String value) {
            Json.put(json, "document_title", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code document_title}. */
        public Builder documentTitleNull() {
            json.put("document_title", JSONObject.NULL);
            return this;
        }

        /** Sets {@code end_char_index}.  */
        public Builder endCharIndex(Long value) {
            Json.put(json, "end_char_index", value);
            return this;
        }

        /** Sets {@code end_char_index}.  */
        public Builder endCharIndex(long value) {
            Json.put(json, "end_char_index", value);
            return this;
        }

        /** Sets {@code file_id}.  */
        public Builder fileId(String value) {
            Json.put(json, "file_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code file_id}. */
        public Builder fileIdNull() {
            json.put("file_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code start_char_index}.  */
        public Builder startCharIndex(Long value) {
            Json.put(json, "start_char_index", value);
            return this;
        }

        /** Sets {@code start_char_index}.  */
        public Builder startCharIndex(long value) {
            Json.put(json, "start_char_index", value);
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

        public AnthropicCitationCharLocation build() {

            Json.require(json, "cited_text");

            Json.require(json, "document_index");

            Json.require(json, "document_title");

            Json.require(json, "end_char_index");

            Json.require(json, "file_id");

            Json.require(json, "start_char_index");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

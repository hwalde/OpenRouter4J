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
public final class AnthropicCitationPageLocation extends JsonValue {

    private AnthropicCitationPageLocation(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicCitationPageLocation of(Object raw) {
        return raw == null ? null : new AnthropicCitationPageLocation(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "page_location") && raw != null;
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
     * @return JSON field {@code end_page_number}, {@code null} (a list or map: empty) when absent
     */
    public Long endPageNumber() {
        return get("end_page_number", Json::integer);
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
     * @return JSON field {@code start_page_number}, {@code null} (a list or map: empty) when absent
     */
    public Long startPageNumber() {
        return get("start_page_number", Json::integer);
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
            json.put("type", "page_location");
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

        /** Sets {@code end_page_number}.  */
        public Builder endPageNumber(Long value) {
            Json.put(json, "end_page_number", value);
            return this;
        }

        /** Sets {@code end_page_number}.  */
        public Builder endPageNumber(long value) {
            Json.put(json, "end_page_number", value);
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

        /** Sets {@code start_page_number}.  */
        public Builder startPageNumber(Long value) {
            Json.put(json, "start_page_number", value);
            return this;
        }

        /** Sets {@code start_page_number}.  */
        public Builder startPageNumber(long value) {
            Json.put(json, "start_page_number", value);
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

        public AnthropicCitationPageLocation build() {

            Json.require(json, "cited_text");

            Json.require(json, "document_index");

            Json.require(json, "document_title");

            Json.require(json, "end_page_number");

            Json.require(json, "file_id");

            Json.require(json, "start_page_number");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

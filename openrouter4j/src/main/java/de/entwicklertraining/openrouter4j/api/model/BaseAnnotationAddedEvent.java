package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Event emitted when a text annotation is added to output
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class BaseAnnotationAddedEvent extends JsonValue {

    private BaseAnnotationAddedEvent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BaseAnnotationAddedEvent of(Object raw) {
        return raw == null ? null : new BaseAnnotationAddedEvent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "response.output_text.annotation.added") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code annotation}, {@code null} (a list or map: empty) when absent
     */
    public OpenAIResponsesAnnotation annotation() {
        return get("annotation", OpenAIResponsesAnnotation::of);
    }

    /**
     *
     *
     * @return JSON field {@code annotation_index}, {@code null} (a list or map: empty) when absent
     */
    public Long annotationIndex() {
        return get("annotation_index", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code content_index}, {@code null} (a list or map: empty) when absent
     */
    public Long contentIndex() {
        return get("content_index", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code item_id}, {@code null} (a list or map: empty) when absent
     */
    public String itemId() {
        return get("item_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code output_index}, {@code null} (a list or map: empty) when absent
     */
    public Long outputIndex() {
        return get("output_index", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code sequence_number}, {@code null} (a list or map: empty) when absent
     */
    public Long sequenceNumber() {
        return get("sequence_number", Json::integer);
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
            json.put("type", "response.output_text.annotation.added");
        }

        /** Sets {@code annotation}.  */
        public Builder annotation(OpenAIResponsesAnnotation value) {
            Json.put(json, "annotation", value);
            return this;
        }

        /** Sets {@code annotation}.  */
        public Builder annotation(FileCitation value) {
            Json.put(json, "annotation", OpenAIResponsesAnnotation.of(value));
            return this;
        }

        /** Sets {@code annotation}.  */
        public Builder annotation(URLCitation value) {
            Json.put(json, "annotation", OpenAIResponsesAnnotation.of(value));
            return this;
        }

        /** Sets {@code annotation}.  */
        public Builder annotation(FilePath value) {
            Json.put(json, "annotation", OpenAIResponsesAnnotation.of(value));
            return this;
        }

        /** Sets {@code annotation_index}.  */
        public Builder annotationIndex(Long value) {
            Json.put(json, "annotation_index", value);
            return this;
        }

        /** Sets {@code annotation_index}.  */
        public Builder annotationIndex(long value) {
            Json.put(json, "annotation_index", value);
            return this;
        }

        /** Sets {@code content_index}.  */
        public Builder contentIndex(Long value) {
            Json.put(json, "content_index", value);
            return this;
        }

        /** Sets {@code content_index}.  */
        public Builder contentIndex(long value) {
            Json.put(json, "content_index", value);
            return this;
        }

        /** Sets {@code item_id}.  */
        public Builder itemId(String value) {
            Json.put(json, "item_id", value);
            return this;
        }

        /** Sets {@code output_index}.  */
        public Builder outputIndex(Long value) {
            Json.put(json, "output_index", value);
            return this;
        }

        /** Sets {@code output_index}.  */
        public Builder outputIndex(long value) {
            Json.put(json, "output_index", value);
            return this;
        }

        /** Sets {@code sequence_number}.  */
        public Builder sequenceNumber(Long value) {
            Json.put(json, "sequence_number", value);
            return this;
        }

        /** Sets {@code sequence_number}.  */
        public Builder sequenceNumber(long value) {
            Json.put(json, "sequence_number", value);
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

        public BaseAnnotationAddedEvent build() {

            Json.require(json, "annotation");

            Json.require(json, "annotation_index");

            Json.require(json, "content_index");

            Json.require(json, "item_id");

            Json.require(json, "output_index");

            Json.require(json, "sequence_number");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

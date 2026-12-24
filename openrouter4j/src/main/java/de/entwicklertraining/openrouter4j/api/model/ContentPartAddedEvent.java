package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Event emitted when a new content part is added to an output item
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ContentPartAddedEvent extends JsonValue {

    private ContentPartAddedEvent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ContentPartAddedEvent of(Object raw) {
        return raw == null ? null : new ContentPartAddedEvent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "response.content_part.added") && raw != null;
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
     * @return JSON field {@code part}, {@code null} (a list or map: empty) when absent
     */
    public ContentPartAddedEventPart part() {
        return get("part", ContentPartAddedEventPart::of);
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
            json.put("type", "response.content_part.added");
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

        /** Sets {@code part}.  */
        public Builder part(ContentPartAddedEventPart value) {
            Json.put(json, "part", value);
            return this;
        }

        /** Sets {@code part}.  */
        public Builder part(ResponseOutputText value) {
            Json.put(json, "part", ContentPartAddedEventPart.of(value));
            return this;
        }

        /** Sets {@code part}.  */
        public Builder part(ReasoningTextContent value) {
            Json.put(json, "part", ContentPartAddedEventPart.of(value));
            return this;
        }

        /** Sets {@code part}.  */
        public Builder part(OpenAIResponsesRefusalContent value) {
            Json.put(json, "part", ContentPartAddedEventPart.of(value));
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

        public ContentPartAddedEvent build() {

            Json.require(json, "content_index");

            Json.require(json, "item_id");

            Json.require(json, "output_index");

            Json.require(json, "part");

            Json.require(json, "sequence_number");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

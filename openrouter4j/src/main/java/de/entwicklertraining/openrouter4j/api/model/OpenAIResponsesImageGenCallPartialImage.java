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
public final class OpenAIResponsesImageGenCallPartialImage extends JsonValue {

    private OpenAIResponsesImageGenCallPartialImage(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OpenAIResponsesImageGenCallPartialImage of(Object raw) {
        return raw == null ? null : new OpenAIResponsesImageGenCallPartialImage(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "response.image_generation_call.partial_image") && raw != null;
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
     * @return JSON field {@code partial_image_b64}, {@code null} (a list or map: empty) when absent
     */
    public String partialImageB64() {
        return get("partial_image_b64", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code partial_image_index}, {@code null} (a list or map: empty) when absent
     */
    public Long partialImageIndex() {
        return get("partial_image_index", Json::integer);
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
            json.put("type", "response.image_generation_call.partial_image");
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

        /** Sets {@code partial_image_b64}.  */
        public Builder partialImageB64(String value) {
            Json.put(json, "partial_image_b64", value);
            return this;
        }

        /** Sets {@code partial_image_index}.  */
        public Builder partialImageIndex(Long value) {
            Json.put(json, "partial_image_index", value);
            return this;
        }

        /** Sets {@code partial_image_index}.  */
        public Builder partialImageIndex(long value) {
            Json.put(json, "partial_image_index", value);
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

        public OpenAIResponsesImageGenCallPartialImage build() {

            Json.require(json, "item_id");

            Json.require(json, "output_index");

            Json.require(json, "partial_image_b64");

            Json.require(json, "partial_image_index");

            Json.require(json, "sequence_number");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

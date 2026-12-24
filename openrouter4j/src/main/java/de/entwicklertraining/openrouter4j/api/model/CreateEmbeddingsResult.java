package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Embeddings response containing embedding vectors
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateEmbeddingsResult extends JsonValue {

    private CreateEmbeddingsResult(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CreateEmbeddingsResult of(Object raw) {
        return raw == null ? null : new CreateEmbeddingsResult(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "object", "list") && raw != null;
    }

    /**
     * List of embedding objects
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<CreateEmbeddingsResultDataItem> data() {
        return getList("data", Json.list(CreateEmbeddingsResultDataItem::of));
    }

    /**
     * Unique identifier for the embeddings response
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * The model used for embeddings
     *
     * @return JSON field {@code model}, {@code null} (a list or map: empty) when absent
     */
    public String model() {
        return get("model", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code object}, {@code null} (a list or map: empty) when absent
     */
    public String object() {
        return get("object", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code usage}, {@code null} (a list or map: empty) when absent
     */
    public CreateEmbeddingsResultUsage usage() {
        return get("usage", CreateEmbeddingsResultUsage::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("object", "list");
        }

        /** Sets {@code data}. List of embedding objects */
        public Builder data(List<CreateEmbeddingsResultDataItem> value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}. List of embedding objects */
        public Builder data(CreateEmbeddingsResultDataItem... values) {
            Json.put(json, "data", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code data}. List of embedding objects */
        public Builder addData(CreateEmbeddingsResultDataItem value) {
            Json.add(json, "data", value);
            return this;
        }

        /** Adds one entry to {@code data}. List of embedding objects */
        public Builder addData(UnaryOperator<CreateEmbeddingsResultDataItem.Builder> spec) {
            Json.add(json, "data", spec.apply(CreateEmbeddingsResultDataItem.builder()).build());
            return this;
        }

        /** Sets {@code id}. Unique identifier for the embeddings response */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code model}. The model used for embeddings */
        public Builder model(String value) {
            Json.put(json, "model", value);
            return this;
        }

        /** Sets {@code object}.  */
        public Builder object(String value) {
            Json.put(json, "object", value);
            return this;
        }

        /** Sets {@code usage}.  */
        public Builder usage(CreateEmbeddingsResultUsage value) {
            Json.put(json, "usage", value);
            return this;
        }

        /** Sets {@code usage}.  */
        public Builder usage(UnaryOperator<CreateEmbeddingsResultUsage.Builder> spec) {
            Json.put(json, "usage", spec.apply(CreateEmbeddingsResultUsage.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public CreateEmbeddingsResult build() {

            Json.require(json, "data");

            Json.require(json, "model");

            Json.require(json, "object");

            return of(Json.copy(json));
        }
    }
}

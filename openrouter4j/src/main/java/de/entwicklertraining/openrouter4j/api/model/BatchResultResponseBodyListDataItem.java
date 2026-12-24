package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A single embedding object
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class BatchResultResponseBodyListDataItem extends JsonValue {

    private BatchResultResponseBodyListDataItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchResultResponseBodyListDataItem of(Object raw) {
        return raw == null ? null : new BatchResultResponseBodyListDataItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "object", "embedding") && raw != null;
    }

    /**
     * Index of the source document when `input` was a list of documents (contextual embeddings). Absent otherwise.
     *
     * @return JSON field {@code document_index}, {@code null} (a list or map: empty) when absent
     */
    public Long documentIndex() {
        return get("document_index", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code embedding}, {@code null} (a list or map: empty) when absent
     */
    public BatchResultResponseBodyListDataItemEmbedding embedding() {
        return get("embedding", BatchResultResponseBodyListDataItemEmbedding::of);
    }

    /**
     * Index of the embedding in the input list
     *
     * @return JSON field {@code index}, {@code null} (a list or map: empty) when absent
     */
    public Long index() {
        return get("index", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code object}, {@code null} (a list or map: empty) when absent
     */
    public String object() {
        return get("object", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("object", "embedding");
        }

        /** Sets {@code document_index}. Index of the source document when `input` was a list of documents (contextual embeddings). Absent otherwise. */
        public Builder documentIndex(Long value) {
            Json.put(json, "document_index", value);
            return this;
        }

        /** Sets {@code document_index}. Index of the source document when `input` was a list of documents (contextual embeddings). Absent otherwise. */
        public Builder documentIndex(long value) {
            Json.put(json, "document_index", value);
            return this;
        }

        /** Sets {@code embedding}.  */
        public Builder embedding(BatchResultResponseBodyListDataItemEmbedding value) {
            Json.put(json, "embedding", value);
            return this;
        }

        /** Sets {@code embedding}.  */
        public Builder embedding(List<Double> value) {
            Json.put(json, "embedding", BatchResultResponseBodyListDataItemEmbedding.ofListDouble(value));
            return this;
        }

        /** Sets {@code embedding}.  */
        public Builder embedding(Double... values) {
            Json.put(json, "embedding", BatchResultResponseBodyListDataItemEmbedding.ofListDouble(java.util.Arrays.asList(values)));
            return this;
        }

        /** Sets {@code embedding}.  */
        public Builder embedding(String value) {
            Json.put(json, "embedding", BatchResultResponseBodyListDataItemEmbedding.of(value));
            return this;
        }

        /** Sets {@code index}. Index of the embedding in the input list */
        public Builder index(Long value) {
            Json.put(json, "index", value);
            return this;
        }

        /** Sets {@code index}. Index of the embedding in the input list */
        public Builder index(long value) {
            Json.put(json, "index", value);
            return this;
        }

        /** Sets {@code object}.  */
        public Builder object(String value) {
            Json.put(json, "object", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BatchResultResponseBodyListDataItem build() {

            Json.require(json, "embedding");

            Json.require(json, "object");

            return of(Json.copy(json));
        }
    }
}

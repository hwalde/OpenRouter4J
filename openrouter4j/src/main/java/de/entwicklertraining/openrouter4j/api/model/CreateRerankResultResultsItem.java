package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A single rerank result
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateRerankResultResultsItem extends JsonValue {

    private CreateRerankResultResultsItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CreateRerankResultResultsItem of(Object raw) {
        return raw == null ? null : new CreateRerankResultResultsItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "document") && Json.has(raw, "index") && Json.has(raw, "relevance_score") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code document}, {@code null} (a list or map: empty) when absent
     */
    public CreateRerankResultResultsItemDocument document() {
        return get("document", CreateRerankResultResultsItemDocument::of);
    }

    /**
     * Index of the document in the original input list
     *
     * @return JSON field {@code index}, {@code null} (a list or map: empty) when absent
     */
    public Long index() {
        return get("index", Json::integer);
    }

    /**
     * Relevance score of the document to the query
     *
     * @return JSON field {@code relevance_score}, {@code null} (a list or map: empty) when absent
     */
    public Double relevanceScore() {
        return get("relevance_score", Json::number);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code document}.  */
        public Builder document(CreateRerankResultResultsItemDocument value) {
            Json.put(json, "document", value);
            return this;
        }

        /** Sets {@code document}.  */
        public Builder document(UnaryOperator<CreateRerankResultResultsItemDocument.Builder> spec) {
            Json.put(json, "document", spec.apply(CreateRerankResultResultsItemDocument.builder()).build());
            return this;
        }

        /** Sets {@code index}. Index of the document in the original input list */
        public Builder index(Long value) {
            Json.put(json, "index", value);
            return this;
        }

        /** Sets {@code index}. Index of the document in the original input list */
        public Builder index(long value) {
            Json.put(json, "index", value);
            return this;
        }

        /** Sets {@code relevance_score}. Relevance score of the document to the query */
        public Builder relevanceScore(Double value) {
            Json.put(json, "relevance_score", value);
            return this;
        }

        /** Sets {@code relevance_score}. Relevance score of the document to the query */
        public Builder relevanceScore(double value) {
            Json.put(json, "relevance_score", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public CreateRerankResultResultsItem build() {

            Json.require(json, "document");

            Json.require(json, "index");

            Json.require(json, "relevance_score");

            return of(Json.copy(json));
        }
    }
}

package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Rerank response containing ranked results
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateRerankResult extends JsonValue {

    private CreateRerankResult(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CreateRerankResult of(Object raw) {
        return raw == null ? null : new CreateRerankResult(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "model") && Json.has(raw, "results") && raw != null;
    }

    /**
     * Unique identifier for the rerank response (ORID format)
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * The model used for reranking
     *
     * @return JSON field {@code model}, {@code null} (a list or map: empty) when absent
     */
    public String model() {
        return get("model", Json::string);
    }

    /**
     * The provider that served the rerank request
     *
     * @return JSON field {@code provider}, {@code null} (a list or map: empty) when absent
     */
    public String provider() {
        return get("provider", Json::string);
    }

    /**
     * List of rerank results sorted by relevance
     *
     * @return JSON field {@code results}, {@code null} (a list or map: empty) when absent
     */
    public List<CreateRerankResultResultsItem> results() {
        return getList("results", Json.list(CreateRerankResultResultsItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code usage}, {@code null} (a list or map: empty) when absent
     */
    public CreateRerankResultUsage usage() {
        return get("usage", CreateRerankResultUsage::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code id}. Unique identifier for the rerank response (ORID format) */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code model}. The model used for reranking */
        public Builder model(String value) {
            Json.put(json, "model", value);
            return this;
        }

        /** Sets {@code provider}. The provider that served the rerank request */
        public Builder provider(String value) {
            Json.put(json, "provider", value);
            return this;
        }

        /** Sets {@code results}. List of rerank results sorted by relevance */
        public Builder results(List<CreateRerankResultResultsItem> value) {
            Json.put(json, "results", value);
            return this;
        }

        /** Sets {@code results}. List of rerank results sorted by relevance */
        public Builder results(CreateRerankResultResultsItem... values) {
            Json.put(json, "results", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code results}. List of rerank results sorted by relevance */
        public Builder addResult(CreateRerankResultResultsItem value) {
            Json.add(json, "results", value);
            return this;
        }

        /** Adds one entry to {@code results}. List of rerank results sorted by relevance */
        public Builder addResult(UnaryOperator<CreateRerankResultResultsItem.Builder> spec) {
            Json.add(json, "results", spec.apply(CreateRerankResultResultsItem.builder()).build());
            return this;
        }

        /** Sets {@code usage}.  */
        public Builder usage(CreateRerankResultUsage value) {
            Json.put(json, "usage", value);
            return this;
        }

        /** Sets {@code usage}.  */
        public Builder usage(UnaryOperator<CreateRerankResultUsage.Builder> spec) {
            Json.put(json, "usage", spec.apply(CreateRerankResultUsage.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public CreateRerankResult build() {

            Json.require(json, "model");

            Json.require(json, "results");

            return of(Json.copy(json));
        }
    }
}

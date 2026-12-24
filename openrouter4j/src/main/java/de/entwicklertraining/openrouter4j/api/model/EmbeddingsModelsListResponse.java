package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * List of embeddings models available through the embeddings API
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class EmbeddingsModelsListResponse extends JsonValue {

    private EmbeddingsModelsListResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static EmbeddingsModelsListResponse of(Object raw) {
        return raw == null ? null : new EmbeddingsModelsListResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "data") && Json.has(raw, "links") && Json.has(raw, "total_count") && raw != null;
    }

    /**
     * List of embeddings models
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<EmbeddingsModel> data() {
        return getList("data", Json.list(EmbeddingsModel::of));
    }

    /**
     *
     *
     * @return JSON field {@code links}, {@code null} (a list or map: empty) when absent
     */
    public ModelsListResponseLinks links() {
        return get("links", ModelsListResponseLinks::of);
    }

    /**
     * Total number of models matching the query
     *
     * @return JSON field {@code total_count}, {@code null} (a list or map: empty) when absent
     */
    public Long totalCount() {
        return get("total_count", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code data}. List of embeddings models */
        public Builder data(List<EmbeddingsModel> value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}. List of embeddings models */
        public Builder data(EmbeddingsModel... values) {
            Json.put(json, "data", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code data}. List of embeddings models */
        public Builder addData(EmbeddingsModel value) {
            Json.add(json, "data", value);
            return this;
        }

        /** Adds one entry to {@code data}. List of embeddings models */
        public Builder addData(UnaryOperator<EmbeddingsModel.Builder> spec) {
            Json.add(json, "data", spec.apply(EmbeddingsModel.builder()).build());
            return this;
        }

        /** Sets {@code links}.  */
        public Builder links(ModelsListResponseLinks value) {
            Json.put(json, "links", value);
            return this;
        }

        /** Sets {@code links}.  */
        public Builder links(UnaryOperator<ModelsListResponseLinks.Builder> spec) {
            Json.put(json, "links", spec.apply(ModelsListResponseLinks.builder()).build());
            return this;
        }

        /** Sets {@code total_count}. Total number of models matching the query */
        public Builder totalCount(Long value) {
            Json.put(json, "total_count", value);
            return this;
        }

        /** Sets {@code total_count}. Total number of models matching the query */
        public Builder totalCount(long value) {
            Json.put(json, "total_count", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public EmbeddingsModelsListResponse build() {

            Json.require(json, "data");

            Json.require(json, "links");

            Json.require(json, "total_count");

            return of(Json.copy(json));
        }
    }
}

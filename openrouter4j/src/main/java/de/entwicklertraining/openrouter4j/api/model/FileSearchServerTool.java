package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * File search tool configuration. `vector_store_ids` names OpenAI vector stores, so it requires BYOK (your own OpenAI key); requests on OpenRouter credits get a 400.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class FileSearchServerTool extends JsonValue {

    private FileSearchServerTool(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static FileSearchServerTool of(Object raw) {
        return raw == null ? null : new FileSearchServerTool(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "file_search") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code filters}, {@code null} (a list or map: empty) when absent
     */
    public FileSearchServerToolFilters filters() {
        return get("filters", FileSearchServerToolFilters::of);
    }

    /**
     *
     *
     * @return JSON field {@code max_num_results}, {@code null} (a list or map: empty) when absent
     */
    public Long maxNumResults() {
        return get("max_num_results", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code ranking_options}, {@code null} (a list or map: empty) when absent
     */
    public FileSearchServerToolRankingOptions rankingOptions() {
        return get("ranking_options", FileSearchServerToolRankingOptions::of);
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code vector_store_ids}, {@code null} (a list or map: empty) when absent
     */
    public List<String> vectorStoreIds() {
        return getList("vector_store_ids", Json.list(Json::string));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "file_search");
        }

        /** Sets {@code filters}.  */
        public Builder filters(FileSearchServerToolFilters value) {
            Json.put(json, "filters", value);
            return this;
        }

        /** Sets {@code filters}.  */
        public Builder filters(FileSearchServerToolFiltersWithKey value) {
            Json.put(json, "filters", FileSearchServerToolFilters.of(value));
            return this;
        }

        /** Sets {@code filters}.  */
        public Builder filters(CompoundFilter value) {
            Json.put(json, "filters", FileSearchServerToolFilters.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code filters}. */
        public Builder filtersNull() {
            json.put("filters", JSONObject.NULL);
            return this;
        }

        /** Sets {@code max_num_results}.  */
        public Builder maxNumResults(Long value) {
            Json.put(json, "max_num_results", value);
            return this;
        }

        /** Sets {@code max_num_results}.  */
        public Builder maxNumResults(long value) {
            Json.put(json, "max_num_results", value);
            return this;
        }

        /** Sets {@code ranking_options}.  */
        public Builder rankingOptions(FileSearchServerToolRankingOptions value) {
            Json.put(json, "ranking_options", value);
            return this;
        }

        /** Sets {@code ranking_options}.  */
        public Builder rankingOptions(UnaryOperator<FileSearchServerToolRankingOptions.Builder> spec) {
            Json.put(json, "ranking_options", spec.apply(FileSearchServerToolRankingOptions.builder()).build());
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets {@code vector_store_ids}.  */
        public Builder vectorStoreIds(List<String> value) {
            Json.put(json, "vector_store_ids", value);
            return this;
        }

        /** Sets {@code vector_store_ids}.  */
        public Builder vectorStoreIds(String... values) {
            Json.put(json, "vector_store_ids", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code vector_store_ids}.  */
        public Builder addVectorStoreId(String value) {
            Json.add(json, "vector_store_ids", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public FileSearchServerTool build() {

            Json.require(json, "type");

            Json.require(json, "vector_store_ids");

            return of(Json.copy(json));
        }
    }
}

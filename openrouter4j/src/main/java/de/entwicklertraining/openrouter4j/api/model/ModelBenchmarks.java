package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Third-party benchmark rankings for this model. Omitted when no benchmark data is available.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ModelBenchmarks extends JsonValue {

    private ModelBenchmarks(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ModelBenchmarks of(Object raw) {
        return raw == null ? null : new ModelBenchmarks(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "design_arena") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code artificial_analysis}, {@code null} (a list or map: empty) when absent
     */
    public AABenchmarkEntry artificialAnalysis() {
        return get("artificial_analysis", AABenchmarkEntry::of);
    }

    /**
     * Design Arena ELO rankings across arena+category pairs.
     *
     * @return JSON field {@code design_arena}, {@code null} (a list or map: empty) when absent
     */
    public List<DABenchmarkEntry> designArena() {
        return getList("design_arena", Json.list(DABenchmarkEntry::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code artificial_analysis}.  */
        public Builder artificialAnalysis(AABenchmarkEntry value) {
            Json.put(json, "artificial_analysis", value);
            return this;
        }

        /** Sets {@code artificial_analysis}.  */
        public Builder artificialAnalysis(UnaryOperator<AABenchmarkEntry.Builder> spec) {
            Json.put(json, "artificial_analysis", spec.apply(AABenchmarkEntry.builder()).build());
            return this;
        }

        /** Sets {@code design_arena}. Design Arena ELO rankings across arena+category pairs. */
        public Builder designArena(List<DABenchmarkEntry> value) {
            Json.put(json, "design_arena", value);
            return this;
        }

        /** Sets {@code design_arena}. Design Arena ELO rankings across arena+category pairs. */
        public Builder designArena(DABenchmarkEntry... values) {
            Json.put(json, "design_arena", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code design_arena}. Design Arena ELO rankings across arena+category pairs. */
        public Builder addDesignArena(DABenchmarkEntry value) {
            Json.add(json, "design_arena", value);
            return this;
        }

        /** Adds one entry to {@code design_arena}. Design Arena ELO rankings across arena+category pairs. */
        public Builder addDesignArena(UnaryOperator<DABenchmarkEntry.Builder> spec) {
            Json.add(json, "design_arena", spec.apply(DABenchmarkEntry.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ModelBenchmarks build() {

            Json.require(json, "design_arena");

            return of(Json.copy(json));
        }
    }
}

package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Structured analysis produced by the fusion analyst model.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class FusionAnalysisResult extends JsonValue {

    private FusionAnalysisResult(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static FusionAnalysisResult of(Object raw) {
        return raw == null ? null : new FusionAnalysisResult(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "blind_spots") && Json.has(raw, "consensus") && Json.has(raw, "contradictions") && Json.has(raw, "partial_coverage") && Json.has(raw, "unique_insights") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code blind_spots}, {@code null} (a list or map: empty) when absent
     */
    public List<String> blindSpots() {
        return getList("blind_spots", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code consensus}, {@code null} (a list or map: empty) when absent
     */
    public List<String> consensus() {
        return getList("consensus", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code contradictions}, {@code null} (a list or map: empty) when absent
     */
    public List<FusionAnalysisResultContradictionsItem> contradictions() {
        return getList("contradictions", Json.list(FusionAnalysisResultContradictionsItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code partial_coverage}, {@code null} (a list or map: empty) when absent
     */
    public List<FusionAnalysisResultPartialCoverageItem> partialCoverage() {
        return getList("partial_coverage", Json.list(FusionAnalysisResultPartialCoverageItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code unique_insights}, {@code null} (a list or map: empty) when absent
     */
    public List<FusionAnalysisResultUniqueInsightsItem> uniqueInsights() {
        return getList("unique_insights", Json.list(FusionAnalysisResultUniqueInsightsItem::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code blind_spots}.  */
        public Builder blindSpots(List<String> value) {
            Json.put(json, "blind_spots", value);
            return this;
        }

        /** Sets {@code blind_spots}.  */
        public Builder blindSpots(String... values) {
            Json.put(json, "blind_spots", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code blind_spots}.  */
        public Builder addBlindSpot(String value) {
            Json.add(json, "blind_spots", value);
            return this;
        }

        /** Sets {@code consensus}.  */
        public Builder consensus(List<String> value) {
            Json.put(json, "consensus", value);
            return this;
        }

        /** Sets {@code consensus}.  */
        public Builder consensus(String... values) {
            Json.put(json, "consensus", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code consensus}.  */
        public Builder addConsensu(String value) {
            Json.add(json, "consensus", value);
            return this;
        }

        /** Sets {@code contradictions}.  */
        public Builder contradictions(List<FusionAnalysisResultContradictionsItem> value) {
            Json.put(json, "contradictions", value);
            return this;
        }

        /** Sets {@code contradictions}.  */
        public Builder contradictions(FusionAnalysisResultContradictionsItem... values) {
            Json.put(json, "contradictions", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code contradictions}.  */
        public Builder addContradiction(FusionAnalysisResultContradictionsItem value) {
            Json.add(json, "contradictions", value);
            return this;
        }

        /** Adds one entry to {@code contradictions}.  */
        public Builder addContradiction(UnaryOperator<FusionAnalysisResultContradictionsItem.Builder> spec) {
            Json.add(json, "contradictions", spec.apply(FusionAnalysisResultContradictionsItem.builder()).build());
            return this;
        }

        /** Sets {@code partial_coverage}.  */
        public Builder partialCoverage(List<FusionAnalysisResultPartialCoverageItem> value) {
            Json.put(json, "partial_coverage", value);
            return this;
        }

        /** Sets {@code partial_coverage}.  */
        public Builder partialCoverage(FusionAnalysisResultPartialCoverageItem... values) {
            Json.put(json, "partial_coverage", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code partial_coverage}.  */
        public Builder addPartialCoverage(FusionAnalysisResultPartialCoverageItem value) {
            Json.add(json, "partial_coverage", value);
            return this;
        }

        /** Adds one entry to {@code partial_coverage}.  */
        public Builder addPartialCoverage(UnaryOperator<FusionAnalysisResultPartialCoverageItem.Builder> spec) {
            Json.add(json, "partial_coverage", spec.apply(FusionAnalysisResultPartialCoverageItem.builder()).build());
            return this;
        }

        /** Sets {@code unique_insights}.  */
        public Builder uniqueInsights(List<FusionAnalysisResultUniqueInsightsItem> value) {
            Json.put(json, "unique_insights", value);
            return this;
        }

        /** Sets {@code unique_insights}.  */
        public Builder uniqueInsights(FusionAnalysisResultUniqueInsightsItem... values) {
            Json.put(json, "unique_insights", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code unique_insights}.  */
        public Builder addUniqueInsight(FusionAnalysisResultUniqueInsightsItem value) {
            Json.add(json, "unique_insights", value);
            return this;
        }

        /** Adds one entry to {@code unique_insights}.  */
        public Builder addUniqueInsight(UnaryOperator<FusionAnalysisResultUniqueInsightsItem.Builder> spec) {
            Json.add(json, "unique_insights", spec.apply(FusionAnalysisResultUniqueInsightsItem.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public FusionAnalysisResult build() {

            Json.require(json, "blind_spots");

            Json.require(json, "consensus");

            Json.require(json, "contradictions");

            Json.require(json, "partial_coverage");

            Json.require(json, "unique_insights");

            return of(Json.copy(json));
        }
    }
}

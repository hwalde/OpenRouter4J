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
public final class UnifiedBenchmarksDAItem extends JsonValue {

    private UnifiedBenchmarksDAItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static UnifiedBenchmarksDAItem of(Object raw) {
        return raw == null ? null : new UnifiedBenchmarksDAItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "source", "design-arena") && raw != null;
    }

    /**
     * Arena this ranking belongs to.
     *
     * @return JSON field {@code arena}, {@code null} (a list or map: empty) when absent
     */
    public String arena() {
        return get("arena", Json::string);
    }

    /**
     * Average generation time in milliseconds.
     *
     * @return JSON field {@code avg_generation_time_ms}, {@code null} (a list or map: empty) when absent
     */
    public Double avgGenerationTimeMs() {
        return get("avg_generation_time_ms", Json::number);
    }

    /**
     * Category within the arena.
     *
     * @return JSON field {@code category}, {@code null} (a list or map: empty) when absent
     */
    public String category() {
        return get("category", Json::string);
    }

    /**
     * Human-readable model name from Design Arena.
     *
     * @return JSON field {@code display_name}, {@code null} (a list or map: empty) when absent
     */
    public String displayName() {
        return get("display_name", Json::string);
    }

    /**
     * ELO rating from head-to-head arena battles.
     *
     * @return JSON field {@code elo}, {@code null} (a list or map: empty) when absent
     */
    public Double elo() {
        return get("elo", Json::number);
    }

    /**
     * Stable OpenRouter model identifier when mapped; otherwise the upstream Design Arena model id.
     *
     * @return JSON field {@code model_permaslug}, {@code null} (a list or map: empty) when absent
     */
    public String modelPermaslug() {
        return get("model_permaslug", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code pricing}, {@code null} (a list or map: empty) when absent
     */
    public UnifiedBenchmarkPricing pricing() {
        return get("pricing", UnifiedBenchmarkPricing::of);
    }

    /**
     * Benchmark source discriminator.
     *
     * @return JSON field {@code source}, {@code null} (a list or map: empty) when absent
     */
    public String source() {
        return get("source", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code tournament_stats}, {@code null} (a list or map: empty) when absent
     */
    public UnifiedBenchmarksDAItemTournamentStats tournamentStats() {
        return get("tournament_stats", UnifiedBenchmarksDAItemTournamentStats::of);
    }

    /**
     * Win rate as a percentage (0–100).
     *
     * @return JSON field {@code win_rate}, {@code null} (a list or map: empty) when absent
     */
    public Double winRate() {
        return get("win_rate", Json::number);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("source", "design-arena");
        }

        /** Sets {@code arena}. Arena this ranking belongs to. */
        public Builder arena(String value) {
            Json.put(json, "arena", value);
            return this;
        }

        /** Sets {@code avg_generation_time_ms}. Average generation time in milliseconds. */
        public Builder avgGenerationTimeMs(Double value) {
            Json.put(json, "avg_generation_time_ms", value);
            return this;
        }

        /** Sets {@code avg_generation_time_ms}. Average generation time in milliseconds. */
        public Builder avgGenerationTimeMs(double value) {
            Json.put(json, "avg_generation_time_ms", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code avg_generation_time_ms}. */
        public Builder avgGenerationTimeMsNull() {
            json.put("avg_generation_time_ms", JSONObject.NULL);
            return this;
        }

        /** Sets {@code category}. Category within the arena. */
        public Builder category(String value) {
            Json.put(json, "category", value);
            return this;
        }

        /** Sets {@code display_name}. Human-readable model name from Design Arena. */
        public Builder displayName(String value) {
            Json.put(json, "display_name", value);
            return this;
        }

        /** Sets {@code elo}. ELO rating from head-to-head arena battles. */
        public Builder elo(Double value) {
            Json.put(json, "elo", value);
            return this;
        }

        /** Sets {@code elo}. ELO rating from head-to-head arena battles. */
        public Builder elo(double value) {
            Json.put(json, "elo", value);
            return this;
        }

        /** Sets {@code model_permaslug}. Stable OpenRouter model identifier when mapped; otherwise the upstream Design Arena model id. */
        public Builder modelPermaslug(String value) {
            Json.put(json, "model_permaslug", value);
            return this;
        }

        /** Sets {@code pricing}.  */
        public Builder pricing(UnifiedBenchmarkPricing value) {
            Json.put(json, "pricing", value);
            return this;
        }

        /** Sets {@code pricing}.  */
        public Builder pricing(UnaryOperator<UnifiedBenchmarkPricing.Builder> spec) {
            Json.put(json, "pricing", spec.apply(UnifiedBenchmarkPricing.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code pricing}. */
        public Builder pricingNull() {
            json.put("pricing", JSONObject.NULL);
            return this;
        }

        /** Sets {@code source}. Benchmark source discriminator. */
        public Builder source(String value) {
            Json.put(json, "source", value);
            return this;
        }

        /** Sets {@code tournament_stats}.  */
        public Builder tournamentStats(UnifiedBenchmarksDAItemTournamentStats value) {
            Json.put(json, "tournament_stats", value);
            return this;
        }

        /** Sets {@code tournament_stats}.  */
        public Builder tournamentStats(UnaryOperator<UnifiedBenchmarksDAItemTournamentStats.Builder> spec) {
            Json.put(json, "tournament_stats", spec.apply(UnifiedBenchmarksDAItemTournamentStats.builder()).build());
            return this;
        }

        /** Sets {@code win_rate}. Win rate as a percentage (0–100). */
        public Builder winRate(Double value) {
            Json.put(json, "win_rate", value);
            return this;
        }

        /** Sets {@code win_rate}. Win rate as a percentage (0–100). */
        public Builder winRate(double value) {
            Json.put(json, "win_rate", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public UnifiedBenchmarksDAItem build() {

            Json.require(json, "arena");

            Json.require(json, "avg_generation_time_ms");

            Json.require(json, "category");

            Json.require(json, "display_name");

            Json.require(json, "elo");

            Json.require(json, "model_permaslug");

            Json.require(json, "pricing");

            Json.require(json, "source");

            Json.require(json, "tournament_stats");

            Json.require(json, "win_rate");

            return of(Json.copy(json));
        }
    }
}

package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A single Design Arena benchmark entry for a specific arena+category
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DABenchmarkEntry extends JsonValue {

    private DABenchmarkEntry(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DABenchmarkEntry of(Object raw) {
        return raw == null ? null : new DABenchmarkEntry(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "arena") && Json.has(raw, "category") && Json.has(raw, "elo") && Json.has(raw, "rank") && Json.has(raw, "win_rate") && raw != null;
    }

    /**
     * Arena type (e.g. models, builders, agents)
     *
     * @return JSON field {@code arena}, {@code null} (a list or map: empty) when absent
     */
    public String arena() {
        return get("arena", Json::string);
    }

    /**
     * Category within the arena (e.g. website, gamedev, uicomponent)
     *
     * @return JSON field {@code category}, {@code null} (a list or map: empty) when absent
     */
    public String category() {
        return get("category", Json::string);
    }

    /**
     * ELO rating from head-to-head arena battles
     *
     * @return JSON field {@code elo}, {@code null} (a list or map: empty) when absent
     */
    public Double elo() {
        return get("elo", Json::number);
    }

    /**
     * Rank position within this arena+category among models available on OpenRouter (1 = highest ELO)
     *
     * @return JSON field {@code rank}, {@code null} (a list or map: empty) when absent
     */
    public Long rank() {
        return get("rank", Json::integer);
    }

    /**
     * Win rate percentage in arena battles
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
        }

        /** Sets {@code arena}. Arena type (e.g. models, builders, agents) */
        public Builder arena(String value) {
            Json.put(json, "arena", value);
            return this;
        }

        /** Sets {@code category}. Category within the arena (e.g. website, gamedev, uicomponent) */
        public Builder category(String value) {
            Json.put(json, "category", value);
            return this;
        }

        /** Sets {@code elo}. ELO rating from head-to-head arena battles */
        public Builder elo(Double value) {
            Json.put(json, "elo", value);
            return this;
        }

        /** Sets {@code elo}. ELO rating from head-to-head arena battles */
        public Builder elo(double value) {
            Json.put(json, "elo", value);
            return this;
        }

        /** Sets {@code rank}. Rank position within this arena+category among models available on OpenRouter (1 = highest ELO) */
        public Builder rank(Long value) {
            Json.put(json, "rank", value);
            return this;
        }

        /** Sets {@code rank}. Rank position within this arena+category among models available on OpenRouter (1 = highest ELO) */
        public Builder rank(long value) {
            Json.put(json, "rank", value);
            return this;
        }

        /** Sets {@code win_rate}. Win rate percentage in arena battles */
        public Builder winRate(Double value) {
            Json.put(json, "win_rate", value);
            return this;
        }

        /** Sets {@code win_rate}. Win rate percentage in arena battles */
        public Builder winRate(double value) {
            Json.put(json, "win_rate", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public DABenchmarkEntry build() {

            Json.require(json, "arena");

            Json.require(json, "category");

            Json.require(json, "elo");

            Json.require(json, "rank");

            Json.require(json, "win_rate");

            return of(Json.copy(json));
        }
    }
}

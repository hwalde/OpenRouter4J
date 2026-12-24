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
public final class ParetoRouterPlugin extends JsonValue {

    private ParetoRouterPlugin(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ParetoRouterPlugin of(Object raw) {
        return raw == null ? null : new ParetoRouterPlugin(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "id", "pareto-router") && raw != null;
    }

    /**
     * Set to false to disable the pareto-router plugin for this request. Defaults to true.
     *
     * @return JSON field {@code enabled}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enabled() {
        return get("enabled", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * Maximum input price in USD per million tokens. When set, quality-tier selection (min_coding_score) is bypassed: the router computes the Pareto frontier over the top coding models and routes to the best-scoring frontier model priced at or below this cap, falling back through cheaper frontier models, then non-frontier models. Enforced against the price source given by price_source. Returns 404 when no candidate satisfies the cap.
     *
     * @return JSON field {@code max_price}, {@code null} (a list or map: empty) when absent
     */
    public Double maxPrice() {
        return get("max_price", Json::number);
    }

    /**
     * Selects one of three tiers of coding models with a number between 0 and 1. It is not a threshold on a model score: the tiers are groups of the current shortlist of top coding models. &gt;= 0.66 → high (the strongest group), &gt;= 0.33 → medium (the two strongest groups), &lt; 0.33 → low (the whole shortlist). Omit to use the high tier. Not used when max_price is set (price-based selection takes over).
     *
     * @return JSON field {@code min_coding_score}, {@code null} (a list or map: empty) when absent
     */
    public Double minCodingScore() {
        return get("min_coding_score", Json::number);
    }

    /**
     * Price source for the Pareto frontier cost axis and for enforcing max_price. "prompt" uses catalog list price (endpoint.pricing.prompt). "weighted_avg" uses traffic-weighted effective input price from ClickHouse, falling back to prompt price for models without traffic data. Defaults to "prompt".
     *
     * @return JSON field {@code price_source}, {@code null} (a list or map: empty) when absent
     */
    public String priceSource() {
        return get("price_source", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("id", "pareto-router");
        }

        /** Sets {@code enabled}. Set to false to disable the pareto-router plugin for this request. Defaults to true. */
        public Builder enabled(Boolean value) {
            Json.put(json, "enabled", value);
            return this;
        }

        /** Sets {@code enabled}. Set to false to disable the pareto-router plugin for this request. Defaults to true. */
        public Builder enabled(boolean value) {
            Json.put(json, "enabled", value);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code max_price}. Maximum input price in USD per million tokens. When set, quality-tier selection (min_coding_score) is bypassed: the router computes the Pareto frontier over the top coding models and routes to the best-scoring frontier model priced at or below this cap, falling back through cheaper frontier models, then non-frontier models. Enforced against the price source given by price_source. Returns 404 when no candidate satisfies the cap. */
        public Builder maxPrice(Double value) {
            Json.put(json, "max_price", value);
            return this;
        }

        /** Sets {@code max_price}. Maximum input price in USD per million tokens. When set, quality-tier selection (min_coding_score) is bypassed: the router computes the Pareto frontier over the top coding models and routes to the best-scoring frontier model priced at or below this cap, falling back through cheaper frontier models, then non-frontier models. Enforced against the price source given by price_source. Returns 404 when no candidate satisfies the cap. */
        public Builder maxPrice(double value) {
            Json.put(json, "max_price", value);
            return this;
        }

        /** Sets {@code min_coding_score}. Selects one of three tiers of coding models with a number between 0 and 1. It is not a threshold on a model score: the tiers are groups of the current shortlist of top coding models. &gt;= 0.66 → high (the strongest group), &gt;= 0.33 → medium (the two strongest groups), &lt; 0.33 → low (the whole shortlist). Omit to use the high tier. Not used when max_price is set (price-based selection takes over). */
        public Builder minCodingScore(Double value) {
            Json.put(json, "min_coding_score", value);
            return this;
        }

        /** Sets {@code min_coding_score}. Selects one of three tiers of coding models with a number between 0 and 1. It is not a threshold on a model score: the tiers are groups of the current shortlist of top coding models. &gt;= 0.66 → high (the strongest group), &gt;= 0.33 → medium (the two strongest groups), &lt; 0.33 → low (the whole shortlist). Omit to use the high tier. Not used when max_price is set (price-based selection takes over). */
        public Builder minCodingScore(double value) {
            Json.put(json, "min_coding_score", value);
            return this;
        }

        /** Sets {@code price_source}. Price source for the Pareto frontier cost axis and for enforcing max_price. "prompt" uses catalog list price (endpoint.pricing.prompt). "weighted_avg" uses traffic-weighted effective input price from ClickHouse, falling back to prompt price for models without traffic data. Defaults to "prompt". */
        public Builder priceSource(String value) {
            Json.put(json, "price_source", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ParetoRouterPlugin build() {

            Json.require(json, "id");

            return of(Json.copy(json));
        }
    }
}

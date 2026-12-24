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
public final class SessionCostItem extends JsonValue {

    private SessionCostItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SessionCostItem of(Object raw) {
        return raw == null ? null : new SessionCostItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "app_name") && Json.has(raw, "app_slug") && Json.has(raw, "median_session_cost_usd") && Json.has(raw, "model_permaslug") && Json.has(raw, "turn_range") && raw != null;
    }

    /**
     * Published harness display label.
     *
     * @return JSON field {@code app_name}, {@code null} (a list or map: empty) when absent
     */
    public String appName() {
        return get("app_name", Json::string);
    }

    /**
     * Stable public slug of the harness.
     *
     * @return JSON field {@code app_slug}, {@code null} (a list or map: empty) when absent
     */
    public String appSlug() {
        return get("app_slug", Json::string);
    }

    /**
     * Median USD spend per sampled session.
     *
     * @return JSON field {@code median_session_cost_usd}, {@code null} (a list or map: empty) when absent
     */
    public Double medianSessionCostUsd() {
        return get("median_session_cost_usd", Json::number);
    }

    /**
     * Exact model permaslug.
     *
     * @return JSON field {@code model_permaslug}, {@code null} (a list or map: empty) when absent
     */
    public String modelPermaslug() {
        return get("model_permaslug", Json::string);
    }

    /**
     * Inclusive session turn-count range.
     *
     * @return JSON field {@code turn_range}, {@code null} (a list or map: empty) when absent
     */
    public String turnRange() {
        return get("turn_range", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code app_name}. Published harness display label. */
        public Builder appName(String value) {
            Json.put(json, "app_name", value);
            return this;
        }

        /** Sets {@code app_slug}. Stable public slug of the harness. */
        public Builder appSlug(String value) {
            Json.put(json, "app_slug", value);
            return this;
        }

        /** Sets {@code median_session_cost_usd}. Median USD spend per sampled session. */
        public Builder medianSessionCostUsd(Double value) {
            Json.put(json, "median_session_cost_usd", value);
            return this;
        }

        /** Sets {@code median_session_cost_usd}. Median USD spend per sampled session. */
        public Builder medianSessionCostUsd(double value) {
            Json.put(json, "median_session_cost_usd", value);
            return this;
        }

        /** Sets {@code model_permaslug}. Exact model permaslug. */
        public Builder modelPermaslug(String value) {
            Json.put(json, "model_permaslug", value);
            return this;
        }

        /** Sets {@code turn_range}. Inclusive session turn-count range. */
        public Builder turnRange(String value) {
            Json.put(json, "turn_range", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public SessionCostItem build() {

            Json.require(json, "app_name");

            Json.require(json, "app_slug");

            Json.require(json, "median_session_cost_usd");

            Json.require(json, "model_permaslug");

            Json.require(json, "turn_range");

            return of(Json.copy(json));
        }
    }
}

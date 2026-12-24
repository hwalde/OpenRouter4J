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
public final class TaskClassificationModel extends JsonValue {

    private TaskClassificationModel(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static TaskClassificationModel of(Object raw) {
        return raw == null ? null : new TaskClassificationModel(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "id") && Json.has(raw, "tag_token_share") && Json.has(raw, "tag_usage_share") && raw != null;
    }

    /**
     * Model identifier (permaslug).
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * Fraction of this classification's sampled token volume attributed to this model (0–1). Sums to ≤1 across the returned models (only top-N are included and unattributed requests are excluded).
     *
     * @return JSON field {@code tag_token_share}, {@code null} (a list or map: empty) when absent
     */
    public Double tagTokenShare() {
        return get("tag_token_share", Json::number);
    }

    /**
     * Fraction of this classification's sampled requests attributed to this model (0–1). Sums to ≤1 across the returned models (only top-N are included and unattributed requests are excluded).
     *
     * @return JSON field {@code tag_usage_share}, {@code null} (a list or map: empty) when absent
     */
    public Double tagUsageShare() {
        return get("tag_usage_share", Json::number);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code id}. Model identifier (permaslug). */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code tag_token_share}. Fraction of this classification's sampled token volume attributed to this model (0–1). Sums to ≤1 across the returned models (only top-N are included and unattributed requests are excluded). */
        public Builder tagTokenShare(Double value) {
            Json.put(json, "tag_token_share", value);
            return this;
        }

        /** Sets {@code tag_token_share}. Fraction of this classification's sampled token volume attributed to this model (0–1). Sums to ≤1 across the returned models (only top-N are included and unattributed requests are excluded). */
        public Builder tagTokenShare(double value) {
            Json.put(json, "tag_token_share", value);
            return this;
        }

        /** Sets {@code tag_usage_share}. Fraction of this classification's sampled requests attributed to this model (0–1). Sums to ≤1 across the returned models (only top-N are included and unattributed requests are excluded). */
        public Builder tagUsageShare(Double value) {
            Json.put(json, "tag_usage_share", value);
            return this;
        }

        /** Sets {@code tag_usage_share}. Fraction of this classification's sampled requests attributed to this model (0–1). Sums to ≤1 across the returned models (only top-N are included and unattributed requests are excluded). */
        public Builder tagUsageShare(double value) {
            Json.put(json, "tag_usage_share", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public TaskClassificationModel build() {

            Json.require(json, "id");

            Json.require(json, "tag_token_share");

            Json.require(json, "tag_usage_share");

            return of(Json.copy(json));
        }
    }
}

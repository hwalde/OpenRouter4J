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
public final class TaskClassificationItem extends JsonValue {

    private TaskClassificationItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static TaskClassificationItem of(Object raw) {
        return raw == null ? null : new TaskClassificationItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "category_token_share") && Json.has(raw, "category_usage_share") && Json.has(raw, "display_name") && Json.has(raw, "macro_category") && Json.has(raw, "models") && Json.has(raw, "tag") && Json.has(raw, "token_share") && Json.has(raw, "usage_share") && raw != null;
    }

    /**
     * Fraction of this classification's token volume within its macro-category (0–1). Sums to 1 across all classifications sharing the same `macro_category`.
     *
     * @return JSON field {@code category_token_share}, {@code null} (a list or map: empty) when absent
     */
    public Double categoryTokenShare() {
        return get("category_token_share", Json::number);
    }

    /**
     * Fraction of this classification's usage within its macro-category (0–1). Sums to 1 across all classifications sharing the same `macro_category`.
     *
     * @return JSON field {@code category_usage_share}, {@code null} (a list or map: empty) when absent
     */
    public Double categoryUsageShare() {
        return get("category_usage_share", Json::number);
    }

    /**
     * Human-readable label for the classification.
     *
     * @return JSON field {@code display_name}, {@code null} (a list or map: empty) when absent
     */
    public String displayName() {
        return get("display_name", Json::string);
    }

    /**
     * Coarse grouping derived from the tag prefix: `code`, `data`, `agent`, or `general`.
     *
     * @return JSON field {@code macro_category}, {@code null} (a list or map: empty) when absent
     */
    public String macroCategory() {
        return get("macro_category", Json::string);
    }

    /**
     * Top models for this classification by request volume, sorted descending. Each entry reports the model's share of this classification's requests and tokens.
     *
     * @return JSON field {@code models}, {@code null} (a list or map: empty) when absent
     */
    public List<TaskClassificationModel> models() {
        return getList("models", Json.list(TaskClassificationModel::of));
    }

    /**
     * Classification tag identifier (e.g. `code:general_impl`, `agent:web_search`).
     *
     * @return JSON field {@code tag}, {@code null} (a list or map: empty) when absent
     */
    public String tag() {
        return get("tag", Json::string);
    }

    /**
     * Fraction of classified sampled token volume (prompt + completion) attributed to this classification (0–1). The unclassified `other` bucket is excluded from the denominator.
     *
     * @return JSON field {@code token_share}, {@code null} (a list or map: empty) when absent
     */
    public Double tokenShare() {
        return get("token_share", Json::number);
    }

    /**
     * Fraction of classified sampled requests attributed to this classification (0–1). The unclassified `other` bucket is excluded from the denominator.
     *
     * @return JSON field {@code usage_share}, {@code null} (a list or map: empty) when absent
     */
    public Double usageShare() {
        return get("usage_share", Json::number);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code category_token_share}. Fraction of this classification's token volume within its macro-category (0–1). Sums to 1 across all classifications sharing the same `macro_category`. */
        public Builder categoryTokenShare(Double value) {
            Json.put(json, "category_token_share", value);
            return this;
        }

        /** Sets {@code category_token_share}. Fraction of this classification's token volume within its macro-category (0–1). Sums to 1 across all classifications sharing the same `macro_category`. */
        public Builder categoryTokenShare(double value) {
            Json.put(json, "category_token_share", value);
            return this;
        }

        /** Sets {@code category_usage_share}. Fraction of this classification's usage within its macro-category (0–1). Sums to 1 across all classifications sharing the same `macro_category`. */
        public Builder categoryUsageShare(Double value) {
            Json.put(json, "category_usage_share", value);
            return this;
        }

        /** Sets {@code category_usage_share}. Fraction of this classification's usage within its macro-category (0–1). Sums to 1 across all classifications sharing the same `macro_category`. */
        public Builder categoryUsageShare(double value) {
            Json.put(json, "category_usage_share", value);
            return this;
        }

        /** Sets {@code display_name}. Human-readable label for the classification. */
        public Builder displayName(String value) {
            Json.put(json, "display_name", value);
            return this;
        }

        /** Sets {@code macro_category}. Coarse grouping derived from the tag prefix: `code`, `data`, `agent`, or `general`. */
        public Builder macroCategory(String value) {
            Json.put(json, "macro_category", value);
            return this;
        }

        /** Sets {@code models}. Top models for this classification by request volume, sorted descending. Each entry reports the model's share of this classification's requests and tokens. */
        public Builder models(List<TaskClassificationModel> value) {
            Json.put(json, "models", value);
            return this;
        }

        /** Sets {@code models}. Top models for this classification by request volume, sorted descending. Each entry reports the model's share of this classification's requests and tokens. */
        public Builder models(TaskClassificationModel... values) {
            Json.put(json, "models", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code models}. Top models for this classification by request volume, sorted descending. Each entry reports the model's share of this classification's requests and tokens. */
        public Builder addModel(TaskClassificationModel value) {
            Json.add(json, "models", value);
            return this;
        }

        /** Adds one entry to {@code models}. Top models for this classification by request volume, sorted descending. Each entry reports the model's share of this classification's requests and tokens. */
        public Builder addModel(UnaryOperator<TaskClassificationModel.Builder> spec) {
            Json.add(json, "models", spec.apply(TaskClassificationModel.builder()).build());
            return this;
        }

        /** Sets {@code tag}. Classification tag identifier (e.g. `code:general_impl`, `agent:web_search`). */
        public Builder tag(String value) {
            Json.put(json, "tag", value);
            return this;
        }

        /** Sets {@code token_share}. Fraction of classified sampled token volume (prompt + completion) attributed to this classification (0–1). The unclassified `other` bucket is excluded from the denominator. */
        public Builder tokenShare(Double value) {
            Json.put(json, "token_share", value);
            return this;
        }

        /** Sets {@code token_share}. Fraction of classified sampled token volume (prompt + completion) attributed to this classification (0–1). The unclassified `other` bucket is excluded from the denominator. */
        public Builder tokenShare(double value) {
            Json.put(json, "token_share", value);
            return this;
        }

        /** Sets {@code usage_share}. Fraction of classified sampled requests attributed to this classification (0–1). The unclassified `other` bucket is excluded from the denominator. */
        public Builder usageShare(Double value) {
            Json.put(json, "usage_share", value);
            return this;
        }

        /** Sets {@code usage_share}. Fraction of classified sampled requests attributed to this classification (0–1). The unclassified `other` bucket is excluded from the denominator. */
        public Builder usageShare(double value) {
            Json.put(json, "usage_share", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public TaskClassificationItem build() {

            Json.require(json, "category_token_share");

            Json.require(json, "category_usage_share");

            Json.require(json, "display_name");

            Json.require(json, "macro_category");

            Json.require(json, "models");

            Json.require(json, "tag");

            Json.require(json, "token_share");

            Json.require(json, "usage_share");

            return of(Json.copy(json));
        }
    }
}

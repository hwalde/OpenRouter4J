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
public final class AutoRouterPlugin extends JsonValue {

    private AutoRouterPlugin(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AutoRouterPlugin of(Object raw) {
        return raw == null ? null : new AutoRouterPlugin(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "id", "auto-router") && raw != null;
    }

    /**
     * List of model patterns to filter which models the auto-router can route between. Supports wildcards (e.g., "anthropic/*" matches all Anthropic models). Up to 1024 patterns, each at most 1024 characters, with 65536 total characters across all patterns. When not specified, every model ranked for the classified task type is a candidate, falling back to a default model set when rankings are unavailable.
     *
     * @return JSON field {@code allowed_models}, {@code null} (a list or map: empty) when absent
     */
    public List<String> allowedModels() {
        return getList("allowed_models", Json.list(Json::string));
    }

    /**
     * Deprecated: Use cost_tier instead. Balances routing between cost and quality on a 0-10 scale. The auto-router ranks models for the classified task type by community spend share, then filters candidates by their average cost per generation for that task. Higher values favor cheaper models: 10 keeps only models around the cheapest 10th percentile, while 0 permits models up to the 90th percentile for cost. Defaults to 9 when no cost setting is provided. It remains supported and retains ceiling behavior, but cost_tier takes precedence when both are provided.
     *
     * @return JSON field {@code cost_quality_tradeoff}, {@code null} (a list or map: empty) when absent
     */
    @Deprecated
    public Long costQualityTradeoff() {
        return get("cost_quality_tradeoff", Json::integer);
    }

    /**
     * Named cost/quality setting. Tiers select cost-percentile bands: low = [0, 20), medium = [20, 40), high = [40, 60), xhigh = [60, 80), and max = [80, 100]. Takes precedence over the deprecated numeric cost_quality_tradeoff when both are provided. On openrouter/auto-code, low and high pick a cheaper or stronger version of the Auto Code policy (xhigh and max count as high), and medium, or a version that is not available, runs on the default Auto Code policy.
     *
     * @return JSON field {@code cost_tier}, {@code null} (a list or map: empty) when absent
     */
    public String costTier() {
        return get("cost_tier", Json::string);
    }

    /**
     * Set to false to disable the auto-router plugin for this request. Defaults to true.
     *
     * @return JSON field {@code enabled}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enabled() {
        return get("enabled", Json::bool);
    }

    /**
     * List of model patterns to exclude from auto-router selection. Supports wildcards (e.g., "meta-llama/*" excludes all Llama models). Up to 1024 patterns, each at most 1024 characters, with 65536 total characters across all patterns. Applied after allowed_models, so an excluded pattern always wins over an allowed one.
     *
     * @return JSON field {@code excluded_models}, {@code null} (a list or map: empty) when absent
     */
    public List<String> excludedModels() {
        return getList("excluded_models", Json.list(Json::string));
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
     * When true, reuses the model from the most recent assistant message's `model` attribute for subsequent turns. Defaults to false.
     *
     * @return JSON field {@code pin_model}, {@code null} (a list or map: empty) when absent
     */
    public Boolean pinModel() {
        return get("pin_model", Json::bool);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("id", "auto-router");
        }

        /** Sets {@code allowed_models}. List of model patterns to filter which models the auto-router can route between. Supports wildcards (e.g., "anthropic/*" matches all Anthropic models). Up to 1024 patterns, each at most 1024 characters, with 65536 total characters across all patterns. When not specified, every model ranked for the classified task type is a candidate, falling back to a default model set when rankings are unavailable. */
        public Builder allowedModels(List<String> value) {
            Json.put(json, "allowed_models", value);
            return this;
        }

        /** Sets {@code allowed_models}. List of model patterns to filter which models the auto-router can route between. Supports wildcards (e.g., "anthropic/*" matches all Anthropic models). Up to 1024 patterns, each at most 1024 characters, with 65536 total characters across all patterns. When not specified, every model ranked for the classified task type is a candidate, falling back to a default model set when rankings are unavailable. */
        public Builder allowedModels(String... values) {
            Json.put(json, "allowed_models", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code allowed_models}. List of model patterns to filter which models the auto-router can route between. Supports wildcards (e.g., "anthropic/*" matches all Anthropic models). Up to 1024 patterns, each at most 1024 characters, with 65536 total characters across all patterns. When not specified, every model ranked for the classified task type is a candidate, falling back to a default model set when rankings are unavailable. */
        public Builder addAllowedModel(String value) {
            Json.add(json, "allowed_models", value);
            return this;
        }

        /** Sets {@code cost_quality_tradeoff}. Deprecated: Use cost_tier instead. Balances routing between cost and quality on a 0-10 scale. The auto-router ranks models for the classified task type by community spend share, then filters candidates by their average cost per generation for that task. Higher values favor cheaper models: 10 keeps only models around the cheapest 10th percentile, while 0 permits models up to the 90th percentile for cost. Defaults to 9 when no cost setting is provided. It remains supported and retains ceiling behavior, but cost_tier takes precedence when both are provided. */
        @Deprecated
        public Builder costQualityTradeoff(Long value) {
            Json.put(json, "cost_quality_tradeoff", value);
            return this;
        }

        /** Sets {@code cost_quality_tradeoff}. Deprecated: Use cost_tier instead. Balances routing between cost and quality on a 0-10 scale. The auto-router ranks models for the classified task type by community spend share, then filters candidates by their average cost per generation for that task. Higher values favor cheaper models: 10 keeps only models around the cheapest 10th percentile, while 0 permits models up to the 90th percentile for cost. Defaults to 9 when no cost setting is provided. It remains supported and retains ceiling behavior, but cost_tier takes precedence when both are provided. */
        @Deprecated
        public Builder costQualityTradeoff(long value) {
            Json.put(json, "cost_quality_tradeoff", value);
            return this;
        }

        /** Sets {@code cost_tier}. Named cost/quality setting. Tiers select cost-percentile bands: low = [0, 20), medium = [20, 40), high = [40, 60), xhigh = [60, 80), and max = [80, 100]. Takes precedence over the deprecated numeric cost_quality_tradeoff when both are provided. On openrouter/auto-code, low and high pick a cheaper or stronger version of the Auto Code policy (xhigh and max count as high), and medium, or a version that is not available, runs on the default Auto Code policy. */
        public Builder costTier(String value) {
            Json.put(json, "cost_tier", value);
            return this;
        }

        /** Sets {@code enabled}. Set to false to disable the auto-router plugin for this request. Defaults to true. */
        public Builder enabled(Boolean value) {
            Json.put(json, "enabled", value);
            return this;
        }

        /** Sets {@code enabled}. Set to false to disable the auto-router plugin for this request. Defaults to true. */
        public Builder enabled(boolean value) {
            Json.put(json, "enabled", value);
            return this;
        }

        /** Sets {@code excluded_models}. List of model patterns to exclude from auto-router selection. Supports wildcards (e.g., "meta-llama/*" excludes all Llama models). Up to 1024 patterns, each at most 1024 characters, with 65536 total characters across all patterns. Applied after allowed_models, so an excluded pattern always wins over an allowed one. */
        public Builder excludedModels(List<String> value) {
            Json.put(json, "excluded_models", value);
            return this;
        }

        /** Sets {@code excluded_models}. List of model patterns to exclude from auto-router selection. Supports wildcards (e.g., "meta-llama/*" excludes all Llama models). Up to 1024 patterns, each at most 1024 characters, with 65536 total characters across all patterns. Applied after allowed_models, so an excluded pattern always wins over an allowed one. */
        public Builder excludedModels(String... values) {
            Json.put(json, "excluded_models", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code excluded_models}. List of model patterns to exclude from auto-router selection. Supports wildcards (e.g., "meta-llama/*" excludes all Llama models). Up to 1024 patterns, each at most 1024 characters, with 65536 total characters across all patterns. Applied after allowed_models, so an excluded pattern always wins over an allowed one. */
        public Builder addExcludedModel(String value) {
            Json.add(json, "excluded_models", value);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code pin_model}. When true, reuses the model from the most recent assistant message's `model` attribute for subsequent turns. Defaults to false. */
        public Builder pinModel(Boolean value) {
            Json.put(json, "pin_model", value);
            return this;
        }

        /** Sets {@code pin_model}. When true, reuses the model from the most recent assistant message's `model` attribute for subsequent turns. Defaults to false. */
        public Builder pinModel(boolean value) {
            Json.put(json, "pin_model", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public AutoRouterPlugin build() {

            Json.require(json, "id");

            return of(Json.copy(json));
        }
    }
}

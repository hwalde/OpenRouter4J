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
public final class JevRouterPlugin extends JsonValue {

    private JevRouterPlugin(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static JevRouterPlugin of(Object raw) {
        return raw == null ? null : new JevRouterPlugin(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "id", "jev-router") && raw != null;
    }

    /**
     * Alias of `models`, matching the auto-router field name. Entries from both fields are combined.
     *
     * @return JSON field {@code allowed_models}, {@code null} (a list or map: empty) when absent
     */
    public List<String> allowedModels() {
        return getList("allowed_models", Json.list(Json::string));
    }

    /**
     * Select low, medium, high, or a cost tier configured by the operator. Overrides the live-config tier and replaces the shared routing policy with that tier. Omit to use the live configuration. On openrouter/auto-code, low and high (or auto-code-low and auto-code-high) pick a cheaper or stronger version of the Auto Code policy (xhigh and max count as high), and every other value, or a version that is not available, runs on the default Auto Code policy. Model exclusions and the router kill switch still apply.
     *
     * @return JSON field {@code cost_tier}, {@code null} (a list or map: empty) when absent
     */
    public String costTier() {
        return get("cost_tier", Json::string);
    }

    /**
     * Remove these models from the router. Each entry is a model slug or a wildcard pattern (e.g. "xiaomi/*"). A `~author/family-latest` alias matches every revision of that family. Up to 1024 patterns, each at most 1024 characters, with 65536 total characters across all patterns. Applied after `models`, so an excluded pattern always wins over an included one; when the lists leave no model the request can use, it fails with 404 rather than routing outside them.
     *
     * @return JSON field {@code excluded_models}, {@code null} (a list or map: empty) when absent
     */
    public List<String> excludedModels() {
        return getList("excluded_models", Json.list(Json::string));
    }

    /**
     * The decisions router plugin. A request may also send `decisions-router`, an alias that configures the same plugin; responses and pipeline stages report it as `jev-router`.
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * Restrict the router to these models. Each entry is a model slug or a wildcard pattern (e.g. "anthropic/*"), matched against the current pool; models outside the pool are ignored. A `~author/family-latest` alias matches every revision of that family. Up to 1024 patterns, each at most 1024 characters, with 65536 total characters across all patterns. When omitted or empty, every model in the pool is a candidate; when no pool model matches, the list is ignored and the whole pool is used (`excluded_models` still apply). When no entry matches any catalog model, for example a misspelled slug, the request fails with 404 instead. `allowed_models` is an alias; entries from both fields are combined.
     *
     * @return JSON field {@code models}, {@code null} (a list or map: empty) when absent
     */
    public List<String> models() {
        return getList("models", Json.list(Json::string));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("id", "jev-router");
        }

        /** Sets {@code allowed_models}. Alias of `models`, matching the auto-router field name. Entries from both fields are combined. */
        public Builder allowedModels(List<String> value) {
            Json.put(json, "allowed_models", value);
            return this;
        }

        /** Sets {@code allowed_models}. Alias of `models`, matching the auto-router field name. Entries from both fields are combined. */
        public Builder allowedModels(String... values) {
            Json.put(json, "allowed_models", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code allowed_models}. Alias of `models`, matching the auto-router field name. Entries from both fields are combined. */
        public Builder addAllowedModel(String value) {
            Json.add(json, "allowed_models", value);
            return this;
        }

        /** Sets {@code cost_tier}. Select low, medium, high, or a cost tier configured by the operator. Overrides the live-config tier and replaces the shared routing policy with that tier. Omit to use the live configuration. On openrouter/auto-code, low and high (or auto-code-low and auto-code-high) pick a cheaper or stronger version of the Auto Code policy (xhigh and max count as high), and every other value, or a version that is not available, runs on the default Auto Code policy. Model exclusions and the router kill switch still apply. */
        public Builder costTier(String value) {
            Json.put(json, "cost_tier", value);
            return this;
        }

        /** Sets {@code excluded_models}. Remove these models from the router. Each entry is a model slug or a wildcard pattern (e.g. "xiaomi/*"). A `~author/family-latest` alias matches every revision of that family. Up to 1024 patterns, each at most 1024 characters, with 65536 total characters across all patterns. Applied after `models`, so an excluded pattern always wins over an included one; when the lists leave no model the request can use, it fails with 404 rather than routing outside them. */
        public Builder excludedModels(List<String> value) {
            Json.put(json, "excluded_models", value);
            return this;
        }

        /** Sets {@code excluded_models}. Remove these models from the router. Each entry is a model slug or a wildcard pattern (e.g. "xiaomi/*"). A `~author/family-latest` alias matches every revision of that family. Up to 1024 patterns, each at most 1024 characters, with 65536 total characters across all patterns. Applied after `models`, so an excluded pattern always wins over an included one; when the lists leave no model the request can use, it fails with 404 rather than routing outside them. */
        public Builder excludedModels(String... values) {
            Json.put(json, "excluded_models", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code excluded_models}. Remove these models from the router. Each entry is a model slug or a wildcard pattern (e.g. "xiaomi/*"). A `~author/family-latest` alias matches every revision of that family. Up to 1024 patterns, each at most 1024 characters, with 65536 total characters across all patterns. Applied after `models`, so an excluded pattern always wins over an included one; when the lists leave no model the request can use, it fails with 404 rather than routing outside them. */
        public Builder addExcludedModel(String value) {
            Json.add(json, "excluded_models", value);
            return this;
        }

        /** Sets {@code id}. The decisions router plugin. A request may also send `decisions-router`, an alias that configures the same plugin; responses and pipeline stages report it as `jev-router`. */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code models}. Restrict the router to these models. Each entry is a model slug or a wildcard pattern (e.g. "anthropic/*"), matched against the current pool; models outside the pool are ignored. A `~author/family-latest` alias matches every revision of that family. Up to 1024 patterns, each at most 1024 characters, with 65536 total characters across all patterns. When omitted or empty, every model in the pool is a candidate; when no pool model matches, the list is ignored and the whole pool is used (`excluded_models` still apply). When no entry matches any catalog model, for example a misspelled slug, the request fails with 404 instead. `allowed_models` is an alias; entries from both fields are combined. */
        public Builder models(List<String> value) {
            Json.put(json, "models", value);
            return this;
        }

        /** Sets {@code models}. Restrict the router to these models. Each entry is a model slug or a wildcard pattern (e.g. "anthropic/*"), matched against the current pool; models outside the pool are ignored. A `~author/family-latest` alias matches every revision of that family. Up to 1024 patterns, each at most 1024 characters, with 65536 total characters across all patterns. When omitted or empty, every model in the pool is a candidate; when no pool model matches, the list is ignored and the whole pool is used (`excluded_models` still apply). When no entry matches any catalog model, for example a misspelled slug, the request fails with 404 instead. `allowed_models` is an alias; entries from both fields are combined. */
        public Builder models(String... values) {
            Json.put(json, "models", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code models}. Restrict the router to these models. Each entry is a model slug or a wildcard pattern (e.g. "anthropic/*"), matched against the current pool; models outside the pool are ignored. A `~author/family-latest` alias matches every revision of that family. Up to 1024 patterns, each at most 1024 characters, with 65536 total characters across all patterns. When omitted or empty, every model in the pool is a candidate; when no pool model matches, the list is ignored and the whole pool is used (`excluded_models` still apply). When no entry matches any catalog model, for example a misspelled slug, the request fails with 404 instead. `allowed_models` is an alias; entries from both fields are combined. */
        public Builder addModel(String value) {
            Json.add(json, "models", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public JevRouterPlugin build() {

            Json.require(json, "id");

            return of(Json.copy(json));
        }
    }
}

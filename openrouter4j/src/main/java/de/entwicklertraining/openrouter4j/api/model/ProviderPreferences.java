package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * When multiple model providers are available, optionally indicate your routing preference.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ProviderPreferences extends JsonValue {

    private ProviderPreferences(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ProviderPreferences of(Object raw) {
        return raw == null ? null : new ProviderPreferences(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Whether to allow backup providers to serve requests
     * - true: (default) when the primary provider (or your custom providers in "order") is unavailable, use the next best provider.
     * - false: use only the primary/custom provider, and return the upstream error if it's unavailable.
     *
     * @return JSON field {@code allow_fallbacks}, {@code null} (a list or map: empty) when absent
     */
    public Boolean allowFallbacks() {
        return get("allow_fallbacks", Json::bool);
    }

    /**
     * Data collection setting. If no available model provider meets the requirement, your request will return an error.
     * - allow: (default) allow providers which store user data non-transiently and may train on it
     *
     * - deny: use only providers which do not collect user data.
     *
     * @return JSON field {@code data_collection}, {@code null} (a list or map: empty) when absent
     */
    public String dataCollection() {
        return get("data_collection", Json::string);
    }

    /**
     * Whether to restrict routing to only models that allow text distillation. When true, only models where the author has allowed distillation will be used.
     *
     * @return JSON field {@code enforce_distillable_text}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enforceDistillableText() {
        return get("enforce_distillable_text", Json::bool);
    }

    /**
     * List of provider slugs to ignore. If provided, this list is merged with your account-wide ignored provider settings for this request.
     *
     * @return JSON field {@code ignore}, {@code null} (a list or map: empty) when absent
     */
    public List<ProviderPreferencesIgnoreItem> ignore() {
        return getList("ignore", Json.list(ProviderPreferencesIgnoreItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code max_price}, {@code null} (a list or map: empty) when absent
     */
    public ProviderPreferencesMaxPrice maxPrice() {
        return get("max_price", ProviderPreferencesMaxPrice::of);
    }

    /**
     * List of provider slugs to allow. If provided, this list is merged with your account-wide allowed provider settings for this request.
     *
     * @return JSON field {@code only}, {@code null} (a list or map: empty) when absent
     */
    public List<ProviderPreferencesOnlyItem> only() {
        return getList("only", Json.list(ProviderPreferencesOnlyItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code options}, {@code null} (a list or map: empty) when absent
     */
    public ProviderOptions options() {
        return get("options", ProviderOptions::of);
    }

    /**
     * An ordered list of provider slugs. The router will attempt to use the first provider in the subset of this list that supports your requested model, and fall back to the next if it is unavailable. If no providers are available, the request will fail with an error message.
     *
     * @return JSON field {@code order}, {@code null} (a list or map: empty) when absent
     */
    public List<ProviderPreferencesOrderItem> order() {
        return getList("order", Json.list(ProviderPreferencesOrderItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code preferred_max_latency}, {@code null} (a list or map: empty) when absent
     */
    public PreferredMaxLatency preferredMaxLatency() {
        return get("preferred_max_latency", PreferredMaxLatency::of);
    }

    /**
     *
     *
     * @return JSON field {@code preferred_min_throughput}, {@code null} (a list or map: empty) when absent
     */
    public PreferredMinThroughput preferredMinThroughput() {
        return get("preferred_min_throughput", PreferredMinThroughput::of);
    }

    /**
     * A list of quantization levels to filter the provider by.
     *
     * @return JSON field {@code quantizations}, {@code null} (a list or map: empty) when absent
     */
    public List<Quantization> quantizations() {
        return getList("quantizations", Json.list(Quantization::of));
    }

    /**
     * Whether to filter providers to only those that support the parameters you've provided. If this setting is omitted or set to false, then providers will receive only the parameters they support, and ignore the rest.
     *
     * @return JSON field {@code require_parameters}, {@code null} (a list or map: empty) when absent
     */
    public Boolean requireParameters() {
        return get("require_parameters", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code sort}, {@code null} (a list or map: empty) when absent
     */
    public ProviderPreferencesSort sort() {
        return get("sort", ProviderPreferencesSort::of);
    }

    /**
     * Whether to restrict routing to TEE endpoints, where the request is encrypted to a key held inside the provider enclave. When true, only TEE endpoints will be used.
     *
     * @return JSON field {@code tee}, {@code null} (a list or map: empty) when absent
     */
    public Boolean tee() {
        return get("tee", Json::bool);
    }

    /**
     * Whether to restrict routing to only ZDR (Zero Data Retention) endpoints. When true, only endpoints that do not retain prompts will be used.
     *
     * @return JSON field {@code zdr}, {@code null} (a list or map: empty) when absent
     */
    public Boolean zdr() {
        return get("zdr", Json::bool);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code allow_fallbacks}. Whether to allow backup providers to serve requests
     * - true: (default) when the primary provider (or your custom providers in "order") is unavailable, use the next best provider.
     * - false: use only the primary/custom provider, and return the upstream error if it's unavailable. */
        public Builder allowFallbacks(Boolean value) {
            Json.put(json, "allow_fallbacks", value);
            return this;
        }

        /** Sets {@code allow_fallbacks}. Whether to allow backup providers to serve requests
     * - true: (default) when the primary provider (or your custom providers in "order") is unavailable, use the next best provider.
     * - false: use only the primary/custom provider, and return the upstream error if it's unavailable. */
        public Builder allowFallbacks(boolean value) {
            Json.put(json, "allow_fallbacks", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code allow_fallbacks}. */
        public Builder allowFallbacksNull() {
            json.put("allow_fallbacks", JSONObject.NULL);
            return this;
        }

        /** Sets {@code data_collection}. Data collection setting. If no available model provider meets the requirement, your request will return an error.
     * - allow: (default) allow providers which store user data non-transiently and may train on it
     *
     * - deny: use only providers which do not collect user data. */
        public Builder dataCollection(String value) {
            Json.put(json, "data_collection", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code data_collection}. */
        public Builder dataCollectionNull() {
            json.put("data_collection", JSONObject.NULL);
            return this;
        }

        /** Sets {@code enforce_distillable_text}. Whether to restrict routing to only models that allow text distillation. When true, only models where the author has allowed distillation will be used. */
        public Builder enforceDistillableText(Boolean value) {
            Json.put(json, "enforce_distillable_text", value);
            return this;
        }

        /** Sets {@code enforce_distillable_text}. Whether to restrict routing to only models that allow text distillation. When true, only models where the author has allowed distillation will be used. */
        public Builder enforceDistillableText(boolean value) {
            Json.put(json, "enforce_distillable_text", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code enforce_distillable_text}. */
        public Builder enforceDistillableTextNull() {
            json.put("enforce_distillable_text", JSONObject.NULL);
            return this;
        }

        /** Sets {@code ignore}. List of provider slugs to ignore. If provided, this list is merged with your account-wide ignored provider settings for this request. */
        public Builder ignore(List<ProviderPreferencesIgnoreItem> value) {
            Json.put(json, "ignore", value);
            return this;
        }

        /** Sets {@code ignore}. List of provider slugs to ignore. If provided, this list is merged with your account-wide ignored provider settings for this request. */
        public Builder ignore(ProviderPreferencesIgnoreItem... values) {
            Json.put(json, "ignore", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code ignore}. List of provider slugs to ignore. If provided, this list is merged with your account-wide ignored provider settings for this request. */
        public Builder ignore(String... values) {
            Json.put(json, "ignore", java.util.Arrays.stream(values).map(ProviderPreferencesIgnoreItem::of).toList());
            return this;
        }

        /** Adds one entry to {@code ignore}. List of provider slugs to ignore. If provided, this list is merged with your account-wide ignored provider settings for this request. */
        public Builder addIgnore(ProviderPreferencesIgnoreItem value) {
            Json.add(json, "ignore", value);
            return this;
        }

        /** Adds one entry to {@code ignore}. List of provider slugs to ignore. If provided, this list is merged with your account-wide ignored provider settings for this request. */
        public Builder addIgnore(ProviderName value) {
            Json.add(json, "ignore", ProviderPreferencesIgnoreItem.of(value));
            return this;
        }

        /** Adds one entry to {@code ignore}. List of provider slugs to ignore. If provided, this list is merged with your account-wide ignored provider settings for this request. */
        public Builder addIgnore(String value) {
            Json.add(json, "ignore", ProviderPreferencesIgnoreItem.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code ignore}. */
        public Builder ignoreNull() {
            json.put("ignore", JSONObject.NULL);
            return this;
        }

        /** Sets {@code max_price}.  */
        public Builder maxPrice(ProviderPreferencesMaxPrice value) {
            Json.put(json, "max_price", value);
            return this;
        }

        /** Sets {@code max_price}.  */
        public Builder maxPrice(UnaryOperator<ProviderPreferencesMaxPrice.Builder> spec) {
            Json.put(json, "max_price", spec.apply(ProviderPreferencesMaxPrice.builder()).build());
            return this;
        }

        /** Sets {@code only}. List of provider slugs to allow. If provided, this list is merged with your account-wide allowed provider settings for this request. */
        public Builder only(List<ProviderPreferencesOnlyItem> value) {
            Json.put(json, "only", value);
            return this;
        }

        /** Sets {@code only}. List of provider slugs to allow. If provided, this list is merged with your account-wide allowed provider settings for this request. */
        public Builder only(ProviderPreferencesOnlyItem... values) {
            Json.put(json, "only", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code only}. List of provider slugs to allow. If provided, this list is merged with your account-wide allowed provider settings for this request. */
        public Builder only(String... values) {
            Json.put(json, "only", java.util.Arrays.stream(values).map(ProviderPreferencesOnlyItem::of).toList());
            return this;
        }

        /** Adds one entry to {@code only}. List of provider slugs to allow. If provided, this list is merged with your account-wide allowed provider settings for this request. */
        public Builder addOnly(ProviderPreferencesOnlyItem value) {
            Json.add(json, "only", value);
            return this;
        }

        /** Adds one entry to {@code only}. List of provider slugs to allow. If provided, this list is merged with your account-wide allowed provider settings for this request. */
        public Builder addOnly(ProviderName value) {
            Json.add(json, "only", ProviderPreferencesOnlyItem.of(value));
            return this;
        }

        /** Adds one entry to {@code only}. List of provider slugs to allow. If provided, this list is merged with your account-wide allowed provider settings for this request. */
        public Builder addOnly(String value) {
            Json.add(json, "only", ProviderPreferencesOnlyItem.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code only}. */
        public Builder onlyNull() {
            json.put("only", JSONObject.NULL);
            return this;
        }

        /** Sets {@code options}.  */
        public Builder options(ProviderOptions value) {
            Json.put(json, "options", value);
            return this;
        }

        /** Sets {@code options}.  */
        public Builder options(UnaryOperator<ProviderOptions.Builder> spec) {
            Json.put(json, "options", spec.apply(ProviderOptions.builder()).build());
            return this;
        }

        /** Sets {@code order}. An ordered list of provider slugs. The router will attempt to use the first provider in the subset of this list that supports your requested model, and fall back to the next if it is unavailable. If no providers are available, the request will fail with an error message. */
        public Builder order(List<ProviderPreferencesOrderItem> value) {
            Json.put(json, "order", value);
            return this;
        }

        /** Sets {@code order}. An ordered list of provider slugs. The router will attempt to use the first provider in the subset of this list that supports your requested model, and fall back to the next if it is unavailable. If no providers are available, the request will fail with an error message. */
        public Builder order(ProviderPreferencesOrderItem... values) {
            Json.put(json, "order", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code order}. An ordered list of provider slugs. The router will attempt to use the first provider in the subset of this list that supports your requested model, and fall back to the next if it is unavailable. If no providers are available, the request will fail with an error message. */
        public Builder order(String... values) {
            Json.put(json, "order", java.util.Arrays.stream(values).map(ProviderPreferencesOrderItem::of).toList());
            return this;
        }

        /** Adds one entry to {@code order}. An ordered list of provider slugs. The router will attempt to use the first provider in the subset of this list that supports your requested model, and fall back to the next if it is unavailable. If no providers are available, the request will fail with an error message. */
        public Builder addOrder(ProviderPreferencesOrderItem value) {
            Json.add(json, "order", value);
            return this;
        }

        /** Adds one entry to {@code order}. An ordered list of provider slugs. The router will attempt to use the first provider in the subset of this list that supports your requested model, and fall back to the next if it is unavailable. If no providers are available, the request will fail with an error message. */
        public Builder addOrder(ProviderName value) {
            Json.add(json, "order", ProviderPreferencesOrderItem.of(value));
            return this;
        }

        /** Adds one entry to {@code order}. An ordered list of provider slugs. The router will attempt to use the first provider in the subset of this list that supports your requested model, and fall back to the next if it is unavailable. If no providers are available, the request will fail with an error message. */
        public Builder addOrder(String value) {
            Json.add(json, "order", ProviderPreferencesOrderItem.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code order}. */
        public Builder orderNull() {
            json.put("order", JSONObject.NULL);
            return this;
        }

        /** Sets {@code preferred_max_latency}.  */
        public Builder preferredMaxLatency(PreferredMaxLatency value) {
            Json.put(json, "preferred_max_latency", value);
            return this;
        }

        /** Sets {@code preferred_max_latency}.  */
        public Builder preferredMaxLatency(Double value) {
            Json.put(json, "preferred_max_latency", PreferredMaxLatency.of(value));
            return this;
        }

        /** Sets {@code preferred_max_latency}.  */
        public Builder preferredMaxLatency(double value) {
            Json.put(json, "preferred_max_latency", PreferredMaxLatency.of((Double) value));
            return this;
        }

        /** Sets {@code preferred_max_latency}.  */
        public Builder preferredMaxLatency(PercentileLatencyCutoffs value) {
            Json.put(json, "preferred_max_latency", PreferredMaxLatency.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code preferred_max_latency}. */
        public Builder preferredMaxLatencyNull() {
            json.put("preferred_max_latency", JSONObject.NULL);
            return this;
        }

        /** Sets {@code preferred_min_throughput}.  */
        public Builder preferredMinThroughput(PreferredMinThroughput value) {
            Json.put(json, "preferred_min_throughput", value);
            return this;
        }

        /** Sets {@code preferred_min_throughput}.  */
        public Builder preferredMinThroughput(Double value) {
            Json.put(json, "preferred_min_throughput", PreferredMinThroughput.of(value));
            return this;
        }

        /** Sets {@code preferred_min_throughput}.  */
        public Builder preferredMinThroughput(double value) {
            Json.put(json, "preferred_min_throughput", PreferredMinThroughput.of((Double) value));
            return this;
        }

        /** Sets {@code preferred_min_throughput}.  */
        public Builder preferredMinThroughput(PercentileThroughputCutoffs value) {
            Json.put(json, "preferred_min_throughput", PreferredMinThroughput.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code preferred_min_throughput}. */
        public Builder preferredMinThroughputNull() {
            json.put("preferred_min_throughput", JSONObject.NULL);
            return this;
        }

        /** Sets {@code quantizations}. A list of quantization levels to filter the provider by. */
        public Builder quantizations(List<Quantization> value) {
            Json.put(json, "quantizations", value);
            return this;
        }

        /** Sets {@code quantizations}. A list of quantization levels to filter the provider by. */
        public Builder quantizations(Quantization... values) {
            Json.put(json, "quantizations", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code quantizations}. A list of quantization levels to filter the provider by. */
        public Builder quantizations(String... values) {
            Json.put(json, "quantizations", java.util.Arrays.stream(values).map(Quantization::of).toList());
            return this;
        }

        /** Adds one entry to {@code quantizations}. A list of quantization levels to filter the provider by. */
        public Builder addQuantization(Quantization value) {
            Json.add(json, "quantizations", value);
            return this;
        }

        /** Adds one entry to {@code quantizations}. A list of quantization levels to filter the provider by. */
        public Builder addQuantization(String value) {
            Json.add(json, "quantizations", Quantization.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code quantizations}. */
        public Builder quantizationsNull() {
            json.put("quantizations", JSONObject.NULL);
            return this;
        }

        /** Sets {@code require_parameters}. Whether to filter providers to only those that support the parameters you've provided. If this setting is omitted or set to false, then providers will receive only the parameters they support, and ignore the rest. */
        public Builder requireParameters(Boolean value) {
            Json.put(json, "require_parameters", value);
            return this;
        }

        /** Sets {@code require_parameters}. Whether to filter providers to only those that support the parameters you've provided. If this setting is omitted or set to false, then providers will receive only the parameters they support, and ignore the rest. */
        public Builder requireParameters(boolean value) {
            Json.put(json, "require_parameters", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code require_parameters}. */
        public Builder requireParametersNull() {
            json.put("require_parameters", JSONObject.NULL);
            return this;
        }

        /** Sets {@code sort}.  */
        public Builder sort(ProviderPreferencesSort value) {
            Json.put(json, "sort", value);
            return this;
        }

        /** Sets {@code sort}.  */
        public Builder sort(ProviderSort value) {
            Json.put(json, "sort", ProviderPreferencesSort.of(value));
            return this;
        }

        /** Sets {@code sort}.  */
        public Builder sort(ProviderSortConfig value) {
            Json.put(json, "sort", ProviderPreferencesSort.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code sort}. */
        public Builder sortNull() {
            json.put("sort", JSONObject.NULL);
            return this;
        }

        /** Sets {@code tee}. Whether to restrict routing to TEE endpoints, where the request is encrypted to a key held inside the provider enclave. When true, only TEE endpoints will be used. */
        public Builder tee(Boolean value) {
            Json.put(json, "tee", value);
            return this;
        }

        /** Sets {@code tee}. Whether to restrict routing to TEE endpoints, where the request is encrypted to a key held inside the provider enclave. When true, only TEE endpoints will be used. */
        public Builder tee(boolean value) {
            Json.put(json, "tee", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code tee}. */
        public Builder teeNull() {
            json.put("tee", JSONObject.NULL);
            return this;
        }

        /** Sets {@code zdr}. Whether to restrict routing to only ZDR (Zero Data Retention) endpoints. When true, only endpoints that do not retain prompts will be used. */
        public Builder zdr(Boolean value) {
            Json.put(json, "zdr", value);
            return this;
        }

        /** Sets {@code zdr}. Whether to restrict routing to only ZDR (Zero Data Retention) endpoints. When true, only endpoints that do not retain prompts will be used. */
        public Builder zdr(boolean value) {
            Json.put(json, "zdr", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code zdr}. */
        public Builder zdrNull() {
            json.put("zdr", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ProviderPreferences build() {

            return of(Json.copy(json));
        }
    }
}

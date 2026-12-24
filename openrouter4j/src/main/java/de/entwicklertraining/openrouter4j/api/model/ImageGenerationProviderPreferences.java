package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Provider routing preferences and provider-specific passthrough configuration.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ImageGenerationProviderPreferences extends JsonValue {

    private ImageGenerationProviderPreferences(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ImageGenerationProviderPreferences of(Object raw) {
        return raw == null ? null : new ImageGenerationProviderPreferences(Json.wire(raw));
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
     * - allow: (default) allow providers that may train on user data
     *
     * - deny: use only providers that do not train on user data. Providers may still retain prompts; set `zdr: true` to exclude retention.
     *
     * @return JSON field {@code data_collection}, {@code null} (a list or map: empty) when absent
     */
    public String dataCollection() {
        return get("data_collection", Json::string);
    }

    /**
     * List of provider slugs to ignore. If provided, this list is merged with your account-wide ignored provider settings for this request.
     *
     * @return JSON field {@code ignore}, {@code null} (a list or map: empty) when absent
     */
    public List<ImageGenerationProviderPreferencesIgnoreItem> ignore() {
        return getList("ignore", Json.list(ImageGenerationProviderPreferencesIgnoreItem::of));
    }

    /**
     * List of provider slugs to allow. If provided, this list is merged with your account-wide allowed provider settings for this request.
     *
     * @return JSON field {@code only}, {@code null} (a list or map: empty) when absent
     */
    public List<ImageGenerationProviderPreferencesOnlyItem> only() {
        return getList("only", Json.list(ImageGenerationProviderPreferencesOnlyItem::of));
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
    public List<ImageGenerationProviderPreferencesOrderItem> order() {
        return getList("order", Json.list(ImageGenerationProviderPreferencesOrderItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code sort}, {@code null} (a list or map: empty) when absent
     */
    public ImageGenerationProviderPreferencesSort sort() {
        return get("sort", ImageGenerationProviderPreferencesSort::of);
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
     * - allow: (default) allow providers that may train on user data
     *
     * - deny: use only providers that do not train on user data. Providers may still retain prompts; set `zdr: true` to exclude retention. */
        public Builder dataCollection(String value) {
            Json.put(json, "data_collection", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code data_collection}. */
        public Builder dataCollectionNull() {
            json.put("data_collection", JSONObject.NULL);
            return this;
        }

        /** Sets {@code ignore}. List of provider slugs to ignore. If provided, this list is merged with your account-wide ignored provider settings for this request. */
        public Builder ignore(List<ImageGenerationProviderPreferencesIgnoreItem> value) {
            Json.put(json, "ignore", value);
            return this;
        }

        /** Sets {@code ignore}. List of provider slugs to ignore. If provided, this list is merged with your account-wide ignored provider settings for this request. */
        public Builder ignore(ImageGenerationProviderPreferencesIgnoreItem... values) {
            Json.put(json, "ignore", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code ignore}. List of provider slugs to ignore. If provided, this list is merged with your account-wide ignored provider settings for this request. */
        public Builder ignore(String... values) {
            Json.put(json, "ignore", java.util.Arrays.stream(values).map(ImageGenerationProviderPreferencesIgnoreItem::of).toList());
            return this;
        }

        /** Adds one entry to {@code ignore}. List of provider slugs to ignore. If provided, this list is merged with your account-wide ignored provider settings for this request. */
        public Builder addIgnore(ImageGenerationProviderPreferencesIgnoreItem value) {
            Json.add(json, "ignore", value);
            return this;
        }

        /** Adds one entry to {@code ignore}. List of provider slugs to ignore. If provided, this list is merged with your account-wide ignored provider settings for this request. */
        public Builder addIgnore(ProviderName value) {
            Json.add(json, "ignore", ImageGenerationProviderPreferencesIgnoreItem.of(value));
            return this;
        }

        /** Adds one entry to {@code ignore}. List of provider slugs to ignore. If provided, this list is merged with your account-wide ignored provider settings for this request. */
        public Builder addIgnore(String value) {
            Json.add(json, "ignore", ImageGenerationProviderPreferencesIgnoreItem.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code ignore}. */
        public Builder ignoreNull() {
            json.put("ignore", JSONObject.NULL);
            return this;
        }

        /** Sets {@code only}. List of provider slugs to allow. If provided, this list is merged with your account-wide allowed provider settings for this request. */
        public Builder only(List<ImageGenerationProviderPreferencesOnlyItem> value) {
            Json.put(json, "only", value);
            return this;
        }

        /** Sets {@code only}. List of provider slugs to allow. If provided, this list is merged with your account-wide allowed provider settings for this request. */
        public Builder only(ImageGenerationProviderPreferencesOnlyItem... values) {
            Json.put(json, "only", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code only}. List of provider slugs to allow. If provided, this list is merged with your account-wide allowed provider settings for this request. */
        public Builder only(String... values) {
            Json.put(json, "only", java.util.Arrays.stream(values).map(ImageGenerationProviderPreferencesOnlyItem::of).toList());
            return this;
        }

        /** Adds one entry to {@code only}. List of provider slugs to allow. If provided, this list is merged with your account-wide allowed provider settings for this request. */
        public Builder addOnly(ImageGenerationProviderPreferencesOnlyItem value) {
            Json.add(json, "only", value);
            return this;
        }

        /** Adds one entry to {@code only}. List of provider slugs to allow. If provided, this list is merged with your account-wide allowed provider settings for this request. */
        public Builder addOnly(ProviderName value) {
            Json.add(json, "only", ImageGenerationProviderPreferencesOnlyItem.of(value));
            return this;
        }

        /** Adds one entry to {@code only}. List of provider slugs to allow. If provided, this list is merged with your account-wide allowed provider settings for this request. */
        public Builder addOnly(String value) {
            Json.add(json, "only", ImageGenerationProviderPreferencesOnlyItem.of(value));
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
        public Builder order(List<ImageGenerationProviderPreferencesOrderItem> value) {
            Json.put(json, "order", value);
            return this;
        }

        /** Sets {@code order}. An ordered list of provider slugs. The router will attempt to use the first provider in the subset of this list that supports your requested model, and fall back to the next if it is unavailable. If no providers are available, the request will fail with an error message. */
        public Builder order(ImageGenerationProviderPreferencesOrderItem... values) {
            Json.put(json, "order", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code order}. An ordered list of provider slugs. The router will attempt to use the first provider in the subset of this list that supports your requested model, and fall back to the next if it is unavailable. If no providers are available, the request will fail with an error message. */
        public Builder order(String... values) {
            Json.put(json, "order", java.util.Arrays.stream(values).map(ImageGenerationProviderPreferencesOrderItem::of).toList());
            return this;
        }

        /** Adds one entry to {@code order}. An ordered list of provider slugs. The router will attempt to use the first provider in the subset of this list that supports your requested model, and fall back to the next if it is unavailable. If no providers are available, the request will fail with an error message. */
        public Builder addOrder(ImageGenerationProviderPreferencesOrderItem value) {
            Json.add(json, "order", value);
            return this;
        }

        /** Adds one entry to {@code order}. An ordered list of provider slugs. The router will attempt to use the first provider in the subset of this list that supports your requested model, and fall back to the next if it is unavailable. If no providers are available, the request will fail with an error message. */
        public Builder addOrder(ProviderName value) {
            Json.add(json, "order", ImageGenerationProviderPreferencesOrderItem.of(value));
            return this;
        }

        /** Adds one entry to {@code order}. An ordered list of provider slugs. The router will attempt to use the first provider in the subset of this list that supports your requested model, and fall back to the next if it is unavailable. If no providers are available, the request will fail with an error message. */
        public Builder addOrder(String value) {
            Json.add(json, "order", ImageGenerationProviderPreferencesOrderItem.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code order}. */
        public Builder orderNull() {
            json.put("order", JSONObject.NULL);
            return this;
        }

        /** Sets {@code sort}.  */
        public Builder sort(ImageGenerationProviderPreferencesSort value) {
            Json.put(json, "sort", value);
            return this;
        }

        /** Sets {@code sort}.  */
        public Builder sort(ProviderSort value) {
            Json.put(json, "sort", ImageGenerationProviderPreferencesSort.of(value));
            return this;
        }

        /** Sets {@code sort}.  */
        public Builder sort(ProviderSortConfig value) {
            Json.put(json, "sort", ImageGenerationProviderPreferencesSort.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code sort}. */
        public Builder sortNull() {
            json.put("sort", JSONObject.NULL);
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

        public ImageGenerationProviderPreferences build() {

            return of(Json.copy(json));
        }
    }
}

package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Provider routing preferences (order, allow_fallbacks, only, ignore), request-level data policy (zdr, data_collection) and provider-specific passthrough configuration. Sorting by price, latency, or throughput and automatic retry fallbacks are not supported. No video endpoint currently offers Zero Data Retention, so `zdr: true` fails routing.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class VideoGenerationRequestProvider extends JsonValue {

    private VideoGenerationRequestProvider(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VideoGenerationRequestProvider of(Object raw) {
        return raw == null ? null : new VideoGenerationRequestProvider(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Whether to allow routing to providers outside `provider.order` when none of the listed providers is eligible. Video generation submits to one endpoint and is not retried on a backup provider if submission fails. Setting `false` with `provider.order` fails with a routing 404 if none of the listed providers can serve the request.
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
    public List<VideoGenerationRequestProviderIgnoreItem> ignore() {
        return getList("ignore", Json.list(VideoGenerationRequestProviderIgnoreItem::of));
    }

    /**
     * List of provider slugs to allow. If provided, this list is merged with your account-wide allowed provider settings for this request.
     *
     * @return JSON field {@code only}, {@code null} (a list or map: empty) when absent
     */
    public List<VideoGenerationRequestProviderOnlyItem> only() {
        return getList("only", Json.list(VideoGenerationRequestProviderOnlyItem::of));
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
     * An ordered list of provider slugs to prefer when choosing an eligible video endpoint. The request is submitted to one endpoint and is not retried on another provider if submission fails.
     *
     * @return JSON field {@code order}, {@code null} (a list or map: empty) when absent
     */
    public List<VideoGenerationRequestProviderOrderItem> order() {
        return getList("order", Json.list(VideoGenerationRequestProviderOrderItem::of));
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

        /** Sets {@code allow_fallbacks}. Whether to allow routing to providers outside `provider.order` when none of the listed providers is eligible. Video generation submits to one endpoint and is not retried on a backup provider if submission fails. Setting `false` with `provider.order` fails with a routing 404 if none of the listed providers can serve the request. */
        public Builder allowFallbacks(Boolean value) {
            Json.put(json, "allow_fallbacks", value);
            return this;
        }

        /** Sets {@code allow_fallbacks}. Whether to allow routing to providers outside `provider.order` when none of the listed providers is eligible. Video generation submits to one endpoint and is not retried on a backup provider if submission fails. Setting `false` with `provider.order` fails with a routing 404 if none of the listed providers can serve the request. */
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
        public Builder ignore(List<VideoGenerationRequestProviderIgnoreItem> value) {
            Json.put(json, "ignore", value);
            return this;
        }

        /** Sets {@code ignore}. List of provider slugs to ignore. If provided, this list is merged with your account-wide ignored provider settings for this request. */
        public Builder ignore(VideoGenerationRequestProviderIgnoreItem... values) {
            Json.put(json, "ignore", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code ignore}. List of provider slugs to ignore. If provided, this list is merged with your account-wide ignored provider settings for this request. */
        public Builder ignore(String... values) {
            Json.put(json, "ignore", java.util.Arrays.stream(values).map(VideoGenerationRequestProviderIgnoreItem::of).toList());
            return this;
        }

        /** Adds one entry to {@code ignore}. List of provider slugs to ignore. If provided, this list is merged with your account-wide ignored provider settings for this request. */
        public Builder addIgnore(VideoGenerationRequestProviderIgnoreItem value) {
            Json.add(json, "ignore", value);
            return this;
        }

        /** Adds one entry to {@code ignore}. List of provider slugs to ignore. If provided, this list is merged with your account-wide ignored provider settings for this request. */
        public Builder addIgnore(ProviderName value) {
            Json.add(json, "ignore", VideoGenerationRequestProviderIgnoreItem.of(value));
            return this;
        }

        /** Adds one entry to {@code ignore}. List of provider slugs to ignore. If provided, this list is merged with your account-wide ignored provider settings for this request. */
        public Builder addIgnore(String value) {
            Json.add(json, "ignore", VideoGenerationRequestProviderIgnoreItem.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code ignore}. */
        public Builder ignoreNull() {
            json.put("ignore", JSONObject.NULL);
            return this;
        }

        /** Sets {@code only}. List of provider slugs to allow. If provided, this list is merged with your account-wide allowed provider settings for this request. */
        public Builder only(List<VideoGenerationRequestProviderOnlyItem> value) {
            Json.put(json, "only", value);
            return this;
        }

        /** Sets {@code only}. List of provider slugs to allow. If provided, this list is merged with your account-wide allowed provider settings for this request. */
        public Builder only(VideoGenerationRequestProviderOnlyItem... values) {
            Json.put(json, "only", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code only}. List of provider slugs to allow. If provided, this list is merged with your account-wide allowed provider settings for this request. */
        public Builder only(String... values) {
            Json.put(json, "only", java.util.Arrays.stream(values).map(VideoGenerationRequestProviderOnlyItem::of).toList());
            return this;
        }

        /** Adds one entry to {@code only}. List of provider slugs to allow. If provided, this list is merged with your account-wide allowed provider settings for this request. */
        public Builder addOnly(VideoGenerationRequestProviderOnlyItem value) {
            Json.add(json, "only", value);
            return this;
        }

        /** Adds one entry to {@code only}. List of provider slugs to allow. If provided, this list is merged with your account-wide allowed provider settings for this request. */
        public Builder addOnly(ProviderName value) {
            Json.add(json, "only", VideoGenerationRequestProviderOnlyItem.of(value));
            return this;
        }

        /** Adds one entry to {@code only}. List of provider slugs to allow. If provided, this list is merged with your account-wide allowed provider settings for this request. */
        public Builder addOnly(String value) {
            Json.add(json, "only", VideoGenerationRequestProviderOnlyItem.of(value));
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

        /** Sets {@code order}. An ordered list of provider slugs to prefer when choosing an eligible video endpoint. The request is submitted to one endpoint and is not retried on another provider if submission fails. */
        public Builder order(List<VideoGenerationRequestProviderOrderItem> value) {
            Json.put(json, "order", value);
            return this;
        }

        /** Sets {@code order}. An ordered list of provider slugs to prefer when choosing an eligible video endpoint. The request is submitted to one endpoint and is not retried on another provider if submission fails. */
        public Builder order(VideoGenerationRequestProviderOrderItem... values) {
            Json.put(json, "order", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code order}. An ordered list of provider slugs to prefer when choosing an eligible video endpoint. The request is submitted to one endpoint and is not retried on another provider if submission fails. */
        public Builder order(String... values) {
            Json.put(json, "order", java.util.Arrays.stream(values).map(VideoGenerationRequestProviderOrderItem::of).toList());
            return this;
        }

        /** Adds one entry to {@code order}. An ordered list of provider slugs to prefer when choosing an eligible video endpoint. The request is submitted to one endpoint and is not retried on another provider if submission fails. */
        public Builder addOrder(VideoGenerationRequestProviderOrderItem value) {
            Json.add(json, "order", value);
            return this;
        }

        /** Adds one entry to {@code order}. An ordered list of provider slugs to prefer when choosing an eligible video endpoint. The request is submitted to one endpoint and is not retried on another provider if submission fails. */
        public Builder addOrder(ProviderName value) {
            Json.add(json, "order", VideoGenerationRequestProviderOrderItem.of(value));
            return this;
        }

        /** Adds one entry to {@code order}. An ordered list of provider slugs to prefer when choosing an eligible video endpoint. The request is submitted to one endpoint and is not retried on another provider if submission fails. */
        public Builder addOrder(String value) {
            Json.add(json, "order", VideoGenerationRequestProviderOrderItem.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code order}. */
        public Builder orderNull() {
            json.put("order", JSONObject.NULL);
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

        public VideoGenerationRequestProvider build() {

            return of(Json.copy(json));
        }
    }
}

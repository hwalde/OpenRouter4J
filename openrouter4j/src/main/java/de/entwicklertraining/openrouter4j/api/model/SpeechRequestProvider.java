package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Provider configuration: provider routing preferences (`order`, `only`, `ignore`, `allow_fallbacks`), data policy routing preferences (`zdr`, `data_collection`) and provider-specific passthrough options
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class SpeechRequestProvider extends JsonValue {

    private SpeechRequestProvider(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SpeechRequestProvider of(Object raw) {
        return raw == null ? null : new SpeechRequestProvider(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Whether to allow backup providers to serve requests
     * - true: (default) when the primary provider (or your custom providers in "order") is unavailable, use the next best provider.
     * - false: use only the primary/custom provider, and return the upstream error if it's unavailable.
     *
     * @return JSON field {@code allow_fallbacks}, or {@code null} when absent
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
     * @return JSON field {@code data_collection}, or {@code null} when absent
     */
    public String dataCollection() {
        return get("data_collection", Json::string);
    }

    /**
     * List of provider slugs to ignore. If provided, this list is merged with your account-wide ignored provider settings for this request.
     *
     * @return JSON field {@code ignore}, or {@code null} when absent
     */
    public List<SpeechRequestProviderIgnoreItem> ignore() {
        return get("ignore", Json.list(SpeechRequestProviderIgnoreItem::of));
    }

    /**
     * List of provider slugs to allow. If provided, this list is merged with your account-wide allowed provider settings for this request.
     *
     * @return JSON field {@code only}, or {@code null} when absent
     */
    public List<SpeechRequestProviderOnlyItem> only() {
        return get("only", Json.list(SpeechRequestProviderOnlyItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code options}, or {@code null} when absent
     */
    public ProviderOptions options() {
        return get("options", ProviderOptions::of);
    }

    /**
     * An ordered list of provider slugs. The router will attempt to use the first provider in the subset of this list that supports your requested model, and fall back to the next if it is unavailable. If no providers are available, the request will fail with an error message.
     *
     * @return JSON field {@code order}, or {@code null} when absent
     */
    public List<SpeechRequestProviderOrderItem> order() {
        return get("order", Json.list(SpeechRequestProviderOrderItem::of));
    }

    /**
     * Whether to restrict routing to only ZDR (Zero Data Retention) endpoints. When true, only endpoints that do not retain prompts will be used.
     *
     * @return JSON field {@code zdr}, or {@code null} when absent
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

        /** Sets {@code ignore}. List of provider slugs to ignore. If provided, this list is merged with your account-wide ignored provider settings for this request. */
        public Builder ignore(List<SpeechRequestProviderIgnoreItem> value) {
            Json.put(json, "ignore", value);
            return this;
        }

        /** Sets {@code ignore}. List of provider slugs to ignore. If provided, this list is merged with your account-wide ignored provider settings for this request. */
        public Builder ignore(SpeechRequestProviderIgnoreItem... values) {
            Json.put(json, "ignore", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code ignore}. List of provider slugs to ignore. If provided, this list is merged with your account-wide ignored provider settings for this request. */
        public Builder ignore(String... values) {
            Json.put(json, "ignore", java.util.Arrays.stream(values).map(SpeechRequestProviderIgnoreItem::of).toList());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code ignore}. */
        public Builder ignoreNull() {
            json.put("ignore", JSONObject.NULL);
            return this;
        }

        /** Sets {@code only}. List of provider slugs to allow. If provided, this list is merged with your account-wide allowed provider settings for this request. */
        public Builder only(List<SpeechRequestProviderOnlyItem> value) {
            Json.put(json, "only", value);
            return this;
        }

        /** Sets {@code only}. List of provider slugs to allow. If provided, this list is merged with your account-wide allowed provider settings for this request. */
        public Builder only(SpeechRequestProviderOnlyItem... values) {
            Json.put(json, "only", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code only}. List of provider slugs to allow. If provided, this list is merged with your account-wide allowed provider settings for this request. */
        public Builder only(String... values) {
            Json.put(json, "only", java.util.Arrays.stream(values).map(SpeechRequestProviderOnlyItem::of).toList());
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
        public Builder order(List<SpeechRequestProviderOrderItem> value) {
            Json.put(json, "order", value);
            return this;
        }

        /** Sets {@code order}. An ordered list of provider slugs. The router will attempt to use the first provider in the subset of this list that supports your requested model, and fall back to the next if it is unavailable. If no providers are available, the request will fail with an error message. */
        public Builder order(SpeechRequestProviderOrderItem... values) {
            Json.put(json, "order", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code order}. An ordered list of provider slugs. The router will attempt to use the first provider in the subset of this list that supports your requested model, and fall back to the next if it is unavailable. If no providers are available, the request will fail with an error message. */
        public Builder order(String... values) {
            Json.put(json, "order", java.util.Arrays.stream(values).map(SpeechRequestProviderOrderItem::of).toList());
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

        public SpeechRequestProvider build() {

            return of(json);
        }
    }
}

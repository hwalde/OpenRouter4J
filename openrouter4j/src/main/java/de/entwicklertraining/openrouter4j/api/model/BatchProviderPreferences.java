package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Batch provider routing preferences. Only `provider.only` and `provider.allow_fallbacks` are supported.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class BatchProviderPreferences extends JsonValue {

    private BatchProviderPreferences(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchProviderPreferences of(Object raw) {
        return raw == null ? null : new BatchProviderPreferences(Json.wire(raw));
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
     * List of provider slugs to allow. If provided, this list is merged with your account-wide allowed provider settings for this request.
     *
     * @return JSON field {@code only}, {@code null} (a list or map: empty) when absent
     */
    public List<BatchProviderPreferencesOnlyItem> only() {
        return getList("only", Json.list(BatchProviderPreferencesOnlyItem::of));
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

        /** Sets {@code only}. List of provider slugs to allow. If provided, this list is merged with your account-wide allowed provider settings for this request. */
        public Builder only(List<BatchProviderPreferencesOnlyItem> value) {
            Json.put(json, "only", value);
            return this;
        }

        /** Sets {@code only}. List of provider slugs to allow. If provided, this list is merged with your account-wide allowed provider settings for this request. */
        public Builder only(BatchProviderPreferencesOnlyItem... values) {
            Json.put(json, "only", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code only}. List of provider slugs to allow. If provided, this list is merged with your account-wide allowed provider settings for this request. */
        public Builder only(String... values) {
            Json.put(json, "only", java.util.Arrays.stream(values).map(BatchProviderPreferencesOnlyItem::of).toList());
            return this;
        }

        /** Adds one entry to {@code only}. List of provider slugs to allow. If provided, this list is merged with your account-wide allowed provider settings for this request. */
        public Builder addOnly(BatchProviderPreferencesOnlyItem value) {
            Json.add(json, "only", value);
            return this;
        }

        /** Adds one entry to {@code only}. List of provider slugs to allow. If provided, this list is merged with your account-wide allowed provider settings for this request. */
        public Builder addOnly(ProviderName value) {
            Json.add(json, "only", BatchProviderPreferencesOnlyItem.of(value));
            return this;
        }

        /** Adds one entry to {@code only}. List of provider slugs to allow. If provided, this list is merged with your account-wide allowed provider settings for this request. */
        public Builder addOnly(String value) {
            Json.add(json, "only", BatchProviderPreferencesOnlyItem.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code only}. */
        public Builder onlyNull() {
            json.put("only", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BatchProviderPreferences build() {

            return of(Json.copy(json));
        }
    }
}

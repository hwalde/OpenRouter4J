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
public final class MessagesRequestToolsItemAdvisor20260301 extends JsonValue {

    private MessagesRequestToolsItemAdvisor20260301(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesRequestToolsItemAdvisor20260301 of(Object raw) {
        return raw == null ? null : new MessagesRequestToolsItemAdvisor20260301(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "name", "advisor") && Json.is(raw, "type", "advisor_20260301") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code allowed_callers}, {@code null} (a list or map: empty) when absent
     */
    public List<String> allowedCallers() {
        return getList("allowed_callers", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code cache_control}, {@code null} (a list or map: empty) when absent
     */
    public AnthropicCacheControlDirective cacheControl() {
        return get("cache_control", AnthropicCacheControlDirective::of);
    }

    /**
     *
     *
     * @return JSON field {@code caching}, {@code null} (a list or map: empty) when absent
     */
    public AnthropicCacheControlDirective caching() {
        return get("caching", AnthropicCacheControlDirective::of);
    }

    /**
     *
     *
     * @return JSON field {@code defer_loading}, {@code null} (a list or map: empty) when absent
     */
    public Boolean deferLoading() {
        return get("defer_loading", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code max_uses}, {@code null} (a list or map: empty) when absent
     */
    public Long maxUses() {
        return get("max_uses", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code model}, {@code null} (a list or map: empty) when absent
     */
    public String model() {
        return get("model", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("name", "advisor");
            json.put("type", "advisor_20260301");
        }

        /** Sets {@code allowed_callers}.  */
        public Builder allowedCallers(List<String> value) {
            Json.put(json, "allowed_callers", value);
            return this;
        }

        /** Sets {@code allowed_callers}.  */
        public Builder allowedCallers(String... values) {
            Json.put(json, "allowed_callers", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code allowed_callers}.  */
        public Builder addAllowedCaller(String value) {
            Json.add(json, "allowed_callers", value);
            return this;
        }

        /** Sets {@code cache_control}.  */
        public Builder cacheControl(AnthropicCacheControlDirective value) {
            Json.put(json, "cache_control", value);
            return this;
        }

        /** Sets {@code cache_control}.  */
        public Builder cacheControl(UnaryOperator<AnthropicCacheControlDirective.Builder> spec) {
            Json.put(json, "cache_control", spec.apply(AnthropicCacheControlDirective.builder()).build());
            return this;
        }

        /** Sets {@code caching}.  */
        public Builder caching(AnthropicCacheControlDirective value) {
            Json.put(json, "caching", value);
            return this;
        }

        /** Sets {@code caching}.  */
        public Builder caching(UnaryOperator<AnthropicCacheControlDirective.Builder> spec) {
            Json.put(json, "caching", spec.apply(AnthropicCacheControlDirective.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code caching}. */
        public Builder cachingNull() {
            json.put("caching", JSONObject.NULL);
            return this;
        }

        /** Sets {@code defer_loading}.  */
        public Builder deferLoading(Boolean value) {
            Json.put(json, "defer_loading", value);
            return this;
        }

        /** Sets {@code defer_loading}.  */
        public Builder deferLoading(boolean value) {
            Json.put(json, "defer_loading", value);
            return this;
        }

        /** Sets {@code max_uses}.  */
        public Builder maxUses(Long value) {
            Json.put(json, "max_uses", value);
            return this;
        }

        /** Sets {@code max_uses}.  */
        public Builder maxUses(long value) {
            Json.put(json, "max_uses", value);
            return this;
        }

        /** Sets {@code model}.  */
        public Builder model(String value) {
            Json.put(json, "model", value);
            return this;
        }

        /** Sets {@code name}.  */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public MessagesRequestToolsItemAdvisor20260301 build() {

            Json.require(json, "model");

            Json.require(json, "name");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

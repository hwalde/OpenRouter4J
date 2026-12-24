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
public final class MessagesRequestToolsItemWebSearch20260209 extends JsonValue {

    private MessagesRequestToolsItemWebSearch20260209(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesRequestToolsItemWebSearch20260209 of(Object raw) {
        return raw == null ? null : new MessagesRequestToolsItemWebSearch20260209(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "name", "web_search") && Json.is(raw, "type", "web_search_20260209") && raw != null;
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
     * @return JSON field {@code allowed_domains}, {@code null} (a list or map: empty) when absent
     */
    public List<String> allowedDomains() {
        return getList("allowed_domains", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code blocked_domains}, {@code null} (a list or map: empty) when absent
     */
    public List<String> blockedDomains() {
        return getList("blocked_domains", Json.list(Json::string));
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
     * @return JSON field {@code max_uses}, {@code null} (a list or map: empty) when absent
     */
    public Long maxUses() {
        return get("max_uses", Json::integer);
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

    /**
     *
     *
     * @return JSON field {@code user_location}, {@code null} (a list or map: empty) when absent
     */
    public AnthropicWebSearchToolUserLocation userLocation() {
        return get("user_location", AnthropicWebSearchToolUserLocation::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("name", "web_search");
            json.put("type", "web_search_20260209");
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

        /** Sets {@code allowed_domains}.  */
        public Builder allowedDomains(List<String> value) {
            Json.put(json, "allowed_domains", value);
            return this;
        }

        /** Sets {@code allowed_domains}.  */
        public Builder allowedDomains(String... values) {
            Json.put(json, "allowed_domains", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code allowed_domains}.  */
        public Builder addAllowedDomain(String value) {
            Json.add(json, "allowed_domains", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code allowed_domains}. */
        public Builder allowedDomainsNull() {
            json.put("allowed_domains", JSONObject.NULL);
            return this;
        }

        /** Sets {@code blocked_domains}.  */
        public Builder blockedDomains(List<String> value) {
            Json.put(json, "blocked_domains", value);
            return this;
        }

        /** Sets {@code blocked_domains}.  */
        public Builder blockedDomains(String... values) {
            Json.put(json, "blocked_domains", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code blocked_domains}.  */
        public Builder addBlockedDomain(String value) {
            Json.add(json, "blocked_domains", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code blocked_domains}. */
        public Builder blockedDomainsNull() {
            json.put("blocked_domains", JSONObject.NULL);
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

        /** Sends an explicit JSON {@code null} for {@code max_uses}. */
        public Builder maxUsesNull() {
            json.put("max_uses", JSONObject.NULL);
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

        /** Sets {@code user_location}.  */
        public Builder userLocation(AnthropicWebSearchToolUserLocation value) {
            Json.put(json, "user_location", value);
            return this;
        }

        /** Sets {@code user_location}.  */
        public Builder userLocation(UnaryOperator<AnthropicWebSearchToolUserLocation.Builder> spec) {
            Json.put(json, "user_location", spec.apply(AnthropicWebSearchToolUserLocation.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code user_location}. */
        public Builder userLocationNull() {
            json.put("user_location", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public MessagesRequestToolsItemWebSearch20260209 build() {

            Json.require(json, "name");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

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
public final class AnthropicToolSearchToolRegex extends JsonValue {

    private AnthropicToolSearchToolRegex(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicToolSearchToolRegex of(Object raw) {
        return raw == null ? null : new AnthropicToolSearchToolRegex(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "name", "tool_search_tool_regex") && Json.is(raw, "type", "tool_search_tool_regex_20251119", "tool_search_tool_regex") && raw != null;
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
     * @return JSON field {@code defer_loading}, {@code null} (a list or map: empty) when absent
     */
    public Boolean deferLoading() {
        return get("defer_loading", Json::bool);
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
     * @return JSON field {@code strict}, {@code null} (a list or map: empty) when absent
     */
    public Boolean strict() {
        return get("strict", Json::bool);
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
            json.put("name", "tool_search_tool_regex");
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

        /** Sets {@code name}.  */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code strict}.  */
        public Builder strict(Boolean value) {
            Json.put(json, "strict", value);
            return this;
        }

        /** Sets {@code strict}.  */
        public Builder strict(boolean value) {
            Json.put(json, "strict", value);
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

        public AnthropicToolSearchToolRegex build() {

            Json.require(json, "name");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

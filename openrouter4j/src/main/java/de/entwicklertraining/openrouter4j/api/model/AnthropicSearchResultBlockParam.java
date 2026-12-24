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
public final class AnthropicSearchResultBlockParam extends JsonValue {

    private AnthropicSearchResultBlockParam(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicSearchResultBlockParam of(Object raw) {
        return raw == null ? null : new AnthropicSearchResultBlockParam(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "search_result") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code cache_control}, or {@code null} when absent
     */
    public AnthropicCacheControlDirective cacheControl() {
        return get("cache_control", AnthropicCacheControlDirective::of);
    }

    /**
     *
     *
     * @return JSON field {@code citations}, or {@code null} when absent
     */
    public AnthropicSearchResultBlockParamCitations citations() {
        return get("citations", AnthropicSearchResultBlockParamCitations::of);
    }

    /**
     *
     *
     * @return JSON field {@code content}, or {@code null} when absent
     */
    public List<AnthropicTextBlockParam> content() {
        return get("content", Json.list(AnthropicTextBlockParam::of));
    }

    /**
     *
     *
     * @return JSON field {@code source}, or {@code null} when absent
     */
    public String source() {
        return get("source", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code title}, or {@code null} when absent
     */
    public String title() {
        return get("title", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code type}, or {@code null} when absent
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
            json.put("type", "search_result");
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

        /** Sets {@code citations}.  */
        public Builder citations(AnthropicSearchResultBlockParamCitations value) {
            Json.put(json, "citations", value);
            return this;
        }

        /** Sets {@code citations}.  */
        public Builder citations(UnaryOperator<AnthropicSearchResultBlockParamCitations.Builder> spec) {
            Json.put(json, "citations", spec.apply(AnthropicSearchResultBlockParamCitations.builder()).build());
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(List<AnthropicTextBlockParam> value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(AnthropicTextBlockParam... values) {
            Json.put(json, "content", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code source}.  */
        public Builder source(String value) {
            Json.put(json, "source", value);
            return this;
        }

        /** Sets {@code title}.  */
        public Builder title(String value) {
            Json.put(json, "title", value);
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

        public AnthropicSearchResultBlockParam build() {

            Json.require(json, "content");

            Json.require(json, "source");

            Json.require(json, "title");

            Json.require(json, "type");

            return of(json);
        }
    }
}

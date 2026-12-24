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
public final class WebFetchPlugin extends JsonValue {

    private WebFetchPlugin(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static WebFetchPlugin of(Object raw) {
        return raw == null ? null : new WebFetchPlugin(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "id", "web-fetch") && raw != null;
    }

    /**
     * Only fetch from these domains.
     *
     * @return JSON field {@code allowed_domains}, or {@code null} when absent
     */
    public List<String> allowedDomains() {
        return get("allowed_domains", Json.list(Json::string));
    }

    /**
     * Never fetch from these domains.
     *
     * @return JSON field {@code blocked_domains}, or {@code null} when absent
     */
    public List<String> blockedDomains() {
        return get("blocked_domains", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code id}, or {@code null} when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * Maximum content length in approximate tokens. Content exceeding this limit is truncated.
     *
     * @return JSON field {@code max_content_tokens}, or {@code null} when absent
     */
    public Long maxContentTokens() {
        return get("max_content_tokens", Json::integer);
    }

    /**
     * Maximum number of web fetches per request. Once exceeded, the tool returns an error.
     *
     * @return JSON field {@code max_uses}, or {@code null} when absent
     */
    public Long maxUses() {
        return get("max_uses", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("id", "web-fetch");
        }

        /** Sets {@code allowed_domains}. Only fetch from these domains. */
        public Builder allowedDomains(List<String> value) {
            Json.put(json, "allowed_domains", value);
            return this;
        }

        /** Sets {@code allowed_domains}. Only fetch from these domains. */
        public Builder allowedDomains(String... values) {
            Json.put(json, "allowed_domains", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code blocked_domains}. Never fetch from these domains. */
        public Builder blockedDomains(List<String> value) {
            Json.put(json, "blocked_domains", value);
            return this;
        }

        /** Sets {@code blocked_domains}. Never fetch from these domains. */
        public Builder blockedDomains(String... values) {
            Json.put(json, "blocked_domains", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code max_content_tokens}. Maximum content length in approximate tokens. Content exceeding this limit is truncated. */
        public Builder maxContentTokens(Long value) {
            Json.put(json, "max_content_tokens", value);
            return this;
        }

        /** Sets {@code max_content_tokens}. Maximum content length in approximate tokens. Content exceeding this limit is truncated. */
        public Builder maxContentTokens(long value) {
            Json.put(json, "max_content_tokens", value);
            return this;
        }

        /** Sets {@code max_uses}. Maximum number of web fetches per request. Once exceeded, the tool returns an error. */
        public Builder maxUses(Long value) {
            Json.put(json, "max_uses", value);
            return this;
        }

        /** Sets {@code max_uses}. Maximum number of web fetches per request. Once exceeded, the tool returns an error. */
        public Builder maxUses(long value) {
            Json.put(json, "max_uses", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public WebFetchPlugin build() {

            Json.require(json, "id");

            return of(json);
        }
    }
}

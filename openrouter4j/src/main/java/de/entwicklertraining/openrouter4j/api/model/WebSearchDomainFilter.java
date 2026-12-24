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
public final class WebSearchDomainFilter extends JsonValue {

    private WebSearchDomainFilter(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static WebSearchDomainFilter of(Object raw) {
        return raw == null ? null : new WebSearchDomainFilter(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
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
     * @return JSON field {@code excluded_domains}, {@code null} (a list or map: empty) when absent
     */
    public List<String> excludedDomains() {
        return getList("excluded_domains", Json.list(Json::string));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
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

        /** Sets {@code excluded_domains}.  */
        public Builder excludedDomains(List<String> value) {
            Json.put(json, "excluded_domains", value);
            return this;
        }

        /** Sets {@code excluded_domains}.  */
        public Builder excludedDomains(String... values) {
            Json.put(json, "excluded_domains", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code excluded_domains}.  */
        public Builder addExcludedDomain(String value) {
            Json.add(json, "excluded_domains", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code excluded_domains}. */
        public Builder excludedDomainsNull() {
            json.put("excluded_domains", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public WebSearchDomainFilter build() {

            return of(Json.copy(json));
        }
    }
}

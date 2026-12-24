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
public final class ListProvidersResultDataItem extends JsonValue {

    private ListProvidersResultDataItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ListProvidersResultDataItem of(Object raw) {
        return raw == null ? null : new ListProvidersResultDataItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "name") && Json.has(raw, "privacy_policy_url") && Json.has(raw, "slug") && raw != null;
    }

    /**
     * ISO 3166-1 Alpha-2 country codes of the provider datacenter locations
     *
     * @return JSON field {@code datacenters}, {@code null} (a list or map: empty) when absent
     */
    public List<String> datacenters() {
        return getList("datacenters", Json.list(Json::string));
    }

    /**
     * ISO 3166-1 Alpha-2 country code of the provider headquarters
     *
     * @return JSON field {@code headquarters}, {@code null} (a list or map: empty) when absent
     */
    public String headquarters() {
        return get("headquarters", Json::string);
    }

    /**
     * Display name of the provider
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     * URL to the provider's privacy policy
     *
     * @return JSON field {@code privacy_policy_url}, {@code null} (a list or map: empty) when absent
     */
    public String privacyPolicyUrl() {
        return get("privacy_policy_url", Json::string);
    }

    /**
     * URL-friendly identifier for the provider
     *
     * @return JSON field {@code slug}, {@code null} (a list or map: empty) when absent
     */
    public String slug() {
        return get("slug", Json::string);
    }

    /**
     * URL to the provider's status page
     *
     * @return JSON field {@code status_page_url}, {@code null} (a list or map: empty) when absent
     */
    public String statusPageUrl() {
        return get("status_page_url", Json::string);
    }

    /**
     * URL to the provider's terms of service
     *
     * @return JSON field {@code terms_of_service_url}, {@code null} (a list or map: empty) when absent
     */
    public String termsOfServiceUrl() {
        return get("terms_of_service_url", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code datacenters}. ISO 3166-1 Alpha-2 country codes of the provider datacenter locations */
        public Builder datacenters(List<String> value) {
            Json.put(json, "datacenters", value);
            return this;
        }

        /** Sets {@code datacenters}. ISO 3166-1 Alpha-2 country codes of the provider datacenter locations */
        public Builder datacenters(String... values) {
            Json.put(json, "datacenters", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code datacenters}. ISO 3166-1 Alpha-2 country codes of the provider datacenter locations */
        public Builder addDatacenter(String value) {
            Json.add(json, "datacenters", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code datacenters}. */
        public Builder datacentersNull() {
            json.put("datacenters", JSONObject.NULL);
            return this;
        }

        /** Sets {@code headquarters}. ISO 3166-1 Alpha-2 country code of the provider headquarters */
        public Builder headquarters(String value) {
            Json.put(json, "headquarters", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code headquarters}. */
        public Builder headquartersNull() {
            json.put("headquarters", JSONObject.NULL);
            return this;
        }

        /** Sets {@code name}. Display name of the provider */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code privacy_policy_url}. URL to the provider's privacy policy */
        public Builder privacyPolicyUrl(String value) {
            Json.put(json, "privacy_policy_url", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code privacy_policy_url}. */
        public Builder privacyPolicyUrlNull() {
            json.put("privacy_policy_url", JSONObject.NULL);
            return this;
        }

        /** Sets {@code slug}. URL-friendly identifier for the provider */
        public Builder slug(String value) {
            Json.put(json, "slug", value);
            return this;
        }

        /** Sets {@code status_page_url}. URL to the provider's status page */
        public Builder statusPageUrl(String value) {
            Json.put(json, "status_page_url", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code status_page_url}. */
        public Builder statusPageUrlNull() {
            json.put("status_page_url", JSONObject.NULL);
            return this;
        }

        /** Sets {@code terms_of_service_url}. URL to the provider's terms of service */
        public Builder termsOfServiceUrl(String value) {
            Json.put(json, "terms_of_service_url", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code terms_of_service_url}. */
        public Builder termsOfServiceUrlNull() {
            json.put("terms_of_service_url", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ListProvidersResultDataItem build() {

            Json.require(json, "name");

            Json.require(json, "privacy_policy_url");

            Json.require(json, "slug");

            return of(Json.copy(json));
        }
    }
}

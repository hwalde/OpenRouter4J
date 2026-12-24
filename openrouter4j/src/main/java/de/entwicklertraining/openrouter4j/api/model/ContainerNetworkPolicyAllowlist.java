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
public final class ContainerNetworkPolicyAllowlist extends JsonValue {

    private ContainerNetworkPolicyAllowlist(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ContainerNetworkPolicyAllowlist of(Object raw) {
        return raw == null ? null : new ContainerNetworkPolicyAllowlist(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "allowlist") && raw != null;
    }

    /**
     * Hostnames the container may reach over ports 80/443 (max 50). Entries are lowercase hostnames or glob patterns where * matches any run of characters (e.g. *.example.com). An exact hostname does not cover its subdomains — use a glob or list each hostname. pip needs both pypi.org and files.pythonhosted.org (or *.pythonhosted.org).
     *
     * @return JSON field {@code allowed_domains}, {@code null} (a list or map: empty) when absent
     */
    public List<String> allowedDomains() {
        return getList("allowed_domains", Json.list(Json::string));
    }

    /**
     * Outbound access restricted to the listed domains.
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
            json.put("type", "allowlist");
        }

        /** Sets {@code allowed_domains}. Hostnames the container may reach over ports 80/443 (max 50). Entries are lowercase hostnames or glob patterns where * matches any run of characters (e.g. *.example.com). An exact hostname does not cover its subdomains — use a glob or list each hostname. pip needs both pypi.org and files.pythonhosted.org (or *.pythonhosted.org). */
        public Builder allowedDomains(List<String> value) {
            Json.put(json, "allowed_domains", value);
            return this;
        }

        /** Sets {@code allowed_domains}. Hostnames the container may reach over ports 80/443 (max 50). Entries are lowercase hostnames or glob patterns where * matches any run of characters (e.g. *.example.com). An exact hostname does not cover its subdomains — use a glob or list each hostname. pip needs both pypi.org and files.pythonhosted.org (or *.pythonhosted.org). */
        public Builder allowedDomains(String... values) {
            Json.put(json, "allowed_domains", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code allowed_domains}. Hostnames the container may reach over ports 80/443 (max 50). Entries are lowercase hostnames or glob patterns where * matches any run of characters (e.g. *.example.com). An exact hostname does not cover its subdomains — use a glob or list each hostname. pip needs both pypi.org and files.pythonhosted.org (or *.pythonhosted.org). */
        public Builder addAllowedDomain(String value) {
            Json.add(json, "allowed_domains", value);
            return this;
        }

        /** Sets {@code type}. Outbound access restricted to the listed domains. */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ContainerNetworkPolicyAllowlist build() {

            Json.require(json, "allowed_domains");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}

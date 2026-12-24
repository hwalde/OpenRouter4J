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
public final class VaultRoutingTableGoogleAccountsItem extends JsonValue {

    private VaultRoutingTableGoogleAccountsItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VaultRoutingTableGoogleAccountsItem of(Object raw) {
        return raw == null ? null : new VaultRoutingTableGoogleAccountsItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "delegated_capabilities") && Json.has(raw, "email") && Json.has(raw, "holds_grant") && Json.has(raw, "is_delegated_to_intern") && Json.has(raw, "scope") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code delegated_capabilities}, {@code null} (a list or map: empty) when absent
     */
    public List<String> delegatedCapabilities() {
        return getList("delegated_capabilities", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code email}, {@code null} (a list or map: empty) when absent
     */
    public String email() {
        return get("email", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code holds_grant}, {@code null} (a list or map: empty) when absent
     */
    public Boolean holdsGrant() {
        return get("holds_grant", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code is_delegated_to_intern}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isDelegatedToIntern() {
        return get("is_delegated_to_intern", Json::bool);
    }

    /**
     * `workspace` applies to every intern of the workspace; `intern` to this intern alone.
     *
     * @return JSON field {@code scope}, {@code null} (a list or map: empty) when absent
     */
    public String scope() {
        return get("scope", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code delegated_capabilities}.  */
        public Builder delegatedCapabilities(List<String> value) {
            Json.put(json, "delegated_capabilities", value);
            return this;
        }

        /** Sets {@code delegated_capabilities}.  */
        public Builder delegatedCapabilities(String... values) {
            Json.put(json, "delegated_capabilities", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code delegated_capabilities}.  */
        public Builder addDelegatedCapability(String value) {
            Json.add(json, "delegated_capabilities", value);
            return this;
        }

        /** Sets {@code email}.  */
        public Builder email(String value) {
            Json.put(json, "email", value);
            return this;
        }

        /** Sets {@code holds_grant}.  */
        public Builder holdsGrant(Boolean value) {
            Json.put(json, "holds_grant", value);
            return this;
        }

        /** Sets {@code holds_grant}.  */
        public Builder holdsGrant(boolean value) {
            Json.put(json, "holds_grant", value);
            return this;
        }

        /** Sets {@code is_delegated_to_intern}.  */
        public Builder isDelegatedToIntern(Boolean value) {
            Json.put(json, "is_delegated_to_intern", value);
            return this;
        }

        /** Sets {@code is_delegated_to_intern}.  */
        public Builder isDelegatedToIntern(boolean value) {
            Json.put(json, "is_delegated_to_intern", value);
            return this;
        }

        /** Sets {@code scope}. `workspace` applies to every intern of the workspace; `intern` to this intern alone. */
        public Builder scope(String value) {
            Json.put(json, "scope", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public VaultRoutingTableGoogleAccountsItem build() {

            Json.require(json, "delegated_capabilities");

            Json.require(json, "email");

            Json.require(json, "holds_grant");

            Json.require(json, "is_delegated_to_intern");

            Json.require(json, "scope");

            return of(Json.copy(json));
        }
    }
}

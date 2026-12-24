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
public final class VaultRoutingTableGithubAppsItemInstallationsItem extends JsonValue {

    private VaultRoutingTableGithubAppsItemInstallationsItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VaultRoutingTableGithubAppsItemInstallationsItem of(Object raw) {
        return raw == null ? null : new VaultRoutingTableGithubAppsItemInstallationsItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "account") && Json.has(raw, "account_type") && Json.has(raw, "coverage") && Json.has(raw, "credential_id") && Json.has(raw, "holds_token") && Json.has(raw, "is_enabled") && Json.has(raw, "is_off_for_intern") && Json.has(raw, "shadowed_by") && raw != null;
    }

    /**
     * The account the App is installed on, as GitHub spells it.
     *
     * @return JSON field {@code account}, {@code null} (a list or map: empty) when absent
     */
    public String account() {
        return get("account", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code account_type}, {@code null} (a list or map: empty) when absent
     */
    public String accountType() {
        return get("account_type", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code coverage}, {@code null} (a list or map: empty) when absent
     */
    public VaultRoutingTableGithubAppsItemInstallationsItemCoverage coverage() {
        return get("coverage", VaultRoutingTableGithubAppsItemInstallationsItemCoverage::of);
    }

    /**
     *
     *
     * @return JSON field {@code credential_id}, {@code null} (a list or map: empty) when absent
     */
    public String credentialId() {
        return get("credential_id", Json::string);
    }

    /**
     * Whether the vault holds a current installation token to inject.
     *
     * @return JSON field {@code holds_token}, {@code null} (a list or map: empty) when absent
     */
    public Boolean holdsToken() {
        return get("holds_token", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code is_enabled}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isEnabled() {
        return get("is_enabled", Json::bool);
    }

    /**
     * The workspace turned this shared installation off or hid it for this intern.
     *
     * @return JSON field {@code is_off_for_intern}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isOffForIntern() {
        return get("is_off_for_intern", Json::bool);
    }

    /**
     * What egress uses instead of this installation for a request to its account: an earlier installation on the same account, or a token pinned to the account. Null when this installation answers.
     *
     * @return JSON field {@code shadowed_by}, {@code null} (a list or map: empty) when absent
     */
    public String shadowedBy() {
        return get("shadowed_by", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code account}. The account the App is installed on, as GitHub spells it. */
        public Builder account(String value) {
            Json.put(json, "account", value);
            return this;
        }

        /** Sets {@code account_type}.  */
        public Builder accountType(String value) {
            Json.put(json, "account_type", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code account_type}. */
        public Builder accountTypeNull() {
            json.put("account_type", JSONObject.NULL);
            return this;
        }

        /** Sets {@code coverage}.  */
        public Builder coverage(VaultRoutingTableGithubAppsItemInstallationsItemCoverage value) {
            Json.put(json, "coverage", value);
            return this;
        }

        /** Sets {@code coverage}.  */
        public Builder coverage(UnaryOperator<VaultRoutingTableGithubAppsItemInstallationsItemCoverage.Builder> spec) {
            Json.put(json, "coverage", spec.apply(VaultRoutingTableGithubAppsItemInstallationsItemCoverage.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code coverage}. */
        public Builder coverageNull() {
            json.put("coverage", JSONObject.NULL);
            return this;
        }

        /** Sets {@code credential_id}.  */
        public Builder credentialId(String value) {
            Json.put(json, "credential_id", value);
            return this;
        }

        /** Sets {@code holds_token}. Whether the vault holds a current installation token to inject. */
        public Builder holdsToken(Boolean value) {
            Json.put(json, "holds_token", value);
            return this;
        }

        /** Sets {@code holds_token}. Whether the vault holds a current installation token to inject. */
        public Builder holdsToken(boolean value) {
            Json.put(json, "holds_token", value);
            return this;
        }

        /** Sets {@code is_enabled}.  */
        public Builder isEnabled(Boolean value) {
            Json.put(json, "is_enabled", value);
            return this;
        }

        /** Sets {@code is_enabled}.  */
        public Builder isEnabled(boolean value) {
            Json.put(json, "is_enabled", value);
            return this;
        }

        /** Sets {@code is_off_for_intern}. The workspace turned this shared installation off or hid it for this intern. */
        public Builder isOffForIntern(Boolean value) {
            Json.put(json, "is_off_for_intern", value);
            return this;
        }

        /** Sets {@code is_off_for_intern}. The workspace turned this shared installation off or hid it for this intern. */
        public Builder isOffForIntern(boolean value) {
            Json.put(json, "is_off_for_intern", value);
            return this;
        }

        /** Sets {@code shadowed_by}. What egress uses instead of this installation for a request to its account: an earlier installation on the same account, or a token pinned to the account. Null when this installation answers. */
        public Builder shadowedBy(String value) {
            Json.put(json, "shadowed_by", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code shadowed_by}. */
        public Builder shadowedByNull() {
            json.put("shadowed_by", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public VaultRoutingTableGithubAppsItemInstallationsItem build() {

            Json.require(json, "account");

            Json.require(json, "account_type");

            Json.require(json, "coverage");

            Json.require(json, "credential_id");

            Json.require(json, "holds_token");

            Json.require(json, "is_enabled");

            Json.require(json, "is_off_for_intern");

            Json.require(json, "shadowed_by");

            return of(Json.copy(json));
        }
    }
}

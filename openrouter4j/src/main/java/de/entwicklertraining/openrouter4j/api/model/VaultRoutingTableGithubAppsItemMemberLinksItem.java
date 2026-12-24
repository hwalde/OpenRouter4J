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
public final class VaultRoutingTableGithubAppsItemMemberLinksItem extends JsonValue {

    private VaultRoutingTableGithubAppsItemMemberLinksItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VaultRoutingTableGithubAppsItemMemberLinksItem of(Object raw) {
        return raw == null ? null : new VaultRoutingTableGithubAppsItemMemberLinksItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "holds_token") && Json.has(raw, "login") && Json.has(raw, "via") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code holds_token}, {@code null} (a list or map: empty) when absent
     */
    public Boolean holdsToken() {
        return get("holds_token", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code login}, {@code null} (a list or map: empty) when absent
     */
    public String login() {
        return get("login", Json::string);
    }

    /**
     * How the vault picks this link for the App, by the same selection egress uses.
     *
     * @return JSON field {@code via}, {@code null} (a list or map: empty) when absent
     */
    public String via() {
        return get("via", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code holds_token}.  */
        public Builder holdsToken(Boolean value) {
            Json.put(json, "holds_token", value);
            return this;
        }

        /** Sets {@code holds_token}.  */
        public Builder holdsToken(boolean value) {
            Json.put(json, "holds_token", value);
            return this;
        }

        /** Sets {@code login}.  */
        public Builder login(String value) {
            Json.put(json, "login", value);
            return this;
        }

        /** Sets {@code via}. How the vault picks this link for the App, by the same selection egress uses. */
        public Builder via(String value) {
            Json.put(json, "via", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public VaultRoutingTableGithubAppsItemMemberLinksItem build() {

            Json.require(json, "holds_token");

            Json.require(json, "login");

            Json.require(json, "via");

            return of(Json.copy(json));
        }
    }
}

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
public final class VaultRoutingTableGithub extends JsonValue {

    private VaultRoutingTableGithub(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VaultRoutingTableGithub of(Object raw) {
        return raw == null ? null : new VaultRoutingTableGithub(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "apps") && Json.has(raw, "tokens") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code apps}, {@code null} (a list or map: empty) when absent
     */
    public List<VaultRoutingTableGithubAppsItem> apps() {
        return getList("apps", Json.list(VaultRoutingTableGithubAppsItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code tokens}, {@code null} (a list or map: empty) when absent
     */
    public List<VaultRoutingTableGithubTokensItem> tokens() {
        return getList("tokens", Json.list(VaultRoutingTableGithubTokensItem::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code apps}.  */
        public Builder apps(List<VaultRoutingTableGithubAppsItem> value) {
            Json.put(json, "apps", value);
            return this;
        }

        /** Sets {@code apps}.  */
        public Builder apps(VaultRoutingTableGithubAppsItem... values) {
            Json.put(json, "apps", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code apps}.  */
        public Builder addApp(VaultRoutingTableGithubAppsItem value) {
            Json.add(json, "apps", value);
            return this;
        }

        /** Adds one entry to {@code apps}.  */
        public Builder addApp(UnaryOperator<VaultRoutingTableGithubAppsItem.Builder> spec) {
            Json.add(json, "apps", spec.apply(VaultRoutingTableGithubAppsItem.builder()).build());
            return this;
        }

        /** Sets {@code tokens}.  */
        public Builder tokens(List<VaultRoutingTableGithubTokensItem> value) {
            Json.put(json, "tokens", value);
            return this;
        }

        /** Sets {@code tokens}.  */
        public Builder tokens(VaultRoutingTableGithubTokensItem... values) {
            Json.put(json, "tokens", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code tokens}.  */
        public Builder addToken(VaultRoutingTableGithubTokensItem value) {
            Json.add(json, "tokens", value);
            return this;
        }

        /** Adds one entry to {@code tokens}.  */
        public Builder addToken(UnaryOperator<VaultRoutingTableGithubTokensItem.Builder> spec) {
            Json.add(json, "tokens", spec.apply(VaultRoutingTableGithubTokensItem.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public VaultRoutingTableGithub build() {

            Json.require(json, "apps");

            Json.require(json, "tokens");

            return of(Json.copy(json));
        }
    }
}

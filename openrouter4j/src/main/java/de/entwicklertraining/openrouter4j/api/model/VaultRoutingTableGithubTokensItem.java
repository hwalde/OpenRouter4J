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
public final class VaultRoutingTableGithubTokensItem extends JsonValue {

    private VaultRoutingTableGithubTokensItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VaultRoutingTableGithubTokensItem of(Object raw) {
        return raw == null ? null : new VaultRoutingTableGithubTokensItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "holds_token") && Json.has(raw, "login") && Json.has(raw, "owner") && Json.has(raw, "repository_count") && Json.has(raw, "scope") && raw != null;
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
     *
     *
     * @return JSON field {@code owner}, {@code null} (a list or map: empty) when absent
     */
    public String owner() {
        return get("owner", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code repository_count}, {@code null} (a list or map: empty) when absent
     */
    public Long repositoryCount() {
        return get("repository_count", Json::integer);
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

        /** Sets {@code owner}.  */
        public Builder owner(String value) {
            Json.put(json, "owner", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code owner}. */
        public Builder ownerNull() {
            json.put("owner", JSONObject.NULL);
            return this;
        }

        /** Sets {@code repository_count}.  */
        public Builder repositoryCount(Long value) {
            Json.put(json, "repository_count", value);
            return this;
        }

        /** Sets {@code repository_count}.  */
        public Builder repositoryCount(long value) {
            Json.put(json, "repository_count", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code repository_count}. */
        public Builder repositoryCountNull() {
            json.put("repository_count", JSONObject.NULL);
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

        public VaultRoutingTableGithubTokensItem build() {

            Json.require(json, "holds_token");

            Json.require(json, "login");

            Json.require(json, "owner");

            Json.require(json, "repository_count");

            Json.require(json, "scope");

            return of(Json.copy(json));
        }
    }
}

package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * What GitHub says the installation covers; null until read.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class VaultRoutingTableGithubAppsItemInstallationsItemCoverage extends JsonValue {

    private VaultRoutingTableGithubAppsItemInstallationsItemCoverage(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VaultRoutingTableGithubAppsItemInstallationsItemCoverage of(Object raw) {
        return raw == null ? null : new VaultRoutingTableGithubAppsItemInstallationsItemCoverage(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "checked_at") && Json.has(raw, "repository_count") && Json.has(raw, "selection") && raw != null;
    }

    /**
     * When GitHub answered, through the installation token the vault holds.
     *
     * @return JSON field {@code checked_at}, {@code null} (a list or map: empty) when absent
     */
    public String checkedAt() {
        return get("checked_at", Json::string);
    }

    /**
     * Repositories the installation covers; null when GitHub did not count them.
     *
     * @return JSON field {@code repository_count}, {@code null} (a list or map: empty) when absent
     */
    public Long repositoryCount() {
        return get("repository_count", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code selection}, {@code null} (a list or map: empty) when absent
     */
    public String selection() {
        return get("selection", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code checked_at}. When GitHub answered, through the installation token the vault holds. */
        public Builder checkedAt(String value) {
            Json.put(json, "checked_at", value);
            return this;
        }

        /** Sets {@code repository_count}. Repositories the installation covers; null when GitHub did not count them. */
        public Builder repositoryCount(Long value) {
            Json.put(json, "repository_count", value);
            return this;
        }

        /** Sets {@code repository_count}. Repositories the installation covers; null when GitHub did not count them. */
        public Builder repositoryCount(long value) {
            Json.put(json, "repository_count", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code repository_count}. */
        public Builder repositoryCountNull() {
            json.put("repository_count", JSONObject.NULL);
            return this;
        }

        /** Sets {@code selection}.  */
        public Builder selection(String value) {
            Json.put(json, "selection", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public VaultRoutingTableGithubAppsItemInstallationsItemCoverage build() {

            Json.require(json, "checked_at");

            Json.require(json, "repository_count");

            Json.require(json, "selection");

            return of(Json.copy(json));
        }
    }
}

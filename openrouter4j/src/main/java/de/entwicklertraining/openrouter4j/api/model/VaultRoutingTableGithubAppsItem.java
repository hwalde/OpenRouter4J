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
public final class VaultRoutingTableGithubAppsItem extends JsonValue {

    private VaultRoutingTableGithubAppsItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VaultRoutingTableGithubAppsItem of(Object raw) {
        return raw == null ? null : new VaultRoutingTableGithubAppsItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "app_id") && Json.has(raw, "app_slug") && Json.has(raw, "installations") && Json.has(raw, "member_links") && Json.has(raw, "scope") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code app_id}, {@code null} (a list or map: empty) when absent
     */
    public String appId() {
        return get("app_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code app_slug}, {@code null} (a list or map: empty) when absent
     */
    public String appSlug() {
        return get("app_slug", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code installations}, {@code null} (a list or map: empty) when absent
     */
    public List<VaultRoutingTableGithubAppsItemInstallationsItem> installations() {
        return getList("installations", Json.list(VaultRoutingTableGithubAppsItemInstallationsItem::of));
    }

    /**
     * Members whose own account the vault would act as on this App's accounts; GitHub still limits a member's token to what that member can reach.
     *
     * @return JSON field {@code member_links}, {@code null} (a list or map: empty) when absent
     */
    public List<VaultRoutingTableGithubAppsItemMemberLinksItem> memberLinks() {
        return getList("member_links", Json.list(VaultRoutingTableGithubAppsItemMemberLinksItem::of));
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

        /** Sets {@code app_id}.  */
        public Builder appId(String value) {
            Json.put(json, "app_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code app_id}. */
        public Builder appIdNull() {
            json.put("app_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code app_slug}.  */
        public Builder appSlug(String value) {
            Json.put(json, "app_slug", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code app_slug}. */
        public Builder appSlugNull() {
            json.put("app_slug", JSONObject.NULL);
            return this;
        }

        /** Sets {@code installations}.  */
        public Builder installations(List<VaultRoutingTableGithubAppsItemInstallationsItem> value) {
            Json.put(json, "installations", value);
            return this;
        }

        /** Sets {@code installations}.  */
        public Builder installations(VaultRoutingTableGithubAppsItemInstallationsItem... values) {
            Json.put(json, "installations", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code installations}.  */
        public Builder addInstallation(VaultRoutingTableGithubAppsItemInstallationsItem value) {
            Json.add(json, "installations", value);
            return this;
        }

        /** Adds one entry to {@code installations}.  */
        public Builder addInstallation(UnaryOperator<VaultRoutingTableGithubAppsItemInstallationsItem.Builder> spec) {
            Json.add(json, "installations", spec.apply(VaultRoutingTableGithubAppsItemInstallationsItem.builder()).build());
            return this;
        }

        /** Sets {@code member_links}. Members whose own account the vault would act as on this App's accounts; GitHub still limits a member's token to what that member can reach. */
        public Builder memberLinks(List<VaultRoutingTableGithubAppsItemMemberLinksItem> value) {
            Json.put(json, "member_links", value);
            return this;
        }

        /** Sets {@code member_links}. Members whose own account the vault would act as on this App's accounts; GitHub still limits a member's token to what that member can reach. */
        public Builder memberLinks(VaultRoutingTableGithubAppsItemMemberLinksItem... values) {
            Json.put(json, "member_links", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code member_links}. Members whose own account the vault would act as on this App's accounts; GitHub still limits a member's token to what that member can reach. */
        public Builder addMemberLink(VaultRoutingTableGithubAppsItemMemberLinksItem value) {
            Json.add(json, "member_links", value);
            return this;
        }

        /** Adds one entry to {@code member_links}. Members whose own account the vault would act as on this App's accounts; GitHub still limits a member's token to what that member can reach. */
        public Builder addMemberLink(UnaryOperator<VaultRoutingTableGithubAppsItemMemberLinksItem.Builder> spec) {
            Json.add(json, "member_links", spec.apply(VaultRoutingTableGithubAppsItemMemberLinksItem.builder()).build());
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

        public VaultRoutingTableGithubAppsItem build() {

            Json.require(json, "app_id");

            Json.require(json, "app_slug");

            Json.require(json, "installations");

            Json.require(json, "member_links");

            Json.require(json, "scope");

            return of(Json.copy(json));
        }
    }
}

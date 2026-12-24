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
public final class VaultRoutingTableSlack extends JsonValue {

    private VaultRoutingTableSlack(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VaultRoutingTableSlack of(Object raw) {
        return raw == null ? null : new VaultRoutingTableSlack(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "member_links") && raw != null;
    }

    /**
     * Members whose own Slack account the vault can act as; whether the intern's own Slack app runs is a runtime fact the `connections` tool reports.
     *
     * @return JSON field {@code member_links}, {@code null} (a list or map: empty) when absent
     */
    public List<VaultRoutingTableSlackMemberLinksItem> memberLinks() {
        return getList("member_links", Json.list(VaultRoutingTableSlackMemberLinksItem::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code member_links}. Members whose own Slack account the vault can act as; whether the intern's own Slack app runs is a runtime fact the `connections` tool reports. */
        public Builder memberLinks(List<VaultRoutingTableSlackMemberLinksItem> value) {
            Json.put(json, "member_links", value);
            return this;
        }

        /** Sets {@code member_links}. Members whose own Slack account the vault can act as; whether the intern's own Slack app runs is a runtime fact the `connections` tool reports. */
        public Builder memberLinks(VaultRoutingTableSlackMemberLinksItem... values) {
            Json.put(json, "member_links", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code member_links}. Members whose own Slack account the vault can act as; whether the intern's own Slack app runs is a runtime fact the `connections` tool reports. */
        public Builder addMemberLink(VaultRoutingTableSlackMemberLinksItem value) {
            Json.add(json, "member_links", value);
            return this;
        }

        /** Adds one entry to {@code member_links}. Members whose own Slack account the vault can act as; whether the intern's own Slack app runs is a runtime fact the `connections` tool reports. */
        public Builder addMemberLink(UnaryOperator<VaultRoutingTableSlackMemberLinksItem.Builder> spec) {
            Json.add(json, "member_links", spec.apply(VaultRoutingTableSlackMemberLinksItem.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public VaultRoutingTableSlack build() {

            Json.require(json, "member_links");

            return of(Json.copy(json));
        }
    }
}

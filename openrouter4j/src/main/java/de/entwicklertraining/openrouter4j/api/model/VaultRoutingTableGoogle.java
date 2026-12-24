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
public final class VaultRoutingTableGoogle extends JsonValue {

    private VaultRoutingTableGoogle(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VaultRoutingTableGoogle of(Object raw) {
        return raw == null ? null : new VaultRoutingTableGoogle(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "accounts") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code accounts}, {@code null} (a list or map: empty) when absent
     */
    public List<VaultRoutingTableGoogleAccountsItem> accounts() {
        return getList("accounts", Json.list(VaultRoutingTableGoogleAccountsItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code can_suggest_link}, {@code null} (a list or map: empty) when absent
     */
    public Boolean canSuggestLink() {
        return get("can_suggest_link", Json::bool);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code accounts}.  */
        public Builder accounts(List<VaultRoutingTableGoogleAccountsItem> value) {
            Json.put(json, "accounts", value);
            return this;
        }

        /** Sets {@code accounts}.  */
        public Builder accounts(VaultRoutingTableGoogleAccountsItem... values) {
            Json.put(json, "accounts", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code accounts}.  */
        public Builder addAccount(VaultRoutingTableGoogleAccountsItem value) {
            Json.add(json, "accounts", value);
            return this;
        }

        /** Adds one entry to {@code accounts}.  */
        public Builder addAccount(UnaryOperator<VaultRoutingTableGoogleAccountsItem.Builder> spec) {
            Json.add(json, "accounts", spec.apply(VaultRoutingTableGoogleAccountsItem.builder()).build());
            return this;
        }

        /** Sets {@code can_suggest_link}.  */
        public Builder canSuggestLink(Boolean value) {
            Json.put(json, "can_suggest_link", value);
            return this;
        }

        /** Sets {@code can_suggest_link}.  */
        public Builder canSuggestLink(boolean value) {
            Json.put(json, "can_suggest_link", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public VaultRoutingTableGoogle build() {

            Json.require(json, "accounts");

            return of(Json.copy(json));
        }
    }
}

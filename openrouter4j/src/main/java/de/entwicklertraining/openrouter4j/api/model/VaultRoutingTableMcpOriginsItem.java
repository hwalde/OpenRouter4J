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
public final class VaultRoutingTableMcpOriginsItem extends JsonValue {

    private VaultRoutingTableMcpOriginsItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VaultRoutingTableMcpOriginsItem of(Object raw) {
        return raw == null ? null : new VaultRoutingTableMcpOriginsItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code account_key}, or {@code null} when absent
     */
    public String accountKey() {
        return get("account_key", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code host}, or {@code null} when absent
     */
    public String host() {
        return get("host", Json::string);
    }

    /**
     * Members' own accounts, matched to the acting member per turn.
     *
     * @return JSON field {@code is_personal}, or {@code null} when absent
     */
    public Boolean isPersonal() {
        return get("is_personal", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code routes}, or {@code null} when absent
     */
    public List<VaultRoutingTableMcpOriginsItemRoutesItem> routes() {
        return get("routes", Json.list(VaultRoutingTableMcpOriginsItemRoutesItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code status}, or {@code null} when absent
     */
    public VaultRoutingTableMcpOriginsItemStatus status() {
        return get("status", VaultRoutingTableMcpOriginsItemStatus::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code account_key}.  */
        public Builder accountKey(String value) {
            Json.put(json, "account_key", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code account_key}. */
        public Builder accountKeyNull() {
            json.put("account_key", JSONObject.NULL);
            return this;
        }

        /** Sets {@code host}.  */
        public Builder host(String value) {
            Json.put(json, "host", value);
            return this;
        }

        /** Sets {@code is_personal}. Members' own accounts, matched to the acting member per turn. */
        public Builder isPersonal(Boolean value) {
            Json.put(json, "is_personal", value);
            return this;
        }

        /** Sets {@code is_personal}. Members' own accounts, matched to the acting member per turn. */
        public Builder isPersonal(boolean value) {
            Json.put(json, "is_personal", value);
            return this;
        }

        /** Sets {@code routes}.  */
        public Builder routes(List<VaultRoutingTableMcpOriginsItemRoutesItem> value) {
            Json.put(json, "routes", value);
            return this;
        }

        /** Sets {@code routes}.  */
        public Builder routes(VaultRoutingTableMcpOriginsItemRoutesItem... values) {
            Json.put(json, "routes", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(VaultRoutingTableMcpOriginsItemStatus value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(UnaryOperator<VaultRoutingTableMcpOriginsItemStatus.Builder> spec) {
            Json.put(json, "status", spec.apply(VaultRoutingTableMcpOriginsItemStatus.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code status}. */
        public Builder statusNull() {
            json.put("status", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public VaultRoutingTableMcpOriginsItem build() {

            Json.require(json, "account_key");

            Json.require(json, "host");

            Json.require(json, "is_personal");

            Json.require(json, "routes");

            Json.require(json, "status");

            return of(json);
        }
    }
}

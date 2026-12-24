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
public final class VaultRoutingTableCustomOriginsItem extends JsonValue {

    private VaultRoutingTableCustomOriginsItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VaultRoutingTableCustomOriginsItem of(Object raw) {
        return raw == null ? null : new VaultRoutingTableCustomOriginsItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "host") && Json.has(raw, "path_prefix") && Json.has(raw, "status") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code host}, {@code null} (a list or map: empty) when absent
     */
    public String host() {
        return get("host", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code path_prefix}, {@code null} (a list or map: empty) when absent
     */
    public String pathPrefix() {
        return get("path_prefix", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public VaultRoutingTableCustomOriginsItemStatus status() {
        return get("status", VaultRoutingTableCustomOriginsItemStatus::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code host}.  */
        public Builder host(String value) {
            Json.put(json, "host", value);
            return this;
        }

        /** Sets {@code path_prefix}.  */
        public Builder pathPrefix(String value) {
            Json.put(json, "path_prefix", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code path_prefix}. */
        public Builder pathPrefixNull() {
            json.put("path_prefix", JSONObject.NULL);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(VaultRoutingTableCustomOriginsItemStatus value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(UnaryOperator<VaultRoutingTableCustomOriginsItemStatus.Builder> spec) {
            Json.put(json, "status", spec.apply(VaultRoutingTableCustomOriginsItemStatus.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public VaultRoutingTableCustomOriginsItem build() {

            Json.require(json, "host");

            Json.require(json, "path_prefix");

            Json.require(json, "status");

            return of(Json.copy(json));
        }
    }
}

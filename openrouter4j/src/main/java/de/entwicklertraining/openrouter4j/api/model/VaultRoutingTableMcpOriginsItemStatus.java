package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The vault's decision for a request to this server; null for members' own accounts, decided per acting member.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class VaultRoutingTableMcpOriginsItemStatus extends JsonValue {

    private VaultRoutingTableMcpOriginsItemStatus(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VaultRoutingTableMcpOriginsItemStatus of(Object raw) {
        return raw == null ? null : new VaultRoutingTableMcpOriginsItemStatus(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "failure") && Json.has(raw, "state") && raw != null;
    }

    /**
     * The credential failure code when `state` is `failing`; null otherwise.
     *
     * @return JSON field {@code failure}, {@code null} (a list or map: empty) when absent
     */
    public String failure() {
        return get("failure", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code state}, {@code null} (a list or map: empty) when absent
     */
    public String state() {
        return get("state", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code failure}. The credential failure code when `state` is `failing`; null otherwise. */
        public Builder failure(String value) {
            Json.put(json, "failure", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code failure}. */
        public Builder failureNull() {
            json.put("failure", JSONObject.NULL);
            return this;
        }

        /** Sets {@code state}.  */
        public Builder state(String value) {
            Json.put(json, "state", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public VaultRoutingTableMcpOriginsItemStatus build() {

            Json.require(json, "failure");

            Json.require(json, "state");

            return of(Json.copy(json));
        }
    }
}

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
public final class VaultRoutingTableHostRulesItem extends JsonValue {

    private VaultRoutingTableHostRulesItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VaultRoutingTableHostRulesItem of(Object raw) {
        return raw == null ? null : new VaultRoutingTableHostRulesItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "holds_secret") && Json.has(raw, "host") && Json.has(raw, "secret_name") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code holds_secret}, {@code null} (a list or map: empty) when absent
     */
    public Boolean holdsSecret() {
        return get("holds_secret", Json::bool);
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
     * @return JSON field {@code secret_name}, {@code null} (a list or map: empty) when absent
     */
    public String secretName() {
        return get("secret_name", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code holds_secret}.  */
        public Builder holdsSecret(Boolean value) {
            Json.put(json, "holds_secret", value);
            return this;
        }

        /** Sets {@code holds_secret}.  */
        public Builder holdsSecret(boolean value) {
            Json.put(json, "holds_secret", value);
            return this;
        }

        /** Sets {@code host}.  */
        public Builder host(String value) {
            Json.put(json, "host", value);
            return this;
        }

        /** Sets {@code secret_name}.  */
        public Builder secretName(String value) {
            Json.put(json, "secret_name", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public VaultRoutingTableHostRulesItem build() {

            Json.require(json, "holds_secret");

            Json.require(json, "host");

            Json.require(json, "secret_name");

            return of(Json.copy(json));
        }
    }
}

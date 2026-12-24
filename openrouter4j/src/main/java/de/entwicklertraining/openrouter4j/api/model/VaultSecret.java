package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Metadata for one stored secret. The secret value is never returned. `fingerprint` is an HMAC-SHA-256 of the value keyed with that vault's own data key, so it is comparable only within one vault: equal fingerprints in one vault mean equal values, and rewriting the same value keeps its fingerprint. The same value stored in two vaults (for example a workspace secret and its intern copy) carries different fingerprints, so comparing fingerprints across vaults cannot show that a copy matches or that a rotation propagated. `hosts` and `fingerprint` are `null` only for legacy rows written before host binding was required; storing the secret again assigns hosts.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class VaultSecret extends JsonValue {

    private VaultSecret(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VaultSecret of(Object raw) {
        return raw == null ? null : new VaultSecret(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "created_at") && Json.has(raw, "fingerprint") && Json.has(raw, "hosts") && Json.has(raw, "name") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code created_at}, {@code null} (a list or map: empty) when absent
     */
    public String createdAt() {
        return get("created_at", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code fingerprint}, {@code null} (a list or map: empty) when absent
     */
    public String fingerprint() {
        return get("fingerprint", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code hosts}, {@code null} (a list or map: empty) when absent
     */
    public List<String> hosts() {
        return getList("hosts", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code created_at}.  */
        public Builder createdAt(String value) {
            Json.put(json, "created_at", value);
            return this;
        }

        /** Sets {@code fingerprint}.  */
        public Builder fingerprint(String value) {
            Json.put(json, "fingerprint", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code fingerprint}. */
        public Builder fingerprintNull() {
            json.put("fingerprint", JSONObject.NULL);
            return this;
        }

        /** Sets {@code hosts}.  */
        public Builder hosts(List<String> value) {
            Json.put(json, "hosts", value);
            return this;
        }

        /** Sets {@code hosts}.  */
        public Builder hosts(String... values) {
            Json.put(json, "hosts", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code hosts}.  */
        public Builder addHost(String value) {
            Json.add(json, "hosts", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code hosts}. */
        public Builder hostsNull() {
            json.put("hosts", JSONObject.NULL);
            return this;
        }

        /** Sets {@code name}.  */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public VaultSecret build() {

            Json.require(json, "created_at");

            Json.require(json, "fingerprint");

            Json.require(json, "hosts");

            Json.require(json, "name");

            return of(Json.copy(json));
        }
    }
}

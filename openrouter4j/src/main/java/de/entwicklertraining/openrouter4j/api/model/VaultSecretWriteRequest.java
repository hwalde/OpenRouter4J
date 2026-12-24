package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Secret value and the exact hostnames it may be released to.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class VaultSecretWriteRequest extends JsonValue {

    private VaultSecretWriteRequest(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VaultSecretWriteRequest of(Object raw) {
        return raw == null ? null : new VaultSecretWriteRequest(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "hosts") && Json.has(raw, "value") && raw != null;
    }

    /**
     * Exact DNS hostnames the secret may be sent to, 1 to 100 entries. Each entry is lowercased and a trailing dot is removed, so `API.Example.com.` is stored as `api.example.com`. Schemes, ports, paths, wildcards and empty values are rejected. Duplicates after normalization are collapsed. Matching is exact: a secret bound to `api.example.com` is never released to `example.com` or any other hostname.
     *
     * @return JSON field {@code hosts}, {@code null} (a list or map: empty) when absent
     */
    public List<String> hosts() {
        return getList("hosts", Json.list(Json::string));
    }

    /**
     * Secret value, 1 to 65536 characters; a header-set credential (a JSON object of header name to value) may run to 985721 characters. It is encrypted at rest and never returned.
     *
     * @return JSON field {@code value}, {@code null} (a list or map: empty) when absent
     */
    public String value() {
        return get("value", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code hosts}. Exact DNS hostnames the secret may be sent to, 1 to 100 entries. Each entry is lowercased and a trailing dot is removed, so `API.Example.com.` is stored as `api.example.com`. Schemes, ports, paths, wildcards and empty values are rejected. Duplicates after normalization are collapsed. Matching is exact: a secret bound to `api.example.com` is never released to `example.com` or any other hostname. */
        public Builder hosts(List<String> value) {
            Json.put(json, "hosts", value);
            return this;
        }

        /** Sets {@code hosts}. Exact DNS hostnames the secret may be sent to, 1 to 100 entries. Each entry is lowercased and a trailing dot is removed, so `API.Example.com.` is stored as `api.example.com`. Schemes, ports, paths, wildcards and empty values are rejected. Duplicates after normalization are collapsed. Matching is exact: a secret bound to `api.example.com` is never released to `example.com` or any other hostname. */
        public Builder hosts(String... values) {
            Json.put(json, "hosts", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code hosts}. Exact DNS hostnames the secret may be sent to, 1 to 100 entries. Each entry is lowercased and a trailing dot is removed, so `API.Example.com.` is stored as `api.example.com`. Schemes, ports, paths, wildcards and empty values are rejected. Duplicates after normalization are collapsed. Matching is exact: a secret bound to `api.example.com` is never released to `example.com` or any other hostname. */
        public Builder addHost(String value) {
            Json.add(json, "hosts", value);
            return this;
        }

        /** Sets {@code value}. Secret value, 1 to 65536 characters; a header-set credential (a JSON object of header name to value) may run to 985721 characters. It is encrypted at rest and never returned. */
        public Builder value(String value) {
            Json.put(json, "value", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public VaultSecretWriteRequest build() {

            Json.require(json, "hosts");

            Json.require(json, "value");

            return of(Json.copy(json));
        }
    }
}

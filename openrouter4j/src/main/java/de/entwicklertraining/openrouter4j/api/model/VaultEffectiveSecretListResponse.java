package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * One page of the secrets an intern receives, one entry per name.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class VaultEffectiveSecretListResponse extends JsonValue {

    private VaultEffectiveSecretListResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VaultEffectiveSecretListResponse of(Object raw) {
        return raw == null ? null : new VaultEffectiveSecretListResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "data") && Json.has(raw, "has_more") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<VaultEffectiveSecret> data() {
        return getList("data", Json.list(VaultEffectiveSecret::of));
    }

    /**
     * True when more secrets exist beyond this page. Request the next page with `offset` increased by the number of returned entries.
     *
     * @return JSON field {@code has_more}, {@code null} (a list or map: empty) when absent
     */
    public Boolean hasMore() {
        return get("has_more", Json::bool);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code data}.  */
        public Builder data(List<VaultEffectiveSecret> value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(VaultEffectiveSecret... values) {
            Json.put(json, "data", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code data}.  */
        public Builder addData(VaultEffectiveSecret value) {
            Json.add(json, "data", value);
            return this;
        }

        /** Adds one entry to {@code data}.  */
        public Builder addData(UnaryOperator<VaultEffectiveSecret.Builder> spec) {
            Json.add(json, "data", spec.apply(VaultEffectiveSecret.builder()).build());
            return this;
        }

        /** Sets {@code has_more}. True when more secrets exist beyond this page. Request the next page with `offset` increased by the number of returned entries. */
        public Builder hasMore(Boolean value) {
            Json.put(json, "has_more", value);
            return this;
        }

        /** Sets {@code has_more}. True when more secrets exist beyond this page. Request the next page with `offset` increased by the number of returned entries. */
        public Builder hasMore(boolean value) {
            Json.put(json, "has_more", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public VaultEffectiveSecretListResponse build() {

            Json.require(json, "data");

            Json.require(json, "has_more");

            return of(Json.copy(json));
        }
    }
}

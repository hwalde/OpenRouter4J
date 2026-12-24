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
public final class BulkUnassignKeysRequest extends JsonValue {

    private BulkUnassignKeysRequest(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BulkUnassignKeysRequest of(Object raw) {
        return raw == null ? null : new BulkUnassignKeysRequest(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Array of API key hashes to unassign from the guardrail
     *
     * @return JSON field {@code key_hashes}, or {@code null} when absent
     */
    public List<String> keyHashes() {
        return get("key_hashes", Json.list(Json::string));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code key_hashes}. Array of API key hashes to unassign from the guardrail */
        public Builder keyHashes(List<String> value) {
            Json.put(json, "key_hashes", value);
            return this;
        }

        /** Sets {@code key_hashes}. Array of API key hashes to unassign from the guardrail */
        public Builder keyHashes(String... values) {
            Json.put(json, "key_hashes", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BulkUnassignKeysRequest build() {

            Json.require(json, "key_hashes");

            return of(json);
        }
    }
}

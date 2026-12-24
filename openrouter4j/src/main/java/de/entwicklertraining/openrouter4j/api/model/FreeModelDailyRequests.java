package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Free-model (`:free` variant) daily request quota for the account that owns the key. Reports the same counter and tier limit that free-model enforcement reads for accounts subject to the free-model limits; the counter resets at UTC midnight. Accounts and endpoints exempt from free-model limits, and BYOK requests, are not gated by it, so `remaining` is the tier policy rather than an enforced ceiling for them.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class FreeModelDailyRequests extends JsonValue {

    private FreeModelDailyRequests(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static FreeModelDailyRequests of(Object raw) {
        return raw == null ? null : new FreeModelDailyRequests(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "limit") && Json.has(raw, "remaining") && Json.has(raw, "used") && raw != null;
    }

    /**
     * Free-model requests the account may make per UTC day; the ceiling depends on total credits purchased and is independent of `is_free_tier`
     *
     * @return JSON field {@code limit}, {@code null} (a list or map: empty) when absent
     */
    public Long limit() {
        return get("limit", Json::integer);
    }

    /**
     * Free-model requests left in the current UTC day
     *
     * @return JSON field {@code remaining}, {@code null} (a list or map: empty) when absent
     */
    public Long remaining() {
        return get("remaining", Json::integer);
    }

    /**
     * Free-model requests recorded for the account so far in the current UTC day
     *
     * @return JSON field {@code used}, {@code null} (a list or map: empty) when absent
     */
    public Long used() {
        return get("used", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code limit}. Free-model requests the account may make per UTC day; the ceiling depends on total credits purchased and is independent of `is_free_tier` */
        public Builder limit(Long value) {
            Json.put(json, "limit", value);
            return this;
        }

        /** Sets {@code limit}. Free-model requests the account may make per UTC day; the ceiling depends on total credits purchased and is independent of `is_free_tier` */
        public Builder limit(long value) {
            Json.put(json, "limit", value);
            return this;
        }

        /** Sets {@code remaining}. Free-model requests left in the current UTC day */
        public Builder remaining(Long value) {
            Json.put(json, "remaining", value);
            return this;
        }

        /** Sets {@code remaining}. Free-model requests left in the current UTC day */
        public Builder remaining(long value) {
            Json.put(json, "remaining", value);
            return this;
        }

        /** Sets {@code used}. Free-model requests recorded for the account so far in the current UTC day */
        public Builder used(Long value) {
            Json.put(json, "used", value);
            return this;
        }

        /** Sets {@code used}. Free-model requests recorded for the account so far in the current UTC day */
        public Builder used(long value) {
            Json.put(json, "used", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public FreeModelDailyRequests build() {

            Json.require(json, "limit");

            Json.require(json, "remaining");

            Json.require(json, "used");

            return of(Json.copy(json));
        }
    }
}

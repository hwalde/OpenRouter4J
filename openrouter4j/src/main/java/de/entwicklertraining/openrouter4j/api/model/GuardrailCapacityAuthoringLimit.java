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
public final class GuardrailCapacityAuthoringLimit extends JsonValue {

    private GuardrailCapacityAuthoringLimit(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static GuardrailCapacityAuthoringLimit of(Object raw) {
        return raw == null ? null : new GuardrailCapacityAuthoringLimit(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "limit") && Json.has(raw, "models") && Json.has(raw, "unit") && raw != null;
    }

    /**
     * Bucket capacity and per-minute refill rate.
     *
     * @return JSON field {@code limit}, {@code null} (a list or map: empty) when absent
     */
    public Long limit() {
        return get("limit", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code models}, {@code null} (a list or map: empty) when absent
     */
    public GuardrailCapacityLimitModels models() {
        return get("models", GuardrailCapacityLimitModels::of);
    }

    /**
     * Rate-limit unit: per-minute tokens (`tokens`) or requests (`requests`).
     *
     * @return JSON field {@code unit}, {@code null} (a list or map: empty) when absent
     */
    public String unit() {
        return get("unit", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code limit}. Bucket capacity and per-minute refill rate. */
        public Builder limit(Long value) {
            Json.put(json, "limit", value);
            return this;
        }

        /** Sets {@code limit}. Bucket capacity and per-minute refill rate. */
        public Builder limit(long value) {
            Json.put(json, "limit", value);
            return this;
        }

        /** Sets {@code models}.  */
        public Builder models(GuardrailCapacityLimitModels value) {
            Json.put(json, "models", value);
            return this;
        }

        /** Sets {@code models}.  */
        public Builder models(String value) {
            Json.put(json, "models", GuardrailCapacityLimitModels.of(value));
            return this;
        }

        /** Sets {@code models}.  */
        public Builder models(List<String> value) {
            Json.put(json, "models", GuardrailCapacityLimitModels.ofListString(value));
            return this;
        }

        /** Sets {@code models}.  */
        public Builder models(String... values) {
            Json.put(json, "models", GuardrailCapacityLimitModels.ofListString(java.util.Arrays.asList(values)));
            return this;
        }

        /** Sets {@code unit}. Rate-limit unit: per-minute tokens (`tokens`) or requests (`requests`). */
        public Builder unit(String value) {
            Json.put(json, "unit", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public GuardrailCapacityAuthoringLimit build() {

            Json.require(json, "limit");

            Json.require(json, "models");

            Json.require(json, "unit");

            return of(Json.copy(json));
        }
    }
}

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
public final class GuardrailCapacityPolicyConfig extends JsonValue {

    private GuardrailCapacityPolicyConfig(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static GuardrailCapacityPolicyConfig of(Object raw) {
        return raw == null ? null : new GuardrailCapacityPolicyConfig(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "bucket_by") && Json.has(raw, "limits") && raw != null;
    }

    /**
     * Distinct dimensions defining each rate-limit bucket. Must include `member` or `api_key` and end with `model`.
     *
     * @return JSON field {@code bucket_by}, {@code null} (a list or map: empty) when absent
     */
    public List<String> bucketBy() {
        return getList("bucket_by", Json.list(Json::string));
    }

    /**
     * One or more per-minute token or request limits (up to 200 entries and 200 listed models total).
     *
     * @return JSON field {@code limits}, {@code null} (a list or map: empty) when absent
     */
    public List<GuardrailCapacityLimit> limits() {
        return getList("limits", Json.list(GuardrailCapacityLimit::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code bucket_by}. Distinct dimensions defining each rate-limit bucket. Must include `member` or `api_key` and end with `model`. */
        public Builder bucketBy(List<String> value) {
            Json.put(json, "bucket_by", value);
            return this;
        }

        /** Sets {@code bucket_by}. Distinct dimensions defining each rate-limit bucket. Must include `member` or `api_key` and end with `model`. */
        public Builder bucketBy(String... values) {
            Json.put(json, "bucket_by", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code bucket_by}. Distinct dimensions defining each rate-limit bucket. Must include `member` or `api_key` and end with `model`. */
        public Builder addBucketBy(String value) {
            Json.add(json, "bucket_by", value);
            return this;
        }

        /** Sets {@code limits}. One or more per-minute token or request limits (up to 200 entries and 200 listed models total). */
        public Builder limits(List<GuardrailCapacityLimit> value) {
            Json.put(json, "limits", value);
            return this;
        }

        /** Sets {@code limits}. One or more per-minute token or request limits (up to 200 entries and 200 listed models total). */
        public Builder limits(GuardrailCapacityLimit... values) {
            Json.put(json, "limits", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code limits}. One or more per-minute token or request limits (up to 200 entries and 200 listed models total). */
        public Builder addLimit(GuardrailCapacityLimit value) {
            Json.add(json, "limits", value);
            return this;
        }

        /** Adds one entry to {@code limits}. One or more per-minute token or request limits (up to 200 entries and 200 listed models total). */
        public Builder addLimit(UnaryOperator<GuardrailCapacityLimit.Builder> spec) {
            Json.add(json, "limits", spec.apply(GuardrailCapacityLimit.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public GuardrailCapacityPolicyConfig build() {

            Json.require(json, "bucket_by");

            Json.require(json, "limits");

            return of(Json.copy(json));
        }
    }
}

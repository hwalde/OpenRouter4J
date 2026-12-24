package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Zero Data Retention and training rules for requests made with this key. Null when the key cannot read guardrails: a Custom management key without the `guardrails:read` grant.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class KeyDataPolicy extends JsonValue {

    private KeyDataPolicy(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static KeyDataPolicy of(Object raw) {
        return raw == null ? null : new KeyDataPolicy(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "free_model_training_disabled") && Json.has(raw, "paid_model_training_disabled") && Json.has(raw, "zdr_required") && raw != null;
    }

    /**
     * Whether this key's account settings or guardrails stop providers from training on prompts to free models.
     *
     * @return JSON field {@code free_model_training_disabled}, {@code null} (a list or map: empty) when absent
     */
    public Boolean freeModelTrainingDisabled() {
        return get("free_model_training_disabled", Json::bool);
    }

    /**
     * Whether this key's account settings or guardrails stop providers from training on prompts to paid models.
     *
     * @return JSON field {@code paid_model_training_disabled}, {@code null} (a list or map: empty) when absent
     */
    public Boolean paidModelTrainingDisabled() {
        return get("paid_model_training_disabled", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code zdr_required}, {@code null} (a list or map: empty) when absent
     */
    public KeyDataPolicyZdrRequired zdrRequired() {
        return get("zdr_required", KeyDataPolicyZdrRequired::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code free_model_training_disabled}. Whether this key's account settings or guardrails stop providers from training on prompts to free models. */
        public Builder freeModelTrainingDisabled(Boolean value) {
            Json.put(json, "free_model_training_disabled", value);
            return this;
        }

        /** Sets {@code free_model_training_disabled}. Whether this key's account settings or guardrails stop providers from training on prompts to free models. */
        public Builder freeModelTrainingDisabled(boolean value) {
            Json.put(json, "free_model_training_disabled", value);
            return this;
        }

        /** Sets {@code paid_model_training_disabled}. Whether this key's account settings or guardrails stop providers from training on prompts to paid models. */
        public Builder paidModelTrainingDisabled(Boolean value) {
            Json.put(json, "paid_model_training_disabled", value);
            return this;
        }

        /** Sets {@code paid_model_training_disabled}. Whether this key's account settings or guardrails stop providers from training on prompts to paid models. */
        public Builder paidModelTrainingDisabled(boolean value) {
            Json.put(json, "paid_model_training_disabled", value);
            return this;
        }

        /** Sets {@code zdr_required}.  */
        public Builder zdrRequired(KeyDataPolicyZdrRequired value) {
            Json.put(json, "zdr_required", value);
            return this;
        }

        /** Sets {@code zdr_required}.  */
        public Builder zdrRequired(UnaryOperator<KeyDataPolicyZdrRequired.Builder> spec) {
            Json.put(json, "zdr_required", spec.apply(KeyDataPolicyZdrRequired.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public KeyDataPolicy build() {

            Json.require(json, "free_model_training_disabled");

            Json.require(json, "paid_model_training_disabled");

            Json.require(json, "zdr_required");

            return of(Json.copy(json));
        }
    }
}

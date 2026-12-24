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
public final class ShadowRuleByokKeyTarget extends JsonValue {

    private ShadowRuleByokKeyTarget(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ShadowRuleByokKeyTarget of(Object raw) {
        return raw == null ? null : new ShadowRuleByokKeyTarget(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "allowed_models") && Json.has(raw, "id") && Json.has(raw, "name") && raw != null;
    }

    /**
     * The model variants the credential is limited to; `null` or an empty list serves any model of its provider.
     *
     * @return JSON field {@code allowed_models}, {@code null} (a list or map: empty) when absent
     */
    public List<String> allowedModels() {
        return getList("allowed_models", Json.list(Json::string));
    }

    /**
     * The BYOK credential ID, for `target_byok_key_id`.
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * The credential name, or its masked label when it has none.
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

        /** Sets {@code allowed_models}. The model variants the credential is limited to; `null` or an empty list serves any model of its provider. */
        public Builder allowedModels(List<String> value) {
            Json.put(json, "allowed_models", value);
            return this;
        }

        /** Sets {@code allowed_models}. The model variants the credential is limited to; `null` or an empty list serves any model of its provider. */
        public Builder allowedModels(String... values) {
            Json.put(json, "allowed_models", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code allowed_models}. The model variants the credential is limited to; `null` or an empty list serves any model of its provider. */
        public Builder addAllowedModel(String value) {
            Json.add(json, "allowed_models", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code allowed_models}. */
        public Builder allowedModelsNull() {
            json.put("allowed_models", JSONObject.NULL);
            return this;
        }

        /** Sets {@code id}. The BYOK credential ID, for `target_byok_key_id`. */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code name}. The credential name, or its masked label when it has none. */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ShadowRuleByokKeyTarget build() {

            Json.require(json, "allowed_models");

            Json.require(json, "id");

            Json.require(json, "name");

            return of(Json.copy(json));
        }
    }
}

package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Rules for client routing overrides. Replaces the entire request_overrides object when sent. Omit to keep the current value. Send null to clear.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UpdateProviderRoutingConfigRequestRequestOverrides extends JsonValue {

    private UpdateProviderRoutingConfigRequestRequestOverrides(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static UpdateProviderRoutingConfigRequestRequestOverrides of(Object raw) {
        return raw == null ? null : new UpdateProviderRoutingConfigRequestRequestOverrides(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "default_action") && Json.has(raw, "fields") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code default_action}, {@code null} (a list or map: empty) when absent
     */
    public String defaultAction() {
        return get("default_action", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code fields}, {@code null} (a list or map: empty) when absent
     */
    public UpdateProviderRoutingConfigRequestRequestOverridesFields fields() {
        return get("fields", UpdateProviderRoutingConfigRequestRequestOverridesFields::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code default_action}.  */
        public Builder defaultAction(String value) {
            Json.put(json, "default_action", value);
            return this;
        }

        /** Sets {@code fields}.  */
        public Builder fields(UpdateProviderRoutingConfigRequestRequestOverridesFields value) {
            Json.put(json, "fields", value);
            return this;
        }

        /** Sets {@code fields}.  */
        public Builder fields(UnaryOperator<UpdateProviderRoutingConfigRequestRequestOverridesFields.Builder> spec) {
            Json.put(json, "fields", spec.apply(UpdateProviderRoutingConfigRequestRequestOverridesFields.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public UpdateProviderRoutingConfigRequestRequestOverrides build() {

            Json.require(json, "default_action");

            Json.require(json, "fields");

            return of(Json.copy(json));
        }
    }
}

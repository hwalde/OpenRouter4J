package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Rules for client routing overrides (such as provider.order or provider.only) that allow, ignore, or reject each field. Null when unset.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ProviderRoutingConfigSummaryRequestOverrides extends JsonValue {

    private ProviderRoutingConfigSummaryRequestOverrides(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ProviderRoutingConfigSummaryRequestOverrides of(Object raw) {
        return raw == null ? null : new ProviderRoutingConfigSummaryRequestOverrides(Json.wire(raw));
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
    public ProviderRoutingConfigSummaryRequestOverridesFields fields() {
        return get("fields", ProviderRoutingConfigSummaryRequestOverridesFields::of);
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
        public Builder fields(ProviderRoutingConfigSummaryRequestOverridesFields value) {
            Json.put(json, "fields", value);
            return this;
        }

        /** Sets {@code fields}.  */
        public Builder fields(UnaryOperator<ProviderRoutingConfigSummaryRequestOverridesFields.Builder> spec) {
            Json.put(json, "fields", spec.apply(ProviderRoutingConfigSummaryRequestOverridesFields.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ProviderRoutingConfigSummaryRequestOverrides build() {

            Json.require(json, "default_action");

            Json.require(json, "fields");

            return of(Json.copy(json));
        }
    }
}
